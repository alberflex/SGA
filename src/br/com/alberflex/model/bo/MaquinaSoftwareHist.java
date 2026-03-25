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
 * Criada em 04/12/2017
 * Referencia a tabela INTRANET.MAQUINA_SOFTWARE_HIST
 * 
 */

public final class MaquinaSoftwareHist extends MaquinaSoftware{
    
    private Date dataRemSoftware;
    
    public void getCadastroMaqSoftwareHist(){
        if (this.dtoConsulta == null){
            this.dtoConsulta = new InventarioMaquinasSoftwares();
            this.dtoConsulta.setCodMaquina(this.codMaquina); 
            this.dtoConsulta.setCodSoftware(this.codSoftware);
        }
        
        try {
            this.dtoConsulta = new InventarioMaquinasSoftwaresDAO().buscarCadastroMaqSoftwareHist(this.dtoConsulta);
        } catch (SQLException ex) {
            Logger.getLogger(MaquinaSoftwareHist.class.getName()).log(Level.SEVERE, null, ex);
            this.erros += "Maquina x SoftwareHist: " + ex + "\n";
        }
        if (this.dtoConsulta != null){
            this.popular();
        } else {
            this.limpar();
        }
    }
    
    public void cadastrarMaquinaSoftwareHist(){
        boolean validar = false;
        this.popularDTO();
        //int codMaqSel = this.codMaquina;
        int codSofSel = this.codSoftware;
        this.dtoConsulta.setCodMaquina(0);
        this.getCadastroMaqSoftwareHist();
        
        if (this.dtoConsulta != null){
            try {
                validar = new InventarioMaquinasSoftwaresDAO().atualizarMaquinaSoftwareHist(this.codSoftware);
            } catch (SQLException ex) {
                validar = false;
                Logger.getLogger(MaquinaSoftwareHist.class.getName()).log(Level.SEVERE, null, ex);
                this.erros += "Maquina x SoftwareHist: " + ex + "\n";
            }
            
        } else {
            validar = true;
        }
        
        
        if (validar){
            try {
                new InventarioMaquinasSoftwaresDAO().inserirMaquinaSoftwareHist(this.dtoAtualizacao);
                this.codMaquina = 0;
                this.codSoftware = codSofSel;
                this.dtoConsulta = null;
                this.getCadastroMaqSoftwareHist();
            } catch (SQLException ex) {
                Logger.getLogger(MaquinaSoftwareHist.class.getName()).log(Level.SEVERE, null, ex);
                this.erros += "Maquina x SoftwareHist: " + ex + "\n";
            }
        } else {
            try {
                new InventarioMaquinasSoftwaresDAO().excluirMaquinaSoftware(codSofSel);
                this.erros += "Maquina x Software: Associação de Software não pode ser efetuada.\n";
            } catch (SQLException ex) {
                Logger.getLogger(MaquinaSoftwareHist.class.getName()).log(Level.SEVERE, null, ex);
                this.erros += "Maquina x SoftwareHist: " + ex + "\n";
            }
        }
    }
    
    public void alterarMaquinaSoftwareHist(){
        boolean validar = false;
        
        try {
            validar = new InventarioMaquinasSoftwaresDAO().atualizarMaquinaSoftwareHist(this.codSoftware);
            if (validar){
                this.dtoConsulta.setCodMaquina(0);
                this.dtoConsulta.setCodSoftware(this.codSoftware);
                this.getCadastroMaqSoftwareHist();
            }

        } catch (SQLException ex) {
            Logger.getLogger(MaquinaSoftwareHist.class.getName()).log(Level.SEVERE, null, ex);
            this.erros += "Maquina x SoftwareHist: " + ex + "\n";
        }
    }
    
    @Override
    public void popular(){
        super.popular();
        this.dataRemSoftware = this.dtoConsulta.getDataRemSoftware();
    }
    
    @Override
    public void limpar(){
        super.limpar();
        this.dataRemSoftware = null;
    }

    public void setDataRemSoftware(Date dataRemSoftware) {
        this.dataRemSoftware = dataRemSoftware;
        this.dtoAtualizacao.setDataRemSoftware(dataRemSoftware);
    }

    public Date getDataRemSoftware() {
        return dataRemSoftware;
    }
}