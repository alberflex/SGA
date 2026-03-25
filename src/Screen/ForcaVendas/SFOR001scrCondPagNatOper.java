package Screen.ForcaVendas;

import br.com.alberflex.model.dao.AlbConsultaForcaVendasDAO;
import br.com.alberflex.model.dto.AlbConsultaItemForcaVendaDTO;
import br.com.alberflex.model.dto.AlbModeloDTO;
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

public class SFOR001scrCondPagNatOper extends javax.swing.JInternalFrame {

    AlbConsultaForcaVendasDAO dao = new AlbConsultaForcaVendasDAO();
    String dados[];

    public SFOR001scrCondPagNatOper() {
        initComponents();

        cxRepre.removeAllItems();

        List<String> list = new LinkedList<String>();
        list = dao.BuscaRepresentante();
        for (int i = 0; i < list.size(); i++) {
            cxRepre.addItem(list.get(i).trim());
        }

        atulizarTabela();
    }

    public void atulizarTabela() {
        String text = cxRepre.getSelectedItem().toString();
        dados = text.split("-");
        System.out.println(dados[0]);
        jTextField1.setText(dados[0]);

        DefaultTableModel modelCondPG = (DefaultTableModel) tbCondPG.getModel();
        while (modelCondPG.getRowCount() > 0) {
            modelCondPG.removeRow(0);
        }
        List<AlbModeloDTO> listCondPg = new LinkedList<AlbModeloDTO>();
        listCondPg = dao.BuscaCondPg();
        for (int i = 0; i < listCondPg.size(); i++) {
            modelCondPG.addRow(new Object[]{
                false,
                listCondPg.get(i).getCodigo(),
                listCondPg.get(i).getDescricao()
            });
        }

        DefaultTableModel modelNatOper = (DefaultTableModel) tbNatOper.getModel();
        while (modelNatOper.getRowCount() > 0) {
            modelNatOper.removeRow(0);
        }
        List<AlbModeloDTO> listNatOper = new LinkedList<AlbModeloDTO>();
        listNatOper = dao.BuscaNatOper();
        for (int i = 0; i < listNatOper.size(); i++) {
            modelNatOper.addRow(new Object[]{
                false,
                listNatOper.get(i).getCodigo(),
                listNatOper.get(i).getDescricao()
            });
        }

        List<String> listaCodPG = new LinkedList<String>();
        listaCodPG = dao.BuscaCondPgSelecionada(dados[0]);
        for (int i = 0; i < listaCodPG.size(); i++) {
            for (int y = 0; y < modelCondPG.getRowCount(); y++) {
                if (modelCondPG.getValueAt(y, 1).toString().trim().equals(listaCodPG.get(i).toString().trim())) {
                    modelCondPG.setValueAt(true, y, 0);
                }
            }
        }

        List<String> listaNatOper = new LinkedList<String>();
        listaNatOper = dao.BuscaNatOperSelecionada(dados[0]);
        for (int i = 0; i < listaNatOper.size(); i++) {
            for (int y = 0; y < modelNatOper.getRowCount(); y++) {
                if (modelNatOper.getValueAt(y, 1).toString().trim().equals(listaNatOper.get(i).toString().trim())) {
                    modelNatOper.setValueAt(true, y, 0);
                }
            }
        }
        if (jCheckBox3.isSelected()) {
            for (int i = 0; i < modelCondPG.getRowCount(); i++) {
                if (modelCondPG.getValueAt(i, 0).equals(false)) {
                    modelCondPG.removeRow(i);
                    i = i - 1;
                }
            }
            for (int i = 0; i < modelNatOper.getRowCount(); i++) {
                if (modelNatOper.getValueAt(i, 0).equals(false)) {
                    modelNatOper.removeRow(i);
                    i = i - 1;
                }
            }
        }
//        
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

        jPanel3 = new javax.swing.JPanel();
        jLabel6 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tbCondPG = new javax.swing.JTable();
        cxRepre = new javax.swing.JComboBox<>();
        jLabel7 = new javax.swing.JLabel();
        btnCadastrar = new javax.swing.JButton();
        jLabel8 = new javax.swing.JLabel();
        jScrollPane2 = new javax.swing.JScrollPane();
        tbNatOper = new javax.swing.JTable();
        btnCadastrar1 = new javax.swing.JButton();
        jCheckBox3 = new javax.swing.JCheckBox();
        jCheckBox1 = new javax.swing.JCheckBox();
        jCheckBox2 = new javax.swing.JCheckBox();
        jTextField1 = new javax.swing.JTextField();

        setBackground(new java.awt.Color(255, 255, 255));
        setClosable(true);
        setTitle("SFOR001 - Cond. Pg / Nat Oper.");
        getContentPane().setLayout(null);

        jPanel3.setBackground(new java.awt.Color(208, 224, 246));
        jPanel3.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        jPanel3.setLayout(null);

        jLabel6.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel6.setText("NAT. OPER.");
        jPanel3.add(jLabel6);
        jLabel6.setBounds(440, 70, 240, 17);

        tbCondPG.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "", "Codigo", "Descrição"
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
        tbCondPG.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        jScrollPane1.setViewportView(tbCondPG);
        if (tbCondPG.getColumnModel().getColumnCount() > 0) {
            tbCondPG.getColumnModel().getColumn(0).setPreferredWidth(10);
            tbCondPG.getColumnModel().getColumn(1).setPreferredWidth(60);
            tbCondPG.getColumnModel().getColumn(2).setPreferredWidth(250);
        }

        jPanel3.add(jScrollPane1);
        jScrollPane1.setBounds(10, 90, 400, 390);

        cxRepre.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        cxRepre.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                cxRepreItemStateChanged(evt);
            }
        });
        cxRepre.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cxRepreActionPerformed(evt);
            }
        });
        jPanel3.add(cxRepre);
        cxRepre.setBounds(10, 30, 820, 30);

        jLabel7.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel7.setText("REPRESENTANTE:");
        jPanel3.add(jLabel7);
        jLabel7.setBounds(20, 10, 240, 17);

        btnCadastrar.setBackground(new java.awt.Color(255, 255, 255));
        btnCadastrar.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        btnCadastrar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/7881_32x32.png"))); // NOI18N
        btnCadastrar.setText("Gravar");
        btnCadastrar.setToolTipText("Consultar Datas Solicitadas");
        btnCadastrar.setHorizontalAlignment(javax.swing.SwingConstants.LEADING);
        btnCadastrar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCadastrarActionPerformed(evt);
            }
        });
        jPanel3.add(btnCadastrar);
        btnCadastrar.setBounds(270, 480, 140, 40);

        jLabel8.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel8.setText("COND. PAGAMENTO");
        jPanel3.add(jLabel8);
        jLabel8.setBounds(20, 70, 240, 17);

        tbNatOper.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "", "Codigo", "Descrição"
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
        jScrollPane2.setViewportView(tbNatOper);
        if (tbNatOper.getColumnModel().getColumnCount() > 0) {
            tbNatOper.getColumnModel().getColumn(0).setResizable(false);
            tbNatOper.getColumnModel().getColumn(0).setPreferredWidth(10);
            tbNatOper.getColumnModel().getColumn(1).setPreferredWidth(60);
            tbNatOper.getColumnModel().getColumn(2).setPreferredWidth(250);
        }

        jPanel3.add(jScrollPane2);
        jScrollPane2.setBounds(430, 90, 400, 390);

        btnCadastrar1.setBackground(new java.awt.Color(255, 255, 255));
        btnCadastrar1.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        btnCadastrar1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/7881_32x32.png"))); // NOI18N
        btnCadastrar1.setText("Gravar");
        btnCadastrar1.setToolTipText("Consultar Datas Solicitadas");
        btnCadastrar1.setHorizontalAlignment(javax.swing.SwingConstants.LEADING);
        btnCadastrar1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCadastrar1ActionPerformed(evt);
            }
        });
        jPanel3.add(btnCadastrar1);
        btnCadastrar1.setBounds(690, 480, 140, 40);

        jCheckBox3.setText("Mostrar os Vazios");
        jCheckBox3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jCheckBox3ActionPerformed(evt);
            }
        });
        jPanel3.add(jCheckBox3);
        jCheckBox3.setBounds(700, 10, 130, 23);

        getContentPane().add(jPanel3);
        jPanel3.setBounds(0, 0, 840, 530);

        jCheckBox1.setText("Selecionar Todos");
        jCheckBox1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jCheckBox1ActionPerformed(evt);
            }
        });
        getContentPane().add(jCheckBox1);
        jCheckBox1.setBounds(860, 40, 120, 23);

        jCheckBox2.setText("Selecionar Todos");
        jCheckBox2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jCheckBox2ActionPerformed(evt);
            }
        });
        getContentPane().add(jCheckBox2);
        jCheckBox2.setBounds(860, 130, 130, 23);

        jTextField1.setText("jTextField1");
        getContentPane().add(jTextField1);
        jTextField1.setBounds(880, 70, 59, 20);

        setBounds(0, 0, 856, 560);
    }// </editor-fold>//GEN-END:initComponents

    private void btnCadastrarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCadastrarActionPerformed

        dao.DeletarCodPag(dados[0]);
        for (int i = 0; i < tbCondPG.getRowCount(); i++) {
            if (tbCondPG.getValueAt(i, 0) == null || tbCondPG.getValueAt(i, 0).equals(false)) {
            } else {
                dao.InsertCodPag(dados[0], tbCondPG.getValueAt(i, 1).toString());
            }
        }
        atulizarTabela();
        JOptionPane.showMessageDialog(null, "Gravado Com Sucesso.");

    }//GEN-LAST:event_btnCadastrarActionPerformed

    private void jCheckBox1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jCheckBox1ActionPerformed
        for (int i = 0; i < tbCondPG.getRowCount(); i++) {
            if (tbCondPG.getValueAt(i, 0) == null || tbCondPG.getValueAt(i, 0).equals(false)) {
                tbCondPG.setValueAt(true, i, 0);
            } else {
                tbCondPG.setValueAt(false, i, 0);
            }
        }
    }//GEN-LAST:event_jCheckBox1ActionPerformed

    private void btnCadastrar1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCadastrar1ActionPerformed
         dao.DeletarNatOper(dados[0]);
        for (int i = 0; i < tbNatOper.getRowCount(); i++) {
            if (tbNatOper.getValueAt(i, 0) == null || tbNatOper.getValueAt(i, 0).equals(false)) {
            } else {
                dao.InsertNatOper(dados[0], tbNatOper.getValueAt(i, 1).toString());
            }
        }
        atulizarTabela();
        JOptionPane.showMessageDialog(null, "Gravado Com Sucesso.");
    }//GEN-LAST:event_btnCadastrar1ActionPerformed

    private void jCheckBox2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jCheckBox2ActionPerformed
        for (int i = 0; i < tbNatOper.getRowCount(); i++) {
            if (tbNatOper.getValueAt(i, 0) == null || tbNatOper.getValueAt(i, 0).equals(false)) {
                tbNatOper.setValueAt(true, i, 0);
            } else {
                tbNatOper.setValueAt(false, i, 0);
            }
        }
    }//GEN-LAST:event_jCheckBox2ActionPerformed

    private void cxRepreItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_cxRepreItemStateChanged
        atulizarTabela();
    }//GEN-LAST:event_cxRepreItemStateChanged

    private void cxRepreActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cxRepreActionPerformed

    }//GEN-LAST:event_cxRepreActionPerformed

    private void jCheckBox3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jCheckBox3ActionPerformed
        atulizarTabela();
    }//GEN-LAST:event_jCheckBox3ActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnCadastrar;
    private javax.swing.JButton btnCadastrar1;
    private javax.swing.JComboBox<String> cxRepre;
    private javax.swing.JCheckBox jCheckBox1;
    private javax.swing.JCheckBox jCheckBox2;
    private javax.swing.JCheckBox jCheckBox3;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTextField jTextField1;
    private javax.swing.JTable tbCondPG;
    private javax.swing.JTable tbNatOper;
    // End of variables declaration//GEN-END:variables
}
