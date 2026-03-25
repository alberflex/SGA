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
 * Criada em 19/12/2017
 * Referencia a tabela INTRANET.MAQUINA_ACESSORIO
 * 
 */

public class MaquinaAcessorio extends InventarioTI {
    
    protected int codMaquina;
    protected int codAcessorio;
    protected Date dataInventAcessorio;
    protected List<String> lstConsulta;
    
    public MaquinaAcessorio(){
        this.dtoConsulta = new InventarioMaquinasSoftwares();
        this.dtoAtualizacao = new InventarioMaquinasSoftwares();
        this.lstConsulta = new LinkedList<String>();
    }
    
    public void getCadastroMaquinaAcessorio(){
        if (this.dtoConsulta == null){
            this.dtoConsulta = new InventarioMaquinasSoftwares();
            this.dtoConsulta.setCodMaquina(this.codMaquina);
            this.dtoConsulta.setCodAcessorio(this.codAcessorio);
        }
        
        try {
            this.dtoConsulta = new InventarioMaquinasSoftwaresDAO().buscarCadastroMaqAcessorio(this.dtoConsulta);
        } catch (SQLException ex) {
            Logger.getLogger(MaquinaAcessorio.class.getName()).log(Level.SEVERE, null, ex);
            this.erros += "Maquina x Acessorio: " + ex + "\n";
        }
        if (this.dtoConsulta != null){
            this.popular();
        } else {
            this.limpar();
        }
        
    }
    
    public void listaMaquinaAcessorio(){
        if (this.dtoConsulta == null){
            this.dtoConsulta = new InventarioMaquinasSoftwares();
            this.dtoConsulta.setCodMaquina(this.codMaquina);
        }
        
        try {
            this.lstConsulta = new InventarioMaquinasSoftwaresDAO().listarMaqAcessorio(this.dtoConsulta);
        } catch (SQLException ex) {
            Logger.getLogger(MaquinaSoftware.class.getName()).log(Level.SEVERE, null, ex);
            this.erros += "Maquina x Acessorio: " + ex + "\n";
        }
    }
    
    public void cadastrarMaquinaAcessorio(){
        boolean validar = false;
        int codMaqSel = this.codMaquina;
        int codAceSel = this.codAcessorio;
        Date dataAtribSel = this.dataInventAcessorio;
        this.dtoConsulta.setCodMaquina(0);
        this.getCadastroMaquinaAcessorio();
        if (this.dtoConsulta != null){
            if (codMaqSel != this.codMaquina) {
                Object[] options = {"Sim", "N\343o"};
                if (JOptionPane.showOptionDialog( null, "Acessório " + this.getCodAcessorio() + " já está sendo utilizado na máquina " 
                                                      + new InventarioMaquinasSoftwaresDAO().getEtiquetaMaquina(this.codMaquina) + "\n"
                                                      + "Confirma a alteração?",
                                                  "ATENÇÃO!", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE,
                                                  null, options, options[0] ) == 0) {
                    try {
                        validar = new InventarioMaquinasSoftwaresDAO().excluirMaquinaAcessorio(this.codAcessorio);
                        if (validar){
                            MaquinaAcessorioHist maqacehist = new MaquinaAcessorioHist();
                            maqacehist.setCodMaquina(0);
                            maqacehist.setCodAcessorio(this.codAcessorio);
                            maqacehist.getCadastroMaqAcessorioHist();
                            if (maqacehist.getCodAcessorio() > 0){
                                maqacehist.alterarMaquinaAcessorioHist();
                                if (maqacehist.getCodMaquina() == 0){
                                    validar = true;
                                }
                            } else {
                                validar = true;
                            }
                        }
                    } catch (SQLException ex) {
                        validar = false;
                        Logger.getLogger(MaquinaAcessorio.class.getName()).log(Level.SEVERE, null, ex);
                        this.erros += "Maquina x Acessorio: " + ex + "\n";
                    }
                } else {
                    validar = false;
                }
            } else {
                validar = false;
                this.erros += "Maquina x Acessorio: Acessório já está cadastrado para a máquina selecionada.\n";
            }
        } else {
            validar = true;
        }
        
        if (validar){
            
            try {
                new InventarioMaquinasSoftwaresDAO().inserirMaquinaAcessorio(this.dtoAtualizacao);
                this.codMaquina = 0;
                this.codAcessorio = codAceSel;
                this.dtoConsulta = null;
                this.getCadastroMaquinaAcessorio();
                if (this.codMaquina == codMaqSel){
                    MaquinaAcessorioHist maqacehist = new MaquinaAcessorioHist();
                    maqacehist.setCodMaquina(0);
                    maqacehist.setCodAcessorio(this.codAcessorio);
                    maqacehist.getCadastroMaqAcessorioHist();
                    if (maqacehist.getCodMaquina() == 0){
                        maqacehist = new MaquinaAcessorioHist();
                        maqacehist.setCodMaquina(codMaqSel);
                        maqacehist.setCodAcessorio(codAceSel);
                        maqacehist.setDataInventAcessorio(dataAtribSel);
                        maqacehist.cadastrarMaquinaAcessorioHist();
                    }
                }
            } catch (SQLException ex) {
                Logger.getLogger(MaquinaAcessorio.class.getName()).log(Level.SEVERE, null, ex);
                this.erros += "Maquina x Acessorio: " + ex + "\n";
            }
        }
    }
    
