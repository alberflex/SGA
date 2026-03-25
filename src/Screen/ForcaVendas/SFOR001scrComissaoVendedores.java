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

public class SFOR001scrComissaoVendedores extends javax.swing.JInternalFrame {


    AlbConsultaForcaVendasDAO dao = new AlbConsultaForcaVendasDAO();

    public SFOR001scrComissaoVendedores() {
        initComponents();
        atulizarTabela();
        txCodIRepre.grabFocus();
    }

    public void CorNaLinha() {
        tbComissao.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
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
        DefaultTableModel model = (DefaultTableModel) tbComissao.getModel();
        while (model.getRowCount() > 0) {
            model.removeRow(0);
        }
        List<AlbRepFamiliaDTO> list = new LinkedList<AlbRepFamiliaDTO>();
        list = dao.BuscaComissao();
        for (int i = 0; i < list.size(); i++) {
            model.addRow(new Object[]{
                list.get(i).getCod_repres(),
                list.get(i).getCod_vendedor(),
                list.get(i).getCod_nat_oper(),
                list.get(i).getPerc_comis()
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
        tbComissao = new javax.swing.JTable();
        jPanel3 = new javax.swing.JPanel();
        txCodIRepre = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        txVendedor = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        btnCadastrar = new javax.swing.JButton();
        btnExcluir = new javax.swing.JButton();
        jLabel5 = new javax.swing.JLabel();
        txNatOper = new javax.swing.JTextField();
        txComissao = new javax.swing.JTextField();
        jLabel6 = new javax.swing.JLabel();

        setBackground(new java.awt.Color(255, 255, 255));
        setClosable(true);
        setTitle("SFOR001 - Comissão Vendedores");
        getContentPane().setLayout(null);

        jPanel2.setBackground(new java.awt.Color(208, 224, 246));
        jPanel2.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        jPanel2.setLayout(null);

        tbComissao.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        tbComissao.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Repre.", "Vendedor", "Nat. Oper.", "Comissao"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, true, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tbComissao.setAutoResizeMode(javax.swing.JTable.AUTO_RESIZE_OFF);
        tbComissao.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        jScrollPane2.setViewportView(tbComissao);
        if (tbComissao.getColumnModel().getColumnCount() > 0) {
            tbComissao.getColumnModel().getColumn(0).setPreferredWidth(100);
            tbComissao.getColumnModel().getColumn(1).setPreferredWidth(100);
            tbComissao.getColumnModel().getColumn(2).setPreferredWidth(100);
            tbComissao.getColumnModel().getColumn(3).setPreferredWidth(100);
        }

        jPanel2.add(jScrollPane2);
        jScrollPane2.setBounds(10, 10, 400, 410);

        getContentPane().add(jPanel2);
        jPanel2.setBounds(0, 120, 420, 430);

        jPanel3.setBackground(new java.awt.Color(208, 224, 246));
        jPanel3.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        jPanel3.setLayout(null);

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
        txCodIRepre.setBounds(10, 30, 90, 30);

        jLabel3.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel3.setText("Vendedor");
        jPanel3.add(jLabel3);
        jLabel3.setBounds(120, 10, 70, 17);

        txVendedor.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        txVendedor.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                txVendedorKeyPressed(evt);
            }
        });
        jPanel3.add(txVendedor);
        txVendedor.setBounds(110, 30, 90, 30);

        jLabel4.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel4.setText("Cod. Repre");
        jPanel3.add(jLabel4);
        jLabel4.setBounds(20, 10, 70, 17);

        btnCadastrar.setBackground(new java.awt.Color(255, 255, 255));
        btnCadastrar.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        btnCadastrar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/7881_32x32.png"))); // NOI18N
        btnCadastrar.setText("Cadastrar");
        btnCadastrar.setToolTipText("Consultar Datas Solicitadas");
        btnCadastrar.setHorizontalAlignment(javax.swing.SwingConstants.LEADING);
        btnCadastrar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCadastrarActionPerformed(evt);
            }
        });
        jPanel3.add(btnCadastrar);
        btnCadastrar.setBounds(230, 70, 170, 40);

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
        btnExcluir.setBounds(10, 70, 170, 40);

        jLabel5.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel5.setText("Nat. Oper");
        jPanel3.add(jLabel5);
        jLabel5.setBounds(220, 10, 70, 17);

        txNatOper.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        txNatOper.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                txNatOperKeyPressed(evt);
            }
        });
        jPanel3.add(txNatOper);
        txNatOper.setBounds(210, 30, 90, 30);

        txComissao.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        txComissao.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                txComissaoKeyPressed(evt);
            }
        });
        jPanel3.add(txComissao);
        txComissao.setBounds(310, 30, 90, 30);

        jLabel6.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel6.setText("Comissao");
        jPanel3.add(jLabel6);
        jLabel6.setBounds(320, 10, 70, 17);

        getContentPane().add(jPanel3);
        jPanel3.setBounds(0, 0, 420, 120);

        setBounds(0, 0, 437, 579);
    }// </editor-fold>//GEN-END:initComponents

    private void txCodIRepreKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txCodIRepreKeyPressed
        if (evt.getKeyCode() == KeyEvent.VK_ENTER) {
            atulizarTabela();
        }
    }//GEN-LAST:event_txCodIRepreKeyPressed

    private void txVendedorKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txVendedorKeyPressed
        if (evt.getKeyCode() == KeyEvent.VK_ENTER) {
            atulizarTabela();
        }
    }//GEN-LAST:event_txVendedorKeyPressed

    private void txCodIRepreActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txCodIRepreActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txCodIRepreActionPerformed

    private void btnExcluirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnExcluirActionPerformed
        if (tbComissao.getSelectedRow() == -1) {
            JOptionPane.showMessageDialog(this, "Selecione Uma Linha da Tabela");
        } else {
            dao.ExcluirComissao(tbComissao.getValueAt(tbComissao.getSelectedRow(), 0).toString(),tbComissao.getValueAt(tbComissao.getSelectedRow(), 1).toString(),tbComissao.getValueAt(tbComissao.getSelectedRow(), 2).toString());
            atulizarTabela();
            JOptionPane.showMessageDialog(this, "Excluido com sucesso.");
        }

    }//GEN-LAST:event_btnExcluirActionPerformed

    private void btnCadastrarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCadastrarActionPerformed

        if (txVendedor.getText().equals("")) {
            JOptionPane.showMessageDialog(null, "Representante nao existe.");
        } else {
            if (dao.ExisteComissao(txCodIRepre.getText(),txVendedor.getText(),txNatOper.getText())) {
                dao.AtualizarComissao(txCodIRepre.getText(),txVendedor.getText(),txNatOper.getText(),txComissao.getText().replace(",", "."));
                atulizarTabela();
                JOptionPane.showMessageDialog(this, "Atualizado com sucesso.");
            } else {
                dao.CadastrarComissao(txCodIRepre.getText(),txVendedor.getText(),txNatOper.getText(),txComissao.getText().replace(",", "."));
                atulizarTabela();
                JOptionPane.showMessageDialog(this, "Cadastrado com sucesso.");
            }
        }


    }//GEN-LAST:event_btnCadastrarActionPerformed

    private void txCodIRepreCaretUpdate(javax.swing.event.CaretEvent evt) {//GEN-FIRST:event_txCodIRepreCaretUpdate

    }//GEN-LAST:event_txCodIRepreCaretUpdate

    private void txNatOperKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txNatOperKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_txNatOperKeyPressed

    private void txComissaoKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txComissaoKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_txComissaoKeyPressed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnCadastrar;
    private javax.swing.JButton btnExcluir;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTable tbComissao;
    private javax.swing.JTextField txCodIRepre;
    private javax.swing.JTextField txComissao;
    private javax.swing.JTextField txNatOper;
    private javax.swing.JTextField txVendedor;
    // End of variables declaration//GEN-END:variables
}
