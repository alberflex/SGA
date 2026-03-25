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
 * Criada em 29/11/2017
 * Referencia a tabela INTRANET.MAQUINA
 * 
 */

public class Maquina extends InventarioTI{
    
    protected int codMaquina;
    protected String Etiqueta;
    protected String tipoMaquina;
    protected String marcaMaquina;
    protected String Modelo;
    protected String Status;
    protected int NotaFiscal;
    protected String tamHd;
    protected String MemoriaRam;
    protected Date dataCompraMaquina;
    protected String Processador;
    protected String Observacao;
    protected int numPatrimonio;
    
    public Maquina(){
        this.dtoConsulta = new InventarioMaquinasSoftwares();
        this.dtoAtualizacao = new InventarioMaquinasSoftwares();
    }
    
    @Override
    public void getCadastroMaquina() {
        if (this.dtoConsulta == null){
            this.dtoConsulta = new InventarioMaquinasSoftwares();
            this.dtoConsulta.setCodMaquina(this.codMaquina);
            this.dtoConsulta.setEtiqueta(this.Etiqueta);
        }
        
        super.getCadastroMaquina();
        if (this.dtoConsulta != null){
            this.popular();
        } else {
            this.limpar();
        }
    }
    
    
    public void cadastrarMaquina(){
        String etiqSel = this.Etiqueta;
        this.getCadastroMaquina();
        if (this.dtoConsulta != null){
            this.erros += "Maquina: Máquina já cadastrada.\n";
        } else {
            try {
                new InventarioMaquinasSoftwaresDAO().inserirMaquina(this.dtoAtualizacao);
                this.Etiqueta = etiqSel;
                this.getCadastroMaquina();
            } catch (SQLException ex) {
                Logger.getLogger(Maquina.class.getName()).log(Level.SEVERE, null, ex);
                this.erros += "Maquina: " + ex + "\n"; 
            }
        }
    }
    
    public void alterarMaquina(){
        this.getCadastroMaquina();
        if (this.dtoConsulta == null){
            this.erros += "Maquina: Máquina não cadastrada.\n";
        } else {
            try {
                if (new InventarioMaquinasSoftwaresDAO().atualizarMaquina(this.dtoAtualizacao)){
                    this.getCadastroMaquina();
                }
            } catch (SQLException ex) {
                Logger.getLogger(Maquina.class.getName()).log(Level.SEVERE, null, ex);
                this.erros += "Maquina: " + ex + "\n"; 
            }
        }
    }
    
    
    @Override
    public void popular() {
        this.codMaquina = this.dtoConsulta.getCodMaquina();
        this.Etiqueta = this.dtoConsulta.getEtiqueta();
        this.tipoMaquina = this.dtoConsulta.getTipoMaquina();
        this.Modelo = this.dtoConsulta.getModelo();
        this.Status = this.dtoConsulta.getStatus();
        this.NotaFiscal = this.dtoConsulta.getNfMaquina();
        this.tamHd = this.dtoConsulta.getTamHd();
        this.MemoriaRam = this.dtoConsulta.getMemoriaRam();
        this.dataCompraMaquina = this.dtoConsulta.getDataCompraMaquina();
        this.Processador = this.dtoConsulta.getProcessador();
        this.Observacao = this.dtoConsulta.getObsMaquina();
        this.marcaMaquina = this.dtoConsulta.getMarcaMaquina();
        this.numPatrimonio = this.dtoConsulta.getNumPatrimonio();
    }
    
    @Override
    public void limpar() {
        this.codMaquina = 0;
        this.Etiqueta = "";
        this.tipoMaquina = "";
        this.Modelo = "";
        this.Status = "";
        this.NotaFiscal = 0;
        this.tamHd = "";
        this.MemoriaRam = "";
        this.dataCompraMaquina = null;
        this.Processador = "";
        this.Observacao = "";
        this.marcaMaquina = "";
        this.numPatrimonio = 0;
    }

    public void setCodMaquina(int codMaquina) {
        this.codMaquina = codMaquina;
        this.dtoAtualizacao.setCodMaquina(codMaquina);
        this.dtoConsulta.setCodMaquina(codMaquina);
    }

    public void setEtiqueta(String Etiqueta) {
        this.Etiqueta = Etiqueta;
        this.dtoAtualizacao.setEtiqueta(Etiqueta);
        this.dtoConsulta.setEtiqueta(Etiqueta);
    }

    public void setTipoMaquina(String tipoMaquina) {
        this.tipoMaquina = tipoMaquina;
        this.dtoAtualizacao.setTipoMaquina(tipoMaquina);
    }

    public void setMarcaMaquina(String marcaMaquina) {
        this.marcaMaquina = marcaMaquina;
        this.dtoAtualizacao.setMarcaMaquina(marcaMaquina);
    }

    public void setModelo(String Modelo) {
        this.Modelo = Modelo;
        this.dtoAtualizacao.setModelo(Modelo);
    }

    public void setStatus(String Status) {
        this.Status = Status;
        this.dtoAtualizacao.setStatus(Status);
    }

    public void setNotaFiscal(int NotaFiscal) {
        this.NotaFiscal = NotaFiscal;
        this.dtoAtualizacao.setNfMaquina(NotaFiscal);
    }

    public void setTamHd(String tamHd) {
        this.tamHd = tamHd;
        this.dtoAtualizacao.setTamHd(tamHd);
    }

    public void setMemoriaRam(String MemoriaRam) {
        this.MemoriaRam = MemoriaRam;
        this.dtoAtualizacao.setMemoriaRam(MemoriaRam);
    }

    public void setDataCompraMaquina(Date dataCompraMaquina) {
        this.dataCompraMaquina = dataCompraMaquina;
        this.dtoAtualizacao.setDataCompraMaquina(dataCompraMaquina);
    }

    public void setProcessador(String Processador) {
        this.Processador = Processador;
        this.dtoAtualizacao.setProcessador(Processador);
    }

    public void setObservacao(String Observacao) {
        this.Observacao = Observacao;
        this.dtoAtualizacao.setObsMaquina(Observacao);
    }

    public void setNumPatrimonio(int numPatrimonio) {
        this.numPatrimonio = numPatrimonio;
        this.dtoAtualizacao.setNumPatrimonio(numPatrimonio);
    }

    public int getCodMaquina() {
        return codMaquina;
    }

    public String getEtiqueta() {
        return Etiqueta;
    }

    public String getTipoMaquina() {
        return tipoMaquina;
    }

    public String getMarcaMaquina() {
        return marcaMaquina;
    }

    public String getModelo() {
        return Modelo;
    }

    public String getStatus() {
        return Status;
    }

    public int getNotaFiscal() {
        return NotaFiscal;
    }

    public String getTamHd() {
        return tamHd;
    }

    public String getMemoriaRam() {
        return MemoriaRam;
    }

    public Date getDataCompraMaquina() {
        return dataCompraMaquina;
    }

    public String getProcessador() {
        return Processador;
    }

    public String getObservacao() {
        return Observacao;
    }

    public int getNumPatrimonio() {
        return numPatrimonio;
    }
    
}
