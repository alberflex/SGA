package Screen.ForcaVendas;

import br.com.alberflex.model.dao.AlbConsultaForcaVendasDAO;
import br.com.alberflex.model.dto.AlbItemEstrutDTO;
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

public class SFOR001scrBuscaEM extends javax.swing.JInternalFrame {

    public SFOR001scrBuscaEM() {
        initComponents();
        CorNaLinha();
        // atulizarTabela();
        txCodItem.grabFocus();

    }

    public void CorNaLinha() {
        tbEM.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
                JLabel label = (JLabel) super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                Color c1 = table.getBackground();
                Color c2 = Color.BLACK;  //COR DA FONTE
                Object qtd = table.getValueAt(row, 1).toString().trim();
                if (qtd.equals(Integer.toString(tbItemGrade.getRowCount()))) {
                    c2 = new Color(16, 133, 16); //verde
                    //c2 = new Color(0,110,0);
                } else {
                    c2 = new Color(204, 0, 0); //vermelho
                }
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
        AlbConsultaForcaVendasDAO dao = new AlbConsultaForcaVendasDAO();
        DefaultTableModel tabela2 = (DefaultTableModel) tbEM.getModel();
        while (tabela2.getRowCount() > 0) {
            tabela2.removeRow(0);
        }

        if (tbItemGrade.getRowCount() == 0) {
            JOptionPane.showMessageDialog(null, "Informe pelomenos 1 item para busca!");
        } else {
            List<AlbItemEstrutDTO> listaStringEM = new LinkedList<AlbItemEstrutDTO>();
            listaStringEM = dao.BuscaPrimeira(tbItemGrade.getValueAt(0, 0).toString(),
                    tbItemGrade.getValueAt(0, 1).toString(),
                    tbItemGrade.getValueAt(0, 2).toString(),
                    tbItemGrade.getValueAt(0, 3).toString(),
                    tbItemGrade.getValueAt(0, 4).toString(),
                    tbItemGrade.getValueAt(0, 5).toString(),
                    tbItemGrade.getValueAt(0, 6).toString());
            for (int ii = 0; ii < listaStringEM.size(); ii++) {
                tabela2.addRow(new Object[]{
                    listaStringEM.get(ii).getItem(),
                    listaStringEM.get(ii).getQtd_item()});

            }
            for (int h = 1; h < tbItemGrade.getRowCount(); h++) {
                for (int i = 0; i < tbEM.getRowCount(); i++) {
                    if (dao.BuscaSegundo(tbItemGrade.getValueAt(h, 0).toString(),
                            tbItemGrade.getValueAt(h, 1).toString(),
                            tbItemGrade.getValueAt(h, 2).toString(),
                            tbItemGrade.getValueAt(h, 3).toString(),
                            tbItemGrade.getValueAt(h, 4).toString(),
                            tbItemGrade.getValueAt(h, 5).toString(),
                            tbItemGrade.getValueAt(h, 6).toString(), tbEM.getValueAt(i, 0).toString())) {
                    } else {
                        tabela2.removeRow(i);
                        i = i - 1;
                    }
                }
            }
                JOptionPane.showMessageDialog(null, "Tabela EM atualizada!");
        }
    }

    public void limparCampos() {
        txCodItem.setText("");
        txGrade1.setText("");
        txGrade2.setText("");
        txGrade3.setText("");
        txGrade4.setText("");
        txGrade5.setText("");
        txQtd.setText("");
    }

    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel2 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tbItemGrade = new javax.swing.JTable();
        jScrollPane3 = new javax.swing.JScrollPane();
        tbEM = new javax.swing.JTable();
        btnBusca = new javax.swing.JButton();
        btnBusca1 = new javax.swing.JButton();
        jPanel3 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        txCodItem = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        txGrade1 = new javax.swing.JTextField();
        txGrade2 = new javax.swing.JTextField();
        jLabel5 = new javax.swing.JLabel();
        txGrade3 = new javax.swing.JTextField();
        jLabel6 = new javax.swing.JLabel();
        txGrade4 = new javax.swing.JTextField();
        jLabel7 = new javax.swing.JLabel();
        txGrade5 = new javax.swing.JTextField();
        jLabel8 = new javax.swing.JLabel();
        txQtd = new javax.swing.JTextField();
        jLabel9 = new javax.swing.JLabel();
        btnBusca2 = new javax.swing.JButton();

        setBackground(new java.awt.Color(255, 255, 255));
        setClosable(true);
        setTitle("SVEN036 - Consulta EM");
        getContentPane().setLayout(null);

        jPanel2.setBackground(new java.awt.Color(208, 224, 246));
        jPanel2.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        jPanel2.setLayout(null);

