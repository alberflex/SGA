/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package br.com.alberflex.model.bo;

import API.sysVariaveis;
import br.com.alberflex.model.dao.LocalDAO;
import br.com.alberflex.dba.DataBase;
import br.com.alberflex.model.dto.Local;
import java.io.IOException;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.LinkedList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * @author icorrea
 * @since 28/01/2020
 * @version 1.0
 */
public class LocalBO {

    private String erros = "";
    private final Connection con = DataBase.getConexao();
    private final LocalDAO daoLocal = new LocalDAO();
    private Local local;
    private static final String[] LOCAIS_PRODUCAO = {"MECANICA","MARCENARIA","MONTAGEM 1","MONTAGEM 2"};

    public LocalBO() {
    }
    
    public LocalBO(Local local) {
        this.local = local;
    }
    
    public List<Local> listarLocaisProducao() {
        List<Local> locais = new LinkedList<>();
        try {
            locais = daoLocal.listarPorLocais(sysVariaveis.getCodEmpresa(), LOCAIS_PRODUCAO);
        } catch (ClassNotFoundException | IOException | SQLException ex) {
            erros += "Erro ao buscar locais de produção!";
            Logger.getLogger(LocalBO.class.getName()).log(Level.SEVERE, null, ex);
        }
        return locais;
    }

    public void setLocal(Local local) {
        this.local = local;
    }
    
    public String getErros() {
        return erros;
    }
    
}
