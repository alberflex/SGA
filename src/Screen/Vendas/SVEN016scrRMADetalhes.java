package Screen.Vendas;

import API.sysVariaveis;
import Tabelas.Vendas.tblAlbRmaObs;
import java.io.IOException;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;

public class SVEN016scrRMADetalhes extends javax.swing.JInternalFrame {

    private String oper = "indef";
    private tblAlbRmaObs tabela = new tblAlbRmaObs();
    private String numRma = "";
    private String codEmpresa = (new sysVariaveis()).getCodEmpresa();
        
    public SVEN016scrRMADetalhes() {
        initComponents();
        setEditar(false);
    }

    public SVEN016scrRMADetalhes(String n) {
        this.numRma = n;
        initComponents();
        setEditar(false);
    }
    
    private void setEditar(boolean status) {
        
        // Navegação
        btnPrimeiro.setEnabled(status);
        btnAnterior.setEnabled(status);
        btnProximo.setEnabled(status);
        btnUltimo.setEnabled(status);

        // Controle
        btnConsultar.setEnabled(false);
        btnIncluir.setEnabled(status);
        btnAlterar.setEnabled(false);
        btnExcluir.setEnabled(false);

        // Ação
        btnConfirmar.setEnabled(!status);
        btnCancelar.setEnabled(!status);

        // Campos
        txtDenObservacao.setEnabled(!status);
        chbIesQuestiona.setEnabled(!status);
        
    }
    
    private void atualizar() {
        if (tabela.getRows() > 0) {
            txtNumSequencia.setText(Integer.toString(tabela.getNumSequencia()));
            txtDenObservacao.setText(tabela.getDenObservacao());
            chbIesQuestiona.setSelected(tabela.getIesQuestiona());
        } else {
            limpar();
        }         
    }
    
    private void limpar() {
        txtNumSequencia.setText("");
        txtDenObservacao.setText("");
        chbIesQuestiona.setSelected(false);
    }
        
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        btnPrimeiro = new javax.swing.JButton();
        btnAnterior = new javax.swing.JButton();
        btnProximo = new javax.swing.JButton();
        btnUltimo = new javax.swing.JButton();
        btnConsultar = new javax.swing.JButton();
        btnIncluir = new javax.swing.JButton();
        btnAlterar = new javax.swing.JButton();
        btnExcluir = new javax.swing.JButton();
        btnConfirmar = new javax.swing.JButton();
        btnCancelar = new javax.swing.JButton();
        jPanel2 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        txtNumSequencia = new javax.swing.JTextField();
        jLabel5 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        txtNumRma = new javax.swing.JTextField();
        chbIesQuestiona = new javax.swing.JCheckBox();
        jScrollPane1 = new javax.swing.JScrollPane();
        txtDenObservacao = new javax.swing.JTextArea();

        setBackground(new java.awt.Color(255, 255, 255));
        setClosable(true);
        setTitle("SVEN016 - Detalhes da RMA");
        getContentPane().setLayout(null);

        jPanel1.setBackground(new java.awt.Color(208, 224, 246));
        jPanel1.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        jPanel1.setLayout(null);

