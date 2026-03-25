/*
 * Computadores.java 
 *
 * Created on 12 de Dezembro de 2006, 11:41
 *
 * To change this template, choose Tools | Template Manager
 * and open the template in the editor.
 */
package Tabelas.Tecnologia;

import API.sysVariaveis;
import java.util.ArrayList;
import java.util.List;
import sistema.Tabela;

/**
 *
 * @author fveloso
 */
public class Computadores extends Tabela {

    private Computador_Log log = new Computador_Log();

    /** Creates a new instance of Computadores */
    public Computadores() {
        setTabelas("intranet.computadores");
        setCampos(new String[]{
                    "cod_computador",
                    "den_computador",
                    "ip_computador",
                    "nom_usuario",
                    "depto",
                    "rede_windows"
                });

        setTipos(new String[]{
                    INTEGER,
                    STRING,
                    STRING,
                    STRING,
                    STRING,
                    STRING
                });

        setVarchar2CharSID(sysVariaveis.getSID());
    }

    public void Filtrar(int cod_computador) {
        List param = new ArrayList();
        param.add(cod_computador);

        this.setWhere("cod_computador = ?");
        this.setParam(param);
    }

    public int getCodigo() {
        return this.getInt("cod_computador");
    }

    public String getDescricao() {
        return this.getString("den_computador");
    }

    public String getDescricao(int cod_computador) {
        String comput = "<não encontrado>";

        Computadores comp = new Computadores();
        comp.Filtrar(cod_computador);

        if (comp.Buscar()) {
            comput = comp.getString("den_computador");
        }

        return comput;
    }

    public String getUsuario() {
        return this.getString("nom_usuario");
    }
    
    public String getRedeWindows() {
        return this.getString("rede_windows");
    }

    public String getUsuario(int cod_computador) {
        String usuario = "<não encontrado>";

        Computadores comp = new Computadores();
        comp.Filtrar(cod_computador);

        if (comp.Buscar()) {
            usuario = comp.getString("nom_usuario");
        }

        return usuario;
    }

    public String getIP() {
        return this.getString("ip_computador");
    }

    public String getIP(int cod_computador) {
        String ip = "<não encontrado>";

        Computadores comp = new Computadores();
        comp.Filtrar(cod_computador);

        if (comp.Buscar()) {
            ip = comp.getString("ip_computador");
        }

        return ip;
    }

    public String getDepto() {
        return this.getString("depto");
    }

    public String getDepto(int cod_computador) {
        String depto = "<não encontrado>";

        Computadores comp = new Computadores();
        comp.Filtrar(cod_computador);

        if (comp.Buscar()) {
            depto = comp.getString("depto");
        }

        return depto;
    }

    public String getEmail() {
        return this.getString("email");
    }

    public String getEmail(int cod_computador) {
        String email = "<não encontrado>";

        Computadores comp = new Computadores();
        comp.Filtrar(cod_computador);

        if (comp.Buscar()) {
            email = comp.getString("email");
        }

        return email;
    }

    public String getAcessoWeb() {
        return this.getString("acesso_web");
    }

    public String getAcessoWeb(int cod_computador) {
        String acessoweb = "<não encontrado>";

        Computadores comp = new Computadores();
        comp.Filtrar(cod_computador);

        if (comp.Buscar()) {
            acessoweb = comp.getString("acesso_web");
        }

        return acessoweb;
    }

    public String getSistOperacional() {
        return this.getString("sist_operacional");
    }

    public String getSistOperacional(int cod_computador) {
        String sistoperacional = "<não encontrado>";

        Computadores comp = new Computadores();
        comp.Filtrar(cod_computador);

        if (comp.Buscar()) {
            sistoperacional = comp.getString("sist_operacional");
        }

        return sistoperacional;
    }

    public String getProcessador() {
        return this.getString("processador");
    }

    public String getProcessador(int cod_computador) {
        String processador = "<não encontrado>";

        Computadores comp = new Computadores();
        comp.Filtrar(cod_computador);

        if (comp.Buscar()) {
            processador = comp.getString("processador");
        }

        return processador;
    }

    public String getTipComputador() {
        return this.getString("tip_computador");
    }

    public String getTipComputador(int cod_computador) {
        String tipcomputador = "<não encontrado>";

        Computadores comp = new Computadores();
        comp.Filtrar(cod_computador);

        if (comp.Buscar()) {
            tipcomputador = comp.getString("tip_computador");
        }

        return tipcomputador;
    }

    public String getMemoria() {
        return this.getString("memoria");
    }

    public String getMemoria(int cod_computador) {
        String memoria = "<não encontrado>";

        Computadores comp = new Computadores();
        comp.Filtrar(cod_computador);

        if (comp.Buscar()) {
            memoria = comp.getString("memoria");
        }

        return memoria;
    }

