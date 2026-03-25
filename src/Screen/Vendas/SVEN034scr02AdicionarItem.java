package Screen.Vendas;

import API.sysVariaveis;
import br.com.alberflex.model.bo.ItemProdutoBO;
import br.com.alberflex.model.dto.Agrupamento;
import br.com.alberflex.model.dto.AlbGrade;
import br.com.alberflex.model.dto.Ambiente;
import br.com.alberflex.model.dto.Empresa;
import br.com.alberflex.model.dto.ItemProduto;
import br.com.alberflex.model.dto.OrcamentoItem;
import br.com.alberflex.model.exception.ValidacaoException;
import br.com.alberflex.util.ValidarCampos;
import java.io.IOException;
import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JComboBox;
import javax.swing.JOptionPane;
import javax.swing.text.JTextComponent;

/**
 * Inclui item manualmente na tela SVEN034.
 * @author Israel Murat Corrêa
 * @since 19/02/2021
 */
public class SVEN034scr02AdicionarItem extends javax.swing.JDialog {
    
    private final OrcamentoItem itemOrcamento;
    private final ItemProduto itemProduto;
    private final ItemProdutoBO gestaoItemProduto = new ItemProdutoBO();
    private final SVEN034scrImportacaoItensOrcamentoFV telaPai;

    public SVEN034scr02AdicionarItem(java.awt.Frame parent, boolean modal, SVEN034scrImportacaoItensOrcamentoFV telaPai) {
        super(parent, modal);
        initComponents();
        this.telaPai = telaPai;
        itemOrcamento = new OrcamentoItem();
        itemOrcamento.setEmpresa(new Empresa(sysVariaveis.getCodEmpresa()));
        itemProduto = new ItemProduto();
        itemProduto.setEmpresa(itemOrcamento.getEmpresa());
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel2 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jTextFieldQuantidade = new javax.swing.JTextField();
        jLabel5 = new javax.swing.JLabel();
        jTextFieldCodItem = new javax.swing.JTextField();
        jButtonSair = new javax.swing.JButton();
        jButtonEfetivar = new javax.swing.JButton();
        jComboBoxGrade1 = new javax.swing.JComboBox<>();
        jLabel2 = new javax.swing.JLabel();
        jComboBoxGrade2 = new javax.swing.JComboBox<>();
        jLabel3 = new javax.swing.JLabel();
        jComboBoxGrade3 = new javax.swing.JComboBox<>();
        jLabel6 = new javax.swing.JLabel();
        jComboBoxGrade4 = new javax.swing.JComboBox<>();
        jLabel7 = new javax.swing.JLabel();
        jComboBoxGrade5 = new javax.swing.JComboBox<>();
        jLabel8 = new javax.swing.JLabel();
        jTextFieldPrecoUnitario = new javax.swing.JTextField();
        jLabel9 = new javax.swing.JLabel();
        jTextFieldAmbiente = new javax.swing.JTextField();
        jTextFieldAgrupamento = new javax.swing.JTextField();
        jLabel10 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DO_NOTHING_ON_CLOSE);
        setPreferredSize(new java.awt.Dimension(425, 440));
        setType(java.awt.Window.Type.POPUP);

        jPanel2.setBackground(new java.awt.Color(208, 224, 246));
        jPanel2.setBorder(javax.swing.BorderFactory.createEtchedBorder());

        jLabel1.setFont(new java.awt.Font("Verdana", 1, 10)); // NOI18N
        jLabel1.setText("Grade1:");

        jLabel4.setFont(new java.awt.Font("Verdana", 1, 10)); // NOI18N
        jLabel4.setText("* Quantidade:");

