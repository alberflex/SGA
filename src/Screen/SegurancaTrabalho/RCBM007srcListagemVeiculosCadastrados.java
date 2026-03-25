package Screen.SegurancaTrabalho;

import API.sysVariaveis;
import br.com.alberflex.model.dao.AlbVeiculoDAO;
import br.com.alberflex.model.dto.AlbVeiculoDTO;
import java.awt.Color;
import java.awt.Component;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.io.FileOutputStream;
import java.io.IOException;
import java.sql.SQLException;
import java.text.ParseException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.LinkedList;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import org.apache.poi.hssf.usermodel.HSSFRow;
import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;

/* @author gustavo.maia */
public class RCBM007srcListagemVeiculosCadastrados extends javax.swing.JFrame {

    String[] colunas = {
        "Identificador",
        "Placa",
        "Modelo",
        "Kilometragem Atual",};

    DefaultTableModel modeloTabela = new DefaultTableModel(colunas, 0) {
        @Override
        public boolean isCellEditable(int row, int column) {
            return false;
        }
    };

    private void centralizaAoMeioDaTelaAoIniciar() {
        setLocationRelativeTo(null);

    }

    private RCBM006srcCadastrarVeiculos formularioVeiculo;
    private RCBM007srcListagemVeiculosCadastrados listagemVeiculosCadastradosInstancia;

    public RCBM006srcCadastrarVeiculos getFormularioVeiculo() {
        return formularioVeiculo;
    }

    public void setFormularioVeiculo(RCBM006srcCadastrarVeiculos formularioVeiculo) {
        this.formularioVeiculo = formularioVeiculo;
    }

    public RCBM007srcListagemVeiculosCadastrados getListagemVeiculosCadastradosInstancia() {
        return listagemVeiculosCadastradosInstancia;
    }

    public void setListagemVeiculosCadastradosInstancia(RCBM007srcListagemVeiculosCadastrados listagemVeiculosCadastradosInstancia) {
        this.listagemVeiculosCadastradosInstancia = listagemVeiculosCadastradosInstancia;
    }

    public RCBM007srcListagemVeiculosCadastrados() throws ParseException {

        initComponents();
        listagemVeiculosCadastradosInstancia = this;
        setFormularioVeiculo(new RCBM006srcCadastrarVeiculos(null, false, listagemVeiculosCadastradosInstancia));

        tblVeiculos.setModel(modeloTabela);
        buscaInformacoesVeiculos();
        trocaCoresTabela();
        centralizaAoMeioDaTelaAoIniciar();
        carregaPlacasVeiculos();
        setLocationRelativeTo(null);
        verificaPrivilegios();

        editarInformacoesVeiculo();
    }

