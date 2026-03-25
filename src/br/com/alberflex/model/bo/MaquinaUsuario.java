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
import javax.swing.JOptionPane;

/**
 *
 * @author icorrea
 * Criada em 04/12/2017
 * Referencia a tabela INTRANET.MAQUINA_USUARIO
 * 
 */

public class MaquinaUsuario extends InventarioTI {
    
    protected int codMaquina;
    protected String codUsuario;
    protected Date dataAtribMaqUsuario;
    
    public MaquinaUsuario(){
        this.dtoConsulta = new InventarioMaquinasSoftwares();
        this.dtoAtualizacao = new InventarioMaquinasSoftwares();
    }
    
    public void getCadastroMaquinaUsuario(){
        
        if (this.dtoConsulta == null){
            this.dtoConsulta = new InventarioMaquinasSoftwares();
            this.dtoConsulta.setCodMaquina(this.codMaquina);
            this.dtoConsulta.setCodUsuario(this.codUsuario);
        }
        
        try {
            this.dtoConsulta = new InventarioMaquinasSoftwaresDAO().buscarCadastroMaquinaUsuario(this.dtoConsulta);
        } catch (SQLException ex) {
            Logger.getLogger(MaquinaUsuario.class.getName()).log(Level.SEVERE, null, ex);
            this.erros += "Maquina x Usuario: " + ex + "\n";
        }
        if (this.dtoConsulta != null){
            this.popular();
        } else {
            this.limpar();
        }
    }
    
    public void cadastrarMaquinaUsuario(){
        boolean validar = false;
        int codMaqSel = this.codMaquina;
        String codUsuSel = this.codUsuario;
        Date dataAtribSel = this.dataAtribMaqUsuario;
        this.getCadastroMaquinaUsuario();
        if (this.dtoConsulta != null){
            if (!codUsuSel.equals(this.codUsuario)) {
                Object[] options = {"Sim", "N\343o"};
                if (JOptionPane.showOptionDialog( null, "Máquina já está cadastrada para o usuário " + this.codUsuario + "\n"
                                                      + "Confirma a alteração?",
                                                  "ATENÇÃO!", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE,
                                                  null, options, options[0] ) == 0) {
                    try {
                        validar = new InventarioMaquinasSoftwaresDAO().excluirMaquinaUsuario(this.codMaquina);
                        if (validar){
                            MaquinaUsuarioHist maqusuhist = new MaquinaUsuarioHist();
                            maqusuhist.setCodMaquina(this.codMaquina);
                            maqusuhist.getCadastroMaquinaUsuarioHist();
                            if (maqusuhist.getCodUsuario().length() > 0){
                                maqusuhist.alterarMaquinaUsuarioHist();
                                if (maqusuhist.getCodMaquina() == 0){
                                    validar = true;
                                }
                            } else {
                                validar = true;
                            }
                        }
                        
                        
                    } catch (SQLException ex) {
                        validar = false;
                        Logger.getLogger(MaquinaUsuario.class.getName()).log(Level.SEVERE, null, ex);
                        this.erros += "Maquina x Usuario: " + ex + "\n";
                    }
                } else {
                    validar = false;
                }
            } else {
                validar = false;
                this.erros += "Maquina x Usuario: Usuário já está cadastrado para a máquina selecionada.\n";
            }
        } else {
            validar = true;
        }
        
        if (validar){
            
            try {
                new InventarioMaquinasSoftwaresDAO().inserirMaquinaUsuario(this.dtoAtualizacao);
                this.codMaquina = codMaqSel;
                this.dtoConsulta = null;
                this.getCadastroMaquinaUsuario();
                if (this.codMaquina == codMaqSel){
                    MaquinaUsuarioHist maqusuhist = new MaquinaUsuarioHist();
                    maqusuhist.setCodMaquina(this.codMaquina);
                    maqusuhist.getCadastroMaquinaUsuarioHist();
                    if (maqusuhist.getCodMaquina() == 0){
                        maqusuhist = new MaquinaUsuarioHist();
                        maqusuhist.setCodMaquina(codMaqSel);
                        maqusuhist.setCodUsuario(codUsuSel);
                        maqusuhist.setDataAtribMaqUsuario(dataAtribSel);
                        maqusuhist.cadastrarMaquinaUsuarioHist();
                    }
                }
            } catch (SQLException ex) {
                Logger.getLogger(MaquinaUsuario.class.getName()).log(Level.SEVERE, null, ex);
                this.erros += "Maquina x Usuario: " + ex + "\n";
            }
        }
    }
    
