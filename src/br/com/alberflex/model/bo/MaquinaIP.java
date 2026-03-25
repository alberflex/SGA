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
 * Criada em 29/11/2017
 * Referencia a tabela INTRANET.MAQUINA_IP
 * 
 */

public class MaquinaIP extends Maquina{
    protected String enderecoIP;
    protected Date dataIpIni;
    
    public void getCadastroMaquinaIP(){
        /*if (this.dtoConsulta == null){
            this.dtoConsulta = new InventarioMaquinasSoftwares();
            this.dtoConsulta.setCodMaquina(this.codMaquina); 
            this.dtoConsulta.setEnderecoIP(this.enderecoIP);
        }*/
        this.popularDTO();
        
        try {
            this.dtoConsulta = new InventarioMaquinasSoftwaresDAO().buscarCadastroMaquinaIP(this.dtoConsulta);
        } catch (SQLException ex) {
            Logger.getLogger(MaquinaIP.class.getName()).log(Level.SEVERE, null, ex);
            this.erros += "Maquina x IP: " + ex + "\n";
        }
        if (this.dtoConsulta != null){
            this.popular();
        } else {
            this.limpar();
        }
    }
    
    public void cadastrarMaquinaIP(){
        boolean validar = false;
        int codMaqSel = this.codMaquina;
        String enderIpSel = this.enderecoIP;
        Date dataIpSel = this.dataIpIni;
        this.dtoConsulta.setCodMaquina(0);
        this.getCadastroMaquinaIP();
        if (this.dtoConsulta != null){
            if (codMaqSel != this.codMaquina) {
                Object[] options = {"Sim", "N\343o"};
                if (JOptionPane.showOptionDialog( null, "Endereço IP já está sendo utilizado na máquina " 
                                                      + new InventarioMaquinasSoftwaresDAO().getEtiquetaMaquina(this.codMaquina) + "\n"
                                                      + "Confirma a alteração?",
                                                  "ATENÇÃO!", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE,
                                                  null, options, options[0] ) == 0) {
                    try {
                        validar = new InventarioMaquinasSoftwaresDAO().excluirMaquinaIP(this.codMaquina);
                        if (validar){
                            MaquinaIpHist maqiphist = new MaquinaIpHist();
                            maqiphist.setCodMaquina(this.codMaquina);
                            maqiphist.getCadastroMaquinaIPHist();
                            if (maqiphist.getEnderecoIP().length() > 0){
                                maqiphist.alterarMaquinaIPHist();
                                if (maqiphist.getCodMaquina() == 0){
                                    validar = true;
                                }
                            } else {
                                validar = true;
                            }
                        }
                        
                    } catch (SQLException ex) {
                        validar = false;
                        Logger.getLogger(MaquinaIP.class.getName()).log(Level.SEVERE, null, ex);
                        this.erros += "Maquina x IP: " + ex + "\n";
                    }
                } else {
                    validar = false;
                }
            } else {
                validar = false;
                this.erros += "Maquina x IP: IP já está cadastrado para a máquina selecionada.\n";
            }
        } else {
            validar = true;
        }
        
        if (validar){
            
            try {
                new InventarioMaquinasSoftwaresDAO().inserirMaquinaIP(this.dtoAtualizacao);
                this.codMaquina = 0;
                this.enderecoIP = enderIpSel;
                this.dtoConsulta = null;
                this.getCadastroMaquinaIP();
                if (this.codMaquina == codMaqSel){
                    MaquinaIpHist maqiphist = new MaquinaIpHist();
                    maqiphist.setCodMaquina(0);
                    maqiphist.setEnderecoIP(this.enderecoIP);
                    maqiphist.getCadastroMaquinaIPHist();
                    if (maqiphist.getCodMaquina() == 0){
                        maqiphist = new MaquinaIpHist();
                        maqiphist.setCodMaquina(codMaqSel);
                        maqiphist.setEnderecoIP(enderIpSel);
                        maqiphist.setDataIpIni(dataIpSel);
                        maqiphist.cadastrarMaquinaIPHist();
                    }
                }
            } catch (SQLException ex) {
                Logger.getLogger(MaquinaIP.class.getName()).log(Level.SEVERE, null, ex);
                this.erros += "Maquina x IP: " + ex + "\n";
            }
        }
    }
    
