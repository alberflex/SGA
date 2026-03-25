/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package br.com.alberflex.model.bo;

import API.sysVariaveis;
import Tabelas.prcTabelaConf;
import br.com.alberflex.model.dao.AlbTabelaConfereDAO;
import br.com.alberflex.model.dto.AlbTabelaConfere;
import java.io.IOException;
import java.sql.SQLException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * @author icorrea
 * @since 13/05/2020
 * @version 1.0
 */
public class AlbTabelaConfereBO extends AlbTabelaPrecoBO {
    
    private List<AlbTabelaConfere> listaItens;
    private AlbTabelaConfere albTabelaConfere;
    private final AlbTabelaConfereDAO daoConf = new AlbTabelaConfereDAO();
    
    public void listar() {
        try {
            listaItens = daoConf.listarTabelaConfere(albTabelaConfere.getCodItem().toUpperCase(), super.TAB_PRECO_ATUAL);
        } catch (ClassNotFoundException | IOException | SQLException ex) {
            Logger.getLogger(AlbTabelaConfereBO.class.getName()).log(Level.SEVERE, null, ex);
            super.erros += ex.getMessage() + "\n";
        }
    }
    
    public void consultar() {
        try {
            albTabelaConfere = daoConf.getAlbTabelaConfereSemIpi(sysVariaveis.getCodEmpresa(), 
                    albTabelaConfere.getCodItem().toUpperCase(), albTabelaConfere.getGrade1().toUpperCase(),
                    albTabelaConfere.getGrade2().toUpperCase(), albTabelaConfere.getGrade3().toUpperCase(), 
                    albTabelaConfere.getGrade4().toUpperCase(), albTabelaConfere.getGrade5().toUpperCase(), 
                    super.TAB_PRECO_ATUAL);
            if (albTabelaConfere == null) {
                super.erros += "Erro ao consultar preço do item!\n";
            }
        } catch (ClassNotFoundException | IOException | SQLException ex) {
            Logger.getLogger(AlbTabelaConfereBO.class.getName()).log(Level.SEVERE, null, ex);
            super.erros += ex.getMessage() + "\n";
        }
    }
    
    public void excluir() {
        try {
            daoConf.deleteTabelaConfere(albTabelaConfere.getCodItem().toUpperCase(), super.TAB_PRECO_ATUAL);
        } catch (ClassNotFoundException | IOException | SQLException ex) {
            Logger.getLogger(AlbTabelaConfereBO.class.getName()).log(Level.SEVERE, null, ex);
            super.erros += ex.getMessage() + "\n";
        }
    }
    
    public void processar(int tipoCalculo) {
        prcTabelaConf cprc = new prcTabelaConf();
        //Parâmetro para ocultar descrição e preço
        boolean ocultaDescricao = false;
        cprc.processa(albTabelaConfere.getCodItem().trim().toUpperCase(), super.TAB_PRECO_ATUAL, 
                sysVariaveis.getCodEmpresa(), tipoCalculo, ocultaDescricao);
    }

    public int getTabPrecoAtual() {
        return super.TAB_PRECO_ATUAL;
    }
    
    public void setAlbTabelaConfere(AlbTabelaConfere albTabelaConfere) {
        this.albTabelaConfere = albTabelaConfere;
    }
    
    public List<AlbTabelaConfere> getListaItens() {
        return listaItens;
    }

    public AlbTabelaConfere getAlbTabelaConfere() {
        return albTabelaConfere;
    }
}
