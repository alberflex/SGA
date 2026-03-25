package Screen.Expedicao;

import API.sysVariaveis;
import Tabelas.tblParametros;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;
import util.Data;

public class SEXP002scrFecCarregamento extends javax.swing.JInternalFrame {
    
    private String oper = "indef";
    private tblParametros tblParam = new tblParametros();            
    private Data datCarregProgram = new Data();
    
    public SEXP002scrFecCarregamento() {
        initComponents();
        setEditar(false);
        
        // Verifica permissões do usuário
        btnAlterar.setEnabled(sysVariaveis.getUserGrant("FECCARREGAMENTO", "A"));        
        
        // Recupera valor do Parâmetro
        tblParam.Buscar();
        datCarregProgram.setData(tblParam.getTimestamp("dat_carreg_program"));
        txtDatCarregProgram.setText(datCarregProgram.getDia() + "/" + (datCarregProgram.getMes() + 1) + "/" + datCarregProgram.getAno());
    }            
    
    private void setEditar(boolean status) {        
        btnConfirmar.setEnabled(status);
        btnCancelar.setEnabled(status);        
        txtDatCarregProgram.setEditable(status);                  
    }
    
    private void Atualizar() {
        Limpar();        
    }
    
    private void Limpar() {
        txtDatCarregProgram.setText("");        
    }

    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        btnPrimeiro = new javax.swing.JButton();
        btnAnterior = new javax.swing.JButton();
        btnProximo = new javax.swing.JButton();
        btnUltimo = new javax.swing.JButton();
        btnConsultar = new javax.swing.JButton();
        btnConfirmar = new javax.swing.JButton();
        btnCancelar = new javax.swing.JButton();
        btnIncluir = new javax.swing.JButton();
        btnAlterar = new javax.swing.JButton();
        btnExcluir = new javax.swing.JButton();
        jPanel2 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        txtDatCarregProgram = new javax.swing.JTextField();

        setBackground(new java.awt.Color(255, 255, 255));
        setClosable(true);
        setTitle("SEXP002 - Cadastro de Fechamento de Carregamento");
        getContentPane().setLayout(null);

        jPanel1.setBackground(new java.awt.Color(208, 224, 246));
        jPanel1.setBorder(javax.swing.BorderFactory.createTitledBorder(""));
        jPanel1.setLayout(null);

