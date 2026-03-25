/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package br.com.alberflex.model.dto;

import java.math.BigDecimal;

/**
 * Referente a tabela ITEM_EMBALAGEM
 * @author icorrea
 * @since 24/01/2020
 * @version 1.0
 */
public class ItemEmbalagem extends Item {
    
    private String codEmbal; 
    private String iesTipEmbal; 
    private BigDecimal qtdPadrEmbal; 
    private BigDecimal volPadrEmbal;
    private long numTransac; 
    private String indMultiVolume;

    public ItemEmbalagem() {
    }

    public ItemEmbalagem(Empresa empresa, String codItem) {
        super(empresa, codItem);
    }

    public ItemEmbalagem(Empresa empresa, String codItem, String iesTipEmbal, BigDecimal qtdPadrEmbal, 
            BigDecimal volPadrEmbal, String indMultiVolume) {
        
        super(empresa, codItem);
        this.iesTipEmbal = iesTipEmbal;
        this.qtdPadrEmbal = qtdPadrEmbal;
        this.volPadrEmbal = volPadrEmbal;
        this.indMultiVolume = indMultiVolume;
        
    }

    public String getCodEmbal() {
        return codEmbal;
    }

    public void setCodEmbal(String codEmbal) {
        this.codEmbal = codEmbal;
    }

    public String getIesTipEmbal() {
        return iesTipEmbal;
    }

    public void setIesTipEmbal(String iesTipEmbal) {
        this.iesTipEmbal = iesTipEmbal;
    }

    public BigDecimal getQtdPadrEmbal() {
        return qtdPadrEmbal;
    }

    public void setQtdPadrEmbal(BigDecimal qtdPadrEmbal) {
        this.qtdPadrEmbal = qtdPadrEmbal;
    }

    public BigDecimal getVolPadrEmbal() {
        return volPadrEmbal;
    }

    public void setVolPadrEmbal(BigDecimal volPadrEmbal) {
        this.volPadrEmbal = volPadrEmbal;
    }

    public long getNumTransac() {
        return numTransac;
    }

    public void setNumTransac(long numTransac) {
        this.numTransac = numTransac;
    }

    public String getIndMultiVolume() {
        return indMultiVolume;
    }

    public void setIndMultiVolume(String indMultiVolume) {
        this.indMultiVolume = indMultiVolume;
    }
    
}
