/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package br.com.alberflex.model.bo;

import br.com.alberflex.model.interfaces.InventarioTI_Interface;
import br.com.alberflex.model.dao.InventarioMaquinasSoftwaresDAO;
import br.com.alberflex.model.dto.InventarioMaquinasSoftwares;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author icorrea
 * Criada em 08/12/2017
 * 
 */

public abstract class InventarioTI implements InventarioTI_Interface{
    protected InventarioMaquinasSoftwares dtoConsulta;
    protected InventarioMaquinasSoftwares dtoAtualizacao;
    protected String erros;
    
    public InventarioTI(){
        this.erros = new String();
    }
    
    public abstract void popular();
    public abstract void limpar();
    
    @Override
    public void getCadastroMaquina() {
        try {
            this.dtoConsulta = new InventarioMaquinasSoftwaresDAO().buscarCadastroMaquina(this.dtoConsulta);
        } catch (SQLException ex) {
            Logger.getLogger(InventarioTI.class.getName()).log(Level.SEVERE, null, ex);
            this.erros += "InventarioTI: " + ex + "\n";
        }
    }
    
    @Override
    public void getCadastroAcessorio() {
        try {
            this.dtoConsulta = new InventarioMaquinasSoftwaresDAO().buscarCadastroAcessorio(this.dtoConsulta);
        } catch (SQLException ex) {
            Logger.getLogger(InventarioTI.class.getName()).log(Level.SEVERE, null, ex);
            this.erros += "InventarioTI: " + ex + "\n";
        }
    }

    @Override
    public void getCadastroSoftware() {
        try {
            this.dtoConsulta = new InventarioMaquinasSoftwaresDAO().buscarCadastroSoftware(this.dtoConsulta);
        } catch (SQLException ex) {
            Logger.getLogger(InventarioTI.class.getName()).log(Level.SEVERE, null, ex);
            this.erros += "InventarioTI: " + ex + "\n";
        }
    }

    @Override
    public void getCadastroDepartamento() {
        try {
            this.dtoConsulta = new InventarioMaquinasSoftwaresDAO().buscarCadastroDepartamento(this.dtoConsulta);
        } catch (SQLException ex) {
            Logger.getLogger(InventarioTI.class.getName()).log(Level.SEVERE, null, ex);
            this.erros += "InventarioTI: " + ex + "\n";
        }
    }
    
    @Override
    public void getCadastroUsuarioAD() {
        try {
            this.dtoConsulta = new InventarioMaquinasSoftwaresDAO().buscarCadastroUsuarioAD(this.dtoConsulta);
        } catch (SQLException ex) {
            Logger.getLogger(InventarioTI.class.getName()).log(Level.SEVERE, null, ex);
            this.erros += "InventarioTI: " + ex + "\n";
        }
    }

    public String getErros() {
        return erros;
    }
    
}
