package br.com.alberflex.dba;

import API.sysVariaveis;
import br.com.alberflex.util.Crypt;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Properties;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author cmestre
 */
public class DataBase {

    private static String porta = "";
    private static String tipo = "";
    private static String banco = "";
    private static String servidor = "";
    private static String usuario = "";
    private static String senha = "";
    private static String senhaCriptog = "";
    private static String url = "";
    private static Connection cx = null;

    public static Connection getMySQLConnection() throws SQLException, ClassNotFoundException {
        if (cx == null) {
            Class.forName("com.mysql.jdbc.Driver");
            return DriverManager.getConnection("jdbc:mysql://localhost/teste", "root", "");
        }
        return cx;
    }
    
    public static Connection getOracleConnection(String base) throws SQLException, ClassNotFoundException, FileNotFoundException, IOException {

        if (cx == null) {
            boolean debug = false;
            //Connection link = null;

            // Objeto de criptografia
            Crypt crypt = new Crypt();

            // Recupera arquivo de propriedades de conexão
            File file = new File("database.properties");
            Properties props = new Properties();
            FileInputStream fis = new FileInputStream(file);
            props.load(fis);
            fis.close();

            // Seta variáveis de acordo com o banco selecionado
            if (base.equals("tst")) {
                usuario = props.getProperty("userL4");
                senhaCriptog = props.getProperty("passwordL4");
                servidor = props.getProperty("serverL4");
                banco = props.getProperty("databaseL4");
                tipo = props.getProperty("typeL4");
                porta = props.getProperty("portL4");
            } else {
                usuario = props.getProperty("userL5");
                senhaCriptog = props.getProperty("passwordL5");
                servidor = props.getProperty("serverL5");
                banco = props.getProperty("databaseL5");
                tipo = props.getProperty("typeL5");
                porta = props.getProperty("portL5");
            }

            if (tipo.equals("oracle")) {
                url = "jdbc:oracle:thin:@" + servidor + ":" + porta + ":" + banco;
            }

            if (debug) {
                System.out.println("Usuário: " + usuario);
                System.out.println("Senha: " + senhaCriptog);
                System.out.println("Senha (hash): " + crypt.encrypt(senhaCriptog));
                System.out.println("Servidor: " + servidor);
                System.out.println("Banco: " + banco);
                System.out.println("Tipo: " + tipo);
                System.out.println("Porta: " + porta);
            }

            senha = crypt.decrypt(senhaCriptog);
            Class.forName("oracle.jdbc.driver.OracleDriver");
            cx = DriverManager.getConnection(url, usuario, senha);
            cx.setAutoCommit(true);
            
            ResultSet rs = cx.prepareStatement("select SYS_CONTEXT('USERENV','SID') \"SID\" from dual").executeQuery();
            rs.next();
            System.out.println("Sessao (SID): " + rs.getString("SID"));
            
            // Buscar id sessão
            rs = cx.prepareStatement("SELECT  SYS_CONTEXT('USERENV','SESSIONID') \"SESSIONID\" FROM DUAL").executeQuery();
            rs.next();
            sysVariaveis.setSessionId(rs.getLong("SESSIONID"));
            
            rs.close();

        }

        return cx;

    }

    public static Connection getHelpdeskConnection() throws ClassNotFoundException, SQLException, FileNotFoundException, IOException {
        Connection con = null;
        if (con == null) {
            // Inicializa variáveis
            String driver = "com.mysql.jdbc.Driver";
            String url = "jdbc:mysql://192.168.12.3:3306/helpdesk";
            String user;
            String password;

            // Carrega arquivo com dados de conexão
            File file = new File("helpdeskdb.properties");
            Properties props = new Properties();
            FileInputStream fis = new FileInputStream(file);
            props.load(fis);
            fis.close();

            // Atribui dados à variáveis da aplicação
            Crypt crypt = new Crypt();
            user = props.getProperty("user");
            password = props.getProperty("password");
            password = crypt.decrypt(password);

            Class.forName(driver);
            con = DriverManager.getConnection(url, user, password);
        }
        return con;
    }

    public static Connection getLocalHelpdeskConnection() throws ClassNotFoundException, SQLException, FileNotFoundException, IOException {
        Connection con = null;
        if (con == null) {
            // Inicializa variáveis
            String driver = "com.mysql.jdbc.Driver";
            String url = "jdbc:mysql://localhost:3306/helpdesk";
            String user;
            String password;

            // Atribui dados à variáveis da aplicação
            user = "root";
            password = "";

            Class.forName(driver);
            con = DriverManager.getConnection(url, user, password);
        }
        return con;
    }

    public Statement getOracleStatement() throws ClassNotFoundException, FileNotFoundException, IOException, SQLException {
        return getOracleConnection(sysVariaveis.getSID()).createStatement();
    }

    public static PreparedStatement getOraclePreparedStatement(String sql) throws ClassNotFoundException, FileNotFoundException, IOException, SQLException {
        return getOracleConnection(sysVariaveis.getSID()).prepareStatement(sql);
    }

    public PreparedStatement getOraclePreparedCall(String sql) throws ClassNotFoundException, FileNotFoundException, IOException, SQLException {
        return getOracleConnection(sysVariaveis.getSID()).prepareCall(sql);
    }

    public void closeAll() throws SQLException {
        if (cx != null) {
            cx.close();
        }
    }
    
    public static Connection getConexao(){
        
        Connection con = null;
        try {
            con = DataBase.getOracleConnection(banco);
        } catch (SQLException ex) {
            Logger.getLogger(DataBase.class.getName()).log(Level.SEVERE, null, ex);
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(DataBase.class.getName()).log(Level.SEVERE, null, ex);
        } catch (IOException ex) {
            Logger.getLogger(DataBase.class.getName()).log(Level.SEVERE, null, ex);
        }
        
        return con;
        
    }

    public Object getConnection() {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }
    
}
