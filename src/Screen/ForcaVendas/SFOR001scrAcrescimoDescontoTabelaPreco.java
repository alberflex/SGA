package Screen.ForcaVendas;

import br.com.alberflex.model.dao.AlbGravaTabelaPrecoDAO;
import java.math.BigDecimal;
import java.math.RoundingMode;
import javax.swing.JOptionPane;

public class SFOR001scrAcrescimoDescontoTabelaPreco extends javax.swing.JInternalFrame {

    AlbGravaTabelaPrecoDAO dao = new AlbGravaTabelaPrecoDAO();

    public SFOR001scrAcrescimoDescontoTabelaPreco() {
        initComponents();

    }

    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel3 = new javax.swing.JPanel();
        desc = new javax.swing.JTextField();
        jLabel13 = new javax.swing.JLabel();
        jLabel14 = new javax.swing.JLabel();
        acre = new javax.swing.JTextField();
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

        desc.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        desc.setText("0");
        desc.addCaretListener(new javax.swing.event.CaretListener() {
            public void caretUpdate(javax.swing.event.CaretEvent evt) {
                descCaretUpdate(evt);
            }
        });
        desc.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                descActionPerformed(evt);
            }
        });
        desc.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                descKeyPressed(evt);
            }
            public void keyTyped(java.awt.event.KeyEvent evt) {
                descKeyTyped(evt);
            }
        });
        jPanel3.add(desc);
        desc.setBounds(100, 40, 80, 30);

        jLabel13.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel13.setText("Acréscimo");
        jPanel3.add(jLabel13);
        jLabel13.setBounds(20, 20, 70, 17);

        jLabel14.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel14.setText("Desconto");
        jPanel3.add(jLabel14);
        jLabel14.setBounds(110, 20, 70, 17);

        acre.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        acre.setText("0");
        acre.addCaretListener(new javax.swing.event.CaretListener() {
            public void caretUpdate(javax.swing.event.CaretEvent evt) {
                acreCaretUpdate(evt);
            }
        });
        acre.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                acreActionPerformed(evt);
            }
        });
        acre.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                acreKeyPressed(evt);
            }
            public void keyTyped(java.awt.event.KeyEvent evt) {
                acreKeyTyped(evt);
            }
        });
        jPanel3.add(acre);
        acre.setBounds(10, 40, 80, 30);

        jLabel15.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel15.setText("Tabela");
        jPanel3.add(jLabel15);
        jLabel15.setBounds(200, 20, 70, 17);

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
        tabela.setBounds(190, 40, 80, 30);

        btnInserir1.setBackground(new java.awt.Color(255, 255, 255));
        btnInserir1.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        btnInserir1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/7881_32x32.png"))); // NOI18N
        btnInserir1.setText("Aplicar");
        btnInserir1.setToolTipText("Consultar Datas Solicitadas");
        btnInserir1.setHorizontalAlignment(javax.swing.SwingConstants.LEADING);
        btnInserir1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnInserir1ActionPerformed(evt);
            }
        });
        jPanel3.add(btnInserir1);
        btnInserir1.setBounds(280, 40, 140, 30);

        getContentPane().add(jPanel3);
        jPanel3.setBounds(0, 0, 440, 80);

        setBounds(0, 0, 455, 110);
    }// </editor-fold>//GEN-END:initComponents

    private void acreActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_acreActionPerformed
        desc.setText("0");
    }//GEN-LAST:event_acreActionPerformed

    private void acreKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_acreKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_acreKeyPressed

    private void descActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_descActionPerformed
        acre.setText("0");
    }//GEN-LAST:event_descActionPerformed

    private void descKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_descKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_descKeyPressed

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
                        JOptionPane.showMessageDialog(null, "Imforme uma tabela para Aplicar o desconto ou acrescimo.");
                    } else {
                        if (acre.getText().equals("")) {
                            JOptionPane.showMessageDialog(null, "Valor do Desconto nao pode ser vazio.");
                        } else {
                            if (desc.getText().equals("")) {
                                JOptionPane.showMessageDialog(null, "Valor do Acrescimo nao pode ser vazio.");
                            } else {
                                BigDecimal ValAcre = new BigDecimal(acre.getText().replace(",", "."));
                                BigDecimal ValDesc = new BigDecimal(desc.getText().replace(",", "."));
                                //0 : igual 1 : maior -1 : menor
                                if (ValAcre.compareTo(new BigDecimal("0")) == -1) {
                                    JOptionPane.showMessageDialog(null, "Valor do acredimo deve ser maior que 0.");
                                } else {
                                    if (ValDesc.compareTo(new BigDecimal("0")) == -1) {
                                        JOptionPane.showMessageDialog(null, "Valor do desconto deve ser maior que 0.");
                                    } else {
                                        if (acre.getText().equals("0") && desc.getText().equals("0")) {
                                            JOptionPane.showMessageDialog(null, "Informe um valor maior que zero para Desconto ou Acrescimo.");
                                        } else {
                                            int indice = 0;
                                            String indiceAplicado = "";
                                            BigDecimal valor = BigDecimal.ZERO;
                                            if (acre.getText().equals("0")) {
                                                valor = new BigDecimal("100").subtract(ValDesc).divide(new BigDecimal("100"), 4, RoundingMode.HALF_EVEN);
                                                indiceAplicado = valor.toString();
                                            }
                                            if (desc.getText().equals("0")) {
                                                valor = ValAcre.divide(new BigDecimal("100"), 4, RoundingMode.HALF_EVEN).add(new BigDecimal("1"));
                                                indiceAplicado = valor.toString();
                                            }
                                            int input = JOptionPane.showConfirmDialog(null, "Deseja Aplicar o desconto ou acrescimo na tabela informada?");
                                            if (input == 0) { // 0=yes, 1=no, 2=cancel
                                                tabela.setEnabled(false);
                                                acre.setEnabled(false);
                                                desc.setEnabled(false);
                                                btnInserir1.setEnabled(false);
                                                if (dao.GravarAlb_tabela_prec_h(tabela.getText()).equals("OK")) {
                                                    if (dao.AplicarDescontoOuAcrescimo(tabela.getText(), indiceAplicado).equals("OK")) {
                                                        JOptionPane.showMessageDialog(null, "Tabela de preço " + tabela.getText() + " recalculada.");
                                                    } else {
                                                        JOptionPane.showMessageDialog(null, "Algo deu errado na aplicação do desconto ou acrescimo.");
                                                    }
                                                } else {
                                                    JOptionPane.showMessageDialog(null, "Algo deu errado na copia para tabela Alb_tabela_prec_h");
                                                }
                                                tabela.setEnabled(true);
                                                acre.setEnabled(true);
                                                desc.setEnabled(true);
                                                btnInserir1.setEnabled(true);
                                            }
                                        }
                                    }
                                }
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

    private void acreCaretUpdate(javax.swing.event.CaretEvent evt) {//GEN-FIRST:event_acreCaretUpdate

    }//GEN-LAST:event_acreCaretUpdate

    private void descCaretUpdate(javax.swing.event.CaretEvent evt) {//GEN-FIRST:event_descCaretUpdate

    }//GEN-LAST:event_descCaretUpdate

    private void acreKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_acreKeyTyped
        char c = evt.getKeyChar();
        //APENAS NUMEROS   
        if (Character.isLetter(c)) {//&& c == '.'
            evt.consume();
        }
    }//GEN-LAST:event_acreKeyTyped

    private void descKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_descKeyTyped
        char c = evt.getKeyChar();
        //APENAS NUMEROS   
        if (Character.isLetter(c)) {//&& c == '.'
            evt.consume();
        }
    }//GEN-LAST:event_descKeyTyped

    private void tabelaKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_tabelaKeyTyped
        char c = evt.getKeyChar();
        //APENAS NUMEROS   
        if (Character.isLetter(c)) {//&& c == '.'
            evt.consume();
        }
    }//GEN-LAST:event_tabelaKeyTyped

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTextField acre;
    private javax.swing.JButton btnInserir1;
    private javax.swing.JTextField desc;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JTextField tabela;
    // End of variables declaration//GEN-END:variables
}
