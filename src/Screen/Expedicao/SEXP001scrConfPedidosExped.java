/*
 * ScrConfPedidos.java
 *
 * Created on 22 de Junho de 2006, 10:54
 */
package Screen.Expedicao;

import API.sysVariaveis;
import Tabelas.tblComissaoControle;
import Tabelas.tblPedidoLock;
import Tabelas.tblPedidosItens;
import br.com.alberflex.model.dao.PedidoDAO;
import br.com.alberflex.model.dto.Pedido;
import com.crystaldecisions.reports.sdk.DatabaseController;
import com.crystaldecisions.sdk.occa.report.data.ConnectionInfoKind;
import com.crystaldecisions.sdk.occa.report.data.IConnectionInfo;
import com.crystaldecisions.sdk.occa.report.data.ITable;
import com.crystaldecisions.sdk.occa.report.data.Tables;
import com.crystaldecisions.sdk.occa.report.lib.PropertyBag;
import com.crystaldecisions.sdk.occa.report.lib.ReportSDKException;
import java.awt.Color;
import java.awt.Font;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.math.BigDecimal;
import java.sql.SQLException;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Properties;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JCheckBox;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import util.Crypt;
import util.Data;
import util.FormatarNumero;
import br.com.alberflex.util.Impressora;

/**
 *ScrScrConfPedidosExped
 */
public class SEXP001scrConfPedidosExped extends javax.swing.JInternalFrame {

    private List textoImpressao = new ArrayList();
    // Constantes
    private static int tamanho_nome_cliente = 25;
    private static String formato_numero_pedido = "000000";
    // Diferença de Tolerância no Financeiro (em Reais)
    private static int financeiro_tolerancia = 5;
    // Variáveis de status do pedido
    private boolean pedidoMontado = false;
    private boolean pedidoMontadoCompleto = false;
    private boolean pedidoLiberadoFinanceiro = false;
    private boolean pedidoBloqueadoVendas = false;
    private boolean exibir = true;
    private int num_pedido = 0;
    private BigDecimal valPedido, valPedidoSaldo = new BigDecimal(0);
    private NumberFormat formato = NumberFormat.getCurrencyInstance();
    private String codEmpresa = (new sysVariaveis()).getCodEmpresa();

    public SEXP001scrConfPedidosExped() {
        initComponents();
    }

