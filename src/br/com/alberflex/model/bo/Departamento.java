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
 * Criada em 30/11/2017
 * Referencia a tabela INTRANET.DEPARTAMENTO
 * 
 */

public class Departamento extends InventarioTI{
    
    protected int codDepartamento;
    protected String descDepartamento;
    private List<InventarioMaquinasSoftwares> lstDepartamentos;
    
    public Departamento(){
        this.dtoConsulta = new InventarioMaquinasSoftwares();
        this.dtoAtualizacao = new InventarioMaquinasSoftwares();
        this.lstDepartamentos = new LinkedList<InventarioMaquinasSoftwares>();
    }
    
    @Override
    public void getCadastroDepartamento() {
        if (this.dtoConsulta == null){
            this.dtoConsulta = new InventarioMaquinasSoftwares();
            this.dtoConsulta.setCodDepartamento(this.codDepartamento);
            this.dtoConsulta.setDescDepartamento(this.descDepartamento);
        }
        
        super.getCadastroDepartamento();
        if (this.dtoConsulta != null){
            this.popular();
        } else {
            this.limpar();
        }
    }
    
    public void cadastrarDepartamento(){
        this.getCadastroDepartamento();
        if (this.dtoConsulta != null){
            this.erros += "Departamento: Departamento já cadastrado.\n";
        } else { 
            this.dtoConsulta = new InventarioMaquinasSoftwares();
            this.dtoConsulta.setCodDepartamento(this.codDepartamento);
            this.dtoConsulta.setDescDepartamento(this.descDepartamento);
            
            try {
                new InventarioMaquinasSoftwaresDAO().inserirDepartamento(this.dtoAtualizacao);
                this.getCadastroDepartamento();
            } catch (SQLException ex) {
                Logger.getLogger(Departamento.class.getName()).log(Level.SEVERE, null, ex);
                this.erros += "Departamento: " + ex + "\n";
            }
        }
    }
    
    public void alterarDepartamento(){
        this.getCadastroDepartamento();
        if (this.dtoConsulta == null){
            this.erros += "Departamento: Departamento não cadastrado.\n";
        } else {
            try {
                if (new InventarioMaquinasSoftwaresDAO().atualizarDepartamento(this.dtoAtualizacao)){
                    this.getCadastroDepartamento();
                }
            } catch (SQLException ex) {
                Logger.getLogger(Departamento.class.getName()).log(Level.SEVERE, null, ex);
                this.erros += "Departamento: " + ex + "\n"; 
            }
        }
    }
    
    public void getListaDepartamentos(){
        this.lstDepartamentos.clear();
        try {
            this.lstDepartamentos = new InventarioMaquinasSoftwaresDAO().listarDepartamentos();
        } catch (SQLException ex) {
            Logger.getLogger(Departamento.class.getName()).log(Level.SEVERE, null, ex);
            this.erros += "Departamento: " + ex + "\n";
        }
    }

    @Override
    public void popular() {
        this.codDepartamento = this.dtoConsulta.getCodDepartamento();
        this.descDepartamento = this.dtoConsulta.getDescDepartamento();
    }
    
    @Override
    public void limpar(){
        this.codDepartamento = 0;
        this.descDepartamento = "";
    }

    public void setCodDepartamento(int codDepartamento) {
        this.codDepartamento = codDepartamento;
        this.dtoAtualizacao.setCodDepartamento(codDepartamento);
        this.dtoConsulta.setCodDepartamento(codDepartamento);
    }

    public void setDescDepartamento(String descDepartamento) {
        this.descDepartamento = descDepartamento;
        this.dtoAtualizacao.setDescDepartamento(descDepartamento);
        this.dtoConsulta.setDescDepartamento(descDepartamento);
    }

    public int getCodDepartamento() {
        return codDepartamento;
    }

    public String getDescDepartamento() {
        return descDepartamento;
    }

    public List<InventarioMaquinasSoftwares> getLstDepartamentos() {
        return lstDepartamentos;
    }
}
