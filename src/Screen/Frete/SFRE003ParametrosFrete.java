package Screen.Frete;

import API.sysVariaveis;
import br.com.alberflex.model.dao.ParametrosFreteDAO;
import br.com.alberflex.model.dto.ParametroFreteDTO;
import br.com.alberflex.model.dto.ParametroFreteMinMaxDTO;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.LinkedList;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class SFRE003ParametrosFrete extends javax.swing.JFrame {

    private boolean novo = false;
    private boolean modificar = false;
    private boolean excluir = false;

    public SFRE003ParametrosFrete() {
        initComponents();
        
               btnConsultar.setEnabled(true);
        btnNovo.setEnabled(true);
        btnModificar.setEnabled(false);
        btnExcluir.setEnabled(false);
        btnConfirmar.setEnabled(false);
        btnCancelar.setEnabled(false);

        txtCodTransportadora.setEnabled(false);
        txtCodCidade.setEnabled(false);
        cxComboTransportadora.setEnabled(false);
        cxComboUf.setEnabled(false);
        cxComboCidade.setEnabled(false);

        tbTabelaParametroFrete.setEnabled(false);
        tbMinMax.setEnabled(false);
        checkCidade.setEnabled(false);
        checkRegiao.setEnabled(false);

        txtAcadaKg.setEnabled(false);
        txtAcadaValor.setEnabled(false);
        txtAcimaKg.setEnabled(false);
        txtAcimaValor.setEnabled(false);
        txtAcadaM3.setEnabled(false);
        txtValorAcadaM3.setEnabled(false);
        txtAcadaKgNF.setEnabled(false);
        txtPorcentagemNF.setEnabled(false);
        txtFixo1.setEnabled(false);
        txtFixo2.setEnabled(false);
        txtFixo3.setEnabled(false);
        txtSuframa.setEnabled(false);
        txtMin.setEnabled(false);
        txtMax.setEnabled(false);
        txtValor.setEnabled(false);
        tbMinMax.setEnabled(false);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        txtIdRegiaoCidade = new javax.swing.JTextField();
        jLabel36 = new javax.swing.JLabel();
        jLabel41 = new javax.swing.JLabel();
        txtBuscaId = new javax.swing.JTextField();
        jScrollPane2 = new javax.swing.JScrollPane();
        tbTabelaParametroFrete = new javax.swing.JTable();
        jPanel2 = new javax.swing.JPanel();
        btnConsultar = new javax.swing.JButton();
        txtBuscaIdCid = new javax.swing.JTextField();
        jLabel42 = new javax.swing.JLabel();
        txtBuscaRegiao = new javax.swing.JTextField();
        jLabel32 = new javax.swing.JLabel();
        txtBuscaTransportadora = new javax.swing.JTextField();
        jLabel40 = new javax.swing.JLabel();
        jLabel43 = new javax.swing.JLabel();
        txtBuscaCidade = new javax.swing.JTextField();
        jPanel3 = new javax.swing.JPanel();
        checkCidade = new javax.swing.JCheckBox();
        checkRegiao = new javax.swing.JCheckBox();
        btnConfirmar = new javax.swing.JButton();
        btnCancelar = new javax.swing.JButton();
        btnExcluir = new javax.swing.JButton();
        btnModificar = new javax.swing.JButton();
        btnNovo = new javax.swing.JButton();
        cxComboUf = new javax.swing.JComboBox<>();
        jLabel34 = new javax.swing.JLabel();
        txtCodCidade = new javax.swing.JTextField();
        jLabel38 = new javax.swing.JLabel();
        cxComboTransportadora = new javax.swing.JComboBox<>();
        jLabel44 = new javax.swing.JLabel();
        txtCodTransportadora = new javax.swing.JTextField();
        jLabel37 = new javax.swing.JLabel();
        textoCidReg = new javax.swing.JLabel();
        cxComboCidade = new javax.swing.JComboBox<>();
        jPanel4 = new javax.swing.JPanel();
        btnExcluirMaxMin = new javax.swing.JButton();
        jScrollPane4 = new javax.swing.JScrollPane();
        tbMinMax = new javax.swing.JTable();
        jLabel27 = new javax.swing.JLabel();
        jLabel26 = new javax.swing.JLabel();
        jLabel28 = new javax.swing.JLabel();
        jLabel22 = new javax.swing.JLabel();
        jLabel23 = new javax.swing.JLabel();
        jLabel21 = new javax.swing.JLabel();
        txtFixo1 = new javax.swing.JTextField();
        txtFixo3 = new javax.swing.JTextField();
        txtFixo2 = new javax.swing.JTextField();
        txtAcimaKg = new javax.swing.JTextField();
        txtAcimaValor = new javax.swing.JTextField();
        txtSuframa = new javax.swing.JTextField();
        jLabel29 = new javax.swing.JLabel();
        txtMin = new javax.swing.JTextField();
        jLabel30 = new javax.swing.JLabel();
        txtValor = new javax.swing.JTextField();
        jLabel31 = new javax.swing.JLabel();
        txtMax = new javax.swing.JTextField();
        btnNovoMaxMin = new javax.swing.JButton();
        btnModificarMaxMin = new javax.swing.JButton();
        jLabel24 = new javax.swing.JLabel();
        txtAcadaKg = new javax.swing.JTextField();
        txtAcadaValor = new javax.swing.JTextField();
        jLabel25 = new javax.swing.JLabel();
        jLabel35 = new javax.swing.JLabel();
        txtAcadaM3 = new javax.swing.JTextField();
        txtValorAcadaM3 = new javax.swing.JTextField();
        jLabel33 = new javax.swing.JLabel();
        jLabel39 = new javax.swing.JLabel();
        txtAcadaKgNF = new javax.swing.JTextField();
        txtPorcentagemNF = new javax.swing.JTextField();
        jLabel45 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Parametros do Frete");
        addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowOpened(java.awt.event.WindowEvent evt) {
                formWindowOpened(evt);
            }
        });
        getContentPane().setLayout(null);

        txtIdRegiaoCidade.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        txtIdRegiaoCidade.setEnabled(false);
        txtIdRegiaoCidade.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtIdRegiaoCidadeActionPerformed(evt);
            }
        });
        getContentPane().add(txtIdRegiaoCidade);
        txtIdRegiaoCidade.setBounds(20, 110, 60, 30);

        jLabel36.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        jLabel36.setText("Id");
        getContentPane().add(jLabel36);
        jLabel36.setBounds(30, 90, 40, 20);

        jLabel41.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        jLabel41.setText("Id");
        getContentPane().add(jLabel41);
        jLabel41.setBounds(30, 20, 50, 20);
        getContentPane().add(txtBuscaId);
        txtBuscaId.setBounds(20, 40, 60, 30);

        tbTabelaParametroFrete.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Id", "Cod. T.", "Transportadora", "Cod. C.", "Cidade"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tbTabelaParametroFrete.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        tbTabelaParametroFrete.addMouseMotionListener(new java.awt.event.MouseMotionAdapter() {
            public void mouseDragged(java.awt.event.MouseEvent evt) {
                tbTabelaParametroFreteMouseDragged(evt);
            }
        });
        tbTabelaParametroFrete.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tbTabelaParametroFreteMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                tbTabelaParametroFreteMouseEntered(evt);
            }
        });
        jScrollPane2.setViewportView(tbTabelaParametroFrete);
        if (tbTabelaParametroFrete.getColumnModel().getColumnCount() > 0) {
            tbTabelaParametroFrete.getColumnModel().getColumn(0).setMinWidth(5);
            tbTabelaParametroFrete.getColumnModel().getColumn(0).setPreferredWidth(0);
            tbTabelaParametroFrete.getColumnModel().getColumn(1).setPreferredWidth(110);
            tbTabelaParametroFrete.getColumnModel().getColumn(2).setPreferredWidth(210);
            tbTabelaParametroFrete.getColumnModel().getColumn(3).setPreferredWidth(5);
            tbTabelaParametroFrete.getColumnModel().getColumn(4).setPreferredWidth(240);
        }

        getContentPane().add(jScrollPane2);
        jScrollPane2.setBounds(20, 150, 900, 260);

        jPanel2.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        jPanel2.setLayout(null);

        btnConsultar.setFont(new java.awt.Font("Verdana", 1, 12)); // NOI18N
        btnConsultar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/1408_32x32.png"))); // NOI18N
        btnConsultar.setText("Buscar");
        btnConsultar.setToolTipText("Consultar");
        btnConsultar.setBorderPainted(false);
        btnConsultar.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        btnConsultar.setMargin(new java.awt.Insets(2, 5, 2, 14));
        btnConsultar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnConsultarActionPerformed(evt);
            }
        });
        jPanel2.add(btnConsultar);
        btnConsultar.setBounds(920, 20, 150, 41);
        jPanel2.add(txtBuscaIdCid);
        txtBuscaIdCid.setBounds(530, 30, 70, 30);

        jLabel42.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        jLabel42.setText("Cod. C.");
        jPanel2.add(jLabel42);
        jLabel42.setBounds(540, 10, 50, 20);
        jPanel2.add(txtBuscaRegiao);
        txtBuscaRegiao.setBounds(260, 30, 260, 30);

        jLabel32.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        jLabel32.setText("Transportadora");
        jPanel2.add(jLabel32);
        jLabel32.setBounds(270, 10, 170, 20);
        jPanel2.add(txtBuscaTransportadora);
        txtBuscaTransportadora.setBounds(80, 30, 170, 30);

        jLabel40.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        jLabel40.setText("Cod. T.");
        jPanel2.add(jLabel40);
        jLabel40.setBounds(90, 10, 50, 20);

        jLabel43.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        jLabel43.setText("Cidade/Regiao");
        jPanel2.add(jLabel43);
        jLabel43.setBounds(690, 10, 120, 20);
        jPanel2.add(txtBuscaCidade);
        txtBuscaCidade.setBounds(680, 30, 230, 30);

        getContentPane().add(jPanel2);
        jPanel2.setBounds(10, 10, 1080, 70);

        jPanel3.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        jPanel3.setLayout(null);

        checkCidade.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        checkCidade.setForeground(new java.awt.Color(0, 0, 204));
        checkCidade.setSelected(true);
        checkCidade.setText("Cidade");
        checkCidade.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                checkCidadeActionPerformed(evt);
            }
        });
        jPanel3.add(checkCidade);
        checkCidade.setBounds(780, 10, 63, 20);

        checkRegiao.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        checkRegiao.setForeground(new java.awt.Color(0, 0, 204));
        checkRegiao.setText("Regiao");
        checkRegiao.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                checkRegiaoActionPerformed(evt);
            }
        });
        jPanel3.add(checkRegiao);
        checkRegiao.setBounds(840, 10, 65, 20);

        btnConfirmar.setFont(new java.awt.Font("Verdana", 1, 12)); // NOI18N
        btnConfirmar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/7881_32x32.png"))); // NOI18N
        btnConfirmar.setText("Confirmar");
        btnConfirmar.setToolTipText("Confirmar");
        btnConfirmar.setBorderPainted(false);
        btnConfirmar.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        btnConfirmar.setMargin(new java.awt.Insets(2, 5, 2, 14));
        btnConfirmar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnConfirmarActionPerformed(evt);
            }
        });
        jPanel3.add(btnConfirmar);
        btnConfirmar.setBounds(920, 250, 150, 40);

        btnCancelar.setFont(new java.awt.Font("Verdana", 1, 12)); // NOI18N
        btnCancelar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/7694_32x32.png"))); // NOI18N
        btnCancelar.setText("Cancelar");
        btnCancelar.setToolTipText("Cancelar");
        btnCancelar.setBorderPainted(false);
        btnCancelar.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        btnCancelar.setMargin(new java.awt.Insets(2, 5, 2, 14));
        btnCancelar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCancelarActionPerformed(evt);
            }
        });
        jPanel3.add(btnCancelar);
        btnCancelar.setBounds(920, 290, 150, 40);

        btnExcluir.setFont(new java.awt.Font("Verdana", 1, 12)); // NOI18N
        btnExcluir.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/2188_32x32.png"))); // NOI18N
        btnExcluir.setText("Excluir");
        btnExcluir.setToolTipText("Excluir");
        btnExcluir.setBorderPainted(false);
        btnExcluir.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        btnExcluir.setMargin(new java.awt.Insets(2, 5, 2, 14));
        btnExcluir.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnExcluirActionPerformed(evt);
            }
        });
        jPanel3.add(btnExcluir);
        btnExcluir.setBounds(920, 150, 150, 40);

        btnModificar.setFont(new java.awt.Font("Verdana", 1, 12)); // NOI18N
        btnModificar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/1957_32x32.png"))); // NOI18N
        btnModificar.setText("Alterar");
        btnModificar.setToolTipText("Alterar");
        btnModificar.setBorderPainted(false);
        btnModificar.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        btnModificar.setMargin(new java.awt.Insets(2, 5, 2, 14));
        btnModificar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnModificarActionPerformed(evt);
            }
        });
        jPanel3.add(btnModificar);
        btnModificar.setBounds(920, 110, 150, 40);

        btnNovo.setFont(new java.awt.Font("Verdana", 1, 12)); // NOI18N
        btnNovo.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/add_32x32.png"))); // NOI18N
        btnNovo.setText("Novo");
        btnNovo.setToolTipText("Novo");
        btnNovo.setBorderPainted(false);
        btnNovo.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        btnNovo.setMargin(new java.awt.Insets(2, 2, 2, 14));
        btnNovo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnNovoActionPerformed(evt);
            }
        });
        jPanel3.add(btnNovo);
        btnNovo.setBounds(920, 70, 150, 40);

        cxComboUf.setFont(new java.awt.Font("Verdana", 1, 14)); // NOI18N
        cxComboUf.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "SP", "AC", "AL", "AM", "AP", "BA", "CE", "DF", "ES", "GO", "MA", "MG", "MS", "MT", "PA", "PB", "PE", "PI", "PR", "RJ", "RN", "RR", "RS", "SC", "SE", "TO", "." }));
        cxComboUf.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                cxComboUfItemStateChanged(evt);
            }
        });
        jPanel3.add(cxComboUf);
        cxComboUf.setBounds(610, 30, 60, 30);

        jLabel34.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        jLabel34.setText("Uf");
        jPanel3.add(jLabel34);
        jLabel34.setBounds(630, 10, 40, 20);

        txtCodCidade.setEditable(false);
        txtCodCidade.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        txtCodCidade.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtCodCidadeActionPerformed(evt);
            }
        });
        jPanel3.add(txtCodCidade);
        txtCodCidade.setBounds(530, 30, 70, 30);

        jLabel38.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        jLabel38.setText("Cod. C.");
        jPanel3.add(jLabel38);
        jLabel38.setBounds(540, 10, 60, 20);

        cxComboTransportadora.setFont(new java.awt.Font("Verdana", 1, 14)); // NOI18N
        cxComboTransportadora.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                cxComboTransportadoraItemStateChanged(evt);
            }
        });
        cxComboTransportadora.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cxComboTransportadoraActionPerformed(evt);
            }
        });
        jPanel3.add(cxComboTransportadora);
        cxComboTransportadora.setBounds(260, 30, 260, 30);

        jLabel44.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        jLabel44.setText("Transportadora");
        jPanel3.add(jLabel44);
        jLabel44.setBounds(280, 10, 170, 20);

        txtCodTransportadora.setEditable(false);
        txtCodTransportadora.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        txtCodTransportadora.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtCodTransportadoraActionPerformed(evt);
            }
        });
        jPanel3.add(txtCodTransportadora);
        txtCodTransportadora.setBounds(80, 30, 170, 30);

        jLabel37.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        jLabel37.setText("Cod. T.");
        jPanel3.add(jLabel37);
        jLabel37.setBounds(90, 10, 60, 20);

        textoCidReg.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        textoCidReg.setText("Cidade");
        jPanel3.add(textoCidReg);
        textoCidReg.setBounds(690, 10, 60, 20);

        cxComboCidade.setFont(new java.awt.Font("Verdana", 1, 14)); // NOI18N
        cxComboCidade.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                cxComboCidadeItemStateChanged(evt);
            }
        });
        cxComboCidade.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cxComboCidadeActionPerformed(evt);
            }
        });
        jPanel3.add(cxComboCidade);
        cxComboCidade.setBounds(680, 30, 230, 30);

        getContentPane().add(jPanel3);
        jPanel3.setBounds(10, 80, 1080, 340);

        jPanel4.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        jPanel4.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        btnExcluirMaxMin.setFont(new java.awt.Font("Verdana", 1, 12)); // NOI18N
        btnExcluirMaxMin.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/action_stop.gif"))); // NOI18N
        btnExcluirMaxMin.setText("Excluir");
        btnExcluirMaxMin.setToolTipText("Excluir");
        btnExcluirMaxMin.setBorderPainted(false);
        btnExcluirMaxMin.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        btnExcluirMaxMin.setMargin(new java.awt.Insets(2, 5, 2, 14));
        btnExcluirMaxMin.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnExcluirMaxMinActionPerformed(evt);
            }
        });
        jPanel4.add(btnExcluirMaxMin, new org.netbeans.lib.awtextra.AbsoluteConstraints(920, 140, 150, 30));

        tbMinMax.setBackground(new java.awt.Color(204, 255, 204));
        tbMinMax.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "KG Min", "KG Max", "Valor"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tbMinMax.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        tbMinMax.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tbMinMaxMouseClicked(evt);
            }
        });
        jScrollPane4.setViewportView(tbMinMax);
        if (tbMinMax.getColumnModel().getColumnCount() > 0) {
            tbMinMax.getColumnModel().getColumn(0).setPreferredWidth(60);
            tbMinMax.getColumnModel().getColumn(1).setPreferredWidth(60);
            tbMinMax.getColumnModel().getColumn(2).setPreferredWidth(100);
        }

        jPanel4.add(jScrollPane4, new org.netbeans.lib.awtextra.AbsoluteConstraints(680, 70, 230, 100));

        jLabel27.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        jLabel27.setText("Acima de (R$)");
        jPanel4.add(jLabel27, new org.netbeans.lib.awtextra.AbsoluteConstraints(310, 10, 90, 20));

        jLabel26.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        jLabel26.setText("Acima de (KG)");
        jPanel4.add(jLabel26, new org.netbeans.lib.awtextra.AbsoluteConstraints(210, 10, 90, 20));

        jLabel28.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        jLabel28.setText("Suframa");
        jPanel4.add(jLabel28, new org.netbeans.lib.awtextra.AbsoluteConstraints(90, 70, 70, 20));

        jLabel22.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        jLabel22.setText("Fixo 3");
        jPanel4.add(jLabel22, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 70, 70, 20));

        jLabel23.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        jLabel23.setText("Fixo 2");
        jPanel4.add(jLabel23, new org.netbeans.lib.awtextra.AbsoluteConstraints(90, 10, 70, 20));

        jLabel21.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        jLabel21.setText("Fixo 1");
        jPanel4.add(jLabel21, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 10, 70, 20));

        txtFixo1.setBackground(new java.awt.Color(255, 255, 204));
        txtFixo1.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        txtFixo1.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                txtFixo1KeyTyped(evt);
            }
        });
        jPanel4.add(txtFixo1, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 30, 80, 30));

        txtFixo3.setBackground(new java.awt.Color(255, 255, 204));
        txtFixo3.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        txtFixo3.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                txtFixo3KeyTyped(evt);
            }
        });
        jPanel4.add(txtFixo3, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 90, 80, 30));

        txtFixo2.setBackground(new java.awt.Color(255, 255, 204));
        txtFixo2.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        txtFixo2.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                txtFixo2KeyTyped(evt);
            }
        });
        jPanel4.add(txtFixo2, new org.netbeans.lib.awtextra.AbsoluteConstraints(90, 30, 80, 30));

        txtAcimaKg.setBackground(new java.awt.Color(165, 198, 255));
        txtAcimaKg.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        txtAcimaKg.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                txtAcimaKgKeyTyped(evt);
            }
        });
        jPanel4.add(txtAcimaKg, new org.netbeans.lib.awtextra.AbsoluteConstraints(210, 30, 100, 30));

        txtAcimaValor.setBackground(new java.awt.Color(165, 198, 255));
        txtAcimaValor.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        txtAcimaValor.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                txtAcimaValorKeyTyped(evt);
            }
        });
        jPanel4.add(txtAcimaValor, new org.netbeans.lib.awtextra.AbsoluteConstraints(310, 30, 100, 30));

        txtSuframa.setBackground(new java.awt.Color(255, 255, 204));
        txtSuframa.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        txtSuframa.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                txtSuframaKeyTyped(evt);
            }
        });
        jPanel4.add(txtSuframa, new org.netbeans.lib.awtextra.AbsoluteConstraints(90, 90, 80, 30));

        jLabel29.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        jLabel29.setText("KG Min");
        jPanel4.add(jLabel29, new org.netbeans.lib.awtextra.AbsoluteConstraints(680, 10, 50, 20));

        txtMin.setBackground(new java.awt.Color(204, 255, 204));
        txtMin.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        txtMin.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtMinActionPerformed(evt);
            }
        });
        txtMin.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                txtMinKeyTyped(evt);
            }
        });
        jPanel4.add(txtMin, new org.netbeans.lib.awtextra.AbsoluteConstraints(680, 30, 60, 30));

        jLabel30.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        jLabel30.setText("Valor");
        jPanel4.add(jLabel30, new org.netbeans.lib.awtextra.AbsoluteConstraints(820, 10, 90, 20));

        txtValor.setBackground(new java.awt.Color(204, 255, 204));
        txtValor.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        txtValor.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                txtValorKeyTyped(evt);
            }
        });
        jPanel4.add(txtValor, new org.netbeans.lib.awtextra.AbsoluteConstraints(820, 30, 90, 30));

        jLabel31.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        jLabel31.setText("KG Max");
        jPanel4.add(jLabel31, new org.netbeans.lib.awtextra.AbsoluteConstraints(750, 10, 50, 20));

        txtMax.setBackground(new java.awt.Color(204, 255, 204));
        txtMax.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        txtMax.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                txtMaxKeyTyped(evt);
            }
        });
        jPanel4.add(txtMax, new org.netbeans.lib.awtextra.AbsoluteConstraints(750, 30, 60, 30));

        btnNovoMaxMin.setFont(new java.awt.Font("Verdana", 1, 12)); // NOI18N
        btnNovoMaxMin.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/page_new.gif"))); // NOI18N
        btnNovoMaxMin.setText("Novo");
        btnNovoMaxMin.setToolTipText("Novo");
        btnNovoMaxMin.setBorderPainted(false);
        btnNovoMaxMin.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        btnNovoMaxMin.setMargin(new java.awt.Insets(2, 5, 2, 14));
        btnNovoMaxMin.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnNovoMaxMinActionPerformed(evt);
            }
        });
        jPanel4.add(btnNovoMaxMin, new org.netbeans.lib.awtextra.AbsoluteConstraints(920, 80, 150, 30));

        btnModificarMaxMin.setFont(new java.awt.Font("Verdana", 1, 12)); // NOI18N
        btnModificarMaxMin.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/icon_accept.gif"))); // NOI18N
        btnModificarMaxMin.setText("Alterar");
        btnModificarMaxMin.setToolTipText("Modificar");
        btnModificarMaxMin.setBorderPainted(false);
        btnModificarMaxMin.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        btnModificarMaxMin.setMargin(new java.awt.Insets(2, 5, 2, 14));
        btnModificarMaxMin.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnModificarMaxMinActionPerformed(evt);
            }
        });
        jPanel4.add(btnModificarMaxMin, new org.netbeans.lib.awtextra.AbsoluteConstraints(920, 110, 150, 30));

        jLabel24.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        jLabel24.setText("A cada (KG)");
        jPanel4.add(jLabel24, new org.netbeans.lib.awtextra.AbsoluteConstraints(210, 70, 90, 20));

        txtAcadaKg.setBackground(new java.awt.Color(165, 198, 255));
        txtAcadaKg.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        txtAcadaKg.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                txtAcadaKgKeyTyped(evt);
            }
        });
        jPanel4.add(txtAcadaKg, new org.netbeans.lib.awtextra.AbsoluteConstraints(210, 90, 100, 30));

        txtAcadaValor.setBackground(new java.awt.Color(165, 198, 255));
        txtAcadaValor.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        txtAcadaValor.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtAcadaValorActionPerformed(evt);
            }
        });
        txtAcadaValor.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                txtAcadaValorKeyTyped(evt);
            }
        });
        jPanel4.add(txtAcadaValor, new org.netbeans.lib.awtextra.AbsoluteConstraints(310, 90, 100, 30));

        jLabel25.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        jLabel25.setText("Valor a cada (KG)");
        jPanel4.add(jLabel25, new org.netbeans.lib.awtextra.AbsoluteConstraints(310, 70, 120, 20));

        jLabel35.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        jLabel35.setText("A cada (M3)");
        jPanel4.add(jLabel35, new org.netbeans.lib.awtextra.AbsoluteConstraints(450, 10, 90, 20));

        txtAcadaM3.setBackground(new java.awt.Color(165, 198, 255));
        txtAcadaM3.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        txtAcadaM3.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                txtAcadaM3KeyTyped(evt);
            }
        });
        jPanel4.add(txtAcadaM3, new org.netbeans.lib.awtextra.AbsoluteConstraints(450, 30, 100, 30));

        txtValorAcadaM3.setBackground(new java.awt.Color(165, 198, 255));
        txtValorAcadaM3.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        txtValorAcadaM3.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                txtValorAcadaM3KeyTyped(evt);
            }
        });
        jPanel4.add(txtValorAcadaM3, new org.netbeans.lib.awtextra.AbsoluteConstraints(550, 30, 100, 30));

        jLabel33.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        jLabel33.setText("Valor a cada (M3)");
        jPanel4.add(jLabel33, new org.netbeans.lib.awtextra.AbsoluteConstraints(550, 10, 110, 20));

        jLabel39.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        jLabel39.setText("A cada (KG)");
        jPanel4.add(jLabel39, new org.netbeans.lib.awtextra.AbsoluteConstraints(450, 70, 90, 20));

        txtAcadaKgNF.setBackground(new java.awt.Color(165, 198, 255));
        txtAcadaKgNF.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        txtAcadaKgNF.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                txtAcadaKgNFKeyTyped(evt);
            }
        });
        jPanel4.add(txtAcadaKgNF, new org.netbeans.lib.awtextra.AbsoluteConstraints(450, 90, 100, 30));

        txtPorcentagemNF.setBackground(new java.awt.Color(165, 198, 255));
        txtPorcentagemNF.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        txtPorcentagemNF.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                txtPorcentagemNFKeyTyped(evt);
            }
        });
        jPanel4.add(txtPorcentagemNF, new org.netbeans.lib.awtextra.AbsoluteConstraints(550, 90, 100, 30));

        jLabel45.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        jLabel45.setText("% do total NF");
        jPanel4.add(jLabel45, new org.netbeans.lib.awtextra.AbsoluteConstraints(550, 70, 110, 20));

        getContentPane().add(jPanel4);
        jPanel4.setBounds(10, 420, 1080, 180);

        setSize(new java.awt.Dimension(1115, 645));
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void txtAcadaValorActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtAcadaValorActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtAcadaValorActionPerformed

    private void btnExcluirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnExcluirActionPerformed
        this.novo = false;
        this.modificar = false;
        this.excluir = true;
        btnConsultar.setEnabled(false);
        btnNovo.setEnabled(false);
        btnModificar.setEnabled(false);
        btnExcluir.setEnabled(false);
        btnConfirmar.setEnabled(true);
        btnCancelar.setEnabled(true);

        txtCodTransportadora.setEnabled(false);
        txtCodCidade.setEnabled(false);
        cxComboTransportadora.setEnabled(false);
        cxComboUf.setEnabled(false);
        cxComboCidade.setEnabled(false);

        tbTabelaParametroFrete.setEnabled(false);
        tbMinMax.setEnabled(false);
        checkCidade.setEnabled(false);
        checkRegiao.setEnabled(false);

        txtAcadaKg.setEnabled(false);
        txtAcadaValor.setEnabled(false);
        txtAcimaKg.setEnabled(false);
        txtAcimaValor.setEnabled(false);
        txtAcadaM3.setEnabled(false);
        txtValorAcadaM3.setEnabled(false);
        txtAcadaKgNF.setEnabled(false);
        txtPorcentagemNF.setEnabled(false);
        txtFixo1.setEnabled(false);
        txtFixo2.setEnabled(false);
        txtFixo3.setEnabled(false);
        txtSuframa.setEnabled(false);
        txtMin.setEnabled(false);
        txtMax.setEnabled(false);
        txtValor.setEnabled(false);
        tbMinMax.setEnabled(false);
    }//GEN-LAST:event_btnExcluirActionPerformed

    private void btnModificarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnModificarActionPerformed
        this.novo = false;
        this.modificar = true;
        this.excluir = false;
        btnConsultar.setEnabled(false);
        btnNovo.setEnabled(false);
        btnModificar.setEnabled(false);
        btnExcluir.setEnabled(false);
        btnConfirmar.setEnabled(true);
        btnCancelar.setEnabled(true);

        txtCodTransportadora.setEnabled(true);
        txtCodCidade.setEnabled(true);
        cxComboTransportadora.setEnabled(true);
        cxComboUf.setEnabled(false);
        cxComboCidade.setEnabled(true);

        tbTabelaParametroFrete.setEnabled(false);
        tbMinMax.setEnabled(true);
        checkCidade.setEnabled(true);
        checkRegiao.setEnabled(true);

        txtAcadaKg.setEnabled(true);
        txtAcadaValor.setEnabled(true);
        txtAcimaKg.setEnabled(true);
        txtAcimaValor.setEnabled(true);
        txtAcadaM3.setEnabled(true);
        txtValorAcadaM3.setEnabled(true);
        txtAcadaKgNF.setEnabled(true);
        txtPorcentagemNF.setEnabled(true);
        txtFixo1.setEnabled(true);
        txtFixo2.setEnabled(true);
        txtFixo3.setEnabled(true);
        txtSuframa.setEnabled(true);
        txtMin.setEnabled(true);
        txtMax.setEnabled(true);
        txtValor.setEnabled(true);
        tbMinMax.setEnabled(true);
    }//GEN-LAST:event_btnModificarActionPerformed

    private void btnNovoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnNovoActionPerformed
        this.novo = true;
        this.modificar = false;
        this.excluir = false;
        txtIdRegiaoCidade.setText("");

        txtBuscaId.setEnabled(false);
        txtBuscaTransportadora.setEnabled(false);
        txtBuscaRegiao.setEnabled(false);
        txtBuscaIdCid.setEnabled(false);
        txtBuscaCidade.setEnabled(false);

        btnConsultar.setEnabled(false);
        btnNovo.setEnabled(false);
        btnModificar.setEnabled(false);
        btnExcluir.setEnabled(false);
        btnConfirmar.setEnabled(true);
        btnCancelar.setEnabled(true);

        txtCodTransportadora.setEnabled(true);
        txtCodCidade.setEnabled(true);
        cxComboTransportadora.setEnabled(true);
        cxComboUf.setEnabled(true);
        cxComboCidade.setEnabled(true);

        tbTabelaParametroFrete.setEnabled(false);
        tbMinMax.setEnabled(true);
        checkCidade.setEnabled(true);
        checkRegiao.setEnabled(true);

        txtAcadaKg.setEnabled(true);
        txtAcadaValor.setEnabled(true);
        txtAcimaKg.setEnabled(true);
        txtAcimaValor.setEnabled(true);
        txtAcadaM3.setEnabled(true);
        txtValorAcadaM3.setEnabled(true);
        txtAcadaKgNF.setEnabled(true);
        txtPorcentagemNF.setEnabled(true);
        txtFixo1.setEnabled(true);
        txtFixo2.setEnabled(true);
        txtFixo3.setEnabled(true);
        txtSuframa.setEnabled(true);
        txtMin.setEnabled(true);
        txtMax.setEnabled(true);
        txtValor.setEnabled(true);
        tbMinMax.setEnabled(true);
    }//GEN-LAST:event_btnNovoActionPerformed

    private void btnConsultarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnConsultarActionPerformed
        atualizaTabela();
        txtBuscaId.setEnabled(false);
        txtBuscaTransportadora.setEnabled(false);
        txtBuscaRegiao.setEnabled(false);
        txtBuscaIdCid.setEnabled(false);
        txtBuscaCidade.setEnabled(false);

        btnConsultar.setEnabled(false);
        btnNovo.setEnabled(false);
        btnModificar.setEnabled(true);
        btnExcluir.setEnabled(true);
        btnConfirmar.setEnabled(false);
        btnCancelar.setEnabled(true);

        txtCodTransportadora.setEnabled(false);
        txtCodCidade.setEnabled(false);
        cxComboTransportadora.setEnabled(false);
        cxComboUf.setEnabled(false);
        cxComboCidade.setEnabled(false);

        tbTabelaParametroFrete.setEnabled(true);
        tbMinMax.setEnabled(true);
        checkCidade.setEnabled(false);
        checkRegiao.setEnabled(false);

        txtAcadaKg.setEnabled(false);
        txtAcadaValor.setEnabled(false);
        txtAcimaKg.setEnabled(false);
        txtAcimaValor.setEnabled(false);
        txtAcadaM3.setEnabled(false);
        txtValorAcadaM3.setEnabled(false);
        txtAcadaKgNF.setEnabled(false);
        txtPorcentagemNF.setEnabled(false);
        txtFixo1.setEnabled(false);
        txtFixo2.setEnabled(false);
        txtFixo3.setEnabled(false);
        txtSuframa.setEnabled(false);
        txtMin.setEnabled(false);
        txtMax.setEnabled(false);
        txtValor.setEnabled(false);
        tbMinMax.setEnabled(false);
    }//GEN-LAST:event_btnConsultarActionPerformed

    public void atualizaTabela() {

        DefaultTableModel model = (DefaultTableModel) tbTabelaParametroFrete.getModel();
        while (model.getRowCount() > 0) {
            model.removeRow(0);
        }

        ParametrosFreteDAO dao = new ParametrosFreteDAO();
        List<ParametroFreteDTO> list = new LinkedList<ParametroFreteDTO>();
        list = dao.Busca(txtBuscaRegiao.getText(), txtBuscaCidade.getText(), txtBuscaId.getText(), txtBuscaTransportadora.getText(), txtBuscaIdCid.getText());
        for (int i = 0; i < list.size(); i++) {
            model.addRow(new Object[]{
                list.get(i).getId_parametro(),
                list.get(i).getCod_transpor().trim(),
                list.get(i).getDen_transpor().trim(),
                list.get(i).getCod_cidade().trim(),
                list.get(i).getDen_cidade().trim()
            });
        }
    }

    private void cxComboCidadeItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_cxComboCidadeItemStateChanged
        atualizarCodCidade();
    }//GEN-LAST:event_cxComboCidadeItemStateChanged

    private void cxComboTransportadoraItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_cxComboTransportadoraItemStateChanged
        atualizarCodTransportadora();
    }//GEN-LAST:event_cxComboTransportadoraItemStateChanged

    private void cxComboTransportadoraActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cxComboTransportadoraActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cxComboTransportadoraActionPerformed

    private void txtCodTransportadoraActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtCodTransportadoraActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtCodTransportadoraActionPerformed

    private void txtIdRegiaoCidadeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtIdRegiaoCidadeActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtIdRegiaoCidadeActionPerformed

    private void btnExcluirMaxMinActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnExcluirMaxMinActionPerformed
        if (tbMinMax.getSelectedRow() == -1) {
            //JOptionPane.showMessageDialog(this, "Selecione Uma Linha da Tabela");  
        } else {
            DefaultTableModel modelMinMax = (DefaultTableModel) tbMinMax.getModel();
            modelMinMax.removeRow(this.tbMinMax.getSelectedRow());
        }
    }//GEN-LAST:event_btnExcluirMaxMinActionPerformed

    private void btnModificarMaxMinActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnModificarMaxMinActionPerformed
        if (tbMinMax.getSelectedRow() == -1) {
            //JOptionPane.showMessageDialog(this, "Selecione Uma Linha da Tabela");  
        } else {
            DefaultTableModel modelMinMax = (DefaultTableModel) tbMinMax.getModel();
            modelMinMax.setValueAt(txtMin.getText().replace(",", "."), this.tbMinMax.getSelectedRow(), 0);
            modelMinMax.setValueAt(txtMax.getText().replace(",", "."), this.tbMinMax.getSelectedRow(), 1);
            modelMinMax.setValueAt(txtValor.getText().replace(",", "."), this.tbMinMax.getSelectedRow(), 2);
        }
    }//GEN-LAST:event_btnModificarMaxMinActionPerformed

    private void btnNovoMaxMinActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnNovoMaxMinActionPerformed
        if (txtMin.getText().equals("") || txtMax.getText().equals("") || txtValor.getText().equals("")) {
        } else {
            DefaultTableModel modelMinMax = (DefaultTableModel) tbMinMax.getModel();
            modelMinMax.addRow(new Object[]{txtMin.getText().replace(",", "."), txtMax.getText().replace(",", "."), txtValor.getText().replace(",", ".")});
            txtMin.setText("");
            txtMax.setText("");
            txtValor.setText("");
        }
    }//GEN-LAST:event_btnNovoMaxMinActionPerformed

    private void cxComboUfItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_cxComboUfItemStateChanged
        atualizaComboCidade();
    }//GEN-LAST:event_cxComboUfItemStateChanged
    public void atualizaComboCidade() {
        try {
            cxComboCidade.removeAllItems();
            ParametrosFreteDAO dao = new ParametrosFreteDAO();
            List<String> list = new LinkedList<String>();
            list = dao.BuscaCidade(cxComboUf.getSelectedItem().toString());
            for (int i = 0; i < list.size(); i++) {
                cxComboCidade.addItem(list.get(i).trim());
            }
            atualizarCodCidade();

        } catch (Exception e) {
        }
    }

    public void atualizaComboRegiao() {
        try {
            cxComboCidade.removeAllItems();
            ParametrosFreteDAO dao = new ParametrosFreteDAO();
            List<String> list = new LinkedList<String>();
            list = dao.BuscaRegiao();
            for (int i = 0; i < list.size(); i++) {
                cxComboCidade.addItem(list.get(i).trim());
            }
            atualizarCodCidade();
        } catch (Exception e) {
        }
    }

    public void atualizarCodCidade() {
        try {
            ParametrosFreteDAO dao = new ParametrosFreteDAO();
            txtCodCidade.setText("");
            if (checkCidade.isSelected()) {
                txtCodCidade.setText(dao.BuscaCodCidade(cxComboCidade.getSelectedItem().toString().trim(), cxComboUf.getSelectedItem().toString().trim()));
            }

            if (checkRegiao.isSelected()) {
                txtCodCidade.setText(dao.BuscaCodRegiao(cxComboCidade.getSelectedItem().toString().trim()));
            }
        } catch (Exception e) {
        }
    }

    private void checkRegiaoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_checkRegiaoActionPerformed

        if (checkRegiao.isSelected()) {
            checkRegiao.setSelected(true);
            checkCidade.setSelected(false);
            textoCidReg.setText("Regiao");
            cxComboUf.setSelectedItem(".");
            cxComboUf.setEnabled(false);
            atualizaComboRegiao();
        } else {
            checkRegiao.setSelected(false);
            checkCidade.setSelected(true);
            textoCidReg.setText("Cidade");
            cxComboUf.setSelectedItem("SP");
            cxComboUf.setEnabled(true);
            atualizaComboCidade();
        }
    }//GEN-LAST:event_checkRegiaoActionPerformed

    private void checkCidadeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_checkCidadeActionPerformed
        if (checkCidade.isSelected()) {
            checkCidade.setSelected(true);
            checkRegiao.setSelected(false);
            textoCidReg.setText("Cidade");
            cxComboUf.setSelectedItem("SP");
            cxComboUf.setEnabled(true);
            atualizaComboCidade();
        } else {
            checkCidade.setSelected(false);
            checkRegiao.setSelected(true);
            textoCidReg.setText("Regiao");
            cxComboUf.setSelectedItem(".");
            cxComboUf.setEnabled(false);
            atualizaComboRegiao();
        }
    }//GEN-LAST:event_checkCidadeActionPerformed

    private void formWindowOpened(java.awt.event.WindowEvent evt) {//GEN-FIRST:event_formWindowOpened
        atualizarComboTransportadora();
        atualizaComboCidade();

    }//GEN-LAST:event_formWindowOpened
    public void atualizarComboTransportadora() {
        try {
            cxComboTransportadora.removeAllItems();
            ParametrosFreteDAO dao = new ParametrosFreteDAO();
            List<String> list = new LinkedList<String>();
            list = dao.BuscaTransportadora();
            for (int i = 0; i < list.size(); i++) {
                cxComboTransportadora.addItem(list.get(i).trim());
            }
            atualizarCodTransportadora();

        } catch (Exception e) {
        }
    }

    public void atualizarCodTransportadora() {
        try {
            ParametrosFreteDAO dao = new ParametrosFreteDAO();
            txtCodTransportadora.setText("");
            txtCodTransportadora.setText(dao.BuscaCodTransportadora(cxComboTransportadora.getSelectedItem().toString().trim()));
        } catch (Exception e) {
        }
    }
    private void tbTabelaParametroFreteMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tbTabelaParametroFreteMouseClicked
        DefaultTableModel model = (DefaultTableModel) this.tbTabelaParametroFrete.getModel();
        txtIdRegiaoCidade.setText(model.getValueAt(this.tbTabelaParametroFrete.getSelectedRow(), 0).toString());
        txtCodTransportadora.setText(model.getValueAt(this.tbTabelaParametroFrete.getSelectedRow(), 1).toString());
        if (model.getValueAt(this.tbTabelaParametroFrete.getSelectedRow(), 3).toString().length() == 5) {
            checkCidade.setSelected(true);
            checkRegiao.setSelected(false);
            textoCidReg.setText("Cidade");
            atualizaComboCidade();
            cxComboUf.setSelectedItem(model.getValueAt(this.tbTabelaParametroFrete.getSelectedRow(), 3).toString().substring(0, 2));
        } else {
            checkCidade.setSelected(false);
            checkRegiao.setSelected(true);
            textoCidReg.setText("Regiao");
            cxComboUf.setSelectedItem(".");
            atualizaComboRegiao();
        }
        txtCodCidade.setText(model.getValueAt(this.tbTabelaParametroFrete.getSelectedRow(), 3).toString());
        cxComboTransportadora.setSelectedItem(model.getValueAt(this.tbTabelaParametroFrete.getSelectedRow(), 2).toString());
        cxComboCidade.setSelectedItem(model.getValueAt(this.tbTabelaParametroFrete.getSelectedRow(), 4).toString());
        ParametrosFreteDAO dao = new ParametrosFreteDAO();
        List<ParametroFreteDTO> list = new LinkedList<ParametroFreteDTO>();
        list = dao.concultaParametroCX(model.getValueAt(this.tbTabelaParametroFrete.getSelectedRow(), 0).toString());
        txtFixo1.setText(list.get(0).getFixo_1().toString());
        txtFixo2.setText(list.get(0).getFixo_2().toString());
        txtFixo3.setText(list.get(0).getFixo_3().toString());
        txtAcadaKg.setText(list.get(0).getAcada_kg().toString());
        txtAcadaValor.setText(list.get(0).getAcada_valor().toString());
        txtAcimaKg.setText(list.get(0).getAcima_kg().toString());
        txtAcimaValor.setText(list.get(0).getAcima_valor().toString());
        txtSuframa.setText(list.get(0).getSuframa().toString());
        txtAcadaM3.setText(list.get(0).getAcada_m3().toString());
        txtValorAcadaM3.setText(list.get(0).getValor_acada_m3().toString());
        txtAcadaKgNF.setText(list.get(0).getAcada_kg_porc().toString());
        txtPorcentagemNF.setText(list.get(0).getPorc_total_nf().toString());

        DefaultTableModel modelMinMax = (DefaultTableModel) tbMinMax.getModel();
        while (modelMinMax.getRowCount() > 0) {
            modelMinMax.removeRow(0);
        }

        List<ParametroFreteMinMaxDTO> listMinMax = new LinkedList<ParametroFreteMinMaxDTO>();
        listMinMax = dao.BuscaMinMax(model.getValueAt(this.tbTabelaParametroFrete.getSelectedRow(), 0).toString());
        for (int i = 0; i < listMinMax.size(); i++) {
            modelMinMax.addRow(new Object[]{
                listMinMax.get(i).getMinima(),
                listMinMax.get(i).getMaxima(),
                listMinMax.get(i).getValor()
            });
        }
    }//GEN-LAST:event_tbTabelaParametroFreteMouseClicked

    private void tbTabelaParametroFreteMouseDragged(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tbTabelaParametroFreteMouseDragged
        DefaultTableModel model = (DefaultTableModel) this.tbTabelaParametroFrete.getModel();
        txtIdRegiaoCidade.setText(model.getValueAt(this.tbTabelaParametroFrete.getSelectedRow(), 0).toString());
        txtCodTransportadora.setText(model.getValueAt(this.tbTabelaParametroFrete.getSelectedRow(), 1).toString());
        if (model.getValueAt(this.tbTabelaParametroFrete.getSelectedRow(), 3).toString().length() == 5) {
            checkCidade.setSelected(true);
            checkRegiao.setSelected(false);
            textoCidReg.setText("Cidade");
            atualizaComboCidade();
            cxComboUf.setSelectedItem(model.getValueAt(this.tbTabelaParametroFrete.getSelectedRow(), 3).toString().substring(0, 2));
        } else {
            checkCidade.setSelected(false);
            checkRegiao.setSelected(true);
            textoCidReg.setText("Regiao");
            atualizaComboRegiao();
            cxComboUf.setSelectedItem(".");
        }
        txtCodCidade.setText(model.getValueAt(this.tbTabelaParametroFrete.getSelectedRow(), 3).toString());
        cxComboTransportadora.setSelectedItem(model.getValueAt(this.tbTabelaParametroFrete.getSelectedRow(), 2).toString());
        cxComboCidade.setSelectedItem(model.getValueAt(this.tbTabelaParametroFrete.getSelectedRow(), 4).toString());
        ParametrosFreteDAO dao = new ParametrosFreteDAO();
        List<ParametroFreteDTO> list = new LinkedList<ParametroFreteDTO>();
        list = dao.concultaParametroCX(model.getValueAt(this.tbTabelaParametroFrete.getSelectedRow(), 0).toString());
        txtFixo1.setText(list.get(0).getFixo_1().toString());
        txtFixo2.setText(list.get(0).getFixo_2().toString());
        txtFixo3.setText(list.get(0).getFixo_3().toString());
        txtAcadaKg.setText(list.get(0).getAcada_kg().toString());
        txtAcadaValor.setText(list.get(0).getAcada_valor().toString());
        txtAcimaKg.setText(list.get(0).getAcima_kg().toString());
        txtAcimaValor.setText(list.get(0).getAcima_valor().toString());
        txtSuframa.setText(list.get(0).getSuframa().toString());
        txtAcadaM3.setText(list.get(0).getAcada_m3().toString());
        txtValorAcadaM3.setText(list.get(0).getValor_acada_m3().toString());
        txtAcadaKgNF.setText(list.get(0).getAcada_kg_porc().toString());
        txtPorcentagemNF.setText(list.get(0).getPorc_total_nf().toString());

        DefaultTableModel modelMinMax = (DefaultTableModel) tbMinMax.getModel();
        while (modelMinMax.getRowCount() > 0) {
            modelMinMax.removeRow(0);
        }
        List<ParametroFreteMinMaxDTO> listMinMax = new LinkedList<ParametroFreteMinMaxDTO>();
        listMinMax = dao.BuscaMinMax(model.getValueAt(this.tbTabelaParametroFrete.getSelectedRow(), 0).toString());
        for (int i = 0; i < listMinMax.size(); i++) {
            modelMinMax.addRow(new Object[]{
                listMinMax.get(i).getMinima(),
                listMinMax.get(i).getMaxima(),
                listMinMax.get(i).getValor()
            });
        }
    }//GEN-LAST:event_tbTabelaParametroFreteMouseDragged

    private void txtMinKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtMinKeyTyped
        char c = evt.getKeyChar();
        if (Character.isLetter(c) && !evt.isAltDown()) {
            evt.consume();
        }

    }//GEN-LAST:event_txtMinKeyTyped

    private void txtMaxKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtMaxKeyTyped
        char c = evt.getKeyChar();
        //APENAS NUMEROS
        //if(!Character.isDigit(c)){
        //    evt.consume();
        //}
        //APENAS NUMEROS E PONTO
        if (Character.isLetter(c) && !evt.isAltDown()) {
            evt.consume();
        }
    }//GEN-LAST:event_txtMaxKeyTyped

    private void txtValorKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtValorKeyTyped
        char c = evt.getKeyChar();
        //APENAS NUMEROS
        //if(!Character.isDigit(c)){
        //    evt.consume();
        //}
        //APENAS NUMEROS E PONTO
        if (Character.isLetter(c) && !evt.isAltDown()) {
            evt.consume();
        }
    }//GEN-LAST:event_txtValorKeyTyped

    private void btnConfirmarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnConfirmarActionPerformed
        if (this.novo == true) {
            if (cxComboTransportadora.getSelectedItem().toString().equals("") || cxComboCidade.getSelectedItem().toString().equals("")) {
                JOptionPane.showMessageDialog(this, "Selecione Uma Regiao e Uma Cidade");
            } else {
                ParametrosFreteDAO dao = new ParametrosFreteDAO();
                int id_parametro = 0;
                try {
                    if (dao.ExisteCadastroNaTabela()) {
                        id_parametro = dao.NovoID();
                    } else {
                        id_parametro = 1;
                    }

                    if (dao.ExisteEsteCadastroNaTabela(txtCodTransportadora.getText(), txtCodCidade.getText())) {
                        JOptionPane.showMessageDialog(this, "Ja Existe essa configuraçao.");
                    } else {
                        String codEmpresa = (new sysVariaveis()).getCodEmpresa();
                        BigDecimal Bigfixo1 = new BigDecimal("0");
                        BigDecimal Bigfixo2 = new BigDecimal("0");
                        BigDecimal Bigfixo3 = new BigDecimal("0");
                        BigDecimal BigAcadaKg = new BigDecimal("0");
                        BigDecimal BigAcadaValor = new BigDecimal("0");
                        BigDecimal BigAcimaKg = new BigDecimal("0");
                        BigDecimal BigAcimaValor = new BigDecimal("0");
                        BigDecimal BigSuframa = new BigDecimal("0");

                        BigDecimal BigAcada3M = new BigDecimal("0");
                        BigDecimal BigValorAcada3M = new BigDecimal("0");
                        BigDecimal BigAcadaKgNf = new BigDecimal("0");
                        BigDecimal BigPorcNf = new BigDecimal("0");
                        if (!txtFixo1.getText().equals("")) {
                            Bigfixo1 = new BigDecimal(txtFixo1.getText().replace(",", "."));
                        }
                        if (!txtFixo2.getText().equals("")) {
                            Bigfixo2 = new BigDecimal(txtFixo2.getText().replace(",", "."));
                        }
                        if (!txtFixo3.getText().equals("")) {
                            Bigfixo3 = new BigDecimal(txtFixo3.getText().replace(",", "."));
                        }
                        if (!txtAcadaKg.getText().equals("")) {
                            BigAcadaKg = new BigDecimal(txtAcadaKg.getText().replace(",", "."));
                        }
                        if (!txtAcadaValor.getText().equals("")) {
                            BigAcadaValor = new BigDecimal(txtAcadaValor.getText().replace(",", "."));
                        }
                        if (!txtAcimaKg.getText().equals("")) {
                            BigAcimaKg = new BigDecimal(txtAcimaKg.getText().replace(",", "."));
                        }
                        if (!txtAcimaValor.getText().equals("")) {
                            BigAcimaValor = new BigDecimal(txtAcimaValor.getText().replace(",", "."));
                        }
                        if (!txtSuframa.getText().equals("")) {
                            BigSuframa = new BigDecimal(txtSuframa.getText().replace(",", "."));
                        }

                        if (!txtAcadaM3.getText().equals("")) {
                            BigAcada3M = new BigDecimal(txtAcadaM3.getText().replace(",", "."));
                        }
                        if (!txtValorAcadaM3.getText().equals("")) {
                            BigValorAcada3M = new BigDecimal(txtValorAcadaM3.getText().replace(",", "."));
                        }
                        if (!txtAcadaKgNF.getText().equals("")) {
                            BigAcadaKgNf = new BigDecimal(txtAcadaKgNF.getText().replace(",", "."));
                        }
                        if (!txtPorcentagemNF.getText().equals("")) {
                            BigPorcNf = new BigDecimal(txtPorcentagemNF.getText().replace(",", "."));
                        }

                        String cid_reg = "";
                        if (textoCidReg.getText().equals("Cidade")) {
                            cid_reg = "C";
                        }
                        if (textoCidReg.getText().equals("Regiao")) {
                            cid_reg = "R";
                        }

                        dao.InsertParametrosFrete(id_parametro, codEmpresa, txtCodTransportadora.getText(), cxComboTransportadora.getSelectedItem().toString(), txtCodCidade.getText(), cxComboCidade.getSelectedItem().toString(), Bigfixo1, Bigfixo2, Bigfixo3, BigAcadaKg, BigAcadaValor, BigAcimaKg, BigAcimaValor, BigSuframa, cid_reg, BigAcada3M, BigValorAcada3M, BigAcadaKgNf, BigPorcNf);
                        //DELETA E INSERI TODOS
                        DefaultTableModel model = (DefaultTableModel) this.tbMinMax.getModel();
                        for (int i = 0; i < tbMinMax.getRowCount(); i++) {
                            BigDecimal Bigminimo = new BigDecimal("0");
                            BigDecimal Bigmaximo = new BigDecimal("0");
                            BigDecimal Bigvalor = new BigDecimal("0");
                            if (!model.getValueAt(i, 0).toString().equals("")) {
                                Bigminimo = new BigDecimal(model.getValueAt(i, 0).toString().replace(",", "."));
                            }
                            if (!model.getValueAt(i, 1).toString().equals("")) {
                                Bigmaximo = new BigDecimal(model.getValueAt(i, 1).toString().replace(",", "."));
                            }
                            if (!model.getValueAt(i, 2).toString().equals("")) {
                                Bigvalor = new BigDecimal(model.getValueAt(i, 2).toString().replace(",", "."));
                            }
                            dao.InsertParametrosFreteMinMax(id_parametro, Bigminimo, Bigmaximo, Bigvalor);
                        }
                        txtMin.setText("");
                        txtMax.setText("");
                        txtValor.setText("");
                        //DELETA E INSERI TODOS

                        JOptionPane.showMessageDialog(this, "Item Gravado.");
                    }
                } catch (IOException ex) {
                    System.out.println(ex);
                }
            }
        }
        if (this.modificar == true) {
            ParametrosFreteDAO dao = new ParametrosFreteDAO();
            DefaultTableModel model = (DefaultTableModel) tbTabelaParametroFrete.getModel();
            try {
                if (tbTabelaParametroFrete.getSelectedRow() == -1) {
                    JOptionPane.showMessageDialog(this, "Selecione Um Item Para Atualizar.");
                } else {
                    if (txtCodTransportadora.getText().equals("") || txtCodCidade.getText().equals("")) {
                        JOptionPane.showMessageDialog(this, "Selecione Uma Regiao e uma Cidade para Atualizar.");
                    } else {

                        String codEmpresa = (new sysVariaveis()).getCodEmpresa();
                        BigDecimal Bigfixo1 = new BigDecimal("0");
                        BigDecimal Bigfixo2 = new BigDecimal("0");
                        BigDecimal Bigfixo3 = new BigDecimal("0");
                        BigDecimal BigAcadaKg = new BigDecimal("0");
                        BigDecimal BigAcadaValor = new BigDecimal("0");
                        BigDecimal BigAcimaKg = new BigDecimal("0");
                        BigDecimal BigAcimaValor = new BigDecimal("0");
                        BigDecimal BigSuframa = new BigDecimal("0");

                        BigDecimal BigAcada3M = new BigDecimal("0");
                        BigDecimal BigValorAcada3M = new BigDecimal("0");
                        BigDecimal BigAcadaKgNf = new BigDecimal("0");
                        BigDecimal BigPorcNf = new BigDecimal("0");
                        if (!txtFixo1.getText().equals("")) {
                            Bigfixo1 = new BigDecimal(txtFixo1.getText().replace(",", "."));
                        }
                        if (!txtFixo2.getText().equals("")) {
                            Bigfixo2 = new BigDecimal(txtFixo2.getText().replace(",", "."));
                        }
                        if (!txtFixo3.getText().equals("")) {
                            Bigfixo3 = new BigDecimal(txtFixo3.getText().replace(",", "."));
                        }
                        if (!txtAcadaKg.getText().equals("")) {
                            BigAcadaKg = new BigDecimal(txtAcadaKg.getText().replace(",", "."));
                        }
                        if (!txtAcadaValor.getText().equals("")) {
                            BigAcadaValor = new BigDecimal(txtAcadaValor.getText().replace(",", "."));
                        }
                        if (!txtAcimaKg.getText().equals("")) {
                            BigAcimaKg = new BigDecimal(txtAcimaKg.getText().replace(",", "."));
                        }
                        if (!txtAcimaValor.getText().equals("")) {
                            BigAcimaValor = new BigDecimal(txtAcimaValor.getText().replace(",", "."));
                        }
                        if (!txtSuframa.getText().equals("")) {
                            BigSuframa = new BigDecimal(txtSuframa.getText().replace(",", "."));
                        }
                        if (!txtAcadaM3.getText().equals("")) {
                            BigAcada3M = new BigDecimal(txtAcadaM3.getText().replace(",", "."));
                        }
                        if (!txtValorAcadaM3.getText().equals("")) {
                            BigValorAcada3M = new BigDecimal(txtValorAcadaM3.getText().replace(",", "."));
                        }
                        if (!txtAcadaKgNF.getText().equals("")) {
                            BigAcadaKgNf = new BigDecimal(txtAcadaKgNF.getText().replace(",", "."));
                        }
                        if (!txtPorcentagemNF.getText().equals("")) {
                            BigPorcNf = new BigDecimal(txtPorcentagemNF.getText().replace(",", "."));
                        }

                        String cid_reg = "";
                        if (textoCidReg.getText().equals("Cidade")) {
                            cid_reg = "C";
                        }
                        if (textoCidReg.getText().equals("Regiao")) {
                            cid_reg = "R";
                        }
                        dao.UpdadeParametroFrete(model.getValueAt(tbTabelaParametroFrete.getSelectedRow(), 0).toString(), txtCodTransportadora.getText(), cxComboTransportadora.getSelectedItem().toString(), txtCodCidade.getText(), cxComboCidade.getSelectedItem().toString(), Bigfixo1, Bigfixo2, Bigfixo3, BigAcadaKg, BigAcadaValor, BigAcimaKg, BigAcimaValor, BigSuframa, cid_reg, BigAcada3M, BigValorAcada3M, BigAcadaKgNf, BigPorcNf);
                        txtFixo1.setText("");
                        txtFixo2.setText("");
                        txtFixo3.setText("");
                        txtAcadaKg.setText("");
                        txtAcadaValor.setText("");
                        txtAcimaKg.setText("");
                        txtAcimaValor.setText("");
                        txtAcadaM3.setText("");
                        txtValorAcadaM3.setText("");
                        txtAcadaKgNF.setText("");
                        txtPorcentagemNF.setText("");
                        txtSuframa.setText("");

                        //DELETA E INSERI TODOS
                        dao.DeleteParametroFreteMinMax(model.getValueAt(tbTabelaParametroFrete.getSelectedRow(), 0).toString());
                        DefaultTableModel modelx = (DefaultTableModel) this.tbMinMax.getModel();
                        for (int i = 0; i < tbMinMax.getRowCount(); i++) {
                            BigDecimal Bigminimo = new BigDecimal("0");
                            BigDecimal Bigmaximo = new BigDecimal("0");
                            BigDecimal Bigvalor = new BigDecimal("0");
                            if (!modelx.getValueAt(i, 0).toString().equals("")) {
                                Bigminimo = new BigDecimal(modelx.getValueAt(i, 0).toString().replace(",", "."));
                            }
                            if (!modelx.getValueAt(i, 1).toString().equals("")) {
                                Bigmaximo = new BigDecimal(modelx.getValueAt(i, 1).toString().replace(",", "."));
                            }
                            if (!modelx.getValueAt(i, 2).toString().equals("")) {
                                Bigvalor = new BigDecimal(modelx.getValueAt(i, 2).toString().replace(",", "."));
                            }
                            dao.InsertParametrosFreteMinMax(Integer.parseInt(model.getValueAt(tbTabelaParametroFrete.getSelectedRow(), 0).toString()), Bigminimo, Bigmaximo, Bigvalor);
                        }
                        DefaultTableModel modelMinMax = (DefaultTableModel) tbMinMax.getModel();
                        while (modelMinMax.getRowCount() > 0) {
                            modelMinMax.removeRow(0);
                        }
                        txtMin.setText("");
                        txtMax.setText("");
                        txtValor.setText("");
                        //DELETA E INSERI TODOS

                        txtIdRegiaoCidade.setText("");
                        JOptionPane.showMessageDialog(this, "Item Atualizado.");
                    }
                }
            } catch (IOException ex) {
            }
        }
        if (this.excluir == true) {
            ParametrosFreteDAO dao = new ParametrosFreteDAO();
            DefaultTableModel model = (DefaultTableModel) tbTabelaParametroFrete.getModel();
            try {
                if (tbTabelaParametroFrete.getSelectedRow() == -1) {
                    JOptionPane.showMessageDialog(this, "Selecione Uma Linha da Tabela");
                } else {
                    int input1 = JOptionPane.showConfirmDialog(null, "Deseja Excluir Esse Registro?");
                    if (input1 == 0) {
                        dao.DeleteParametroFrete(model.getValueAt(tbTabelaParametroFrete.getSelectedRow(), 0).toString());
                        dao.DeleteParametroFreteMinMax(model.getValueAt(tbTabelaParametroFrete.getSelectedRow(), 0).toString());
                        DefaultTableModel modelMinMax = (DefaultTableModel) tbMinMax.getModel();
                        while (modelMinMax.getRowCount() > 0) {
                            modelMinMax.removeRow(0);
                        }

                        txtIdRegiaoCidade.setText("");
                        txtMin.setText("");
                        txtMax.setText("");
                        txtValor.setText("");
                        JOptionPane.showMessageDialog(this, "Item Excluido.");
                    }
                }
            } catch (IOException ex) {
            }
        }

        txtBuscaId.setEnabled(true);
        txtBuscaTransportadora.setEnabled(true);
        txtBuscaRegiao.setEnabled(true);
        txtBuscaIdCid.setEnabled(true);
        txtBuscaCidade.setEnabled(true);

        btnConsultar.setEnabled(true);
        btnNovo.setEnabled(true);
        btnModificar.setEnabled(false);
        btnExcluir.setEnabled(false);
        btnConfirmar.setEnabled(false);
        btnCancelar.setEnabled(false);

        this.novo = false;
        this.modificar = false;
        this.excluir = false;

        LimparTabela();

        txtCodTransportadora.setEnabled(false);
        txtCodCidade.setEnabled(false);
        cxComboTransportadora.setEnabled(false);
        cxComboUf.setEnabled(false);
        cxComboCidade.setEnabled(false);

        tbTabelaParametroFrete.setEnabled(false);
        tbMinMax.setEnabled(false);
        checkCidade.setEnabled(false);
        checkRegiao.setEnabled(false);

        txtAcadaKg.setEnabled(false);
        txtAcadaValor.setEnabled(false);
        txtAcimaKg.setEnabled(false);
        txtAcimaValor.setEnabled(false);
        txtAcadaM3.setEnabled(false);
        txtValorAcadaM3.setEnabled(false);
        txtAcadaKgNF.setEnabled(false);
        txtPorcentagemNF.setEnabled(false);
        txtFixo1.setEnabled(false);
        txtFixo2.setEnabled(false);
        txtFixo3.setEnabled(false);
        txtSuframa.setEnabled(false);
        txtMin.setEnabled(false);
        txtMax.setEnabled(false);
        txtValor.setEnabled(false);
        tbMinMax.setEnabled(false);
        txtAcadaKg.setText("");
        txtAcadaValor.setText("");
        txtAcimaKg.setText("");
        txtAcimaValor.setText("");
        txtAcadaM3.setText("");
        txtValorAcadaM3.setText("");
        txtAcadaKgNF.setText("");
        txtPorcentagemNF.setText("");
        txtFixo1.setText("");
        txtFixo2.setText("");
        txtFixo3.setText("");
        txtSuframa.setText("");
        txtMin.setText("");
        txtMax.setText("");
        txtValor.setText("");
        DefaultTableModel model = (DefaultTableModel) tbMinMax.getModel();
        while (model.getRowCount() > 0) {
            model.removeRow(0);
        }

    }//GEN-LAST:event_btnConfirmarActionPerformed

    private void LimparTabela() {
        DefaultTableModel model = (DefaultTableModel) tbTabelaParametroFrete.getModel();
        while (model.getRowCount() > 0) {
            model.removeRow(0);
        }
    }

    private void btnCancelarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCancelarActionPerformed
        txtBuscaId.setEnabled(true);
        txtBuscaTransportadora.setEnabled(true);
        txtBuscaRegiao.setEnabled(true);
        txtBuscaIdCid.setEnabled(true);
        txtBuscaCidade.setEnabled(true);

        btnConsultar.setEnabled(true);
        btnNovo.setEnabled(true);
        btnModificar.setEnabled(false);
        btnExcluir.setEnabled(false);
        btnConfirmar.setEnabled(false);
        btnCancelar.setEnabled(false);
        this.novo = false;
        this.modificar = false;
        this.excluir = false;

        LimparTabela();

        txtCodTransportadora.setEnabled(false);
        txtCodCidade.setEnabled(false);
        cxComboTransportadora.setEnabled(false);
        cxComboUf.setEnabled(false);
        cxComboCidade.setEnabled(false);

        tbTabelaParametroFrete.setEnabled(false);
        tbMinMax.setEnabled(false);
        checkCidade.setEnabled(false);
        checkRegiao.setEnabled(false);

        txtAcadaKg.setEnabled(false);
        txtAcadaValor.setEnabled(false);
        txtAcimaKg.setEnabled(false);
        txtAcimaValor.setEnabled(false);
        txtAcadaM3.setEnabled(false);
        txtValorAcadaM3.setEnabled(false);
        txtAcadaKgNF.setEnabled(false);
        txtPorcentagemNF.setEnabled(false);
        txtFixo1.setEnabled(false);
        txtFixo2.setEnabled(false);
        txtFixo3.setEnabled(false);
        txtSuframa.setEnabled(false);
        txtMin.setEnabled(false);
        txtMax.setEnabled(false);
        txtValor.setEnabled(false);
        tbMinMax.setEnabled(false);
        txtAcadaKg.setText("");
        txtAcadaValor.setText("");
        txtAcimaKg.setText("");
        txtAcimaValor.setText("");
        txtAcadaM3.setText("");
        txtValorAcadaM3.setText("");
        txtAcadaKgNF.setText("");
        txtPorcentagemNF.setText("");

        txtFixo1.setText("");
        txtFixo2.setText("");
        txtFixo3.setText("");
        txtSuframa.setText("");
        txtMin.setText("");
        txtMax.setText("");
        txtValor.setText("");
        DefaultTableModel model = (DefaultTableModel) tbMinMax.getModel();
        while (model.getRowCount() > 0) {
            model.removeRow(0);
        }
    }//GEN-LAST:event_btnCancelarActionPerformed

    private void cxComboCidadeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cxComboCidadeActionPerformed
        atualizarCodCidade();
    }//GEN-LAST:event_cxComboCidadeActionPerformed

    private void tbTabelaParametroFreteMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tbTabelaParametroFreteMouseEntered
        // TODO add your handling code here:
    }//GEN-LAST:event_tbTabelaParametroFreteMouseEntered

    private void txtMinActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtMinActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtMinActionPerformed

    private void txtAcadaKgKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtAcadaKgKeyTyped
        char c = evt.getKeyChar();
        if (Character.isLetter(c) && !evt.isAltDown()) {
            evt.consume();
        }
    }//GEN-LAST:event_txtAcadaKgKeyTyped

    private void txtAcadaValorKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtAcadaValorKeyTyped
        char c = evt.getKeyChar();
        if (Character.isLetter(c) && !evt.isAltDown()) {
            evt.consume();
        }
    }//GEN-LAST:event_txtAcadaValorKeyTyped

    private void txtAcimaKgKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtAcimaKgKeyTyped
        char c = evt.getKeyChar();
        if (Character.isLetter(c) && !evt.isAltDown()) {
            evt.consume();
        }
    }//GEN-LAST:event_txtAcimaKgKeyTyped

    private void txtAcimaValorKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtAcimaValorKeyTyped
        char c = evt.getKeyChar();
        if (Character.isLetter(c) && !evt.isAltDown()) {
            evt.consume();
        }
    }//GEN-LAST:event_txtAcimaValorKeyTyped

    private void txtFixo1KeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtFixo1KeyTyped
        char c = evt.getKeyChar();
        if (Character.isLetter(c) && !evt.isAltDown()) {
            evt.consume();
        }
    }//GEN-LAST:event_txtFixo1KeyTyped

    private void txtFixo2KeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtFixo2KeyTyped
        char c = evt.getKeyChar();
        if (Character.isLetter(c) && !evt.isAltDown()) {
            evt.consume();
        }
    }//GEN-LAST:event_txtFixo2KeyTyped

    private void txtFixo3KeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtFixo3KeyTyped
        char c = evt.getKeyChar();
        if (Character.isLetter(c) && !evt.isAltDown()) {
            evt.consume();
        }
    }//GEN-LAST:event_txtFixo3KeyTyped

    private void txtSuframaKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtSuframaKeyTyped
        char c = evt.getKeyChar();
        if (Character.isLetter(c) && !evt.isAltDown()) {
            evt.consume();
        }
    }//GEN-LAST:event_txtSuframaKeyTyped

    private void txtCodCidadeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtCodCidadeActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtCodCidadeActionPerformed

    private void txtValorAcadaM3KeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtValorAcadaM3KeyTyped
        char c = evt.getKeyChar();
        if (Character.isLetter(c) && !evt.isAltDown()) {
            evt.consume();
        }
    }//GEN-LAST:event_txtValorAcadaM3KeyTyped

    private void txtAcadaM3KeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtAcadaM3KeyTyped
        char c = evt.getKeyChar();
        if (Character.isLetter(c) && !evt.isAltDown()) {
            evt.consume();
        }
    }//GEN-LAST:event_txtAcadaM3KeyTyped

    private void txtAcadaKgNFKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtAcadaKgNFKeyTyped
        char c = evt.getKeyChar();
        if (Character.isLetter(c) && !evt.isAltDown()) {
            evt.consume();
        }
    }//GEN-LAST:event_txtAcadaKgNFKeyTyped

    private void txtPorcentagemNFKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtPorcentagemNFKeyTyped
        char c = evt.getKeyChar();
        if (Character.isLetter(c) && !evt.isAltDown()) {
            evt.consume();
        }
    }//GEN-LAST:event_txtPorcentagemNFKeyTyped

    private void tbMinMaxMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tbMinMaxMouseClicked

        if (tbMinMax.getSelectedRow() == - 1) {
            txtMin.setText("");
            txtMax.setText("");
            txtValor.setText("");
        } else {
            txtMin.setText(tbMinMax.getValueAt(tbMinMax.getSelectedRow(), 0).toString());
            txtMax.setText(tbMinMax.getValueAt(tbMinMax.getSelectedRow(), 1).toString());
            txtValor.setText(tbMinMax.getValueAt(tbMinMax.getSelectedRow(), 2).toString());
        }

    }//GEN-LAST:event_tbMinMaxMouseClicked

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
            java.util.logging.Logger.getLogger(SFRE003ParametrosFrete.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(SFRE003ParametrosFrete.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(SFRE003ParametrosFrete.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(SFRE003ParametrosFrete.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new SFRE003ParametrosFrete().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnCancelar;
    private javax.swing.JButton btnConfirmar;
    private javax.swing.JButton btnConsultar;
    private javax.swing.JButton btnExcluir;
    private javax.swing.JButton btnExcluirMaxMin;
    private javax.swing.JButton btnModificar;
    private javax.swing.JButton btnModificarMaxMin;
    private javax.swing.JButton btnNovo;
    private javax.swing.JButton btnNovoMaxMin;
    private javax.swing.JCheckBox checkCidade;
    private javax.swing.JCheckBox checkRegiao;
    private javax.swing.JComboBox<String> cxComboCidade;
    private javax.swing.JComboBox<String> cxComboTransportadora;
    private javax.swing.JComboBox<String> cxComboUf;
    private javax.swing.JLabel jLabel21;
    private javax.swing.JLabel jLabel22;
    private javax.swing.JLabel jLabel23;
    private javax.swing.JLabel jLabel24;
    private javax.swing.JLabel jLabel25;
    private javax.swing.JLabel jLabel26;
    private javax.swing.JLabel jLabel27;
    private javax.swing.JLabel jLabel28;
    private javax.swing.JLabel jLabel29;
    private javax.swing.JLabel jLabel30;
    private javax.swing.JLabel jLabel31;
    private javax.swing.JLabel jLabel32;
    private javax.swing.JLabel jLabel33;
    private javax.swing.JLabel jLabel34;
    private javax.swing.JLabel jLabel35;
    private javax.swing.JLabel jLabel36;
    private javax.swing.JLabel jLabel37;
    private javax.swing.JLabel jLabel38;
    private javax.swing.JLabel jLabel39;
    private javax.swing.JLabel jLabel40;
    private javax.swing.JLabel jLabel41;
    private javax.swing.JLabel jLabel42;
    private javax.swing.JLabel jLabel43;
    private javax.swing.JLabel jLabel44;
    private javax.swing.JLabel jLabel45;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane4;
    private javax.swing.JTable tbMinMax;
    private javax.swing.JTable tbTabelaParametroFrete;
    private javax.swing.JLabel textoCidReg;
    private javax.swing.JTextField txtAcadaKg;
    private javax.swing.JTextField txtAcadaKgNF;
    private javax.swing.JTextField txtAcadaM3;
    private javax.swing.JTextField txtAcadaValor;
    private javax.swing.JTextField txtAcimaKg;
    private javax.swing.JTextField txtAcimaValor;
    private javax.swing.JTextField txtBuscaCidade;
    private javax.swing.JTextField txtBuscaId;
    private javax.swing.JTextField txtBuscaIdCid;
    private javax.swing.JTextField txtBuscaRegiao;
    private javax.swing.JTextField txtBuscaTransportadora;
    private javax.swing.JTextField txtCodCidade;
    private javax.swing.JTextField txtCodTransportadora;
    private javax.swing.JTextField txtFixo1;
    private javax.swing.JTextField txtFixo2;
    private javax.swing.JTextField txtFixo3;
    private javax.swing.JTextField txtIdRegiaoCidade;
    private javax.swing.JTextField txtMax;
    private javax.swing.JTextField txtMin;
    private javax.swing.JTextField txtPorcentagemNF;
    private javax.swing.JTextField txtSuframa;
    private javax.swing.JTextField txtValor;
    private javax.swing.JTextField txtValorAcadaM3;
    // End of variables declaration//GEN-END:variables
}
