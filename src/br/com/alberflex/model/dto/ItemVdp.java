/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package br.com.alberflex.model.dto;

import java.math.BigDecimal;

/**
 * Referente a tabela ITEM_VDP
 * @author icorrea
 * @since 24/01/2020
 * @version 1.0
 */
public class ItemVdp extends Item {
    
    private BigDecimal preUnitBrut; 
    private String codGrupoItem; 
    private String iesListaPreco;
    private BigDecimal preUnitBrutExp; 
    private String codTipCarteira;

    public ItemVdp() {
    }

    public ItemVdp(Empresa empresa, String codItem) {
        super(empresa, codItem);
    }

    public ItemVdp(Empresa empresa, String codItem, BigDecimal preUnitBrut, String codGrupoItem, 
            String iesListaPreco, BigDecimal preUnitBrutExp, String codTipCarteira) {
        
        super(empresa, codItem);
        this.preUnitBrut = preUnitBrut;
        this.codGrupoItem = codGrupoItem;
        this.iesListaPreco = iesListaPreco;
        this.preUnitBrutExp = preUnitBrutExp;
        this.codTipCarteira = codTipCarteira;
        
    }

    public BigDecimal getPreUnitBrut() {
        return preUnitBrut;
    }

    public void setPreUnitBrut(BigDecimal preUnitBrut) {
        this.preUnitBrut = preUnitBrut;
    }

    public String getCodGrupoItem() {
        return codGrupoItem;
    }

    public void setCodGrupoItem(String codGrupoItem) {
        this.codGrupoItem = codGrupoItem;
    }

    public String getIesListaPreco() {
        return iesListaPreco;
    }

    public void setIesListaPreco(String iesListaPreco) {
        this.iesListaPreco = iesListaPreco;
    }

    public BigDecimal getPreUnitBrutExp() {
        return preUnitBrutExp;
    }

    public void setPreUnitBrutExp(BigDecimal preUnitBrutExp) {
        this.preUnitBrutExp = preUnitBrutExp;
    }

    public String getCodTipCarteira() {
        return codTipCarteira;
    }

    public void setCodTipCarteira(String codTipCarteira) {
        this.codTipCarteira = codTipCarteira;
    }
    
}
