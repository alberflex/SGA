/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package br.com.alberflex.model.dto;

import java.math.BigDecimal;
import java.sql.Timestamp;

/**
 * @author Israel Murat Corrêa
 * @version 4.0
 * @since  12/07/2019
 * @update 06/09/2019 | 17/10/2019 - icorrea | 29/10/2019
 */
public class AlbContReceb extends PedidoSup {
    
    private String tipoEntrega;
    private int notaFiscal;
    private BigDecimal qtdFornec;
    private String uniMedFornec;
    private BigDecimal qtdCont;
    private String uniMedCont;
    private Timestamp dataReceb;
    private String Usuario;
    private String Observacao;
    private BigDecimal valUnitFornec;
    private BigDecimal difPercentual;
    private BigDecimal fatConversao;
    private BigDecimal novoValUnit;
    private String situacao;
    private String aprovDifTolera;
    private String usuAprov;
    private Timestamp datHorAprov;
    private int numSeqLanc;
    private BigDecimal medidaItem;
    private OrdemSup ordemSup;

    public String getTipoEntrega() {
        return tipoEntrega;
    }

    public void setTipoEntrega(String tipoEntrega) {
        this.tipoEntrega = tipoEntrega;
    }

    public int getNotaFiscal() {
        return notaFiscal;
    }

    public void setNotaFiscal(int notaFiscal) {
        this.notaFiscal = notaFiscal;
    }

    public BigDecimal getQtdFornec() {
        return qtdFornec;
    }

    public void setQtdFornec(BigDecimal qtdFornec) {
        this.qtdFornec = qtdFornec;
    }

    public String getUniMedFornec() {
        return uniMedFornec;
    }

    public void setUniMedFornec(String uniMedFornec) {
        this.uniMedFornec = uniMedFornec;
    }

    public BigDecimal getQtdCont() {
        return qtdCont;
    }

    public void setQtdCont(BigDecimal qtdCont) {
        this.qtdCont = qtdCont;
    }

    public String getUniMedCont() {
        return uniMedCont;
    }

    public void setUniMedCont(String uniMedCont) {
        this.uniMedCont = uniMedCont;
    }

    public Timestamp getDataReceb() {
        return dataReceb;
    }

    public void setDataReceb(Timestamp dataReceb) {
        this.dataReceb = dataReceb;
    }

    public String getUsuario() {
        return Usuario;
    }

    public void setUsuario(String Usuario) {
        this.Usuario = Usuario;
    }

    public String getObservacao() {
        return Observacao;
    }

    public void setObservacao(String Observacao) {
        this.Observacao = Observacao;
    }

    public BigDecimal getValUnitFornec() {
        return valUnitFornec;
    }

    public void setValUnitFornec(BigDecimal valUnitFornec) {
        this.valUnitFornec = valUnitFornec;
    }

    public BigDecimal getDifPercentual() {
        return difPercentual;
    }

    public void setDifPercentual(BigDecimal difPercentual) {
        this.difPercentual = difPercentual;
    }

    public BigDecimal getFatConversao() {
        return fatConversao;
    }

    public void setFatConversao(BigDecimal fatConversao) {
        this.fatConversao = fatConversao;
    }

    public BigDecimal getNovoValUnit() {
        return novoValUnit;
    }

    public void setNovoValUnit(BigDecimal novoValUnit) {
        this.novoValUnit = novoValUnit;
    }

    public String getSituacao() {
        return situacao;
    }

    public void setSituacao(String situacao) {
        this.situacao = situacao;
    }

    public String getAprovDifTolera() {
        return aprovDifTolera;
    }

    public void setAprovDifTolera(String aprovDifTolera) {
        this.aprovDifTolera = aprovDifTolera;
    }

    public String getUsuAprov() {
        return usuAprov;
    }

    public void setUsuAprov(String usuAprov) {
        this.usuAprov = usuAprov;
    }

    public Timestamp getDatHorAprov() {
        return datHorAprov;
    }

    public void setDatHorAprov(Timestamp datHorAprov) {
        this.datHorAprov = datHorAprov;
    }

    public int getNumSeqLanc() {
        return numSeqLanc;
    }

    public void setNumSeqLanc(int numSeqLanc) {
        this.numSeqLanc = numSeqLanc;
    }

    public BigDecimal getMedidaItem() {
        return medidaItem;
    }

    public void setMedidaItem(BigDecimal medidaItem) {
        this.medidaItem = medidaItem;
    }

    public OrdemSup getOrdemSup() {
        return ordemSup;
    }

    public void setOrdemSup(OrdemSup ordemSup) {
        this.ordemSup = ordemSup;
    }
    
}
