/*
 * scrComisCalculo.java
 *
 * Created on 14 de Novembro de 2006, 08:56
 */
package Screen.Vendas;

import API.sysVariaveis;
import Tabelas.tblComisCalc;
import Tabelas.tblPedidosItens;
import java.awt.event.KeyEvent;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import javax.swing.JOptionPane;
import util.Data;

/**
 *
 * @author fveloso
 */
public class SVEN009scrComisCalculo extends javax.swing.JInternalFrame {

    private String operacao = "";
    private tblComisCalc comiscalc = new tblComisCalc();
    private String codEmpresa = (new sysVariaveis()).getCodEmpresa();

    public SVEN009scrComisCalculo() {
        initComponents();
        setBtnEfetiva(false);
        rbtValor.setVisible(false);
    }

    /**
     * WARNING: Do NOT modify this code.
     */
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        btgFixar = new javax.swing.ButtonGroup();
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
        jLabel2 = new javax.swing.JLabel();
        lblPercValor = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        lblCliente = new javax.swing.JLabel();
        txtPedido = new javax.swing.JTextField();
        txtPercentual = new javax.swing.JTextField();
        rbtPagto = new javax.swing.JRadioButton();
        rbtFrete = new javax.swing.JRadioButton();
        rbtICMS = new javax.swing.JRadioButton();
        rbtDesc = new javax.swing.JRadioButton();
        jLabel7 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        txtMotivo = new javax.swing.JTextArea();
        lblSolicitacao = new javax.swing.JLabel();
        lblAprovador = new javax.swing.JLabel();
        rbtOutros = new javax.swing.JRadioButton();
        rbtValor = new javax.swing.JRadioButton();

        setBackground(new java.awt.Color(208, 224, 246));
        setClosable(true);
        setResizable(true);
        setTitle("SVEN009 - Alteração de Roteiro de Cálculo");
        getContentPane().setLayout(null);

        jPanel1.setBackground(new java.awt.Color(208, 224, 246));
        jPanel1.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        jPanel1.setLayout(null);

