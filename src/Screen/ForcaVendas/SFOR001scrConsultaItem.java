package Screen.ForcaVendas;

import br.com.alberflex.model.dao.AlbConsultaForcaVendasDAO;
import br.com.alberflex.model.dto.AlbConsultaItemForcaVendaDTO;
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

public class SFOR001scrConsultaItem extends javax.swing.JInternalFrame {
    String orcamento = "";
    SFOR001scrConsultaOrcamento SFOR001orcamento;
    public SFOR001scrConsultaItem(String orca,SFOR001scrConsultaOrcamento SFOR001) {
        initComponents();
        SFOR001orcamento = SFOR001;
        txOrcamento.setText(orca);
        this.orcamento = orca;
        atulizarTabela();
        SFOR001.cursorNormal();
        SFOR001.bloqueioBotao(true);
        txCodItem.grabFocus();
    }   
    
    public void CorNaLinha(){      
        tbItemOrcamento.setDefaultRenderer(Object.class, new DefaultTableCellRenderer(){           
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
                 if (isSelected){
                        c1 = new Color(72,118,255);
                        c2 = Color.WHITE; 
                 }
                 label.setForeground(c2); //COR DA FONTE
                 label.setBackground(c1); //COR ATRAZ DA FONTE
         return label;      
     }});     
    }
    
     public void atulizarTabela(){     
        AlbConsultaForcaVendasDAO dao = new AlbConsultaForcaVendasDAO(); 
        DefaultTableModel model = (DefaultTableModel) tbItemOrcamento.getModel();
        while (model.getRowCount() > 0) {model.removeRow(0);}   
        List<AlbConsultaItemForcaVendaDTO> list = new LinkedList<AlbConsultaItemForcaVendaDTO>();   
        list = dao.BuscaItensDoOrcamento(txOrcamento.getText(),txCodItem.getText(),txDescItem.getText()); 
          
             DecimalFormat formato = new DecimalFormat("###,###,##0.00");
        String CodigoCompleto = "";
            for (int i = 0; i < list.size(); i++) { 
                CodigoCompleto = list.get(i).getCod_item().toString().trim();
                CodigoCompleto = CodigoCompleto+(list.get(i).getCod_grade_1().toString().trim().equals("")?"":"."+list.get(i).getCod_grade_1().toString().trim());
                CodigoCompleto = CodigoCompleto+(list.get(i).getCod_grade_2().toString().trim().equals("")?"":"."+list.get(i).getCod_grade_2().toString().trim());
                CodigoCompleto = CodigoCompleto+(list.get(i).getCod_grade_3().toString().trim().equals("")?"":"."+list.get(i).getCod_grade_3().toString().trim());
                CodigoCompleto = CodigoCompleto+(list.get(i).getCod_grade_4().toString().trim().equals("")?"":"."+list.get(i).getCod_grade_4().toString().trim());
                CodigoCompleto = CodigoCompleto+(list.get(i).getCod_grade_5().toString().trim().equals("")?"":"."+list.get(i).getCod_grade_5().toString().trim());
                         
                model.addRow(new Object[]{
                    list.get(i).getNum_sequencia(),
                    CodigoCompleto,
                    list.get(i).getDen_item(),
                    list.get(i).getQtd_pecas_solic(),
                    //list.get(i).getPre_unit(),.replace(",", ".")
                    formato.format(new BigDecimal(list.get(i).getPre_unit())),
                    formato.format(new BigDecimal(list.get(i).getQtd_pecas_solic()).multiply(new BigDecimal(list.get(i).getPre_unit())).setScale(2, RoundingMode.HALF_EVEN)),
                    list.get(i).getCod_cla_fisc(),
                    "",
                    "",
                    "",
                    ""
                });
            }

     }
         public void bloqueioBotao(boolean bloquear){
       if(bloquear){
//           chxEstovados.setEnabled(true);
//           chxMoveis.setEnabled(true); 
//           txtPedidos.setEnabled(true);
//           btnBusca.setEnabled(true);
//           btnVerItem.setEnabled(true);  
//           tbPedidosMontagem.setEnabled(true);

       }else{
//           chxEstovados.setEnabled(false);
//           chxMoveis.setEnabled(false); 
//           txtPedidos.setEnabled(false);
//           btnBusca.setEnabled(false);
//           btnVerItem.setEnabled(false);  
//           tbPedidosMontagem.setEnabled(false);
       }
   }
    
        //Altera o curso do mouse para Ampuleta
    public void cursorProcessando() {
        Cursor cursor = new Cursor(Cursor.WAIT_CURSOR);
        setCursor(cursor);
    }

    //Altera o curso do mouse para Seta
    public void cursorNormal() {
        Cursor cursor = new Cursor(Cursor.DEFAULT_CURSOR);
        setCursor(cursor);
    }
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel2 = new javax.swing.JPanel();
        jScrollPane2 = new javax.swing.JScrollPane();
        tbItemOrcamento = new javax.swing.JTable();
        jPanel3 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        txOrcamento = new javax.swing.JTextField();
        btnExportar = new javax.swing.JButton();
        jLabel2 = new javax.swing.JLabel();
        txCodItem = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        txDescItem = new javax.swing.JTextField();
        btnBusca = new javax.swing.JButton();

        setBackground(new java.awt.Color(255, 255, 255));
        setClosable(true);
        setTitle("SFOR001 - Consulta Orçamento Força de Vendas");
        getContentPane().setLayout(null);

        jPanel2.setBackground(new java.awt.Color(208, 224, 246));
        jPanel2.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        jPanel2.setLayout(null);

        tbItemOrcamento.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        tbItemOrcamento.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Seq.", "Codigo Item", "Descrição Item", "Qtd", "Vr. Unt.", "Vr. Total", "NCM"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tbItemOrcamento.setAutoResizeMode(javax.swing.JTable.AUTO_RESIZE_OFF);
        tbItemOrcamento.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        jScrollPane2.setViewportView(tbItemOrcamento);
        if (tbItemOrcamento.getColumnModel().getColumnCount() > 0) {
            tbItemOrcamento.getColumnModel().getColumn(0).setPreferredWidth(60);
            tbItemOrcamento.getColumnModel().getColumn(1).setPreferredWidth(200);
            tbItemOrcamento.getColumnModel().getColumn(2).setPreferredWidth(350);
            tbItemOrcamento.getColumnModel().getColumn(3).setPreferredWidth(70);
            tbItemOrcamento.getColumnModel().getColumn(4).setPreferredWidth(70);
            tbItemOrcamento.getColumnModel().getColumn(5).setPreferredWidth(70);
            tbItemOrcamento.getColumnModel().getColumn(6).setPreferredWidth(90);
        }

        jPanel2.add(jScrollPane2);
        jScrollPane2.setBounds(10, 10, 920, 440);

        getContentPane().add(jPanel2);
        jPanel2.setBounds(0, 120, 940, 460);

        jPanel3.setBackground(new java.awt.Color(208, 224, 246));
        jPanel3.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        jPanel3.setLayout(null);

        jLabel1.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel1.setText("Orçamento");
        jPanel3.add(jLabel1);
        jLabel1.setBounds(30, 10, 90, 17);

        txOrcamento.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        txOrcamento.setEnabled(false);
        jPanel3.add(txOrcamento);
        txOrcamento.setBounds(20, 30, 120, 30);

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
        btnExportar.setBounds(860, 20, 60, 41);

        jLabel2.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel2.setText("Cod. Item");
        jPanel3.add(jLabel2);
        jLabel2.setBounds(160, 10, 110, 17);

        txCodItem.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        txCodItem.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txCodItemActionPerformed(evt);
            }
        });
        txCodItem.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                txCodItemKeyPressed(evt);
            }
        });
        jPanel3.add(txCodItem);
        txCodItem.setBounds(150, 30, 180, 30);

        jLabel3.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel3.setText("Descrição Item");
        jPanel3.add(jLabel3);
        jLabel3.setBounds(350, 10, 110, 17);

        txDescItem.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        txDescItem.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                txDescItemKeyPressed(evt);
            }
        });
        jPanel3.add(txDescItem);
        txDescItem.setBounds(340, 30, 230, 30);

        btnBusca.setBackground(new java.awt.Color(255, 255, 255));
        btnBusca.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        btnBusca.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/1408_32x32.png"))); // NOI18N
        btnBusca.setText("Filtro");
        btnBusca.setToolTipText("Consultar Datas Solicitadas");
        btnBusca.setHorizontalAlignment(javax.swing.SwingConstants.LEADING);
        btnBusca.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBuscaActionPerformed(evt);
            }
        });
        jPanel3.add(btnBusca);
        btnBusca.setBounds(700, 20, 150, 40);

        getContentPane().add(jPanel3);
        jPanel3.setBounds(0, 0, 940, 120);

        setBounds(0, 0, 956, 608);
    }// </editor-fold>//GEN-END:initComponents

    private void btnExportarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnExportarActionPerformed
        try{
            JFileChooser file = new JFileChooser("C:");
            file.setFileSelectionMode(JFileChooser.FILES_ONLY);
            int xx= file.showSaveDialog(null);
            if (xx==1){
                System.out.println("ARQUIVO NAO SELECIONADO");
            }else{
                DefaultTableModel model = (DefaultTableModel) tbItemOrcamento.getModel();
                File arquivo = file.getSelectedFile();
                System.out.println(arquivo.getPath());

                // local do arquivo
                String filename= arquivo.getPath()+".xls" ;
                HSSFWorkbook workbook=new HSSFWorkbook();
                HSSFSheet sheet =  workbook.createSheet("SFOR001 - Itens");
                // criando as linhas
                HSSFRow rowhead =   sheet.createRow((short)0);
                //QUANTIDADE DE COLUNAS DA TABELA
                int QuantidadeDeColunas = 6;
                //"CABEÇALHO"
                for (int i = 0; i < QuantidadeDeColunas + 1; i++) {
                     rowhead.createCell(i).setCellValue(tbItemOrcamento.getColumnName(i));
                }
                //"DADOS DA PLANILHA"
                for (int i = 0; i < tbItemOrcamento.getRowCount(); i++) {
                    HSSFRow row =   sheet.createRow((short)i+1);
                    for (int p = 0; p < QuantidadeDeColunas + 1; p++) {
                        row.createCell(p).setCellValue(model.getValueAt(i, p).toString());
                    }
                }
                FileOutputStream fileOut =  new FileOutputStream(filename);
                workbook.write(fileOut);

                fileOut.close();
                JOptionPane.showMessageDialog(this, "Seu arquivo excel foi gerado!");
            }
        } catch ( Exception ex ) {System.out.println(ex);}
    }//GEN-LAST:event_btnExportarActionPerformed

    private void txCodItemKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txCodItemKeyPressed
        if (evt.getKeyCode()==KeyEvent.VK_ENTER){
            atulizarTabela();
        }
    }//GEN-LAST:event_txCodItemKeyPressed

    private void txDescItemKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txDescItemKeyPressed
        if (evt.getKeyCode()==KeyEvent.VK_ENTER){
            atulizarTabela();
        }
    }//GEN-LAST:event_txDescItemKeyPressed

    private void btnBuscaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBuscaActionPerformed
        atulizarTabela();
    }//GEN-LAST:event_btnBuscaActionPerformed

    private void txCodItemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txCodItemActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txCodItemActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnBusca;
    private javax.swing.JButton btnExportar;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTable tbItemOrcamento;
    private javax.swing.JTextField txCodItem;
    private javax.swing.JTextField txDescItem;
    private javax.swing.JTextField txOrcamento;
    // End of variables declaration//GEN-END:variables
}
