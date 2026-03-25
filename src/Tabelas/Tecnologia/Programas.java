/*
 * Programas.java
 *
 * Created on 13 de Dezembro de 2006, 14:18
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
public class Programas extends Tabela {
    
    /** Creates a new instance of Programas */
    public Programas() {
        setTabelas("intranet.programas");
        setCampos(new String[]{
           "cod_programa",
           "den_programa",
           "tip_programa"
        });
        setTipos(new String[]{
           INTEGER,
           STRING,
           STRING
        });
        setVarchar2CharSID(sysVariaveis.getSID());
    }
    
    public void Filtrar(int cod_programa) {
        List param = new ArrayList();
        param.add(cod_programa);
        
        this.setWhere("cod_programa = ?");
        this.setParam(param);
    }
    
    public boolean Buscar(int cod_programa, String den_programa, String tipo) {
        List param = new ArrayList();
        String where = "";
        
        
        if ( cod_programa > 0 )         {
            param.add(cod_programa);
            where = "cod_programa = ?";
        }
        
        if ( den_programa.trim().length() > 0 ) {
           param.add(den_programa.replace("*","%"));
           if ( where.trim().length() > 0 ) {
               where += " and ";
           }
           where += "den_programa like ?";
        }
        
        if ( tipo.trim().length() > 0 ) {
           param.add(tipo.replace("*","%"));
           if ( where.trim().length() > 0 ) {
               where += " and ";
           }
           where += "tip_programa like ?";
        }

        if ( where.trim().length() > 0 ) {
           this.setWhere(where);
           this.setParam(param);
        }
        
        return this.Buscar();
    }
    
    public int getCodigo() {
        return this.getInt("cod_programa");
    }

    public String getDescricao() {
        return this.getString("den_programa");
    }
    
    public String getDescricao(int cod_programa) {
        String descricao = "<não encontrada>";
        Programas prog = new Programas();
        prog.Filtrar(cod_programa);
        if ( prog.Buscar() ) {
            descricao = prog.getDescricao();
        }
        return descricao;
    }

    public String getTipo() {
        return this.getString("tip_programa");
    }

    public String getTipo(int cod_programa) {
        String tipo = "N";
        Programas prog = new Programas();
        prog.Filtrar(cod_programa);
        if ( prog.Buscar() ) {
            tipo = prog.getTipo();
        }
        return tipo;
    }
    
    public boolean Incluir( String den_programa, String tip_programa ) {
        boolean ok = true;
        List param = new ArrayList();
        
        Tabela tmptab = new Tabela();
        tmptab.setTabelas("dual");
        
        tmptab.setCampos(new String[]{
            "intranet.programas_sq.nextval as cod_programa"
        });
        
        tmptab.setTipos(new String[]{
            INTEGER 
        });
        tmptab.Buscar();
        
        int codprog = tmptab.getInt("cod_programa");
        
        param.add(codprog);
        param.add(den_programa);
        param.add(tip_programa);
        
        Programas prog = new Programas();
        prog.setParam(param);
        
        prog.setAutoCommit(false);
        
        try {
            if ( prog.Insert() == 1 ) {
                prog.commit();
            } else {
                ok = false;
                prog.rollback();
            }
        } catch ( Exception exc ) {
            ok = false;
            prog.rollback();
        }
        prog.setAutoCommit(true);
        return ok;
    }
    
    public boolean Alterar( int cod_programa_pk, String den_programa, String tip_programa ) {
        boolean ok = true;
        List param = new ArrayList();
        
        param.add(den_programa);
        param.add(tip_programa);
        param.add(cod_programa_pk);
        
        Programas prog = new Programas();
        prog.setCampos(new String[]{
           "den_programa",
           "tip_programa"
        });
        prog.setTipos(new String[]{
           STRING,
           STRING
        });
        prog.setWhere("cod_programa = ?");
        prog.setParam(param);
        
        prog.setAutoCommit(false);
        
        try {
            if ( prog.Update() == 1 ) {
                prog.commit();
            } else {
                ok = false;
                prog.rollback();
            }
        } catch ( Exception exc ) {
            ok = false;
            prog.rollback();
        }
        prog.setAutoCommit(true);
        return ok;
    }

    public boolean Excluir( int cod_programa_pk ) {
        boolean ok = true;

        List param = new ArrayList();
        param.add(cod_programa_pk);
        
        Programas prog = new Programas();
        prog.setWhere("cod_programa = ?");
        prog.setParam(param);
        
        prog.setAutoCommit(false);
        
        try {
            if ( prog.Delete() == 1 ) {
                prog.commit();
            } else {
                ok = false;
                prog.rollback();
            }
        } catch ( Exception exc ) {
            ok = false;
            prog.rollback();
        }
        prog.setAutoCommit(true);
        return ok;
    }
    
}