        btnPrimeiro.setBackground(new java.awt.Color(255, 255, 255));
        btnPrimeiro.setFont(new java.awt.Font("Verdana", 0, 10));
        btnPrimeiro.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/7848_32x32.png"))); // NOI18N
        btnPrimeiro.setToolTipText("Primeiro");
        btnPrimeiro.setContentAreaFilled(false);
        btnPrimeiro.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnPrimeiroActionPerformed(evt);
            }
        });
        jPanel1.add(btnPrimeiro);
        btnPrimeiro.setBounds(5, 5, 40, 40);

        btnAnterior.setBackground(new java.awt.Color(255, 255, 255));
        btnAnterior.setFont(new java.awt.Font("Verdana", 0, 10));
        btnAnterior.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/7856_32x32.png"))); // NOI18N
        btnAnterior.setToolTipText("Anterior");
        btnAnterior.setContentAreaFilled(false);
        btnAnterior.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAnteriorActionPerformed(evt);
            }
        });
        jPanel1.add(btnAnterior);
        btnAnterior.setBounds(45, 5, 40, 40);

        btnProximo.setBackground(new java.awt.Color(255, 255, 255));
        btnProximo.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        btnProximo.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/7854_32x32.png"))); // NOI18N
        btnProximo.setToolTipText("Próximo");
        btnProximo.setContentAreaFilled(false);
        btnProximo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnProximoActionPerformed(evt);
            }
        });
        jPanel1.add(btnProximo);
        btnProximo.setBounds(85, 5, 40, 40);

        btnUltimo.setBackground(new java.awt.Color(255, 255, 255));
        btnUltimo.setFont(new java.awt.Font("Verdana", 0, 10));
        btnUltimo.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/7850_32x32.png"))); // NOI18N
        btnUltimo.setToolTipText("Último");
        btnUltimo.setContentAreaFilled(false);
        btnUltimo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnUltimoActionPerformed(evt);
            }
        });
        jPanel1.add(btnUltimo);
        btnUltimo.setBounds(125, 5, 40, 40);

        btnConsultar.setBackground(new java.awt.Color(255, 255, 255));
        btnConsultar.setFont(new java.awt.Font("Verdana", 0, 10));
        btnConsultar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/1408_32x32.png"))); // NOI18N
        btnConsultar.setToolTipText("Consultar");
        btnConsultar.setContentAreaFilled(false);
        btnConsultar.setEnabled(false);
        btnConsultar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnConsultarActionPerformed(evt);
            }
        });
        jPanel1.add(btnConsultar);
        btnConsultar.setBounds(200, 5, 40, 40);

        btnIncluir.setBackground(new java.awt.Color(255, 255, 255));
        btnIncluir.setFont(new java.awt.Font("Verdana", 0, 10));
        btnIncluir.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/1588_32x32.png"))); // NOI18N
        btnIncluir.setToolTipText("Incluir");
        btnIncluir.setContentAreaFilled(false);
        btnIncluir.setEnabled(false);
        btnIncluir.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnIncluirActionPerformed(evt);
            }
        });
        jPanel1.add(btnIncluir);
        btnIncluir.setBounds(240, 5, 40, 40);

        btnAlterar.setBackground(new java.awt.Color(255, 255, 255));
        btnAlterar.setFont(new java.awt.Font("Verdana", 0, 10));
        btnAlterar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/1957_32x32.png"))); // NOI18N
        btnAlterar.setToolTipText("Alterar");
        btnAlterar.setContentAreaFilled(false);
        btnAlterar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAlterarActionPerformed(evt);
            }
        });
        jPanel1.add(btnAlterar);
        btnAlterar.setBounds(280, 5, 40, 40);

        btnExcluir.setBackground(new java.awt.Color(255, 255, 255));
        btnExcluir.setFont(new java.awt.Font("Verdana", 0, 10));
        btnExcluir.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/2188_32x32.png"))); // NOI18N
        btnExcluir.setToolTipText("Excluir");
        btnExcluir.setContentAreaFilled(false);
        btnExcluir.setEnabled(false);
        btnExcluir.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnExcluirActionPerformed(evt);
            }
        });
        jPanel1.add(btnExcluir);
        btnExcluir.setBounds(320, 5, 40, 40);

        btnConfirmar.setBackground(new java.awt.Color(255, 255, 255));
        btnConfirmar.setFont(new java.awt.Font("Verdana", 0, 10));
        btnConfirmar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/7881_32x32.png"))); // NOI18N
        btnConfirmar.setToolTipText("Confirmar");
        btnConfirmar.setContentAreaFilled(false);
        btnConfirmar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnConfirmarActionPerformed(evt);
            }
        });
        jPanel1.add(btnConfirmar);
        btnConfirmar.setBounds(390, 5, 40, 40);

        btnCancelar.setBackground(new java.awt.Color(255, 255, 255));
        btnCancelar.setFont(new java.awt.Font("Verdana", 0, 10));
        btnCancelar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/7694_32x32.png"))); // NOI18N
        btnCancelar.setToolTipText("Cancelar");
        btnCancelar.setContentAreaFilled(false);
        btnCancelar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCancelarActionPerformed(evt);
            }
        });
        jPanel1.add(btnCancelar);
        btnCancelar.setBounds(430, 5, 40, 40);

        getContentPane().add(jPanel1);
        jPanel1.setBounds(0, 0, 490, 50);

        jPanel2.setBackground(new java.awt.Color(208, 224, 246));
        jPanel2.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        jPanel2.setLayout(null);

        jLabel1.setFont(new java.awt.Font("Verdana", 0, 10));
        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel1.setText("Sequencia:");
        jPanel2.add(jLabel1);
        jLabel1.setBounds(20, 35, 70, 20);

        txtNumSequencia.setEditable(false);
        txtNumSequencia.setFont(new java.awt.Font("Verdana", 0, 10));
        jPanel2.add(txtNumSequencia);
        txtNumSequencia.setBounds(100, 35, 80, 20);

        jLabel5.setFont(new java.awt.Font("Verdana", 0, 10));
        jLabel5.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel5.setText("Observação:");
        jPanel2.add(jLabel5);
        jLabel5.setBounds(20, 60, 70, 14);

        jLabel2.setFont(new java.awt.Font("Verdana", 0, 10));
        jLabel2.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel2.setText("RMA:");
        jPanel2.add(jLabel2);
        jLabel2.setBounds(20, 10, 70, 20);

        txtNumRma.setEditable(false);
        txtNumRma.setFont(new java.awt.Font("Verdana", 0, 10));
        jPanel2.add(txtNumRma);
        txtNumRma.setBounds(100, 10, 80, 20);

        chbIesQuestiona.setBackground(new java.awt.Color(208, 224, 246));
        chbIesQuestiona.setFont(new java.awt.Font("Verdana", 0, 10));
        chbIesQuestiona.setText("Requer Resposta");
        chbIesQuestiona.setEnabled(false);
        chbIesQuestiona.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                chbIesQuestionaActionPerformed(evt);
            }
        });
        jPanel2.add(chbIesQuestiona);
        chbIesQuestiona.setBounds(100, 170, 150, 23);

        txtDenObservacao.setColumns(20);
        txtDenObservacao.setRows(5);
        txtDenObservacao.setEnabled(false);
        jScrollPane1.setViewportView(txtDenObservacao);

        jPanel2.add(jScrollPane1);
        jScrollPane1.setBounds(100, 60, 360, 96);

        getContentPane().add(jPanel2);
        jPanel2.setBounds(0, 50, 480, 200);

        setBounds(10, 10, 486, 281);
    }// </editor-fold>//GEN-END:initComponents

    private void btnCancelarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCancelarActionPerformed
        setEditar(true);
        this.oper = "indef";
        atualizar();
    }//GEN-LAST:event_btnCancelarActionPerformed

    private void btnExcluirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnExcluirActionPerformed
        if (tabela.getRows() > 0) {
            this.oper = "excluir";                      
            btnConfirmar.setEnabled(true);
            btnConfirmar.doClick();
            btnConfirmar.setEnabled(false);
        } else {
            JOptionPane.showMessageDialog(null, "É necessário consultar o registro.", "ATENÇÃO!", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btnExcluirActionPerformed

    private void btnAlterarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAlterarActionPerformed
        if ( tabela.getRows() > 0 ) {
            this.oper = "alterar";
            setEditar(false);
        } else {
            JOptionPane.showMessageDialog(null, "É necessário consultar o registro.", "ATENÇÃO!", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btnAlterarActionPerformed

    private void btnIncluirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnIncluirActionPerformed
        this.oper = "incluir";
        setEditar(false);
        limpar();
    }//GEN-LAST:event_btnIncluirActionPerformed

    private void btnConfirmarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnConfirmarActionPerformed

        // Incluir
        if (this.oper.equals("incluir")) {
            setEditar(true);
            try {
                    tabela.incluir(Integer.parseInt(txtNumRma.getText()), txtDenObservacao.getText(), chbIesQuestiona.isSelected(), codEmpresa);

            } catch (SQLException ex) {
                Logger.getLogger(SVEN016scrRMADetalhes.class.getName()).log(Level.SEVERE, null, ex);
            } catch (ClassNotFoundException ex) {
                Logger.getLogger(SVEN016scrRMADetalhes.class.getName()).log(Level.SEVERE, null, ex);
            } catch (IOException ex) {
                Logger.getLogger(SVEN016scrRMADetalhes.class.getName()).log(Level.SEVERE, null, ex);
            }
        }

        // Excluir
        if (this.oper.equals("excluir")) {
            setEditar(true);
            if (!tabela.excluir(Integer.parseInt(txtNumRma.getText()), Integer.parseInt(txtNumSequencia.getText()), codEmpresa)) {
                JOptionPane.showMessageDialog(null, "Erro ao tentar excluir o registro.", "ERRO!", JOptionPane.ERROR_MESSAGE);
            }            
        }

        // Alterar
        if (this.oper.equals("alterar")) {
            setEditar(true);
            int num_rma = Integer.parseInt(txtNumRma.getText());
            int numSequencia = Integer.parseInt(txtNumSequencia.getText());
            String denObservacao = txtDenObservacao.getText();
            tabela.alterar(num_rma, numSequencia, denObservacao, chbIesQuestiona.isSelected(), codEmpresa);
        }

        tabela.filtrar(Integer.parseInt(txtNumRma.getText()), codEmpresa);
        tabela.Buscar();
        atualizar();

        /*
        if ( this.oper.equals("consultar") ) {
            setEditar(true);
            txtNumSequencia.setEditable(false);
            int codprog = 0;
            if ( txtNumSequencia.getText().trim().length() > 0 ) {
                try {
                    codprog = Integer.parseInt(txtNumSequencia.getText().trim());
                } catch ( NumberFormatException exc ) {
                    codprog = 0;
                }
            }
            
            atualizar();
        }                            
        */
    }//GEN-LAST:event_btnConfirmarActionPerformed

    private void btnConsultarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnConsultarActionPerformed
        /*
        this.oper = "consultar";
        Limpar();
        setEditar(true);
        txtNumSequencia.setEditable(true);
        */
    }//GEN-LAST:event_btnConsultarActionPerformed

    private void btnUltimoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnUltimoActionPerformed
        tabela.Ultimo();
        atualizar();
    }//GEN-LAST:event_btnUltimoActionPerformed

    private void btnProximoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnProximoActionPerformed
        tabela.Proximo();
        atualizar();
    }//GEN-LAST:event_btnProximoActionPerformed

    private void btnAnteriorActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAnteriorActionPerformed
        tabela.Anterior();
        atualizar();
    }//GEN-LAST:event_btnAnteriorActionPerformed

    private void btnPrimeiroActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPrimeiroActionPerformed
        tabela.Primeiro();
        atualizar();
    }//GEN-LAST:event_btnPrimeiroActionPerformed

    private void chbIesQuestionaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_chbIesQuestionaActionPerformed
        // TODO add your handling code here:
}//GEN-LAST:event_chbIesQuestionaActionPerformed
    
    public void filtrarExterno(String n) {
        int num_rma = Integer.parseInt(n);
        setEditar(true);
        txtNumRma.setText(n);
        txtNumRma.setEditable(false);
        txtNumSequencia.setEditable(false);
        tabela.filtrar(num_rma, codEmpresa);
        tabela.Buscar();
        atualizar();        
    }
    
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAlterar;
    private javax.swing.JButton btnAnterior;
    private javax.swing.JButton btnCancelar;
    private javax.swing.JButton btnConfirmar;
    private javax.swing.JButton btnConsultar;
    private javax.swing.JButton btnExcluir;
    private javax.swing.JButton btnIncluir;
    private javax.swing.JButton btnPrimeiro;
    private javax.swing.JButton btnProximo;
    private javax.swing.JButton btnUltimo;
    private javax.swing.JCheckBox chbIesQuestiona;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTextArea txtDenObservacao;
    private javax.swing.JTextField txtNumRma;
    private javax.swing.JTextField txtNumSequencia;
    // End of variables declaration//GEN-END:variables
    
}