        tbItemGrade.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        tbItemGrade.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Item", "Grade 1", "Grade 2", "Grade 3", "Grade 4", "Grade 5", "Qtd"
            }
        ));
        tbItemGrade.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        jScrollPane1.setViewportView(tbItemGrade);
        if (tbItemGrade.getColumnModel().getColumnCount() > 0) {
            tbItemGrade.getColumnModel().getColumn(0).setPreferredWidth(115);
            tbItemGrade.getColumnModel().getColumn(1).setPreferredWidth(50);
            tbItemGrade.getColumnModel().getColumn(2).setPreferredWidth(50);
            tbItemGrade.getColumnModel().getColumn(3).setPreferredWidth(50);
            tbItemGrade.getColumnModel().getColumn(4).setPreferredWidth(50);
            tbItemGrade.getColumnModel().getColumn(5).setPreferredWidth(50);
            tbItemGrade.getColumnModel().getColumn(6).setPreferredWidth(50);
        }

        jPanel2.add(jScrollPane1);
        jScrollPane1.setBounds(10, 60, 680, 290);

        tbEM.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        tbEM.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "EM", "Qtd Item"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tbEM.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        jScrollPane3.setViewportView(tbEM);
        if (tbEM.getColumnModel().getColumnCount() > 0) {
            tbEM.getColumnModel().getColumn(0).setPreferredWidth(100);
            tbEM.getColumnModel().getColumn(1).setPreferredWidth(30);
        }

        jPanel2.add(jScrollPane3);
        jScrollPane3.setBounds(700, 60, 210, 290);

        btnBusca.setBackground(new java.awt.Color(255, 255, 255));
        btnBusca.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        btnBusca.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/1408_32x32.png"))); // NOI18N
        btnBusca.setText("Busca EM");
        btnBusca.setToolTipText("Consultar Datas Solicitadas");
        btnBusca.setHorizontalAlignment(javax.swing.SwingConstants.LEADING);
        btnBusca.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBuscaActionPerformed(evt);
            }
        });
        jPanel2.add(btnBusca);
        btnBusca.setBounds(700, 10, 210, 40);

        btnBusca1.setBackground(new java.awt.Color(255, 255, 255));
        btnBusca1.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        btnBusca1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/817_32x32.png"))); // NOI18N
        btnBusca1.setText("Limpar Tabelas");
        btnBusca1.setToolTipText("Consultar Datas Solicitadas");
        btnBusca1.setHorizontalAlignment(javax.swing.SwingConstants.LEADING);
        btnBusca1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBusca1ActionPerformed(evt);
            }
        });
        jPanel2.add(btnBusca1);
        btnBusca1.setBounds(10, 10, 210, 40);

        getContentPane().add(jPanel2);
        jPanel2.setBounds(0, 70, 920, 360);

        jPanel3.setBackground(new java.awt.Color(208, 224, 246));
        jPanel3.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        jPanel3.setLayout(null);

        jLabel2.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel2.setText("Cod. Item");
        jPanel3.add(jLabel2);
        jLabel2.setBounds(20, 10, 110, 17);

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
        txCodItem.setBounds(10, 30, 140, 30);

        jLabel4.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel4.setText("Grade 1");
        jPanel3.add(jLabel4);
        jLabel4.setBounds(170, 10, 70, 17);

        txGrade1.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        txGrade1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txGrade1ActionPerformed(evt);
            }
        });
        txGrade1.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                txGrade1KeyPressed(evt);
            }
        });
        jPanel3.add(txGrade1);
        txGrade1.setBounds(160, 30, 80, 30);

        txGrade2.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        txGrade2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txGrade2ActionPerformed(evt);
            }
        });
        txGrade2.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                txGrade2KeyPressed(evt);
            }
        });
        jPanel3.add(txGrade2);
        txGrade2.setBounds(250, 30, 80, 30);

        jLabel5.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel5.setText("Grade 2");
        jPanel3.add(jLabel5);
        jLabel5.setBounds(260, 10, 70, 17);

        txGrade3.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        txGrade3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txGrade3ActionPerformed(evt);
            }
        });
        txGrade3.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                txGrade3KeyPressed(evt);
            }
        });
        jPanel3.add(txGrade3);
        txGrade3.setBounds(340, 30, 80, 30);

        jLabel6.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel6.setText("Grade 3");
        jPanel3.add(jLabel6);
        jLabel6.setBounds(350, 10, 70, 17);

        txGrade4.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        txGrade4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txGrade4ActionPerformed(evt);
            }
        });
        txGrade4.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                txGrade4KeyPressed(evt);
            }
        });
        jPanel3.add(txGrade4);
        txGrade4.setBounds(430, 30, 80, 30);

        jLabel7.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel7.setText("Grade 4");
        jPanel3.add(jLabel7);
        jLabel7.setBounds(440, 10, 70, 17);

        txGrade5.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        txGrade5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txGrade5ActionPerformed(evt);
            }
        });
        txGrade5.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                txGrade5KeyPressed(evt);
            }
        });
        jPanel3.add(txGrade5);
        txGrade5.setBounds(520, 30, 80, 30);

        jLabel8.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel8.setText("Grade 5");
        jPanel3.add(jLabel8);
        jLabel8.setBounds(530, 10, 70, 17);

        txQtd.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        txQtd.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txQtdActionPerformed(evt);
            }
        });
        txQtd.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                txQtdKeyPressed(evt);
            }
        });
        jPanel3.add(txQtd);
        txQtd.setBounds(610, 30, 80, 30);

        jLabel9.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel9.setText("Qtd");
        jPanel3.add(jLabel9);
        jLabel9.setBounds(620, 10, 70, 17);

        btnBusca2.setBackground(new java.awt.Color(255, 255, 255));
        btnBusca2.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        btnBusca2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/import_file_32x32.png"))); // NOI18N
        btnBusca2.setText("Adicionar na Tabela");
        btnBusca2.setToolTipText("Consultar Datas Solicitadas");
        btnBusca2.setHorizontalAlignment(javax.swing.SwingConstants.LEADING);
        btnBusca2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBusca2ActionPerformed(evt);
            }
        });
        jPanel3.add(btnBusca2);
        btnBusca2.setBounds(700, 20, 210, 40);

        getContentPane().add(jPanel3);
        jPanel3.setBounds(0, 0, 920, 70);

        setBounds(0, 0, 936, 460);
    }// </editor-fold>//GEN-END:initComponents

    private void txCodItemKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txCodItemKeyPressed
        if (evt.getKeyCode() == KeyEvent.VK_ENTER) {
            atulizarTabela();
        }
    }//GEN-LAST:event_txCodItemKeyPressed

    private void btnBuscaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBuscaActionPerformed
        atulizarTabela();
    }//GEN-LAST:event_btnBuscaActionPerformed

    private void txCodItemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txCodItemActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txCodItemActionPerformed

    private void txGrade1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txGrade1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txGrade1ActionPerformed

    private void txGrade1KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txGrade1KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_txGrade1KeyPressed

    private void txGrade2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txGrade2ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txGrade2ActionPerformed

    private void txGrade2KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txGrade2KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_txGrade2KeyPressed

    private void txGrade3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txGrade3ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txGrade3ActionPerformed

    private void txGrade3KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txGrade3KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_txGrade3KeyPressed

    private void txGrade4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txGrade4ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txGrade4ActionPerformed

    private void txGrade4KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txGrade4KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_txGrade4KeyPressed

    private void txGrade5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txGrade5ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txGrade5ActionPerformed

    private void txGrade5KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txGrade5KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_txGrade5KeyPressed

    private void txQtdActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txQtdActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txQtdActionPerformed

    private void txQtdKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txQtdKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_txQtdKeyPressed

    private void btnBusca1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBusca1ActionPerformed

        DefaultTableModel model = (DefaultTableModel) tbItemGrade.getModel();
        while (model.getRowCount() > 0) {
            model.removeRow(0);
        }
        DefaultTableModel model2 = (DefaultTableModel) tbEM.getModel();
        while (model2.getRowCount() > 0) {
            model2.removeRow(0);
        }
    }//GEN-LAST:event_btnBusca1ActionPerformed

    private void btnBusca2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBusca2ActionPerformed
        if (txCodItem.getText().equals("")) {
            JOptionPane.showMessageDialog(null, "Informe um Codigo de Item!");
        } else {
            if (txQtd.getText().equals("")) {
                JOptionPane.showMessageDialog(null, "Informe uma quantidade!");
            } else {
                DefaultTableModel model = (DefaultTableModel) tbItemGrade.getModel();
                model.addRow(new Object[]{
                    txCodItem.getText().trim().toUpperCase(),
                    txGrade1.getText().trim().toUpperCase(),
                    txGrade2.getText().trim().toUpperCase(),
                    txGrade3.getText().trim().toUpperCase(),
                    txGrade4.getText().trim().toUpperCase(),
                    txGrade5.getText().trim().toUpperCase(),
                    txQtd.getText().trim().toUpperCase()
                });
                limparCampos();
            }
        }


    }//GEN-LAST:event_btnBusca2ActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnBusca;
    private javax.swing.JButton btnBusca1;
    private javax.swing.JButton btnBusca2;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JTable tbEM;
    private javax.swing.JTable tbItemGrade;
    private javax.swing.JTextField txCodItem;
    private javax.swing.JTextField txGrade1;
    private javax.swing.JTextField txGrade2;
    private javax.swing.JTextField txGrade3;
    private javax.swing.JTextField txGrade4;
    private javax.swing.JTextField txGrade5;
    private javax.swing.JTextField txQtd;
    // End of variables declaration//GEN-END:variables
}
