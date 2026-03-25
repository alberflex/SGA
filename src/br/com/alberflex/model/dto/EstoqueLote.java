package br.com.alberflex.model.dto;

import java.math.BigDecimal;

/**
 * Referência à tabela LOGIX.ESTOQUE_LOTE
 * @author Israel Murat Corrêa
 * @since 03/11/2020
 */
public class EstoqueLote {
    
    private Empresa empresa;
    private Item item;
    private Local local;
    private String numLote;
    private String iesSituaQtd;
    private BigDecimal qtdSaldo;
    private long numTrasac;

    public Empresa getEmpresa() {
        return empresa;
    }

    public void setEmpresa(Empresa empresa) {
        this.empresa = empresa;
    }

    public Item getItem() {
        return item;
    }

    public void setItem(Item item) {
        this.item = item;
    }

    public Local getLocal() {
        return local;
    }

    public void setLocal(Local local) {
        this.local = local;
    }

    public String getNumLote() {
        return numLote;
    }

    public void setNumLote(String numLote) {
        this.numLote = numLote;
    }

    public String getIesSituaQtd() {
        return iesSituaQtd;
    }

    public void setIesSituaQtd(String iesSituaQtd) {
        this.iesSituaQtd = iesSituaQtd;
    }

    public BigDecimal getQtdSaldo() {
        return qtdSaldo;
    }

    public void setQtdSaldo(BigDecimal qtdSaldo) {
        this.qtdSaldo = qtdSaldo;
    }

    public long getNumTrasac() {
        return numTrasac;
    }

    public void setNumTrasac(long numTrasac) {
        this.numTrasac = numTrasac;
    }
    
}