    public void alterarMaquinaIP(){
        boolean validar = false;
        int codMaqSel = this.codMaquina;
        String enderIPSel = this.enderecoIP;
        Date dataIniSel = this.dataIpIni;
        this.dtoConsulta.setCodMaquina(0);
        this.getCadastroMaquinaIP();
        if (this.dtoConsulta != null){
            if (codMaqSel != this.codMaquina) {
                Object[] options = {"Sim", "N\343o"};
                if (JOptionPane.showOptionDialog( null, "Endereço IP já está sendo utilizado na máquina " 
                                                      + new InventarioMaquinasSoftwaresDAO().getEtiquetaMaquina(this.codMaquina) + "\n"
                                                      + "Confirma a alteração?",
                                                  "ATENÇÃO!", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE,
                                                  null, options, options[0] ) == 0) {
                    try {
                        validar = new InventarioMaquinasSoftwaresDAO().excluirMaquinaIP(this.codMaquina);
                        if (validar){
                            MaquinaIpHist maqiphist = new MaquinaIpHist();
                            maqiphist.setCodMaquina(this.codMaquina);
                            maqiphist.getCadastroMaquinaIPHist();
                            if (maqiphist.getEnderecoIP().length() > 0){
                                maqiphist.alterarMaquinaIPHist();
                                if (maqiphist.getCodMaquina() == 0){
                                    validar = true;
                                }
                            } else {
                                validar = true;
                            }
                        }
                        
                    } catch (SQLException ex) {
                        validar = false;
                        Logger.getLogger(MaquinaIP.class.getName()).log(Level.SEVERE, null, ex);
                        this.erros += "Maquina x IP: " + ex + "\n";
                    }
                } else {
                    validar = false;
                }
            } else {
                validar = false;
                this.erros += "Maquina x IP: IP já está cadastrado para a máquina selecionada.\n";
            }
            
            if (validar){
            
                try {
                    new InventarioMaquinasSoftwaresDAO().atualizarMaquinaIP(this.dtoAtualizacao);
                    this.codMaquina = codMaqSel;
                    this.dtoConsulta = null;
                    this.getCadastroMaquinaIP();
                    if (this.getCodMaquina() == codMaqSel){
                        MaquinaIpHist maqiphist = new MaquinaIpHist();
                        maqiphist.setCodMaquina(this.codMaquina);
                        maqiphist.getCadastroMaquinaIPHist();
                        if (maqiphist.getCodMaquina() == this.codMaquina){
                            maqiphist.alterarMaquinaIPHist();
                        }

                        maqiphist = new MaquinaIpHist();
                        maqiphist.setCodMaquina(codMaqSel);
                        maqiphist.setEnderecoIP(enderIPSel);
                        maqiphist.setDataIpIni(dataIniSel);
                        maqiphist.cadastrarMaquinaIPHist();
                        if (maqiphist.getCodMaquina() == 0){
                            this.limpar();
                        }

                    }
                } catch (SQLException ex) {
                    Logger.getLogger(MaquinaIP.class.getName()).log(Level.SEVERE, null, ex);
                    this.erros += "Maquina x IP: " + ex + "\n";
                }
            }
        } else {
            this.codMaquina = codMaqSel;
            this.enderecoIP = enderIPSel;
            this.popularDTO();
            this.cadastrarMaquinaIP();
        }
        
        
    }
    
    public void excluirMaquinaIP(){
        boolean validar = false;
        this.getCadastroMaquinaIP();
        if (this.dtoConsulta != null){
        
            try {
                validar = new InventarioMaquinasSoftwaresDAO().excluirMaquinaIP(this.codMaquina);
                if (validar){
                    MaquinaIpHist maqiphist = new MaquinaIpHist();
                    maqiphist.setCodMaquina(this.codMaquina);
                    maqiphist.getCadastroMaquinaIPHist();
                    if (maqiphist.getEnderecoIP().length() > 0){
                        maqiphist.alterarMaquinaIPHist();
                        if (maqiphist.getCodMaquina() == 0){
                            this.limpar();
                        }
                    } else {
                        this.limpar();
                    }
                }

            } catch (SQLException ex) {
                Logger.getLogger(MaquinaIP.class.getName()).log(Level.SEVERE, null, ex);
                this.erros += "Maquina x IP: " + ex + "\n";
            }
        }
    }
    
    @Override
    public void popular(){
        this.codMaquina = this.dtoConsulta.getCodMaquina();
        this.enderecoIP = this.dtoConsulta.getEnderecoIP();
        this.dataIpIni = this.dtoConsulta.getDataIpIni();
    }
    
    @Override
    public void limpar(){
        this.codMaquina = 0;
        this.enderecoIP = "";
        this.dataIpIni = null;
    }
    
    public void popularDTO(){
        if (this.dtoConsulta == null){
            this.dtoConsulta = new InventarioMaquinasSoftwares();
            this.dtoConsulta.setCodMaquina(this.codMaquina); 
            this.dtoConsulta.setEnderecoIP(this.enderecoIP);
        }
    }

    public void setEnderecoIP(String enderecoIP) {
        this.enderecoIP = enderecoIP;
        this.dtoAtualizacao.setEnderecoIP(enderecoIP);
        this.dtoConsulta.setEnderecoIP(enderecoIP);
    }

    public void setDataIpIni(Date dataIpIni) {
        this.dataIpIni = dataIpIni;
        this.dtoAtualizacao.setDataIpIni(dataIpIni);
    }

    public String getEnderecoIP() {
        return enderecoIP;
    }
    
    public Date getDataIpIni() {
        return dataIpIni;
    }
    
}
