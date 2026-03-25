package Screen.ForcaVendas;

import br.com.alberflex.model.dao.AlbConsultaForcaVendasDAO;
import br.com.alberflex.model.dto.AlbConsultaOrçamentoForcaVendaDTO;
import java.awt.Color;
import java.awt.Component;
import java.awt.Cursor;
import java.awt.event.KeyEvent;
import java.io.File;
import java.io.FileOutputStream;
import java.util.LinkedList;
import java.util.List;
import javax.swing.JFileChooser;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import org.apache.poi.hssf.usermodel.HSSFRow;
import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;

public class SFOR001scrAlterarRepre extends javax.swing.JInternalFrame {

    SFOR001scrConsultaOrcamento telaAnterior;
    AlbConsultaForcaVendasDAO dao = new AlbConsultaForcaVendasDAO();

    public SFOR001scrAlterarRepre() {
        initComponents();

    }

    public SFOR001scrAlterarRepre(String orcamento, SFOR001scrConsultaOrcamento tela) {
        initComponents();
        txOrcamento.setText(orcamento);
        txOrcamento.setEnabled(false);
        telaAnterior = tela;
    }


    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel3 = new javax.swing.JPanel();
        txVendedorNovo = new javax.swing.JTextField();
        jLabel5 = new javax.swing.JLabel();
        txRepreNovo = new javax.swing.JTextField();
        jLabel6 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        txRepreNovoNome = new javax.swing.JTextField();
        jLabel9 = new javax.swing.JLabel();
        txRepreAdicNovo = new javax.swing.JTextField();
        jLabel10 = new javax.swing.JLabel();
        txVendedorNovoNome = new javax.swing.JTextField();
        jLabel11 = new javax.swing.JLabel();
        txRepreAdicNovoNome = new javax.swing.JTextField();
        btAlterar = new javax.swing.JButton();
        jLabel22 = new javax.swing.JLabel();
        txTabelaNovo = new javax.swing.JTextField();
        btnConfirmar = new javax.swing.JButton();
        btnCancela = new javax.swing.JButton();
        btnLimpar = new javax.swing.JButton();
        btnAdicionar = new javax.swing.JButton();
        btnObs = new javax.swing.JButton();
        jPanel4 = new javax.swing.JPanel();
        txOrcamento = new javax.swing.JTextField();
        jLabel12 = new javax.swing.JLabel();
        txVendedor = new javax.swing.JTextField();
        jLabel13 = new javax.swing.JLabel();
        txRepre = new javax.swing.JTextField();
        jLabel14 = new javax.swing.JLabel();
        jLabel15 = new javax.swing.JLabel();
        txRepreNome = new javax.swing.JTextField();
        jLabel16 = new javax.swing.JLabel();
        txRepreAdic = new javax.swing.JTextField();
        jLabel17 = new javax.swing.JLabel();
        txVendedorNome = new javax.swing.JTextField();
        jLabel18 = new javax.swing.JLabel();
        txRepreAdicNome = new javax.swing.JTextField();
        jLabel21 = new javax.swing.JLabel();
        txTabela = new javax.swing.JTextField();
        jPanel5 = new javax.swing.JPanel();
        jLabel19 = new javax.swing.JLabel();
        jPanel6 = new javax.swing.JPanel();
        jLabel20 = new javax.swing.JLabel();

        setBackground(new java.awt.Color(255, 255, 255));
        setClosable(true);
        setTitle("SFOR001 - Alterar Orçamento");
        addInternalFrameListener(new javax.swing.event.InternalFrameListener() {
            public void internalFrameActivated(javax.swing.event.InternalFrameEvent evt) {
            }
            public void internalFrameClosed(javax.swing.event.InternalFrameEvent evt) {
            }
            public void internalFrameClosing(javax.swing.event.InternalFrameEvent evt) {
            }
            public void internalFrameDeactivated(javax.swing.event.InternalFrameEvent evt) {
            }
            public void internalFrameDeiconified(javax.swing.event.InternalFrameEvent evt) {
            }
            public void internalFrameIconified(javax.swing.event.InternalFrameEvent evt) {
            }
            public void internalFrameOpened(javax.swing.event.InternalFrameEvent evt) {
                formInternalFrameOpened(evt);
            }
        });
        getContentPane().setLayout(null);

