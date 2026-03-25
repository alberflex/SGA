/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package Screen.Gerencial;

import API.sysVariaveis;
import br.com.alberflex.model.thread.ThrCarregarListaAtividades;
import br.com.alberflex.model.dao.SolAtividadesControleDAO;
import br.com.alberflex.model.dao.SolAtividadesGruposDAO;
import br.com.alberflex.model.dao.SolAtividadesUsuariosDAO;
import br.com.alberflex.model.dto.SolAtividadesControle;
import br.com.alberflex.model.dto.SolAtividadesGrupos;
import br.com.alberflex.model.dto.SolAtividadesUsuarios;
import com.crystaldecisions.reports.sdk.DatabaseController;
import com.crystaldecisions.reports.sdk.ISubreportClientDocument;
import com.crystaldecisions.reports.sdk.ParameterFieldController;
import com.crystaldecisions.reports.sdk.ReportClientDocument;
import com.crystaldecisions.sdk.occa.report.data.ConnectionInfoKind;
import com.crystaldecisions.sdk.occa.report.data.IConnectionInfo;
import com.crystaldecisions.sdk.occa.report.data.ITable;
import com.crystaldecisions.sdk.occa.report.data.Tables;
import com.crystaldecisions.sdk.occa.report.lib.IStrings;
import com.crystaldecisions.sdk.occa.report.lib.PropertyBag;
import com.crystaldecisions.sdk.occa.report.lib.ReportSDKException;
import java.io.File;
import java.io.FileInputStream;
import java.util.Date;
import java.util.LinkedList;
import java.util.List;
import java.util.Observable;
import java.util.Observer;
import java.util.Properties;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JCheckBox;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import util.Crypt;
import util.Data;

/**
 *
 * @author fveloso
 */
public class SGER007scrAnaliseAtividades extends javax.swing.JInternalFrame implements Observer {

    private DefaultTableModel dtm;
    private Thread thrAtividades;
    private ThrCarregarListaAtividades carAtividades;

    /**
     * Creates new form SGER007scrAnaliseAtividades
     */
    public SGER007scrAnaliseAtividades() {
        dtm = new DefaultTableModel();
        initComponents();
        Data data = new Data();
        dtcData.setDate(data.getDate());

        dtm = (DefaultTableModel) tblAtividades.getModel();
        carregarGrupos();
    }

    private void startThread() {
        List<String> usuarios = new LinkedList<String>();
        for (int i = 1; i < pnlEquipe.getComponentCount(); i++) {
            if (((JCheckBox) pnlEquipe.getComponent(i)).isSelected()) {
                usuarios.add(((JCheckBox) pnlEquipe.getComponent(i)).getName());
            }
        }

        dtm.setRowCount(0);

        if (thrAtividades != null) {
            carAtividades.shutdown();
            while ( carAtividades.isAtivo() ) {
            }
        }
        
        if (usuarios.size() > 0) {
            carAtividades = new ThrCarregarListaAtividades(this, usuarios, rbtTodos.isSelected() ? SolAtividadesControleDAO.LISTARTODOS : SolAtividadesControleDAO.LISTARATUAL, dtcData.getDate());
            thrAtividades = new Thread(carAtividades);
            thrAtividades.start();
        }

        repaint();
    }

    private void carregarGrupos() {
        //Remover Componentes
        for (int i = pnlGrupos.getComponentCount() - 1; i > 0; i--) {
            pnlGrupos.remove(i);
        }

        //incluir componentes;
        List<SolAtividadesGrupos> grupos = new LinkedList<SolAtividadesGrupos>();
        grupos = (new SolAtividadesGruposDAO()).getGrupos();

        for (int i = 0; i < grupos.size(); i++) {
            JCheckBox chk = new JCheckBox();
            chk.setFont(new java.awt.Font("Verdana", 0, 10));
            chk.setText(grupos.get(i).getDenGrupo());
            chk.setName(grupos.get(i).getCodGrupo());
            chk.addActionListener(new java.awt.event.ActionListener() {
                public void actionPerformed(java.awt.event.ActionEvent evt) {
                    gruposActionPerformed(evt);
                }
            });

            pnlGrupos.add(chk);
        }
        revalidate();
        repaint();
    }

    private void gruposActionPerformed(java.awt.event.ActionEvent evt) {
        carregarEquipe();
    }

    private void equipeActionPerformed(java.awt.event.ActionEvent evt) {
        startThread();
    }

