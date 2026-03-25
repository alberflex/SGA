package Screen.ForcaVendas;

import br.com.alberflex.model.dao.AlbSQLConsulta;
import br.com.alberflex.model.dto.Alb_campos;
import java.awt.Cursor;
import java.io.File;
import java.io.FileOutputStream;
import java.util.LinkedList;
import java.util.List;
import javax.swing.JFileChooser;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableColumn;
import org.apache.poi.hssf.usermodel.HSSFRow;
import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;

public class SSQL001scrConsultaSQL extends javax.swing.JInternalFrame {

    String sql = "";
    AlbSQLConsulta dao = new AlbSQLConsulta();
    List<String> CamposSelecionados = new LinkedList<String>();
    List<String> Where = new LinkedList<String>();
    int indexColuna = 0;

    public SSQL001scrConsultaSQL() {
        initComponents();
    }

    public void atulizarTabela() {
        DefaultTableModel tabelaDados = (DefaultTableModel) tbDados.getModel();
        while (tabelaDados.getRowCount() > 0) {
            tabelaDados.removeRow(0);
        }
        txRow.setText("0");
        List<Alb_campos> Colunas = new LinkedList<Alb_campos>();
        Colunas = dao.BuscaSql(SQL.getText());
        for (int i = 0; i < Colunas.size(); i++) {
            tabelaDados.addRow(new Object[]{
                i + 1,
                Colunas.get(i).getCampo1(),
                Colunas.get(i).getCampo2(),
                Colunas.get(i).getCampo3()
            });
        }
        txRow.setText(Integer.toString(Colunas.size()));
    }

    public void cursorProcessando() {
        Cursor cursor = new Cursor(Cursor.WAIT_CURSOR);
        setCursor(cursor);
    }

    public void cursorNormal() {
        Cursor cursor = new Cursor(Cursor.DEFAULT_CURSOR);
        setCursor(cursor);
    }

    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel3 = new javax.swing.JPanel();
        btnBusca = new javax.swing.JButton();
        jScrollPane2 = new javax.swing.JScrollPane();
        tbDados = new javax.swing.JTable();
        btnExportar = new javax.swing.JButton();
        txRow = new javax.swing.JTextField();
        jLabel7 = new javax.swing.JLabel();
        jScrollPane5 = new javax.swing.JScrollPane();
        SQL = new javax.swing.JTextArea();
        jButton1 = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();

        setBackground(new java.awt.Color(255, 255, 255));
        setClosable(true);
        setTitle("SQL Consulta");
        getContentPane().setLayout(null);

        jPanel3.setBackground(new java.awt.Color(208, 224, 246));
        jPanel3.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        jPanel3.setLayout(null);

