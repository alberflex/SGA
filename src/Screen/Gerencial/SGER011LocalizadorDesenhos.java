/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Screen.Gerencial;

import Screen.Frete.*;
import br.com.alberflex.model.dao.CadastroCubagemPesoDAO;
import br.com.alberflex.model.dto.CadastroCubagemPesoDTO;
import java.awt.Image;
import java.awt.event.KeyEvent;
import java.io.File;
import java.io.IOException;
import java.io.InputStreamReader;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.sql.SQLException;
import java.util.LinkedList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.ImageIcon;
import javax.swing.JFileChooser;
import javax.swing.JOptionPane;
import javax.swing.filechooser.FileNameExtensionFilter;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author ppereira
 */
public class SGER011LocalizadorDesenhos extends javax.swing.JFrame {
    
    boolean historico = true;
    public SGER011LocalizadorDesenhos() {
        initComponents();
    }


    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        tx_foto = new javax.swing.JButton();
        jScrollPane2 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        buscaitem = new javax.swing.JTextField();
        jButton1 = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();
        jScrollPane3 = new javax.swing.JScrollPane();
        jTable2 = new javax.swing.JTable();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Cadastro da Cubagem");
        addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                formMouseClicked(evt);
            }
        });
        addComponentListener(new java.awt.event.ComponentAdapter() {
            public void componentResized(java.awt.event.ComponentEvent evt) {
                formComponentResized(evt);
            }
        });
        addWindowStateListener(new java.awt.event.WindowStateListener() {
            public void windowStateChanged(java.awt.event.WindowEvent evt) {
                formWindowStateChanged(evt);
            }
        });
        addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowOpened(java.awt.event.WindowEvent evt) {
                formWindowOpened(evt);
            }
        });
        getContentPane().setLayout(null);

        tx_foto.setBackground(java.awt.Color.white);
        tx_foto.setAlignmentX(5.0F);
        tx_foto.setAlignmentY(5.0F);
        tx_foto.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        tx_foto.setFocusable(false);
        tx_foto.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        tx_foto.setMargin(new java.awt.Insets(0, 0, 0, 0));
        tx_foto.setMaximumSize(new java.awt.Dimension(10, 10));
        tx_foto.setMinimumSize(new java.awt.Dimension(10, 10));
        tx_foto.setOpaque(false);
        tx_foto.setPreferredSize(new java.awt.Dimension(100, 100));
        tx_foto.setVerifyInputWhenFocusTarget(false);
        tx_foto.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                tx_fotoActionPerformed(evt);
            }
        });
        getContentPane().add(tx_foto);
        tx_foto.setBounds(340, 0, 660, 680);

        jTable1.setFont(new java.awt.Font("Tahoma", 0, 12)); // NOI18N
        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Desenho", "Caminho"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jTable1.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        jTable1.addMouseMotionListener(new java.awt.event.MouseMotionAdapter() {
            public void mouseDragged(java.awt.event.MouseEvent evt) {
                jTable1MouseDragged(evt);
            }
        });
        jTable1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jTable1MouseClicked(evt);
            }
        });
        jScrollPane2.setViewportView(jTable1);
        if (jTable1.getColumnModel().getColumnCount() > 0) {
            jTable1.getColumnModel().getColumn(0).setPreferredWidth(500);
            jTable1.getColumnModel().getColumn(1).setPreferredWidth(1);
        }

        getContentPane().add(jScrollPane2);
        jScrollPane2.setBounds(10, 68, 327, 400);

        buscaitem.setFont(new java.awt.Font("Tahoma", 0, 12)); // NOI18N
        buscaitem.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                buscaitemKeyPressed(evt);
            }
        });
        getContentPane().add(buscaitem);
        buscaitem.setBounds(10, 30, 259, 30);

        jButton1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/1408_32x32.png"))); // NOI18N
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });
        getContentPane().add(jButton1);
        jButton1.setBounds(280, 20, 57, 41);

        jLabel1.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        jLabel1.setText("Nome do Produto");
        getContentPane().add(jLabel1);
        jLabel1.setBounds(10, 10, 259, 15);

        jTable2.setFont(new java.awt.Font("Tahoma", 0, 12)); // NOI18N
        jTable2.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Historico Desenho Aberto", "Caminho"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jTable2.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        jTable2.addMouseMotionListener(new java.awt.event.MouseMotionAdapter() {
            public void mouseDragged(java.awt.event.MouseEvent evt) {
                jTable2MouseDragged(evt);
            }
        });
        jTable2.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jTable2MouseClicked(evt);
            }
        });
        jScrollPane3.setViewportView(jTable2);
        if (jTable2.getColumnModel().getColumnCount() > 0) {
            jTable2.getColumnModel().getColumn(0).setPreferredWidth(500);
            jTable2.getColumnModel().getColumn(1).setPreferredWidth(1);
        }

        getContentPane().add(jScrollPane3);
        jScrollPane3.setBounds(10, 474, 327, 207);

        setSize(new java.awt.Dimension(1020, 720));
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents



    private void formWindowOpened(java.awt.event.WindowEvent evt) {//GEN-FIRST:event_formWindowOpened

    }//GEN-LAST:event_formWindowOpened

    private void tx_fotoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_tx_fotoActionPerformed
        if (this.jTable1.getSelectedRow() == -1) {
        } else {
            String caminho = jTable1.getValueAt(this.jTable1.getSelectedRow(), 1).toString();
            try {
                Process process = Runtime.getRuntime().exec("explorer " + caminho, null);
                if (historico){
                DefaultTableModel model = (DefaultTableModel) jTable2.getModel();
                model.addRow(new Object[]{jTable1.getValueAt(jTable1.getSelectedRow(), 0), jTable1.getValueAt(jTable1.getSelectedRow(), 1)});                    
                }
            } catch (IOException ex) {
                Logger.getLogger(SGER011LocalizadorDesenhos.class.getName()).log(Level.SEVERE, null, ex);
            }
        }

    }//GEN-LAST:event_tx_fotoActionPerformed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        consutalDesenho();
    }//GEN-LAST:event_jButton1ActionPerformed

    public void consutalDesenho(){
        File diretorio = new File("G:\\Engenharia\\Desenhos\\Montagens");
       // File diretorio = new File("G:\\Engenharia\\Desenhos\\PNG");
        File afile[] = diretorio.listFiles();
        DefaultTableModel model = (DefaultTableModel) jTable1.getModel();
        while (model.getRowCount() > 0) {
            model.removeRow(0);
        }
        int i = 0;
        for (int j = afile.length; i < j; i++) {
            File arquivos = afile[i];
            if (arquivos.getName().toUpperCase().contains(buscaitem.getText().toUpperCase())) {
                if (arquivos.getName().toUpperCase().substring(0, 2).equals("PE")) {

                } else {
                    model.addRow(new Object[]{arquivos.getName(), arquivos.getPath()});
                }
            }
        }
    }
    private void jTable1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jTable1MouseClicked
        if (this.jTable1.getSelectedRow() == -1) {

        } else {
            String row = jTable1.getValueAt(this.jTable1.getSelectedRow(), 1).toString();
            try {
                ImageIcon icon = new ImageIcon(row);
                icon.setImage(icon.getImage().getScaledInstance(tx_foto.getWidth(), tx_foto.getHeight(), 1));
                tx_foto.setIcon(icon);
                historico = true;
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "erro foto");
            }
        }
    }//GEN-LAST:event_jTable1MouseClicked

    private void buscaitemKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_buscaitemKeyPressed
        if (evt.getKeyCode() == KeyEvent.VK_ENTER) {
            consutalDesenho();
        }
    }//GEN-LAST:event_buscaitemKeyPressed

    private void jTable2MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jTable2MouseClicked
            if (this.jTable2.getSelectedRow() == -1) {
        } else {
            String row = jTable2.getValueAt(this.jTable2.getSelectedRow(), 1).toString();
            try {
                ImageIcon icon = new ImageIcon(row);
                icon.setImage(icon.getImage().getScaledInstance(tx_foto.getWidth(), tx_foto.getHeight(), 1));
                tx_foto.setIcon(icon);
                historico = false;
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "erro foto");
            }
        }
    }//GEN-LAST:event_jTable2MouseClicked

    private void jTable1MouseDragged(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jTable1MouseDragged
               if (this.jTable1.getSelectedRow() == -1) {

        } else {
            String row = jTable1.getValueAt(this.jTable1.getSelectedRow(), 1).toString();
            try {
                ImageIcon icon = new ImageIcon(row);
                icon.setImage(icon.getImage().getScaledInstance(tx_foto.getWidth(), tx_foto.getHeight(), 1));
                tx_foto.setIcon(icon);
                historico = true;
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "erro foto");
            }
        }
    }//GEN-LAST:event_jTable1MouseDragged

    private void jTable2MouseDragged(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jTable2MouseDragged
                  if (this.jTable2.getSelectedRow() == -1) {
        } else {
            String row = jTable2.getValueAt(this.jTable2.getSelectedRow(), 1).toString();
            try {
                ImageIcon icon = new ImageIcon(row);
                icon.setImage(icon.getImage().getScaledInstance(tx_foto.getWidth(), tx_foto.getHeight(), 1));
                tx_foto.setIcon(icon);
                historico = false;
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "erro foto");
            }
        }
    }//GEN-LAST:event_jTable2MouseDragged

    public void arrumar(){
       tx_foto.setSize(this.getWidth()-360, this.getHeight()-40);
    }
    private void formMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_formMouseClicked
 
    }//GEN-LAST:event_formMouseClicked

    private void formWindowStateChanged(java.awt.event.WindowEvent evt) {//GEN-FIRST:event_formWindowStateChanged

    }//GEN-LAST:event_formWindowStateChanged

    private void formComponentResized(java.awt.event.ComponentEvent evt) {//GEN-FIRST:event_formComponentResized
        arrumar(); 
    }//GEN-LAST:event_formComponentResized

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(SGER011LocalizadorDesenhos.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(SGER011LocalizadorDesenhos.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(SGER011LocalizadorDesenhos.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(SGER011LocalizadorDesenhos.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new SGER011LocalizadorDesenhos().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTextField buscaitem;
    private javax.swing.JButton jButton1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JTable jTable1;
    private javax.swing.JTable jTable2;
    public javax.swing.JButton tx_foto;
    // End of variables declaration//GEN-END:variables
}