    private void CarregarPedidos() throws SQLException {

        Data data = new Data();
        pnlPedidos.removeAll();
        tblPedidoLock tblPedLock = new tblPedidoLock();
        textoImpressao.clear();

        // Para controlar os pedidos já calculados
        tblComissaoControle comiscontrole = new tblComissaoControle();

        // Define a data de hoje
        Data dataHoje = new Data();
        dataHoje.setData(dataHoje.getDateSQL(dataHoje.getData(dataHoje.getLong(), "dd/MM/yyyy"), "dd/MM/yyyy"));

        // Para listar pedidos
        tblPedidosItens pedidositens = new tblPedidosItens();
        pedidositens.setFiltrarLiberadosExpedicao(codEmpresa);

        if (cbxQuebraRepres.isSelected()) {
            pedidositens.setOrder("r.cod_repres, pi.prz_entrega, num_pedido");
        }

        // Controle de registros
        String txtPedido = new String();

        // Faz a seleção de Pedidos

        if (pedidositens.Buscar()) {

            JCheckBox[] rbtPedido = new JCheckBox[pedidositens.getRows()];
            JLabel[] lblPedido = new JLabel[pedidositens.getRows()];
            Pedido ped = new Pedido();
            PedidoDAO pedDAO = new PedidoDAO();

            br.com.alberflex.model.dto.Pedido p = new br.com.alberflex.model.dto.Pedido();
            br.com.alberflex.model.dao.PedidoDAO pdao = new br.com.alberflex.model.dao.PedidoDAO();

            int numPedidoAnterior = 0;
            String codRepres = "";

            for (int contreg = 0; contreg < pedidositens.getRows(); contreg++) {
                try {
                    p.setNumPedido(Integer.toString(pedidositens.getInt("num_pedido")));
                    p.setCodEmpresa(codEmpresa);
                    ped.setNumPedido(Integer.toString(pedidositens.getInt("num_pedido")));
                    ped.setCodEmpresa(codEmpresa);

                    String tipoItem = pedidositens.getString("tipo_item");
                    pedidoMontadoCompleto = pedDAO.isEmbaladoMontagem(ped);
                    pedidoMontado = pedDAO.isEmbaladoMontagem(ped, tipoItem);
                    pedidoLiberadoFinanceiro = comiscontrole.getAprovadoFinanc(pedidositens.getInt("num_pedido"), codEmpresa);
                    pedidoBloqueadoVendas = tblPedLock.isLock(pedidositens.getInt("num_pedido"), "P", codEmpresa);

                    if(cbxApontados.isSelected() && pedidoMontadoCompleto){
                        exibir = true;
                    } else if ((cbxNaoApontados.isSelected()) && (!pedidoMontadoCompleto)) {
                        exibir = true;
                    } else {
                        exibir = false;
                    }

                   
                    if (exibir) {
                        // Acumula valor do pedido somente para a primeira aparição do mesmo (no caso de aparições de móveis e estofados)
                        if (pedidositens.getInt("num_pedido") != numPedidoAnterior) {
                            valPedido = valPedido.add(pedDAO.getValor(ped));
                            valPedidoSaldo = valPedidoSaldo.add(pedDAO.getValorSaldo(ped));
                        }
                        numPedidoAnterior = Integer.parseInt(p.getNumPedido());
                        data.setData(pedidositens.getTimestamp("pi.prz_entrega"));
                        txtPedido = new FormatarNumero().getValor(new Integer(pedidositens.getInt("num_pedido")), formato_numero_pedido);
                        if (cbxQuebraRepres.isSelected()) {
                            if (!codRepres.equals(pedidositens.getString("cod_repres"))) {
                                lblPedido[contreg] = new JLabel();
                                lblPedido[contreg].setFont(new java.awt.Font("Verdana", Font.BOLD, 12));
                                lblPedido[contreg].setBackground(Color.white);
                                lblPedido[contreg].setText(pedidositens.getString("cod_repres") + " - " + pedidositens.getString("raz_social"));
                                lblPedido[contreg].setName(pedidositens.getString("cod_repres"));
                                lblPedido[contreg].setBorder(javax.swing.BorderFactory.createEmptyBorder(0, 0, 0, 0));
                                lblPedido[contreg].setMaximumSize(new java.awt.Dimension(450, 20));
                                lblPedido[contreg].setMinimumSize(new java.awt.Dimension(30, 20));
                                lblPedido[contreg].setPreferredSize(new java.awt.Dimension(30, 20));
                                pnlPedidos.add(lblPedido[contreg]);
                                textoImpressao.add(pedidositens.getString("cod_repres") + " - " + pedidositens.getString("raz_social"));
                                codRepres = pedidositens.getString("cod_repres");
                            }
                        }

                        if (pedidoMontado && pedidoMontadoCompleto) txtPedido += " *";
                        
                        //if (pedidoMontado) { txtPedido += " *";}

                        if (pedidositens.getInt("cod_nat_oper") == 2010) {
                            txtPedido += " $FO$ ";
                        }

                        if (pedDAO.getQtdRomaneio(sysVariaveis.getCodEmpresa(), pedidositens.getInt("num_pedido")) > 0) {
                            txtPedido += " O ";
                        }
                        
                        /*
                        if (pedidositens.getInt("cod_nat_oper") == 2009 || pedidositens.getInt("cod_nat_oper") == 2109) {
                        txtPedido += " $FO$ ";
                        }
                         */
                        txtPedido += " - " + pedidositens.getString("tipo_item") + " - ";
                        if (pedidositens.getString("nom_cliente").trim().length() > tamanho_nome_cliente) {
                            txtPedido += pedidositens.getString("nom_cliente").trim().substring(0, tamanho_nome_cliente);
                        } else {
                            txtPedido += pedidositens.getString("nom_cliente").trim();
                        }
                        txtPedido += " - ";
                        txtPedido += (new Data()).getData(data.getLong(), "dd/MM/yyyy");
                        // Adiciona texto para impressão
                        textoImpressao.add(txtPedido);
                        rbtPedido[contreg] = new JCheckBox();
                        rbtPedido[contreg].setFont(new java.awt.Font("Verdana", 0, 10));
                        rbtPedido[contreg].setBackground(Color.white);
                        rbtPedido[contreg].setText(txtPedido);
                        rbtPedido[contreg].setName((new Integer(pedidositens.getInt("num_pedido"))).toString());
                        // Se pedido for prioridade, exibe em negrito e com cor diferente
                        p.setNumPedido(Integer.toString(pedidositens.getInt("num_pedido")));
                        p.setCodEmpresa(pedidositens.getString("cod_empresa"));
                        if (pdao.isPrioritario(p)) {
                            Font font = new Font("Verdana", Font.BOLD, 12);
                            //rbtPedido[contreg].setBackground(Color.white);
                            rbtPedido[contreg].setBackground(new java.awt.Color(190, 190, 190));
                            rbtPedido[contreg].setFont(font);
                        }
                        if (pedidositens.getInt("cod_nat_oper") == 2009 || pedidositens.getInt("cod_nat_oper") == 2109) {
                            Font font = new Font("Verdana", Font.PLAIN, 12);
                            rbtPedido[contreg].setBackground(Color.white);
                            rbtPedido[contreg].setFont(font);
                        }
                        rbtPedido[contreg].setBorder(javax.swing.BorderFactory.createEmptyBorder(0, 0, 0, 0));
                        rbtPedido[contreg].setMargin(new java.awt.Insets(0, 0, 0, 0));
                        rbtPedido[contreg].setMaximumSize(new java.awt.Dimension(450, 20));
                        rbtPedido[contreg].setMinimumSize(new java.awt.Dimension(30, 20));
                        rbtPedido[contreg].setPreferredSize(new java.awt.Dimension(30, 20));
                        pnlPedidos.add(rbtPedido[contreg]);
                    }
                    //exibir = true;
                    pedidositens.Proximo();
                } catch (IOException ex) {
                    Logger.getLogger(SEXP001scrConfPedidosExped.class.getName()).log(Level.SEVERE, null, ex);
                } catch (ClassNotFoundException ex) {
                    Logger.getLogger(SEXP001scrConfPedidosExped.class.getName()).log(Level.SEVERE, null, ex);
                }
            }

            // Atribui valor total dos pedidos ao label
            this.lblValorTotal.setText(String.valueOf(formato.format(Double.parseDouble(this.valPedido.setScale(2, BigDecimal.ROUND_HALF_UP).toString()))));
            this.lblValorSaldo.setText(String.valueOf(formato.format(Double.parseDouble(this.valPedidoSaldo.setScale(2, BigDecimal.ROUND_HALF_UP).toString()))));
        }
    }