    public String getHD() {
        return this.getString("hd");
    }

    public String getHD(int cod_computador) {
        String hd = "<não encontrado>";

        Computadores comp = new Computadores();
        comp.Filtrar(cod_computador);

        if (comp.Buscar()) {
            hd = comp.getString("hd");
        }

        return hd;
    }

    public String getPlacVideo() {
        return this.getString("plac_video");
    }

    public String getPlacVideo(int cod_computador) {
        String placvideo = "<não encontrado>";

        Computadores comp = new Computadores();
        comp.Filtrar(cod_computador);

        if (comp.Buscar()) {
            placvideo = comp.getString("plac_video");
        }

        return placvideo;
    }

    public boolean Incluir(String descricao, String ip, String usuario, String depto, String windows) {
        boolean ok = true;

        Tabela tmptab = new Tabela();
        tmptab.setTabelas("dual");
        tmptab.setCampos(new String[]{
                    "intranet.computadores_sq.nextval as cod_computador"
                });
        tmptab.setTipos(new String[]{
                    INTEGER
                });

        tmptab.Buscar();

        int codcomp = tmptab.getInt("cod_computador");

        List param = new ArrayList();
        param.add(codcomp);
        param.add(descricao);
        param.add(ip);
        param.add(usuario);
        param.add(depto);
        param.add(windows);

        Computadores comp = new Computadores();
        comp.setParam(param);

        comp.setAutoCommit(false);

        if (comp.Insert() == 1) {
            comp.commit();
            log.Incluir(codcomp, "[INCLUS�O] IP: " + ip + ", DESCRI��O: " + descricao + ", USUARIO: " + usuario + ", DEPTO: " + depto
                    + ", REDE WINDOWS: " + windows);
        } else {
            comp.rollback();
            ok = false;
        }
        return ok;
    }

    public boolean Alterar(int cod_computador_pk, String descricao, String ip, String usuario, String depto, String windows) {
        boolean ok = true;

        List param = new ArrayList();
        param.add(descricao);
        param.add(ip);
        param.add(usuario);
        param.add(depto);
        param.add(windows);
        param.add(cod_computador_pk);

        Computadores comp = new Computadores();
        comp.setCampos(new String[]{
                    "den_computador",
                    "ip_computador",
                    "nom_usuario",
                    "depto",
                    "rede_windows",
                    });
        comp.setTipos(new String[]{
                    STRING,
                    STRING,
                    STRING,
                    STRING,
                    STRING
                });
        comp.setWhere("cod_computador = ?");

        comp.setParam(param);

        comp.setAutoCommit(false);

        if (comp.Update() == 1) {
            comp.commit();
            log.Incluir(cod_computador_pk, "[ALTERA��O] IP: " + ip + ", DESCRI��O: " + descricao + ", USUARIO: " + usuario + ", DEPTO: " + depto
                    + ", REDE WINDOWS: " + windows );
        } else {
            comp.rollback();
            ok = false;
        }
        return ok;
    }

    public boolean Excluir(int cod_computador_pk) {
        boolean ok = true;

        List param = new ArrayList();
        param.add(cod_computador_pk);

        Computadores comp = new Computadores();
        comp.setWhere("cod_computador = ?");
        comp.setParam(param);

        comp.setAutoCommit(false);

        if (comp.Delete() == 1) {
            comp.commit();
            log.Incluir(cod_computador_pk, "[EXCLUS�O]");
        } else {
            comp.rollback();
            ok = false;
        }
        return ok;
    }

    public boolean Buscar(int cod_computador_pk, String descricao, String ip, String usuario, String depto, String windows) {
        List param = new ArrayList();
        String where = "";

        if (cod_computador_pk > 0) {
            param.add(cod_computador_pk);
            where += "cod_computador = ?";
        }

        if (descricao.trim().length() > 0) {
            param.add(descricao.replace("*", "%"));
            if (where.trim().length() > 0) {
                where += " and ";
            }
            where += "den_computador like ?";
        }

        if (ip.trim().length() > 0) {
            param.add(ip.replace("*", "%"));
            if (where.trim().length() > 0) {
                where += " and ";
            }
            where += "ip_computador like ?";
        }

        if (usuario.trim().length() > 0) {
            param.add(usuario.replace("*", "%"));
            if (where.trim().length() > 0) {
                where += " and ";
            }
            where += "nom_usuario like ?";
        }

        if (depto.trim().length() > 0) {
            param.add(depto.replace("*", "%"));
            if (where.trim().length() > 0) {
                where += " and ";
            }
            where += "depto like ?";
        }

        if (where.trim().length() > 0) {
            this.setWhere(where);
            this.setParam(param);
        }

        this.setOrder("depto, nom_usuario");

        return this.Buscar();
    }
}
