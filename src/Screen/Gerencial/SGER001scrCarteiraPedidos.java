package Screen.Gerencial;

import API.thrCarteiraPedidos;
import Tabelas.tblPedidosItens;
import java.math.BigDecimal;
import java.text.NumberFormat;
import java.util.Observable;

import br.com.alberflex.model.dao.PedidoDAO;
import br.com.alberflex.model.dto.Pedido;
import java.util.Observer;

public class SGER001scrCarteiraPedidos extends javax.swing.JInternalFrame implements Observer {
    
    Thread processo;

    public String oi;

    private tblPedidosItens pedido = new tblPedidosItens();
    private NumberFormat formato = NumberFormat.getCurrencyInstance();
    
    // Variáveis do primeiro bloco
    private BigDecimal valCart = new BigDecimal(0);
    private BigDecimal valBloq = new BigDecimal(0);
    private BigDecimal valLib = new BigDecimal(0);
    private BigDecimal valMontE = new BigDecimal(0);
    private BigDecimal valMontM = new BigDecimal(0);
    
    // Variáveis do segundo bloco
    private BigDecimal valCartTemp = new BigDecimal(0);
   
    // Variáveis do terceiro bloco
    private BigDecimal valMont = new BigDecimal(0);
    
    // Instancia os objetos do Pedido
    Pedido ped = new Pedido();
    PedidoDAO pedDAO;
    BigDecimal valMontBloq = new BigDecimal(0);
    
    public SGER001scrCarteiraPedidos() {
        initComponents();                           

        processo = new Thread(new thrCarteiraPedidos(this, lblValCart, lblValBloq, lblValLib, lblValEstEmb, lblValMovEmb, lblPctBloq, lblPctLib, lblPctEstEmb, lblPctMovEmb, lblValSemAtu, lblPctSemAtu, lblValSemSeg, lblPctSemSeg, lblValSem3, lblPctSem3, lblValMesAtu, lblPctMesAtu, lblValMesSeg, lblPctMesSeg, lblValEstBloq, lblPctEstBloq, lblValEstLib, lblPctEstLib, lblValEstConf, lblPctEstConf, lblValMovBloq, lblPctMovBloq, lblValMovLib, lblPctMovLib, lblValMovConf, lblPctMovConf, lblCrit1));
        processo.start();
        
    }            
    
    private void setEditar(boolean status) {        
        //                  
    }
    