    /** This method is called from within the constructor to
     * initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is
     * always regenerated by the Form Editor.
     */
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        gbtPedidos = new javax.swing.ButtonGroup();
        buttonGroup1 = new javax.swing.ButtonGroup();
        jPanel1 = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        jScrollPane2 = new javax.swing.JScrollPane();
        pnlPedidos = new javax.swing.JPanel();
        jLabel10 = new javax.swing.JLabel();
        lblValorTotal = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        lblValorSaldo = new javax.swing.JLabel();
        jPanel4 = new javax.swing.JPanel();
        jButton1 = new javax.swing.JButton();
        jSeparator1 = new javax.swing.JSeparator();
        btnImprimir = new javax.swing.JButton();
        btnLocalizar = new javax.swing.JButton();
        cbxQuebraRepres = new javax.swing.JCheckBox();
        jPanel5 = new javax.swing.JPanel();
        jLabel12 = new javax.swing.JLabel();
        jLabel13 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jSeparator2 = new javax.swing.JSeparator();
        jLabel14 = new javax.swing.JLabel();
        jLabel15 = new javax.swing.JLabel();
        cbxApontados = new javax.swing.JCheckBox();
        cbxNaoApontados = new javax.swing.JCheckBox();

        setBackground(new java.awt.Color(255, 255, 255));
        setClosable(true);
        setTitle("SEXP001 - Conferência de Pedidos - Expedição");
        setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        getContentPane().setLayout(null);

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));
        jPanel1.setLayout(null);

        jPanel2.setBackground(new java.awt.Color(208, 224, 246));
        jPanel2.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        jPanel2.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        jPanel2.setLayout(null);

        jScrollPane2.setBackground(new java.awt.Color(208, 224, 246));
        jScrollPane2.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        jScrollPane2.setAutoscrolls(true);

        pnlPedidos.setBackground(new java.awt.Color(255, 255, 255));
        pnlPedidos.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        pnlPedidos.setLayout(new javax.swing.BoxLayout(pnlPedidos, javax.swing.BoxLayout.Y_AXIS));
        jScrollPane2.setViewportView(pnlPedidos);

        jPanel2.add(jScrollPane2);
        jScrollPane2.setBounds(5, 5, 450, 390);

        jPanel1.add(jPanel2);
        jPanel2.setBounds(12, 2, 460, 400);

        jLabel10.setFont(new java.awt.Font("Verdana", 1, 10)); // NOI18N
        jLabel10.setText("Valor Total:");
        jPanel1.add(jLabel10);
        jLabel10.setBounds(10, 400, 70, 20);
        jLabel10.getAccessibleContext().setAccessibleName(null);

        lblValorTotal.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        jPanel1.add(lblValorTotal);
        lblValorTotal.setBounds(110, 400, 130, 20);

        jLabel1.setFont(new java.awt.Font("Verdana", 1, 10)); // NOI18N
        jLabel1.setText("Valor Saldo:");
        jLabel1.setMaximumSize(new java.awt.Dimension(136, 14));
        jLabel1.setMinimumSize(new java.awt.Dimension(136, 14));
        jLabel1.setPreferredSize(new java.awt.Dimension(136, 14));
        jPanel1.add(jLabel1);
        jLabel1.setBounds(250, 400, 70, 20);
        jLabel1.getAccessibleContext().setAccessibleName(null);

        lblValorSaldo.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        jPanel1.add(lblValorSaldo);
        lblValorSaldo.setBounds(340, 400, 130, 20);

        getContentPane().add(jPanel1);
        jPanel1.setBounds(0, 0, 480, 420);

        jPanel4.setBackground(new java.awt.Color(208, 224, 246));
        jPanel4.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        jPanel4.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        jPanel4.setLayout(null);

        jButton1.setBackground(new java.awt.Color(255, 255, 255));
        jButton1.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        jButton1.setText("Atualizar");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });
        jPanel4.add(jButton1);
        jButton1.setBounds(10, 10, 130, 23);
        jPanel4.add(jSeparator1);
        jSeparator1.setBounds(10, 70, 130, 10);

        btnImprimir.setBackground(new java.awt.Color(255, 255, 255));
        btnImprimir.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        btnImprimir.setText("Imprimir");
        btnImprimir.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnImprimirActionPerformed(evt);
            }
        });
        jPanel4.add(btnImprimir);
        btnImprimir.setBounds(10, 80, 130, 23);

        btnLocalizar.setBackground(new java.awt.Color(255, 255, 255));
        btnLocalizar.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        btnLocalizar.setText("Localizar");
        btnLocalizar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLocalizarActionPerformed(evt);
            }
        });
        jPanel4.add(btnLocalizar);
        btnLocalizar.setBounds(10, 110, 130, 23);

        cbxQuebraRepres.setBackground(new java.awt.Color(208, 224, 246));
        cbxQuebraRepres.setFont(new java.awt.Font("Arial", 0, 9)); // NOI18N
        cbxQuebraRepres.setText("quebra por representante");
        jPanel4.add(cbxQuebraRepres);
        cbxQuebraRepres.setBounds(10, 40, 130, 21);

        jPanel5.setBackground(new java.awt.Color(208, 224, 246));
        jPanel5.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        jPanel5.setLayout(null);

        jLabel12.setFont(new java.awt.Font("Arial", 0, 9)); // NOI18N
        jLabel12.setText("$FO$");
        jPanel5.add(jLabel12);
        jLabel12.setBounds(10, 40, 30, 10);

        jLabel13.setFont(new java.awt.Font("Arial", 0, 9)); // NOI18N
        jLabel13.setText("Fast Office");
        jPanel5.add(jLabel13);
        jLabel13.setBounds(40, 40, 80, 12);

        jLabel2.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        jLabel2.setText("Legenda");
        jPanel5.add(jLabel2);
        jLabel2.setBounds(10, 10, 100, 14);
        jPanel5.add(jSeparator2);
        jSeparator2.setBounds(10, 30, 110, 10);

        jLabel14.setFont(new java.awt.Font("Arial", 0, 9)); // NOI18N
        jLabel14.setText("  O");
        jPanel5.add(jLabel14);
        jLabel14.setBounds(10, 60, 40, 12);

        jLabel15.setFont(new java.awt.Font("Arial", 0, 9)); // NOI18N
        jLabel15.setText("Ordem Montagem");
        jPanel5.add(jLabel15);
        jLabel15.setBounds(40, 60, 80, 12);

        jPanel4.add(jPanel5);
        jPanel5.setBounds(10, 330, 130, 80);

        cbxApontados.setBackground(new java.awt.Color(208, 224, 246));
        cbxApontados.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        cbxApontados.setText("Apenas Apontados");
        jPanel4.add(cbxApontados);
        cbxApontados.setBounds(10, 140, 130, 23);

        cbxNaoApontados.setBackground(new java.awt.Color(208, 224, 246));
        cbxNaoApontados.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        cbxNaoApontados.setText("Não Apontados");
        jPanel4.add(cbxNaoApontados);
        cbxNaoApontados.setBounds(10, 160, 130, 23);

        getContentPane().add(jPanel4);
        jPanel4.setBounds(480, 2, 150, 420);

        setBounds(0, 0, 640, 454);
    }// </editor-fold>//GEN-END:initComponents

    private static void switch_tables(DatabaseController databaseController, String codDB) throws ReportSDKException {

        String TABLE_NAME_QUALIFIER = "";
        String DBUSERNAME = null;
        String DBPASSWORD = null;
        String SERVERNAME = null;
        String CONEXAO = null;
        String JDBC = null;
        String Trusted = null;
        String DSN = null;
        String CLASS_NAME = null;

        String CONNECTION_STRING = "";
        String DATABASE_NAME = "";
        String URI = "";
        String DATABASE_DLL = "crdb_jdbc.dll";

        // Carrega properties
        Crypt crypt = new Crypt();
        File file = new File("database.properties");
        Properties props = new Properties();
        try {
            FileInputStream fis = new FileInputStream(file);
            props.load(fis);
            fis.close();
        } catch (Exception ex) {
            //
        }

        if (codDB.equals("prd4")) {
            TABLE_NAME_QUALIFIER = "";
            DBUSERNAME = props.getProperty("userL4");
            DBPASSWORD = crypt.decrypt(props.getProperty("passwordL4"));
            SERVERNAME = props.getProperty("serverL4");
            CONEXAO = "JDBC (JNDI)";
            CONNECTION_STRING = "Use JDBC=b(true);Connection URL=s(jdbc:oracle:thin:@192.168.7.219:1521:prd);Database Class Name=s(oracle.jdbc.driver.OracleDriver);Server=s(192.168.7.219);User ID=s(logix);Password=;Trusted_Connection=b(false);JDBC Connection String=s(!oracle.jdbc.driver.OracleDriver!jdbc:oracle:thin:{userid}/{password}@192.168.7.219:1521:prd)";
            DATABASE_NAME = "prd";
            URI = "!oracle.jdbc.driver.OracleDriver!jdbc:oracle:thin:{userid}/{password}@192.168.7.219:1521:prd";
            JDBC = "true";
            Trusted = "false";
            CLASS_NAME = "oracle.jdbc.driver.OracleDriver";
        } else if (codDB.equals("prd5")) {
            TABLE_NAME_QUALIFIER = "";
            DBUSERNAME = props.getProperty("userL5");
            DBPASSWORD = crypt.decrypt(props.getProperty("passwordL5"));
            SERVERNAME = props.getProperty("serverL5");
            CONEXAO = "JDBC (JNDI)";
            CONNECTION_STRING = "Use JDBC=b(true);Connection URL=s(jdbc:oracle:thin:@192.168.7.230:1521:prd);Database Class Name=s(oracle.jdbc.driver.OracleDriver);Server=s(192.168.7.230);User ID=s(logix);Password=;Trusted_Connection=b(false);JDBC Connection String=s(!oracle.jdbc.driver.OracleDriver!jdbc:oracle:thin:{userid}/{password}@192.168.7.230:1521:prd)";
            DATABASE_NAME = "prd";
            URI = "!oracle.jdbc.driver.OracleDriver!jdbc:oracle:thin:{userid}/{password}@192.168.7.230:1521:prd";
            JDBC = "true";
            Trusted = "false";
            CLASS_NAME = "oracle.jdbc.driver.OracleDriver";
        } else if (codDB.equals("odbc-prd")) {
            TABLE_NAME_QUALIFIER = "";
            DBUSERNAME = props.getProperty("userL4");
            DBPASSWORD = crypt.decrypt(props.getProperty("passwordL4"));
            SERVERNAME = "LOGIX-PRD";
            CONEXAO = "ODBC (RDO)";
            CONNECTION_STRING = "DSN=s(LOGIX-PRD);User ID=s(logix);Password=;UseDSNProperties=b(true)";
            DSN = "false";
        }

        Tables tables = databaseController.getDatabase().getTables();

        for (int i = 0; i < tables.size(); i++) {

            ITable table = tables.getTable(i);

            table.setName(table.getName());
            table.setAlias(table.getAlias());

            table.setQualifiedName(TABLE_NAME_QUALIFIER + table.getName());

            //Seleciona o Banco de Dados
            PropertyBag propertyBag = new PropertyBag();
            if (Trusted != null) {
                propertyBag.put("Trusted_Connection", Trusted);
            }
            if (SERVERNAME != null) {
                propertyBag.put("Server Name", SERVERNAME);
            }
            if (CONNECTION_STRING != null) {
                propertyBag.put("Connection String", CONNECTION_STRING);
            }
            if (DATABASE_NAME != null) {
                propertyBag.put("Database Name", DATABASE_NAME);
            }
            if (CLASS_NAME != null) {
                propertyBag.put("Database Class Name", CLASS_NAME);
            }
            if (CONEXAO != null) {
                propertyBag.put("Server Type", CONEXAO);
            }
            if (URI != null) {
                propertyBag.put("URI", URI);
            }
            if (JDBC != null) {
                propertyBag.put("Use JDBC", JDBC);
            }
            if (DATABASE_DLL != null) {
                propertyBag.put("Database DLL", DATABASE_DLL);
            }
            if (DSN != null) {
                propertyBag.put("UseDSNProperties", DSN);
            }

            IConnectionInfo connectionInfo = table.getConnectionInfo();
            connectionInfo.setAttributes(propertyBag);

            connectionInfo.setUserName(DBUSERNAME);
            connectionInfo.setPassword(DBPASSWORD);
            connectionInfo.setKind(ConnectionInfoKind.SQL);

            table.setConnectionInfo(connectionInfo);

            databaseController.setTableLocation(table, tables.getTable(i));

        }

    }

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed

        this.valPedido = new BigDecimal(0);
        this.valPedidoSaldo = new BigDecimal(0);

        try {

            try {
                CarregarPedidos();
            } catch (SQLException ex) {
                Logger.getLogger(SEXP001scrConfPedidosExped.class.getName()).log(Level.SEVERE, null, ex);
            }
            pnlPedidos.repaint();
            pnlPedidos.revalidate();

        } catch (Exception ex) {
            Logger.getLogger(SEXP001scrConfPedidosExped.class.getName()).log(Level.SEVERE, null, ex);
        }

    }//GEN-LAST:event_jButton1ActionPerformed

