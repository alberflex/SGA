/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package br.com.alberflex.model.bo;

import br.com.alberflex.model.dao.InventarioMaquinasSoftwaresDAO;
import br.com.alberflex.model.dto.InventarioMaquinasSoftwares;
import java.sql.SQLException;
import java.util.Date;
import java.util.LinkedList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;

/**
 *
 * @author icorrea
 * Criada em 04/12/2017
 * Referencia a tabela INTRANET.MAQUINA_SOFTWARE
 * 
 */

public class MaquinaSoftware extends InventarioTI{
    
    protected int codMaquina;
    protected int codSoftware;
    protected Date dataInstSoftware;
    protected List<String> lstConsulta;
    
    public MaquinaSoftware(){
        this.dtoConsulta = new InventarioMaquinasSoftwares();
        this.dtoAtualizacao = new InventarioMaquinasSoftwares();
        this.lstConsulta = new LinkedList<String>();
    }
    
    public void getCadastroMaquinaSoftware(){
        if (this.dtoConsulta == null){
            this.dtoConsulta = new InventarioMaquinasSoftwares();
            this.dtoConsulta.setCodMaquina(this.codMaquina);
            this.dtoConsulta.setCodSoftware(this.codSoftware);
        }
        
        try {
            this.dtoConsulta = new InventarioMaquinasSoftwaresDAO().buscarCadastroMaqSoftware(this.dtoConsulta);
        } catch (SQLException ex) {
            Logger.getLogger(MaquinaSoftware.class.getName()).log(Level.SEVERE, null, ex);
            this.erros += "Maquina x Software: " + ex + "\n";
        }
        if (this.dtoConsulta != null){
            this.popular();
        } else {
            this.limpar();
        }
    }
    
    public void listaMaquinaSoftware(){
        if (this.dtoConsulta == null){
            this.dtoConsulta = new InventarioMaquinasSoftwares();
            this.dtoConsulta.setCodMaquina(this.codMaquina);
        }
        
        try {
            this.lstConsulta = new InventarioMaquinasSoftwaresDAO().listarMaqSoftware(this.dtoConsulta);
        } catch (SQLException ex) {
            Logger.getLogger(MaquinaSoftware.class.getName()).log(Level.SEVERE, null, ex);
            this.erros += "Maquina x Software: " + ex + "\n";
        }
    }
    
    public void cadastrarMaquinaSoftware(){
        boolean validar = false;
        int codMaqSel = this.codMaquina;
        int codSofSel = this. codSoftware;
        Date dataAtribSel = this.dataInstSoftware;
        this.dtoConsulta.setCodMaquina(0);
        this.getCadastroMaquinaSoftware();
        if (this.dtoConsulta != null){
            if (codMaqSel != this.codMaquina) {
                Object[] options = {"Sim", "N\343o"};
                if (JOptionPane.showOptionDialog( null, "Software " + this.codSoftware + " já está sendo utilizado na máquina " 
                                                      + new InventarioMaquinasSoftwaresDAO().getEtiquetaMaquina(this.codMaquina) + "\n"
                                                      + "Confirma a alteração?",
                                                  "ATENÇÃO!", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE,
                                                  null, options, options[0] ) == 0) {
                    try {
                        validar = new InventarioMaquinasSoftwaresDAO().excluirMaquinaSoftware(this.codSoftware);
                        if (validar){
                            MaquinaSoftwareHist maqsofhist = new MaquinaSoftwareHist();
                            maqsofhist.setCodMaquina(0);
                            maqsofhist.setCodSoftware(this.codSoftware);
                            maqsofhist.getCadastroMaqSoftwareHist();
                            if (maqsofhist.getCodSoftware() > 0){
                                maqsofhist.alterarMaquinaSoftwareHist();
                                if (maqsofhist.getCodMaquina() == 0){
                                    validar = true;
                                }
                            } else {
                                validar = true;
                            }
                        }
                    } catch (SQLException ex) {
                        validar = false;
                        Logger.getLogger(MaquinaSoftware.class.getName()).log(Level.SEVERE, null, ex);
                        this.erros += "Maquina x Software: " + ex + "\n";
                    }
                } else {
                    validar = false;
                }
            } else {
                validar = false;
                this.erros += "Maquina x Software: Software já está cadastrado para a máquina selecionada.\n";
            }
        } else {
            validar = true;
        }
        
        if (validar){
            
            try {
                new InventarioMaquinasSoftwaresDAO().inserirMaquinaSoftware(this.dtoAtualizacao);
                this.codMaquina = 0;
                this.codSoftware = codSofSel;
                this.dtoConsulta = null;
                this.getCadastroMaquinaSoftware();
                if (this.codMaquina == codMaqSel){
                    MaquinaSoftwareHist maqsofhist = new MaquinaSoftwareHist();
                    maqsofhist.setCodMaquina(0);
                    maqsofhist.setCodSoftware(this.codSoftware);
                    maqsofhist.getCadastroMaqSoftwareHist();
                    if (maqsofhist.getCodMaquina() == 0){
                        maqsofhist = new MaquinaSoftwareHist();
                        maqsofhist.setCodMaquina(codMaqSel);
                        maqsofhist.setCodSoftware(codSofSel);
                        maqsofhist.setDataInstSoftware(dataAtribSel);
                        maqsofhist.cadastrarMaquinaSoftwareHist();
                    }
                }
            } catch (SQLException ex) {
                Logger.getLogger(MaquinaSoftware.class.getName()).log(Level.SEVERE, null, ex);
                this.erros += "Maquina x Software: " + ex + "\n";
            }
        }
    }
    
