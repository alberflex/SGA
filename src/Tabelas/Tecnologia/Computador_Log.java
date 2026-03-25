/*
 * Computador_Log.java
 *
 * Created on 13 de Dezembro de 2006, 07:58
 *
 * To change this template, choose Tools | Template Manager
 * and open the template in the editor.
 */

package Tabelas.Tecnologia;

import API.sysVariaveis;
import java.util.ArrayList;
import java.util.List;
import sistema.Tabela;
import util.Data;

/**
 *
 * @author fveloso
 */
public class Computador_Log extends Tabela {
    
    /** Creates a new instance of Computador_Log */
    public Computador_Log() {
        setTabelas("intranet.computador_log");
        setCampos(new String[] {
           "cod_computador",
           "dat_hora",
           "cod_usuario",
           "historico"
        });
        setTipos(new String[]{
            INTEGER,
            TIMESTAMP,
            STRING,
            STRING
        });
        setVarchar2CharSID(sysVariaveis.getSID());
        
    }
    
    public int getCodigo() {
        return (this.getInt("cod_computador"));
    }
    
    public Long getDataHora() {
        return (this.getTimestamp("dat_hora").getTime());
    }
    
    public String getUsuario() {
        return (this.getString("cod_usuario"));
    }
    
    public String getDescricao() {
        return (this.getString("historico"));
    }
    
    public boolean Incluir(int computador, String descricao) {
        Computador_Log comp = new Computador_Log();
        Data data = new Data();
        boolean ok = true;
        List param = new ArrayList();

        param.add(computador);
        param.add(data.getDate2Timestamp(data.getDate()));
        param.add(sysVariaveis.getUser());
        param.add(descricao);
        
        comp.setParam(param);
        comp.setAutoCommit(false);
        try {
            if ( comp.Insert() == 1 ) {
                comp.commit();
            } else {
                comp.rollback();
                ok = false;
            }
        } catch ( Exception exc ) {
            comp.rollback();
            ok = false;
        }
        comp.setAutoCommit(true);
        return ok;
    }
    
    public void Filtrar(int computador) {
        List param = new ArrayList();
        param.add(computador);
        
        this.setWhere("cod_computador = ?");
        this.setParam(param);
    }
    
    public void Filtrar(int computador, String de_dd_mm_aaaa, String ate_dd_mm_aaaa) {
        Data data = new Data();
        
        List param = new ArrayList();
        param.add(computador);
        param.add( data.getDateSQL(de_dd_mm_aaaa,"dd/MM/aaaa") );
        param.add( data.getDateSQL(ate_dd_mm_aaaa,"dd/MM/aaaa") );
        
        this.setWhere("cod_computador = ? and (trunc(dat_hora) between ? and ?)");
        this.setParam(param);
    }

}
