package Screen.SegurancaTrabalho;

import API.sysVariaveis;
import br.com.alberflex.model.dao.AlbControleVeiculoDAO;
import br.com.alberflex.model.dao.AlbVeiculoDAO;
import br.com.alberflex.model.dto.AlbControleVeiculosDTO;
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
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.Date;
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
public class RCBM005srcListagemVeiculos extends javax.swing.JFrame {

    private RCBM006srcCadastrarVeiculos formularioVeiculo;
    private RCBM005srcListagemVeiculos listagemVeiculosCadastradosInstancia;

    String[] colunas = {
        "Identificador",
        "Placa",
        "Data solic.",
        "Hor. Saida",
        "KM Inicial",
        "Data chega.",
        "KM Final",
        "Nome resp.",
        "Nome liber.",};

    DefaultTableModel modeloTabela = new DefaultTableModel(colunas, 0) {
        @Override
        public boolean isCellEditable(int row, int column) {
            return false;
        }
    };

    public RCBM005srcListagemVeiculos() {
        initComponents();
        centralizaAoMeioDaTelaAoIniciar();
        tblControleVeiculo.setModel(modeloTabela);
        buscaInformacoesVeiculos();
        trocaCoresTabela();
        verificaPrivilegios();
        selecionaDataHoje();
        carregaPlacasVeiculos();

        editarInformacoesControleVeiculo();
    }

    public RCBM006srcCadastrarVeiculos getFormularioVeiculo() {
        return formularioVeiculo;
    }

    public void setFormularioVeiculo(RCBM006srcCadastrarVeiculos formularioVeiculo) {
        this.formularioVeiculo = formularioVeiculo;
    }

    public RCBM005srcListagemVeiculos getListagemVeiculosCadastradosInstancia() {
        return listagemVeiculosCadastradosInstancia;
    }

