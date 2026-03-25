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
import javax.swing.JOptionPane;

/**
 *
 * @author icorrea
 * Criada em 04/12/2017
 * Referencia a tabela INTRANET.DEPARTAMENTO_USUARIO
 * 
 */

public final class DepartamentoUsuario extends InventarioTI{
    protected int codDepartamento;
    protected String codUsuario;
    protected List<InventarioMaquinasSoftwares> lstDeptoUsuario;
    
    public DepartamentoUsuario(){
        this.dtoConsulta = new InventarioMaquinasSoftwares();
        this.dtoAtualizacao = new InventarioMaquinasSoftwares();
        this.lstDeptoUsuario = new LinkedList<InventarioMaquinasSoftwares>();
    }
    
    public void getCadastroDepartamentoUsuario(){
        if (this.dtoConsulta == null){
            this.dtoConsulta = new InventarioMaquinasSoftwares();
            this.dtoConsulta.setCodDepartamento(this.codDepartamento);
            this.dtoConsulta.setCodUsuario(this.codUsuario);
        }
        
        this.lstDeptoUsuario.clear();
        try {
            this.lstDeptoUsuario = new InventarioMaquinasSoftwaresDAO().buscarCadastroDeptoUsuario(this.dtoConsulta);
        } catch (SQLException ex) {
            Logger.getLogger(DepartamentoUsuario.class.getName()).log(Level.SEVERE, null, ex);
            this.erros += "Departamento x Usuário: " + ex + "\n";
        }
        
        if (this.lstDeptoUsuario.size() > 0){
            this.popular();
        }
    }
    
    public void cadastrarDepartamentoUsuario(){
        boolean validar = false;
        this.dtoConsulta.setCodDepartamento(0);
        int codDeptoSel = this.codDepartamento;
        String codUsuSel = this.codUsuario;
        this.codDepartamento = 0;
        this.codUsuario = "";
        this.getCadastroDepartamentoUsuario();
        if (this.lstDeptoUsuario.size() > 0){
            String deptos = "";
            InventarioMaquinasSoftwares dtoGet = new InventarioMaquinasSoftwares();
            for (int i = 0; i < this.lstDeptoUsuario.size(); i++){
                dtoGet = this.lstDeptoUsuario.get(i);
                if (codDeptoSel != dtoGet.getCodDepartamento()){
                    try {
                        this.dtoConsulta = new InventarioMaquinasSoftwaresDAO().buscarCadastroDepartamento(dtoGet);
                        if (this.dtoConsulta != null){
                            deptos += "  - " + this.dtoConsulta.getDescDepartamento() + "\n";
                        }   
                    } catch (SQLException ex) {
                        Logger.getLogger(DepartamentoUsuario.class.getName()).log(Level.SEVERE, null, ex);
                        this.erros += "Departamento x Usuário: " + ex + "\n";
                    }
                }
            }
            if (!deptos.isEmpty()){
                Object[] options = {"Sim", "N\343o"};
                if (JOptionPane.showOptionDialog( null, "Usuário já está cadastrado para o(s) departamento(s):\n" + deptos
                                                      + "Confirma a inclusão do usuário em um novo departamento ?",
                                                  "ATENÇÃO!", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE,
                                                  null, options, options[0] ) == 0) {
                    validar = true;
                } else {
                    validar = false;
                }
            } else {
                validar = false;
                this.erros += "Departamento x Usuário: Usuário já está cadastrado para o departamento selecionado.\n";
            }
        } else {
            validar = true;
        }
        
        if (validar){
            try {
                new InventarioMaquinasSoftwaresDAO().inserirDepartamentoUsuario(this.dtoAtualizacao);
                this.codDepartamento = codDeptoSel;
                this.codUsuario = codUsuSel;
                this.dtoConsulta = null;
                this.getCadastroDepartamentoUsuario();
            } catch (SQLException ex) {
                Logger.getLogger(DepartamentoUsuario.class.getName()).log(Level.SEVERE, null, ex);
                this.erros += "Departamento x Usuário: " + ex + "\n";
            }
        }
    }
    
    @Override
    public void popular() {
        this.dtoConsulta = this.lstDeptoUsuario.get(0);
        this.codDepartamento = this.dtoConsulta.getCodDepartamento();
        this.codUsuario = this.dtoConsulta.getCodUsuario();
    }

    public void setCodDepartamento(int codDepartamento) {
        this.codDepartamento = codDepartamento;
        this.dtoAtualizacao.setCodDepartamento(codDepartamento);
        this.dtoConsulta.setCodDepartamento(codDepartamento);
    }

    public void setCodUsuario(String codUsuario) {
        this.codUsuario = codUsuario;
        this.dtoAtualizacao.setCodUsuario(codUsuario);
        this.dtoConsulta.setCodUsuario(codUsuario);
    }

    public int getCodDepartamento() {
        return codDepartamento;
    }

    public String getCodUsuario() {
        return codUsuario;
    }

    @Override
    public void limpar() {
        throw new UnsupportedOperationException("Not supported yet.");
    }
}