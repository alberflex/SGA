/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package br.com.alberflex.model.bo;

import br.com.alberflex.model.dao.InventarioMaquinasSoftwaresDAO;
import br.com.alberflex.model.dto.InventarioMaquinasSoftwares;
import java.sql.SQLException;
import java.util.Date;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author icorrea
 * Criada em 19/12/2017
 * Referencia a tabela INTRANET.MAQUINA_ACESSORIO_HIST
 * 
 */

public final class MaquinaAcessorioHist extends MaquinaAcessorio{
    
    private Date dataRemAcessorio;
    
    public void getCadastroMaqAcessorioHist(){
        if (this.dtoConsulta == null){
            this.dtoConsulta = new InventarioMaquinasSoftwares();
            this.dtoConsulta.setCodMaquina(this.codMaquina); 
            this.dtoConsulta.setCodAcessorio(this.codAcessorio);
        }
        
        try {
            this.dtoConsulta = new InventarioMaquinasSoftwaresDAO().buscarCadastroMaqAcessorioHist(this.dtoConsulta);
        } catch (SQLException ex) {
            Logger.getLogger(MaquinaAcessorioHist.class.getName()).log(Level.SEVERE, null, ex);
            this.erros += "Maquina x AcessorioHist: " + ex + "\n";
        }
        if (this.dtoConsulta != null){
            this.popular();
        } else {
            this.limpar();
        }
    }
    
    public void cadastrarMaquinaAcessorioHist(){
        boolean validar = false;
        this.popularDTO();
        //int codMaqSel = this.codMaquina;
        int codAceSel = this.codAcessorio;
        this.dtoConsulta.setCodMaquina(0);
        this.getCadastroMaqAcessorioHist();
        
        if (this.dtoConsulta != null){
            try {
                validar = new InventarioMaquinasSoftwaresDAO().atualizarMaquinaAcessorioHist(this.codMaquina);
            } catch (SQLException ex) {
                validar = false;
                Logger.getLogger(MaquinaAcessorioHist.class.getName()).log(Level.SEVERE, null, ex);
                this.erros += "Maquina x AcessorioHist: " + ex + "\n";
            }
            
        } else {
            validar = true;
        }
        
        
        if (validar){
            try {
                new InventarioMaquinasSoftwaresDAO().inserirMaquinaAcessorioHist(this.dtoAtualizacao);
                this.codMaquina = 0;
                this.codAcessorio = codAceSel;
                this.dtoConsulta = null;
                this.getCadastroMaqAcessorioHist();
            } catch (SQLException ex) {
                Logger.getLogger(MaquinaAcessorioHist.class.getName()).log(Level.SEVERE, null, ex);
                this.erros += "Maquina x AcessorioHist: " + ex + "\n";
            }
        } else {
            try {
                new InventarioMaquinasSoftwaresDAO().excluirMaquinaAcessorio(codAceSel);
                this.erros += "Maquina x Acessorio: Associação de Acessório não pode ser efetuada.\n";
            } catch (SQLException ex) {
                Logger.getLogger(MaquinaAcessorioHist.class.getName()).log(Level.SEVERE, null, ex);
                this.erros += "Maquina x AcessorioHist: " + ex + "\n";
            }
        }
    }
    
    public void alterarMaquinaAcessorioHist(){
        boolean validar = false;
        
        try {
            validar = new InventarioMaquinasSoftwaresDAO().atualizarMaquinaAcessorioHist(this.codAcessorio);
            if (validar){
                this.dtoConsulta.setCodMaquina(0);
                this.dtoConsulta.setCodSoftware(this.codAcessorio);
                this.getCadastroMaqAcessorioHist();
            }

        } catch (SQLException ex) {
            Logger.getLogger(MaquinaAcessorioHist.class.getName()).log(Level.SEVERE, null, ex);
            this.erros += "Maquina x AcessorioHist: " + ex + "\n";
        }
    }
    
    @Override
    public void popular(){
        super.popular();
        this.dataRemAcessorio = this.dtoConsulta.getDataRemAcessorio();
    }
    
    @Override
    public void limpar(){
        super.limpar();
        this.dataRemAcessorio = null;
    }

    public void setDataRemAcessorio(Date dataRemAcessorio) {
        this.dataRemAcessorio = dataRemAcessorio;
        this.dtoAtualizacao.setDataRemAcessorio(dataRemAcessorio);
    }

    public Date getDataRemAcessorio() {
        return dataRemAcessorio;
    }
    
}
