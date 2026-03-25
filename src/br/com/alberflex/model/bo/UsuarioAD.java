/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package br.com.alberflex.model.bo;

import br.com.alberflex.model.dao.InventarioMaquinasSoftwaresDAO;
import br.com.alberflex.model.dto.InventarioMaquinasSoftwares;
import java.sql.SQLException;
import java.util.LinkedList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author icorrea
 * Criado em 30/11/2017
 * Referencia a tabela INTRANET.USUARIO
 * 
 */

public class UsuarioAD extends InventarioTI{
    
    protected String codUsuario;
    protected String nomUsuario;
    private List<InventarioMaquinasSoftwares> lstUsuariosAD;
    
    public UsuarioAD(){
        this.dtoConsulta = new InventarioMaquinasSoftwares();
        this.dtoAtualizacao = new InventarioMaquinasSoftwares();
        this.lstUsuariosAD = new LinkedList<InventarioMaquinasSoftwares>();
    }
    
    @Override
    public void getCadastroUsuarioAD() {
        if (this.dtoConsulta == null){
            this.dtoConsulta = new InventarioMaquinasSoftwares();
            this.dtoConsulta.setCodUsuario(codUsuario);
        }
        
        super.getCadastroUsuarioAD();
        if (this.dtoConsulta != null){
            this.popular();
        } else {
            this.limpar();
        }
    }
    
    public void cadastrarUsuarioAD(){
        this.getCadastroUsuarioAD();
        if (this.dtoConsulta != null){
            this.erros += "UsuarioAD: Usuário já cadastrado.\n";
        } else { 
            this.dtoConsulta = new InventarioMaquinasSoftwares();
            this.dtoConsulta.setCodUsuario(codUsuario);
            
            try {
                new InventarioMaquinasSoftwaresDAO().inserirUsuarioAD(this.dtoAtualizacao);
                this.getCadastroUsuarioAD();
            } catch (SQLException ex) {
                Logger.getLogger(UsuarioAD.class.getName()).log(Level.SEVERE, null, ex);
                this.erros += "UsuarioAD: " + ex + "\n";
            }
        }
    }
    
    public void alterarUsuarioAD(){
        this.getCadastroUsuarioAD();
        if (this.dtoConsulta == null){
            this.erros += "UsuarioAD: Usuário não cadastrado.\n";
        } else {
            try {
                if (new InventarioMaquinasSoftwaresDAO().atualizarUsuarioAD(this.dtoAtualizacao)){
                    this.getCadastroUsuarioAD();
                }
            } catch (SQLException ex) {
                Logger.getLogger(UsuarioAD.class.getName()).log(Level.SEVERE, null, ex);
                this.erros += "UsuarioAD: " + ex + "\n"; 
            }
        }
    }
    
    public void getListaUsuariosAD(){
        this.lstUsuariosAD.clear();
        try {
            this.lstUsuariosAD = new InventarioMaquinasSoftwaresDAO().listarUsuariosAD();
        } catch (SQLException ex) {
            Logger.getLogger(UsuarioAD.class.getName()).log(Level.SEVERE, null, ex);
            this.erros += "UsuarioAD: " + ex + "\n";
        }
    }

    @Override
    public void popular() {
        this.codUsuario = this.dtoConsulta.getCodUsuario();
        this.nomUsuario = this.dtoConsulta.getNomeUsuario();
    }
    
    @Override
    public void limpar(){
        this.codUsuario = "";
        this.nomUsuario = "";
    }

    public void setCodUsuario(String codUsuario) {
        this.codUsuario = codUsuario;
        this.dtoAtualizacao.setCodUsuario(codUsuario);
        this.dtoConsulta.setCodUsuario(codUsuario);
    }

    public void setNomUsuario(String nomUsuario) {
        this.nomUsuario = nomUsuario;
        this.dtoAtualizacao.setNomeUsuario(nomUsuario);
    }

    public String getCodUsuario() {
        return codUsuario;
    }

    public String getNomUsuario() {
        return nomUsuario;
    }

    public List<InventarioMaquinasSoftwares> getLstUsuariosAD() {
        return lstUsuariosAD;
    }
    
}
