/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package br.com.alberflex.model.bo;

import br.com.alberflex.model.dao.CondicaoPagamentoDAO;
import br.com.alberflex.dba.DataBase;
import br.com.alberflex.model.dto.CondPgto;
import java.awt.Component;
import java.sql.Connection;
import java.util.LinkedList;
import java.util.List;

/**
 * Gerenciamento de condições de pagamento
 * @author Israel Murat Corrêa
 * @since 14/03/2019
 * @version 1.0
 */
public class CondicaoPagamento {
    
    protected CondicaoPagamentoDAO daoCond;
    private CondPgto dtoCond;
    private int codCondPagto;
    private Component compon;
    private Connection conexaoBanco;
    private String descricaoCondPagto;

    public CondicaoPagamento() {
        daoCond = new CondicaoPagamentoDAO();
        dtoCond = new CondPgto();
        conexaoBanco = DataBase.getConexao();
    }
    
    public List<Object> listarCondPagto(){
        
        List<Object> toReturn = new LinkedList<Object>();
        List<Object> lstTemp = (List<Object>) daoCond.getCondPgto(0);
        for (int i = 0; i < lstTemp.size(); i++) {
            dtoCond = (CondPgto) lstTemp.get(i);
            toReturn.add(dtoCond.getCodCndPgto() + " - " + dtoCond.getDenCndPgto());
        }
        
        return toReturn;
        
    }
    
    public void buscarCondPagamento(){
        CondPgto dtoCond = (CondPgto) daoCond.getCondPgto(this.codCondPagto);
        if (dtoCond instanceof CondPgto) {
            this.descricaoCondPagto = dtoCond.getDenCndPgto().trim();
        } else {
            this.descricaoCondPagto = "";
        }
    }

    public int getCodCondPagto() {
        return codCondPagto;
    }

    public void setCodCondPagto(int codCondPagto) {
        this.codCondPagto = codCondPagto;
    }

    public Component getCompon() {
        return compon;
    }

    public void setCompon(Component compon) {
        this.compon = compon;
    }

    public Connection getConexaoBanco() {
        return conexaoBanco;
    }

    public void setConexaoBanco(Connection conexaoBanco) {
        this.conexaoBanco = conexaoBanco;
    }

    public String getDescricaoCondPagto() {
        return descricaoCondPagto;
    }
    
}