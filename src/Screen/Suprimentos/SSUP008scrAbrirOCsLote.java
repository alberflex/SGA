/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package Screen.Suprimentos;

import API.APICheckBoxTableHeader;
import br.com.alberflex.model.dao.AlbXmlOcDAO;
import br.com.alberflex.model.dao.CadCCDAO;
import br.com.alberflex.model.dao.CompradorDAO;
import br.com.alberflex.model.dao.EmpresaDAO;
import br.com.alberflex.model.dao.FeriadoSupDAO;
import br.com.alberflex.model.dao.ItemFornecDAO;
import br.com.alberflex.model.dao.ItemSupDAO;
import br.com.alberflex.model.dao.PlanoContasDAO;
import br.com.alberflex.model.dao.SemanaSupDAO;
import br.com.alberflex.model.dao.TipoDespesaDAO;
import br.com.alberflex.model.dao.UniFuncionalDAO;
import br.com.alberflex.model.dto.AlbXmlOc;
import br.com.alberflex.model.dto.Comprador;
import br.com.alberflex.model.dto.TipoDespesa;
import br.com.alberflex.model.dto.UniFuncional;
import java.awt.Font;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.sql.SQLException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.LinkedList;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.AbstractButton;
import javax.swing.JFileChooser;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.SwingConstants;
import javax.swing.filechooser.FileNameExtensionFilter;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableColumnModel;
import util.Data;
import util.Xml;

/**
 *
 * @author icorrea
 */
public class SSUP008scrAbrirOCsLote extends javax.swing.JInternalFrame {

    private DefaultTableModel dtm;
    private TableColumnModel modeloDaColuna;
    private String caminho;
    private int TIPO;
    private LinkedList<AlbXmlOc> lstDadosXML;
    private LinkedList<TipoDespesa> lstTipoDespesa;
    private LinkedList<UniFuncional> lstUnidadeFuncional;
    private LinkedList<Comprador> lstComprador;
    private String codEmpresa;
    private int numNF;
    private String codFornecedor;
    private String codCentroCusto;

    // Vinicius Bignardi - #52006 17/02/2021
    private int situacao;

