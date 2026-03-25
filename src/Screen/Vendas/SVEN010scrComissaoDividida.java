/*
 * scrComissaoDividida.java
 *
 * Created on 14 de Agosto de 2006, 16:05
 */

package Screen.Vendas;

import API.sysVariaveis;
import Tabelas.tblComissaoControle;
import Tabelas.tblComissaoControleDig;
import Tabelas.tblPedidosItens;
import java.math.BigDecimal;
import java.math.BigInteger;
import javax.swing.JOptionPane;
import util.FormatarNumero;

/**
 *
 * @author  fveloso
 */
public class SVEN010scrComissaoDividida extends javax.swing.JInternalFrame {
    private int repres1 = 0, repres2 = 0, repres3 = 0, numped = 0;
    private int finalidade = 0;
    private String codEmpresa = (new sysVariaveis()).getCodEmpresa();
    private int tipo = 1;
    
    /** Creates new form scrComissaoDividida */
    public SVEN010scrComissaoDividida() {
        initComponents();
    }
    
    public void setPedido( int num_pedido, int tipo ) {
        this.numped = num_pedido;
        this.tipo = tipo;
        BigDecimal total = new BigDecimal(0);
        BigDecimal com1 = new BigDecimal(0);
        BigDecimal com2 = new BigDecimal(0);
        BigDecimal com3 = new BigDecimal(0);
        
        if (this.tipo == 0 ){
            
            tblComissaoControleDig comctrl = new tblComissaoControleDig();
            comctrl.setSemItem(true);
            comctrl.Filtrar(num_pedido, codEmpresa);

            if ( comctrl.Buscar() ) {
                
                total = comctrl.getBigDecimal("comissao");
                /*if ( total == null ){
                    total = new BigDecimal(0);
                }*/
                
                com1 = comctrl.getBigDecimal("com_repres1");
                /*if ( com1 == null ){
                    com1 = new BigDecimal(0);
                }*/
                
                com2 = comctrl.getBigDecimal("com_repres2");
                /*if ( com2 == null ){
                    com2 = new BigDecimal(0);
                }*/
                
                com3 = comctrl.getBigDecimal("com_repres3");
                /*if ( com3 == null ){
                    com3 = new BigDecimal(0);
                }*/
                
                this.repres1 = comctrl.getInt("cod_repres1");
                this.repres2 = comctrl.getInt("cod_repres2");
                this.repres3 = comctrl.getInt("cod_repres3");
                
            }

            tblPedidosItens lgxPed = new tblPedidosItens(this.tipo);
            lgxPed.Filtrar(num_pedido, codEmpresa);
            if ( lgxPed.Buscar() ) {
                this.finalidade = lgxPed.getInt("ies_finalidade");
            }

            FormatarNumero fmt = new FormatarNumero();
            txtTotal.setText( fmt.getValor(total, "##0.00") );
            txtCom1.setText( fmt.getValor(com1, "##0.00") );

            if ( this.repres1 == 0 ) {
                txtCom1.setText( fmt.getValor(0, "##0.00") );
                txtCom1.setEnabled(false);
            } else {
                if ( com1 != null ) {
                    txtCom1.setText( fmt.getValor(com1, "##0.00") );
                    txtCom1.setEnabled(true);
                }
                if ( this.repres1 == 93 ) {
                    txtCom1.setEnabled(false);
                }
            }


            if ( this.repres2 == 0 ) {
                txtCom2.setText( fmt.getValor(0, "##0.00") );
                txtCom2.setEnabled(false);
            } else {
                if ( com2 != null ) {
                    txtCom2.setText( fmt.getValor(com2, "##0.00") );
                    txtCom2.setEnabled(true);
                }
                if ( this.repres2 == 93 ) {
                    txtCom2.setEnabled(false);
                }
            }

            if ( this.repres3 == 0  ) {
                txtCom3.setText( fmt.getValor(0, "##0.00") );
                txtCom3.setEnabled(false);
            } else {
                if ( com3 != null ) {
                    txtCom3.setText( fmt.getValor(com3, "##0.00") );
                    txtCom3.setEnabled(true);
                }
                if ( this.repres3 == 93 ) {
                    txtCom3.setEnabled(false);
                }
            }
            
        } else {
        
            tblComissaoControle comctrl = new tblComissaoControle();
            comctrl.setSemItem(true);
            comctrl.Filtrar(num_pedido, codEmpresa);

            if ( comctrl.Buscar() ) {
                total = comctrl.getBigDecimal("comissao");
                com1 = comctrl.getBigDecimal("com_repres1");
                com2 = comctrl.getBigDecimal("com_repres2");
                com3 = comctrl.getBigDecimal("com_repres3");
                this.repres1 = comctrl.getInt("cod_repres1");
                this.repres2 = comctrl.getInt("cod_repres2");
                this.repres3 = comctrl.getInt("cod_repres3");
            }

            tblPedidosItens lgxPed = new tblPedidosItens();
            lgxPed.Filtrar(num_pedido, codEmpresa);
            if ( lgxPed.Buscar() ) {
                this.finalidade = lgxPed.getInt("ies_finalidade");
            }

            // Corrigido, se for nulo não entra no if - icorrea - #50709/#50720 - 12/05/2020
            if (total != null) {
            
                FormatarNumero fmt = new FormatarNumero();
                txtTotal.setText( fmt.getValor(total, "##0.00") );

                if ( this.repres1 == 0 ) {
                    txtCom1.setText( fmt.getValor(0, "##0.00") );
                    txtCom1.setEnabled(false);
                } else {
                    if ( com1 != null ) {
                        txtCom1.setText( fmt.getValor(com1, "##0.00") );
                        txtCom1.setEnabled(true);
                    }
                    if ( this.repres1 == 93 ) {
                        txtCom1.setEnabled(false);
                    }
                }


                if ( this.repres2 == 0 ) {
                    txtCom2.setText( fmt.getValor(0, "##0.00") );
                    txtCom2.setEnabled(false);
                } else {
                    if ( com2 != null ) {
                        txtCom2.setText( fmt.getValor(com2, "##0.00") );
                        txtCom2.setEnabled(true);
                    }
                    if ( this.repres2 == 93 ) {
                        txtCom2.setEnabled(false);
                    }
                }

                if ( this.repres3 == 0  ) {
                    txtCom3.setText( fmt.getValor(0, "##0.00") );
                    txtCom3.setEnabled(false);
                } else {
                    if ( com3 != null ) {
                        txtCom3.setText( fmt.getValor(com3, "##0.00") );
                        txtCom3.setEnabled(true);
                    }
                    if ( this.repres3 == 93 ) {
                        txtCom3.setEnabled(false);
                    }
                }
            
            }
            
        }  
    }
    /** This method is called from within the constructor to
     * initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is
     * always regenerated by the Form Editor.
     */
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        btnConfirmar = new javax.swing.JButton();
        jPanel2 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        txtTotal = new javax.swing.JTextField();
        txtCom1 = new javax.swing.JTextField();
        txtCom2 = new javax.swing.JTextField();
        txtCom3 = new javax.swing.JTextField();