    private void carregaPlacasVeiculos() {
        try {
            AlbVeiculoDAO objDAO = new AlbVeiculoDAO();
            LinkedList<String> listaPlacas = objDAO.listarPlacasVeiculos();
            DefaultComboBoxModel<String> model = new DefaultComboBoxModel<>(listaPlacas.toArray(new String[0]));

            cbxPlacaVeiculo.setModel(model);
        } catch (SQLException | IOException | ClassNotFoundException ex) {
            Logger.getLogger(RCBM007srcListagemVeiculosCadastrados.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    private void editarInformacoesVeiculo() {
        tblVeiculos.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent evt) {
                if (evt.getClickCount() == 2) {
                    try {
                        realizarEdicao();
                    } catch (SQLException ex) {
                        Logger.getLogger(RCBM007srcListagemVeiculosCadastrados.class.getName()).log(Level.SEVERE, null, ex);
                    }
                }
            }
        });

        tblVeiculos.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent evt) {
                if (evt.getKeyCode() == KeyEvent.VK_ENTER) {
                    try {
                        realizarEdicao();
                    } catch (SQLException ex) {
                        Logger.getLogger(RCBM007srcListagemVeiculosCadastrados.class.getName()).log(Level.SEVERE, null, ex);
                    }
                    evt.consume();
                }
            }
        });
    }

    private void realizarEdicao() throws SQLException {
        int linhaSelecionada = tblVeiculos.getSelectedRow();

        if (linhaSelecionada != -1) {
            int identificador = (int) modeloTabela.getValueAt(linhaSelecionada, 0);
            AlbVeiculoDAO objDAO = new AlbVeiculoDAO();
            AlbVeiculoDTO objVeiculo = null;

            try {
                objVeiculo = objDAO.filtrarVeiculoPeloID(identificador);
            } catch (IOException ex) {
                Logger.getLogger(RCBM002srcListagemAcesso.class.getName()).log(Level.SEVERE, null, ex);
            } catch (ClassNotFoundException ex) {
                Logger.getLogger(RCBM002srcListagemAcesso.class.getName()).log(Level.SEVERE, null, ex);
            }

            RCBM006srcCadastrarVeiculos instanciaFormulario = RCBM006srcCadastrarVeiculos.getInstancia(objVeiculo, true, getListagemVeiculosCadastradosInstancia());
            if (instanciaFormulario == null) {
                instanciaFormulario = new RCBM006srcCadastrarVeiculos(objVeiculo, true, getListagemVeiculosCadastradosInstancia());
                instanciaFormulario.setVisible(true);
            } else {
                instanciaFormulario.setVisible(true);
                instanciaFormulario.toFront();
            }
        } else {
            JOptionPane.showMessageDialog(this, "Selecione pelo menos uma linha da tabela para editar.", "Aviso. Selecione pelo menos uma linha da tabela.", JOptionPane.INFORMATION_MESSAGE);
        }
    }

    private void verificaPrivilegios() {
        if (sysVariaveis.getUserGrant("RCBM007") < 4) {
            btnDeletarRegistroVeiculo.setEnabled(false);
        }
    }

    private void trocaCoresTabela() {
        tblVeiculos.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value,
                    boolean isSelected, boolean hasFocus,
                    int row, int column) {
                Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                c.setForeground(new Color(0, 100, 0));

                return c;
            }
        });
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblPlacaVeiculo = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblVeiculos = new javax.swing.JTable();
        cbxPlacaVeiculo = new javax.swing.JComboBox<>();
        btnDeletarRegistroVeiculo = new javax.swing.JButton();
        btnGerarExcelVeiculos = new javax.swing.JButton();
        btnAtualizarTabelaVeiculo = new javax.swing.JButton();
        btnBuscarVeiculo = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Listagem de veículos cadastrados");

        lblPlacaVeiculo.setText("Placa do veículo:");

        tblVeiculos.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        tblVeiculos.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Identificador", "Placa", "Modelo", "Kilometragem Atual"
            }
        ));
        jScrollPane1.setViewportView(tblVeiculos);

        cbxPlacaVeiculo.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "EDS-4221" }));

        btnDeletarRegistroVeiculo.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/action_stop.gif"))); // NOI18N
        btnDeletarRegistroVeiculo.setText("Deletar registro de veículo");
        btnDeletarRegistroVeiculo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDeletarRegistroVeiculoActionPerformed(evt);
            }
        });

        btnGerarExcelVeiculos.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/page_up.gif"))); // NOI18N
        btnGerarExcelVeiculos.setText("Gerar Excel dos veículos");
        btnGerarExcelVeiculos.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnGerarExcelVeiculosActionPerformed(evt);
            }
        });

        btnAtualizarTabelaVeiculo.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/action_refresh.gif"))); // NOI18N
        btnAtualizarTabelaVeiculo.setText("Atualizar tabela de veículos");
        btnAtualizarTabelaVeiculo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAtualizarTabelaVeiculoActionPerformed(evt);
            }
        });

        btnBuscarVeiculo.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/8574_16x16.png"))); // NOI18N
        btnBuscarVeiculo.setText("Buscar registro de veículo");
        btnBuscarVeiculo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBuscarVeiculoActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(btnGerarExcelVeiculos, javax.swing.GroupLayout.PREFERRED_SIZE, 222, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(layout.createSequentialGroup()
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(lblPlacaVeiculo)
                                .addComponent(cbxPlacaVeiculo, javax.swing.GroupLayout.PREFERRED_SIZE, 187, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGap(223, 223, 223)
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(btnAtualizarTabelaVeiculo, javax.swing.GroupLayout.PREFERRED_SIZE, 220, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGroup(layout.createSequentialGroup()
                                    .addComponent(btnBuscarVeiculo, javax.swing.GroupLayout.PREFERRED_SIZE, 220, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 48, Short.MAX_VALUE)
                                    .addComponent(btnDeletarRegistroVeiculo, javax.swing.GroupLayout.PREFERRED_SIZE, 222, javax.swing.GroupLayout.PREFERRED_SIZE))))
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 898, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(23, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(33, 33, 33)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(cbxPlacaVeiculo, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                .addComponent(btnDeletarRegistroVeiculo, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(btnBuscarVeiculo, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGap(27, 27, 27)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(btnAtualizarTabelaVeiculo, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnGerarExcelVeiculos, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(11, 11, 11)
                        .addComponent(lblPlacaVeiculo)))
                .addGap(18, 18, 18)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 210, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(19, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnDeletarRegistroVeiculoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDeletarRegistroVeiculoActionPerformed
        int linha = tblVeiculos.getSelectedRow();
        if (linha == -1) {
            JOptionPane.showMessageDialog(this, "Nenhuma linha selecionada.", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }
        Object identificador = tblVeiculos.getValueAt(linha, 0);
        AlbVeiculoDAO objVeiculoDAO = new AlbVeiculoDAO();
        try {
            boolean veiculoDeletado = objVeiculoDAO.deletarVeiculo((int) identificador);
            if (veiculoDeletado) {
                JOptionPane.showMessageDialog(this, "Veículo deletado com sucesso.", "Sucesso", JOptionPane.INFORMATION_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(this, "Veículo não encontrado.", "Erro", JOptionPane.ERROR_MESSAGE);
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Erro ao tentar deletar o veiculo: " + e.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        } catch (IOException ex) {
            Logger.getLogger(RCBM002srcListagemAcesso.class.getName()).log(Level.SEVERE, null, ex);
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(RCBM002srcListagemAcesso.class.getName()).log(Level.SEVERE, null, ex);
        }
        limparTabela();
        buscaInformacoesVeiculos();
    }//GEN-LAST:event_btnDeletarRegistroVeiculoActionPerformed

    private void btnAtualizarTabelaVeiculoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAtualizarTabelaVeiculoActionPerformed
        buscaInformacoesVeiculos();
    }//GEN-LAST:event_btnAtualizarTabelaVeiculoActionPerformed

    private void btnGerarExcelVeiculosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnGerarExcelVeiculosActionPerformed
        try {
            AlbVeiculoDAO objDao = new AlbVeiculoDAO();
            LinkedList<AlbVeiculoDTO> listaDados = objDao.listarTodosVeiculos();

            if (listaDados.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Não há dados para exportar.");
                return;
            }

            LocalDate dataHoje = LocalDate.now();

            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd_MM_yyyy_HH_mm_ss");
            String dataFormatada = dataHoje.format(formatter);

            String nomeArquivo = "planilhaControleVeiculos_".concat(dataFormatada);
            String filename = "G:/Controle de acesso - Portaria/Planilha de acesso/" + nomeArquivo + ".xls";

            HSSFWorkbook workbook = new HSSFWorkbook();
            HSSFSheet sheet = workbook.createSheet("Planilha_Controle_Veiculo");

            HSSFRow rowHead = sheet.createRow(0);
            String[] colunas = {"Identificador", "Placa", "Kilometragem inicial", "Kilometragem atual",};
            for (int i = 0; i < colunas.length; i++) {
                rowHead.createCell(i).setCellValue(colunas[i]);
            }

            int rowIndex = 1;
            for (AlbVeiculoDTO objeto : listaDados) {
                HSSFRow row = sheet.createRow(rowIndex++);
                row.createCell(0).setCellValue(objeto.getId());
                row.createCell(1).setCellValue(objeto.getPlaca());
                row.createCell(3).setCellValue(objeto.getKMAtualCadastrado());
            }

            try (FileOutputStream fileOut = new FileOutputStream(filename)) {
                workbook.write(fileOut);
            }

            JOptionPane.showMessageDialog(null, "Seu arquivo Excel foi gerado com sucesso!", "Arquivo gerado com sucesso.", JOptionPane.INFORMATION_MESSAGE);
        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(null, "Ocorreu um erro ao gerar o arquivo: " + ex.getMessage());
        }
    }//GEN-LAST:event_btnGerarExcelVeiculosActionPerformed

    public void limparTabela() {
        modeloTabela.setRowCount(0);
    }

    private void buscaInformacoesVeiculos() {
        try {
            limparTabela();
            AlbVeiculoDAO objVeiculoDAO = new AlbVeiculoDAO();
            LinkedList<AlbVeiculoDTO> listaRecebimentos = objVeiculoDAO.listarTodosVeiculos();

            for (AlbVeiculoDTO veiculo : listaRecebimentos) {
                Object[] linha = new Object[]{
                    veiculo.getId(),
                    veiculo.getPlaca(),
                    veiculo.getModelo(),
                    veiculo.getKMAtualCadastrado()
                };

                modeloTabela.addRow(linha);
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Erro ao listar veículos: " + e.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        } catch (IOException ex) {
            Logger.getLogger(RCBM002srcListagemAcesso.class.getName()).log(Level.SEVERE, null, ex);
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(RCBM002srcListagemAcesso.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    private void btnBuscarVeiculoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBuscarVeiculoActionPerformed
        limparTabela();
        AlbVeiculoDAO objVeiculoDAO = new AlbVeiculoDAO();
        try {
            AlbVeiculoDTO objVeiculo = objVeiculoDAO.filtrarVeiculoPelaPlaca(cbxPlacaVeiculo.getSelectedItem().toString());

            if (objVeiculo != null) {
                Object[] linha = new Object[]{
                    objVeiculo.getId(),
                    objVeiculo.getPlaca(),
                    objVeiculo.getModelo(),
                    objVeiculo.getKMAtualCadastrado()
                };
                modeloTabela.addRow(linha);
            } else {
                JOptionPane.showMessageDialog(this, "Veículo não encontrado!", "Aviso", JOptionPane.WARNING_MESSAGE);
            }

        } catch (SQLException ex) {
            Logger.getLogger(RCBM007srcListagemVeiculosCadastrados.class.getName()).log(Level.SEVERE, null, ex);
            JOptionPane.showMessageDialog(this, "Erro ao buscar veículo: " + ex.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
        } catch (IOException ex) {
            Logger.getLogger(RCBM007srcListagemVeiculosCadastrados.class.getName()).log(Level.SEVERE, null, ex);
            JOptionPane.showMessageDialog(this, "Erro de IO: " + ex.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(RCBM007srcListagemVeiculosCadastrados.class.getName()).log(Level.SEVERE, null, ex);
            JOptionPane.showMessageDialog(this, "Erro de classe não encontrada: " + ex.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btnBuscarVeiculoActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAtualizarTabelaVeiculo;
    private javax.swing.JButton btnBuscarVeiculo;
    private javax.swing.JButton btnDeletarRegistroVeiculo;
    private javax.swing.JButton btnGerarExcelVeiculos;
    private javax.swing.JComboBox<String> cbxPlacaVeiculo;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblPlacaVeiculo;
    private javax.swing.JTable tblVeiculos;
    // End of variables declaration//GEN-END:variables
}
