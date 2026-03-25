/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package br.com.alberflex.model.dto;

import java.math.BigDecimal;
import java.util.Date;

/**
 *
 * @author icorrea
 */
public class AlbXmlOc {
    private String codEmpresa;
    private int numNF;
    private int numSeqNf;
    private String codFornecedor;
    private String codItemFornec;
    private String denItemFornec;
    private String codST;
    private int codCFOP;
    private BigDecimal perIPI;
    private BigDecimal qtdItem;
    private BigDecimal valUnit;
    private int codTipDespesa;
    private String codUniFuncio;
    private String numContaDebDesp; 
    private int codComprador;
    private String codItem;
    private Date dataEntrega;
    private int numSeqItens;

    public String getCodEmpresa() {
        return codEmpresa;
    }

    public void setCodEmpresa(String codEmpresa) {
        this.codEmpresa = codEmpresa;
    }

    public int getNumNF() {
        return numNF;
    }

    public void setNumNF(int numNF) {
        this.numNF = numNF;
    }

    public int getNumSeqNf() {
        return numSeqNf;
    }

    public void setNumSeqNf(int numSeqNf) {
        this.numSeqNf = numSeqNf;
    }

    public String getCodFornecedor() {
        return codFornecedor;
    }

    public void setCodFornecedor(String codFornecedor) {
        this.codFornecedor = codFornecedor;
    }

    public String getCodItemFornec() {
        return codItemFornec;
    }

    public void setCodItemFornec(String codItemFornec) {
        this.codItemFornec = codItemFornec;
    }

    public String getDenItemFornec() {
        return denItemFornec;
    }

    public void setDenItemFornec(String denItemFornec) {
        this.denItemFornec = denItemFornec;
    }

    public String getCodST() {
        return codST;
    }

    public void setCodST(String codST) {
        this.codST = codST;
    }

    public int getCodCFOP() {
        return codCFOP;
    }

    public void setCodCFOP(int codCFOP) {
        this.codCFOP = codCFOP;
    }

    public BigDecimal getPerIPI() {
        return perIPI;
    }

    public void setPerIPI(BigDecimal perIPI) {
        this.perIPI = perIPI;
    }
    

    public BigDecimal getQtdItem() {
        return qtdItem;
    }

    public void setQtdItem(BigDecimal qtdItem) {
        this.qtdItem = qtdItem;
    }

    public BigDecimal getValUnit() {
        return valUnit;
    }

    public void setValUnit(BigDecimal valUnit) {
        this.valUnit = valUnit;
    }

    public int getCodTipDespesa() {
        return codTipDespesa;
    }

    public void setCodTipDespesa(int codTipDespesa) {
        this.codTipDespesa = codTipDespesa;
    }

    public String getCodUniFuncio() {
        return codUniFuncio;
    }

    public void setCodUniFuncio(String codUniFuncio) {
        this.codUniFuncio = codUniFuncio;
    }
    
    public String getNumContaDebDesp() {
        return numContaDebDesp;
    }

    public void setNumContaDebDesp(String numContaDebDesp) {
        this.numContaDebDesp = numContaDebDesp;
    }

    public int getCodComprador() {
        return codComprador;
    }

    public void setCodComprador(int codComprador) {
        this.codComprador = codComprador;
    }

    public String getCodItem() {
        return codItem;
    }

    public void setCodItem(String codItem) {
        this.codItem = codItem;
    }

    public Date getDataEntrega() {
        return dataEntrega;
    }

    public void setDataEntrega(Date dataEntrega) {
        this.dataEntrega = dataEntrega;
    }

    public int getNumSeqItens() {
        return numSeqItens;
    }

    public void setNumSeqItens(int numSeqItens) {
        this.numSeqItens = numSeqItens;
    }
}
