/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package br.com.alberflex.model.dto;

import java.math.BigDecimal;

/**
 * Referente a tabela ITEM_CUSTO
 * @author icorrea
 * @since 24/01/2020
 * @version 1.0
 */
public class ItemCusto extends Item {
    
    protected BigDecimal cusUnitMedio;
    protected BigDecimal cusUnitForte;
    protected String codCompCust;
    private ItemCustoAudit itemCustoAudit;
    

    public ItemCusto() {
    }

    public ItemCusto(Empresa empresa, String codItem) {
        super(empresa, codItem);
    }

    public ItemCusto(Empresa empresa, String codItem, BigDecimal cusUnitMedio, 
            BigDecimal cusUnitForte, String codCompCust) {
        
        super(empresa, codItem);
        this.cusUnitMedio = cusUnitMedio;
        this.cusUnitForte = cusUnitForte;
        this.codCompCust = codCompCust;
        
    }

    public BigDecimal getCusUnitMedio() {
        return cusUnitMedio;
    }

    public void setCusUnitMedio(BigDecimal cusUnitMedio) {
        this.cusUnitMedio = cusUnitMedio;
    }

    public BigDecimal getCusUnitForte() {
        return cusUnitForte;
    }

    public void setCusUnitForte(BigDecimal cusUnitForte) {
        this.cusUnitForte = cusUnitForte;
    }

    public String getCodCompCust() {
        return codCompCust;
    }

    public void setCodCompCust(String codCompCust) {
        this.codCompCust = codCompCust;
    }

    public ItemCustoAudit getItemCustoAudit() {
        return itemCustoAudit;
    }

    public void setItemCustoAudit(ItemCustoAudit itemCustoAudit) {
        this.itemCustoAudit = itemCustoAudit;
    }
    
}
