/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package br.com.alberflex.model.dto;

import java.math.BigDecimal;
import java.sql.Timestamp;

/**
 * Referente a tabela ITEM_SUP_COMPL
 * @author icorrea
 * @since 24/01/2020
 * @version 1.0
 */
public class ItemSupCompl extends ItemSup {
    
    private long codFiscalCompl; 
    private Timestamp datHrUltAtualiz; 
    private String usuario; 
    private String programa;
    private String observacao; 
    private String reservado; 
    private BigDecimal demandaIntelig; 
    private BigDecimal demandaMedia;
    private BigDecimal desvioDemanda; 
    private BigDecimal desvTempoRessup; 
    private BigDecimal desvioCombinado;
    private BigDecimal valFuncao; 
    private BigDecimal indDistribNormal;

    public ItemSupCompl() {
    }

    public ItemSupCompl(Empresa empresa, String codItem) {
        super(empresa, codItem);
    }
    
    public long getCodFiscalCompl() {
        return codFiscalCompl;
    }

    public void setCodFiscalCompl(long codFiscalCompl) {
        this.codFiscalCompl = codFiscalCompl;
    }

    public Timestamp getDatHrUltAtualiz() {
        return datHrUltAtualiz;
    }

    public void setDatHrUltAtualiz(Timestamp datHrUltAtualiz) {
        this.datHrUltAtualiz = datHrUltAtualiz;
    }

    public String getUsuario() {
        return usuario;
    }

    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }

    public String getPrograma() {
        return programa;
    }

    public void setPrograma(String programa) {
        this.programa = programa;
    }

    public String getObservacao() {
        return observacao;
    }

    public void setObservacao(String observacao) {
        this.observacao = observacao;
    }

    public String getReservado() {
        return reservado;
    }

    public void setReservado(String reservado) {
        this.reservado = reservado;
    }

    public BigDecimal getDemandaIntelig() {
        return demandaIntelig;
    }

    public void setDemandaIntelig(BigDecimal demandaIntelig) {
        this.demandaIntelig = demandaIntelig;
    }

    public BigDecimal getDemandaMedia() {
        return demandaMedia;
    }

    public void setDemandaMedia(BigDecimal demandaMedia) {
        this.demandaMedia = demandaMedia;
    }

    public BigDecimal getDesvioDemanda() {
        return desvioDemanda;
    }

    public void setDesvioDemanda(BigDecimal desvioDemanda) {
        this.desvioDemanda = desvioDemanda;
    }

    public BigDecimal getDesvTempoRessup() {
        return desvTempoRessup;
    }

    public void setDesvTempoRessup(BigDecimal desvTempoRessup) {
        this.desvTempoRessup = desvTempoRessup;
    }

    public BigDecimal getDesvioCombinado() {
        return desvioCombinado;
    }

    public void setDesvioCombinado(BigDecimal desvioCombinado) {
        this.desvioCombinado = desvioCombinado;
    }

    public BigDecimal getValFuncao() {
        return valFuncao;
    }

    public void setValFuncao(BigDecimal valFuncao) {
        this.valFuncao = valFuncao;
    }

    public BigDecimal getIndDistribNormal() {
        return indDistribNormal;
    }

    public void setIndDistribNormal(BigDecimal indDistribNormal) {
        this.indDistribNormal = indDistribNormal;
    }
    
}