private void btnImprimirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnImprimirActionPerformed
    Impressora imp = new Impressora();
    imp.imprimir(textoImpressao, "SGA - EXPEDIÇÃO - CONFERÊNCIA DE PEDIDOS", 9, 56);
}//GEN-LAST:event_btnImprimirActionPerformed

private void btnLocalizarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLocalizarActionPerformed
     boolean vOK = false;//GEN-LAST:event_btnLocalizarActionPerformed
        String nPedido = JOptionPane.showInputDialog(this, "Pedido N.:").toString();
        if (nPedido != null) {
            for (int i = 0; i < pnlPedidos.getComponentCount(); i++) {
                if (pnlPedidos.getComponent(i) instanceof JCheckBox) {
                    if (((JCheckBox) pnlPedidos.getComponent(i)).getName().trim().equals(nPedido.trim())) {
                        vOK = true;
                        if (((JCheckBox) pnlPedidos.getComponent(i)).isEnabled()) {
                            ((JCheckBox) pnlPedidos.getComponent(i)).setSelected(true);
                        } else {
                            JOptionPane.showMessageDialog(this, "Não foi possível selecionar este pedido, pois existem pedidos em atraso.", "Não permitido", JOptionPane.ERROR_MESSAGE);
                        }
                    }
                }
            }
            if (!vOK) {
                JOptionPane.showMessageDialog(this, "Não foi possível localizar o pedido", "Não Localizado", JOptionPane.ERROR_MESSAGE);
            }
        }

    }
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnImprimir;
    private javax.swing.JButton btnLocalizar;
    private javax.swing.ButtonGroup buttonGroup1;
    private javax.swing.JCheckBox cbxApontados;
    private javax.swing.JCheckBox cbxNaoApontados;
    private javax.swing.JCheckBox cbxQuebraRepres;
    private javax.swing.ButtonGroup gbtPedidos;
    private javax.swing.JButton jButton1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JSeparator jSeparator1;
    private javax.swing.JSeparator jSeparator2;
    private javax.swing.JLabel lblValorSaldo;
    private javax.swing.JLabel lblValorTotal;
    private javax.swing.JPanel pnlPedidos;
    // End of variables declaration//GEN-END:variables
}
