package Screen.Gerencial;

import br.com.alberflex.model.dao.AlbEtiquetaPatrimonioDAO;
import br.com.alberflex.model.dto.AlbEtiquetaPatrimonioDTO;
import java.awt.Color;
import java.awt.Component;
import java.awt.Cursor;
import java.awt.event.KeyEvent;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JFileChooser;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.filechooser.FileNameExtensionFilter;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import org.apache.poi.hssf.usermodel.HSSFRow;
import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;

public class SGER012scrEtiquetaPatrimonio extends javax.swing.JInternalFrame {

    public SGER012scrEtiquetaPatrimonio() {
        initComponents();

    }

    public void CorNaLinha() {
        tbPedido.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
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

        AlbEtiquetaPatrimonioDAO dao = new AlbEtiquetaPatrimonioDAO();
        DefaultTableModel model = (DefaultTableModel) tbPedido.getModel();
        while (model.getRowCount() > 0) {
            model.removeRow(0);
        }
        List<AlbEtiquetaPatrimonioDTO> list = new LinkedList<AlbEtiquetaPatrimonioDTO>();
        list = dao.BuscaOrcamento(Integer.parseInt(txPedido.getText()));
        int id = 1;
        for (int i = 0; i < list.size(); i++) {

            for (int y = 0; y < Integer.parseInt(list.get(i).getQtd_pecas_solic()); y++) {
                model.addRow(new Object[]{
                    id,
                    list.get(i).getNum_pedido(),
                    list.get(i).getNum_sequencia(),
                    list.get(i).getCod_item(),
                    list.get(i).getDen_item(),
                    "",
                    ""
                });
                id = id + 1;
            }
        }
    }

    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel2 = new javax.swing.JPanel();
        jScrollPane2 = new javax.swing.JScrollPane();
        tbPedido = new javax.swing.JTable();
        jPanel3 = new javax.swing.JPanel();
        btnBusca = new javax.swing.JButton();
        txPedido = new javax.swing.JTextField();
        jLabel1 = new javax.swing.JLabel();
        btnExportar = new javax.swing.JButton();
        btnExportar1 = new javax.swing.JButton();
        btnExportar2 = new javax.swing.JButton();

        setBackground(new java.awt.Color(255, 255, 255));
        setClosable(true);
        setTitle("SGER012 - Etiquetas Patrimonio");
        getContentPane().setLayout(null);

        jPanel2.setBackground(new java.awt.Color(208, 224, 246));
        jPanel2.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        jPanel2.setLayout(null);

