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
 * Criada em 30/11/2017
 * Referencia a tabela INTRANET.SOFTWARE
 * 
 */

public class Software extends InventarioTI{
    
    protected int codSoftware;
    protected String descSoftware;                   
    protected String licSoftware;
    protected int nfSoftware;
    protected Date dataCompraSoftware;
    protected String tipoLicenca;
    
    public Software(){
        this.dtoConsulta = new InventarioMaquinasSoftwares();
        this.dtoAtualizacao = new InventarioMaquinasSoftwares();
    }
    
    @Override
    public void getCadastroSoftware() {
        if (this.dtoConsulta == null){
            this.dtoConsulta = new InventarioMaquinasSoftwares();
            this.dtoConsulta.setCodSoftware(this.codSoftware);
            this.dtoConsulta.setLicSoftware(this.licSoftware);
        }
        
        super.getCadastroSoftware();
        if (this.dtoConsulta != null){
            this.popular();
        } else {
            this.limpar();
        }
    }
    
    public void cadastrarSoftware(){
        String licSel = this.licSoftware;
        this.getCadastroSoftware();
        if (this.dtoConsulta != null){
            this.erros += "Software: Software já cadastrado.\n";
        } else {
            try {
                new InventarioMaquinasSoftwaresDAO().inserirSoftware(this.dtoAtualizacao);
                this.licSoftware = licSel;
                this.getCadastroSoftware();
            } catch (SQLException ex) {
                Logger.getLogger(Software.class.getName()).log(Level.SEVERE, null, ex);
                this.erros += "Software: " + ex + "\n";
            }
        }
    }
    
    public void alterarSoftware(){
        this.getCadastroSoftware();
        if (this.dtoConsulta == null){
            this.erros += "Software: Software não cadastrado.\n";
        } else {
            try {
                if (new InventarioMaquinasSoftwaresDAO().atualizarSoftware(this.dtoAtualizacao)){
                    this.getCadastroSoftware();
                }
            } catch (SQLException ex) {
                Logger.getLogger(Software.class.getName()).log(Level.SEVERE, null, ex);
                this.erros += "Software: " + ex + "\n"; 
            }
        }
    }

    @Override
    public void popular() {
        this.codSoftware = this.dtoConsulta.getCodSoftware();
        this.descSoftware = this.dtoConsulta.getDescSoftware();                   
        this.licSoftware = this.dtoConsulta.getLicSoftware();
        this.nfSoftware = this.dtoConsulta.getNfSoftware();
        this.dataCompraSoftware = this.dtoConsulta.getDataCompraSoftware();
        this.tipoLicenca = this.dtoConsulta.getTipoLicenca();
    }
    
    @Override
    public void limpar(){
        this.codSoftware = 0;
        this.descSoftware = "";
        this.licSoftware = "";
        this.nfSoftware = 0;
        this.dataCompraSoftware = null;
        this.tipoLicenca = "";
    }

    public void setCodSoftware(int codSoftware) {
        this.codSoftware = codSoftware;
        this.dtoAtualizacao.setCodSoftware(codSoftware);
        this.dtoConsulta.setCodSoftware(codSoftware);
    }

    public void setDescSoftware(String descSoftware) {
        this.descSoftware = descSoftware;
        this.dtoAtualizacao.setDescSoftware(descSoftware);
    }

    public void setLicSoftware(String licSoftware) {
        this.licSoftware = licSoftware;
        this.dtoAtualizacao.setLicSoftware(licSoftware);
        this.dtoConsulta.setLicSoftware(licSoftware);
    }

    public void setNfSoftware(int nfSoftware) {
        this.nfSoftware = nfSoftware;
        this.dtoAtualizacao.setNfSoftware(nfSoftware);
    }

    public void setDataCompraSoftware(Date dataCompraSoftware) {
        this.dataCompraSoftware = dataCompraSoftware;
        this.dtoAtualizacao.setDataCompraSoftware(dataCompraSoftware);
    }

    public void setTipoLicenca(String tipoLicenca) {
        this.tipoLicenca = tipoLicenca;
        this.dtoAtualizacao.setTipoLicenca(tipoLicenca);
    }

    public int getCodSoftware() {
        return codSoftware;
    }

    public String getDescSoftware() {
        return descSoftware;
    }

    public String getLicSoftware() {
        return licSoftware;
    }

    public int getNfSoftware() {
        return nfSoftware;
    }

    public Date getDataCompraSoftware() {
        return dataCompraSoftware;
    }

    public String getTipoLicenca() {
        return tipoLicenca;
    }
    
}