        jTextFieldQuantidade.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        jTextFieldQuantidade.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                jTextFieldQuantidadeKeyTyped(evt);
            }
        });

        jLabel5.setFont(new java.awt.Font("Verdana", 1, 10)); // NOI18N
        jLabel5.setText("* Cód. Item:");

        jTextFieldCodItem.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        jTextFieldCodItem.setToolTipText("Nº Pedido");
        jTextFieldCodItem.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusLost(java.awt.event.FocusEvent evt) {
                jTextFieldCodItemFocusLost(evt);
            }
        });

        jButtonSair.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/Log Out.png"))); // NOI18N
        jButtonSair.setToolTipText("Cancelar Operação");
        jButtonSair.setContentAreaFilled(false);
        jButtonSair.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButtonSairActionPerformed(evt);
            }
        });

        jButtonEfetivar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/7881_32x32.png"))); // NOI18N
        jButtonEfetivar.setToolTipText("Efetivar Operação");
        jButtonEfetivar.setContentAreaFilled(false);
        jButtonEfetivar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButtonEfetivarActionPerformed(evt);
            }
        });

        jComboBoxGrade1.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N

        jLabel2.setFont(new java.awt.Font("Verdana", 1, 10)); // NOI18N
        jLabel2.setText("Grade2:");

        jComboBoxGrade2.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N

        jLabel3.setFont(new java.awt.Font("Verdana", 1, 10)); // NOI18N
        jLabel3.setText("Grade3:");

        jComboBoxGrade3.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N

        jLabel6.setFont(new java.awt.Font("Verdana", 1, 10)); // NOI18N
        jLabel6.setText("Grade4:");

        jComboBoxGrade4.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N

        jLabel7.setFont(new java.awt.Font("Verdana", 1, 10)); // NOI18N
        jLabel7.setText("Grade5:");

        jComboBoxGrade5.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N

        jLabel8.setFont(new java.awt.Font("Verdana", 1, 10)); // NOI18N
        jLabel8.setText("Preço Unitário:");

        jTextFieldPrecoUnitario.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        jTextFieldPrecoUnitario.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                jTextFieldPrecoUnitarioKeyTyped(evt);
            }
        });

        jLabel9.setFont(new java.awt.Font("Verdana", 1, 10)); // NOI18N
        jLabel9.setText("Ambiente:");

        jTextFieldAmbiente.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N

        jTextFieldAgrupamento.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N

        jLabel10.setFont(new java.awt.Font("Verdana", 1, 10)); // NOI18N
        jLabel10.setText("Agrupamento:");

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel5)
                    .addComponent(jLabel4)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(10, 10, 10)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel1)
                            .addComponent(jLabel2)
                            .addComponent(jLabel3)
                            .addComponent(jLabel6)
                            .addComponent(jLabel7)
                            .addComponent(jLabel8)
                            .addComponent(jLabel9)
                            .addComponent(jLabel10))))
                .addGap(8, 8, 8)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jTextFieldAmbiente)
                    .addComponent(jTextFieldAgrupamento)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addGap(45, 45, 45)
                                .addComponent(jButtonSair, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(30, 30, 30)
                                .addComponent(jButtonEfetivar, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(jTextFieldCodItem, javax.swing.GroupLayout.PREFERRED_SIZE, 146, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jTextFieldQuantidade, javax.swing.GroupLayout.PREFERRED_SIZE, 60, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jTextFieldPrecoUnitario, javax.swing.GroupLayout.PREFERRED_SIZE, 60, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(0, 132, Short.MAX_VALUE))
                    .addComponent(jComboBoxGrade1, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jComboBoxGrade2, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jComboBoxGrade3, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jComboBoxGrade4, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jComboBoxGrade5, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(21, 21, 21))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(22, 22, 22)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel5)
                    .addComponent(jTextFieldCodItem, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(jComboBoxGrade1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(jComboBoxGrade2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 8, Short.MAX_VALUE)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(jComboBoxGrade3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 8, Short.MAX_VALUE)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel6)
                    .addComponent(jComboBoxGrade4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 10, Short.MAX_VALUE)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel7)
                    .addComponent(jComboBoxGrade5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel4)
                    .addComponent(jTextFieldQuantidade, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel8)
                    .addComponent(jTextFieldPrecoUnitario, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel9)
                    .addComponent(jTextFieldAmbiente, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel10)
                    .addComponent(jTextFieldAgrupamento, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jButtonSair, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jButtonEfetivar, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(94, 94, 94))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jTextFieldQuantidadeKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_jTextFieldQuantidadeKeyTyped
        String caracteresAceitos = "0123456789";
        int tamanhoCampo = 10;
        ValidarCampos.formatarCampoNumerico(evt, (JTextComponent)evt.getComponent(), caracteresAceitos, tamanhoCampo);
    }//GEN-LAST:event_jTextFieldQuantidadeKeyTyped

    private void jTextFieldPrecoUnitarioKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_jTextFieldPrecoUnitarioKeyTyped
        String caracteresAceitos = "0123456789.";
        BigDecimal tamanhoCampo = new BigDecimal("17.6");
        ValidarCampos.formatarCampoDecimal(evt, (JTextComponent)evt.getComponent(), caracteresAceitos, tamanhoCampo);
    }//GEN-LAST:event_jTextFieldPrecoUnitarioKeyTyped

    private void jTextFieldCodItemFocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_jTextFieldCodItemFocusLost
        resetarOpcoesGrade();
        if (!jTextFieldCodItem.getText().trim().isEmpty()) {
            jTextFieldCodItem.setText(jTextFieldCodItem.getText().trim().toUpperCase());
            itemProduto.setCodItem(jTextFieldCodItem.getText().trim());
            try {
                gestaoItemProduto.adicionarOpcoesGrade(itemProduto);
                preencherComboGrade(jComboBoxGrade1, itemProduto.getOpcoesGrade1());
                preencherComboGrade(jComboBoxGrade2, itemProduto.getOpcoesGrade2());
                preencherComboGrade(jComboBoxGrade3, itemProduto.getOpcoesGrade3());
                preencherComboGrade(jComboBoxGrade4, itemProduto.getOpcoesGrade4());
                preencherComboGrade(jComboBoxGrade5, itemProduto.getOpcoesGrade5());
            } catch (ClassNotFoundException | SQLException | IOException ex) {
                Logger.getLogger(SVEN034scr02AdicionarItem.class.getName()).log(Level.SEVERE, null, ex);
                JOptionPane.showMessageDialog(this, "Erro ao buscar grades do item: " + ex.getMessage(), "Erro!", JOptionPane.ERROR_MESSAGE);
                jTextFieldCodItem.setText("");
            }
        }
    }//GEN-LAST:event_jTextFieldCodItemFocusLost

    private void jButtonSairActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonSairActionPerformed
        dispose();
    }//GEN-LAST:event_jButtonSairActionPerformed

    private void jButtonEfetivarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonEfetivarActionPerformed
        try {
            validarCamposObrigatorios();
            BigDecimal qtd = (!jTextFieldQuantidade.getText().trim().isEmpty() 
                    ? new BigDecimal(jTextFieldQuantidade.getText().trim()) : null);
            BigDecimal precoUnit = (!jTextFieldPrecoUnitario.getText().trim().isEmpty() 
                    ? new BigDecimal(jTextFieldPrecoUnitario.getText().trim()) : null);
            definirGrades();
            itemOrcamento.setItem(itemProduto);
            itemOrcamento.setQtdItem(qtd);
            itemOrcamento.setPrecoUnit(precoUnit);
            itemOrcamento.setAmbiente(new Ambiente(itemOrcamento.getEmpresa().getCodEmpresa(), jTextFieldAmbiente.getText().trim()));
            itemOrcamento.setAgrupamento(new Agrupamento(itemOrcamento.getEmpresa().getCodEmpresa(), jTextFieldAgrupamento.getText().trim()));
            telaPai.adicionarItem(itemOrcamento);
            dispose();
        } catch (ValidacaoException | IOException | ClassNotFoundException | SQLException ex) {
            Logger.getLogger(SVEN034scr02AdicionarItem.class.getName()).log(Level.SEVERE, null, ex);
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Erro!", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_jButtonEfetivarActionPerformed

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
            java.util.logging.Logger.getLogger(SVEN034scr02AdicionarItem.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(SVEN034scr02AdicionarItem.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(SVEN034scr02AdicionarItem.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(SVEN034scr02AdicionarItem.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>

        /* Create and display the dialog */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                SVEN034scr02AdicionarItem dialog = new SVEN034scr02AdicionarItem(new javax.swing.JFrame(), true, null);
                dialog.addWindowListener(new java.awt.event.WindowAdapter() {
                    @Override
                    public void windowClosing(java.awt.event.WindowEvent e) {
                        System.exit(0);
                    }
                });
                dialog.setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButtonEfetivar;
    private javax.swing.JButton jButtonSair;
    private javax.swing.JComboBox<String> jComboBoxGrade1;
    private javax.swing.JComboBox<String> jComboBoxGrade2;
    private javax.swing.JComboBox<String> jComboBoxGrade3;
    private javax.swing.JComboBox<String> jComboBoxGrade4;
    private javax.swing.JComboBox<String> jComboBoxGrade5;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JTextField jTextFieldAgrupamento;
    private javax.swing.JTextField jTextFieldAmbiente;
    private javax.swing.JTextField jTextFieldCodItem;
    private javax.swing.JTextField jTextFieldPrecoUnitario;
    private javax.swing.JTextField jTextFieldQuantidade;
    // End of variables declaration//GEN-END:variables

    private void resetarOpcoesGrade() {
        jComboBoxGrade1.removeAllItems();
        jComboBoxGrade2.removeAllItems();
        jComboBoxGrade3.removeAllItems();
        jComboBoxGrade4.removeAllItems();
        jComboBoxGrade5.removeAllItems();
        itemProduto.resetarOpcoesGrade();
    }
    
    private void preencherComboGrade(JComboBox<String> jComboBox, List<AlbGrade> opcoesGrade) {
        opcoesGrade.forEach(opcaoGrade -> {
            jComboBox.addItem(opcaoGrade.getCodGrade().trim() + " - " + opcaoGrade.getDes_tip_grade().trim());
        });
    }
    
    private void validarCamposObrigatorios() throws ValidacaoException {
        if (jTextFieldCodItem.getText().trim().isEmpty() || jTextFieldQuantidade.getText().trim().isEmpty()) {
            throw new ValidacaoException("Campos com asterisco são de preenchimento obrigatório!");
        }
    }
    
    private void definirGrades() {
        if (jComboBoxGrade1.getSelectedIndex() >= 0)
            itemProduto.setGrade1(itemProduto.getOpcoesGrade1().get(jComboBoxGrade1.getSelectedIndex()));
        if (jComboBoxGrade2.getSelectedIndex() >= 0)
            itemProduto.setGrade2(itemProduto.getOpcoesGrade2().get(jComboBoxGrade2.getSelectedIndex()));
        if (jComboBoxGrade3.getSelectedIndex() >= 0)
            itemProduto.setGrade3(itemProduto.getOpcoesGrade3().get(jComboBoxGrade3.getSelectedIndex()));
        if (jComboBoxGrade4.getSelectedIndex() >= 0)
            itemProduto.setGrade4(itemProduto.getOpcoesGrade4().get(jComboBoxGrade4.getSelectedIndex()));
        if (jComboBoxGrade5.getSelectedIndex() >= 0)
            itemProduto.setGrade5(itemProduto.getOpcoesGrade5().get(jComboBoxGrade5.getSelectedIndex()));
    }
    
}
