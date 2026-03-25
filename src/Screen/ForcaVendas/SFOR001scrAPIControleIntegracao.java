package Screen.ForcaVendas;

import br.com.alberflex.model.dao.AlbConsultaForcaVendasDAO;
import br.com.alberflex.model.dao.AlbControleIntegracaoDAO;
import br.com.alberflex.model.dto.AlbConsultaItemForcaVendaDTO;
import br.com.alberflex.model.dto.AlbControleIntegracaoDTO;
import java.awt.Color;
import java.awt.Component;
import java.awt.Cursor;
import java.awt.event.KeyEvent;
import java.io.File;
import java.io.FileOutputStream;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.util.LinkedList;
import java.util.List;
import javax.swing.JFileChooser;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import org.apache.poi.hssf.usermodel.HSSFRow;
import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;

public class SFOR001scrAPIControleIntegracao extends javax.swing.JInternalFrame {

    AlbControleIntegracaoDAO dao = new AlbControleIntegracaoDAO();

    public SFOR001scrAPIControleIntegracao() {
        initComponents();
        pkEntidade.grabFocus();
    }

    public void CorNaLinha() {
        tbAPI.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
                JLabel label = (JLabel) super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                Color c1 = table.getBackground();
                Color c2 = Color.BLACK;  //COR DA FONTE
                Object ck = table.getValueAt(row, 4).toString().trim();
//                if (ck.equals("OK")){ 
//                    c1 = new Color(154,255,154); //verde claro
//                    //c2 = new Color(0,110,0);
//                }
                if (isSelected) {
                    c1 = new Color(72, 118, 255);
                    c2 = Color.WHITE;
                }
                label.setForeground(c2); //COR DA FONTE
                label.setBackground(c1); //COR ATRAZ DA FONTE
                return label;
            }
        });
    }

    public void atulizarTabela() {

        DefaultTableModel model = (DefaultTableModel) tbAPI.getModel();
        while (model.getRowCount() > 0) {
            model.removeRow(0);
        }
        List<AlbControleIntegracaoDTO> ListaFOR = new LinkedList<AlbControleIntegracaoDTO>();
        ListaFOR = dao.Busca(maxLinha.getText(), pkEntidade.getText(), cbEntidade.getSelectedItem().toString(), cbOpera.getSelectedItem().toString(), cbIntegra.getSelectedItem().toString(), cxFluxo.getSelectedItem().toString());
        for (int i = 0; i < ListaFOR.size(); i++) {
            model.addRow(new Object[]{
                ListaFOR.get(i).getId(),
                ListaFOR.get(i).getCod_empresa(),
                ListaFOR.get(i).getEntidade(),
                ListaFOR.get(i).getPk_entidade(),
                ListaFOR.get(i).getOperacao(),
                ListaFOR.get(i).getIntegr_processada(),
                ListaFOR.get(i).getFluxo_entrada_saida(),
                ListaFOR.get(i).getId_ploomes(),
                ListaFOR.get(i).getData_registro()
            });
        }
    }

    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel2 = new javax.swing.JPanel();
        jScrollPane2 = new javax.swing.JScrollPane();
        tbAPI = new javax.swing.JTable();
        jPanel3 = new javax.swing.JPanel();
        btnExportar = new javax.swing.JButton();
        jLabel2 = new javax.swing.JLabel();
        pkEntidade = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        cbOpera = new javax.swing.JComboBox<>();
        cbEntidade = new javax.swing.JComboBox<>();
        jLabel5 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        cbIntegra = new javax.swing.JComboBox<>();
        btnBusca = new javax.swing.JButton();
        cxFluxo = new javax.swing.JComboBox<>();
        jLabel8 = new javax.swing.JLabel();
        btnBusca2 = new javax.swing.JButton();
        jLabel6 = new javax.swing.JLabel();
        maxLinha = new javax.swing.JTextField();
        btnCancela = new javax.swing.JButton();
        btnOK = new javax.swing.JButton();
        btnBusca1 = new javax.swing.JButton();

        setBackground(new java.awt.Color(255, 255, 255));
        setClosable(true);
        setTitle("SFOR001 - Consulta Orçamento Força de Vendas");
        getContentPane().setLayout(null);

        jPanel2.setBackground(new java.awt.Color(208, 224, 246));
        jPanel2.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        jPanel2.setLayout(null);

        tbAPI.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        tbAPI.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "id", "Empresa", "Entidade", "Pk_entidade", "Operacao", "Processada", "Fluxo", "IdPlumes", "Data"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tbAPI.setAutoResizeMode(javax.swing.JTable.AUTO_RESIZE_OFF);
        tbAPI.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        jScrollPane2.setViewportView(tbAPI);
        if (tbAPI.getColumnModel().getColumnCount() > 0) {
            tbAPI.getColumnModel().getColumn(0).setMinWidth(60);
            tbAPI.getColumnModel().getColumn(0).setMaxWidth(60);
            tbAPI.getColumnModel().getColumn(1).setMinWidth(80);
            tbAPI.getColumnModel().getColumn(1).setMaxWidth(80);
            tbAPI.getColumnModel().getColumn(2).setMinWidth(120);
            tbAPI.getColumnModel().getColumn(2).setMaxWidth(120);
            tbAPI.getColumnModel().getColumn(3).setMinWidth(160);
            tbAPI.getColumnModel().getColumn(3).setMaxWidth(160);
            tbAPI.getColumnModel().getColumn(4).setMinWidth(100);
            tbAPI.getColumnModel().getColumn(4).setMaxWidth(100);
            tbAPI.getColumnModel().getColumn(5).setMinWidth(100);
            tbAPI.getColumnModel().getColumn(5).setMaxWidth(100);
            tbAPI.getColumnModel().getColumn(6).setMinWidth(100);
            tbAPI.getColumnModel().getColumn(6).setMaxWidth(100);
            tbAPI.getColumnModel().getColumn(7).setMinWidth(100);
            tbAPI.getColumnModel().getColumn(7).setMaxWidth(100);
            tbAPI.getColumnModel().getColumn(8).setMinWidth(150);
            tbAPI.getColumnModel().getColumn(8).setMaxWidth(150);
        }

        jPanel2.add(jScrollPane2);
        jScrollPane2.setBounds(10, 10, 970, 480);

        getContentPane().add(jPanel2);
        jPanel2.setBounds(0, 70, 990, 490);

        jPanel3.setBackground(new java.awt.Color(208, 224, 246));
        jPanel3.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        jPanel3.setLayout(null);

        btnExportar.setBackground(new java.awt.Color(255, 255, 255));
        btnExportar.setFont(new java.awt.Font("Verdana", 1, 12)); // NOI18N
        btnExportar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/excel_img.png"))); // NOI18N
        btnExportar.setToolTipText("Exportar");
        btnExportar.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        btnExportar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnExportarActionPerformed(evt);
            }
        });
        jPanel3.add(btnExportar);
        btnExportar.setBounds(920, 20, 60, 40);

        jLabel2.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel2.setText("PK Entidade");
        jPanel3.add(jLabel2);
        jLabel2.setBounds(150, 10, 130, 17);

        pkEntidade.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        pkEntidade.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                pkEntidadeActionPerformed(evt);
            }
        });
        pkEntidade.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                pkEntidadeKeyPressed(evt);
            }
        });
        jPanel3.add(pkEntidade);
        pkEntidade.setBounds(140, 30, 140, 30);

        jLabel4.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel4.setText("Operacão");
        jPanel3.add(jLabel4);
        jLabel4.setBounds(300, 10, 70, 17);

        cbOpera.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        cbOpera.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "todos", "Alterar", "Inserir", "Deletar" }));
        jPanel3.add(cbOpera);
        cbOpera.setBounds(290, 30, 100, 30);

        cbEntidade.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        cbEntidade.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "todos", "item", "clientes", "pedidos" }));
        jPanel3.add(cbEntidade);
        cbEntidade.setBounds(10, 30, 120, 30);

        jLabel5.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel5.setText("Entidade");
        jPanel3.add(jLabel5);
        jLabel5.setBounds(10, 10, 70, 17);

        jLabel7.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel7.setText("Integra");
        jPanel3.add(jLabel7);
        jLabel7.setBounds(410, 10, 70, 17);

        cbIntegra.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        cbIntegra.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "todos", "S", "N" }));
        jPanel3.add(cbIntegra);
        cbIntegra.setBounds(400, 30, 90, 30);

        btnBusca.setBackground(new java.awt.Color(255, 255, 255));
        btnBusca.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        btnBusca.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/1408_32x32.png"))); // NOI18N
        btnBusca.setToolTipText("Consultar Datas Solicitadas");
        btnBusca.setHorizontalAlignment(javax.swing.SwingConstants.LEADING);
        btnBusca.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBuscaActionPerformed(evt);
            }
        });
        jPanel3.add(btnBusca);
        btnBusca.setBounds(600, 20, 60, 40);

        cxFluxo.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        cxFluxo.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "todos", "E", "S" }));
        jPanel3.add(cxFluxo);
        cxFluxo.setBounds(500, 30, 90, 30);

        jLabel8.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel8.setText("Fluxo");
        jPanel3.add(jLabel8);
        jLabel8.setBounds(510, 10, 70, 17);

        btnBusca2.setBackground(new java.awt.Color(255, 255, 255));
        btnBusca2.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        btnBusca2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/1588_32x32.png"))); // NOI18N
        btnBusca2.setToolTipText("Consultar Datas Solicitadas");
        btnBusca2.setHorizontalAlignment(javax.swing.SwingConstants.LEADING);
        btnBusca2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBusca2ActionPerformed(evt);
            }
        });
        jPanel3.add(btnBusca2);
        btnBusca2.setBounds(670, 20, 65, 40);

        jLabel6.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        jLabel6.setText("Linha:");
        jPanel3.add(jLabel6);
        jLabel6.setBounds(860, 0, 40, 20);

        maxLinha.setFont(new java.awt.Font("Tahoma", 0, 10)); // NOI18N
        maxLinha.setText("1000");
        maxLinha.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                maxLinhaActionPerformed(evt);
            }
        });
        maxLinha.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                maxLinhaKeyPressed(evt);
            }
        });
        jPanel3.add(maxLinha);
        maxLinha.setBounds(900, 0, 70, 20);

        btnCancela.setBackground(new java.awt.Color(255, 255, 255));
        btnCancela.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        btnCancela.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/7694_32x32.png"))); // NOI18N
        btnCancela.setToolTipText("Consultar Datas Solicitadas");
        btnCancela.setHorizontalAlignment(javax.swing.SwingConstants.LEADING);
        btnCancela.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCancelaActionPerformed(evt);
            }
        });
        jPanel3.add(btnCancela);
        btnCancela.setBounds(760, 20, 65, 40);

        btnOK.setBackground(new java.awt.Color(255, 255, 255));
        btnOK.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        btnOK.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/7881_32x32.png"))); // NOI18N
        btnOK.setToolTipText("Consultar Datas Solicitadas");
        btnOK.setHorizontalAlignment(javax.swing.SwingConstants.LEADING);
        btnOK.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnOKActionPerformed(evt);
            }
        });
        jPanel3.add(btnOK);
        btnOK.setBounds(830, 20, 65, 40);

        getContentPane().add(jPanel3);
        jPanel3.setBounds(0, 0, 990, 70);

        btnBusca1.setBackground(new java.awt.Color(255, 255, 255));
        btnBusca1.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        btnBusca1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/7694_32x32.png"))); // NOI18N
        btnBusca1.setToolTipText("Consultar Datas Solicitadas");
        btnBusca1.setHorizontalAlignment(javax.swing.SwingConstants.LEADING);
        btnBusca1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBusca1ActionPerformed(evt);
            }
        });
        getContentPane().add(btnBusca1);
        btnBusca1.setBounds(1030, 10, 65, 40);

        setBounds(0, 0, 1007, 589);
    }// </editor-fold>//GEN-END:initComponents

    private void btnExportarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnExportarActionPerformed
        try {
            JFileChooser file = new JFileChooser("C:");
            file.setFileSelectionMode(JFileChooser.FILES_ONLY);
            int xx = file.showSaveDialog(null);
            if (xx == 1) {
                System.out.println("ARQUIVO NAO SELECIONADO");
            } else {
                DefaultTableModel model = (DefaultTableModel) tbAPI.getModel();
                File arquivo = file.getSelectedFile();
                System.out.println(arquivo.getPath());

                // local do arquivo
                String filename = arquivo.getPath() + ".xls";
                HSSFWorkbook workbook = new HSSFWorkbook();
                HSSFSheet sheet = workbook.createSheet("SFOR001 - Itens");
                // criando as linhas
                HSSFRow rowhead = sheet.createRow((short) 0);
                //QUANTIDADE DE COLUNAS DA TABELA
                int QuantidadeDeColunas = 8;
                //"CABEÇALHO"
                for (int i = 0; i < QuantidadeDeColunas + 1; i++) {
                    rowhead.createCell(i).setCellValue(tbAPI.getColumnName(i));
                }
                //"DADOS DA PLANILHA"
                for (int i = 0; i < tbAPI.getRowCount(); i++) {
                    HSSFRow row = sheet.createRow((short) i + 1);
                    for (int p = 0; p < QuantidadeDeColunas + 1; p++) {
                        row.createCell(p).setCellValue(model.getValueAt(i, p).toString());
                    }
                }
                FileOutputStream fileOut = new FileOutputStream(filename);
                workbook.write(fileOut);

                fileOut.close();
                JOptionPane.showMessageDialog(this, "Seu arquivo excel foi gerado!");
            }
        } catch (Exception ex) {
            System.out.println(ex);
        }
    }//GEN-LAST:event_btnExportarActionPerformed

    private void pkEntidadeKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_pkEntidadeKeyPressed
        if (evt.getKeyCode() == KeyEvent.VK_ENTER) {
            atulizarTabela();
        }
    }//GEN-LAST:event_pkEntidadeKeyPressed

    private void btnBuscaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBuscaActionPerformed
        atulizarTabela();
    }//GEN-LAST:event_btnBuscaActionPerformed

    private void pkEntidadeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_pkEntidadeActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_pkEntidadeActionPerformed

    private void maxLinhaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_maxLinhaActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_maxLinhaActionPerformed

    private void maxLinhaKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_maxLinhaKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_maxLinhaKeyPressed

    private void btnBusca1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBusca1ActionPerformed
        if (tbAPI.getSelectedRow() == -1) {
        } else {
            int input = JOptionPane.showConfirmDialog(null, "Deseja Deletar esta linha?");
            if (input == 0) { // 0=yes, 1=no, 2=cancel
                dao.Deleta(tbAPI.getValueAt(tbAPI.getSelectedRow(), 0).toString());
                atulizarTabela();
            }
        }
    }//GEN-LAST:event_btnBusca1ActionPerformed

    private void btnBusca2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBusca2ActionPerformed

        if (pkEntidade.getText().equals("")) {
            JOptionPane.showMessageDialog(null, "Informe uma PK_Entidade.");
        } else {
            if (cbEntidade.getSelectedItem().toString().equals("todos")) {
                JOptionPane.showMessageDialog(null, "Informe uma Entidade.");
            } else {
                if (cbOpera.getSelectedItem().toString().equals("todos")) {
                    JOptionPane.showMessageDialog(null, "Informe uma Operação.");
                } else {
                    if (cbIntegra.getSelectedItem().toString().equals("todos")) {
                        JOptionPane.showMessageDialog(null, "Informe uma Integração.");
                    } else {
                        if (cxFluxo.getSelectedItem().toString().equals("todos")) {
                            JOptionPane.showMessageDialog(null, "Informe um Fluxo.");
                        } else {
                            int input = JOptionPane.showConfirmDialog(null, "Deseja Inserir um registro?");
                            if (input == 0) { // 0=yes, 1=no, 2=cancel
                                dao.Insert(cbEntidade.getSelectedItem().toString(), pkEntidade.getText(), cbOpera.getSelectedItem().toString(), cbIntegra.getSelectedItem().toString(), cxFluxo.getSelectedItem().toString());
                                atulizarTabela();
                            }
                        }
                    }
                }
            }
        }

    }//GEN-LAST:event_btnBusca2ActionPerformed

    private void btnCancelaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCancelaActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_btnCancelaActionPerformed

    private void btnOKActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnOKActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_btnOKActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnBusca;
    private javax.swing.JButton btnBusca1;
    private javax.swing.JButton btnBusca2;
    private javax.swing.JButton btnCancela;
    private javax.swing.JButton btnExportar;
    private javax.swing.JButton btnOK;
    private javax.swing.JComboBox<String> cbEntidade;
    private javax.swing.JComboBox<String> cbIntegra;
    private javax.swing.JComboBox<String> cbOpera;
    private javax.swing.JComboBox<String> cxFluxo;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTextField maxLinha;
    private javax.swing.JTextField pkEntidade;
    private javax.swing.JTable tbAPI;
    // End of variables declaration//GEN-END:variables
}