        btnPrimeiro.setBackground(new java.awt.Color(255, 255, 255));
        btnPrimeiro.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        btnPrimeiro.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/7848_32x32.png"))); // NOI18N
        btnPrimeiro.setToolTipText("Primeiro");
        btnPrimeiro.setContentAreaFilled(false);
        btnPrimeiro.setEnabled(false);
        btnPrimeiro.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnPrimeiroActionPerformed(evt);
            }
        });
        jPanel1.add(btnPrimeiro);
        btnPrimeiro.setBounds(5, 5, 40, 40);

        btnAnterior.setBackground(new java.awt.Color(255, 255, 255));
        btnAnterior.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        btnAnterior.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/7856_32x32.png"))); // NOI18N
        btnAnterior.setToolTipText("Anterior");
        btnAnterior.setContentAreaFilled(false);
        btnAnterior.setEnabled(false);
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
        btnProximo.setEnabled(false);
        btnProximo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnProximoActionPerformed(evt);
            }
        });
        jPanel1.add(btnProximo);
        btnProximo.setBounds(85, 5, 40, 40);

        btnUltimo.setBackground(new java.awt.Color(255, 255, 255));
        btnUltimo.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        btnUltimo.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/7850_32x32.png"))); // NOI18N
        btnUltimo.setToolTipText("Ultimo");
        btnUltimo.setContentAreaFilled(false);
        btnUltimo.setEnabled(false);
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

        getContentPane().add(jPanel1);
        jPanel1.setBounds(0, 0, 490, 50);

        jPanel2.setBackground(new java.awt.Color(208, 224, 246));
        jPanel2.setBorder(javax.swing.BorderFactory.createTitledBorder(""));
        jPanel2.setLayout(null);

        jLabel1.setFont(new java.awt.Font("Verdana", 0, 10));
        jLabel1.setText("Data Carregamento:");
        jPanel2.add(jLabel1);
        jLabel1.setBounds(260, 10, 120, 20);

        txtDatCarregProgram.setFont(new java.awt.Font("Verdana", 0, 10));
        jPanel2.add(txtDatCarregProgram);
        txtDatCarregProgram.setBounds(380, 10, 90, 20);

        getContentPane().add(jPanel2);
        jPanel2.setBounds(0, 50, 490, 50);

        setBounds(10, 10, 498, 127);
    }// </editor-fold>//GEN-END:initComponents

    private void btnCancelarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCancelarActionPerformed
        txtDatCarregProgram.setText(datCarregProgram.getDia() + "/" + (datCarregProgram.getMes() + 1) + "/" + datCarregProgram.getAno());
        setEditar(false);
        btnAlterar.setEnabled(true);        
        /*
            try {
            this.setClosed(true);//GEN-LAST:event_btnCancelarActionPerformed
            } catch (PropertyVetoException ex) {
            Logger.getLogger(scrFecSemana.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
        */
    }                                           

    private void btnConfirmarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnConfirmarActionPerformed
        
        boolean ok = true;
        
        if (this.oper.equals("alterar")) {
            
            // Verifica se data digitada está ok
            SimpleDateFormat df = new SimpleDateFormat("dd/MM/yyyy");
            try {
                Date d = df.parse(txtDatCarregProgram.getText());
            } catch (ParseException ex) {
                JOptionPane.showMessageDialog(this, "A data digitada está incorreta!");
                txtDatCarregProgram.requestFocus();
                ok = false;
                Logger.getLogger(SEXP002scrFecCarregamento.class.getName()).log(Level.SEVERE, null, ex);
            }
            
            List param = new ArrayList();
            param.add(txtDatCarregProgram.getText());
            
            // Atualiza tabela com novo valor
            if (ok) {
                tblParametros p = new tblParametros();
                p.setCampos(new String[] {"dat_carreg_program"});
                p.setTipos(new String[] {tblParametros.TIMESTAMP});
                p.setParam(param);
                p.setAutoCommit(false);
                if (p.Update() == 1) {
                    p.commit();       
                    tblParam.Buscar();
                    datCarregProgram.setData(tblParam.getTimestamp("dat_carreg_program"));
                    txtDatCarregProgram.setText(datCarregProgram.getDia() + "/" + (datCarregProgram.getMes() + 1) + "/" + datCarregProgram.getAno());
                } else {
                    p.rollback();
                }
            }
                        
            setEditar(false);                
            btnAlterar.setEnabled(true);           
        }                        
                      
    }//GEN-LAST:event_btnConfirmarActionPerformed

    private void btnAlterarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAlterarActionPerformed
        if (tblParam.getRows() > 0) {
            this.oper = "alterar";
            setEditar(true);
            btnAlterar.setEnabled(false);
            txtDatCarregProgram.requestFocus();
        } else {
            JOptionPane.showMessageDialog(null, "É necessário consultar o registro.", "ATENÇÃO!", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btnAlterarActionPerformed

private void btnExcluirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnExcluirActionPerformed
    //
}//GEN-LAST:event_btnExcluirActionPerformed

private void btnIncluirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnIncluirActionPerformed
    //
}//GEN-LAST:event_btnIncluirActionPerformed

private void btnConsultarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnConsultarActionPerformed
    //
}//GEN-LAST:event_btnConsultarActionPerformed

private void btnUltimoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnUltimoActionPerformed
    //
}//GEN-LAST:event_btnUltimoActionPerformed

private void btnProximoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnProximoActionPerformed
    //
}//GEN-LAST:event_btnProximoActionPerformed

private void btnAnteriorActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAnteriorActionPerformed
    //
}//GEN-LAST:event_btnAnteriorActionPerformed

private void btnPrimeiroActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPrimeiroActionPerformed
    //
}//GEN-LAST:event_btnPrimeiroActionPerformed
                         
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
    private javax.swing.JLabel jLabel1;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JTextField txtDatCarregProgram;
    // End of variables declaration//GEN-END:variables
    
}