    public void alterarMaquinaSoftware(){
        boolean validar = false;
        int codMaqSel = this.codMaquina;
        int codSofSel = this.codSoftware;
        Date dataAtribSel = this.dataInstSoftware;
        this.dtoConsulta.setCodMaquina(0);
        this.getCadastroMaquinaSoftware();
        if (this.dtoConsulta != null){
            if (codMaqSel != this.codMaquina) {
                Object[] options = {"Sim", "N\343o"};
                if (JOptionPane.showOptionDialog( null, "Software " + this.codSoftware + " já está sendo utilizado na máquina " 
                                                      + new InventarioMaquinasSoftwaresDAO().getEtiquetaMaquina(this.codMaquina) + "\n"
                                                      + "Confirma a alteração?",
                                                  "ATENÇÃO!", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE,
                                                  null, options, options[0] ) == 0) {
                    
                    MaquinaSoftwareHist maqsofhist = new MaquinaSoftwareHist();
                    maqsofhist.setCodMaquina(0);
                    maqsofhist.setCodSoftware(this.codSoftware);
                    maqsofhist.getCadastroMaqSoftwareHist();
                    if (maqsofhist.getCodSoftware() > 0){
                        maqsofhist.alterarMaquinaSoftwareHist();
                        if (maqsofhist.getCodMaquina() == 0){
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
                this.erros += "Maquina x Software: Software já está cadastrado para a máquina selecionada.\n";
            }
            
            if (validar){
            
                try {
                    new InventarioMaquinasSoftwaresDAO().atualizarMaquinaSoftware(this.dtoAtualizacao);
                    this.codMaquina = codMaqSel;
                    this.dtoConsulta = null;
                    this.getCadastroMaquinaSoftware();
                    if (this.getCodMaquina() == codMaqSel){
                        MaquinaSoftwareHist maqsofhist = new MaquinaSoftwareHist();
                        maqsofhist.setCodMaquina(codMaqSel);
                        maqsofhist.setCodSoftware(codSofSel);
                        maqsofhist.setDataInstSoftware(dataAtribSel);
                        maqsofhist.cadastrarMaquinaSoftwareHist();
                        if (maqsofhist.getCodMaquina() == 0){
                            this.limpar();
                        }
                    }
                } catch (SQLException ex) {
                    Logger.getLogger(MaquinaSoftware.class.getName()).log(Level.SEVERE, null, ex);
                    this.erros += "Maquina x Software: " + ex + "\n";
                }

            }
            
        } else {
            this.codMaquina = codMaqSel;
            this.codSoftware = codSofSel;
            this.dataInstSoftware = dataAtribSel;
            this.popularDTO();
            this.cadastrarMaquinaSoftware();
        }
        
        
    }
    
    public void excluirMaquinaSoftware(){
        boolean validar = false;
        this.dtoConsulta.setCodMaquina(0);
        this.getCadastroMaquinaSoftware();
        if (this.dtoConsulta != null){
        
            try {
                validar = new InventarioMaquinasSoftwaresDAO().excluirMaquinaSoftware(this.codSoftware);
                if (validar){
                    MaquinaSoftwareHist maqsofhist = new MaquinaSoftwareHist();
                    maqsofhist.setCodMaquina(0);
                    maqsofhist.setCodSoftware(this.codSoftware);
                    maqsofhist.getCadastroMaqSoftwareHist();
                    if (maqsofhist.getCodSoftware() > 0){
                        maqsofhist.alterarMaquinaSoftwareHist();
                        if (maqsofhist.getCodMaquina() == 0){
                            this.limpar();
                        }
                    } else {
                        this.limpar();
                    }
                }

            } catch (SQLException ex) {
                Logger.getLogger(MaquinaSoftware.class.getName()).log(Level.SEVERE, null, ex);
                this.erros += "Maquina x Software: " + ex + "\n";
            }
        }
    }

    @Override
    public void popular() {
        this.codMaquina = this.dtoConsulta.getCodMaquina();
        this.codSoftware = this.dtoConsulta.getCodSoftware();
        this.dataInstSoftware = this.dtoConsulta.getDataInstSoftware();
    }
    
    @Override
    public void limpar() {
        this.codMaquina = 0;
        this.codSoftware = 0;
        this.dataInstSoftware = null;
    }
    
    public void popularDTO(){
        if (this.dtoConsulta == null){
            this.dtoConsulta = new InventarioMaquinasSoftwares();
            this.dtoConsulta.setCodMaquina(this.codMaquina); 
            this.dtoConsulta.setCodSoftware(this.codSoftware);
        }
    }

    public void setCodMaquina(int codMaquina) {
        this.codMaquina = codMaquina;
        this.dtoAtualizacao.setCodMaquina(codMaquina);
        this.dtoConsulta.setCodMaquina(codMaquina);
    }

    public void setCodSoftware(int codSoftware) {
        this.codSoftware = codSoftware;
        this.dtoAtualizacao.setCodSoftware(codSoftware);
        this.dtoConsulta.setCodSoftware(codSoftware);
    }

    public void setDataInstSoftware(Date dataInstSoftware) {
        this.dataInstSoftware = dataInstSoftware;
        this.dtoAtualizacao.setDataInstSoftware(dataInstSoftware);
    }

    public int getCodMaquina() {
        return codMaquina;
    }

    public int getCodSoftware() {
        return codSoftware;
    }

    public Date getDataInstSoftware() {
        return dataInstSoftware;
    }

    public List<String> getLstConsulta() {
        return lstConsulta;
    }
    
}