        setBackground(new java.awt.Color(255, 255, 255));
        setClosable(true);
        setTitle("SVEN010 - Divisão de Comissões");
        setVisible(true);
        getContentPane().setLayout(null);

        jPanel1.setBackground(new java.awt.Color(208, 224, 246));
        jPanel1.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        jPanel1.setLayout(null);

        btnConfirmar.setBackground(new java.awt.Color(255, 255, 255));
        btnConfirmar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/7881_32x32.png"))); // NOI18N
        btnConfirmar.setToolTipText("Confirmar");
        btnConfirmar.setContentAreaFilled(false);
        btnConfirmar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnConfirmarActionPerformed(evt);
            }
        });
        jPanel1.add(btnConfirmar);
        btnConfirmar.setBounds(175, 5, 40, 40);

        getContentPane().add(jPanel1);
        jPanel1.setBounds(0, 0, 220, 50);

        jPanel2.setBackground(new java.awt.Color(208, 224, 246));
        jPanel2.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        jPanel2.setLayout(null);

        jLabel1.setFont(new java.awt.Font("Verdana", 0, 10));
        jLabel1.setText("Comissão Total:");
        jPanel2.add(jLabel1);
        jLabel1.setBounds(10, 20, 110, 20);

        jLabel2.setFont(new java.awt.Font("Verdana", 0, 10));
        jLabel2.setText("Representante 3:");
        jPanel2.add(jLabel2);
        jLabel2.setBounds(10, 95, 110, 20);

        jLabel3.setFont(new java.awt.Font("Verdana", 0, 10));
        jLabel3.setText("Representante 2:");
        jPanel2.add(jLabel3);
        jLabel3.setBounds(10, 70, 110, 20);

        jLabel4.setFont(new java.awt.Font("Verdana", 0, 10));
        jLabel4.setText("Representante 1:");
        jPanel2.add(jLabel4);
        jLabel4.setBounds(10, 45, 110, 20);

        txtTotal.setEditable(false);
        txtTotal.setFont(new java.awt.Font("Verdana", 0, 10));
        txtTotal.setHorizontalAlignment(javax.swing.JTextField.RIGHT);
        jPanel2.add(txtTotal);
        txtTotal.setBounds(120, 20, 90, 20);

        txtCom1.setFont(new java.awt.Font("Verdana", 0, 10));
        txtCom1.setHorizontalAlignment(javax.swing.JTextField.RIGHT);
        jPanel2.add(txtCom1);
        txtCom1.setBounds(120, 45, 90, 20);

        txtCom2.setFont(new java.awt.Font("Verdana", 0, 10));
        txtCom2.setHorizontalAlignment(javax.swing.JTextField.RIGHT);
        jPanel2.add(txtCom2);
        txtCom2.setBounds(120, 70, 90, 20);

        txtCom3.setFont(new java.awt.Font("Verdana", 0, 10));
        txtCom3.setHorizontalAlignment(javax.swing.JTextField.RIGHT);
        jPanel2.add(txtCom3);
        txtCom3.setBounds(120, 95, 90, 20);

        getContentPane().add(jPanel2);
        jPanel2.setBounds(0, 50, 220, 120);

        setBounds(30, 30, 229, 200);
    }// </editor-fold>//GEN-END:initComponents

    private void btnConfirmarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnConfirmarActionPerformed
// TODO add your handling code here:
        BigDecimal total = new BigDecimal(txtTotal.getText().replace(",","."));
        BigDecimal com1 = new BigDecimal(txtCom1.getText().replace(",","."));
        BigDecimal com2 = new BigDecimal(txtCom2.getText().replace(",","."));
        BigDecimal com3 = new BigDecimal(txtCom3.getText().replace(",","."));
        
        //Define escala decimal
        total.setScale(2);
        com1.setScale(2);
        com2.setScale(2);
        com3.setScale(2);
        
        total = total.subtract(com1);
        
        if ( this.repres2 != 93 ) {
            total = total.subtract(com2);
        }

        if ( this.repres3 != 93 ) {
            total = total.subtract(com3);
        }
        
        total.multiply(new BigDecimal(100));
        
        if ( total.intValue() != 0 ) {
            JOptionPane.showMessageDialog(null, "Soma das comissões é diferente da comissão total");
        } else {
            if ( this.tipo == 0 ) {
                tblComissaoControleDig gravacom = new tblComissaoControleDig();
                gravacom.setComissao(this.numped, this.repres1, com1, this.repres2, com2, this.repres3, com3, codEmpresa);
                dispose();
            } else {    
                tblComissaoControle gravacom = new tblComissaoControle();
                gravacom.setComissao(this.numped, this.repres1, com1, this.repres2, com2, this.repres3, com3, codEmpresa);
                dispose();
            }
        }
    }//GEN-LAST:event_btnConfirmarActionPerformed
    
    
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnConfirmar;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JTextField txtCom1;
    private javax.swing.JTextField txtCom2;
    private javax.swing.JTextField txtCom3;
    private javax.swing.JTextField txtTotal;
    // End of variables declaration//GEN-END:variables
    
}