    public void alterarMaquinaAcessorio(){
        boolean validar = false;
        int codMaqSel = this.codMaquina;
        int codAceSel = this.codAcessorio;
        Date dataAtribSel = this.dataInventAcessorio;
        this.dtoConsulta.setCodMaquina(0);
        this.getCadastroMaquinaAcessorio();
        if (this.dtoConsulta != null){
            if (codMaqSel != this.codMaquina) {
                Object[] options = {"Sim", "N\343o"};
                if (JOptionPane.showOptionDialog( null, "Acessório " + this.codAcessorio + " já está sendo utilizado na máquina " 
                                                      + new InventarioMaquinasSoftwaresDAO().getEtiquetaMaquina(this.codMaquina) + "\n"
                                                      + "Confirma a alteração?",
                                                  "ATENÇÃO!", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE,
                                                  null, options, options[0] ) == 0) {
                    
                    MaquinaAcessorioHist maqacehist = new MaquinaAcessorioHist();
                    maqacehist.setCodMaquina(0);
                    maqacehist.setCodAcessorio(this.codAcessorio);
                    maqacehist.getCadastroMaqAcessorioHist();
                    if (maqacehist.getCodAcessorio() > 0){
                        maqacehist.alterarMaquinaAcessorioHist();
                        if (maqacehist.getCodMaquina() == 0){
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
                this.erros += "Maquina x Acessorio: Acessório já está cadastrado para a máquina selecionada.\n";
            }
            
            if (validar){
            
                try {
                    new InventarioMaquinasSoftwaresDAO().atualizarMaquinaAcessorio(this.dtoAtualizacao);
                    this.codMaquina = codMaqSel;
                    this.dtoConsulta = null;
                    this.getCadastroMaquinaAcessorio();
                    if (this.getCodMaquina() == codMaqSel){
                        MaquinaAcessorioHist maqacehist = new MaquinaAcessorioHist();
                        maqacehist.setCodMaquina(codMaqSel);
                        maqacehist.setCodAcessorio(codAceSel);
                        maqacehist.setDataInventAcessorio(dataAtribSel);
                        maqacehist.cadastrarMaquinaAcessorioHist();
                        if (maqacehist.getCodMaquina() == 0){
                            this.limpar();
                        }
                    }
                } catch (SQLException ex) {
                    Logger.getLogger(MaquinaAcessorio.class.getName()).log(Level.SEVERE, null, ex);
                    this.erros += "Maquina x Acessorio: " + ex + "\n";
                }

            }
            
        } else {
            this.codMaquina = codMaqSel;
            this.codAcessorio = codAceSel;
            this.dataInventAcessorio = dataAtribSel;
            this.popularDTO();
            this.cadastrarMaquinaAcessorio();
        }
        
    }
    
    public void excluirMaquinaAcessorio(){
        boolean validar = false;
        this.dtoConsulta.setCodMaquina(0);
        this.getCadastroMaquinaAcessorio();
        if (this.dtoConsulta != null){
        
            try {
                validar = new InventarioMaquinasSoftwaresDAO().excluirMaquinaAcessorio(this.codAcessorio);
                if (validar){
                    MaquinaAcessorioHist maqacehist = new MaquinaAcessorioHist();
                    maqacehist.setCodMaquina(0);
                    maqacehist.setCodAcessorio(this.codAcessorio);
                    maqacehist.getCadastroMaqAcessorioHist();
                    if (maqacehist.getCodAcessorio() > 0){
                        maqacehist.alterarMaquinaAcessorioHist();
                        if (maqacehist.getCodMaquina() == 0){
                            this.limpar();
                        }
                    } else {
                        this.limpar();
                    }
                }

            } catch (SQLException ex) {
                Logger.getLogger(MaquinaAcessorio.class.getName()).log(Level.SEVERE, null, ex);
                this.erros += "Maquina x Acessorio: " + ex + "\n";
            }
        }
    }

    @Override
    public void popular() {
        this.codMaquina = this.dtoConsulta.getCodMaquina();
        this.codAcessorio = this.dtoConsulta.getCodAcessorio();
        this.dataInventAcessorio = this.dtoConsulta.getDataInventAcessorio();
    }
    
    @Override
    public void limpar() {
        this.codMaquina = 0;
        this.codAcessorio = 0;
        this.dataInventAcessorio = null;
    }
    
    public void popularDTO(){
        if (this.dtoConsulta == null){
            this.dtoConsulta = new InventarioMaquinasSoftwares();
            this.dtoConsulta.setCodMaquina(this.codMaquina); 
            this.dtoConsulta.setCodAcessorio(this.codAcessorio);
        }
    }

    public void setCodMaquina(int codMaquina) {
        this.codMaquina = codMaquina;
        this.dtoAtualizacao.setCodMaquina(codMaquina);
        this.dtoConsulta.setCodMaquina(codMaquina);
    }

    public void setCodAcessorio(int codAcessorio) {
        this.codAcessorio = codAcessorio;
        this.dtoAtualizacao.setCodAcessorio(codAcessorio);
        this.dtoConsulta.setCodAcessorio(codAcessorio);
    }

    public void setDataInventAcessorio(Date dataInventAcessorio) {
        this.dataInventAcessorio = dataInventAcessorio;
        this.dtoAtualizacao.setDataInventAcessorio(dataInventAcessorio);
    }

    public int getCodMaquina() {
        return codMaquina;
    }

    public int getCodAcessorio() {
        return codAcessorio;
    }

    public Date getDataInventAcessorio() {
        return dataInventAcessorio;
    }

    public List<String> getLstConsulta() {
        return lstConsulta;
    }
    
}
