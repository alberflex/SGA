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
 * Referencia a tabela INTRANET.MAQUINA_IP_HIST
 * 
 */

public final class MaquinaIpHist extends MaquinaIP {
    protected Date dataIpFim;
    
    protected void getCadastroMaquinaIPHist(){
        if (this.dtoConsulta == null){
            this.dtoConsulta = new InventarioMaquinasSoftwares();
            this.dtoConsulta.setCodMaquina(this.codMaquina); 
            this.dtoConsulta.setEnderecoIP(this.enderecoIP);
        }
        
        try {
            this.dtoConsulta = new InventarioMaquinasSoftwaresDAO().buscarCadastroEnderecoIPHist(this.dtoConsulta);
        } catch (SQLException ex) {
            Logger.getLogger(MaquinaIP.class.getName()).log(Level.SEVERE, null, ex);
            this.erros += "Maquina x IPHist: " + ex + "\n";
        }
        if (this.dtoConsulta != null){
            this.popular();
        } else {
            this.limpar();
        }
    }
    
    public void cadastrarMaquinaIPHist(){
        boolean validar = false;
        int codMaqSel = this.codMaquina;
        this.dtoConsulta.setCodMaquina(0);
        this.getCadastroMaquinaIPHist();
        
        if (this.dtoConsulta != null){
            try {
                validar = new InventarioMaquinasSoftwaresDAO().atualizarMaquinaIPHist(this.enderecoIP);
            } catch (SQLException ex) {
                validar = false;
                Logger.getLogger(MaquinaIpHist.class.getName()).log(Level.SEVERE, null, ex);
                this.erros += "Maquina x IPHist: " + ex + "\n";
            }
            
        } else {
            validar = true;
        }
        
        
        if (validar){
            try {
                new InventarioMaquinasSoftwaresDAO().inserirMaquinaIPHist(this.dtoAtualizacao);
                this.codMaquina = codMaqSel;
                this.dtoConsulta = null;
                this.getCadastroMaquinaIPHist();
            } catch (SQLException ex) {
                Logger.getLogger(MaquinaIpHist.class.getName()).log(Level.SEVERE, null, ex);
                this.erros += "Maquina x IPHist: " + ex + "\n";
            }
        } else {
            try {
                new InventarioMaquinasSoftwaresDAO().excluirMaquinaIP(codMaqSel);
                this.erros += "Maquina x IP: Associação de IP não pode ser efetuada.\n";
            } catch (SQLException ex) {
                Logger.getLogger(MaquinaIpHist.class.getName()).log(Level.SEVERE, null, ex);
                this.erros += "Maquina x IP: " + ex + "\n";
            }
        }
    }
    
    public void alterarMaquinaIPHist(){
        boolean validar = false;
        
        try {
            validar = new InventarioMaquinasSoftwaresDAO().atualizarMaquinaIPHist(this.enderecoIP);
            if (validar){
                this.dtoConsulta.setCodMaquina(this.codMaquina);
                this.getCadastroMaquinaIPHist();
            }

        } catch (SQLException ex) {
            Logger.getLogger(MaquinaIpHist.class.getName()).log(Level.SEVERE, null, ex);
            this.erros += "Maquina x IPHist: " + ex + "\n";
        }
    }
    
    public void excluirMaquinaIPHist(){
        boolean validar = false;
        
        try {
            validar = new InventarioMaquinasSoftwaresDAO().excluirMaquinaIP(this.codMaquina);
            if (validar){
                this.dtoConsulta.setCodMaquina(this.codMaquina);
                this.getCadastroMaquinaIPHist();
            }

        } catch (SQLException ex) {
            Logger.getLogger(MaquinaIpHist.class.getName()).log(Level.SEVERE, null, ex);
            this.erros += "Maquina x IPHist: " + ex + "\n";
        }
    }
    
    @Override
    public void popular(){
        super.popular();
        this.dataIpFim = this.dtoConsulta.getDataIpFim();
    }
    
    @Override
    public void limpar(){
        super.limpar();
        this.dataIpFim = null;
    }

    public void setDataIpFim(Date dataIpFim) {
        this.dataIpFim = dataIpFim;
        this.dtoAtualizacao.setDataIpFim(dataIpFim);
    }

    public Date getDataIpFim() {
        return dataIpFim;
    }
    
}