        tbPedido.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        tbPedido.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "ID", "Pedido", "Seq. Item", "Item", "Descrição", "Nome Pessoa", "Etiq. Patrimonio"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tbPedido.setAutoResizeMode(javax.swing.JTable.AUTO_RESIZE_OFF);
        tbPedido.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        tbPedido.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tbPedidoMouseClicked(evt);
            }
        });
        jScrollPane2.setViewportView(tbPedido);
        if (tbPedido.getColumnModel().getColumnCount() > 0) {
            tbPedido.getColumnModel().getColumn(0).setPreferredWidth(60);
            tbPedido.getColumnModel().getColumn(1).setPreferredWidth(80);
            tbPedido.getColumnModel().getColumn(2).setPreferredWidth(80);
            tbPedido.getColumnModel().getColumn(3).setPreferredWidth(150);
            tbPedido.getColumnModel().getColumn(4).setPreferredWidth(260);
            tbPedido.getColumnModel().getColumn(5).setPreferredWidth(120);
            tbPedido.getColumnModel().getColumn(6).setPreferredWidth(100);
        }

        jPanel2.add(jScrollPane2);
        jScrollPane2.setBounds(10, 10, 870, 380);

        getContentPane().add(jPanel2);
        jPanel2.setBounds(0, 70, 890, 400);

        jPanel3.setBackground(new java.awt.Color(208, 224, 246));
        jPanel3.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        jPanel3.setLayout(null);

        btnBusca.setBackground(new java.awt.Color(255, 255, 255));
        btnBusca.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        btnBusca.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/1408_32x32.png"))); // NOI18N
        btnBusca.setText("Buscar");
        btnBusca.setToolTipText("Consultar Datas Solicitadas");
        btnBusca.setHorizontalAlignment(javax.swing.SwingConstants.LEADING);
        btnBusca.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBuscaActionPerformed(evt);
            }
        });
        jPanel3.add(btnBusca);
        btnBusca.setBounds(160, 20, 150, 40);

        txPedido.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        txPedido.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txPedidoActionPerformed(evt);
            }
        });
        txPedido.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                txPedidoKeyPressed(evt);
            }
            public void keyTyped(java.awt.event.KeyEvent evt) {
                txPedidoKeyTyped(evt);
            }
        });
        jPanel3.add(txPedido);
        txPedido.setBounds(20, 30, 110, 30);

        jLabel1.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel1.setText("Pedido");
        jPanel3.add(jLabel1);
        jLabel1.setBounds(30, 10, 90, 17);

        btnExportar.setBackground(new java.awt.Color(255, 255, 255));
        btnExportar.setFont(new java.awt.Font("Verdana", 1, 12)); // NOI18N
        btnExportar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/4576_32x32.png"))); // NOI18N
        btnExportar.setText("Gravar Lista");
        btnExportar.setToolTipText("Exportar");
        btnExportar.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        btnExportar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnExportarActionPerformed(evt);
            }
        });
        jPanel3.add(btnExportar);
        btnExportar.setBounds(730, 20, 150, 41);

        btnExportar1.setBackground(new java.awt.Color(255, 255, 255));
        btnExportar1.setFont(new java.awt.Font("Verdana", 1, 12)); // NOI18N
        btnExportar1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/excel_img.png"))); // NOI18N
        btnExportar1.setText("Exportar");
        btnExportar1.setToolTipText("Exportar");
        btnExportar1.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        btnExportar1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnExportar1ActionPerformed(evt);
            }
        });
        jPanel3.add(btnExportar1);
        btnExportar1.setBounds(350, 20, 150, 41);

        btnExportar2.setBackground(new java.awt.Color(255, 255, 255));
        btnExportar2.setFont(new java.awt.Font("Verdana", 1, 12)); // NOI18N
        btnExportar2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/excel_img.png"))); // NOI18N
        btnExportar2.setText("Importar");
        btnExportar2.setToolTipText("Exportar");
        btnExportar2.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        btnExportar2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnExportar2ActionPerformed(evt);
            }
        });
        jPanel3.add(btnExportar2);
        btnExportar2.setBounds(540, 20, 150, 41);

        getContentPane().add(jPanel3);
        jPanel3.setBounds(0, 0, 890, 70);

        setBounds(0, 0, 906, 498);
    }// </editor-fold>//GEN-END:initComponents

    private void btnBuscaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBuscaActionPerformed
        if (txPedido.getText().equals("")) {
        } else {
            atulizarTabela();
        }
    }//GEN-LAST:event_btnBuscaActionPerformed

    private void tbPedidoMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tbPedidoMouseClicked

    }//GEN-LAST:event_tbPedidoMouseClicked

    private void btnExportarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnExportarActionPerformed
        if (tbPedido.getRowCount() == -1) {
            JOptionPane.showMessageDialog(this, "Tabela Vazia");
        } else {
            AlbEtiquetaPatrimonioDAO dao = new AlbEtiquetaPatrimonioDAO();
            if (dao.ExisteEssePedidoNaTabela(Integer.parseInt(tbPedido.getValueAt(0, 1).toString()))) {
                int input = JOptionPane.showConfirmDialog(null, "Ja existe registro na tabela de etiqueta de patrimonio para esse pedido, deseja excluir todos os registro e susbtituir com os atuais?");
                if (input == 0) { // 0=yes, 1=no, 2=cancel
                    dao.ExcuirPedidos(Integer.parseInt(tbPedido.getValueAt(1, 1).toString()));
                    for (int i = 0; i < tbPedido.getRowCount(); i++) {
                        if (tbPedido.getValueAt(i, 5).toString().equals("")) {
                        } else {
                            dao.Incluir(tbPedido.getValueAt(i, 1).toString(), tbPedido.getValueAt(i, 2).toString(), tbPedido.getValueAt(i, 3).toString(), tbPedido.getValueAt(i, 5).toString(), tbPedido.getValueAt(i, 6).toString());
                        }
                    }
                    JOptionPane.showMessageDialog(null, "Gravado com Sucesso.");
                }
            } else {
                for (int i = 0; i < tbPedido.getRowCount(); i++) {
                    if (tbPedido.getValueAt(i, 5).toString().equals("")) {
                    } else {
                        dao.Incluir(tbPedido.getValueAt(i, 1).toString(), tbPedido.getValueAt(i, 2).toString(), tbPedido.getValueAt(i, 3).toString(), tbPedido.getValueAt(i, 5).toString(), tbPedido.getValueAt(i, 6).toString());
                    }
                }
                JOptionPane.showMessageDialog(null, "Gravado com Sucesso.");
            }
        }
    }//GEN-LAST:event_btnExportarActionPerformed

    private void txPedidoKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txPedidoKeyPressed
        if (evt.getKeyCode() == KeyEvent.VK_ENTER) {
            atulizarTabela();
        }
    }//GEN-LAST:event_txPedidoKeyPressed

    private void txPedidoKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txPedidoKeyTyped
        char c = evt.getKeyChar();
        //APENAS NUMEROS
        if (Character.isLetter(c)) {//&& c == '.'
            evt.consume();
        }

        //LIMITAR QUANTIDADE DE CARACTER (colocar 1 numero a menos do que voce quer) 3 = 2
        if (txPedido.getText().length() <= 5) {
        } else {
            evt.setKeyChar((char) evt.VK_CLEAR);
        }
    }//GEN-LAST:event_txPedidoKeyTyped

    private void btnExportar1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnExportar1ActionPerformed
        try {
            JFileChooser file = new JFileChooser("C:");
            file.setFileSelectionMode(JFileChooser.FILES_ONLY);
            int xx = file.showSaveDialog(null);
            if (xx == 1) {
                System.out.println("ARQUIVO NAO SELECIONADO");
            } else {
                DefaultTableModel model = (DefaultTableModel) tbPedido.getModel();
                File arquivo = file.getSelectedFile();
                System.out.println(arquivo.getPath());

                // local do arquivo
                String filename = arquivo.getPath() + ".xls";
                HSSFWorkbook workbook = new HSSFWorkbook();
                HSSFSheet sheet = workbook.createSheet("SGER012");
                // criando as linhas
                HSSFRow rowhead = sheet.createRow((short) 0);
                //QUANTIDADE DE COLUNAS DA TABELA
                int QuantidadeDeColunas = 6;
                //"CABEÇALHO"
                for (int i = 0; i < QuantidadeDeColunas + 1; i++) {
                    rowhead.createCell(i).setCellValue(tbPedido.getColumnName(i));
                }
                //"DADOS DA PLANILHA"
                for (int i = 0; i < tbPedido.getRowCount(); i++) {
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
    }//GEN-LAST:event_btnExportar1ActionPerformed

    private void btnExportar2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnExportar2ActionPerformed
        try {
            JFileChooser arquivo = new JFileChooser();
            FileNameExtensionFilter filtroXLS = new FileNameExtensionFilter("xls", "xls");
            arquivo.addChoosableFileFilter(filtroXLS);
            arquivo.setAcceptAllFileFilterUsed(false);
            if (arquivo.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {
                carregarPlanilha(arquivo.getSelectedFile().getAbsolutePath());
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        repaint();
    }//GEN-LAST:event_btnExportar2ActionPerformed

    private void txPedidoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txPedidoActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txPedidoActionPerformed

    private void carregarPlanilha(String arquivo) throws IOException {
        FileInputStream inputStream = new FileInputStream(new File(arquivo));
        HSSFWorkbook workbook = new HSSFWorkbook(inputStream);
        Sheet firstSheet = workbook.getSheet("SGER012");
        Iterator<Row> iterator = firstSheet.iterator();
        int linha = 1;
        String erro = "";
        while (iterator.hasNext()) {
            Row row = iterator.next();
            if (linha > 1) {
                try {
                    //=====.getCellType();======
                    //CELL_TYPE_NUMERIC = 0;
                    //CELL_TYPE_STRING = 1;
                    //CELL_TYPE_FORMULA = 2;
                    //CELL_TYPE_BLANK = 3;
                    //CELL_TYPE_BOOLEAN = 4;
                    //CELL_TYPE_ERROR = 5;
                    String coluna0 = "";
                    String coluna1 = "";
                    String coluna5 = "";
                    String coluna6 = "";
                    if (row.getCell(0).getCellType() == 0) {
                        // coluna0 = Double.toString(row.getCell(0).getNumericCellValue());
                        //BigDecimal ied = new BigDecimal(row.getCell(6).getNumericCellValue()).setScale(2, RoundingMode.HALF_EVEN);
                        Double d = row.getCell(0).getNumericCellValue();
                        int v = d.intValue();
                        coluna0 = Integer.toString(v);
                    }
                    if (row.getCell(1).getCellType() == 0) {
                        // coluna1 = Double.toString(row.getCell(1).getNumericCellValue());
                        Double d = row.getCell(1).getNumericCellValue();
                        int v = d.intValue();
                        coluna1 = Integer.toString(v);
                    }
                    if (row.getCell(5).getCellType() == 0) {
                        //coluna5 = Double.toString(row.getCell(5).getNumericCellValue());
                        Double d = row.getCell(5).getNumericCellValue();
                        int v = d.intValue();
                        coluna5 = Integer.toString(v);
                    }
                    if (row.getCell(6).getCellType() == 0) {
                        //coluna6 = Double.toString(row.getCell(6).getNumericCellValue());
                        Double d = row.getCell(6).getNumericCellValue();
                        int v = d.intValue();
                        coluna6 = Integer.toString(v);
                    }

                    if (row.getCell(0).getCellType() == 1) {
                        coluna0 = row.getCell(0).getStringCellValue().trim();
                    }
                    if (row.getCell(1).getCellType() == 1) {
                        coluna1 = row.getCell(1).getStringCellValue().trim();
                    }
                    if (row.getCell(5).getCellType() == 1) {
                        coluna5 = row.getCell(5).getStringCellValue().trim();
                    }
                    if (row.getCell(6).getCellType() == 1) {
                        coluna6 = row.getCell(6).getStringCellValue().trim();
                    }

                    for (int y = 0; y < tbPedido.getRowCount(); y++) {
                        if (tbPedido.getValueAt(y, 0).toString().trim().equals(coluna0) && tbPedido.getValueAt(y, 1).toString().trim().equals(coluna1)) {
                            tbPedido.setValueAt(coluna5, y, 5);
                            tbPedido.setValueAt(coluna6, y, 6);
                        }
                    }
                } catch (Exception e) {
                    System.out.println(e.getMessage());
                    erro = erro + e.getMessage() + "\n";
                }
            }
            linha++;
        }
        inputStream.close();
        if (erro.equals("")) {
        } else {
            JOptionPane.showMessageDialog(this, erro);
        }
    }
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnBusca;
    private javax.swing.JButton btnExportar;
    private javax.swing.JButton btnExportar1;
    private javax.swing.JButton btnExportar2;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTable tbPedido;
    private javax.swing.JTextField txPedido;
    // End of variables declaration//GEN-END:variables
}