    /**
     * Creates new form SSUP008scrAbrirOCsLote
     */
    public SSUP008scrAbrirOCsLote() {
        initComponents();
        dtm = (DefaultTableModel) tblXml.getModel();
        modeloDaColuna = tblXml.getColumnModel();

        // tamanho das colunas
        modeloDaColuna.getColumn(0).setMinWidth(22);
        modeloDaColuna.getColumn(0).setPreferredWidth(22);
        modeloDaColuna.getColumn(1).setMinWidth(65);
        modeloDaColuna.getColumn(1).setPreferredWidth(65);
        modeloDaColuna.getColumn(2).setMinWidth(110);
        modeloDaColuna.getColumn(2).setPreferredWidth(110);
        modeloDaColuna.getColumn(3).setMinWidth(115);
        modeloDaColuna.getColumn(3).setPreferredWidth(115);
        modeloDaColuna.getColumn(4).setMinWidth(115);
        modeloDaColuna.getColumn(4).setPreferredWidth(115);
        modeloDaColuna.getColumn(5).setMinWidth(275);
        modeloDaColuna.getColumn(5).setPreferredWidth(275);
        modeloDaColuna.getColumn(6).setMinWidth(35);
        modeloDaColuna.getColumn(6).setPreferredWidth(35);
        modeloDaColuna.getColumn(7).setMinWidth(45);
        modeloDaColuna.getColumn(7).setPreferredWidth(45);
        modeloDaColuna.getColumn(8).setMinWidth(70);
        modeloDaColuna.getColumn(8).setPreferredWidth(70);
        modeloDaColuna.getColumn(9).setMinWidth(70);
        modeloDaColuna.getColumn(9).setPreferredWidth(70);
        modeloDaColuna.getColumn(10).setMinWidth(100);
        modeloDaColuna.getColumn(10).setPreferredWidth(100);

        // Alinhamentos dos campos
        DefaultTableCellRenderer alinhaCentral = new DefaultTableCellRenderer();
        DefaultTableCellRenderer alinhaEsquerda = new DefaultTableCellRenderer();
        alinhaCentral.setHorizontalAlignment(JLabel.CENTER);
        alinhaEsquerda.setHorizontalAlignment(JLabel.LEFT);
        modeloDaColuna.getColumn(1).setCellRenderer(alinhaCentral);
        modeloDaColuna.getColumn(2).setCellRenderer(alinhaCentral);
        modeloDaColuna.getColumn(3).setCellRenderer(alinhaCentral);
        modeloDaColuna.getColumn(4).setCellRenderer(alinhaCentral);
        modeloDaColuna.getColumn(5).setCellRenderer(alinhaEsquerda);
        modeloDaColuna.getColumn(6).setCellRenderer(alinhaCentral);
        modeloDaColuna.getColumn(7).setCellRenderer(alinhaCentral);
        modeloDaColuna.getColumn(8).setCellRenderer(alinhaCentral);
        modeloDaColuna.getColumn(9).setCellRenderer(alinhaCentral);
        modeloDaColuna.getColumn(10).setCellRenderer(alinhaCentral);

        // Cabeçalho - alinhamento e fonte
        ((DefaultTableCellRenderer) tblXml.getTableHeader().getDefaultRenderer()).setHorizontalAlignment(SwingConstants.CENTER);
        tblXml.getTableHeader().setFont(new Font("Verdana", Font.BOLD, 10));

        // Checkbox no cabeçalho
        DefineCheckboxTable();

        // Atualiza tabela
        tblXml.revalidate();
        tblXml.repaint();

        // preencher cbxTipoDespesas
        TipoDespesaDAO daoTipDesp = new TipoDespesaDAO();
        TipoDespesa dtoTipDesp = new TipoDespesa();
        lstTipoDespesa = new LinkedList<TipoDespesa>();
        lstTipoDespesa.clear();
        lstTipoDespesa = daoTipDesp.getTipoDespesa();
        cbxTipoDespesas.removeAllItems();
        cbxTipoDespesas.addItem("Selecione...");
        for (int i = 0; i < lstTipoDespesa.size(); i++) {
            dtoTipDesp = lstTipoDespesa.get(i);
            cbxTipoDespesas.addItem(String.valueOf(dtoTipDesp.getCodTipoDespesa()).trim() + " - "
                    + dtoTipDesp.getNomTipoDespesa().trim());
        }

        // preencher cbxUnidFunc
        UniFuncionalDAO daoUniFunci = new UniFuncionalDAO();
        UniFuncional dtoUniFunci = new UniFuncional();
        lstUnidadeFuncional = new LinkedList<UniFuncional>();
        lstUnidadeFuncional.clear();
        lstUnidadeFuncional = daoUniFunci.getUnidadeFuncional();
        cbxUnidFunc.removeAllItems();
        cbxUnidFunc.addItem("Selecione...");
        for (int i = 0; i < lstUnidadeFuncional.size(); i++) {
            dtoUniFunci = lstUnidadeFuncional.get(i);
            cbxUnidFunc.addItem(String.valueOf(dtoUniFunci.getCodUniFuncio()).trim() + " - "
                    + dtoUniFunci.getNomUniFuncio().trim());
        }

        // preencher cbxComprador
        CompradorDAO daoComp = new CompradorDAO();
        Comprador dtoComp = new Comprador();
        lstComprador = new LinkedList<Comprador>();
        lstComprador.clear();
        lstComprador = daoComp.getComprador();
        cbxComprador.removeAllItems();
        cbxComprador.addItem("Selecione...");
        for (int i = 0; i < lstComprador.size(); i++) {
            dtoComp = lstComprador.get(i);
            cbxComprador.addItem(String.valueOf(dtoComp.getCodComprador()).trim() + " - "
                    + dtoComp.getNomComprador().trim());
        }

        LimparCampos();
        chkST.setSelected(false);

    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pnl1 = new javax.swing.JPanel();
        btnGerarOC = new javax.swing.JButton();
        jPanel3 = new javax.swing.JPanel();
        txtArquivo = new javax.swing.JTextField();
        btnBuscarArquivo = new javax.swing.JButton();
        jPanel2 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblXml = new javax.swing.JTable();
        btnAguardando = new javax.swing.JButton();
        chkST = new javax.swing.JCheckBox();
        btnTodos_Reverter = new javax.swing.JToggleButton();
        btnReverter = new javax.swing.JToggleButton();
        pnl2 = new javax.swing.JPanel();
        jPanel5 = new javax.swing.JPanel();
        cbxTipoDespesas = new javax.swing.JComboBox();
        jPanel14 = new javax.swing.JPanel();
        cbxUnidFunc = new javax.swing.JComboBox();
        jPanel15 = new javax.swing.JPanel();
        cbxComprador = new javax.swing.JComboBox();
        jPanel16 = new javax.swing.JPanel();
        txtItem = new javax.swing.JTextField();
        chkLimparCampos = new javax.swing.JCheckBox();
        btnAssociar = new javax.swing.JButton();
        jPanel4 = new javax.swing.JPanel();
        txtContaCtb = new javax.swing.JTextField();
        jPanel1 = new javax.swing.JPanel();
        txtDataEntrega = new javax.swing.JFormattedTextField();

        setBackground(new java.awt.Color(208, 224, 246));
        setClosable(true);
        setTitle("SSUP008 - Abrir OCs em lote");
        setMaximumSize(new java.awt.Dimension(1057, 594));
        setMinimumSize(new java.awt.Dimension(1057, 594));
        setName(""); // NOI18N
        setPreferredSize(new java.awt.Dimension(1057, 594));
        getContentPane().setLayout(null);

        pnl1.setBackground(new java.awt.Color(208, 224, 246));
        pnl1.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        pnl1.setMinimumSize(new java.awt.Dimension(1093, 70));
        pnl1.setPreferredSize(new java.awt.Dimension(1093, 70));
        pnl1.setLayout(null);

        btnGerarOC.setText("Gerar O.C.");
        btnGerarOC.setEnabled(false);
        btnGerarOC.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnGerarOCActionPerformed(evt);
            }
        });
        pnl1.add(btnGerarOC);
        btnGerarOC.setBounds(10, 60, 110, 30);

        jPanel3.setBackground(new java.awt.Color(208, 224, 246));
        jPanel3.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Carregar arquivo XML", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Verdana", 0, 10))); // NOI18N
        jPanel3.setLayout(null);

        txtArquivo.setEditable(false);
        txtArquivo.setBackground(new java.awt.Color(255, 255, 255));
        txtArquivo.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        jPanel3.add(txtArquivo);
        txtArquivo.setBounds(10, 17, 318, 22);

        btnBuscarArquivo.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        btnBuscarArquivo.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/8574_16x16.png"))); // NOI18N
        btnBuscarArquivo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBuscarArquivoActionPerformed(evt);
            }
        });
        jPanel3.add(btnBuscarArquivo);
        btnBuscarArquivo.setBounds(327, 16, 22, 22);

        pnl1.add(jPanel3);
        jPanel3.setBounds(5, 5, 358, 45);

        getContentPane().add(pnl1);
        pnl1.setBounds(0, 0, 369, 100);

        jPanel2.setBackground(new java.awt.Color(208, 224, 246));
        jPanel2.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        jPanel2.setMaximumSize(new java.awt.Dimension(1046, 464));
        jPanel2.setMinimumSize(new java.awt.Dimension(1046, 464));
        jPanel2.setPreferredSize(new java.awt.Dimension(1046, 464));
        jPanel2.setLayout(null);

        jScrollPane1.setMaximumSize(new java.awt.Dimension(1043, 432));
        jScrollPane1.setMinimumSize(new java.awt.Dimension(1043, 432));
        jScrollPane1.setPreferredSize(new java.awt.Dimension(1043, 432));

        tblXml.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        tblXml.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "", "EMPRESA", "NOTA FISCAL", "FORNECEDOR", "ITEM FORNEC.", "DESCRIÇÃO ITEM FORNECEDOR", "CST", "CFOP", "IPI (%)", "QTD. ITEM", "VAL. UNITÁRIO"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.Boolean.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class
            };
            boolean[] canEdit = new boolean [] {
                true, false, false, false, false, false, false, false, false, false, false
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tblXml.setAutoResizeMode(javax.swing.JTable.AUTO_RESIZE_OFF);
        tblXml.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        tblXml.getTableHeader().setReorderingAllowed(false);
        jScrollPane1.setViewportView(tblXml);

        jPanel2.add(jScrollPane1);
        jScrollPane1.setBounds(1, 42, 1043, 420);

        btnAguardando.setText("Aguardando definição");
        btnAguardando.setEnabled(false);
        btnAguardando.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAguardandoActionPerformed(evt);
            }
        });
        jPanel2.add(btnAguardando);
        btnAguardando.setBounds(260, 5, 170, 30);

        chkST.setBackground(new java.awt.Color(208, 224, 246));
        chkST.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        chkST.setText("ST");
        chkST.setEnabled(false);
        chkST.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                chkSTActionPerformed(evt);
            }
        });
        jPanel2.add(chkST);
        chkST.setBounds(450, 11, 81, 20);

        btnTodos_Reverter.setEnabled(false);
        btnTodos_Reverter.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnTodos_ReverterActionPerformed(evt);
            }
        });
        jPanel2.add(btnTodos_Reverter);
        btnTodos_Reverter.setBounds(10, 5, 110, 30);

        btnReverter.setEnabled(false);
        btnReverter.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnReverterActionPerformed(evt);
            }
        });
        jPanel2.add(btnReverter);
        btnReverter.setBounds(135, 5, 110, 30);

        getContentPane().add(jPanel2);
        jPanel2.setBounds(0, 100, 1046, 464);

        pnl2.setBackground(new java.awt.Color(208, 224, 246));
        pnl2.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        pnl2.setPreferredSize(new java.awt.Dimension(678, 100));
        pnl2.setLayout(null);

        jPanel5.setBackground(new java.awt.Color(208, 224, 246));
        jPanel5.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Tipo de despesa", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Verdana", 0, 10))); // NOI18N
        jPanel5.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        jPanel5.setLayout(null);

        cbxTipoDespesas.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        cbxTipoDespesas.setEnabled(false);
        cbxTipoDespesas.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cbxTipoDespesasActionPerformed(evt);
            }
        });
        cbxTipoDespesas.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                cbxTipoDespesasKeyPressed(evt);
            }
        });
        jPanel5.add(cbxTipoDespesas);
        cbxTipoDespesas.setBounds(10, 17, 250, 24);

        pnl2.add(jPanel5);
        jPanel5.setBounds(6, 5, 270, 45);

        jPanel14.setBackground(new java.awt.Color(208, 224, 246));
        jPanel14.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Unidade Funcional", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Verdana", 0, 10))); // NOI18N
        jPanel14.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        jPanel14.setLayout(null);

        cbxUnidFunc.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        cbxUnidFunc.setEnabled(false);
        cbxUnidFunc.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cbxUnidFuncActionPerformed(evt);
            }
        });
        cbxUnidFunc.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                cbxUnidFuncKeyPressed(evt);
            }
        });
        jPanel14.add(cbxUnidFunc);
        cbxUnidFunc.setBounds(10, 17, 250, 24);

        pnl2.add(jPanel14);
        jPanel14.setBounds(278, 5, 270, 45);

        jPanel15.setBackground(new java.awt.Color(208, 224, 246));
        jPanel15.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Comprador", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Verdana", 0, 10))); // NOI18N
        jPanel15.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        jPanel15.setLayout(null);

        cbxComprador.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        cbxComprador.setEnabled(false);
        cbxComprador.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                cbxCompradorKeyPressed(evt);
            }
        });
        jPanel15.add(cbxComprador);
        cbxComprador.setBounds(10, 17, 250, 24);

        pnl2.add(jPanel15);
        jPanel15.setBounds(6, 50, 270, 45);

        jPanel16.setBackground(new java.awt.Color(208, 224, 246));
        jPanel16.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Item", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Verdana", 0, 10))); // NOI18N
        jPanel16.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        jPanel16.setLayout(null);

        txtItem.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        txtItem.setEnabled(false);
        txtItem.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent evt) {
                txtItemFocusGained(evt);
            }
            public void focusLost(java.awt.event.FocusEvent evt) {
                txtItemFocusLost(evt);
            }
        });
        txtItem.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                txtItemKeyPressed(evt);
            }
        });
        jPanel16.add(txtItem);
        txtItem.setBounds(10, 17, 120, 22);

        pnl2.add(jPanel16);
        jPanel16.setBounds(278, 50, 140, 45);

        chkLimparCampos.setBackground(new java.awt.Color(208, 224, 246));
        chkLimparCampos.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        chkLimparCampos.setText("Limpar campos");
        chkLimparCampos.setEnabled(false);
        chkLimparCampos.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                chkLimparCamposActionPerformed(evt);
            }
        });
        pnl2.add(chkLimparCampos);
        chkLimparCampos.setBounds(555, 57, 113, 15);

        btnAssociar.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        btnAssociar.setText("Associar");
        btnAssociar.setEnabled(false);
        btnAssociar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAssociarActionPerformed(evt);
            }
        });
        btnAssociar.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                btnAssociarKeyPressed(evt);
            }
        });
        pnl2.add(btnAssociar);
        btnAssociar.setBounds(555, 75, 110, 18);

        jPanel4.setBackground(new java.awt.Color(208, 224, 246));
        jPanel4.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Conta contábil", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Verdana", 0, 10))); // NOI18N
        jPanel4.setLayout(null);

        txtContaCtb.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        txtContaCtb.setEnabled(false);
        txtContaCtb.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent evt) {
                txtContaCtbFocusGained(evt);
            }
            public void focusLost(java.awt.event.FocusEvent evt) {
                txtContaCtbFocusLost(evt);
            }
        });
        txtContaCtb.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                txtContaCtbKeyPressed(evt);
            }
        });
        jPanel4.add(txtContaCtb);
        txtContaCtb.setBounds(10, 17, 110, 22);

        pnl2.add(jPanel4);
        jPanel4.setBounds(418, 50, 130, 45);

        jPanel1.setBackground(new java.awt.Color(208, 224, 246));
        jPanel1.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Data de entrega", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Verdana", 0, 10))); // NOI18N
        jPanel1.setLayout(null);

        txtDataEntrega.setFormatterFactory(new javax.swing.text.DefaultFormatterFactory(new javax.swing.text.DateFormatter()));
        txtDataEntrega.setEnabled(false);
        txtDataEntrega.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        txtDataEntrega.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent evt) {
                txtDataEntregaFocusGained(evt);
            }
        });
        txtDataEntrega.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                txtDataEntregaKeyPressed(evt);
            }
        });
        jPanel1.add(txtDataEntrega);
        txtDataEntrega.setBounds(10, 17, 100, 20);

        pnl2.add(jPanel1);
        jPanel1.setBounds(550, 5, 120, 45);

        getContentPane().add(pnl2);
        pnl2.setBounds(368, 0, 678, 100);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnBuscarArquivoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBuscarArquivoActionPerformed

        int selecao;
        lstDadosXML = new LinkedList<AlbXmlOc>();
        AlbXmlOcDAO xmldao = new AlbXmlOcDAO();
        TIPO = 1;

        // Abre janela para escolher o diretório do arquivo XML
        caminho = "";
        JFileChooser fc = new JFileChooser("U:\\Nf-e\\ANFE_XML_fornecedores\\OFICIAL"); // Alterado de C:\ - Vinicius Bignardi - #52006 17/02/2021
        fc.setDialogType(JFileChooser.OPEN_DIALOG);
        fc.setFileFilter(new FileNameExtensionFilter("Arquivos XML (*.xml)", "xml"));
        selecao = fc.showOpenDialog(this.getParent());
        if (selecao == JFileChooser.APPROVE_OPTION) {
            txtArquivo.setText(fc.getSelectedFile().getAbsolutePath());
            caminho = fc.getSelectedFile().getAbsolutePath();
        }

        lstDadosXML.clear();
        dtm.setRowCount(0);

        // Chama função para carregar os dados do XML e armazena na lista
        lstDadosXML = getDadosXML();

        try {
            if (lstDadosXML.size() > 0) {
                // Insere dados do XML da tabela ALB_XML_OC
                if (!xmldao.insertAlbXmlOc(lstDadosXML)) {
                    JOptionPane.showMessageDialog(null, "Erro ao carregar os dados do XML.", "ERRO!", JOptionPane.ERROR_MESSAGE);
                    txtArquivo.setText("");
                } else {
                    codEmpresa = lstDadosXML.get(0).getCodEmpresa().trim();
                    numNF = lstDadosXML.get(0).getNumNF();
                    codFornecedor = lstDadosXML.get(0).getCodFornecedor().trim();
                    StatusCampos(true);
                    DefineDataAtual();
                    //Carrega tabela na tela
                    CarregarTabela(TIPO);
                    btnTodos_Reverter.setSelected(false);
                    btnTodos_Reverter.setText("Todos");
                    btnReverter.setSelected(false);
                    btnReverter.setText("Reverter");
                    DefineCheckboxTable();
                    tblXml.revalidate();
                    tblXml.repaint();
                    chkST.setSelected(false);
                    chkST.setEnabled(true);
                }
            }
        } catch (SQLException ex) {
            Logger.getLogger(SSUP008scrAbrirOCsLote.class.getName()).log(Level.SEVERE, null, ex);
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(SSUP008scrAbrirOCsLote.class.getName()).log(Level.SEVERE, null, ex);
        } catch (FileNotFoundException ex) {
            Logger.getLogger(SSUP008scrAbrirOCsLote.class.getName()).log(Level.SEVERE, null, ex);
        } catch (IOException ex) {
            Logger.getLogger(SSUP008scrAbrirOCsLote.class.getName()).log(Level.SEVERE, null, ex);
        }

    }//GEN-LAST:event_btnBuscarArquivoActionPerformed

    private void btnAssociarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAssociarActionPerformed
        AlbXmlOcDAO xmldao = new AlbXmlOcDAO();
        LinkedList<AlbXmlOc> lstDadosUpdate = new LinkedList<AlbXmlOc>();
        int numSeqItens = 0;
        //int validar = 0;
        boolean Erro = false;
        Date dataEntrega = new Date();
        TIPO = 1;

        // Verifica se todos os campos estão preenchidos.
        if (cbxTipoDespesas.getSelectedIndex() == 0 || cbxUnidFunc.getSelectedIndex() == 0 || cbxComprador.getSelectedIndex() == 0
                || txtItem.getText().length() == 0 || txtContaCtb.getText().length() == 0 || txtDataEntrega.getText().length() == 0) {

            JOptionPane.showMessageDialog(null, "Todos os campos devem estar preenchidos.", "ERRO!", JOptionPane.ERROR_MESSAGE);
            Erro = true;

        } else {
            // Validação do item genérico.
            if (!Erro) {
                ItemSupDAO daoItemSup = new ItemSupDAO();
                ItemFornecDAO daoItemFornec = new ItemFornecDAO();
                if (daoItemSup.validarItemSup(codEmpresa, txtItem.getText().trim()) == 0) {
                    JOptionPane.showMessageDialog(null, "Item não está cadastrado.",
                            "ERRO!", JOptionPane.ERROR_MESSAGE);
                    Erro = true;
                    txtItem.requestFocus();
                }
                /*
                 *Itens genéricos não serão mais associados a fornecedores da tabela item_fornec - #52006 Vinicius Bignardi 02/02/2021
                else {
                    if (daoItemFornec.validarItemFornec(codEmpresa, txtItem.getText().trim(), codFornecedor) == 0){
                        JOptionPane.showMessageDialog(null, "Item não está cadastrado para o fornecedor do XML.", 
                                                      "ERRO!", JOptionPane.ERROR_MESSAGE);
                        Erro = true;
                        txtItem.requestFocus();
                    }
                }
                 */
            }

            if (!Erro) {
                PlanoContasDAO daoPlanCon = new PlanoContasDAO();
                CadCCDAO daoCadCC = new CadCCDAO();
                if (daoPlanCon.validarContasemCC(codEmpresa, txtContaCtb.getText().trim()) == 0) {
                    if (daoPlanCon.validarContacomCC(codEmpresa, txtContaCtb.getText().trim()) == 0) {
                        JOptionPane.showMessageDialog(null, "Conta não cadastrada ou indisponível.",
                                "ERRO!", JOptionPane.ERROR_MESSAGE);
                        Erro = true;
                        txtContaCtb.requestFocus();
                    } else {
                        if (daoCadCC.validarCC(codEmpresa, Integer.parseInt(codCentroCusto.trim())) == 0) {
                            JOptionPane.showMessageDialog(null, "Centro de Custo da conta não cadastrado ou indisponível.",
                                    "ERRO!", JOptionPane.ERROR_MESSAGE);
                            Erro = true;
                            txtContaCtb.requestFocus();
                        }
                    }
                }
            }

            // Validação da data de entrega.
            if (!Erro) {
                if (!validarData(txtDataEntrega.getText().trim())) {
                    JOptionPane.showMessageDialog(null, "Data inválida.",
                            "ERRO!", JOptionPane.ERROR_MESSAGE);
                    Erro = true;
                } else {
                    FeriadoSupDAO daoFeriadoSup = new FeriadoSupDAO();
                    SemanaSupDAO daoSemanaSup = new SemanaSupDAO();
                    dataEntrega = (new Data()).getDate2Timestamp((new Data()).getDateSQL(txtDataEntrega.getText().trim(), "dd/MM/yyy"));
                    Calendar calendar = Calendar.getInstance();
                    calendar.setTime(dataEntrega);
                    int diaSemana = (calendar.get(calendar.DAY_OF_WEEK) - 1);
                    if (daoFeriadoSup.validarFeriado(codEmpresa, dataEntrega) > 0) {
                        JOptionPane.showMessageDialog(null, "Data de entrega não pode ser feriado.",
                                "ERRO!", JOptionPane.ERROR_MESSAGE);
                        Erro = true;
                        txtDataEntrega.requestFocus();
                    } else {
                        if (daoSemanaSup.validarFimDeSemana(codEmpresa, diaSemana) > 0) {
                            JOptionPane.showMessageDialog(null, "Data de entrega não é dia útil.",
                                    "ERRO!", JOptionPane.ERROR_MESSAGE);
                            Erro = true;
                            txtDataEntrega.requestFocus();
                        }
                    }
                }
            }
        }

        // Inicia processo para atualizar a tabela ALB_XML_OC.
        if (!Erro) {
            /* Agrupa os itens selecionados para ficarem todos com a mesma seqüência.
             * Cada seqüência será uma OC aberta. 
             */
            numSeqItens = xmldao.getNumSeqItens(codEmpresa, numNF, codFornecedor, txtItem.getText().trim());
            numSeqItens++;
            lstDadosUpdate.clear();

            for (int i = 0; i < dtm.getRowCount(); i++) {
                if (((Boolean) tblXml.getValueAt(i, 0))) {
                    AlbXmlOc dtoAlbXmlOc = new AlbXmlOc();
                    dtoAlbXmlOc.setCodEmpresa(codEmpresa);
                    dtoAlbXmlOc.setNumNF(numNF);
                    dtoAlbXmlOc.setCodFornecedor(codFornecedor);
                    dtoAlbXmlOc.setCodItemFornec(tblXml.getValueAt(i, 4).toString().trim());
                    dtoAlbXmlOc.setCodTipDespesa(lstTipoDespesa.get(cbxTipoDespesas.getSelectedIndex() - 1).getCodTipoDespesa());
                    dtoAlbXmlOc.setCodUniFuncio(String.valueOf(lstUnidadeFuncional.get(cbxUnidFunc.getSelectedIndex() - 1).getCodUniFuncio()));
                    dtoAlbXmlOc.setNumContaDebDesp(txtContaCtb.getText().trim());
                    dtoAlbXmlOc.setCodComprador(lstComprador.get(cbxComprador.getSelectedIndex() - 1).getCodComprador());
                    dtoAlbXmlOc.setCodItem(txtItem.getText().trim());
                    dtoAlbXmlOc.setDataEntrega(dataEntrega);
                    dtoAlbXmlOc.setNumSeqItens(numSeqItens);
                    //lstDadosUpdate.add(i, dtoAlbXmlOc); #52006 - Vinicius Bignardi 17/02/2021
                    lstDadosUpdate.add(dtoAlbXmlOc);
                }
            }

            if (lstDadosUpdate.size() > 0) {

                try {
                    xmldao.defineComplementos(lstDadosUpdate);
                } catch (SQLException ex) {
                    Logger.getLogger(SSUP008scrAbrirOCsLote.class.getName()).log(Level.SEVERE, null, ex);
                } catch (ClassNotFoundException ex) {
                    Logger.getLogger(SSUP008scrAbrirOCsLote.class.getName()).log(Level.SEVERE, null, ex);
                } catch (FileNotFoundException ex) {
                    Logger.getLogger(SSUP008scrAbrirOCsLote.class.getName()).log(Level.SEVERE, null, ex);
                } catch (IOException ex) {
                    Logger.getLogger(SSUP008scrAbrirOCsLote.class.getName()).log(Level.SEVERE, null, ex);
                }

                LimparCampos();
                DefineDataAtual();
                CarregarTabela(TIPO);
                btnTodos_Reverter.setSelected(false);
                btnTodos_Reverter.setText("Todos");
                DefineCheckboxTable();
                tblXml.revalidate();
                tblXml.repaint();
                chkST.setSelected(false);
                chkST.setEnabled(true);
            }
        }
    }//GEN-LAST:event_btnAssociarActionPerformed

    private void btnAguardandoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAguardandoActionPerformed
        btnTodos_Reverter.setSelected(false);
        btnTodos_Reverter.setText("Todos");
        TIPO = 1;
        CarregarTabela(TIPO);
        DefineCheckboxTable();
        tblXml.revalidate();
        tblXml.repaint();
        chkST.setSelected(false);
        chkST.setEnabled(true);

    }//GEN-LAST:event_btnAguardandoActionPerformed

    private void chkLimparCamposActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_chkLimparCamposActionPerformed
        LimparCampos();
    }//GEN-LAST:event_chkLimparCamposActionPerformed

    private void btnGerarOCActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnGerarOCActionPerformed
        AlbXmlOcDAO xmldao = new AlbXmlOcDAO();
        boolean Erro = false;
        TIPO = 1;
        situacao = 0;

        /* Modificado - Vinicius Bignardi - #52006 17/02/2021
        // Verifica se todos os itens do XML estão com os complementos associados para abrir a OC.
        if (!xmldao.verificaPendencias(codEmpresa, numNF, codFornecedor)){
            JOptionPane.showMessageDialog(null, "Possui itens pendentes de associar, para esta NF.", "ERRO!", JOptionPane.ERROR_MESSAGE);
            Erro = true;
         */
        if (!xmldao.verificaPendencias(codEmpresa, numNF, codFornecedor)) {

            int resp = JOptionPane.showConfirmDialog(this, "Possui itens que ainda não foram associados, deseja excluir estes itens?", 
                    "Atenção", JOptionPane.YES_NO_OPTION);
            if (resp == JOptionPane.NO_OPTION) {
                JOptionPane.showMessageDialog(this, "Processo abortado, nenhuma ordem aberta.", "Atenção!", JOptionPane.WARNING_MESSAGE);
                Erro = true;
            } else if (resp == JOptionPane.YES_OPTION) {
                xmldao.limparAlbXmlOc(codEmpresa, numNF, codFornecedor, situacao);
            }
        }
        if (!Erro) {
            // Chama a procedure ALB_ABRIR_OC_XML para fazer a abertura das OCs.
            if (!xmldao.getAlbAbrirOcXml(codEmpresa, numNF, codFornecedor)) {
                JOptionPane.showMessageDialog(this, "Erro ao gerar Ordem(ns) de Compra.", "ERRO!", JOptionPane.ERROR_MESSAGE);
                Erro = true;
            }
        }

        if (!Erro) {
            try {
                // Atribui os números das OCs na tabela ALB_XML_OC e exibe na tela as OCs abertas.
                String ordensAbertas = xmldao.getOCsAbertas(codEmpresa, numNF, codFornecedor);
                xmldao.finalizaProcesso(codEmpresa, numNF, codFornecedor);
                JOptionPane.showMessageDialog(null, "Ordem(ns) de Compra gerada(s) com sucesso.\n"
                        + "Ordens: " + ordensAbertas, "Sucesso!",
                        JOptionPane.INFORMATION_MESSAGE);
            } catch (SQLException ex) {
                Logger.getLogger(SSUP008scrAbrirOCsLote.class.getName()).log(Level.SEVERE, null, ex);
            } catch (ClassNotFoundException ex) {
                Logger.getLogger(SSUP008scrAbrirOCsLote.class.getName()).log(Level.SEVERE, null, ex);
            } catch (FileNotFoundException ex) {
                Logger.getLogger(SSUP008scrAbrirOCsLote.class.getName()).log(Level.SEVERE, null, ex);
            } catch (IOException ex) {
                Logger.getLogger(SSUP008scrAbrirOCsLote.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
        limparTabela();
        CarregarTabela(TIPO);
        btnTodos_Reverter.setSelected(false);
        btnTodos_Reverter.setText("Todos");
        btnReverter.setSelected(false);
        btnReverter.setText("Reverter");
        DefineCheckboxTable();
        tblXml.revalidate();
        tblXml.repaint();
        chkST.setSelected(false);
        chkST.setEnabled(true);
    }//GEN-LAST:event_btnGerarOCActionPerformed

    private void chkSTActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_chkSTActionPerformed
        if (!chkST.isSelected()) {
            TIPO = 1;
            CarregarTabela(TIPO);
            btnTodos_Reverter.setSelected(false);
            btnTodos_Reverter.setText("Todos");
            btnReverter.setSelected(false);
            btnReverter.setText("Reverter");
            chkST.setSelected(false);
            chkST.setEnabled(true);
        } else {
            TIPO = 2;
            CarregarTabela(TIPO);
        }
        DefineCheckboxTable();
        tblXml.revalidate();
        tblXml.repaint();

    }//GEN-LAST:event_chkSTActionPerformed

    private void txtContaCtbFocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_txtContaCtbFocusLost
        // Atribui o CC que são os 4 primeiros dígitos da txtContaCtb.
        if (txtContaCtb.getText().trim().length() >= 4) {
            codCentroCusto = txtContaCtb.getText().trim().substring(0, 4).trim();
        }
    }//GEN-LAST:event_txtContaCtbFocusLost

    private void cbxTipoDespesasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cbxTipoDespesasActionPerformed
        // Chama função para preencher conta contábil automaticamente.
        if (cbxTipoDespesas.getSelectedIndex() != 0 && cbxUnidFunc.getSelectedIndex() != 0) {
            PreencheConta();
        }
    }//GEN-LAST:event_cbxTipoDespesasActionPerformed

    private void cbxUnidFuncActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cbxUnidFuncActionPerformed
        // Chama função para preencher conta contábil automaticamente.
        if (cbxTipoDespesas.getSelectedIndex() != 0 && cbxUnidFunc.getSelectedIndex() != 0) {
            PreencheConta();
        }
    }//GEN-LAST:event_cbxUnidFuncActionPerformed

    private void txtDataEntregaFocusGained(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_txtDataEntregaFocusGained
        // Chama função para preencher a txtDataEntrega. 
        if (txtDataEntrega.getText().trim().equals("")) {
            DefineDataAtual();
        }
        txtDataEntrega.setSelectionStart(0);
        txtDataEntrega.setSelectionEnd(txtDataEntrega.getText().length());
    }//GEN-LAST:event_txtDataEntregaFocusGained

    private void txtItemFocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_txtItemFocusLost
        txtItem.setText(txtItem.getText().trim().toUpperCase());
    }//GEN-LAST:event_txtItemFocusLost

    private void cbxTipoDespesasKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_cbxTipoDespesasKeyPressed
        if ((evt.getKeyCode() == evt.VK_ENTER)) {
            cbxUnidFunc.requestFocus();
        }
    }//GEN-LAST:event_cbxTipoDespesasKeyPressed

    private void cbxUnidFuncKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_cbxUnidFuncKeyPressed
        if ((evt.getKeyCode() == evt.VK_ENTER)) {
            txtDataEntrega.requestFocus();
        }
    }//GEN-LAST:event_cbxUnidFuncKeyPressed

    private void cbxCompradorKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_cbxCompradorKeyPressed
        if ((evt.getKeyCode() == evt.VK_ENTER)) {
            txtItem.requestFocus();
        }
    }//GEN-LAST:event_cbxCompradorKeyPressed

    private void txtItemKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtItemKeyPressed
        if ((evt.getKeyCode() == evt.VK_ENTER)) {
            txtContaCtb.requestFocus();
        }
    }//GEN-LAST:event_txtItemKeyPressed

    private void txtContaCtbKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtContaCtbKeyPressed
        if ((evt.getKeyCode() == evt.VK_ENTER)) {
            btnAssociar.requestFocus();
        }
    }//GEN-LAST:event_txtContaCtbKeyPressed

    private void txtDataEntregaKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtDataEntregaKeyPressed
        if ((evt.getKeyCode() == evt.VK_ENTER)) {
            cbxComprador.requestFocus();
        }
    }//GEN-LAST:event_txtDataEntregaKeyPressed

    private void btnAssociarKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_btnAssociarKeyPressed
        if ((evt.getKeyCode() == evt.VK_ENTER)) {
            btnAssociar.doClick();
        }
    }//GEN-LAST:event_btnAssociarKeyPressed

    private void txtContaCtbFocusGained(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_txtContaCtbFocusGained
        txtContaCtb.setSelectionStart(0);
        txtContaCtb.setSelectionEnd(txtContaCtb.getText().length());
    }//GEN-LAST:event_txtContaCtbFocusGained

    private void txtItemFocusGained(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_txtItemFocusGained
        txtItem.setSelectionStart(0);
        txtItem.setSelectionEnd(txtItem.getText().length());
    }//GEN-LAST:event_txtItemFocusGained

    private void btnTodos_ReverterActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnTodos_ReverterActionPerformed
        if (btnTodos_Reverter.isSelected()) {
            btnTodos_Reverter.setText("Todos");
            btnReverter.setSelected(true);
            btnReverter.setText("Reverter");
            TIPO = 0;
            CarregarTabela(TIPO);
            DefineCheckboxTable();
            tblXml.revalidate();
            tblXml.repaint();
            chkST.setSelected(false);
            chkST.setEnabled(false);
        } else {
            //Alterado - Vinicius Bignardi - #52006 17/02/2021
            //btnTodos_Reverter.setSelected(false);
            //btnTodos_Reverter.setText("Todos");      
        }
    }//GEN-LAST:event_btnTodos_ReverterActionPerformed

    // Adicionado para deletar os registros da tabela alb_xml_oc - Vinicius Bignardi - #52006 17/02/2021
    private void btnReverterActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnReverterActionPerformed
        AlbXmlOcDAO dao = new AlbXmlOcDAO();
        TIPO = 1;
        situacao = 1;
        int resp = JOptionPane.showConfirmDialog(null, "Deseja realmente reverter as associações?");

        if (resp == JOptionPane.YES_OPTION) {
            dao.limparAlbXmlOc(codEmpresa, numNF, codFornecedor, situacao);
            CarregarTabela(TIPO);
        } else {
            return;
        }
    }//GEN-LAST:event_btnReverterActionPerformed

    private LinkedList<AlbXmlOc> getDadosXML() {
        LinkedList<AlbXmlOc> lstDados = new LinkedList<AlbXmlOc>();
        LinkedList<String> lstTags = new LinkedList<String>();
        lstTags.clear();
        int i = 0;

        // Atribui na lista algumas tags do XML que serão utilizadas.
        lstTags.add(0, "ide");
        lstTags.add(1, "dest");
        lstTags.add(2, "emit");
        lstTags.add(3, "prod");

        try {
            AlbXmlOc albxml = new AlbXmlOc();
            EmpresaDAO daoEmp = new EmpresaDAO();
            int NumSeqNf = 1;
            lstDados.clear();

            if (!caminho.equals("")) {

                for (i = 0; i < lstTags.size(); i++) {
                    // Lê as tags de acordo com a lista.
                    Xml xmlGeral = new Xml(caminho, lstTags.get(i).toString());

                    // Instanciado separadamente pois usa tags específicas.
                    Xml xmlICMS = new Xml(caminho, "ICMS");
                    Xml xmlIPI = new Xml(caminho, "IPI");

                    // Atribui os valores do XML no DTO de acordo com as tags.
                    if (i == 0) {
                        albxml.setNumNF(Integer.parseInt(xmlGeral.LerRegistro("nNF").trim()));
                    } else if (i == 1) {
                        albxml.setCodEmpresa(daoEmp.getEmpresa(xmlGeral.LerRegistro("CNPJ").trim()));
                    } else if (i == 2) {
                        String codFornecedor = xmlGeral.LerRegistro("CNPJ").trim();
                        if (codFornecedor.length() <= 14) {
                            if (codFornecedor.length() == 14) {
                                codFornecedor = "0" + codFornecedor;
                            } else if (codFornecedor.length() == 13) {
                                codFornecedor = "00" + codFornecedor;
                            }
                        }
                        albxml.setCodFornecedor(codFornecedor);
                    } else if (i == 3) {
                        // Atribui no DTO os dados do primeiro item do XML.
                        albxml.setNumSeqNf(NumSeqNf);
                        NumSeqNf++;
                        // Usa a tag da lista.
                        albxml.setCodItemFornec(xmlGeral.LerRegistro("cProd").trim());
                        albxml.setDenItemFornec(xmlGeral.LerRegistro("xProd").trim());
                        // Usa a tag ICMS.
                        // Modificado - Vinicius Bignardi #52006 09/02/2021
                        //albxml.setCodST(xmlICMS.LerRegistro("orig") + xmlICMS.LerRegistro("CST"));
                        if (xmlICMS.LerRegistro("CST") == null) {
                            albxml.setCodST(xmlICMS.LerRegistro("orig") + xmlICMS.LerRegistro("CSOSN"));
                        } else {
                            albxml.setCodST(xmlICMS.LerRegistro("orig") + xmlICMS.LerRegistro("CST"));
                        }
                        // Usa a tag da lista.
                        albxml.setCodCFOP(Integer.parseInt(xmlGeral.LerRegistro("CFOP").trim()));
                        // Usa a tag IPI.
                        if (xmlIPI.LerRegistro("pIPI") == null || xmlIPI.LerRegistro("pIPI").trim().equals("")) {
                            albxml.setPerIPI(new BigDecimal("0.0000"));
                        } else {
                            albxml.setPerIPI(new BigDecimal(xmlIPI.LerRegistro("pIPI").trim()));
                        }
                        // Usa a tag da lista.
                        albxml.setQtdItem(new BigDecimal(xmlGeral.LerRegistro("qCom").trim()));
                        albxml.setValUnit(new BigDecimal(xmlGeral.LerRegistro("vUnCom").trim()));
                    }
                }
                // Adiciona o DTO na lista.
                lstDados.add(albxml);

                // Continua o processo para atribuir os demais itens do XML no DTO.
                // Lê a tag da lista.
                Xml xmlGeral = new Xml(caminho, lstTags.get(3).toString());

                // Instanciado separadamente pois usa tags específicas.
                Xml xmlICMS = new Xml(caminho, "ICMS");
                Xml xmlIPI = new Xml(caminho, "IPI");

                // Usa alguns dados já adicionados anteriormente na Lista.
                int numNF = lstDados.get(0).getNumNF();
                String getCodEmpresa = lstDados.get(0).getCodEmpresa();
                String getCodFornecedor = lstDados.get(0).getCodFornecedor();

                // Enquanto encontrar um próximo item no XML, atribui os dados no DTO e adiciona na Lista.
                while (xmlGeral.ProxRegistro()) {
                    // Instancia um novo DTO.
                    AlbXmlOc albxml2 = new AlbXmlOc();
                    albxml2.setNumNF(numNF);
                    albxml2.setCodEmpresa(getCodEmpresa.trim());
                    albxml2.setCodFornecedor(getCodFornecedor.trim());
                    albxml2.setNumSeqNf(NumSeqNf);
                    // Somatória da(s) seqüência(s) da NF.
                    NumSeqNf++;
                    // Usa a tag da lista.
                    albxml2.setCodItemFornec(xmlGeral.LerRegistro("cProd").trim());
                    albxml2.setDenItemFornec(xmlGeral.LerRegistro("xProd").trim());
                    // Procura a tag ICMS do próximo item.
                    xmlICMS.ProxRegistro();
                    // Alterado Vinicius Bignardi #52006 09/02/2021
                    //albxml2.setCodST(xmlICMS.LerRegistro("orig") + xmlICMS.LerRegistro("CST"));                   
                    if (xmlICMS.LerRegistro("CST") == null) {
                        albxml2.setCodST(xmlICMS.LerRegistro("orig") + xmlICMS.LerRegistro("CSOSN"));
                    } else {
                        albxml2.setCodST(xmlICMS.LerRegistro("orig") + xmlICMS.LerRegistro("CST"));
                    }
                    // Usa a tag da lista.
                    albxml2.setCodCFOP(Integer.parseInt(xmlGeral.LerRegistro("CFOP").trim()));
                    // Procura a tag IPI do próximo item.
                    xmlIPI.ProxRegistro();

                    //// #48543 - Correção - icorrea - 24/05/2019
                    //if (xmlIPI.LerRegistro("pIPI") == null){
                    if (xmlIPI.LerRegistro("pIPI") == null || xmlIPI.LerRegistro("pIPI").trim().isEmpty()) {
                        albxml2.setPerIPI(new BigDecimal("0.0000"));
                    } else {
                        albxml2.setPerIPI(new BigDecimal(xmlIPI.LerRegistro("pIPI").trim()));
                    }

                    // Usa a tag da lista.
                    albxml2.setQtdItem(new BigDecimal(xmlGeral.LerRegistro("qCom").trim()));
                    albxml2.setValUnit(new BigDecimal(xmlGeral.LerRegistro("vUnCom").trim()));
                    // Adiciona o DTO na lista.
                    lstDados.add(albxml2);
                }
            }

        } catch (Exception exp) {
            exp.printStackTrace();
            lstDados.clear();
            txtArquivo.setText("");
            JOptionPane.showMessageDialog(null, "Erro ao carregar arquivo.", "ERRO!", JOptionPane.ERROR_MESSAGE);
        }

        // Retorna a lista.
        return lstDados;
    }

    private void CarregarTabela(int Tipo) {
        AlbXmlOcDAO xmldao = new AlbXmlOcDAO();
        AlbXmlOc a = new AlbXmlOc();
        lstDadosXML = new LinkedList<AlbXmlOc>();
        lstDadosXML.clear();
        dtm.setRowCount(0);

        // Carrega dados do XML que estão na tabela ALB_XML_OC e atribui na lista.
        lstDadosXML = xmldao.getAlbXmlOc(codEmpresa, numNF, codFornecedor, Tipo);

        // Adiciona dados na tabela na tela, de acordo com a lista.
        for (int i = 0; i < lstDadosXML.size(); i++) {
            a = lstDadosXML.get(i);
            dtm.addRow(new Object[]{false,
                a.getCodEmpresa(),
                a.getNumNF(),
                a.getCodFornecedor(),
                a.getCodItemFornec().trim(),
                a.getDenItemFornec().trim(),
                a.getCodST(),
                a.getCodCFOP(),
                a.getPerIPI().setScale(4, RoundingMode.HALF_EVEN),
                a.getQtdItem().setScale(3, RoundingMode.HALF_EVEN),
                a.getValUnit().setScale(6, RoundingMode.HALF_EVEN)});
        }
    }

    private void DefineCheckboxTable() {
        // Função que adiciona checkbox na primeira coluna da tabela na tela, e define seu status como false.
        modeloDaColuna.getColumn(0).setHeaderRenderer(new APICheckBoxTableHeader(new ItemListener() {
            public void itemStateChanged(ItemEvent e) {
                Object source = e.getSource();
                if (source instanceof AbstractButton == false) {
                    return;
                }
                boolean check = e.getStateChange() == ItemEvent.SELECTED;
                int coluna = 0;
                for (int i = 0; i < tblXml.getRowCount(); i++) {
                    tblXml.setValueAt(new Boolean(check), i, coluna);
                }
            }
        }));
    }

    private void PreencheConta() {
        // Função que define a conta contábil.
        codCentroCusto = String.valueOf(lstUnidadeFuncional.get(cbxUnidFunc.getSelectedIndex() - 1).getCodCentroCusto());
        String codTipDespesa = String.valueOf(lstTipoDespesa.get(cbxTipoDespesas.getSelectedIndex() - 1).getCodTipoDespesa());

        // Completa com zero se codTipDespesa tiver menos de 4 dígitos.
        if (codTipDespesa.length() < 4) {
            if (codTipDespesa.length() == 3) {
                codTipDespesa = "0" + codTipDespesa;
            } else if (codTipDespesa.length() == 2) {
                codTipDespesa = "00" + codTipDespesa;
            }
        }

        // Concatena e adiciona em txtContaCtb a conta contábil.
        txtContaCtb.setText(codCentroCusto.trim() + codTipDespesa);
    }

    private void LimparCampos() {
        cbxTipoDespesas.setSelectedIndex(0);
        cbxUnidFunc.setSelectedIndex(0);
        cbxComprador.setSelectedIndex(0);
        txtItem.setText("");
        txtContaCtb.setText("");
        txtDataEntrega.setText("");
        chkLimparCampos.setSelected(false);
    }

    private void StatusCampos(boolean status) {
        btnGerarOC.setEnabled(status);
        cbxTipoDespesas.setEnabled(status);
        cbxUnidFunc.setEnabled(status);
        cbxComprador.setEnabled(status);
        txtItem.setEnabled(status);
        txtContaCtb.setEnabled(status);
        txtDataEntrega.setEnabled(status);
        chkLimparCampos.setEnabled(status);
        btnAssociar.setEnabled(status);
        btnTodos_Reverter.setEnabled(status);
        btnReverter.setEnabled(status);
        btnAguardando.setEnabled(status);
        chkST.setEnabled(status);
    }

    private void DefineDataAtual() {
        Date dataHoje = new Date();
        SimpleDateFormat df;
        df = new SimpleDateFormat("dd/MM/yyyy");
        txtDataEntrega.setText((df.format(dataHoje)));
    }

    private boolean validarData(String data) {
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
        sdf.setLenient(false);
        String dataString = data;

        try {
            Date returnData = sdf.parse(dataString);
            return true;
            // se passou pra cá, é porque a data é válida
        } catch (ParseException e) {
            // se cair aqui, a data é inválida
            System.err.println("Data inválida");
            return false;
        }
    }

    // #52006 Vinicius Bignardi 02/02/2021
    public void limparTabela() {
        AlbXmlOcDAO dao = new AlbXmlOcDAO();
        situacao = 0;

        Boolean isSitua;
        isSitua = !dao.verificaPendencias(codEmpresa, numNF, codFornecedor);
        if (!isSitua) {
            dao.limparAlbXmlOc(codEmpresa, numNF, codFornecedor, situacao);
        }
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAguardando;
    private javax.swing.JButton btnAssociar;
    private javax.swing.JButton btnBuscarArquivo;
    private javax.swing.JButton btnGerarOC;
    private javax.swing.JToggleButton btnReverter;
    private javax.swing.JToggleButton btnTodos_Reverter;
    private javax.swing.JComboBox cbxComprador;
    private javax.swing.JComboBox cbxTipoDespesas;
    private javax.swing.JComboBox cbxUnidFunc;
    private javax.swing.JCheckBox chkLimparCampos;
    private javax.swing.JCheckBox chkST;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel14;
    private javax.swing.JPanel jPanel15;
    private javax.swing.JPanel jPanel16;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JPanel pnl1;
    private javax.swing.JPanel pnl2;
    private javax.swing.JTable tblXml;
    private javax.swing.JTextField txtArquivo;
    private javax.swing.JTextField txtContaCtb;
    private javax.swing.JFormattedTextField txtDataEntrega;
    private javax.swing.JTextField txtItem;
    // End of variables declaration//GEN-END:variables
}