    public void setListagemVeiculosCadastradosInstancia(RCBM005srcListagemVeiculos listagemVeiculosCadastradosInstancia) {
        this.listagemVeiculosCadastradosInstancia = listagemVeiculosCadastradosInstancia;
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

    private void selecionaDataHoje() {
        LocalDate localDate1 = LocalDate.now();
        Date date = Date.from(localDate1.atStartOfDay(ZoneId.systemDefault()).toInstant());
        dtDataSolicitacao.setDate(date);
    }

    private void centralizaAoMeioDaTelaAoIniciar() {
        setLocationRelativeTo(null);
    }

    private void trocaCoresTabela() {
        tblControleVeiculo.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value,
                    boolean isSelected, boolean hasFocus,
                    int row, int column) {
                Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);

                Object cellValue = table.getValueAt(row, 5);
                String dataSaida = (cellValue == null) ? "" : cellValue.toString();
                if (dataSaida.isEmpty()) {
                    c.setForeground(new Color(139, 0, 0));
                } else {
                    c.setForeground(new Color(0, 100, 0));
                }
                return c;
            }
        });
    }

    private void editarInformacoesControleVeiculo() {
        tblControleVeiculo.addMouseListener(new MouseAdapter() {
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

        tblControleVeiculo.addKeyListener(new KeyAdapter() {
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
        int linhaSelecionada = tblControleVeiculo.getSelectedRow();

        if (linhaSelecionada != -1) {
            int identificador = (int) modeloTabela.getValueAt(linhaSelecionada, 0);
            AlbControleVeiculoDAO objDAO = new AlbControleVeiculoDAO();
            AlbControleVeiculosDTO objVeiculo = null;

            try {
                objVeiculo = objDAO.filtrarVeiculoPeloID(identificador);
            } catch (IOException ex) {
                Logger.getLogger(RCBM002srcListagemAcesso.class.getName()).log(Level.SEVERE, null, ex);
            } catch (ClassNotFoundException ex) {
                Logger.getLogger(RCBM002srcListagemAcesso.class.getName()).log(Level.SEVERE, null, ex);
            }

            RCBM004srcFormularioVeiculos instanciaFormulario = RCBM004srcFormularioVeiculos.getInstancia(objVeiculo, true, getListagemVeiculosCadastradosInstancia());
            if (instanciaFormulario == null) {
                instanciaFormulario = new RCBM004srcFormularioVeiculos(objVeiculo, true, getListagemVeiculosCadastradosInstancia());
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
        if (sysVariaveis.getUserGrant("RCBM005") < 4) {
            btnDeletarRegistroVeiculo.setEnabled(false);
            btnGerarExcel.setEnabled(false);
        }
    }

    public void limparTabela() {
        modeloTabela.setRowCount(0);
    }

    private void buscaInformacoesVeiculos() {
        try {
            
            AlbControleVeiculoDAO objVeiculoDAO = new AlbControleVeiculoDAO();
            LinkedList<AlbControleVeiculosDTO> listaRecebimentos = objVeiculoDAO.listarTodosRegistrosVeiculos();
            limparTabela();
            for (AlbControleVeiculosDTO veiculo : listaRecebimentos) {
                Object[] linha = new Object[]{
                    veiculo.getId(),
                    veiculo.getPlaca(),
                    veiculo.getDataSolicitacao(),
                    veiculo.getHorarioSaida(),
                    veiculo.getKmInicialVeiculo(),
                    veiculo.getDataChegada(),
                    veiculo.getKmFinalVeiculo(),
                    veiculo.getNomeResponsavelVeiculo(),
                    veiculo.getNomeResponsavelLiberacao(),};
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

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jDayChooser1 = new com.toedter.calendar.JDayChooser();
        jDayChooser2 = new com.toedter.calendar.JDayChooser();
        jDayChooser3 = new com.toedter.calendar.JDayChooser();
        lblPlacaVeiculo = new javax.swing.JLabel();
        lblDataSolicitacao = new javax.swing.JLabel();
        btnDeletarRegistroVeiculo = new javax.swing.JButton();
        btnAtualizarTabela = new javax.swing.JButton();
        btnBuscarVeiculos1 = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblControleVeiculo = new javax.swing.JTable();
        btnGerarExcel = new javax.swing.JButton();
        cbxFiltroVeiculosUso = new javax.swing.JCheckBox();
        cbxPlacaVeiculo = new javax.swing.JComboBox<>();
        dtDataSolicitacao = new com.toedter.calendar.JDateChooser();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Listagem de E/S de veículos");

        lblPlacaVeiculo.setText("Placa do veículo:");

        lblDataSolicitacao.setText("Data de solicitação:");

        btnDeletarRegistroVeiculo.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/action_stop.gif"))); // NOI18N
        btnDeletarRegistroVeiculo.setText("Deletar registro veículo.");
        btnDeletarRegistroVeiculo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDeletarRegistroVeiculoActionPerformed(evt);
            }
        });

        btnAtualizarTabela.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/action_refresh.gif"))); // NOI18N
        btnAtualizarTabela.setText("Atualizar tabela de veículos.");
        btnAtualizarTabela.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAtualizarTabelaActionPerformed(evt);
            }
        });

        btnBuscarVeiculos1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/8574_16x16.png"))); // NOI18N
        btnBuscarVeiculos1.setText("Buscar veículos.");
        btnBuscarVeiculos1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBuscarVeiculos1ActionPerformed(evt);
            }
        });

        tblControleVeiculo.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        tblControleVeiculo.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Identificador", "Placa ", "Data solicitação", "Horário saída", "KM inicial", "Data devolução", "Horário chegada", "Nome responsável", "Nome liberação"
            }
        ));
        jScrollPane1.setViewportView(tblControleVeiculo);

        btnGerarExcel.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/page_up.gif"))); // NOI18N
        btnGerarExcel.setText("Gerar Excel dos veículos.");
        btnGerarExcel.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnGerarExcelActionPerformed(evt);
            }
        });

        cbxFiltroVeiculosUso.setText("Listar veículos reservados.");
        cbxFiltroVeiculosUso.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cbxFiltroVeiculosUsoActionPerformed(evt);
            }
        });

        cbxPlacaVeiculo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cbxPlacaVeiculoActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(16, 16, 16)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblPlacaVeiculo)
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addGroup(layout.createSequentialGroup()
                                        .addGap(0, 0, Short.MAX_VALUE)
                                        .addComponent(btnGerarExcel, javax.swing.GroupLayout.PREFERRED_SIZE, 229, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addGroup(layout.createSequentialGroup()
                                        .addComponent(cbxPlacaVeiculo, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                        .addGap(195, 195, 195)
                                        .addComponent(btnBuscarVeiculos1, javax.swing.GroupLayout.PREFERRED_SIZE, 229, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                .addGap(41, 41, 41)
                                .addComponent(btnDeletarRegistroVeiculo, javax.swing.GroupLayout.PREFERRED_SIZE, 229, javax.swing.GroupLayout.PREFERRED_SIZE))))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(19, 19, 19)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(cbxFiltroVeiculosUso, javax.swing.GroupLayout.PREFERRED_SIZE, 220, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 850, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(16, 16, 16)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(dtDataSolicitacao, javax.swing.GroupLayout.PREFERRED_SIZE, 159, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(465, 465, 465)
                                .addComponent(btnAtualizarTabela, javax.swing.GroupLayout.PREFERRED_SIZE, 229, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(lblDataSolicitacao))))
                .addContainerGap(20, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(19, 19, 19)
                .addComponent(lblPlacaVeiculo)
                .addGap(5, 5, 5)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(btnBuscarVeiculos1, javax.swing.GroupLayout.DEFAULT_SIZE, 36, Short.MAX_VALUE)
                    .addComponent(btnDeletarRegistroVeiculo, javax.swing.GroupLayout.DEFAULT_SIZE, 36, Short.MAX_VALUE)
                    .addComponent(cbxPlacaVeiculo))
                .addGap(13, 13, 13)
                .addComponent(lblDataSolicitacao)
                .addGap(5, 5, 5)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(btnAtualizarTabela, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(btnGerarExcel, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(dtDataSolicitacao, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(31, 31, 31)
                .addComponent(cbxFiltroVeiculosUso)
                .addGap(18, 18, 18)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 300, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(26, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnAtualizarTabelaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAtualizarTabelaActionPerformed
        buscaInformacoesVeiculos();
    }//GEN-LAST:event_btnAtualizarTabelaActionPerformed

    private void btnDeletarRegistroVeiculoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDeletarRegistroVeiculoActionPerformed
        int linha = tblControleVeiculo.getSelectedRow();
        if (linha == -1) {
            JOptionPane.showMessageDialog(this, "Nenhuma linha selecionada.", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }
        Object identificador = tblControleVeiculo.getValueAt(linha, 0);
        AlbControleVeiculoDAO objVeiculoDAO = new AlbControleVeiculoDAO();
        try {
            boolean veiculoDeletado = objVeiculoDAO.deletarControleVeiculo((int) identificador);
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

    private void btnBuscarVeiculos1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBuscarVeiculos1ActionPerformed
        try {
            boolean checkVeiculosReservados = false;
            checkVeiculosReservados = cbxFiltroVeiculosUso.isSelected();
            String placaSelecionada = cbxPlacaVeiculo.getSelectedItem().toString();
            AlbControleVeiculoDAO objDao = new AlbControleVeiculoDAO();
            LinkedList<AlbControleVeiculosDTO> listaControleVeiculo = objDao.filtraRegistroVeiculos(placaSelecionada, new SimpleDateFormat("dd/MM/yyyy").format(dtDataSolicitacao.getDate()), checkVeiculosReservados);

            if (listaControleVeiculo.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Controle de veículo não encontrado por filtro.", "Alerta", JOptionPane.INFORMATION_MESSAGE);

            } else {
                limparTabela();
                for (AlbControleVeiculosDTO controleVeiculo : listaControleVeiculo) {
                    Object[] linha = new Object[]{
                        controleVeiculo.getId(),
                        controleVeiculo.getPlaca(),
                        controleVeiculo.getDataSolicitacao(),
                        controleVeiculo.getHorarioSaida(),
                        controleVeiculo.getKmInicialVeiculo(),
                        controleVeiculo.getDataChegada(),
                        controleVeiculo.getKmFinalVeiculo(),
                        controleVeiculo.getNomeResponsavelVeiculo(),
                        controleVeiculo.getNomeResponsavelLiberacao()

                    };
                    modeloTabela.addRow(linha);
                }
            }
            cbxPlacaVeiculo.setSelectedIndex(0);
            selecionaDataHoje();
        } catch (IOException ex) {
            Logger.getLogger(RCBM002srcListagemAcesso.class.getName()).log(Level.SEVERE, null, ex);
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(RCBM002srcListagemAcesso.class.getName()).log(Level.SEVERE, null, ex);
        }
    }//GEN-LAST:event_btnBuscarVeiculos1ActionPerformed

    private void cbxFiltroVeiculosUsoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cbxFiltroVeiculosUsoActionPerformed

    }//GEN-LAST:event_cbxFiltroVeiculosUsoActionPerformed

    private void btnGerarExcelActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnGerarExcelActionPerformed
        try {
            AlbControleVeiculoDAO objDao = new AlbControleVeiculoDAO();
            LinkedList<AlbControleVeiculosDTO> listaDados = objDao.listarTodosRegistrosVeiculos();

            if (listaDados.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Não há dados para exportar.");
                return;
            }

            LocalDate dataHoje = LocalDate.now();

            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd_MM_yyyy_HH_mm_ss");
            String dataFormatada = dataHoje.format(formatter);

            String nomeArquivo = "planilhaRegistrosEntradaSaidaVeiculos_".concat(dataFormatada);
            String filename = "G:/Controle de acesso - Portaria/Planilha de acesso/" + nomeArquivo + ".xls";

            HSSFWorkbook workbook = new HSSFWorkbook();
            HSSFSheet sheet = workbook.createSheet("Planilha_Controle_Veiculo_Entrada_Saida");

            HSSFRow rowHead = sheet.createRow(0);
            String[] colunas = {
                "Identificador",
                "Placa",
                "Data solic.",
                "Hor. Saida",
                "KM Inicial",
                "Data chega.",
                "KM Final",
                "Nome resp.",
                "Nome liber.",};

            for (int i = 0; i < colunas.length; i++) {
                rowHead.createCell(i).setCellValue(colunas[i]);
            }

            int rowIndex = 1;
            for (AlbControleVeiculosDTO objeto : listaDados) {
                HSSFRow row = sheet.createRow(rowIndex++);

                row.createCell(0).setCellValue(objeto.getId());
                row.createCell(1).setCellValue(objeto.getPlaca());
                row.createCell(3).setCellValue(objeto.getDataSolicitacao());

                row.createCell(4).setCellValue(objeto.getHorarioSaida());
                row.createCell(5).setCellValue(objeto.getKmInicialVeiculo());
                row.createCell(6).setCellValue(objeto.getDataChegada());

                row.createCell(7).setCellValue(objeto.getKmFinalVeiculo());
                row.createCell(8).setCellValue(objeto.getNomeResponsavelVeiculo());
                row.createCell(9).setCellValue(objeto.getNomeResponsavelLiberacao());
            }
            try (FileOutputStream fileOut = new FileOutputStream(filename)) {
                workbook.write(fileOut);
            }
            JOptionPane.showMessageDialog(null, "Seu arquivo Excel foi gerado com sucesso!", "Arquivo gerado com sucesso.", JOptionPane.INFORMATION_MESSAGE);
        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(null, "Ocorreu um erro ao gerar o arquivo: " + ex.getMessage());
        }
    }//GEN-LAST:event_btnGerarExcelActionPerformed

    private void cbxPlacaVeiculoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cbxPlacaVeiculoActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cbxPlacaVeiculoActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAtualizarTabela;
    private javax.swing.JButton btnBuscarVeiculos1;
    private javax.swing.JButton btnDeletarRegistroVeiculo;
    private javax.swing.JButton btnGerarExcel;
    private javax.swing.JCheckBox cbxFiltroVeiculosUso;
    private javax.swing.JComboBox<String> cbxPlacaVeiculo;
    private com.toedter.calendar.JDateChooser dtDataSolicitacao;
    private com.toedter.calendar.JDayChooser jDayChooser1;
    private com.toedter.calendar.JDayChooser jDayChooser2;
    private com.toedter.calendar.JDayChooser jDayChooser3;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblDataSolicitacao;
    private javax.swing.JLabel lblPlacaVeiculo;
    private javax.swing.JTable tblControleVeiculo;
    // End of variables declaration//GEN-END:variables
}
