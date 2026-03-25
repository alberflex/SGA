package API;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Hashtable;
import java.util.List;
import util.Xml;

public class sysVariaveis {

    public static final String VERSAO = "16.14.00";
    private static Hashtable Erros;
    private static String user = null;
    private static String codEmpresa = null;
    private static String sid = null;
    private static Hashtable privilegio = new Hashtable();
    private static boolean procTabConf;
    private static int prazoPedidoNormal;
    private static int prazoPedidoEspecial;
    private static float markupCompradosPecas;
    private static float markupCompradosOutros;
    private static String dbUser;
    private static String dbPassworld;
    private static String dbServer;
    private static String dbPorta;
    private static BigDecimal percDifToleraReceb;
    private static long sessionId;
    private static int diasBloqDDP;

    public static int getDiasBloqDDP() {
        return diasBloqDDP;
    }

    public static void setDiasBloqDDP(int diasBloqDDP) {
        sysVariaveis.diasBloqDDP = diasBloqDDP;
    }
    
    
    
    //public static final String FILE_SERVER = "192.168.7.249";
    private static String fileServer; // Armazena caminho do file server - vbignardi 16/09/2020.
    
    private static List represFabrica; // Retorna os representantes direto fábrica - vbignardi 16/09/2020.
    
    public sysVariaveis() {
        try {
            Erros = new Hashtable();
            Erros.clear();
            Xml xml = new Xml("erros.xml", "erro");
            Erros.put(xml.LerRegistro("codigo").trim(), xml.LerRegistro("descricao").trim());
            while (xml.ProxRegistro()) {
                Erros.put(xml.LerRegistro("codigo").trim(), xml.LerRegistro("descricao").trim());
            }
        } catch (Exception exp) {
            exp.printStackTrace();
        }
    }

    public static String getErro(String codErro) {
        if (codErro == null) {
            return null;
        }
        return (String) Erros.get(codErro.trim());
    }

    public static float getMarkupCompradosOutros() {
        return markupCompradosOutros;
    }

    public static void setMarkupCompradosOutros(float markupCompradosOutros) {
        sysVariaveis.markupCompradosOutros = markupCompradosOutros;
    }

    public static float getMarkupCompradosPecas() {
        return markupCompradosPecas;
    }

    public static void setMarkupCompradosPecas(float markupCompradosPecas) {
        sysVariaveis.markupCompradosPecas = markupCompradosPecas;
    }

    public static String getCodEmpresa() {
        return codEmpresa;
    }

    public static void setCodEmpresa(String empresa) {
        codEmpresa = empresa;
    }

    public void setUser(String usuario) {
        user = usuario;
    }

    public static String getUser() {
        return user;
    }

    public static int getPrazoPedidoEspecial() {
        return prazoPedidoEspecial;
    }

    public static void setPrazoPedidoEspecial(int prazoPedidoEspecial) {
        sysVariaveis.prazoPedidoEspecial = prazoPedidoEspecial;
    }

    public static int getPrazoPedidoNormal() {
        return prazoPedidoNormal;
    }

    public static void setPrazoPedidoNormal(int prazoPedidoNormal) {
        sysVariaveis.prazoPedidoNormal = prazoPedidoNormal;
    }

    public void setSID(String SID) {
        if ((!SID.equals(sid)) && sid != null) {
        }
        sid = SID;
    }

    public static String getSID() {
        return sid;
    }

    public void setUserGrant(String rotina, int nivel) {
        if (privilegio.containsKey(rotina)) {
            privilegio.remove(rotina);
        }
        privilegio.put(rotina, (new Integer(nivel)));
    }

    public static int getUserGrant(String rotina) {
        int res = 0;

        if (privilegio.containsKey("ADMIN")) {
            res = 15;
        } else {
            if (privilegio.containsKey(rotina)) {
                res = ((Integer) privilegio.get(rotina)).intValue();
            }
        }
        return res;
    }

    public static boolean getUserGrant(String rotina, String Operacao_C_A_E_I) {
        int valor = 0;
        List ctrlPriv = new ArrayList();

        if (privilegio.containsKey("ADMIN")) {
            ctrlPriv.add("I");
            ctrlPriv.add("E");
            ctrlPriv.add("A");
            ctrlPriv.add("C");
        } else {
            if (privilegio.containsKey(rotina)) {
                valor = ((Integer) privilegio.get(rotina)).intValue();
                if (valor >= 8) {
                    ctrlPriv.add("I");
                    valor -= 8;
                }
                if (valor >= 4) {
                    ctrlPriv.add("E");
                    valor -= 4;
                }
                if (valor >= 2) {
                    ctrlPriv.add("A");
                    valor -= 2;
                }
                if (valor >= 1) {
                    ctrlPriv.add("C");
                    valor -= 1;
                }
            }
        }
        return (ctrlPriv.contains(Operacao_C_A_E_I.toUpperCase()));
    }

    public static void setProcTabConf(boolean status) {
        procTabConf = status;
    }

    public static boolean getProcTabConf() {
        return procTabConf;
    }

    public static String getDbPorta() {
        return dbPorta;
    }

    public static void setDbPorta(String dbPorta) {
        sysVariaveis.dbPorta = dbPorta;
    }

    public static String getDbServer() {
        return dbServer;
    }

    public static void setDbServer(String dbServer) {
        sysVariaveis.dbServer = dbServer;
    }

    public static String getDbPassworld() {
        return dbPassworld;
    }

    public static void setDbPassworld(String dbPassworld) {
        sysVariaveis.dbPassworld = dbPassworld;
    }

    public static String getDbUser() {
        return dbUser;
    }

    public static void setDbUser(String dbUser) {
        sysVariaveis.dbUser = dbUser;
    }
    
    public static String getSid() {
        return sid;
    }

    public static void setSid(String sid) {
        sysVariaveis.sid = sid;
    }

    public static BigDecimal getPercDifToleraReceb() {
        return percDifToleraReceb;
    }

    public static void setPercDifToleraReceb(BigDecimal percDifToleraReceb) {
        sysVariaveis.percDifToleraReceb = percDifToleraReceb;
    }
    
    public static long getSessionId() {
        return sessionId;
    }

    public static void setSessionId(long sessionId) {
        sysVariaveis.sessionId = sessionId;
    }
    
    // Adicionado - vbignardi 16/09/2020.
    public static String getFileServer() {
        return fileServer;
    }

    public static void setFileServer(String fileServer) {
        sysVariaveis.fileServer = fileServer;
    }
    
    // Adicionado - vbignardi 16/09/2020.
    public static List getRepresFabrica() {
        return represFabrica;
    }

    public static void setRepresFabrica(List represFabrica) {
        sysVariaveis.represFabrica = represFabrica;
    }
    
}
