/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package br.com.alberflex.model.dto;

import java.math.BigDecimal;
import java.util.Date;

/**
 * Referente a tabela OBF_PARAMETRO_ITEM
 * @author icorrea
 * @since 24/01/2020
 * @version 1.0
 */
public class ObfParametroItem extends Item {
    
    private String campo; 
    private String descricaoCampo;  
    private String campoTexto; 
    private Date campoData;                                                                                           
    private long campoInteiro; 
    private BigDecimal campoDecimal;

    public ObfParametroItem() {
    }

    public ObfParametroItem(Empresa empresa, String codItem) {
        super(empresa, codItem);
    }

    public String getCampo() {
        return campo;
    }

    public void setCampo(String campo) {
        this.campo = campo;
    }

    public String getDescricaoCampo() {
        return descricaoCampo;
    }

    public void setDescricaoCampo(String descricaoCampo) {
        this.descricaoCampo = descricaoCampo;
    }

    public String getCampoTexto() {
        return campoTexto;
    }

    public void setCampoTexto(String campoTexto) {
        this.campoTexto = campoTexto;
    }

    public Date getCampoData() {
        return campoData;
    }

    public void setCampoData(Date campoData) {
        this.campoData = campoData;
    }

    public long getCampoInteiro() {
        return campoInteiro;
    }

    public void setCampoInteiro(long campoInteiro) {
        this.campoInteiro = campoInteiro;
    }

    public BigDecimal getCampoDecimal() {
        return campoDecimal;
    }

    public void setCampoDecimal(BigDecimal campoDecimal) {
        this.campoDecimal = campoDecimal;
    }
    
}