    public void alterarMaquinaUsuario(){
        boolean validar = false;
        int codMaqSel = this.codMaquina;
        String codUsuSel = this.codUsuario;
        Date dataAtribSel = this.dataAtribMaqUsuario;
        this.getCadastroMaquinaUsuario();
        if (this.dtoConsulta != null){
            if (!codUsuSel.equals(this.codUsuario)) {
                Object[] options = {"Sim", "N\343o"};
                if (JOptionPane.showOptionDialog( null, "Máquina já está cadastrada para o usuário " + this.codUsuario + "\n"
                                                      + "Confirma a alteração?",
                                                  "ATENÇÃO!", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE,
                                                  null, options, options[0] ) == 0) {
                    
                    MaquinaUsuarioHist maqusuhist = new MaquinaUsuarioHist();
                    maqusuhist.setCodMaquina(this.codMaquina);
                    maqusuhist.getCadastroMaquinaUsuarioHist();
                    if (maqusuhist.getCodUsuario().length() > 0){
                        maqusuhist.alterarMaquinaUsuarioHist();
                        if (maqusuhist.getCodMaquina() == 0){
                            validar = true;
                        }
                    } else {
                        validar = true;
                    }
                    
                } else {
                    validar = false;
                }
            } else {
                validar = false;
                this.erros += "Maquina x Usuario: Usuário já está cadastrado para a máquina selecionada.\n";
            }
            
            if (validar){
            
                try {
                    new InventarioMaquinasSoftwaresDAO().atualizarMaquinaUsuario(this.dtoAtualizacao);
                    this.codMaquina = codMaqSel;
                    this.dtoConsulta = null;
                    this.getCadastroMaquinaUsuario();
                    if (this.getCodMaquina() == codMaqSel){
                        MaquinaUsuarioHist maqusuhist = new MaquinaUsuarioHist();
                        maqusuhist.setCodMaquina(codMaqSel);
                        maqusuhist.setCodUsuario(codUsuSel);
                        maqusuhist.setDataAtribMaqUsuario(dataAtribSel);
                        maqusuhist.cadastrarMaquinaUsuarioHist();
                        if (maqusuhist.getCodMaquina() == 0){
                            this.limpar();
                        }
                    }
                } catch (SQLException ex) {
                    Logger.getLogger(MaquinaUsuario.class.getName()).log(Level.SEVERE, null, ex);
                    this.erros += "Maquina x Usuario: " + ex + "\n";
                }
            }
            
        } else {
            this.codMaquina = codMaqSel;
            this.codUsuario = codUsuSel;
            this.dataAtribMaqUsuario = dataAtribSel;
            this.cadastrarMaquinaUsuario();
        }
        
        
    }
    
    public void excluirMaquinaUsuario(){
        boolean validar = false;
        this.getCadastroMaquinaUsuario();
        if (this.dtoConsulta != null){
        
            try {
                validar = new InventarioMaquinasSoftwaresDAO().excluirMaquinaUsuario(this.codMaquina);
                if (validar){
                    MaquinaUsuarioHist maqusuhist = new MaquinaUsuarioHist();
                    maqusuhist.setCodMaquina(this.codMaquina);
                    maqusuhist.getCadastroMaquinaUsuarioHist();
                    if (maqusuhist.getCodUsuario().length() > 0){
                        maqusuhist.alterarMaquinaUsuarioHist();
                        if (maqusuhist.getCodMaquina() == 0){
                            this.limpar();
                        }
                    } else {
                        this.limpar();
                    }
                }

            } catch (SQLException ex) {
                Logger.getLogger(MaquinaUsuario.class.getName()).log(Level.SEVERE, null, ex);
                this.erros += "Maquina x Usuario: " + ex + "\n";
            }
        }
    }
    
    @Override
    public void popular() {
        this.codMaquina = this.dtoConsulta.getCodMaquina();
        this.codUsuario = this.dtoConsulta.getCodUsuario();
        this.dataAtribMaqUsuario = this.dtoConsulta.getDataAtribMaqUsuario();        
    }
    
    @Override
    public void limpar() {
        this.codMaquina = 0;
        this.codUsuario = "";
        this.dataAtribMaqUsuario = null;
    }
    
    public void setCodMaquina(int codMaquina){
        this.codMaquina = codMaquina;
        this.dtoAtualizacao.setCodMaquina(codMaquina);
        this.dtoConsulta.setCodMaquina(codMaquina);
    }  
    
    public void setCodUsuario(String codUsuario){
        this.codUsuario = codUsuario;
        this.dtoAtualizacao.setCodUsuario(codUsuario);
        this.dtoConsulta.setCodUsuario(codUsuario);
    }
    
    public void setDataAtribMaqUsuario(Date dataAtribMaqUsuario) {
        this.dataAtribMaqUsuario = dataAtribMaqUsuario;
        this.dtoAtualizacao.setDataAtribMaqUsuario(dataAtribMaqUsuario);
    }

    public int getCodMaquina() {
        return codMaquina;
    }

    public String getCodUsuario() {
        return codUsuario;
    }

    public Date getDataAtribMaqUsuario() {
        return dataAtribMaqUsuario;
    }
}