    private void Atualizar() {
        //        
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
        jScrollPane1 = new javax.swing.JScrollPane();
        jPanel4 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        jLabel41 = new javax.swing.JLabel();
        jLabel42 = new javax.swing.JLabel();
        jLabel43 = new javax.swing.JLabel();
        lblValCart = new javax.swing.JLabel();
        lblValBloq = new javax.swing.JLabel();
        lblPctBloq = new javax.swing.JLabel();
        lblValLib = new javax.swing.JLabel();
        lblValEstEmb = new javax.swing.JLabel();
        lblPctLib = new javax.swing.JLabel();
        lblPctEstEmb = new javax.swing.JLabel();
        jSeparator5 = new javax.swing.JSeparator();
        jLabel45 = new javax.swing.JLabel();
        jLabel46 = new javax.swing.JLabel();
        jLabel47 = new javax.swing.JLabel();
        jLabel48 = new javax.swing.JLabel();
        jSeparator6 = new javax.swing.JSeparator();
        jLabel49 = new javax.swing.JLabel();
        jLabel50 = new javax.swing.JLabel();
        jLabel51 = new javax.swing.JLabel();
        jLabel52 = new javax.swing.JLabel();
        jLabel53 = new javax.swing.JLabel();
        jLabel54 = new javax.swing.JLabel();
        lblValMesSeg = new javax.swing.JLabel();
        lblValSemSeg = new javax.swing.JLabel();
        lblValSemAtu = new javax.swing.JLabel();
        lblPctSemAtu = new javax.swing.JLabel();
        lblPctSemSeg = new javax.swing.JLabel();
        lblPctMesSeg = new javax.swing.JLabel();
        jLabel55 = new javax.swing.JLabel();
        lblValMesAtu = new javax.swing.JLabel();
        jLabel56 = new javax.swing.JLabel();
        lblPctMesAtu = new javax.swing.JLabel();
        jLabel57 = new javax.swing.JLabel();
        jSeparator7 = new javax.swing.JSeparator();
        jLabel58 = new javax.swing.JLabel();
        lblValEstBloq = new javax.swing.JLabel();
        jLabel59 = new javax.swing.JLabel();
        lblPctEstBloq = new javax.swing.JLabel();
        jLabel60 = new javax.swing.JLabel();
        lblValEstLib = new javax.swing.JLabel();
        jLabel61 = new javax.swing.JLabel();
        lblPctEstLib = new javax.swing.JLabel();
        jLabel62 = new javax.swing.JLabel();
        lblValEstConf = new javax.swing.JLabel();
        jLabel63 = new javax.swing.JLabel();
        lblPctEstConf = new javax.swing.JLabel();
        jLabel64 = new javax.swing.JLabel();
        lblValMovEmb = new javax.swing.JLabel();
        jLabel65 = new javax.swing.JLabel();
        lblPctMovEmb = new javax.swing.JLabel();
        jLabel66 = new javax.swing.JLabel();
        jSeparator8 = new javax.swing.JSeparator();
        jLabel67 = new javax.swing.JLabel();
        lblValMovBloq = new javax.swing.JLabel();
        jLabel68 = new javax.swing.JLabel();
        lblPctMovBloq = new javax.swing.JLabel();
        jLabel69 = new javax.swing.JLabel();
        lblValMovLib = new javax.swing.JLabel();
        jLabel70 = new javax.swing.JLabel();
        lblPctMovLib = new javax.swing.JLabel();
        jLabel71 = new javax.swing.JLabel();
        lblValMovConf = new javax.swing.JLabel();
        jLabel72 = new javax.swing.JLabel();
        lblPctMovConf = new javax.swing.JLabel();
        jLabel73 = new javax.swing.JLabel();
        lblValSem3 = new javax.swing.JLabel();
        jLabel74 = new javax.swing.JLabel();
        lblPctSem3 = new javax.swing.JLabel();
        jLabel75 = new javax.swing.JLabel();
        jSeparator9 = new javax.swing.JSeparator();
        lblCrit1 = new javax.swing.JLabel();
        barraProgresso = new javax.swing.JProgressBar();

        setBackground(new java.awt.Color(255, 255, 255));
        setClosable(true);
        setTitle("SGER001 - Carteira de Pedidos");
        getContentPane().setLayout(null);

        jPanel1.setBackground(new java.awt.Color(208, 224, 246));
        jPanel1.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        jPanel1.setLayout(null);

        btnPrimeiro.setBackground(new java.awt.Color(255, 255, 255));
        btnPrimeiro.setFont(new java.awt.Font("Verdana", 0, 10));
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
        btnAnterior.setFont(new java.awt.Font("Verdana", 0, 10));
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
        btnProximo.setFont(new java.awt.Font("Verdana", 0, 10));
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
        btnUltimo.setFont(new java.awt.Font("Verdana", 0, 10));
        btnUltimo.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/7850_32x32.png"))); // NOI18N
        btnUltimo.setToolTipText("Último");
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
        btnConfirmar.setEnabled(false);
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
        btnCancelar.setEnabled(false);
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
        btnAlterar.setEnabled(false);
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
        jPanel2.setBorder(javax.swing.BorderFactory.createEtchedBorder());

        jScrollPane1.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        jScrollPane1.setVerticalScrollBarPolicy(javax.swing.ScrollPaneConstants.VERTICAL_SCROLLBAR_ALWAYS);

        jPanel4.setBackground(new java.awt.Color(208, 224, 246));

        jLabel2.setFont(new java.awt.Font("Verdana", 1, 10));
        jLabel2.setText("Valor de pedidos em carteira");
        jLabel2.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        jLabel41.setFont(new java.awt.Font("Verdana", 1, 10));
        jLabel41.setText("Percentual:");

        jLabel42.setFont(new java.awt.Font("Verdana", 1, 10));
        jLabel42.setText("Percentual:");

        jLabel43.setFont(new java.awt.Font("Verdana", 1, 10));
        jLabel43.setText("Percentual:");

        lblValCart.setFont(new java.awt.Font("Verdana", 0, 10));

        lblValBloq.setFont(new java.awt.Font("Verdana", 0, 10));

        lblPctBloq.setFont(new java.awt.Font("Verdana", 0, 10));

        lblValLib.setFont(new java.awt.Font("Verdana", 0, 10));

        lblValEstEmb.setFont(new java.awt.Font("Verdana", 0, 10));

        lblPctLib.setFont(new java.awt.Font("Verdana", 0, 10));

        lblPctEstEmb.setFont(new java.awt.Font("Verdana", 0, 10));

        jLabel45.setFont(new java.awt.Font("Verdana", 1, 10));
        jLabel45.setText("Pedidos Bloqueados:");

        jLabel46.setFont(new java.awt.Font("Verdana", 1, 10));
        jLabel46.setText("Pedidos Normais:");

        jLabel47.setFont(new java.awt.Font("Verdana", 1, 10));
        jLabel47.setText("Estofados Embalados:");

        jLabel48.setFont(new java.awt.Font("Verdana", 1, 10));
        jLabel48.setText("Pedidos Normais - Detalhado");

        jLabel49.setFont(new java.awt.Font("Verdana", 1, 10));
        jLabel49.setText("Semana corrente:");

        jLabel50.setFont(new java.awt.Font("Verdana", 1, 10));
        jLabel50.setText("Semana seguinte:");

        jLabel51.setFont(new java.awt.Font("Verdana", 1, 10));
        jLabel51.setText("Mês seguinte:");

        jLabel52.setFont(new java.awt.Font("Verdana", 1, 10));
        jLabel52.setText("Percentual:");

        jLabel53.setFont(new java.awt.Font("Verdana", 1, 10));
        jLabel53.setText("Percentual:");

        jLabel54.setFont(new java.awt.Font("Verdana", 1, 10));
        jLabel54.setText("Percentual:");

        lblValMesSeg.setFont(new java.awt.Font("Verdana", 0, 10));

        lblValSemSeg.setFont(new java.awt.Font("Verdana", 0, 10));

        lblValSemAtu.setFont(new java.awt.Font("Verdana", 0, 10));

        lblPctSemAtu.setFont(new java.awt.Font("Verdana", 0, 10));

        lblPctSemSeg.setFont(new java.awt.Font("Verdana", 0, 10));

        lblPctMesSeg.setFont(new java.awt.Font("Verdana", 0, 10));

        jLabel55.setFont(new java.awt.Font("Verdana", 1, 10));
        jLabel55.setText("Mês corrente:");

        lblValMesAtu.setFont(new java.awt.Font("Verdana", 0, 10));

        jLabel56.setFont(new java.awt.Font("Verdana", 1, 10));
        jLabel56.setText("Percentual:");

        lblPctMesAtu.setFont(new java.awt.Font("Verdana", 0, 10));

        jLabel57.setFont(new java.awt.Font("Verdana", 1, 10));
        jLabel57.setText("Estofados Embalados - Detalhado");

        jLabel58.setFont(new java.awt.Font("Verdana", 1, 10));
        jLabel58.setText("Pedidos Bloqueados:");

        lblValEstBloq.setFont(new java.awt.Font("Verdana", 0, 10));

        jLabel59.setFont(new java.awt.Font("Verdana", 1, 10));
        jLabel59.setText("Percentual:");

        lblPctEstBloq.setFont(new java.awt.Font("Verdana", 0, 10));

        jLabel60.setFont(new java.awt.Font("Verdana", 1, 10));
        jLabel60.setText("Pedidos Normais:");

        lblValEstLib.setFont(new java.awt.Font("Verdana", 0, 10));

        jLabel61.setFont(new java.awt.Font("Verdana", 1, 10));
        jLabel61.setText("Percentual:");

        lblPctEstLib.setFont(new java.awt.Font("Verdana", 0, 10));

        jLabel62.setFont(new java.awt.Font("Verdana", 1, 10));
        jLabel62.setText("Pedidos em Conferência:");

        lblValEstConf.setFont(new java.awt.Font("Verdana", 0, 10));

        jLabel63.setFont(new java.awt.Font("Verdana", 1, 10));
        jLabel63.setText("Percentual:");

        lblPctEstConf.setFont(new java.awt.Font("Verdana", 0, 10));

        jLabel64.setFont(new java.awt.Font("Verdana", 1, 10));
        jLabel64.setText("Móveis Embalados:");

        lblValMovEmb.setFont(new java.awt.Font("Verdana", 0, 10));

        jLabel65.setFont(new java.awt.Font("Verdana", 1, 10));
        jLabel65.setText("Percentual:");

        lblPctMovEmb.setFont(new java.awt.Font("Verdana", 0, 10));

        jLabel66.setFont(new java.awt.Font("Verdana", 1, 10));
        jLabel66.setText("Móveis Embalados - Detalhado");

        jLabel67.setFont(new java.awt.Font("Verdana", 1, 10));
        jLabel67.setText("Pedidos Bloqueados:");

        lblValMovBloq.setFont(new java.awt.Font("Verdana", 0, 10));

        jLabel68.setFont(new java.awt.Font("Verdana", 1, 10));
        jLabel68.setText("Percentual:");

        lblPctMovBloq.setFont(new java.awt.Font("Verdana", 0, 10));

        jLabel69.setFont(new java.awt.Font("Verdana", 1, 10));
        jLabel69.setText("Pedidos Normais:");

        lblValMovLib.setFont(new java.awt.Font("Verdana", 0, 10));

        jLabel70.setFont(new java.awt.Font("Verdana", 1, 10));
        jLabel70.setText("Percentual:");

        lblPctMovLib.setFont(new java.awt.Font("Verdana", 0, 10));

        jLabel71.setFont(new java.awt.Font("Verdana", 1, 10));
        jLabel71.setText("Pedidos em Conferência:");

        lblValMovConf.setFont(new java.awt.Font("Verdana", 0, 10));

        jLabel72.setFont(new java.awt.Font("Verdana", 1, 10));
        jLabel72.setText("Percentual:");

        lblPctMovConf.setFont(new java.awt.Font("Verdana", 0, 10));

        jLabel73.setFont(new java.awt.Font("Verdana", 1, 10));
        jLabel73.setText("Semana 3:");

        lblValSem3.setFont(new java.awt.Font("Verdana", 0, 10));

        jLabel74.setFont(new java.awt.Font("Verdana", 1, 10));
        jLabel74.setText("Percentual:");

        lblPctSem3.setFont(new java.awt.Font("Verdana", 0, 10));

        jLabel75.setFont(new java.awt.Font("Verdana", 1, 10));
        jLabel75.setText("Pontos Críticos");

        lblCrit1.setFont(new java.awt.Font("Verdana", 1, 10));

        org.jdesktop.layout.GroupLayout jPanel4Layout = new org.jdesktop.layout.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(org.jdesktop.layout.GroupLayout.LEADING)
            .add(jPanel4Layout.createSequentialGroup()
                .addContainerGap(org.jdesktop.layout.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .add(jPanel4Layout.createParallelGroup(org.jdesktop.layout.GroupLayout.LEADING)
                    .add(jPanel4Layout.createSequentialGroup()
                        .add(jLabel2, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE, 170, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE)
                        .add(10, 10, 10)
                        .add(lblValCart, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE, 270, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE))
                    .add(jSeparator5, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE, 460, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE)
                    .add(jPanel4Layout.createSequentialGroup()
                        .add(jLabel45, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE, 170, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE)
                        .add(10, 10, 10)
                        .add(lblValBloq, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE, 130, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE)
                        .add(10, 10, 10)
                        .add(jLabel41, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE, 70, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE)
                        .add(lblPctBloq, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE, 60, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE))
                    .add(jPanel4Layout.createSequentialGroup()
                        .add(jLabel46, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE, 170, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE)
                        .add(10, 10, 10)
                        .add(lblValLib, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE, 130, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE)
                        .add(10, 10, 10)
                        .add(jLabel42, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE, 70, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE)
                        .add(lblPctLib, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE, 60, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE))
                    .add(jPanel4Layout.createSequentialGroup()
                        .add(jPanel4Layout.createParallelGroup(org.jdesktop.layout.GroupLayout.LEADING)
                            .add(jPanel4Layout.createSequentialGroup()
                                .add(180, 180, 180)
                                .add(lblValEstEmb, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE, 130, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE))
                            .add(jLabel47, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE, 190, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE))
                        .add(10, 10, 10)
                        .add(jLabel43, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE, 70, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE)
                        .add(lblPctEstEmb, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE, 60, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE))
                    .add(jPanel4Layout.createSequentialGroup()
                        .add(jPanel4Layout.createParallelGroup(org.jdesktop.layout.GroupLayout.LEADING)
                            .add(jPanel4Layout.createSequentialGroup()
                                .add(180, 180, 180)
                                .add(lblValMovEmb, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE, 130, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE))
                            .add(jLabel64, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE, 190, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE))
                        .add(10, 10, 10)
                        .add(jLabel65, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE, 70, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE)
                        .add(lblPctMovEmb, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE, 60, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE))
                    .add(jLabel48, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE, 200, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE)
                    .add(jSeparator6, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE, 450, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE)
                    .add(jPanel4Layout.createSequentialGroup()
                        .add(jLabel49, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE, 170, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE)
                        .add(10, 10, 10)
                        .add(lblValSemAtu, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE, 130, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE)
                        .add(10, 10, 10)
                        .add(jLabel52, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE, 70, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE)
                        .add(lblPctSemAtu, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE, 60, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE))
                    .add(jPanel4Layout.createSequentialGroup()
                        .add(jLabel50, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE, 170, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE)
                        .add(10, 10, 10)
                        .add(lblValSemSeg, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE, 130, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE)
                        .add(10, 10, 10)
                        .add(jLabel53, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE, 70, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE)
                        .add(lblPctSemSeg, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE, 60, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE))))
            .add(jPanel4Layout.createSequentialGroup()
                .addContainerGap()
                .add(jLabel73, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE, 170, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE)
                .add(10, 10, 10)
                .add(lblValSem3, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE, 130, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE)
                .add(10, 10, 10)
                .add(jLabel74, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE, 70, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE)
                .add(lblPctSem3, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE, 60, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(org.jdesktop.layout.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .add(jPanel4Layout.createSequentialGroup()
                .addContainerGap()
                .add(jPanel4Layout.createParallelGroup(org.jdesktop.layout.GroupLayout.LEADING)
                    .add(jPanel4Layout.createSequentialGroup()
                        .add(jLabel55, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE, 170, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE)
                        .add(10, 10, 10)
                        .add(lblValMesAtu, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE, 130, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE)
                        .add(10, 10, 10)
                        .add(jLabel56, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE, 70, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE)
                        .add(lblPctMesAtu, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE, 60, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE))
                    .add(jPanel4Layout.createSequentialGroup()
                        .add(jLabel51, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE, 170, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE)
                        .add(10, 10, 10)
                        .add(lblValMesSeg, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE, 130, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE)
                        .add(10, 10, 10)
                        .add(jLabel54, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE, 70, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE)
                        .add(lblPctMesSeg, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE, 60, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE))
                    .add(jLabel57, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE, 200, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE)
                    .add(jSeparator7, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE, 450, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE)
                    .add(jPanel4Layout.createSequentialGroup()
                        .add(jLabel58, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE, 170, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE)
                        .add(10, 10, 10)
                        .add(lblValEstBloq, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE, 130, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE)
                        .add(10, 10, 10)
                        .add(jLabel59, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE, 70, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE)
                        .add(lblPctEstBloq, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE, 60, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE))
                    .add(jPanel4Layout.createSequentialGroup()
                        .add(jLabel60, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE, 170, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE)
                        .add(10, 10, 10)
                        .add(lblValEstLib, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE, 130, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE)
                        .add(10, 10, 10)
                        .add(jLabel61, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE, 70, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE)
                        .add(lblPctEstLib, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE, 60, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE))
                    .add(jPanel4Layout.createSequentialGroup()
                        .add(jLabel62, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE, 170, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE)
                        .add(10, 10, 10)
                        .add(lblValEstConf, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE, 130, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE)
                        .add(10, 10, 10)
                        .add(jLabel63, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE, 70, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE)
                        .add(lblPctEstConf, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE, 60, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE))
                    .add(jLabel66, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE, 200, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE)
                    .add(jSeparator8, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE, 450, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE)
                    .add(jPanel4Layout.createSequentialGroup()
                        .add(jLabel67, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE, 170, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE)
                        .add(10, 10, 10)
                        .add(lblValMovBloq, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE, 130, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE)
                        .add(10, 10, 10)
                        .add(jLabel68, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE, 70, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE)
                        .add(lblPctMovBloq, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE, 60, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE))
                    .add(jPanel4Layout.createSequentialGroup()
                        .add(jLabel69, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE, 170, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE)
                        .add(10, 10, 10)
                        .add(lblValMovLib, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE, 130, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE)
                        .add(10, 10, 10)
                        .add(jLabel70, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE, 70, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE)
                        .add(lblPctMovLib, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE, 60, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE))
                    .add(jPanel4Layout.createSequentialGroup()
                        .add(jLabel71, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE, 170, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE)
                        .add(10, 10, 10)
                        .add(lblValMovConf, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE, 130, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE)
                        .add(10, 10, 10)
                        .add(jLabel72, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE, 70, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE)
                        .add(lblPctMovConf, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE, 60, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(org.jdesktop.layout.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .add(org.jdesktop.layout.GroupLayout.TRAILING, jPanel4Layout.createSequentialGroup()
                .addContainerGap(org.jdesktop.layout.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .add(jPanel4Layout.createParallelGroup(org.jdesktop.layout.GroupLayout.LEADING, false)
                    .add(jLabel75, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE, 200, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE)
                    .add(jSeparator9, org.jdesktop.layout.GroupLayout.DEFAULT_SIZE, 450, Short.MAX_VALUE)
                    .add(lblCrit1, org.jdesktop.layout.GroupLayout.DEFAULT_SIZE, 118, Short.MAX_VALUE))
                .addContainerGap())
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(org.jdesktop.layout.GroupLayout.LEADING)
            .add(jPanel4Layout.createSequentialGroup()
                .addContainerGap()
                .add(jPanel4Layout.createParallelGroup(org.jdesktop.layout.GroupLayout.LEADING)
                    .add(jLabel2)
                    .add(lblValCart, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE, 15, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE))
                .add(5, 5, 5)
                .add(jSeparator5, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE, 10, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE)
                .add(jPanel4Layout.createParallelGroup(org.jdesktop.layout.GroupLayout.LEADING)
                    .add(jLabel45)
                    .add(lblValBloq, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE, 15, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE)
                    .add(jLabel41)
                    .add(lblPctBloq, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE, 15, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE))
                .add(5, 5, 5)
                .add(jPanel4Layout.createParallelGroup(org.jdesktop.layout.GroupLayout.LEADING)
                    .add(jLabel46)
                    .add(lblValLib, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE, 15, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE)
                    .add(jLabel42)
                    .add(lblPctLib, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE, 15, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE))
                .add(5, 5, 5)
                .add(jPanel4Layout.createParallelGroup(org.jdesktop.layout.GroupLayout.LEADING)
                    .add(lblValEstEmb, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE, 15, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE)
                    .add(jLabel47)
                    .add(jLabel43)
                    .add(lblPctEstEmb, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE, 15, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE))
                .add(5, 5, 5)
                .add(jPanel4Layout.createParallelGroup(org.jdesktop.layout.GroupLayout.LEADING)
                    .add(lblValMovEmb, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE, 15, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE)
                    .add(jLabel64)
                    .add(jLabel65)
                    .add(lblPctMovEmb, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE, 15, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE))
                .add(25, 25, 25)
                .add(jLabel48)
                .add(6, 6, 6)
                .add(jSeparator6, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE, 10, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE)
                .add(jPanel4Layout.createParallelGroup(org.jdesktop.layout.GroupLayout.LEADING)
                    .add(jLabel49)
                    .add(lblValSemAtu, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE, 15, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE)
                    .add(jLabel52)
                    .add(lblPctSemAtu, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE, 15, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE))
                .add(5, 5, 5)
                .add(jPanel4Layout.createParallelGroup(org.jdesktop.layout.GroupLayout.LEADING)
                    .add(jLabel50)
                    .add(lblValSemSeg, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE, 15, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE)
                    .add(jLabel53)
                    .add(lblPctSemSeg, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE, 15, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(org.jdesktop.layout.LayoutStyle.RELATED)
                .add(jPanel4Layout.createParallelGroup(org.jdesktop.layout.GroupLayout.LEADING)
                    .add(jLabel73)
                    .add(lblValSem3, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE, 15, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE)
                    .add(jLabel74)
                    .add(lblPctSem3, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE, 15, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(org.jdesktop.layout.LayoutStyle.RELATED)
                .add(jPanel4Layout.createParallelGroup(org.jdesktop.layout.GroupLayout.LEADING)
                    .add(jLabel55)
                    .add(lblValMesAtu, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE, 15, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE)
                    .add(jLabel56)
                    .add(lblPctMesAtu, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE, 15, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE))
                .add(5, 5, 5)
                .add(jPanel4Layout.createParallelGroup(org.jdesktop.layout.GroupLayout.LEADING)
                    .add(jLabel51)
                    .add(lblValMesSeg, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE, 15, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE)
                    .add(jLabel54)
                    .add(lblPctMesSeg, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE, 15, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE))
                .add(25, 25, 25)
                .add(jLabel57)
                .add(6, 6, 6)
                .add(jSeparator7, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE, 10, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE)
                .add(jPanel4Layout.createParallelGroup(org.jdesktop.layout.GroupLayout.LEADING)
                    .add(jLabel58)
                    .add(lblValEstBloq, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE, 15, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE)
                    .add(jLabel59)
                    .add(lblPctEstBloq, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE, 15, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE))
                .add(5, 5, 5)
                .add(jPanel4Layout.createParallelGroup(org.jdesktop.layout.GroupLayout.LEADING)
                    .add(jLabel60)
                    .add(lblValEstLib, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE, 15, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE)
                    .add(jLabel61)
                    .add(lblPctEstLib, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE, 15, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE))
                .add(5, 5, 5)
                .add(jPanel4Layout.createParallelGroup(org.jdesktop.layout.GroupLayout.LEADING)
                    .add(jLabel62)
                    .add(lblValEstConf, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE, 15, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE)
                    .add(jLabel63)
                    .add(lblPctEstConf, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE, 15, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE))
                .add(25, 25, 25)
                .add(jLabel66)
                .add(6, 6, 6)
                .add(jSeparator8, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE, 10, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE)
                .add(jPanel4Layout.createParallelGroup(org.jdesktop.layout.GroupLayout.LEADING)
                    .add(jLabel67)
                    .add(lblValMovBloq, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE, 15, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE)
                    .add(jLabel68)
                    .add(lblPctMovBloq, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE, 15, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE))
                .add(5, 5, 5)
                .add(jPanel4Layout.createParallelGroup(org.jdesktop.layout.GroupLayout.LEADING)
                    .add(jLabel69)
                    .add(lblValMovLib, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE, 15, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE)
                    .add(jLabel70)
                    .add(lblPctMovLib, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE, 15, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE))
                .add(5, 5, 5)
                .add(jPanel4Layout.createParallelGroup(org.jdesktop.layout.GroupLayout.LEADING)
                    .add(jLabel71)
                    .add(lblValMovConf, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE, 15, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE)
                    .add(jLabel72)
                    .add(lblPctMovConf, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE, 15, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE))
                .add(18, 18, 18)
                .add(jLabel75)
                .add(6, 6, 6)
                .add(jSeparator9, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE, 10, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(org.jdesktop.layout.LayoutStyle.RELATED)
                .add(lblCrit1, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE, 14, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(71, Short.MAX_VALUE))
        );

        jScrollPane1.setViewportView(jPanel4);

        org.jdesktop.layout.GroupLayout jPanel2Layout = new org.jdesktop.layout.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(org.jdesktop.layout.GroupLayout.LEADING)
            .add(jScrollPane1, org.jdesktop.layout.GroupLayout.DEFAULT_SIZE, 486, Short.MAX_VALUE)
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(org.jdesktop.layout.GroupLayout.LEADING)
            .add(jPanel2Layout.createSequentialGroup()
                .add(jScrollPane1, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE, 306, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(org.jdesktop.layout.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        getContentPane().add(jPanel2);
        jPanel2.setBounds(0, 60, 490, 310);

        barraProgresso.setBackground(new java.awt.Color(255, 255, 255));
        barraProgresso.setForeground(new java.awt.Color(208, 224, 246));
        barraProgresso.setMaximum(20);
        barraProgresso.setStringPainted(true);
        getContentPane().add(barraProgresso);
        barraProgresso.setBounds(330, 380, 146, 17);

        setBounds(10, 10, 499, 440);
    }// </editor-fold>//GEN-END:initComponents

    private void btnCancelarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCancelarActionPerformed
        /*
            try {
            this.setClosed(true);//GEN-LAST:event_btnCancelarActionPerformed
            } catch (PropertyVetoException ex) {
            Logger.getLogger(scrFecSemana.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
        */
    }                                           

    public void update(Observable o, Object arg) {
        if (arg instanceof Boolean) {
                        
        } else {
            barraProgresso.setValue( (Integer) arg);
        }
    }

    private void btnConfirmarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnConfirmarActionPerformed
        //                                      
    }//GEN-LAST:event_btnConfirmarActionPerformed

    private void btnAlterarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAlterarActionPerformed
        //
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
    private javax.swing.JProgressBar barraProgresso;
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
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel41;
    private javax.swing.JLabel jLabel42;
    private javax.swing.JLabel jLabel43;
    private javax.swing.JLabel jLabel45;
    private javax.swing.JLabel jLabel46;
    private javax.swing.JLabel jLabel47;
    private javax.swing.JLabel jLabel48;
    private javax.swing.JLabel jLabel49;
    private javax.swing.JLabel jLabel50;
    private javax.swing.JLabel jLabel51;
    private javax.swing.JLabel jLabel52;
    private javax.swing.JLabel jLabel53;
    private javax.swing.JLabel jLabel54;
    private javax.swing.JLabel jLabel55;
    private javax.swing.JLabel jLabel56;
    private javax.swing.JLabel jLabel57;
    private javax.swing.JLabel jLabel58;
    private javax.swing.JLabel jLabel59;
    private javax.swing.JLabel jLabel60;
    private javax.swing.JLabel jLabel61;
    private javax.swing.JLabel jLabel62;
    private javax.swing.JLabel jLabel63;
    private javax.swing.JLabel jLabel64;
    private javax.swing.JLabel jLabel65;
    private javax.swing.JLabel jLabel66;
    private javax.swing.JLabel jLabel67;
    private javax.swing.JLabel jLabel68;
    private javax.swing.JLabel jLabel69;
    private javax.swing.JLabel jLabel70;
    private javax.swing.JLabel jLabel71;
    private javax.swing.JLabel jLabel72;
    private javax.swing.JLabel jLabel73;
    private javax.swing.JLabel jLabel74;
    private javax.swing.JLabel jLabel75;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JSeparator jSeparator5;
    private javax.swing.JSeparator jSeparator6;
    private javax.swing.JSeparator jSeparator7;
    private javax.swing.JSeparator jSeparator8;
    private javax.swing.JSeparator jSeparator9;
    private javax.swing.JLabel lblCrit1;
    private javax.swing.JLabel lblPctBloq;
    private javax.swing.JLabel lblPctEstBloq;
    private javax.swing.JLabel lblPctEstConf;
    private javax.swing.JLabel lblPctEstEmb;
    private javax.swing.JLabel lblPctEstLib;
    private javax.swing.JLabel lblPctLib;
    private javax.swing.JLabel lblPctMesAtu;
    private javax.swing.JLabel lblPctMesSeg;
    private javax.swing.JLabel lblPctMovBloq;
    private javax.swing.JLabel lblPctMovConf;
    private javax.swing.JLabel lblPctMovEmb;
    private javax.swing.JLabel lblPctMovLib;
    private javax.swing.JLabel lblPctSem3;
    private javax.swing.JLabel lblPctSemAtu;
    private javax.swing.JLabel lblPctSemSeg;
    private javax.swing.JLabel lblValBloq;
    private javax.swing.JLabel lblValCart;
    private javax.swing.JLabel lblValEstBloq;
    private javax.swing.JLabel lblValEstConf;
    private javax.swing.JLabel lblValEstEmb;
    private javax.swing.JLabel lblValEstLib;
    private javax.swing.JLabel lblValLib;
    private javax.swing.JLabel lblValMesAtu;
    private javax.swing.JLabel lblValMesSeg;
    private javax.swing.JLabel lblValMovBloq;
    private javax.swing.JLabel lblValMovConf;
    private javax.swing.JLabel lblValMovEmb;
    private javax.swing.JLabel lblValMovLib;
    private javax.swing.JLabel lblValSem3;
    private javax.swing.JLabel lblValSemAtu;
    private javax.swing.JLabel lblValSemSeg;
    // End of variables declaration//GEN-END:variables
        
}
