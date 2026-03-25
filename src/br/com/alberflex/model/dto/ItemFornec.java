/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package br.com.alberflex.model.dto;

import java.math.BigDecimal;

/**
 *
 * @author azullo
 */
public class ItemFornec {
    private String codEmpresa;
    private String codItem;
    private String codFornecedor;
    private int conPgto;
    private int codModEmbarque;
    private int codMoeda;
    private BigDecimal qtdLoteMaximo;
    private BigDecimal qtdLoteMinimo;
    private BigDecimal qtdLoteMultiplo;
    private String codUnidMedForn;
    private BigDecimal fatConverFornec;

    public BigDecimal getQtdLoteMaximo() {
        return qtdLoteMaximo;
    }

    public void setQtdLoteMaximo(BigDecimal qtdLoteMaximo) {
        this.qtdLoteMaximo = qtdLoteMaximo;
    }

    public BigDecimal getQtdLoteMinimo() {
        return qtdLoteMinimo;
    }

    public void setQtdLoteMinimo(BigDecimal qtdLoteMinimo) {
        this.qtdLoteMinimo = qtdLoteMinimo;
    }

    public BigDecimal getQtdLoteMultiplo() {
        return qtdLoteMultiplo;
    }

    public void setQtdLoteMultiplo(BigDecimal qtdLoteMultiplo) {
        this.qtdLoteMultiplo = qtdLoteMultiplo;
    }

    
    public String getCodEmpresa() {
        return codEmpresa;
    }

    public void setCodEmpresa(String codEmpresa) {
        this.codEmpresa = codEmpresa;
    }

    public String getCodItem() {
        return codItem;
    }

    public void setCodItem(String codItem) {
        this.codItem = codItem;
    }

    public String getCodFornecedor() {
        return codFornecedor;
    }

    public void setCodFornecedor(String codFornecedor) {
        this.codFornecedor = codFornecedor;
    }

    public int getConPgto() {
        return conPgto;
    }

    public void setConPgto(int conPgto) {
        this.conPgto = conPgto;
    }

    public int getCodModEmbarque() {
        return codModEmbarque;
    }

    public void setCodModEmbarque(int codModEmbarque) {
        this.codModEmbarque = codModEmbarque;
    }

    public int getCodMoeda() {
        return codMoeda;
    }

    public void setCodMoeda(int codMoeda) {
        this.codMoeda = codMoeda;
    }

    public String getCodUnidMedForn() {
        return codUnidMedForn;
    }

    public void setCodUnidMedForn(String codUnidMedForn) {
        this.codUnidMedForn = codUnidMedForn;
    }

    public BigDecimal getFatConverFornec() {
        return fatConverFornec;
    }

    public void setFatConverFornec(BigDecimal fatConverFornec) {
        this.fatConverFornec = fatConverFornec;
    }
    
}