    private void carregarEquipe() {
        //Remover Componentes
        for (int i = pnlEquipe.getComponentCount() - 1; i > 0; i--) {
            pnlEquipe.remove(i);
        }

        //Grupos selecionados
        List<String> lstGrupos = new LinkedList<String>();
        for (int i = 1; i < pnlGrupos.getComponentCount(); i++) {
            if (((JCheckBox) pnlGrupos.getComponent(i)).isSelected()) {
                lstGrupos.add(((JCheckBox) pnlGrupos.getComponent(i)).getName());
            }
        }

        if (lstGrupos.size() > 0) {
            //incluir componentes;
            List<SolAtividadesUsuarios> usuarios = new LinkedList<SolAtividadesUsuarios>();
            usuarios = (new SolAtividadesUsuariosDAO()).getUsuarios(lstGrupos);

            for (int i = 0; i < usuarios.size(); i++) {
                JCheckBox chk = new JCheckBox();
                chk.setFont(new java.awt.Font("Verdana", 0, 10));
                chk.setText(usuarios.get(i).getCodUsuario() + " - " + usuarios.get(i).getNomUsuario());
                chk.setName(usuarios.get(i).getCodUsuario());
                chk.setSelected(true);
                chk.addActionListener(new java.awt.event.ActionListener() {
                    public void actionPerformed(java.awt.event.ActionEvent evt) {
                        equipeActionPerformed(evt);
                    }
                });

                pnlEquipe.add(chk);
            }
        }
        revalidate();
        repaint();
        startThread();

    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        grpBtnTipoListagem = new javax.swing.ButtonGroup();
        jScrollPane1 = new javax.swing.JScrollPane();
        pnlGrupos = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jScrollPane2 = new javax.swing.JScrollPane();
        pnlEquipe = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        jScrollPane5 = new javax.swing.JScrollPane();
        jPanel2 = new javax.swing.JPanel();
        jPanel3 = new javax.swing.JPanel();
        rbtUltima = new javax.swing.JRadioButton();
        rbtTodos = new javax.swing.JRadioButton();
        jPanel4 = new javax.swing.JPanel();
        dtcData = new com.toedter.calendar.JDateChooser();
        jScrollPane6 = new javax.swing.JScrollPane();
        jPanel5 = new javax.swing.JPanel();
        jButton1 = new javax.swing.JButton();
        jScrollPane4 = new javax.swing.JScrollPane();
        tblAtividades = new javax.swing.JTable();

        setClosable(true);
        setTitle("Controle de Atividades");
        addInternalFrameListener(new javax.swing.event.InternalFrameListener() {
            public void internalFrameActivated(javax.swing.event.InternalFrameEvent evt) {
            }
            public void internalFrameClosed(javax.swing.event.InternalFrameEvent evt) {
            }
            public void internalFrameClosing(javax.swing.event.InternalFrameEvent evt) {
                formInternalFrameClosing(evt);
            }
            public void internalFrameDeactivated(javax.swing.event.InternalFrameEvent evt) {
            }
            public void internalFrameDeiconified(javax.swing.event.InternalFrameEvent evt) {
            }
            public void internalFrameIconified(javax.swing.event.InternalFrameEvent evt) {
            }
            public void internalFrameOpened(javax.swing.event.InternalFrameEvent evt) {
            }
        });
        getContentPane().setLayout(null);

        pnlGrupos.setBackground(new java.awt.Color(255, 255, 255));
        pnlGrupos.setAutoscrolls(true);
        pnlGrupos.setLayout(new javax.swing.BoxLayout(pnlGrupos, javax.swing.BoxLayout.Y_AXIS));

        jLabel1.setFont(new java.awt.Font("Verdana", 1, 10)); // NOI18N
        jLabel1.setText("Grupos");
        pnlGrupos.add(jLabel1);

        jScrollPane1.setViewportView(pnlGrupos);

        getContentPane().add(jScrollPane1);
        jScrollPane1.setBounds(0, 0, 350, 90);

        pnlEquipe.setBackground(new java.awt.Color(255, 255, 255));
        pnlEquipe.setLayout(new javax.swing.BoxLayout(pnlEquipe, javax.swing.BoxLayout.Y_AXIS));

        jLabel2.setFont(new java.awt.Font("Verdana", 1, 10)); // NOI18N
        jLabel2.setText("Equipe");
        pnlEquipe.add(jLabel2);

        jScrollPane2.setViewportView(pnlEquipe);

        getContentPane().add(jScrollPane2);
        jScrollPane2.setBounds(350, 0, 380, 90);

        jPanel2.setBackground(new java.awt.Color(255, 255, 255));
        jPanel2.setLayout(null);

        jPanel3.setBackground(new java.awt.Color(255, 255, 255));
        jPanel3.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Listar Atividade", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Verdana", 0, 10))); // NOI18N
        jPanel3.setLayout(null);

        rbtUltima.setBackground(new java.awt.Color(255, 255, 255));
        grpBtnTipoListagem.add(rbtUltima);
        rbtUltima.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        rbtUltima.setSelected(true);
        rbtUltima.setText("Atual");
        rbtUltima.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                rbtUltimaActionPerformed(evt);
            }
        });
        jPanel3.add(rbtUltima);
        rbtUltima.setBounds(10, 20, 100, 23);

        rbtTodos.setBackground(new java.awt.Color(255, 255, 255));
        grpBtnTipoListagem.add(rbtTodos);
        rbtTodos.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        rbtTodos.setText("Todas");
        rbtTodos.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                rbtTodosActionPerformed(evt);
            }
        });
        jPanel3.add(rbtTodos);
        rbtTodos.setBounds(10, 40, 90, 23);

        jPanel2.add(jPanel3);
        jPanel3.setBounds(10, 10, 120, 70);

        jPanel4.setBackground(new java.awt.Color(255, 255, 255));
        jPanel4.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Data", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Verdana", 0, 10))); // NOI18N
        jPanel4.setLayout(null);

        dtcData.setEnabled(false);
        dtcData.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        dtcData.addPropertyChangeListener(new java.beans.PropertyChangeListener() {
            public void propertyChange(java.beans.PropertyChangeEvent evt) {
                dtcDataPropertyChange(evt);
            }
        });
        jPanel4.add(dtcData);
        dtcData.setBounds(10, 25, 150, 20);

        jPanel2.add(jPanel4);
        jPanel4.setBounds(140, 10, 170, 70);

        jScrollPane5.setViewportView(jPanel2);

        getContentPane().add(jScrollPane5);
        jScrollPane5.setBounds(730, 0, 320, 90);

        jPanel5.setBackground(new java.awt.Color(255, 255, 255));
        jPanel5.setLayout(new java.awt.BorderLayout());

        jButton1.setBackground(new java.awt.Color(255, 255, 255));
        jButton1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/9629_32x32.png"))); // NOI18N
        jButton1.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        jButton1.setBorderPainted(false);
        jButton1.setContentAreaFilled(false);
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });
        jPanel5.add(jButton1, java.awt.BorderLayout.CENTER);

        jScrollPane6.setViewportView(jPanel5);

        getContentPane().add(jScrollPane6);
        jScrollPane6.setBounds(1050, 0, 90, 90);

        jScrollPane4.setBackground(new java.awt.Color(255, 255, 255));

        tblAtividades.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        tblAtividades.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Usuário", "Início", "Atualizado/Finalizado", "Tempo (min.)", "Atividade"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tblAtividades.setAutoResizeMode(javax.swing.JTable.AUTO_RESIZE_OFF);
        tblAtividades.setColumnSelectionAllowed(true);
        tblAtividades.getTableHeader().setReorderingAllowed(false);
        jScrollPane4.setViewportView(tblAtividades);
        tblAtividades.getColumnModel().getSelectionModel().setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        tblAtividades.getColumnModel().getColumn(0).setMinWidth(20);
        tblAtividades.getColumnModel().getColumn(0).setPreferredWidth(100);
        tblAtividades.getColumnModel().getColumn(0).setMaxWidth(200);
        tblAtividades.getColumnModel().getColumn(1).setMinWidth(50);
        tblAtividades.getColumnModel().getColumn(1).setPreferredWidth(150);
        tblAtividades.getColumnModel().getColumn(1).setMaxWidth(200);
        tblAtividades.getColumnModel().getColumn(2).setMinWidth(50);
        tblAtividades.getColumnModel().getColumn(2).setPreferredWidth(150);
        tblAtividades.getColumnModel().getColumn(2).setMaxWidth(150);
        tblAtividades.getColumnModel().getColumn(3).setMinWidth(30);
        tblAtividades.getColumnModel().getColumn(3).setPreferredWidth(100);
        tblAtividades.getColumnModel().getColumn(3).setMaxWidth(150);
        tblAtividades.getColumnModel().getColumn(4).setMinWidth(50);
        tblAtividades.getColumnModel().getColumn(4).setPreferredWidth(620);
        tblAtividades.getColumnModel().getColumn(4).setMaxWidth(1000);

        getContentPane().add(jScrollPane4);
        jScrollPane4.setBounds(0, 89, 1140, 440);

        setBounds(10, 10, 1156, 562);
    }// </editor-fold>//GEN-END:initComponents

    private void rbtTodosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_rbtTodosActionPerformed
        dtcData.setEnabled(true);
        startThread();
    }//GEN-LAST:event_rbtTodosActionPerformed

    private void rbtUltimaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_rbtUltimaActionPerformed
        dtcData.setDate((new Data()).getDate());
        dtcData.setEnabled(false);
        startThread();
    }//GEN-LAST:event_rbtUltimaActionPerformed

    private void formInternalFrameClosing(javax.swing.event.InternalFrameEvent evt) {//GEN-FIRST:event_formInternalFrameClosing
        carAtividades.shutdown();
    }//GEN-LAST:event_formInternalFrameClosing

    private void dtcDataPropertyChange(java.beans.PropertyChangeEvent evt) {//GEN-FIRST:event_dtcDataPropertyChange
        startThread();
    }//GEN-LAST:event_dtcDataPropertyChange

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        JOptionPane.showMessageDialog(null, "Este processamento demorará alguns segundos.");
        try {
            ReportClientDocument rcd = new ReportClientDocument();

            rcd.open("L:\\Relatorio\\Crystal\\GER0007_Analise_de_Atividades.rpt", 0);

            switch_tables(rcd.getDatabaseController(), sysVariaveis.getSID());

            IStrings subreportNames = rcd.getSubreportController().getSubreportNames();
            for (int i = 0; i < subreportNames.size(); i++) {
                ISubreportClientDocument subreportClientDoc = rcd.getSubreportController().getSubreport(subreportNames.getString(i));
                switch_tables(subreportClientDoc.getDatabaseController(), sysVariaveis.getSID());
            }

            // Parâmetros
            ParameterFieldController pfc = rcd.getDataDefController().getParameterFieldController();
            pfc.setCurrentValue("", "Data", dtcData.getDate());
            pfc.setCurrentValue("", "supervisor", sysVariaveis.getUser());

            new API.ReportViewerFrame(rcd);

        } catch (Exception exp) {
            exp.printStackTrace();
        }

    }//GEN-LAST:event_jButton1ActionPerformed
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private com.toedter.calendar.JDateChooser dtcData;
    private javax.swing.ButtonGroup grpBtnTipoListagem;
    private javax.swing.JButton jButton1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane4;
    private javax.swing.JScrollPane jScrollPane5;
    private javax.swing.JScrollPane jScrollPane6;
    private javax.swing.JPanel pnlEquipe;
    private javax.swing.JPanel pnlGrupos;
    private javax.swing.JRadioButton rbtTodos;
    private javax.swing.JRadioButton rbtUltima;
    private javax.swing.JTable tblAtividades;
    // End of variables declaration//GEN-END:variables

    @Override
    public void update(Observable o, Object arg) {
        if (arg instanceof List) {
            dtm.setRowCount(0);
            for (int i = 0; i < ((List<SolAtividadesControle>) arg).size(); i++) {
                SolAtividadesControle ativ = ((List<SolAtividadesControle>) arg).get(i);
                Data data = new Data();
                dtm.addRow(new Object[]{
                            ativ.getCodUsuario(),
                            data.getData(ativ.getDataHoraIni().getTime(), "dd/MM/yyyy HH:mm:ss"),
                            data.getData(ativ.getDataHoraFim() == null ? ativ.getDataHoraAtu().getTime() : ativ.getDataHoraFim().getTime(), "dd/MM/yyyy HH:mm:ss"),
                            (int) ativ.getTempo() / 1000 / 60,
                            ativ.getDescricao()
                        });
            }
            repaint();
        }
    }

    public static void switch_tables(DatabaseController databaseController, String codDB) throws ReportSDKException {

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
            ex.printStackTrace();
        }

        if (codDB.equals("tst")) {
            TABLE_NAME_QUALIFIER = "";
            DBUSERNAME = props.getProperty("userL4");
            DBPASSWORD = crypt.decrypt(props.getProperty("passwordL4"));
            SERVERNAME = props.getProperty("serverL4");
            CONEXAO = "JDBC (JNDI)";
            CONNECTION_STRING = "Use JDBC=b(true);Connection URL=s(jdbc:oracle:thin:@192.168.7.230:1521:tst);Database Class Name=s(oracle.jdbc.driver.OracleDriver);Server=s(192.168.7.230);User ID=s(logix);Password=;Trusted_Connection=b(false);JDBC Connection String=s(!oracle.jdbc.driver.OracleDriver!jdbc:oracle:thin:{userid}/{password}@192.168.7.230:1521:tst)";
            DATABASE_NAME = "tst";
            URI = "!oracle.jdbc.driver.OracleDriver!jdbc:oracle:thin:{userid}/{password}@192.168.7.230:1521:tst";
            JDBC = "true";
            Trusted = "false";
            CLASS_NAME = "oracle.jdbc.driver.OracleDriver";
        } else {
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
}
