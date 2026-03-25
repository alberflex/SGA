/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package br.com.alberflex.model.dto;

import java.math.BigDecimal;
import java.util.Date;

/**
 *
 * @author ddalalibera
 */
public class Sman035 {

    private String descItem;
    private String codItem;
    private String itemCompon;
    private String itemComponAnt;
    private BigDecimal qtd;
    private int TR;
    private Date validIni;
    private int refug;
    private Date validFim;
    private int cc;

    public String getItemComponAnt() {
        return itemComponAnt;
    }

    public void setItemComponAnt(String itemComponAnt) {
        this.itemComponAnt = itemComponAnt;
    }

    public int getTR() {
        return TR;
    }

    public void setTR(int TR) {
        this.TR = TR;
    }

    public int getCc() {
        return cc;
    }

    public Date getValidFim() {
        return validFim;
    }

    public void setValidFim(Date validFim) {
        this.validFim = validFim;
    }

    public Date getValidIni() {
        return validIni;
    }

    public void setValidIni(Date validIni) {
        this.validIni = validIni;
    }

    public void setCc(int cc) {
        this.cc = cc;
    }

    public String getItemCompon() {
        return itemCompon;
    }

    public void setItemCompon(String itemCompon) {
        this.itemCompon = itemCompon;
    }

    public BigDecimal getQtd() {
        return qtd;
    }

    public void setQtd(BigDecimal qtd) {
        this.qtd = qtd;
    }

    public int getRefug() {
        return refug;
    }

    public void setRefug(int refug) {
        this.refug = refug;
    }

    public String getCodItem() {
        return codItem;
    }

    public void setCodItem(String codItem) {
        this.codItem = codItem;
    }

    public String getDescItem() {
        return descItem;
    }

    public void setDescItem(String descItem) {
        this.descItem = descItem;
    }
}
