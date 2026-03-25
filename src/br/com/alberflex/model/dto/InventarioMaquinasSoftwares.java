/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package br.com.alberflex.model.dto;

import java.util.Date;

/**
 *
 * @author icorrea
 * Criada em 30/11/2017
 * 
 */
public class InventarioMaquinasSoftwares {
    private int codMaquina;
    private int codAcessorio;
    private String NumSerie;
    private String tipoAcessorio;
    private String modeloAcessorio;
    private String marcaAcessorio;
    private String statusAcessorio;
    private Date dataCompraAcessorio;
    private int nfAcessorio;
    private Date dataInventAcessorio;
    private Date dataRemAcessorio;
    private String Etiqueta;
    private String tipoMaquina;
    private String marcaMaquina;
    private String Modelo;
    private String Status;
    private int nfMaquina;
    private String tamHd;
    private String MemoriaRam;
    private Date dataCompraMaquina;
    private String Processador;
    private String obsMaquina;
    private String enderecoIP;
    private Date dataIpIni;
    private Date dataIpFim;
    private int codSoftware;
    private String descSoftware;                   
    private String licSoftware;
    private Date dataCompraSoftware;
    private int nfSoftware;
    private String tipoLicenca;
    private Date dataInstSoftware;
    private Date dataRemSoftware;
    private int codDepartamento;
    private String descDepartamento;
    private String codUsuario;
    private String nomeUsuario;
    private Date dataAtribMaqUsuario;
    private Date dataRemMaqUsuario;
    private int numPatrimonio;

    public int getCodMaquina() {
        return codMaquina;
    }

    public void setCodMaquina(int codMaquina) {
        this.codMaquina = codMaquina;
    }

    public String getEtiqueta() {
        return Etiqueta;
    }

    public void setEtiqueta(String Etiqueta) {
        this.Etiqueta = Etiqueta;
    }

    public String getTipoMaquina() {
        return tipoMaquina;
    }

    public void setTipoMaquina(String tipoMaquina) {
        this.tipoMaquina = tipoMaquina;
    }
    
    public String getMarcaMaquina() {
        return marcaMaquina;
    }

    public void setMarcaMaquina(String marcaMaquina) {
        this.marcaMaquina = marcaMaquina;
    }

    public String getModelo() {
        return Modelo;
    }

    public void setModelo(String Modelo) {
        this.Modelo = Modelo;
    }

    public String getStatus() {
        return Status;
    }

    public void setStatus(String Status) {
        this.Status = Status;
    }

    public int getNfMaquina() {
        return nfMaquina;
    }

    public void setNfMaquina(int nfMaquina) {
        this.nfMaquina = nfMaquina;
    }

    public String getTamHd() {
        return tamHd;
    }

    public void setTamHd(String tamHd) {
        this.tamHd = tamHd;
    }

    public String getMemoriaRam() {
        return MemoriaRam;
    }

    public void setMemoriaRam(String MemoriaRam) {
        this.MemoriaRam = MemoriaRam;
    }

    public Date getDataCompraMaquina() {
        return dataCompraMaquina;
    }

    public void setDataCompraMaquina(Date dataCompraMaquina) {
        this.dataCompraMaquina = dataCompraMaquina;
    }

    public String getProcessador() {
        return Processador;
    }

    public void setProcessador(String Processador) {
        this.Processador = Processador;
    }

    public String getObsMaquina() {
        return obsMaquina;
    }

    public void setObsMaquina(String obsMaquina) {
        this.obsMaquina = obsMaquina;
    }

    public String getEnderecoIP() {
        return enderecoIP;
    }

    public void setEnderecoIP(String enderecoIP) {
        this.enderecoIP = enderecoIP;
    }

    public Date getDataIpIni() {
        return dataIpIni;
    }

    public void setDataIpIni(Date dataIpIni) {
        this.dataIpIni = dataIpIni;
    }

    public Date getDataIpFim() {
        return dataIpFim;
    }

    public void setDataIpFim(Date dataIpFim) {
        this.dataIpFim = dataIpFim;
    }

    public int getCodSoftware() {
        return codSoftware;
    }

    public void setCodSoftware(int codSoftware) {
        this.codSoftware = codSoftware;
    }

    public String getDescSoftware() {
        return descSoftware;
    }

    public void setDescSoftware(String descSoftware) {
        this.descSoftware = descSoftware;
    }

    public String getLicSoftware() {
        return licSoftware;
    }

