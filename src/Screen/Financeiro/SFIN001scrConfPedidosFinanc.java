/*
 * ScrConfPedidos.java
 *
 * Created on 22 de Junho de 2006, 10:54
 */

package Screen.Financeiro;

import API.sysVariaveis;
import Tabelas.tblAdianteCred;
import Tabelas.tblComissaoControle;
import Tabelas.tblCondPgto;
import Tabelas.tblPedidosItens;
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


/**
 *
 * @author  cmestre
 */
public class SFIN001scrConfPedidosFinanc extends javax.swing.JInternalFrame {
    
    //****************************************************************
    // Constantes
    private static int tamanho_nome_cliente = 25;
    private static String formato_numero_pedido = "000000";
    
    // Diferença de Tolerância no Financeiro (em Reais)
    private static int financeiro_tolerancia = 5; 
    
    // Situacao do Pedido
    private int bloqueia_conferencia = 20;
    
    private int num_pedido = 0;
    private boolean status = true;
    
    //*************************ScrScrConfPedidosFinanc************************

    private String codEmpresa = (new sysVariaveis()).getCodEmpresa();
    
    /** Creates new form ScrConfPedidos */
    public SFIN001scrConfPedidosFinanc() {
        initComponents();
    }
    
    private void CarregarPedidos() throws SQLException, ClassNotFoundException, IOException {
        
        // Controla existência de Pedidos em atraso de conferência, para exibir, no máximo, 10.
        boolean atraso = false;
        int contexibe = 0;
        Data data = new Data();
        
        // Limpa Pedidos
        pnlPedidos.removeAll();
        
        // Para controlar os pedidos já listados
        List ctrlpedido = new ArrayList();

        // Define a data de hoje
        Data dataHoje = new Data();
        dataHoje.setData(dataHoje.getDateSQL(dataHoje.getData(dataHoje.getLong(), "dd/MM/yyyy"), "dd/MM/yyyy"));
        
        // Para listar pedidos
        tblPedidosItens pedidositens = new tblPedidosItens();
        pedidositens.setFiltraDDPAntecipadoFinanc(codEmpresa);
        pedidositens.setOrder("pi.prz_entrega, num_pedido");

        // Controle de registros
        String txtPedido = new String();

        br.com.alberflex.model.dto.Pedido p = new br.com.alberflex.model.dto.Pedido();
        br.com.alberflex.model.dao.PedidoDAO pdao = new br.com.alberflex.model.dao.PedidoDAO();

        // Faz a seleção de Pedidos
        if (pedidositens.Buscar()) {
            
            // Cabeçalho de DDP
            JLabel lblDDP = new JLabel();
            lblDDP.setText("Pedidos DDP e Antecipados");
            lblDDP.setFont(new java.awt.Font("Verdana", 1, 10));
            lblDDP.setBackground(Color.white);
            lblDDP.setBorder(javax.swing.BorderFactory.createEmptyBorder(0, 0, 0, 0));
            lblDDP.setMaximumSize(new java.awt.Dimension(350, 20));
            lblDDP.setMinimumSize(new java.awt.Dimension(30, 20));
            pnlPedidos.add(lblDDP);
            
            JCheckBox[] rbtPedido = new JCheckBox[pedidositens.getRows()];
            
            for (int contreg = 0; contreg < pedidositens.getRows(); contreg++) {

                p.setNumPedido(Integer.toString(pedidositens.getInt("num_pedido")));

                data.setData(pedidositens.getTimestamp("pi.prz_entrega"));
                
                // Se item já foi listado pula para o próximo item
                if ( !ctrlpedido.contains(pedidositens.getInt("num_pedido")) ) {

                    // Adiciona no controle de lista para constar como já listado
                    ctrlpedido.add(pedidositens.getInt("num_pedido"));       
                    
                    txtPedido = new FormatarNumero().getValor(new Integer(pedidositens.getInt("num_pedido")), formato_numero_pedido);
                    txtPedido += " - ";
                    if ( pedidositens.getString("nom_cliente").trim().length() > tamanho_nome_cliente ) {
                        txtPedido += pedidositens.getString("nom_cliente").trim().substring(0, tamanho_nome_cliente);
                    } else {
                        txtPedido += pedidositens.getString("nom_cliente").trim();
                    }

                    txtPedido += " - ";
                    
                    // Soma Removida para aparecer apenas prz_entrega da ped_itens
                    // data.setData(data.getSomaDias(data.getDate(), 2));                    

                    txtPedido += (new Data()).getData(data.getLong(), "dd/MM/yyyy");
                    rbtPedido[ctrlpedido.size() - 1] = new JCheckBox();
                    rbtPedido[ctrlpedido.size() - 1].setFont(new java.awt.Font("Verdana", 0, 10));
                    rbtPedido[ctrlpedido.size() - 1].setBackground(Color.white);
                    rbtPedido[ctrlpedido.size() - 1].setText(txtPedido);
                    rbtPedido[ctrlpedido.size() - 1].setName((new Integer(pedidositens.getInt("num_pedido"))).toString());

                    contexibe++;
                    
                    // Desabilita pedidos bloqueados
                    if ( pedidositens.getString("ies_sit_pedido").equals("B") ) {
                        rbtPedido[ctrlpedido.size()-1].setEnabled(false);
                    }

                    p.setNumPedido(Integer.toString(pedidositens.getInt("num_pedido")));
                    p.setCodEmpresa(codEmpresa);
                    if (pdao.isPrioritario(p)) {
                        Font font = new Font("Verdana", Font.BOLD, 12);
                        rbtPedido[ctrlpedido.size() - 1].setBackground(new java.awt.Color(190, 190, 190));
                        rbtPedido[ctrlpedido.size() - 1].setFont(font);
                    }
                 
                    rbtPedido[ctrlpedido.size() - 1].setBorder(javax.swing.BorderFactory.createEmptyBorder(0, 0, 0, 0));
                    rbtPedido[ctrlpedido.size() - 1].setMargin(new java.awt.Insets(0, 0, 0, 0));
                    rbtPedido[ctrlpedido.size() - 1].setMaximumSize(new java.awt.Dimension(350, 20));
                    rbtPedido[ctrlpedido.size() - 1].setMinimumSize(new java.awt.Dimension(30, 20));
                    rbtPedido[ctrlpedido.size() - 1].setPreferredSize(new java.awt.Dimension(30, 20));
                    pnlPedidos.add(rbtPedido[ctrlpedido.size()-1]);
                    
                }
                pedidositens.Proximo();
            }
            
        }
        
        // Processar DDFs
        
        // Para listar pedidos        
        ctrlpedido.clear();
        pedidositens.Clear();
        pedidositens.setFiltraNoDDPAntecipadoFinanc(codEmpresa);
        pedidositens.setOrder("pi.prz_entrega, num_pedido");
        
        // Faz a seleção de Pedidos
        if ( pedidositens.Buscar() ) {

            // Cabeçalho de DDP
            JLabel lblDDF = new JLabel();
            lblDDF.setText("Outros Pedidos");
            lblDDF.setFont(new java.awt.Font("Verdana", 1, 10));
            lblDDF.setBackground(Color.white);
            lblDDF.setBorder(javax.swing.BorderFactory.createEmptyBorder(0, 0, 0, 0));
            lblDDF.setMaximumSize(new java.awt.Dimension(350, 20));
            lblDDF.setMinimumSize(new java.awt.Dimension(30, 20));
            pnlPedidos.add(lblDDF);
            
            JCheckBox[] rbtPedidoDDF = new JCheckBox[pedidositens.getRows()];            

            for ( int contreg=0; contreg < pedidositens.getRows(); contreg++ ) {

                p.setNumPedido(Integer.toString(pedidositens.getInt("num_pedido")));

                data.setData(pedidositens.getTimestamp("pi.prz_entrega"));

                // Verifica se pedido já foi listado, Se foi, cancela o processamento deste item
                if (!ctrlpedido.contains(pedidositens.getInt("num_pedido"))) {                    

                    // Adiciona no controle de lista
                    ctrlpedido.add(pedidositens.getInt("num_pedido"));

                    txtPedido = new FormatarNumero().getValor(new Integer(pedidositens.getInt("num_pedido")), formato_numero_pedido);
                    txtPedido += " - ";
                    if (pedidositens.getString("nom_cliente").trim().length() > tamanho_nome_cliente) {
                        txtPedido += pedidositens.getString("nom_cliente").trim().substring(0, tamanho_nome_cliente);
                    } else {
                        txtPedido += pedidositens.getString("nom_cliente").trim();
                    }
                    txtPedido += " - ";
                    
                    // Soma Removida para aparecer apenas prz_entrega da ped_itens
                    // data.setData(data.getSomaDias(data.getDate(), 7));                    
                    
                    txtPedido += (new Data()).getData(data.getLong(), "dd/MM/yyyy");

                    rbtPedidoDDF[ctrlpedido.size() - 1] = new JCheckBox();
                    rbtPedidoDDF[ctrlpedido.size() - 1].setFont(new java.awt.Font("Verdana", 0, 10));
                    rbtPedidoDDF[ctrlpedido.size() - 1].setBackground(Color.white);
                    rbtPedidoDDF[ctrlpedido.size() - 1].setText(txtPedido);
                    rbtPedidoDDF[ctrlpedido.size() - 1].setName((new Integer(pedidositens.getInt("num_pedido"))).toString());

                    contexibe++;

                    if (!sysVariaveis.getUserGrant("CONFPEDFINANC", "I") ) {
                        rbtPedidoDDF[ctrlpedido.size()-1].setEnabled(false);
                    }
                    
                    // Desabilita pedidos bloqueados
                    if ( pedidositens.getString("ies_sit_pedido").equals("B") ) {
                        rbtPedidoDDF[ctrlpedido.size()-1].setEnabled(false);
                    }

                    // Se pedido for prioridade, exibe em negrito e com cor diferente
                    p.setNumPedido(Integer.toString(pedidositens.getInt("num_pedido")));
                    p.setCodEmpresa(codEmpresa);
                    if (pdao.isPrioritario(p)) {
                        Font font = new Font("Verdana", Font.BOLD, 12);
                        rbtPedidoDDF[ctrlpedido.size() - 1].setBackground(new java.awt.Color(190, 190, 190));
                        rbtPedidoDDF[ctrlpedido.size() - 1].setFont(font);
                    }

                    rbtPedidoDDF[ctrlpedido.size() - 1].setBorder(javax.swing.BorderFactory.createEmptyBorder(0, 0, 0, 0));
                    rbtPedidoDDF[ctrlpedido.size() - 1].setMargin(new java.awt.Insets(0, 0, 0, 0));
                    rbtPedidoDDF[ctrlpedido.size() - 1].setMaximumSize(new java.awt.Dimension(350, 20));
                    rbtPedidoDDF[ctrlpedido.size() - 1].setMinimumSize(new java.awt.Dimension(30, 20));
                    rbtPedidoDDF[ctrlpedido.size() - 1].setPreferredSize(new java.awt.Dimension(30, 20));

                    pnlPedidos.add(rbtPedidoDDF[ctrlpedido.size() - 1]);

                }
                pedidositens.Proximo();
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

        gbtPedidos = new javax.swing.ButtonGroup();
        buttonGroup1 = new javax.swing.ButtonGroup();
        pmnPedidos = new javax.swing.JPopupMenu();
        pmiLocalizaPedido = new javax.swing.JMenuItem();
        jPanel1 = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        jScrollPane2 = new javax.swing.JScrollPane();
        pnlPedidos = new javax.swing.JPanel();
        jPanel3 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        txtHistorico = new javax.swing.JTextArea();
        jPanel4 = new javax.swing.JPanel();
        jButton1 = new javax.swing.JButton();
        btnAprovar = new javax.swing.JButton();

        pmnPedidos.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N

        pmiLocalizaPedido.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        pmiLocalizaPedido.setText("Localizar Pedido");
        pmiLocalizaPedido.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                pmiLocalizaPedidoActionPerformed(evt);
            }
        });
        pmnPedidos.add(pmiLocalizaPedido);