        btnPrimeiro.setBackground(new java.awt.Color(255, 255, 255));
        btnPrimeiro.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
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
        btnAnterior.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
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
        btnUltimo.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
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
        btnConsultar.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        btnConsultar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/1408_32x32.png"))); // NOI18N
        btnConsultar.setToolTipText("Consultar");
        btnConsultar.setContentAreaFilled(false);
        btnConsultar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnConsultarActionPerformed(evt);
            }
        });
        jPanel1.add(btnConsultar);
        btnConsultar.setBounds(175, 5, 40, 40);

        btnIncluir.setBackground(new java.awt.Color(255, 255, 255));
        btnIncluir.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        btnIncluir.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/1588_32x32.png"))); // NOI18N
        btnIncluir.setToolTipText("Incluir");
        btnIncluir.setContentAreaFilled(false);
        btnIncluir.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnIncluirActionPerformed(evt);
            }
        });
        jPanel1.add(btnIncluir);
        btnIncluir.setBounds(215, 5, 40, 40);

        btnAlterar.setBackground(new java.awt.Color(255, 255, 255));
        btnAlterar.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        btnAlterar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/1957_32x32.png"))); // NOI18N
        btnAlterar.setToolTipText("Alterar");
        btnAlterar.setContentAreaFilled(false);
        btnAlterar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAlterarActionPerformed(evt);
            }
        });
        jPanel1.add(btnAlterar);
        btnAlterar.setBounds(255, 5, 40, 40);

        btnExcluir.setBackground(new java.awt.Color(255, 255, 255));
        btnExcluir.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        btnExcluir.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/2188_32x32.png"))); // NOI18N
        btnExcluir.setToolTipText("Excluir");
        btnExcluir.setContentAreaFilled(false);
        btnExcluir.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnExcluirActionPerformed(evt);
            }
        });
        jPanel1.add(btnExcluir);
        btnExcluir.setBounds(295, 5, 40, 40);

        btnConfirmar.setBackground(new java.awt.Color(255, 255, 255));
        btnConfirmar.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        btnConfirmar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/7881_32x32.png"))); // NOI18N
        btnConfirmar.setToolTipText("Confirmar");
        btnConfirmar.setContentAreaFilled(false);
        btnConfirmar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnConfirmarActionPerformed(evt);
            }
        });
        jPanel1.add(btnConfirmar);
        btnConfirmar.setBounds(345, 5, 40, 40);

        btnCancelar.setBackground(new java.awt.Color(255, 255, 255));
        btnCancelar.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        btnCancelar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/7694_32x32.png"))); // NOI18N
        btnCancelar.setToolTipText("Cancelar");
        btnCancelar.setContentAreaFilled(false);
        btnCancelar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCancelarActionPerformed(evt);
            }
        });
        jPanel1.add(btnCancelar);
        btnCancelar.setBounds(385, 5, 40, 40);

        getContentPane().add(jPanel1);
        jPanel1.setBounds(0, 0, 440, 50);

        jPanel2.setBackground(new java.awt.Color(208, 224, 246));
        jPanel2.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        jPanel2.setLayout(null);

        jLabel1.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        jLabel1.setText("Pedido:");
        jPanel2.add(jLabel1);
        jLabel1.setBounds(10, 10, 80, 20);

        jLabel2.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        jLabel2.setText("Fixar:");
        jPanel2.add(jLabel2);
        jLabel2.setBounds(10, 50, 80, 15);

        lblPercValor.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        lblPercValor.setText("Percentual:");
        jPanel2.add(lblPercValor);
        lblPercValor.setBounds(10, 170, 80, 20);

        jLabel4.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        jLabel4.setText("Solicitação:");
        jPanel2.add(jLabel4);
        jLabel4.setBounds(10, 240, 80, 20);

        jLabel5.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        jLabel5.setText("Aprovação:");
        jPanel2.add(jLabel5);
        jLabel5.setBounds(10, 270, 70, 20);

        lblCliente.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        jPanel2.add(lblCliente);
        lblCliente.setBounds(180, 10, 250, 15);

        txtPedido.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        txtPedido.setEnabled(false);
        txtPedido.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusLost(java.awt.event.FocusEvent evt) {
                txtPedidoFocusLost(evt);
            }
        });
        txtPedido.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                txtPedidoKeyPressed(evt);
            }
        });
        jPanel2.add(txtPedido);
        txtPedido.setBounds(90, 10, 80, 20);

        txtPercentual.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        txtPercentual.setEnabled(false);
        jPanel2.add(txtPercentual);
        txtPercentual.setBounds(90, 170, 80, 20);

        rbtPagto.setBackground(new java.awt.Color(208, 224, 246));
        btgFixar.add(rbtPagto);
        rbtPagto.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        rbtPagto.setText("Condição de Pagamento");
        rbtPagto.setBorder(javax.swing.BorderFactory.createEmptyBorder(0, 0, 0, 0));
        rbtPagto.setEnabled(false);
        rbtPagto.setMargin(new java.awt.Insets(0, 0, 0, 0));
        rbtPagto.setName("PAGTO"); // NOI18N
        rbtPagto.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent evt) {
                rbtPagtoFocusGained(evt);
            }
        });
        jPanel2.add(rbtPagto);
        rbtPagto.setBounds(90, 50, 240, 15);

        rbtFrete.setBackground(new java.awt.Color(208, 224, 246));
        btgFixar.add(rbtFrete);
        rbtFrete.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        rbtFrete.setText("Frete");
        rbtFrete.setBorder(javax.swing.BorderFactory.createEmptyBorder(0, 0, 0, 0));
        rbtFrete.setEnabled(false);
        rbtFrete.setMargin(new java.awt.Insets(0, 0, 0, 0));
        rbtFrete.setName("FRETE"); // NOI18N
        rbtFrete.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent evt) {
                rbtFreteFocusGained(evt);
            }
        });
        jPanel2.add(rbtFrete);
        rbtFrete.setBounds(90, 70, 240, 15);

        rbtICMS.setBackground(new java.awt.Color(208, 224, 246));
        btgFixar.add(rbtICMS);
        rbtICMS.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        rbtICMS.setText("Desconto de ICMS");
        rbtICMS.setBorder(javax.swing.BorderFactory.createEmptyBorder(0, 0, 0, 0));
        rbtICMS.setEnabled(false);
        rbtICMS.setMargin(new java.awt.Insets(0, 0, 0, 0));
        rbtICMS.setName("ICMS"); // NOI18N
        rbtICMS.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent evt) {
                rbtICMSFocusGained(evt);
            }
        });
        jPanel2.add(rbtICMS);
        rbtICMS.setBounds(90, 90, 240, 15);

        rbtDesc.setBackground(new java.awt.Color(208, 224, 246));
        btgFixar.add(rbtDesc);
        rbtDesc.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        rbtDesc.setText("Desconto Adicional");
        rbtDesc.setBorder(javax.swing.BorderFactory.createEmptyBorder(0, 0, 0, 0));
        rbtDesc.setEnabled(false);
        rbtDesc.setMargin(new java.awt.Insets(0, 0, 0, 0));
        rbtDesc.setName("DESC"); // NOI18N
        rbtDesc.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent evt) {
                rbtDescFocusGained(evt);
            }
        });
        jPanel2.add(rbtDesc);
        rbtDesc.setBounds(90, 110, 240, 15);

        jLabel7.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        jLabel7.setText("Justificativa:");
        jPanel2.add(jLabel7);
        jLabel7.setBounds(10, 190, 80, 15);

        txtMotivo.setColumns(20);
        txtMotivo.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        txtMotivo.setLineWrap(true);
        txtMotivo.setRows(3);
        txtMotivo.setEnabled(false);
        jScrollPane1.setViewportView(txtMotivo);

        jPanel2.add(jScrollPane1);
        jScrollPane1.setBounds(90, 190, 340, 50);

        lblSolicitacao.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        jPanel2.add(lblSolicitacao);
        lblSolicitacao.setBounds(90, 240, 340, 20);

        lblAprovador.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        jPanel2.add(lblAprovador);
        lblAprovador.setBounds(90, 270, 340, 20);

        rbtOutros.setBackground(new java.awt.Color(208, 224, 246));
        btgFixar.add(rbtOutros);
        rbtOutros.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        rbtOutros.setText("Outros (não influencia na comissão)");
        rbtOutros.setBorder(javax.swing.BorderFactory.createEmptyBorder(0, 0, 0, 0));
        rbtOutros.setEnabled(false);
        rbtOutros.setMargin(new java.awt.Insets(0, 0, 0, 0));
        rbtOutros.setName("OUTROS"); // NOI18N
        rbtOutros.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent evt) {
                rbtOutrosFocusGained(evt);
            }
        });
        jPanel2.add(rbtOutros);
        rbtOutros.setBounds(90, 130, 240, 15);

        rbtValor.setBackground(new java.awt.Color(208, 224, 246));
        rbtValor.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        rbtValor.setText("Valor (DESABILITADO)");
        rbtValor.setBorder(javax.swing.BorderFactory.createEmptyBorder(0, 0, 0, 0));
        rbtValor.setEnabled(false);
        rbtValor.setMargin(new java.awt.Insets(0, 0, 0, 0));
        rbtValor.setName("DESC"); // NOI18N
        rbtValor.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent evt) {
                rbtValorFocusGained(evt);
            }
        });
        jPanel2.add(rbtValor);
        rbtValor.setBounds(90, 150, 240, 15);

        getContentPane().add(jPanel2);
        jPanel2.setBounds(0, 50, 440, 310);

        setBounds(10, 10, 456, 394);
    }// </editor-fold>//GEN-END:initComponents

    private void txtPedidoFocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_txtPedidoFocusLost
    }//GEN-LAST:event_txtPedidoFocusLost

    private void btnCancelarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCancelarActionPerformed
        setBtnOperacao(true);
        setBtnEfetiva(false);
        setPainelStat(false);
    }//GEN-LAST:event_btnCancelarActionPerformed

    private void btnConfirmarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnConfirmarActionPerformed
        if (this.operacao.equals("C")) {
            comiscalc.Clear();
            comiscalc.Filtrar(codEmpresa, txtPedido.getText().trim());
            comiscalc.Buscar();
            setBtnDirecao(true);
            setBtnOperacao(true);
            setBtnEfetiva(false);
            setPainelStat(false);
            Atualizar(codEmpresa);
        }

        if (this.operacao.equals("I")) {
            boolean okGrava = true;
            String oper = "";

            if (txtMotivo.getText().trim().length() < 10 && okGrava) {
                okGrava = false;
                JOptionPane.showMessageDialog(this, "Justifique sua solicitação (mínimo 10 caracteres).", "ERRO!", JOptionPane.ERROR_MESSAGE);
            }

            BigDecimal perc = new BigDecimal(0);
            BigDecimal valor_desc = new BigDecimal(0);
            if (rbtValor.isSelected()){
                if (okGrava) {
                    try {
                        String perc_val = txtPercentual.getText().trim();
                        perc_val = perc_val.replace(",", ".");
                        valor_desc = new java.math.BigDecimal(perc_val);
                    } catch (Exception exp) {
                        okGrava = false;
                        JOptionPane.showMessageDialog(this, "Valor Inválido", "ERRO!", JOptionPane.ERROR_MESSAGE);
                    }
                    if (okGrava){
                        perc = null;
                        oper = "VALOR";
                    }
                }
            } else {
                if (okGrava) {
                    try {
                        String perc_val = txtPercentual.getText().trim();
                        perc_val = perc_val.replace(",", ".");
                        perc = new java.math.BigDecimal(perc_val);
                        
                    } catch (Exception exp) {
                        okGrava = false;
                        JOptionPane.showMessageDialog(this, "Percentual Inválido", "ERRO!", JOptionPane.ERROR_MESSAGE);
                    }
                    if (okGrava){
                        valor_desc = null;

                        if (rbtDesc.isSelected()) {
                            oper = "DESC";
                        }
                        if (rbtFrete.isSelected()) {
                            oper = "FRETE";
                        }
                        if (rbtICMS.isSelected()) {
                            oper = "ICMS";
                        }
                        if (rbtPagto.isSelected()) {
                            oper = "PAGTO";
                        }
                        if (rbtOutros.isSelected()) {
                            oper = "OUTROS";
                        }
                    }
                }
            }
            

            int nped = 0;
            if (okGrava) {
                try {
                    nped = Integer.parseInt(txtPedido.getText().trim());
                    tblPedidosItens pedidos = new tblPedidosItens();
                    pedidos.Clear();
                    pedidos.Filtrar(nped, codEmpresa);

                    if (!pedidos.Buscar()) {
                        pedidos = new tblPedidosItens(tblPedidosItens.TIPO_BATCH);
                        pedidos.Clear();
                        pedidos.Filtrar(nped, codEmpresa);

                        if (!pedidos.Buscar()) {
                            okGrava = false;
                            JOptionPane.showMessageDialog(this, "Pedido Inválido", "ERRO!", JOptionPane.ERROR_MESSAGE);
                        }
                    }

                } catch (Exception exp) {
                    okGrava = false;
                    JOptionPane.showMessageDialog(this, "Pedido Inválido", "ERRO!", JOptionPane.ERROR_MESSAGE);
                }
            }

            List paramPed = new ArrayList();
            tblComisCalc calc = new tblComisCalc();

            if (okGrava) {
                calc.setWhere("cod_empresa = ? and num_pedido = ? and cod_operac = ?");

                paramPed.clear();
                paramPed.add(codEmpresa);
                paramPed.add(nped);
                paramPed.add(oper);

                calc.setParam(paramPed);

                if (calc.Buscar()) {
                    okGrava = false;
                    JOptionPane.showMessageDialog(this, "Já existe uma exceção para esta operação.", "ERRO!", JOptionPane.ERROR_MESSAGE);
                }
            }

            if (okGrava) {
                calc.Clear();
                calc.setAutoCommit(false);

                paramPed.clear();
                paramPed.add(codEmpresa);
                paramPed.add(nped);
                paramPed.add(oper);
                paramPed.add(perc);
                paramPed.add(sysVariaveis.getUser());
                paramPed.add(null);
                paramPed.add((new Data()).getDate2Timestamp(new Date()));
                paramPed.add(null);
                paramPed.add(txtMotivo.getText());
                paramPed.add(valor_desc);

                calc.setParam(paramPed);

                if (calc.Insert() != 1) {
                    calc.rollback();
                    calc.setAutoCommit(true);
                    JOptionPane.showMessageDialog(this, "Não foi possível Gravar Inclusão", "ERRO!", JOptionPane.ERROR_MESSAGE);
                } else {
                    calc.commit();
                    calc.setAutoCommit(true);
                    setBtnDirecao(false);
                    setBtnEfetiva(false);
                    setBtnOperacao(true);
                    setPainelStat(false);
                    JOptionPane.showMessageDialog(this, "Inclusão efetuada com sucesso!", "SVEN009", JOptionPane.INFORMATION_MESSAGE);
                }
            }
        }

        if (this.operacao.equals("A")) {
            boolean okGrava = true;
            String oper = " ";

            if (txtMotivo.getText().trim().length() < 10 && okGrava) {
                okGrava = false;
                JOptionPane.showMessageDialog(this, "Justifique sua solicitação (mínimo 10 caracteres).", "ERRO!", JOptionPane.ERROR_MESSAGE);
            }

            BigDecimal perc = new BigDecimal(0);
            BigDecimal valor_desc = new BigDecimal(0);
            
            if (rbtValor.isSelected()){
                if (okGrava) {
                    try {
                        String perc_val = txtPercentual.getText().trim();
                        perc_val = perc_val.replace(",", ".");
                        valor_desc = new java.math.BigDecimal(perc_val);
                    } catch (Exception exp) {
                        okGrava = false;
                        JOptionPane.showMessageDialog(this, "Valor Inválido", "ERRO!", JOptionPane.ERROR_MESSAGE);
                    }
                    if (okGrava){
                        perc = null;
                        oper = "VALOR";
                    }
                }
            } else {
                if (okGrava) {
                    try {
                        String perc_val = txtPercentual.getText().trim();
                        perc_val = perc_val.replace(",", ".");
                        perc = new java.math.BigDecimal(perc_val);
                        
                    } catch (Exception exp) {
                        okGrava = false;
                        JOptionPane.showMessageDialog(this, "Percentual Inválido", "ERRO!", JOptionPane.ERROR_MESSAGE);
                    }
                    if (okGrava){
                        valor_desc = null;

                        if (rbtDesc.isSelected()) {
                            oper = "DESC";
                        }
                        if (rbtFrete.isSelected()) {
                            oper = "FRETE";
                        }
                        if (rbtICMS.isSelected()) {
                            oper = "ICMS";
                        }
                        if (rbtPagto.isSelected()) {
                            oper = "PAGTO";
                        }
                        if (rbtOutros.isSelected()) {
                            oper = "OUTROS";
                        }
                    }
                }
            }

            int nped = 0;

            try {
                nped = Integer.parseInt(txtPedido.getText().trim());
            } catch (Exception exp) {
                nped = 0;
                okGrava = false;
                JOptionPane.showMessageDialog(this, "Pedido Inválido", "ERRO!", JOptionPane.ERROR_MESSAGE);
            }


            List paramPed = new ArrayList();
            tblComisCalc calc = new tblComisCalc();

            if (okGrava) {
                calc.Clear();
                calc.setAutoCommit(false);
                calc.setWhere("cod_empresa = ? and num_pedido = ? and cod_operac = ?");

                paramPed.clear();
                paramPed.add(codEmpresa);
                paramPed.add(nped);
                paramPed.add(oper);
                paramPed.add(perc);
                paramPed.add(sysVariaveis.getUser());
                paramPed.add(null);
                paramPed.add((new Data()).getDate2Timestamp(new Date()));
                paramPed.add(null);
                paramPed.add(txtMotivo.getText());
                paramPed.add(valor_desc);
                paramPed.add(codEmpresa);
                paramPed.add(nped);
                paramPed.add(oper);


                calc.setParam(paramPed);

                if (calc.Update() != 1) {
                    calc.rollback();
                    calc.setAutoCommit(true);
                    JOptionPane.showMessageDialog(this, "Não foi possível Gravar Alteração", "ERRO!", JOptionPane.ERROR_MESSAGE);
                } else {
                    calc.commit();
                    calc.setAutoCommit(true);
                    setBtnDirecao(false);
                    setBtnEfetiva(false);
                    setBtnOperacao(true);
                    setPainelStat(false);
                    JOptionPane.showMessageDialog(this, "Alteração efetuada com sucesso!", "SVEN009", JOptionPane.INFORMATION_MESSAGE);
                }
            }
        }
    }//GEN-LAST:event_btnConfirmarActionPerformed

    private void btnExcluirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnExcluirActionPerformed
        if (comiscalc.getRows() > 0) {
            if (JOptionPane.showConfirmDialog(this, "Confirma a Exclusão deste Registro?", "ATENÇÃO!", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE) == 0) {

                String oper = " ";

                if (rbtDesc.isSelected()) {
                    oper = "DESC";
                }

                if (rbtFrete.isSelected()) {
                    oper = "FRETE";
                }

                if (rbtICMS.isSelected()) {
                    oper = "ICMS";
                }

                if (rbtPagto.isSelected()) {
                    oper = "PAGTO";
                }
                
                if (rbtValor.isSelected()) {
                    oper = "VALOR";
                }

                if (rbtOutros.isSelected()) {
                    oper = "OUTROS";
                }

                comiscalc.Clear();
                comiscalc.setWhere("cod_empresa = ? and num_pedido = ? and cod_operac = ?");

                List paramPed = new ArrayList();
                paramPed.add(codEmpresa);
                paramPed.add(Integer.parseInt(txtPedido.getText()));
                paramPed.add(oper);

                comiscalc.setParam(paramPed);

                comiscalc.Delete();
                
                JOptionPane.showMessageDialog(this, "Exclusão efetuada com sucesso!", "SVEN009", JOptionPane.INFORMATION_MESSAGE);

                LimpaPainel();

            }
        } else {
            JOptionPane.showMessageDialog(this, "É necessário consultar um registro", "ERRO!", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btnExcluirActionPerformed

    private void btnAlterarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAlterarActionPerformed
        if (comiscalc.getRows() > 0) {
            setBtnDirecao(false);
            setBtnOperacao(false);
            setBtnEfetiva(true);
            txtMotivo.setEnabled(true);
            txtPercentual.setEnabled(true);
            this.operacao = "A";
        } else {
            JOptionPane.showMessageDialog(this, "É necessário consultar um registro", "ERRO!", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btnAlterarActionPerformed

    private void btnIncluirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnIncluirActionPerformed
        LimpaPainel();
        setBtnDirecao(false);
        setBtnOperacao(false);
        setBtnEfetiva(true);
        setPainelStat(true);
        this.operacao = "I";
        txtPedido.requestFocus();
    }//GEN-LAST:event_btnIncluirActionPerformed

    private void btnConsultarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnConsultarActionPerformed
        txtPedido.setEnabled(true);
        txtPedido.requestFocus();
        setBtnEfetiva(true);
        setBtnOperacao(false);
        setBtnDirecao(false);
        LimpaPainel();
        this.operacao = "C";
    }//GEN-LAST:event_btnConsultarActionPerformed

    private void btnUltimoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnUltimoActionPerformed
        comiscalc.Ultimo();
        Atualizar(codEmpresa);
    }//GEN-LAST:event_btnUltimoActionPerformed

    private void btnProximoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnProximoActionPerformed
        comiscalc.Proximo();
        Atualizar(codEmpresa);
    }//GEN-LAST:event_btnProximoActionPerformed

    private void btnAnteriorActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAnteriorActionPerformed
        comiscalc.Anterior();
        Atualizar(codEmpresa);
    }//GEN-LAST:event_btnAnteriorActionPerformed

    private void btnPrimeiroActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPrimeiroActionPerformed
        comiscalc.Primeiro();
        Atualizar(codEmpresa);
    }//GEN-LAST:event_btnPrimeiroActionPerformed

    private void rbtFreteFocusGained(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_rbtFreteFocusGained
        lblPercValor.setText("Percentual:");
        txtPercentual.requestFocus();
    }//GEN-LAST:event_rbtFreteFocusGained

    private void rbtValorFocusGained(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_rbtValorFocusGained
        lblPercValor.setText("Valor:");
        txtPercentual.requestFocus();
    }//GEN-LAST:event_rbtValorFocusGained

    private void rbtPagtoFocusGained(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_rbtPagtoFocusGained
        lblPercValor.setText("Percentual:");
        txtPercentual.requestFocus();
    }//GEN-LAST:event_rbtPagtoFocusGained

    private void rbtICMSFocusGained(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_rbtICMSFocusGained
        lblPercValor.setText("Percentual:");
        txtPercentual.requestFocus();
    }//GEN-LAST:event_rbtICMSFocusGained

    private void rbtDescFocusGained(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_rbtDescFocusGained
        lblPercValor.setText("Percentual:");
        txtPercentual.requestFocus();
    }//GEN-LAST:event_rbtDescFocusGained

    private void rbtOutrosFocusGained(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_rbtOutrosFocusGained
        lblPercValor.setText("Percentual:");
        txtPercentual.requestFocus();
    }//GEN-LAST:event_rbtOutrosFocusGained

    private void txtPedidoKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtPedidoKeyPressed
        if (this.operacao.equals("C")){
             if(evt.getKeyCode() == KeyEvent.VK_ENTER){
                 btnConfirmar.doClick();
             }
        }
    }//GEN-LAST:event_txtPedidoKeyPressed

    private void setPainelStat(boolean status) {
        rbtDesc.setEnabled(status);
        rbtFrete.setEnabled(status);
        rbtICMS.setEnabled(status);
        rbtPagto.setEnabled(status);
        rbtValor.setEnabled(status);
        rbtOutros.setEnabled(status);
        txtMotivo.setEnabled(status);
        txtPedido.setEnabled(status);
        txtPercentual.setEnabled(status);
    }

    private void LimpaPainel() {
        rbtPagto.setSelected(true);
        txtMotivo.setText("");
        txtPedido.setText("");
        txtPercentual.setText("");
        lblAprovador.setText("");
        lblCliente.setText("");
        lblSolicitacao.setText("");
    }

    private void setBtnDirecao(boolean status) {
        btnAnterior.setEnabled(status);
        btnPrimeiro.setEnabled(status);
        btnProximo.setEnabled(status);
        btnUltimo.setEnabled(status);
    }

    private void setBtnEfetiva(boolean status) {
        btnCancelar.setEnabled(status);
        btnConfirmar.setEnabled(status);
    }

    private void setBtnOperacao(boolean status) {
        if (!status || sysVariaveis.getUserGrant("COMISCALC", "C")) {
            btnConsultar.setEnabled(status);
        }

        if (!status || sysVariaveis.getUserGrant("COMISCALC", "I")) {
            btnIncluir.setEnabled(status);
        }

        if (!status || sysVariaveis.getUserGrant("COMISCALC", "A")) {
            btnAlterar.setEnabled(status);
        }

        if (!status || sysVariaveis.getUserGrant("COMISCALC", "E")) {
            btnExcluir.setEnabled(status);
        }
    }

    private void Atualizar(String codEmpresa) {
        tblPedidosItens pedidos = new tblPedidosItens();
        if (comiscalc.getRows() > 0) {
            int ped = comiscalc.getInt("num_pedido");
            txtPedido.setText((new Integer(ped)).toString());
            
            if (comiscalc.getBigDecimal("valor_desc") == null){
                txtPercentual.setText(comiscalc.getBigDecimal("percentual").toString());
            } else {
                txtPercentual.setText(comiscalc.getBigDecimal("valor_desc").toString());
            }
            
            txtMotivo.setText(comiscalc.getString("motivo"));

            if (comiscalc.getString("cod_operac").equals("FRETE")) {
                rbtFrete.setSelected(true);
            }
            if (comiscalc.getString("cod_operac").equals("PAGTO")) {
                rbtPagto.setSelected(true);
            }
            if (comiscalc.getString("cod_operac").equals("ICMS")) {
                rbtICMS.setSelected(true);
            }
            if (comiscalc.getString("cod_operac").equals("DESC")) {
                rbtDesc.setSelected(true);
            }
            if (comiscalc.getString("cod_operac").equals("VALOR")) {
                rbtValor.setSelected(true);
            }
            if (comiscalc.getString("cod_operac").equals("OUTROS")) {
                rbtOutros.setSelected(true);
            }

            if (comiscalc.getString("aprovador") != null && comiscalc.getTimestamp("dat_aprov") != null) {
                btnAlterar.setEnabled(false);
                btnExcluir.setEnabled(false);
                lblAprovador.setText(comiscalc.getString("aprovador") + " - " + (new Data()).getData(comiscalc.getTimestamp("dat_aprov").getTime(), "dd/MM/yyyy HH:mm:ss"));
            } else {
                btnAlterar.setEnabled(true);
                btnExcluir.setEnabled(true);
                lblAprovador.setText(" ");
            }
            lblSolicitacao.setText(comiscalc.getString("solicitante") + " - " + (new Data()).getData(comiscalc.getTimestamp("dat_solic").getTime(), "dd/MM/yyyy HH:mm:ss"));

            /*if (comiscalc.getString("cod_operacao").equals("FRETE")) {
                rbtFrete.setSelected(true);
            }

            if (comiscalc.getString("cod_operacao").equals("DESC")) {
                rbtDesc.setSelected(true);
            }

            if (comiscalc.getString("cod_operacao").equals("ICMS")) {
                rbtICMS.setSelected(true);
            }

            if (comiscalc.getString("cod_operacao").equals("PAGTO")) {
                rbtPagto.setSelected(true);
            }

            if (comiscalc.getString("cod_operacao").equals("OUTROS")) {
                rbtOutros.setSelected(true);
            }*/
            

            pedidos.Clear();
            pedidos.setExibirTodos();
            pedidos.Filtrar(ped, codEmpresa);
            if (!pedidos.Buscar()) {
                pedidos = new tblPedidosItens(tblPedidosItens.TIPO_BATCH);
                pedidos.Clear();
                pedidos.setExibirTodos();
                pedidos.Filtrar(ped, codEmpresa);
                pedidos.Buscar();
            }
            lblCliente.setText(pedidos.getString("nom_cliente"));
            pedidos.setExibirAbertos();
            jPanel2.updateUI();
            jPanel2.revalidate();
        }
    }
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.ButtonGroup btgFixar;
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
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblAprovador;
    private javax.swing.JLabel lblCliente;
    private javax.swing.JLabel lblPercValor;
    private javax.swing.JLabel lblSolicitacao;
    private javax.swing.JRadioButton rbtDesc;
    private javax.swing.JRadioButton rbtFrete;
    private javax.swing.JRadioButton rbtICMS;
    private javax.swing.JRadioButton rbtOutros;
    private javax.swing.JRadioButton rbtPagto;
    private javax.swing.JRadioButton rbtValor;
    private javax.swing.JTextArea txtMotivo;
    private javax.swing.JTextField txtPedido;
    private javax.swing.JTextField txtPercentual;
    // End of variables declaration//GEN-END:variables
}
