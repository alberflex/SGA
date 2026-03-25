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

public class SFOR001scrAutorizadosSteelCase extends javax.swing.JInternalFrame {

    String orcamento = "";
    SFOR001scrConsultaOrcamento SFOR001orcamento;
    AlbConsultaForcaVendasDAO dao = new AlbConsultaForcaVendasDAO();

    public SFOR001scrAutorizadosSteelCase() {
        initComponents();
        atulizarTabela();
        txCodIRepre.grabFocus();
    }

    public void CorNaLinha() {
        tbFamilia.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
                JLabel label = (JLabel) super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                Color c1 = table.getBackground();
                Color c2 = Color.BLACK;  //COR DA FONTE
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
        DefaultTableModel model = (DefaultTableModel) tbFamilia.getModel();
        while (model.getRowCount() > 0) {
            model.removeRow(0);
        }
        List<AlbRepFamiliaDTO> list = new LinkedList<AlbRepFamiliaDTO>();
        list = dao.BuscaFamilia();
        for (int i = 0; i < list.size(); i++) {
            model.addRow(new Object[]{
                list.get(i).getCod_empresa(),
                list.get(i).getCod_repres(),
                list.get(i).getRaz_social(),
                list.get(i).getCod_familia()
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
        jScrollPane2 = new javax.swing.JScrollPane();
        tbFamilia = new javax.swing.JTable();
        jPanel3 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        txCodIRepre = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        txNome = new javax.swing.JTextField();
        jComboBox1 = new javax.swing.JComboBox<>();
        jLabel4 = new javax.swing.JLabel();
        jComboBox2 = new javax.swing.JComboBox<>();
        jLabel5 = new javax.swing.JLabel();
        btnExcluir1 = new javax.swing.JButton();
        btnExcluir = new javax.swing.JButton();

        setBackground(new java.awt.Color(255, 255, 255));
        setClosable(true);
        setTitle("SFOR001 - Consulta Orçamento Força de Vendas");
        getContentPane().setLayout(null);

        jPanel2.setBackground(new java.awt.Color(208, 224, 246));
        jPanel2.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        jPanel2.setLayout(null);

        tbFamilia.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        tbFamilia.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Empresa", "Cod. Repre", "Nome", "Cod. Familia"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, true, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tbFamilia.setAutoResizeMode(javax.swing.JTable.AUTO_RESIZE_OFF);
        tbFamilia.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        jScrollPane2.setViewportView(tbFamilia);
        if (tbFamilia.getColumnModel().getColumnCount() > 0) {
            tbFamilia.getColumnModel().getColumn(0).setPreferredWidth(70);
            tbFamilia.getColumnModel().getColumn(1).setPreferredWidth(80);
            tbFamilia.getColumnModel().getColumn(2).setPreferredWidth(230);
            tbFamilia.getColumnModel().getColumn(3).setPreferredWidth(90);
        }

        jPanel2.add(jScrollPane2);
        jScrollPane2.setBounds(10, 10, 480, 410);

        getContentPane().add(jPanel2);
        jPanel2.setBounds(0, 120, 500, 430);

        jPanel3.setBackground(new java.awt.Color(208, 224, 246));
        jPanel3.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        jPanel3.setLayout(null);

        jLabel2.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel2.setText("Empresa");
        jPanel3.add(jLabel2);
        jLabel2.setBounds(20, 10, 70, 17);

        txCodIRepre.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        txCodIRepre.addCaretListener(new javax.swing.event.CaretListener() {
            public void caretUpdate(javax.swing.event.CaretEvent evt) {
                txCodIRepreCaretUpdate(evt);
            }
        });
        txCodIRepre.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txCodIRepreActionPerformed(evt);
            }
        });
        txCodIRepre.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                txCodIRepreKeyPressed(evt);
            }
        });
        jPanel3.add(txCodIRepre);
        txCodIRepre.setBounds(110, 30, 100, 30);

        jLabel3.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel3.setText("Nome Representante");
        jPanel3.add(jLabel3);
        jLabel3.setBounds(20, 60, 220, 17);

        txNome.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        txNome.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                txNomeKeyPressed(evt);
            }
        });
        jPanel3.add(txNome);
        txNome.setBounds(10, 80, 300, 30);

        jComboBox1.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        jComboBox1.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "01", "04" }));
        jPanel3.add(jComboBox1);
        jComboBox1.setBounds(10, 30, 90, 30);

        jLabel4.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel4.setText("Cod. Repre");
        jPanel3.add(jLabel4);
        jLabel4.setBounds(120, 10, 80, 17);

        jComboBox2.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        jComboBox2.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "STC" }));
        jPanel3.add(jComboBox2);
        jComboBox2.setBounds(220, 30, 90, 30);

        jLabel5.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel5.setText("Familia");
        jPanel3.add(jLabel5);
        jLabel5.setBounds(230, 10, 60, 17);

        btnExcluir1.setBackground(new java.awt.Color(255, 255, 255));
        btnExcluir1.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        btnExcluir1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/7881_32x32.png"))); // NOI18N
        btnExcluir1.setText("Cadastrar");
        btnExcluir1.setToolTipText("Consultar Datas Solicitadas");
        btnExcluir1.setHorizontalAlignment(javax.swing.SwingConstants.LEADING);
        btnExcluir1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnExcluir1ActionPerformed(evt);
            }
        });
        jPanel3.add(btnExcluir1);
        btnExcluir1.setBounds(320, 20, 170, 40);

        btnExcluir.setBackground(new java.awt.Color(255, 255, 255));
        btnExcluir.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        btnExcluir.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/7694_32x32.png"))); // NOI18N
        btnExcluir.setText("Excluir Linha");
        btnExcluir.setToolTipText("Consultar Datas Solicitadas");
        btnExcluir.setHorizontalAlignment(javax.swing.SwingConstants.LEADING);
        btnExcluir.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnExcluirActionPerformed(evt);
            }
        });
        jPanel3.add(btnExcluir);
        btnExcluir.setBounds(320, 70, 170, 40);

        getContentPane().add(jPanel3);
        jPanel3.setBounds(0, 0, 500, 120);

        setBounds(0, 0, 516, 579);
    }// </editor-fold>//GEN-END:initComponents

    private void txCodIRepreKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txCodIRepreKeyPressed
        if (evt.getKeyCode() == KeyEvent.VK_ENTER) {
            atulizarTabela();
        }
    }//GEN-LAST:event_txCodIRepreKeyPressed

    private void txNomeKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txNomeKeyPressed
        if (evt.getKeyCode() == KeyEvent.VK_ENTER) {
            atulizarTabela();
        }
    }//GEN-LAST:event_txNomeKeyPressed

    private void txCodIRepreActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txCodIRepreActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txCodIRepreActionPerformed

    private void btnExcluirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnExcluirActionPerformed
        if (tbFamilia.getSelectedRow() == -1) {
            JOptionPane.showMessageDialog(this, "Selecione Uma Linha da Tabela");
        } else {
            dao.ExcluirFamilia(tbFamilia.getValueAt(tbFamilia.getSelectedRow(), 0).toString(), tbFamilia.getValueAt(tbFamilia.getSelectedRow(), 1).toString(), tbFamilia.getValueAt(tbFamilia.getSelectedRow(), 3).toString());
            atulizarTabela();
            JOptionPane.showMessageDialog(this, "Excluido com sucesso.");
        }

    }//GEN-LAST:event_btnExcluirActionPerformed

    private void btnExcluir1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnExcluir1ActionPerformed

        if (txNome.getText().equals("")) {
            JOptionPane.showMessageDialog(null, "Representante nao existe.");
        } else {
            if (dao.ExisteFamilha(jComboBox1.getSelectedItem().toString(), txCodIRepre.getText(), jComboBox2.getSelectedItem().toString())) {
                JOptionPane.showMessageDialog(this, "Cadastrado ja existe na tabela.");
            } else {
                dao.CadastrarFamilia(jComboBox1.getSelectedItem().toString(), txCodIRepre.getText(), jComboBox2.getSelectedItem().toString());
                atulizarTabela();
                JOptionPane.showMessageDialog(this, "Cadastrado com sucesso.");
            }
        }


    }//GEN-LAST:event_btnExcluir1ActionPerformed

    private void txCodIRepreCaretUpdate(javax.swing.event.CaretEvent evt) {//GEN-FIRST:event_txCodIRepreCaretUpdate
        txNome.setText("");
        txNome.setText(dao.BuscaNome(txCodIRepre.getText()));
        txNome.setCaretPosition(0);
    }//GEN-LAST:event_txCodIRepreCaretUpdate

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnExcluir;
    private javax.swing.JButton btnExcluir1;
    private javax.swing.JComboBox<String> jComboBox1;
    private javax.swing.JComboBox<String> jComboBox2;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTable tbFamilia;
    private javax.swing.JTextField txCodIRepre;
    private javax.swing.JTextField txNome;
    // End of variables declaration//GEN-END:variables
}