        setBackground(new java.awt.Color(255, 255, 255));
        setClosable(true);
        setTitle("SFIN001 - Conferência de Pedidos - Financeiro");
        setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        getContentPane().setLayout(null);

        jPanel1.setBackground(new java.awt.Color(208, 224, 246));
        jPanel1.setLayout(null);

        jPanel2.setBackground(new java.awt.Color(208, 224, 246));
        jPanel2.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        jPanel2.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        jPanel2.setLayout(null);

        jScrollPane2.setBackground(new java.awt.Color(255, 255, 255));
        jScrollPane2.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        jScrollPane2.setAutoscrolls(true);
        jScrollPane2.setComponentPopupMenu(pmnPedidos);

        pnlPedidos.setBackground(new java.awt.Color(255, 255, 255));
        pnlPedidos.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        pnlPedidos.setLayout(new javax.swing.BoxLayout(pnlPedidos, javax.swing.BoxLayout.Y_AXIS));
        jScrollPane2.setViewportView(pnlPedidos);

        jPanel2.add(jScrollPane2);
        jScrollPane2.setBounds(5, 5, 388, 208);

        jPanel1.add(jPanel2);
        jPanel2.setBounds(2, 2, 398, 218);

        jPanel3.setBackground(new java.awt.Color(208, 224, 246));
        jPanel3.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        jPanel3.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        jPanel3.setLayout(null);

