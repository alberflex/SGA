package Screen.ForcaVendas;

import br.com.alberflex.model.dao.AlbConsultaForcaVendasDAO;
import br.com.alberflex.model.dto.AlbConsultaItemForcaVendaDTO;
import br.com.alberflex.model.dto.AlbRepFamiliaDTO;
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

public class SFOR001scrTabelaPreco extends javax.swing.JInternalFrame {

    AlbConsultaForcaVendasDAO dao = new AlbConsultaForcaVendasDAO();

    public SFOR001scrTabelaPreco() {
        initComponents();
        atulizarTabela();
        atulizarTabela2();
        txNome1.grabFocus();
    }

    public void atulizarTabela() {
        DefaultTableModel model = (DefaultTableModel) jTable1.getModel();
        while (model.getRowCount() > 0) {
            model.removeRow(0);
        }

        List<AlbRepFamiliaDTO> list = new LinkedList<AlbRepFamiliaDTO>();
        list = dao.BuscaUsuairo(txCodigo1.getText(), txNome1.getText());
        for (int i = 0; i < list.size(); i++) {
            model.addRow(new Object[]{
                false,
                list.get(i).getCod_usuario(),
                list.get(i).getNom_usuario()
            });
        }

    }

    public void atulizarTabela2() {
        DefaultTableModel model = (DefaultTableModel) jTable2.getModel();
        while (model.getRowCount() > 0) {
            model.removeRow(0);
        }

        List<AlbRepFamiliaDTO> list = new LinkedList<AlbRepFamiliaDTO>();
        list = dao.BuscaUsuairoTabela(txCodigo2.getText(), txNome2.getText());
        for (int i = 0; i < list.size(); i++) {
            model.addRow(new Object[]{
                false,
                list.get(i).getCod_empresa(),
                list.get(i).getCod_usuario(),
                list.get(i).getNom_usuario(),
                list.get(i).getNum_list_preco()
            });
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
        txCodigo2 = new javax.swing.JTextField();
        txNome2 = new javax.swing.JTextField();
        jLabel9 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        jScrollPane2 = new javax.swing.JScrollPane();
        jTable2 = new javax.swing.JTable();
        btnExcluir = new javax.swing.JButton();
        jLabel8 = new javax.swing.JLabel();
        tabelaAtual = new javax.swing.JTextField();
        tabelaNova = new javax.swing.JTextField();
        jLabel11 = new javax.swing.JLabel();
        btnCadastrar1 = new javax.swing.JButton();
        jPanel3 = new javax.swing.JPanel();
        txNome1 = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        txTabela = new javax.swing.JTextField();
        jLabel6 = new javax.swing.JLabel();
        btnCadastrar = new javax.swing.JButton();
        txCodigo1 = new javax.swing.JTextField();
        jLabel5 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        empresa = new javax.swing.JComboBox<>();
        jLabel7 = new javax.swing.JLabel();
        jCheckBox1 = new javax.swing.JCheckBox();

        setBackground(new java.awt.Color(255, 255, 255));
        setClosable(true);
        setTitle("SFOR001 - Tabela Preço");
        getContentPane().setLayout(null);

        jPanel2.setBackground(new java.awt.Color(208, 224, 246));
        jPanel2.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        jPanel2.setLayout(null);

        txCodigo2.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        txCodigo2.addCaretListener(new javax.swing.event.CaretListener() {
            public void caretUpdate(javax.swing.event.CaretEvent evt) {
                txCodigo2CaretUpdate(evt);
            }
        });
        txCodigo2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txCodigo2ActionPerformed(evt);
            }
        });
        txCodigo2.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                txCodigo2KeyPressed(evt);
            }
        });
        jPanel2.add(txCodigo2);
        txCodigo2.setBounds(120, 30, 80, 30);

        txNome2.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        txNome2.addCaretListener(new javax.swing.event.CaretListener() {
            public void caretUpdate(javax.swing.event.CaretEvent evt) {
                txNome2CaretUpdate(evt);
            }
        });
        txNome2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txNome2ActionPerformed(evt);
            }
        });
        txNome2.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                txNome2KeyPressed(evt);
            }
        });
        jPanel2.add(txNome2);
        txNome2.setBounds(210, 30, 170, 30);

        jLabel9.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel9.setText("Nome:");
        jPanel2.add(jLabel9);
        jLabel9.setBounds(220, 10, 70, 17);

        jLabel10.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel10.setText("Usuario:");
        jPanel2.add(jLabel10);
        jLabel10.setBounds(130, 10, 70, 17);

        jTable2.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "", "Empresa", "Usuario", "Nome", "Tabela"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.Boolean.class, java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, java.lang.Object.class
            };
            boolean[] canEdit = new boolean [] {
                true, false, false, false, false
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jTable2.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        jScrollPane2.setViewportView(jTable2);
        if (jTable2.getColumnModel().getColumnCount() > 0) {
            jTable2.getColumnModel().getColumn(0).setPreferredWidth(10);
            jTable2.getColumnModel().getColumn(1).setPreferredWidth(60);
            jTable2.getColumnModel().getColumn(2).setPreferredWidth(60);
            jTable2.getColumnModel().getColumn(3).setPreferredWidth(160);
            jTable2.getColumnModel().getColumn(4).setPreferredWidth(70);
        }

        jPanel2.add(jScrollPane2);
        jScrollPane2.setBounds(10, 70, 460, 260);

        btnExcluir.setBackground(new java.awt.Color(255, 255, 255));
        btnExcluir.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        btnExcluir.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/7694_32x32.png"))); // NOI18N
        btnExcluir.setText("Excluir");
        btnExcluir.setToolTipText("Consultar Datas Solicitadas");
        btnExcluir.setHorizontalAlignment(javax.swing.SwingConstants.LEADING);
        btnExcluir.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnExcluirActionPerformed(evt);
            }
        });
        jPanel2.add(btnExcluir);
        btnExcluir.setBounds(320, 340, 150, 40);

        jLabel8.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel8.setText("Tabela Atual:");
        jPanel2.add(jLabel8);
        jLabel8.setBounds(10, 330, 100, 17);

        tabelaAtual.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        tabelaAtual.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                tabelaAtualKeyPressed(evt);
            }
        });
        jPanel2.add(tabelaAtual);
        tabelaAtual.setBounds(10, 350, 90, 30);

        tabelaNova.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        tabelaNova.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                tabelaNovaKeyPressed(evt);
            }
        });
        jPanel2.add(tabelaNova);
        tabelaNova.setBounds(110, 350, 90, 30);

        jLabel11.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel11.setText("Tabela Nova:");
        jPanel2.add(jLabel11);
        jLabel11.setBounds(110, 330, 100, 17);

        btnCadastrar1.setBackground(new java.awt.Color(255, 255, 255));
        btnCadastrar1.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        btnCadastrar1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/8437_32x32.png"))); // NOI18N
        btnCadastrar1.setToolTipText("Consultar Datas Solicitadas");
        btnCadastrar1.setHorizontalAlignment(javax.swing.SwingConstants.LEADING);
        btnCadastrar1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCadastrar1ActionPerformed(evt);
            }
        });
        jPanel2.add(btnCadastrar1);
        btnCadastrar1.setBounds(210, 340, 60, 40);

        getContentPane().add(jPanel2);
        jPanel2.setBounds(330, 0, 480, 390);

        jPanel3.setBackground(new java.awt.Color(208, 224, 246));
        jPanel3.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        jPanel3.setLayout(null);

        txNome1.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        txNome1.addCaretListener(new javax.swing.event.CaretListener() {
            public void caretUpdate(javax.swing.event.CaretEvent evt) {
                txNome1CaretUpdate(evt);
            }
        });
        txNome1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txNome1ActionPerformed(evt);
            }
        });
        txNome1.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                txNome1KeyPressed(evt);
            }
        });
        jPanel3.add(txNome1);
        txNome1.setBounds(140, 30, 180, 30);

        jLabel4.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel4.setText("Nome:");
        jPanel3.add(jLabel4);
        jLabel4.setBounds(150, 10, 70, 17);

        txTabela.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        txTabela.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                txTabelaKeyPressed(evt);
            }
        });
        jPanel3.add(txTabela);
        txTabela.setBounds(80, 350, 90, 30);

        jLabel6.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel6.setText("Empresa:");
        jPanel3.add(jLabel6);
        jLabel6.setBounds(10, 330, 70, 17);

        btnCadastrar.setBackground(new java.awt.Color(255, 255, 255));
        btnCadastrar.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        btnCadastrar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/7881_32x32.png"))); // NOI18N
        btnCadastrar.setText("Adicionar");
        btnCadastrar.setToolTipText("Consultar Datas Solicitadas");
        btnCadastrar.setHorizontalAlignment(javax.swing.SwingConstants.LEADING);
        btnCadastrar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCadastrarActionPerformed(evt);
            }
        });
        jPanel3.add(btnCadastrar);
        btnCadastrar.setBounds(180, 340, 140, 40);

        txCodigo1.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        txCodigo1.addCaretListener(new javax.swing.event.CaretListener() {
            public void caretUpdate(javax.swing.event.CaretEvent evt) {
                txCodigo1CaretUpdate(evt);
            }
        });
        txCodigo1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txCodigo1ActionPerformed(evt);
            }
        });
        txCodigo1.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                txCodigo1KeyPressed(evt);
            }
        });
        jPanel3.add(txCodigo1);
        txCodigo1.setBounds(50, 30, 80, 30);

        jLabel5.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel5.setText("Usuario:");
        jPanel3.add(jLabel5);
        jLabel5.setBounds(60, 10, 70, 17);

        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "", "Usuario", "Nome"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.Boolean.class, java.lang.Object.class, java.lang.Object.class
            };
            boolean[] canEdit = new boolean [] {
                true, false, false
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jTable1.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        jScrollPane1.setViewportView(jTable1);
        if (jTable1.getColumnModel().getColumnCount() > 0) {
            jTable1.getColumnModel().getColumn(0).setPreferredWidth(10);
            jTable1.getColumnModel().getColumn(1).setPreferredWidth(60);
            jTable1.getColumnModel().getColumn(2).setPreferredWidth(160);
        }

        jPanel3.add(jScrollPane1);
        jScrollPane1.setBounds(10, 70, 310, 260);

        empresa.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        empresa.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "01", "02", "03", "04", "05" }));
        jPanel3.add(empresa);
        empresa.setBounds(10, 350, 60, 30);

        jLabel7.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel7.setText("Tabela:");
        jPanel3.add(jLabel7);
        jLabel7.setBounds(80, 330, 70, 17);

        jCheckBox1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jCheckBox1ActionPerformed(evt);
            }
        });
        jPanel3.add(jCheckBox1);
        jCheckBox1.setBounds(10, 40, 30, 21);

        getContentPane().add(jPanel3);
        jPanel3.setBounds(0, 0, 330, 390);

        setBounds(0, 0, 826, 420);
    }// </editor-fold>//GEN-END:initComponents

    private void btnExcluirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnExcluirActionPerformed

        for (int i = 0; i < jTable2.getRowCount(); i++) {
            if (jTable2.getValueAt(i, 0) == null || jTable2.getValueAt(i, 0).equals(false)) {
            } else {
                dao.DeletarTabelaUsuario(jTable2.getValueAt(i, 1).toString(), jTable2.getValueAt(i, 2).toString(), jTable2.getValueAt(i, 4).toString());
                //JOptionPane.showMessageDialog(this, "Excluido com sucesso.");
            }
        }
        atulizarTabela2();

    }//GEN-LAST:event_btnExcluirActionPerformed

    private void btnCadastrarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCadastrarActionPerformed

        for (int i = 0; i < jTable1.getRowCount(); i++) {
            if (jTable1.getValueAt(i, 0) == null || jTable1.getValueAt(i, 0).equals(false)) {
            } else {
                if (txTabela.getText().equals("")) {
                    JOptionPane.showMessageDialog(this, "Informar Uma tabela tabela.");
                } else {
                    if (dao.ExisteTabelaParaUsuario(empresa.getSelectedItem().toString(), jTable1.getValueAt(i, 1).toString(), txTabela.getText())) {
                    } else {
                        dao.CadastrarTabelaUsuario(empresa.getSelectedItem().toString(), jTable1.getValueAt(i, 1).toString(), txTabela.getText());
                    }
                }
            }
        }
        atulizarTabela2();
    }//GEN-LAST:event_btnCadastrarActionPerformed

    private void txTabelaKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txTabelaKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_txTabelaKeyPressed

    private void txCodigo2KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txCodigo2KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_txCodigo2KeyPressed

    private void txCodigo2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txCodigo2ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txCodigo2ActionPerformed

    private void txCodigo2CaretUpdate(javax.swing.event.CaretEvent evt) {//GEN-FIRST:event_txCodigo2CaretUpdate
        atulizarTabela2();
    }//GEN-LAST:event_txCodigo2CaretUpdate

    private void txNome1KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txNome1KeyPressed
        if (evt.getKeyCode() == KeyEvent.VK_ENTER) {
            atulizarTabela();
        }
    }//GEN-LAST:event_txNome1KeyPressed

    private void txNome1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txNome1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txNome1ActionPerformed

    private void txNome1CaretUpdate(javax.swing.event.CaretEvent evt) {//GEN-FIRST:event_txNome1CaretUpdate
        atulizarTabela();
    }//GEN-LAST:event_txNome1CaretUpdate

    private void txCodigo1CaretUpdate(javax.swing.event.CaretEvent evt) {//GEN-FIRST:event_txCodigo1CaretUpdate
        atulizarTabela();
    }//GEN-LAST:event_txCodigo1CaretUpdate

    private void txCodigo1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txCodigo1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txCodigo1ActionPerformed

    private void txCodigo1KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txCodigo1KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_txCodigo1KeyPressed

    private void txNome2CaretUpdate(javax.swing.event.CaretEvent evt) {//GEN-FIRST:event_txNome2CaretUpdate
        atulizarTabela2();
    }//GEN-LAST:event_txNome2CaretUpdate

    private void txNome2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txNome2ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txNome2ActionPerformed

    private void txNome2KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txNome2KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_txNome2KeyPressed

    private void jCheckBox1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jCheckBox1ActionPerformed
        for (int i = 0; i < jTable1.getRowCount(); i++) {
            if (jTable1.getValueAt(i, 0) == null || jTable1.getValueAt(i, 0).equals(false)) {
                jTable1.setValueAt(true, i, 0);
            } else {
                jTable1.setValueAt(false, i, 0);
            }
        }
    }//GEN-LAST:event_jCheckBox1ActionPerformed

    private void tabelaAtualKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_tabelaAtualKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_tabelaAtualKeyPressed

    private void tabelaNovaKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_tabelaNovaKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_tabelaNovaKeyPressed

    private void btnCadastrar1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCadastrar1ActionPerformed
        int input = JOptionPane.showConfirmDialog(null, "Deseja Trocar todas as tabelas " + tabelaAtual.getText() + " para a nova tabela " + tabelaNova.getText() + "?");
        if (input == 0) { // 0=yes, 1=no, 2=cancel
            dao.TrocarTabela(tabelaAtual.getText(), tabelaNova.getText());
            atulizarTabela2();
            JOptionPane.showMessageDialog(this, "Tabela trocada.");
        }

    }//GEN-LAST:event_btnCadastrar1ActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnCadastrar;
    private javax.swing.JButton btnCadastrar1;
    private javax.swing.JButton btnExcluir;
    private javax.swing.JComboBox<String> empresa;
    private javax.swing.JCheckBox jCheckBox1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTable jTable1;
    private javax.swing.JTable jTable2;
    private javax.swing.JTextField tabelaAtual;
    private javax.swing.JTextField tabelaNova;
    private javax.swing.JTextField txCodigo1;
    private javax.swing.JTextField txCodigo2;
    private javax.swing.JTextField txNome1;
    private javax.swing.JTextField txNome2;
    private javax.swing.JTextField txTabela;
    // End of variables declaration//GEN-END:variables
}
