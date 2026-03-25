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
 * Criada em 05/12/2017
 * referencia a tabela INTRANET.MAQUINA_USUARIO_HIST
 * 
 */

public final class MaquinaUsuarioHist extends MaquinaUsuario {
    
    private Date dataRemocaoMaqUsuario;
    
    protected void getCadastroMaquinaUsuarioHist(){
        if (this.dtoConsulta == null){
            this.dtoConsulta = new InventarioMaquinasSoftwares();
            this.dtoConsulta.setCodMaquina(this.codMaquina); 
            this.dtoConsulta.setCodUsuario(this.codUsuario);
        }
        
        try {
            this.dtoConsulta = new InventarioMaquinasSoftwaresDAO().buscarCadastroMaqUsuarioHist(this.dtoConsulta);
        } catch (SQLException ex) {
            Logger.getLogger(MaquinaUsuarioHist.class.getName()).log(Level.SEVERE, null, ex);
            this.erros += "Maquina x UsuarioHist: " + ex + "\n";
        }
        if (this.dtoConsulta != null){
            this.popular();
        } else {
            this.limpar();
        }
    }
    
    public void cadastrarMaquinaUsuarioHist(){
        boolean validar = false;
        int codMaqSel = this.codMaquina;
        this.getCadastroMaquinaUsuarioHist();
        
        if (this.dtoConsulta != null){
            try {
                validar = new InventarioMaquinasSoftwaresDAO().atualizarMaquinaUsuarioHist(this.codUsuario);
            } catch (SQLException ex) {
                validar = false;
                Logger.getLogger(MaquinaUsuarioHist.class.getName()).log(Level.SEVERE, null, ex);
                this.erros += "Maquina x UsuarioHist: " + ex + "\n";
            }
            
        } else {
            validar = true;
        }
        
        
        if (validar){
            try {
                new InventarioMaquinasSoftwaresDAO().inserirMaquinaUsuarioHist(this.dtoAtualizacao);
                this.codMaquina = codMaqSel;
                this.dtoConsulta = null;
                this.getCadastroMaquinaUsuarioHist();
            } catch (SQLException ex) {
                Logger.getLogger(MaquinaUsuarioHist.class.getName()).log(Level.SEVERE, null, ex);
                this.erros += "Maquina x UsuarioHist: " + ex + "\n";
            }
        } else {
            try {
                new InventarioMaquinasSoftwaresDAO().excluirMaquinaUsuario(codMaqSel);
                this.erros += "Maquina x Usuario: Associação de Usuário não pode ser efetuada.\n";
            } catch (SQLException ex) {
                Logger.getLogger(MaquinaUsuarioHist.class.getName()).log(Level.SEVERE, null, ex);
                this.erros += "Maquina x UsuarioHist: " + ex + "\n";
            }
        }
    }
    
    public void alterarMaquinaUsuarioHist(){
        boolean validar = false;
        
        try {
            validar = new InventarioMaquinasSoftwaresDAO().atualizarMaquinaUsuarioHist(this.codUsuario);
            if (validar){
                this.dtoConsulta.setCodMaquina(this.codMaquina);
                this.getCadastroMaquinaUsuarioHist();
            }

        } catch (SQLException ex) {
            Logger.getLogger(MaquinaUsuarioHist.class.getName()).log(Level.SEVERE, null, ex);
            this.erros += "Maquina x UsuarioHist: " + ex + "\n";
        }
    }
    
    @Override
    public void popular(){
        super.popular();
        this.dataRemocaoMaqUsuario = this.dtoConsulta.getDataRemMaqUsuario();
    }
    
    @Override
    public void limpar(){
        super.limpar();
        this.dataRemocaoMaqUsuario = null;
    }

    public void setDataRemocaoMaqUsuario(Date dataRemocaoMaqUsuario) {
        this.dataRemocaoMaqUsuario = dataRemocaoMaqUsuario;
        this.dtoAtualizacao.setDataRemMaqUsuario(dataRemocaoMaqUsuario);
    }

    public Date getDataRemocaoMaqUsuario() {
        return dataRemocaoMaqUsuario;
    }
    
}
