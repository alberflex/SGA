package Screen.ForcaVendas;

import br.com.alberflex.model.dao.AlbGravaTabelaPrecoDAO;
import java.math.BigDecimal;
import java.math.RoundingMode;
import javax.swing.JOptionPane;

public class SFOR001scrDuplicarTabela extends javax.swing.JInternalFrame {

    AlbGravaTabelaPrecoDAO dao = new AlbGravaTabelaPrecoDAO();

    public SFOR001scrDuplicarTabela() {
        initComponents();

    }

    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel3 = new javax.swing.JPanel();
        jLabel13 = new javax.swing.JLabel();
        tabelaNova = new javax.swing.JTextField();
        jLabel15 = new javax.swing.JLabel();
        tabela = new javax.swing.JTextField();
        btnInserir1 = new javax.swing.JButton();

        setBackground(new java.awt.Color(255, 255, 255));
        setClosable(true);
        setResizable(true);
        setTitle("SFOR001 - Tabela Preço");
        getContentPane().setLayout(null);

        jPanel3.setBackground(new java.awt.Color(208, 224, 246));
        jPanel3.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        jPanel3.setLayout(null);

        jLabel13.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel13.setText("Nova Tabela");
        jPanel3.add(jLabel13);
        jLabel13.setBounds(140, 20, 120, 17);

        tabelaNova.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        tabelaNova.addCaretListener(new javax.swing.event.CaretListener() {
            public void caretUpdate(javax.swing.event.CaretEvent evt) {
                tabelaNovaCaretUpdate(evt);
            }
        });
        tabelaNova.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                tabelaNovaActionPerformed(evt);
            }
        });
        tabelaNova.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                tabelaNovaKeyPressed(evt);
            }
            public void keyTyped(java.awt.event.KeyEvent evt) {
                tabelaNovaKeyTyped(evt);
            }
        });
        jPanel3.add(tabelaNova);
        tabelaNova.setBounds(140, 40, 130, 30);

        jLabel15.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel15.setText("Tabela Existente");
        jPanel3.add(jLabel15);
        jLabel15.setBounds(10, 20, 140, 17);

        tabela.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        tabela.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                tabelaActionPerformed(evt);
            }
        });
        tabela.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                tabelaKeyPressed(evt);
            }
            public void keyTyped(java.awt.event.KeyEvent evt) {
                tabelaKeyTyped(evt);
            }
        });
        jPanel3.add(tabela);
        tabela.setBounds(10, 40, 120, 30);

        btnInserir1.setBackground(new java.awt.Color(255, 255, 255));
        btnInserir1.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        btnInserir1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/7881_32x32.png"))); // NOI18N
        btnInserir1.setText("Duplicar");
        btnInserir1.setToolTipText("Consultar Datas Solicitadas");
        btnInserir1.setHorizontalAlignment(javax.swing.SwingConstants.LEADING);
        btnInserir1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnInserir1ActionPerformed(evt);
            }
        });
        jPanel3.add(btnInserir1);
        btnInserir1.setBounds(290, 40, 140, 30);

        getContentPane().add(jPanel3);
        jPanel3.setBounds(0, 0, 440, 80);

        setBounds(0, 0, 455, 110);
    }// </editor-fold>//GEN-END:initComponents

    private void tabelaNovaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_tabelaNovaActionPerformed

    }//GEN-LAST:event_tabelaNovaActionPerformed

    private void tabelaNovaKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_tabelaNovaKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_tabelaNovaKeyPressed

    private void tabelaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_tabelaActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_tabelaActionPerformed

    private void tabelaKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_tabelaKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_tabelaKeyPressed

    private void btnInserir1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnInserir1ActionPerformed
        Thread t1 = new Thread(new Runnable() {
            @Override
            public void run() {
                try {
                    if (tabela.getText().equals("")) {
                        JOptionPane.showMessageDialog(null, "Imforme uma tabela existente");
                    } else {
                        if (tabelaNova.getText().equals("")) {
                            JOptionPane.showMessageDialog(null, "Imforme uma Nova tabela existente");
                        } else {
                            tabela.setEnabled(false);
                            tabelaNova.setEnabled(false);
                            btnInserir1.setEnabled(false);
                            //verificar se existe essa tabela para copiar 
                            //verificar se existe essa tabela ja copiada
                            if (dao.DuplicarTabela(tabela.getText(), tabelaNova.getText()).equals("OK")) {
                                JOptionPane.showMessageDialog(null, "Tabela duplicada com sucesso.");
                                tabela.setEnabled(true);
                                tabelaNova.setEnabled(true);
                                btnInserir1.setEnabled(true);
                            } else {
                                JOptionPane.showMessageDialog(null, "Algo deu errado para duplicar a tabela.");
                                tabela.setEnabled(true);
                                tabelaNova.setEnabled(true);
                                btnInserir1.setEnabled(true);
                            }
                        }
                    }
                } catch (Exception ex) {
                    System.out.println("tred " + ex);
                }
            }
        });
        t1.start();
    }//GEN-LAST:event_btnInserir1ActionPerformed

    private void tabelaNovaCaretUpdate(javax.swing.event.CaretEvent evt) {//GEN-FIRST:event_tabelaNovaCaretUpdate

    }//GEN-LAST:event_tabelaNovaCaretUpdate

    private void tabelaNovaKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_tabelaNovaKeyTyped
        char c = evt.getKeyChar();
        //APENAS NUMEROS   
        if (Character.isLetter(c)) {//&& c == '.'
            evt.consume();
        }
    }//GEN-LAST:event_tabelaNovaKeyTyped

    private void tabelaKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_tabelaKeyTyped
        char c = evt.getKeyChar();
        //APENAS NUMEROS   
        if (Character.isLetter(c)) {//&& c == '.'
            evt.consume();
        }
    }//GEN-LAST:event_tabelaKeyTyped

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnInserir1;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JTextField tabela;
    private javax.swing.JTextField tabelaNova;
    // End of variables declaration//GEN-END:variables
}