    public void setLicSoftware(String licSoftware) {
        this.licSoftware = licSoftware;
    }

    public Date getDataCompraSoftware() {
        return dataCompraSoftware;
    }

    public void setDataCompraSoftware(Date dataCompraSoftware) {
        this.dataCompraSoftware = dataCompraSoftware;
    }

    public int getNfSoftware() {
        return nfSoftware;
    }

    public void setNfSoftware(int nfSoftware) {
        this.nfSoftware = nfSoftware;
    }

    public String getTipoLicenca() {
        return tipoLicenca;
    }

    public void setTipoLicenca(String tipoLicenca) {
        this.tipoLicenca = tipoLicenca;
    }

    public Date getDataInstSoftware() {
        return dataInstSoftware;
    }

    public void setDataInstSoftware(Date dataInstSoftware) {
        this.dataInstSoftware = dataInstSoftware;
    }

    public Date getDataRemSoftware() {
        return dataRemSoftware;
    }

    public void setDataRemSoftware(Date dataRemSoftware) {
        this.dataRemSoftware = dataRemSoftware;
    }

    public int getCodDepartamento() {
        return codDepartamento;
    }

    public void setCodDepartamento(int codDepartamento) {
        this.codDepartamento = codDepartamento;
    }

    public String getDescDepartamento() {
        return descDepartamento;
    }

    public void setDescDepartamento(String descDepartamento) {
        this.descDepartamento = descDepartamento;
    }

    public String getCodUsuario() {
        return codUsuario;
    }

    public void setCodUsuario(String codUsuario) {
        this.codUsuario = codUsuario;
    }

    public String getNomeUsuario() {
        return nomeUsuario;
    }

    public void setNomeUsuario(String nomeUsuario) {
        this.nomeUsuario = nomeUsuario;
    }

    public Date getDataAtribMaqUsuario() {
        return dataAtribMaqUsuario;
    }

    public void setDataAtribMaqUsuario(Date dataAtribMaqUsuario) {
        this.dataAtribMaqUsuario = dataAtribMaqUsuario;
    }

    public Date getDataRemMaqUsuario() {
        return dataRemMaqUsuario;
    }

    public void setDataRemMaqUsuario(Date dataRemMaqUsuario) {
        this.dataRemMaqUsuario = dataRemMaqUsuario;
    }
    
    public int getCodAcessorio() {
        return codAcessorio;
    }

    public void setCodAcessorio(int codAcessorio) {
        this.codAcessorio = codAcessorio;
    }

    public String getNumSerie() {
        return NumSerie;
    }

    public void setNumSerie(String NumSerie) {
        this.NumSerie = NumSerie;
    }

    public String getTipoAcessorio() {
        return tipoAcessorio;
    }

    public void setTipoAcessorio(String tipoAcessorio) {
        this.tipoAcessorio = tipoAcessorio;
    }

    public String getModeloAcessorio() {
        return modeloAcessorio;
    }

    public void setModeloAcessorio(String modeloAcessorio) {
        this.modeloAcessorio = modeloAcessorio;
    }

    public String getMarcaAcessorio() {
        return marcaAcessorio;
    }

    public void setMarcaAcessorio(String marcaAcessorio) {
        this.marcaAcessorio = marcaAcessorio;
    }

    public String getStatusAcessorio() {
        return statusAcessorio;
    }

    public void setStatusAcessorio(String statusAcessorio) {
        this.statusAcessorio = statusAcessorio;
    }

    public Date getDataCompraAcessorio() {
        return dataCompraAcessorio;
    }

    public void setDataCompraAcessorio(Date dataCompraAcessorio) {
        this.dataCompraAcessorio = dataCompraAcessorio;
    }

    public int getNfAcessorio() {
        return nfAcessorio;
    }

    public void setNfAcessorio(int nfAcessorio) {
        this.nfAcessorio = nfAcessorio;
    }

    public Date getDataInventAcessorio() {
        return dataInventAcessorio;
    }

    public void setDataInventAcessorio(Date dataInventAcessorio) {
        this.dataInventAcessorio = dataInventAcessorio;
    }

    public Date getDataRemAcessorio() {
        return dataRemAcessorio;
    }

    public void setDataRemAcessorio(Date dataRemAcessorio) {
        this.dataRemAcessorio = dataRemAcessorio;
    }

    public int getNumPatrimonio() {
        return numPatrimonio;
    }

    public void setNumPatrimonio(int numPatrimonio) {
        this.numPatrimonio = numPatrimonio;
    }
    
}