        jPanel3.setBackground(new java.awt.Color(208, 224, 246));
        jPanel3.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        jPanel3.setLayout(null);

        txVendedorNovo.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        txVendedorNovo.addCaretListener(new javax.swing.event.CaretListener() {
            public void caretUpdate(javax.swing.event.CaretEvent evt) {
                txVendedorNovoCaretUpdate(evt);
            }
        });
        txVendedorNovo.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                txVendedorNovoKeyPressed(evt);
            }
            public void keyTyped(java.awt.event.KeyEvent evt) {
                txVendedorNovoKeyTyped(evt);
            }
        });
        jPanel3.add(txVendedorNovo);
        txVendedorNovo.setBounds(10, 80, 100, 30);

        jLabel5.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel5.setText("Vendedor");
        jPanel3.add(jLabel5);
        jLabel5.setBounds(20, 60, 80, 17);

        txRepreNovo.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        txRepreNovo.addCaretListener(new javax.swing.event.CaretListener() {
            public void caretUpdate(javax.swing.event.CaretEvent evt) {
                txRepreNovoCaretUpdate(evt);
            }
        });
        txRepreNovo.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                txRepreNovoKeyPressed(evt);
            }
            public void keyTyped(java.awt.event.KeyEvent evt) {
                txRepreNovoKeyTyped(evt);
            }
        });
        jPanel3.add(txRepreNovo);
        txRepreNovo.setBounds(10, 30, 100, 30);

        jLabel6.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel6.setText("Repres.");
        jPanel3.add(jLabel6);
        jLabel6.setBounds(20, 10, 90, 17);

        jLabel8.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel8.setText("Nome");
        jPanel3.add(jLabel8);
        jLabel8.setBounds(130, 10, 110, 17);

        txRepreNovoNome.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        txRepreNovoNome.setEnabled(false);
        txRepreNovoNome.setFocusable(false);
        txRepreNovoNome.setRequestFocusEnabled(false);
        txRepreNovoNome.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                txRepreNovoNomeKeyPressed(evt);
            }
        });
        jPanel3.add(txRepreNovoNome);
        txRepreNovoNome.setBounds(120, 30, 230, 30);

        jLabel9.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel9.setText("Repres. adic.");
        jPanel3.add(jLabel9);
        jLabel9.setBounds(20, 110, 120, 17);

        txRepreAdicNovo.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        txRepreAdicNovo.addCaretListener(new javax.swing.event.CaretListener() {
            public void caretUpdate(javax.swing.event.CaretEvent evt) {
                txRepreAdicNovoCaretUpdate(evt);
            }
        });
        txRepreAdicNovo.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                txRepreAdicNovoKeyPressed(evt);
            }
            public void keyTyped(java.awt.event.KeyEvent evt) {
                txRepreAdicNovoKeyTyped(evt);
            }
        });
        jPanel3.add(txRepreAdicNovo);
        txRepreAdicNovo.setBounds(10, 130, 100, 30);

        jLabel10.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel10.setText("Nome");
        jPanel3.add(jLabel10);
        jLabel10.setBounds(130, 60, 110, 17);

        txVendedorNovoNome.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        txVendedorNovoNome.setEnabled(false);
        txVendedorNovoNome.setFocusable(false);
        txVendedorNovoNome.setRequestFocusEnabled(false);
        txVendedorNovoNome.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                txVendedorNovoNomeKeyPressed(evt);
            }
        });
        jPanel3.add(txVendedorNovoNome);
        txVendedorNovoNome.setBounds(120, 80, 230, 30);

        jLabel11.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel11.setText("Nome");
        jPanel3.add(jLabel11);
        jLabel11.setBounds(130, 110, 110, 17);

        txRepreAdicNovoNome.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        txRepreAdicNovoNome.setEnabled(false);
        txRepreAdicNovoNome.setFocusable(false);
        txRepreAdicNovoNome.setRequestFocusEnabled(false);
        txRepreAdicNovoNome.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                txRepreAdicNovoNomeKeyPressed(evt);
            }
        });
        jPanel3.add(txRepreAdicNovoNome);
        txRepreAdicNovoNome.setBounds(120, 130, 230, 30);

        btAlterar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/7881_32x32.png"))); // NOI18N
        btAlterar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btAlterarActionPerformed(evt);
            }
        });
        jPanel3.add(btAlterar);
        btAlterar.setBounds(290, 170, 60, 40);

        jLabel22.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel22.setText("Tabela");
        jPanel3.add(jLabel22);
        jLabel22.setBounds(20, 160, 100, 17);

        txTabelaNovo.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        txTabelaNovo.addCaretListener(new javax.swing.event.CaretListener() {
            public void caretUpdate(javax.swing.event.CaretEvent evt) {
                txTabelaNovoCaretUpdate(evt);
            }
        });
        txTabelaNovo.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                txTabelaNovoKeyPressed(evt);
            }
        });
        jPanel3.add(txTabelaNovo);
        txTabelaNovo.setBounds(10, 180, 100, 30);

        getContentPane().add(jPanel3);
        jPanel3.setBounds(480, 40, 440, 220);

        btnConfirmar.setBackground(new java.awt.Color(255, 255, 255));
        btnConfirmar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/7881_32x32.png"))); // NOI18N
        btnConfirmar.setToolTipText("Confirmar Nova Data");
        btnConfirmar.setContentAreaFilled(false);
        btnConfirmar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnConfirmarActionPerformed(evt);
            }
        });
        getContentPane().add(btnConfirmar);
        btnConfirmar.setBounds(960, 150, 40, 40);

        btnCancela.setBackground(new java.awt.Color(255, 255, 255));
        btnCancela.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/7694_32x32.png"))); // NOI18N
        btnCancela.setToolTipText("Confirmar Nova Data");
        btnCancela.setContentAreaFilled(false);
        btnCancela.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCancelaActionPerformed(evt);
            }
        });
        getContentPane().add(btnCancela);
        btnCancela.setBounds(960, 190, 40, 40);

        btnLimpar.setBackground(new java.awt.Color(255, 255, 255));
        btnLimpar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/2188_32x32.png"))); // NOI18N
        btnLimpar.setToolTipText("Limpar");
        btnLimpar.setContentAreaFilled(false);
        btnLimpar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLimparActionPerformed(evt);
            }
        });
        getContentPane().add(btnLimpar);
        btnLimpar.setBounds(960, 10, 40, 40);

        btnAdicionar.setBackground(new java.awt.Color(255, 255, 255));
        btnAdicionar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/1588_32x32.png"))); // NOI18N
        btnAdicionar.setToolTipText("Adicionar");
        btnAdicionar.setContentAreaFilled(false);
        btnAdicionar.setNextFocusableComponent(btnLimpar);
        btnAdicionar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAdicionarActionPerformed(evt);
            }
        });
        getContentPane().add(btnAdicionar);
        btnAdicionar.setBounds(960, 100, 40, 40);

        btnObs.setBackground(new java.awt.Color(255, 255, 255));
        btnObs.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/7663_32x32.png"))); // NOI18N
        btnObs.setToolTipText("Consultar Datas Solicitadas");
        btnObs.setContentAreaFilled(false);
        btnObs.setNextFocusableComponent(btnLimpar);
        btnObs.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnObsActionPerformed(evt);
            }
        });
        getContentPane().add(btnObs);
        btnObs.setBounds(960, 60, 40, 40);

        jPanel4.setBackground(new java.awt.Color(208, 224, 246));
        jPanel4.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        jPanel4.setLayout(null);

        txOrcamento.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        txOrcamento.addCaretListener(new javax.swing.event.CaretListener() {
            public void caretUpdate(javax.swing.event.CaretEvent evt) {
                txOrcamentoCaretUpdate(evt);
            }
        });
        txOrcamento.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txOrcamentoActionPerformed(evt);
            }
        });
        txOrcamento.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                txOrcamentoKeyPressed(evt);
            }
            public void keyTyped(java.awt.event.KeyEvent evt) {
                txOrcamentoKeyTyped(evt);
            }
        });
        jPanel4.add(txOrcamento);
        txOrcamento.setBounds(10, 30, 110, 30);

        jLabel12.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel12.setText("Orçamento");
        jPanel4.add(jLabel12);
        jLabel12.setBounds(20, 10, 90, 17);

        txVendedor.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        txVendedor.setEnabled(false);
        txVendedor.setFocusable(false);
        txVendedor.setRequestFocusEnabled(false);
        txVendedor.addCaretListener(new javax.swing.event.CaretListener() {
            public void caretUpdate(javax.swing.event.CaretEvent evt) {
                txVendedorCaretUpdate(evt);
            }
        });
        txVendedor.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                txVendedorKeyPressed(evt);
            }
        });
        jPanel4.add(txVendedor);
        txVendedor.setBounds(130, 80, 100, 30);

        jLabel13.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel13.setText("Vendedor");
        jPanel4.add(jLabel13);
        jLabel13.setBounds(140, 60, 80, 17);

        txRepre.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        txRepre.setEnabled(false);
        txRepre.setFocusable(false);
        txRepre.setRequestFocusEnabled(false);
        txRepre.addCaretListener(new javax.swing.event.CaretListener() {
            public void caretUpdate(javax.swing.event.CaretEvent evt) {
                txRepreCaretUpdate(evt);
            }
        });
        txRepre.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                txRepreKeyPressed(evt);
            }
        });
        jPanel4.add(txRepre);
        txRepre.setBounds(130, 30, 100, 30);

        jLabel14.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel14.setText("Repres.");
        jPanel4.add(jLabel14);
        jLabel14.setBounds(140, 10, 90, 17);

        jLabel15.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel15.setText("Nome");
        jPanel4.add(jLabel15);
        jLabel15.setBounds(250, 10, 110, 17);

        txRepreNome.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        txRepreNome.setEnabled(false);
        txRepreNome.setFocusable(false);
        txRepreNome.setRequestFocusEnabled(false);
        txRepreNome.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                txRepreNomeKeyPressed(evt);
            }
        });
        jPanel4.add(txRepreNome);
        txRepreNome.setBounds(240, 30, 230, 30);

        jLabel16.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel16.setText("Tabela");
        jPanel4.add(jLabel16);
        jLabel16.setBounds(140, 160, 100, 17);

        txRepreAdic.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        txRepreAdic.setEnabled(false);
        txRepreAdic.setFocusable(false);
        txRepreAdic.setRequestFocusEnabled(false);
        txRepreAdic.addCaretListener(new javax.swing.event.CaretListener() {
            public void caretUpdate(javax.swing.event.CaretEvent evt) {
                txRepreAdicCaretUpdate(evt);
            }
        });
        txRepreAdic.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                txRepreAdicKeyPressed(evt);
            }
        });
        jPanel4.add(txRepreAdic);
        txRepreAdic.setBounds(130, 130, 100, 30);

        jLabel17.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel17.setText("Nome");
        jPanel4.add(jLabel17);
        jLabel17.setBounds(250, 60, 110, 17);

        txVendedorNome.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        txVendedorNome.setEnabled(false);
        txVendedorNome.setFocusable(false);
        txVendedorNome.setRequestFocusEnabled(false);
        txVendedorNome.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                txVendedorNomeKeyPressed(evt);
            }
        });
        jPanel4.add(txVendedorNome);
        txVendedorNome.setBounds(240, 80, 230, 30);

        jLabel18.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel18.setText("Nome");
        jPanel4.add(jLabel18);
        jLabel18.setBounds(250, 110, 110, 17);

        txRepreAdicNome.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        txRepreAdicNome.setEnabled(false);
        txRepreAdicNome.setFocusable(false);
        txRepreAdicNome.setRequestFocusEnabled(false);
        txRepreAdicNome.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                txRepreAdicNomeKeyPressed(evt);
            }
        });
        jPanel4.add(txRepreAdicNome);
        txRepreAdicNome.setBounds(240, 130, 230, 30);

        jLabel21.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel21.setText("Repres. adic.");
        jPanel4.add(jLabel21);
        jLabel21.setBounds(140, 110, 100, 17);

        txTabela.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        txTabela.setEnabled(false);
        txTabela.setFocusable(false);
        txTabela.setRequestFocusEnabled(false);
        txTabela.addCaretListener(new javax.swing.event.CaretListener() {
            public void caretUpdate(javax.swing.event.CaretEvent evt) {
                txTabelaCaretUpdate(evt);
            }
        });
        txTabela.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                txTabelaKeyPressed(evt);
            }
        });
        jPanel4.add(txTabela);
        txTabela.setBounds(130, 180, 100, 30);

        getContentPane().add(jPanel4);
        jPanel4.setBounds(0, 40, 480, 220);

        jPanel5.setBackground(new java.awt.Color(208, 224, 246));
        jPanel5.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        jPanel5.setLayout(null);

        jLabel19.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel19.setText("Orçamento antes da alteraçao:");
        jPanel5.add(jLabel19);
        jLabel19.setBounds(10, 10, 310, 17);

        getContentPane().add(jPanel5);
        jPanel5.setBounds(0, 0, 480, 40);

        jPanel6.setBackground(new java.awt.Color(208, 224, 246));
        jPanel6.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        jPanel6.setLayout(null);

        jLabel20.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel20.setText("Alterar Orçamento para: ");
        jPanel6.add(jLabel20);
        jLabel20.setBounds(10, 10, 240, 17);

        getContentPane().add(jPanel6);
        jPanel6.setBounds(480, 0, 440, 40);

        setBounds(0, 0, 935, 290);
    }// </editor-fold>//GEN-END:initComponents

    private void btnCancelaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCancelaActionPerformed

    }//GEN-LAST:event_btnCancelaActionPerformed

    private void btnLimparActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLimparActionPerformed

    }//GEN-LAST:event_btnLimparActionPerformed

    private void btnAdicionarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAdicionarActionPerformed

    }//GEN-LAST:event_btnAdicionarActionPerformed

    private void btnObsActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnObsActionPerformed

    }//GEN-LAST:event_btnObsActionPerformed

    private void btnConfirmarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnConfirmarActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_btnConfirmarActionPerformed

    private void txRepreNovoKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txRepreNovoKeyPressed

    }//GEN-LAST:event_txRepreNovoKeyPressed

    private void txVendedorNovoKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txVendedorNovoKeyPressed

    }//GEN-LAST:event_txVendedorNovoKeyPressed

    private void txRepreNovoNomeKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txRepreNovoNomeKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_txRepreNovoNomeKeyPressed

    private void txRepreAdicNovoKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txRepreAdicNovoKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_txRepreAdicNovoKeyPressed

    private void txVendedorNovoNomeKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txVendedorNovoNomeKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_txVendedorNovoNomeKeyPressed

    private void txRepreAdicNovoNomeKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txRepreAdicNovoNomeKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_txRepreAdicNovoNomeKeyPressed

    private void txOrcamentoKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txOrcamentoKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_txOrcamentoKeyPressed

    private void txOrcamentoKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txOrcamentoKeyTyped
        // TODO add your handling code here:
    }//GEN-LAST:event_txOrcamentoKeyTyped

    private void txVendedorKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txVendedorKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_txVendedorKeyPressed

    private void txRepreKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txRepreKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_txRepreKeyPressed

    private void txRepreNomeKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txRepreNomeKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_txRepreNomeKeyPressed

    private void txRepreAdicKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txRepreAdicKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_txRepreAdicKeyPressed

    private void txVendedorNomeKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txVendedorNomeKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_txVendedorNomeKeyPressed

    private void txRepreAdicNomeKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txRepreAdicNomeKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_txRepreAdicNomeKeyPressed

    private void btAlterarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btAlterarActionPerformed
        if (txRepreNovo.equals("") || txVendedorNovo.equals("") || txRepreAdicNovo.equals("")) {
            JOptionPane.showMessageDialog(null, "Campo sem preenchimento.");
        } else {
            int input = JOptionPane.showConfirmDialog(null, "Deseja alterar as informações?");
            if (input == 0) { // 0=yes, 1=no, 2=cancel
                dao.AlterarRepresentantes(Integer.parseInt(txRepreNovo.getText()), Integer.parseInt(txVendedorNovo.getText()), Integer.parseInt(txRepreAdicNovo.getText()), Integer.parseInt(txOrcamento.getText()), Integer.parseInt(txTabelaNovo.getText()));
                telaAnterior.atulizarTabela();
            }
        }

    }//GEN-LAST:event_btAlterarActionPerformed

    private void txOrcamentoCaretUpdate(javax.swing.event.CaretEvent evt) {//GEN-FIRST:event_txOrcamentoCaretUpdate
        String text = dao.BuscaCodigos(Integer.parseInt(txOrcamento.getText()));
        String dados[];
        dados = text.split(",");
        txRepre.setText(dados[0]);
        txRepre.setCaretPosition(0);
        txVendedor.setText(dados[1]);
        txVendedor.setCaretPosition(0);
        txRepreAdic.setText(dados[2]);
        txRepreAdic.setCaretPosition(0);
        txTabela.setText(dados[3]);
        txTabela.setCaretPosition(0);
        txRepreNovo.setText(dados[0]);
        txRepreNovo.setCaretPosition(0);
        txVendedorNovo.setText(dados[1]);
        txVendedorNovo.setCaretPosition(0);
        txRepreAdicNovo.setText(dados[2]);
        txRepreAdicNovo.setCaretPosition(0);
        txTabelaNovo.setText(dados[3]);
        txTabelaNovo.setCaretPosition(0);

    }//GEN-LAST:event_txOrcamentoCaretUpdate

    private void txRepreNovoCaretUpdate(javax.swing.event.CaretEvent evt) {//GEN-FIRST:event_txRepreNovoCaretUpdate
        txRepreNovoNome.setText("");
        txRepreNovoNome.setText(dao.BuscaNome(txRepreNovo.getText()));
        txRepreNovoNome.setCaretPosition(0);
    }//GEN-LAST:event_txRepreNovoCaretUpdate

    private void txVendedorNovoCaretUpdate(javax.swing.event.CaretEvent evt) {//GEN-FIRST:event_txVendedorNovoCaretUpdate
        txVendedorNovoNome.setText("");
        txVendedorNovoNome.setText(dao.BuscaNome(txVendedorNovo.getText()));
        txVendedorNovoNome.setCaretPosition(0);
    }//GEN-LAST:event_txVendedorNovoCaretUpdate

    private void txRepreAdicNovoCaretUpdate(javax.swing.event.CaretEvent evt) {//GEN-FIRST:event_txRepreAdicNovoCaretUpdate
        txRepreAdicNovoNome.setText("");
        txRepreAdicNovoNome.setText(dao.BuscaNome(txRepreAdicNovo.getText()));
        txRepreAdicNovoNome.setCaretPosition(0);
    }//GEN-LAST:event_txRepreAdicNovoCaretUpdate

    private void txOrcamentoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txOrcamentoActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txOrcamentoActionPerformed

    private void txRepreCaretUpdate(javax.swing.event.CaretEvent evt) {//GEN-FIRST:event_txRepreCaretUpdate
        txRepreNome.setText("");
        txRepreNome.setText(dao.BuscaNome(txRepre.getText()));
        txRepreNome.setCaretPosition(0);
    }//GEN-LAST:event_txRepreCaretUpdate

    private void txVendedorCaretUpdate(javax.swing.event.CaretEvent evt) {//GEN-FIRST:event_txVendedorCaretUpdate
        txVendedorNome.setText("");
        txVendedorNome.setText(dao.BuscaNome(txVendedor.getText()));
        txVendedorNome.setCaretPosition(0);
    }//GEN-LAST:event_txVendedorCaretUpdate

    private void txRepreAdicCaretUpdate(javax.swing.event.CaretEvent evt) {//GEN-FIRST:event_txRepreAdicCaretUpdate
        txRepreAdicNome.setText("");
        txRepreAdicNome.setText(dao.BuscaNome(txRepreAdic.getText()));
        txRepreAdicNome.setCaretPosition(0);
    }//GEN-LAST:event_txRepreAdicCaretUpdate

    private void txRepreNovoKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txRepreNovoKeyTyped
        char c = evt.getKeyChar();
        //APENAS NUMEROS
        if (Character.isLetter(c) || c == ',' || c == '.' || c == '/' || c == '*' || c == '-' || c == '+') {
            evt.consume();
        }

        //LIMITAR QUANTIDADE DE CARACTER (colocar 1 numero a menos do que voce quer) 3 = 2
        if (txRepreNovo.getText().length() <= 5) {
        } else {
            evt.setKeyChar((char) evt.VK_CLEAR);
        }
    }//GEN-LAST:event_txRepreNovoKeyTyped

    private void txVendedorNovoKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txVendedorNovoKeyTyped
        char c = evt.getKeyChar();
        //APENAS NUMEROS
        if (Character.isLetter(c) || c == ',' || c == '.' || c == '/' || c == '*' || c == '-' || c == '+') {
            evt.consume();
        }

        //LIMITAR QUANTIDADE DE CARACTER (colocar 1 numero a menos do que voce quer) 3 = 2
        if (txVendedorNovo.getText().length() <= 5) {
        } else {
            evt.setKeyChar((char) evt.VK_CLEAR);
        }
    }//GEN-LAST:event_txVendedorNovoKeyTyped

    private void txRepreAdicNovoKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txRepreAdicNovoKeyTyped
        char c = evt.getKeyChar();
        //APENAS NUMEROS
        if (Character.isLetter(c) || c == ',' || c == '.' || c == '/' || c == '*' || c == '-' || c == '+') {
            evt.consume();
        }

        //LIMITAR QUANTIDADE DE CARACTER (colocar 1 numero a menos do que voce quer) 3 = 2
        if (txRepreAdicNovo.getText().length() <= 5) {
        } else {
            evt.setKeyChar((char) evt.VK_CLEAR);
        }
    }//GEN-LAST:event_txRepreAdicNovoKeyTyped

    private void formInternalFrameOpened(javax.swing.event.InternalFrameEvent evt) {//GEN-FIRST:event_formInternalFrameOpened
        telaAnterior.bloqueioBotao(true);
    }//GEN-LAST:event_formInternalFrameOpened

    private void txTabelaCaretUpdate(javax.swing.event.CaretEvent evt) {//GEN-FIRST:event_txTabelaCaretUpdate
        // TODO add your handling code here:
    }//GEN-LAST:event_txTabelaCaretUpdate

    private void txTabelaKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txTabelaKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_txTabelaKeyPressed

    private void txTabelaNovoCaretUpdate(javax.swing.event.CaretEvent evt) {//GEN-FIRST:event_txTabelaNovoCaretUpdate
        // TODO add your handling code here:
    }//GEN-LAST:event_txTabelaNovoCaretUpdate

    private void txTabelaNovoKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txTabelaNovoKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_txTabelaNovoKeyPressed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btAlterar;
    private javax.swing.JButton btnAdicionar;
    private javax.swing.JButton btnCancela;
    private javax.swing.JButton btnConfirmar;
    private javax.swing.JButton btnLimpar;
    private javax.swing.JButton btnObs;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel17;
    private javax.swing.JLabel jLabel18;
    private javax.swing.JLabel jLabel19;
    private javax.swing.JLabel jLabel20;
    private javax.swing.JLabel jLabel21;
    private javax.swing.JLabel jLabel22;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JPanel jPanel6;
    private javax.swing.JTextField txOrcamento;
    private javax.swing.JTextField txRepre;
    private javax.swing.JTextField txRepreAdic;
    private javax.swing.JTextField txRepreAdicNome;
    private javax.swing.JTextField txRepreAdicNovo;
    private javax.swing.JTextField txRepreAdicNovoNome;
    private javax.swing.JTextField txRepreNome;
    private javax.swing.JTextField txRepreNovo;
    private javax.swing.JTextField txRepreNovoNome;
    private javax.swing.JTextField txTabela;
    private javax.swing.JTextField txTabelaNovo;
    private javax.swing.JTextField txVendedor;
    private javax.swing.JTextField txVendedorNome;
    private javax.swing.JTextField txVendedorNovo;
    private javax.swing.JTextField txVendedorNovoNome;
    // End of variables declaration//GEN-END:variables
}
