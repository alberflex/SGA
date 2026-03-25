/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package br.com.alberflex.model.dto;

import java.math.BigDecimal;

/**
 *
 * @author icorrea
 * Criada em 11/02/2019
 * 
 */

public class PedItens extends Pedido {
    
    private int numSequencia;
    private String codItem;
    // private BigDecimal pctDescAdic; --> já existe na classe-pai
    private BigDecimal preUnit;
    private BigDecimal qtdPecasSolic;
    private BigDecimal qtdPecasAtend;
    private BigDecimal qtdPecasCancel;
    private BigDecimal qtdPecasReserv; 
    private BigDecimal valDescComUnit;
    private BigDecimal valFreteUnit;
    private BigDecimal valSeguroUnit;
    private BigDecimal qtdPecasRomaneio;
    private BigDecimal pctDescBruto;
    private BigDecimal qtdTotal;
    private BigDecimal valTabela;
    private BigDecimal valMontagem;
    private BigDecimal valMontTemp;
    private String descItem;

    public int getNumSequencia() {
        return numSequencia;
    }

    public void setNumSequencia(int numSequencia) {
        this.numSequencia = numSequencia;
    }

    public String getCodItem() {
        return codItem;
    }

    public void setCodItem(String codItem) {
        this.codItem = codItem;
    }

    public BigDecimal getPreUnit() {
        return preUnit;
    }

    public void setPreUnit(BigDecimal preUnit) {
        this.preUnit = preUnit;
    }

    public BigDecimal getQtdPecasSolic() {
        return qtdPecasSolic;
    }

    public void setQtdPecasSolic(BigDecimal qtdPecasSolic) {
        this.qtdPecasSolic = qtdPecasSolic;
    }

    public BigDecimal getQtdPecasAtend() {
        return qtdPecasAtend;
    }

    public void setQtdPecasAtend(BigDecimal qtdPecasAtend) {
        this.qtdPecasAtend = qtdPecasAtend;
    }

    public BigDecimal getQtdPecasCancel() {
        return qtdPecasCancel;
    }

    public void setQtdPecasCancel(BigDecimal qtdPecasCancel) {
        this.qtdPecasCancel = qtdPecasCancel;
    }

    public BigDecimal getQtdPecasReserv() {
        return qtdPecasReserv;
    }

    public void setQtdPecasReserv(BigDecimal qtdPecasReserv) {
        this.qtdPecasReserv = qtdPecasReserv;
    }

    public BigDecimal getValDescComUnit() {
        return valDescComUnit;
    }

    public void setValDescComUnit(BigDecimal valDescComUnit) {
        this.valDescComUnit = valDescComUnit;
    }

    public BigDecimal getValFreteUnit() {
        return valFreteUnit;
    }

    public void setValFreteUnit(BigDecimal valFreteUnit) {
        this.valFreteUnit = valFreteUnit;
    }

    public BigDecimal getValSeguroUnit() {
        return valSeguroUnit;
    }

    public void setValSeguroUnit(BigDecimal valSeguroUnit) {
        this.valSeguroUnit = valSeguroUnit;
    }

    public BigDecimal getQtdPecasRomaneio() {
        return qtdPecasRomaneio;
    }

    public void setQtdPecasRomaneio(BigDecimal qtdPecasRomaneio) {
        this.qtdPecasRomaneio = qtdPecasRomaneio;
    }

    public BigDecimal getPctDescBruto() {
        return pctDescBruto;
    }

    public void setPctDescBruto(BigDecimal pctDescBruto) {
        this.pctDescBruto = pctDescBruto;
    }

    public BigDecimal getQtdTotal() {
        return qtdTotal;
    }

    public void setQtdTotal(BigDecimal qtdTotal) {
        this.qtdTotal = qtdTotal;
    }

    public BigDecimal getValTabela() {
        return valTabela;
    }

    public void setValTabela(BigDecimal valTabela) {
        this.valTabela = valTabela;
    }

    public BigDecimal getValMontagem() {
        return valMontagem;
    }

    public void setValMontagem(BigDecimal valMontagem) {
        this.valMontagem = valMontagem;
    }

    public BigDecimal getValMontTemp() {
        return valMontTemp;
    }

    public void setValMontTemp(BigDecimal valMontTemp) {
        this.valMontTemp = valMontTemp;
    }

    public String getDescItem() {
        return descItem;
    }

    public void setDescItem(String descItem) {
        this.descItem = descItem;
    }
    
}
