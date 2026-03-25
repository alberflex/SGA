package Screen.SegurancaTrabalho;

import br.com.alberflex.model.dao.AlbControleAcessoDAO;
import br.com.alberflex.model.dto.AlbPessoalDTO;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.io.IOException;
import java.util.LinkedList;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

/* @author gustavo.maia */
public final class RCBM003srcPesquisarColaboradorInterno extends javax.swing.JDialog {

    private static String campoSelecionado;
    
    private static String responsavelSelecionado;
    private static String porteiroEntrada;
    private static String porteiroSaida;

    private static String responsavelVeiculo;
    private static String liberacaoVeiculo;
    private static String responsavelFrota;
    private static String responsavelRetorno;


    private RCBM001srcFormularioAcesso formularioAcesso = null;
    private RCBM004srcFormularioVeiculos formularioVeiculos = null;

    public RCBM003srcPesquisarColaboradorInterno(RCBM001srcFormularioAcesso formularioAcesso, String campoSelecionado) {
        this.formularioAcesso = formularioAcesso;
        this.campoSelecionado = campoSelecionado;
        initComponents();
        try {
            tblResponsavelInternos.setModel(modeloTabela);
            carregarDadosNaTabela();
            setLocationRelativeTo(null);
            selecionaNomeResponsavelAlberflex();
        } catch (IOException ex) {
            Logger.getLogger(RCBM003srcPesquisarColaboradorInterno.class.getName()).log(Level.SEVERE, null, ex);
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(RCBM003srcPesquisarColaboradorInterno.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    public RCBM003srcPesquisarColaboradorInterno(RCBM004srcFormularioVeiculos formularioVeiculos, String campoSelecionado) {
        this.formularioVeiculos = formularioVeiculos;
        this.campoSelecionado = campoSelecionado;
        initComponents();
        try {
            tblResponsavelInternos.setModel(modeloTabela);
            carregarDadosNaTabela();
            setLocationRelativeTo(null);

            selecionaNomeResponsavelAlberflex();
        } catch (IOException ex) {
            Logger.getLogger(RCBM003srcPesquisarColaboradorInterno.class.getName()).log(Level.SEVERE, null, ex);
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(RCBM003srcPesquisarColaboradorInterno.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    String[] colunas = {
        "Nome Responsável",};

    DefaultTableModel modeloTabela = new DefaultTableModel(colunas, 0) {
        @Override
        public boolean isCellEditable(int row, int column) {
            return false;
        }
    };
    
    
    public static String getResponsavelRetorno() {
        return responsavelRetorno;
    }

    public static void setResponsavelRetorno(String responsavelRetorno) {
        RCBM003srcPesquisarColaboradorInterno.responsavelRetorno = responsavelRetorno;
    }
    
    public static String getLiberacaoVeiculo() {
        return liberacaoVeiculo;
    }

    public static void setLiberacaoVeiculo(String liberacaoVeiculo) {
        RCBM003srcPesquisarColaboradorInterno.liberacaoVeiculo = liberacaoVeiculo;
    }

    public static String getResponsavelFrota() {
        return responsavelFrota;
    }

    public static void setResponsavelFrota(String responsavelFrota) {
        RCBM003srcPesquisarColaboradorInterno.responsavelFrota = responsavelFrota;
    }

    public static String getCampoSelecionado() {
        return campoSelecionado;
    }

    public static String getResponsavelSelecionado() {
        return responsavelSelecionado;
    }

    public static String getResponsavelVeiculo() {
        return responsavelVeiculo;
    }

    public static void setResponsavelVeiculo(String responsavelVeiculo) {
        RCBM003srcPesquisarColaboradorInterno.responsavelVeiculo = responsavelVeiculo;
    }

    public static void setResponsavelSelecionado(String responsavelSelecionado) {
        RCBM003srcPesquisarColaboradorInterno.responsavelSelecionado = responsavelSelecionado;
    }

    public static String getPorteiroEntrada() {
        return porteiroEntrada;
    }

    public static void setPorteiroEntrada(String porteiroEntrada) {
        RCBM003srcPesquisarColaboradorInterno.porteiroEntrada = porteiroEntrada;
    }

    public static String getPorteiroSaida() {
        return porteiroSaida;
    }

    public static void setPorteiroSaida(String porteiroSaida) {
        RCBM003srcPesquisarColaboradorInterno.porteiroSaida = porteiroSaida;
    }

    private void carregarDadosNaTabela() throws IOException, ClassNotFoundException {
        AlbControleAcessoDAO objControleAcessoDAO = new AlbControleAcessoDAO();
        LinkedList<AlbPessoalDTO> lista = objControleAcessoDAO.listarPessoal();

        for (AlbPessoalDTO listaPessoal : lista) {
            Object[] linha = {listaPessoal.getNomeFuncionario()};
            modeloTabela.addRow(linha);
        }
    }

    private void limparTabela() {
        modeloTabela.setRowCount(0);
    }

    private void selecionaNomeResponsavelAlberflex() {
        tblResponsavelInternos.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent evt) {
                if (evt.getClickCount() == 1) {
                    int linhaSelecionada = tblResponsavelInternos.getSelectedRow();

                    if (linhaSelecionada != -1) {
                        try {
                            String nomeResponsavel = (String) modeloTabela.getValueAt(linhaSelecionada, 0);

                            if (getCampoSelecionado().contains("RESPONSAVEL")) {
                                setResponsavelSelecionado(nomeResponsavel);
                                formularioAcesso.atualizarNomeResponsavel("RESPONSAVEL");
                            }

                            if (getCampoSelecionado().contains("PORTEIRO_ENTRADA")) {
                                setPorteiroEntrada(nomeResponsavel);
                                formularioAcesso.atualizarNomeResponsavel("PORTEIRO_ENTRADA");
                            }

                            if (getCampoSelecionado().contains("PORTEIRO_SAIDA")) {
                                setPorteiroSaida(nomeResponsavel);
                                formularioAcesso.atualizarNomeResponsavel("PORTEIRO_SAIDA");
                            }

                            
                            if (getCampoSelecionado().contains("VEICULO_SOLICITANTE")) {
                                setResponsavelVeiculo(nomeResponsavel);
                                formularioVeiculos.atualizarNomeResponsavel("VEICULO_SOLICITANTE");
                            }

                            if (getCampoSelecionado().contains("LIBERACAO_FROTA")) {
                                setLiberacaoVeiculo(nomeResponsavel);
                                formularioVeiculos.atualizarNomeResponsavel("LIBERACAO_FROTA");
                            }

                            if (getCampoSelecionado().contains("AUTOMOVEL_APROVACAO")) {
                                setResponsavelFrota(nomeResponsavel);
                                formularioVeiculos.atualizarNomeResponsavel("AUTOMOVEL_APROVACAO");
                            }
                            
                            if (getCampoSelecionado().contains("RETORNO_ACEITE")) {
                                setResponsavelRetorno(nomeResponsavel);
                                formularioVeiculos.atualizarNomeResponsavel("RETORNO_ACEITE");
                            }
                            
                            dispose();

                            limparTabela();
                            carregarDadosNaTabela();
                        } catch (IOException ex) {
                            Logger.getLogger(RCBM003srcPesquisarColaboradorInterno.class.getName()).log(Level.SEVERE, null, ex);
                        } catch (ClassNotFoundException ex) {
                            Logger.getLogger(RCBM003srcPesquisarColaboradorInterno.class.getName()).log(Level.SEVERE, null, ex);
                        }
                    }
                }
            }
        });
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblNomeColaborador = new javax.swing.JLabel();
        txtNomeResponsavel = new javax.swing.JTextField();
        btnBuscarResponsavel = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblResponsavelInternos = new javax.swing.JTable();
        btnLimparTabela = new javax.swing.JButton();
        btnAtualizarInformacoesTabela = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Pesquisar colaborador responsável");

        lblNomeColaborador.setText("Pesquise pelo colaborador relacionado:");

        btnBuscarResponsavel.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/8574_16x16.png"))); // NOI18N
        btnBuscarResponsavel.setText("Pesquisar pelo colaborador.");
        btnBuscarResponsavel.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBuscarResponsavelActionPerformed(evt);
            }
        });

        tblResponsavelInternos.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Nome responsável"
            }
        ));
        jScrollPane1.setViewportView(tblResponsavelInternos);

        btnLimparTabela.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/action_stop.gif"))); // NOI18N
        btnLimparTabela.setText("Limpar tabela.");
        btnLimparTabela.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLimparTabelaActionPerformed(evt);
            }
        });

        btnAtualizarInformacoesTabela.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/action_refresh.gif"))); // NOI18N
        btnAtualizarInformacoesTabela.setText("Atualizar tabela.");
        btnAtualizarInformacoesTabela.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAtualizarInformacoesTabelaActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(17, 17, 17)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(txtNomeResponsavel, javax.swing.GroupLayout.PREFERRED_SIZE, 294, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblNomeColaborador)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 294, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(43, 43, 43)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(btnBuscarResponsavel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnLimparTabela, javax.swing.GroupLayout.PREFERRED_SIZE, 206, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnAtualizarInformacoesTabela, javax.swing.GroupLayout.PREFERRED_SIZE, 206, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(21, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(17, 17, 17)
                .addComponent(lblNomeColaborador)
                .addGap(6, 6, 6)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(txtNomeResponsavel, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnBuscarResponsavel, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(18, 18, 18)
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 284, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addContainerGap(20, Short.MAX_VALUE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(43, 43, 43)
                        .addComponent(btnAtualizarInformacoesTabela, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnLimparTabela, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(46, 46, 46))))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnAtualizarInformacoesTabelaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAtualizarInformacoesTabelaActionPerformed
        AlbControleAcessoDAO objControleAcessoDAO = new AlbControleAcessoDAO();

        try {
            limparTabela();
            LinkedList<AlbPessoalDTO> lista = objControleAcessoDAO.listarPessoal();
            for (AlbPessoalDTO listaPessoal : lista) {
                Object[] linha = {listaPessoal.getNomeFuncionario()};
                modeloTabela.addRow(linha);
            }
        } catch (IOException ex) {
            Logger.getLogger(RCBM003srcPesquisarColaboradorInterno.class.getName()).log(Level.SEVERE, null, ex);
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(RCBM003srcPesquisarColaboradorInterno.class.getName()).log(Level.SEVERE, null, ex);
        }
    }//GEN-LAST:event_btnAtualizarInformacoesTabelaActionPerformed

    private void btnLimparTabelaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLimparTabelaActionPerformed
        limparTabela();
    }//GEN-LAST:event_btnLimparTabelaActionPerformed

    private void btnBuscarResponsavelActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBuscarResponsavelActionPerformed
        AlbControleAcessoDAO objControleAcessoDAO = new AlbControleAcessoDAO();
        String nomeResponsavel = txtNomeResponsavel.getText().trim();

        if (nomeResponsavel.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Informe o nome do responsável!", "Erro", JOptionPane.INFORMATION_MESSAGE);
        }
        if (!nomeResponsavel.matches("[a-zA-Z\\s]+")) {
            JOptionPane.showMessageDialog(this, "O nome do responsável deve conter apenas letras.", "Erro", JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        try {
            limparTabela();
            LinkedList<AlbPessoalDTO> lista = objControleAcessoDAO.listarFuncionarioPeloNome(nomeResponsavel);
            for (AlbPessoalDTO listaPessoal : lista) {
                Object[] linha = {listaPessoal.getNomeFuncionario()};
                modeloTabela.addRow(linha);
            }
        } catch (IOException ex) {
            Logger.getLogger(RCBM003srcPesquisarColaboradorInterno.class.getName()).log(Level.SEVERE, null, ex);
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(RCBM003srcPesquisarColaboradorInterno.class.getName()).log(Level.SEVERE, null, ex);
        }
    }//GEN-LAST:event_btnBuscarResponsavelActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAtualizarInformacoesTabela;
    private javax.swing.JButton btnBuscarResponsavel;
    private javax.swing.JButton btnLimparTabela;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblNomeColaborador;
    private javax.swing.JTable tblResponsavelInternos;
    private javax.swing.JTextField txtNomeResponsavel;
    // End of variables declaration//GEN-END:variables
}