        btnBusca.setBackground(new java.awt.Color(255, 255, 255));
        btnBusca.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        btnBusca.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/1408_32x32.png"))); // NOI18N
        btnBusca.setToolTipText("Consultar Datas Solicitadas");
        btnBusca.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBuscaActionPerformed(evt);
            }
        });
        jPanel3.add(btnBusca);
        btnBusca.setBounds(800, 380, 40, 40);

        tbDados.setFont(new java.awt.Font("Tahoma", 1, 10)); // NOI18N
        tbDados.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Linha", "Title 1", "Title 3", "Title 4"
            }
        ));
        tbDados.setAutoResizeMode(javax.swing.JTable.AUTO_RESIZE_OFF);
        tbDados.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        tbDados.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tbDadosMouseClicked(evt);
            }
        });
        jScrollPane2.setViewportView(tbDados);

        jPanel3.add(jScrollPane2);
        jScrollPane2.setBounds(10, 10, 780, 270);

        btnExportar.setBackground(new java.awt.Color(255, 255, 255));
        btnExportar.setFont(new java.awt.Font("Verdana", 1, 12)); // NOI18N
        btnExportar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/excel_img.png"))); // NOI18N
        btnExportar.setToolTipText("Exportar");
        btnExportar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnExportarActionPerformed(evt);
            }
        });
        jPanel3.add(btnExportar);
        btnExportar.setBounds(800, 10, 40, 41);

        txRow.setFont(new java.awt.Font("Tahoma", 1, 10)); // NOI18N
        txRow.setText("0");
        txRow.addCaretListener(new javax.swing.event.CaretListener() {
            public void caretUpdate(javax.swing.event.CaretEvent evt) {
                txRowCaretUpdate(evt);
            }
        });
        txRow.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                txRowKeyPressed(evt);
            }
            public void keyTyped(java.awt.event.KeyEvent evt) {
                txRowKeyTyped(evt);
            }
        });
        jPanel3.add(txRow);
        txRow.setBounds(730, 280, 60, 19);

        jLabel7.setFont(new java.awt.Font("Tahoma", 1, 10)); // NOI18N
        jLabel7.setText("Linha:");
        jPanel3.add(jLabel7);
        jLabel7.setBounds(690, 280, 40, 20);

        SQL.setColumns(20);
        SQL.setRows(5);
        jScrollPane5.setViewportView(SQL);

        jPanel3.add(jScrollPane5);
        jScrollPane5.setBounds(10, 300, 780, 120);

        jButton1.setText("add");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });
        jPanel3.add(jButton1);
        jButton1.setBounds(790, 200, 51, 23);

        jButton2.setText("remove");
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });
        jPanel3.add(jButton2);
        jButton2.setBounds(790, 160, 69, 23);

        getContentPane().add(jPanel3);
        jPanel3.setBounds(0, 0, 850, 430);

        setBounds(0, 0, 865, 454);
    }// </editor-fold>//GEN-END:initComponents

    private void btnBuscaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBuscaActionPerformed
        atulizarTabela();
    }//GEN-LAST:event_btnBuscaActionPerformed

    private void tbDadosMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tbDadosMouseClicked

    }//GEN-LAST:event_tbDadosMouseClicked

    private void btnExportarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnExportarActionPerformed
        try {
            JFileChooser file = new JFileChooser("C:");
            file.setFileSelectionMode(JFileChooser.FILES_ONLY);
            int xx = file.showSaveDialog(null);
            if (xx == 1) {
                System.out.println("ARQUIVO NAO SELECIONADO");
            } else {
                DefaultTableModel model = (DefaultTableModel) tbDados.getModel();
                File arquivo = file.getSelectedFile();
                System.out.println(arquivo.getPath());

                //LOCAL DO ARQUIVO
                String filename = arquivo.getPath() + ".xls";
                HSSFWorkbook workbook = new HSSFWorkbook();
                //NOME DA ABA DO EXCEL
                HSSFSheet sheet = workbook.createSheet("SFOR001 - Orçamento");
                // criando as linhas
                HSSFRow rowhead = sheet.createRow((short) 0);
                //QUANTIDADE DE COLUNAS DA TABELA
                int QuantidadeDeColunas = 39;
                //"CABEÇALHO"
                for (int i = 0; i < QuantidadeDeColunas + 1; i++) {
                    rowhead.createCell(i).setCellValue(tbDados.getColumnName(i));
                }
                //"DADOS DA PLANILHA"
                for (int i = 0; i < tbDados.getRowCount(); i++) {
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

    private void txRowCaretUpdate(javax.swing.event.CaretEvent evt) {//GEN-FIRST:event_txRowCaretUpdate
        // TODO add your handling code here:
    }//GEN-LAST:event_txRowCaretUpdate

    private void txRowKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txRowKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_txRowKeyPressed

    private void txRowKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txRowKeyTyped

    }//GEN-LAST:event_txRowKeyTyped

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        DefaultTableModel model = (DefaultTableModel) tbDados.getModel();
        TableColumn col = new TableColumn(1);
        tbDados.addColumn(col);
    }//GEN-LAST:event_jButton1ActionPerformed

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed

        for (int i = 0; i < tbDados.getColumnCount(); i++) {
            if (tbDados.getColumnCount() == 0) {
                System.out.println("www");
            } else {
                DefaultTableModel model = (DefaultTableModel) tbDados.getModel();
                TableColumn col = tbDados.getColumnModel().getColumn(tbDados.getColumnCount() - 1);
                tbDados.removeColumn(col);
            }
        }
    }//GEN-LAST:event_jButton2ActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTextArea SQL;
    private javax.swing.JButton btnBusca;
    private javax.swing.JButton btnExportar;
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane5;
    private javax.swing.JTable tbDados;
    private javax.swing.JTextField txRow;
    // End of variables declaration//GEN-END:variables
}