        jScrollPane1.setBackground(new java.awt.Color(255, 255, 255));

        txtHistorico.setColumns(20);
        txtHistorico.setRows(5);
        jScrollPane1.setViewportView(txtHistorico);

        jPanel3.add(jScrollPane1);
        jScrollPane1.setBounds(5, 5, 388, 100);

        jPanel1.add(jPanel3);
        jPanel3.setBounds(2, 220, 398, 110);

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
        jButton1.setBounds(5, 5, 130, 20);

        btnAprovar.setBackground(new java.awt.Color(255, 255, 255));
        btnAprovar.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        btnAprovar.setText("Aprovar");
        btnAprovar.setToolTipText("Aprovar Pedidos");
        btnAprovar.setEnabled(false);
        btnAprovar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAprovarActionPerformed(evt);
            }
        });
        jPanel4.add(btnAprovar);
        btnAprovar.setBounds(5, 35, 130, 23);

        jPanel1.add(jPanel4);
        jPanel4.setBounds(400, 2, 140, 330);

        getContentPane().add(jPanel1);
        jPanel1.setBounds(0, 0, 550, 340);

        setBounds(0, 0, 551, 364);
    }// </editor-fold>//GEN-END:initComponents

private void btnAprovarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAprovarActionPerformed
    
    for ( int i=0; i < pnlPedidos.getComponentCount(); i++ ) {
        if ( pnlPedidos.getComponent(i) instanceof JCheckBox ) {
            if ( ((JCheckBox)pnlPedidos.getComponent(i)).isSelected() ) {
                
                // Recupera número do pedido selecionado em variável
                num_pedido = (new Integer(((JCheckBox)pnlPedidos.getComponent(i)).getName())).intValue();
                
                // Antes de aprovar deve verificar se há antecipado e pedir confirmação ao usuário
                status = ChkFinanceiro(num_pedido);
                
                if (status == true) {
                    (new tblComissaoControle()).setAprovadoFinanc(num_pedido, sysVariaveis.getUser(), codEmpresa);
                } else {
                    int result = JOptionPane.showConfirmDialog(this, "Deseja aprovar o Pedido " + num_pedido + "?", "Aprovar Pedido", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);
                    if (result == JOptionPane.YES_OPTION) {
                        (new tblComissaoControle()).setAprovadoFinanc(num_pedido, sysVariaveis.getUser(), codEmpresa);
                    } else {
                        JOptionPane.showMessageDialog(this, "O pedido " + num_pedido + " não foi aprovado!");
                    }
                }
                
            }
        }
    }
    
    btnAprovar.setEnabled(false);
    txtHistorico.setText("");
    JOptionPane.showMessageDialog(null, "Processo Finalizado", "Aviso!", JOptionPane.INFORMATION_MESSAGE);
}//GEN-LAST:event_btnAprovarActionPerformed

    private void pmiLocalizaPedidoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_pmiLocalizaPedidoActionPerformed
        boolean vOK = false;
        String nPedido = JOptionPane.showInputDialog(this, "Pedido N.:").toString();
        if ( nPedido != null ) {
            for ( int i=0; i < pnlPedidos.getComponentCount(); i++ ) {
                if ( pnlPedidos.getComponent(i) instanceof JCheckBox ) {
                    if ( ((JCheckBox)pnlPedidos.getComponent(i)).getName().trim().equals(nPedido.trim()) ) {
                        vOK = true;
                        if ( ((JCheckBox)pnlPedidos.getComponent(i)).isEnabled() ) {
                            ((JCheckBox)pnlPedidos.getComponent(i)).setSelected(true);
                        } else {
                            JOptionPane.showMessageDialog(this, "Não foi possível selecionar este pedido, pois existem pedidos em atraso.","Não permitido", JOptionPane.ERROR_MESSAGE);
                        }
                    }
                }
            }
            if ( !vOK ) JOptionPane.showMessageDialog(this, "Não foi possível localizar o pedido","Não Localizado", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_pmiLocalizaPedidoActionPerformed
      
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
            
            if ( codDB.equals("prd4") ) {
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
            } else if ( codDB.equals("prd5") ) {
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
            } else if ( codDB.equals("odbc-prd") ) {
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
                    if ( Trusted != null ) { propertyBag.put("Trusted_Connection", Trusted); }
                    if ( SERVERNAME!= null ) { propertyBag.put("Server Name", SERVERNAME); }
                    if ( CONNECTION_STRING != null ) { propertyBag.put("Connection String", CONNECTION_STRING); }
                    if ( DATABASE_NAME != null ) { propertyBag.put("Database Name", DATABASE_NAME); }
                    if ( CLASS_NAME != null ) { propertyBag.put("Database Class Name", CLASS_NAME); }
                    if ( CONEXAO != null ) { propertyBag.put("Server Type", CONEXAO); }
                    if ( URI != null ) { propertyBag.put("URI", URI); }
                    if ( JDBC != null ) { propertyBag.put("Use JDBC", JDBC); }
                    if ( DATABASE_DLL != null ) { propertyBag.put("Database DLL", DATABASE_DLL); } 
                    if ( DSN != null ) { propertyBag.put("UseDSNProperties", DSN); }
                    
                    IConnectionInfo connectionInfo = table.getConnectionInfo();
                    connectionInfo.setAttributes(propertyBag);

                    connectionInfo.setUserName(DBUSERNAME);
                    connectionInfo.setPassword(DBPASSWORD);
                    connectionInfo.setKind(ConnectionInfoKind.SQL);

                    table.setConnectionInfo(connectionInfo);
                    
                    databaseController.setTableLocation(table, tables.getTable(i));
                    
            }

    }
    
    private boolean ChkFinanceiro(int pedido) {
        String situacao = "Condições de Pagamento - OK";
        boolean chk_status = true;
        FormatarNumero fmt = new FormatarNumero();
        
        // Localizando Pedido
        tblPedidosItens ped = new tblPedidosItens();
        ped.Filtrar(pedido, codEmpresa);
        
        if ( ped.Buscar() ) {
            // Localiza a Condição de Pagto.
            tblCondPgto cndpgto = new tblCondPgto();
            cndpgto.Filtrar( ped.getInt("cod_cnd_pgto") );
            
            if ( cndpgto.Buscar() ) {
                if (  ped.getInt("cod_cnd_pgto") != 999 ) {
                    tblAdianteCred adt = new tblAdianteCred();

                    // Verifica se tem sinal
                    for ( int versinal = 0; versinal < cndpgto.getRows(); versinal++ ){
                        if ( cndpgto.getInt("qtd_dias_sd") == 0 ) {
                            if ( ped.getBigDecimal("vr_total").multiply(cndpgto.getBigDecimal("pct_valor_liquido").divide(new BigDecimal(100))).subtract(adt.getValor(ped.getString("cod_cliente"), ped.getInt("num_pedido"), codEmpresa)).abs().doubleValue() > (new BigDecimal(financeiro_tolerancia)).doubleValue() ) {
                                situacao = "Valor de Antecipado Divergente - Valor Procurado = " + fmt.getMoeda(ped.getBigDecimal("vr_total").multiply(cndpgto.getBigDecimal("pct_valor_liquido").divide(new BigDecimal(100))));
                                chk_status = false;
                            }
                        }
                    }
                }
            } else {
                situacao = "Não foi possível localizar a condio de pagamento do pedido.";
                chk_status = false;
            }
        } else {
            situacao = "Não foi possível localizar o controle financeiro do pedido.";
            chk_status = false;
        }
        if (chk_status == false) {
            JOptionPane.showMessageDialog(this, situacao + " - Pedido " + pedido);
        }
        return chk_status;
    }
    
    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed

        if ( sysVariaveis.getUserGrant("CONFPEDFINANC", "A") ) {
            btnAprovar.setEnabled(true);
        } else {
            btnAprovar.setEnabled(false);
        }
        
        txtHistorico.setText("");
        try {
            CarregarPedidos();

        } catch (SQLException ex) {
            Logger.getLogger(SFIN001scrConfPedidosFinanc.class.getName()).log(Level.SEVERE, null, ex);
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(SFIN001scrConfPedidosFinanc.class.getName()).log(Level.SEVERE, null, ex);
        } catch (IOException ex) {
            Logger.getLogger(SFIN001scrConfPedidosFinanc.class.getName()).log(Level.SEVERE, null, ex);
        }
        
        pnlPedidos.repaint();
        pnlPedidos.revalidate();
        
    }//GEN-LAST:event_jButton1ActionPerformed
    
    
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAprovar;
    private javax.swing.ButtonGroup buttonGroup1;
    private javax.swing.ButtonGroup gbtPedidos;
    private javax.swing.JButton jButton1;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JMenuItem pmiLocalizaPedido;
    private javax.swing.JPopupMenu pmnPedidos;
    private javax.swing.JPanel pnlPedidos;
    private javax.swing.JTextArea txtHistorico;
    // End of variables declaration//GEN-END:variables
    
}
