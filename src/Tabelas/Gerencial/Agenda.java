/*
 * Computadores.java 
 *
 * Created on 12 de Dezembro de 2006, 11:41
 *
 * To change this template, choose Tools | Template Manager
 * and open the template in the editor.
 */

package Tabelas.Gerencial;

import Tabelas.Tecnologia.*;
import API.sysVariaveis;
import java.util.ArrayList;
import java.util.List;
import sistema.Tabela;
import util.Data;

/**
 *
 * @author fveloso
 */
public class Agenda extends Tabela {
    private Computador_Log log = new Computador_Log();
    
    public Agenda() {
        setTabelas("logix.alb_pedido_agenda");
        setCampos(new String[] {
            "cod_empresa",
            "num_pedido",
            "dat_entrega",
            "den_motivo"
        });
        
        setTipos(new String[]{
            STRING,
            INTEGER,
            TIMESTAMP,
            STRING
        });
        
        setVarchar2CharSID(sysVariaveis.getSID());
    }
    
    public void Filtrar(String codEmpresa, int numPedido) {
        List param = new ArrayList();
        param.add(codEmpresa);
        param.add(numPedido);        
        this.setWhere("cod_empresa = ? and num_pedido = ?");
        this.setParam(param);
    }

    public int getNumPedido() {
        return this.getInt("num_pedido");
    }

    public String getDenMotivo() {
        return this.getString("den_motivo");
    }            
    
    public String getDenMotivo(String codEmpresa, int numPedido) {
        String denMotivo = "";        
        Agenda agenda = new Agenda();
        agenda.Filtrar(codEmpresa, numPedido);        
        if (agenda.Buscar()) {
            denMotivo = agenda.getString("den_motivo");
        }        
        return denMotivo;
    }
    
    public String getDatProg() {
        Data data = new Data();
        data.setData(this.getTimestamp("dat_entrega"));
        return data.getDia() + "/" + (data.getMes() + 1) + "/" + data.getAno();
    }

    public String getDatProg(String codEmpresa, int numPedido) {
        Agenda agenda = new Agenda();
        agenda.Filtrar(codEmpresa, numPedido);
        if (agenda.Buscar()) {
            Data data = new Data();
            data.setData(agenda.getTimestamp("dat_entrega"));
            return data.getDia() + "/" + (data.getMes() + 1) + "/" + data.getAno();
        }
        return "";
    }
    
    public boolean Incluir(String codEmpresa, int numPedido, String datProg, String denMotivo) {

        boolean ok = true;
        
        List param = new ArrayList();
        param.add(codEmpresa);
        param.add(numPedido);
        param.add(datProg);
        param.add(denMotivo);
        
        Agenda agenda = new Agenda();
        agenda.setParam(param);
        
        agenda.setAutoCommit(false);
        
        if (agenda.Insert() == 1) {
            agenda.commit();            
        } else {
            agenda.rollback();
            ok = false;
        }
        return ok;
    }
    
    public boolean Alterar(String codEmpresa, int numPedido, String datProg, String denMotivo) {

        boolean ok = true;
        
        List param = new ArrayList();        
        param.add(codEmpresa);
        param.add(numPedido);
        param.add(datProg);
        param.add(denMotivo);
        param.add(codEmpresa);
        param.add(numPedido);
        
        Agenda agenda = new Agenda();        
        agenda.setWhere("cod_empresa = ? and num_pedido = ?");
        agenda.setParam(param);        
        agenda.setAutoCommit(false);
        
        if (agenda.Update() == 1) {
            agenda.commit();
        } else {
            agenda.rollback();
            ok = false;
        }
        return ok;
    }

    public boolean Excluir(String codEmpresa, int numPedido) {
        boolean ok = true;
        
        List param = new ArrayList();
        param.add(codEmpresa);
        param.add(numPedido);

        Agenda agenda = new Agenda();
        agenda.setWhere("cod_empresa = ? and num_pedido = ?");
        agenda.setParam(param);
        
        agenda.setAutoCommit(false);
        
        if (agenda.Delete() == 1) {
            agenda.commit();            
        } else {
            agenda.rollback();
            ok = false;
        }
        return ok;
    }
    
    public boolean Buscar(String codEmpresa, int numPedido, String datProg, String denMotivo) {
        List param = new ArrayList();
        String where = " 1 = 1 ";
        
        if (codEmpresa.length() > 0) {
           param.add(codEmpresa);
           where += " and cod_empresa = ?";
        }

        if (numPedido > 0) {
           param.add(numPedido);
           where += " and num_pedido = ?";
        }

        if (datProg.length() > 0) {
           param.add(datProg);
           where += " and dat_entrega = ?";
        }
        
        if (denMotivo.trim().length() > 0) {
           param.add(denMotivo.replace("*", "%"));
           where += " and denMotivo like ? ";
        }                                             
        
        this.setWhere(where);
        this.setParam(param);       
        
        this.setOrder("cod_empresa, num_pedido, dat_entrega");
        
        return this.Buscar();
    }
    
}
