/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package br.com.alberflex.model.dto;

import java.math.BigDecimal;
import java.util.Date;

/**
 * Referente a tabela VDP_PARAMETRO_ITEM
 * @author icorrea
 * @since 24/01/2020
 * @version 1.0
 */
public class VdpParametroItem extends Item {
    
    private String parametro; 
    private String desParametro; 
    private String parametroInd; 
    private String parametroTexto;
    private BigDecimal parametroVal; 
    private BigDecimal parametroNum; 
    private Date parametroDat;

    public VdpParametroItem() {
    }

    public VdpParametroItem(Empresa empresa, String codItem) {
        super(empresa, codItem);
    }

    public VdpParametroItem(Empresa empresa, String codItem, String parametro, String desParametro) {
        super(empresa, codItem);
        this.parametro = parametro;
        this.desParametro = desParametro;
    }

    public String getParametro() {
        return parametro;
    }

    public void setParametro(String parametro) {
        this.parametro = parametro;
    }

    public String getDesParametro() {
        return desParametro;
    }

    public void setDesParametro(String desParametro) {
        this.desParametro = desParametro;
    }

    public String getParametroInd() {
        return parametroInd;
    }

    public void setParametroInd(String parametroInd) {
        this.parametroInd = parametroInd;
    }

    public String getParametroTexto() {
        return parametroTexto;
    }

    public void setParametroTexto(String parametroTexto) {
        this.parametroTexto = parametroTexto;
    }

    public BigDecimal getParametroVal() {
        return parametroVal;
    }

    public void setParametroVal(BigDecimal parametroVal) {
        this.parametroVal = parametroVal;
    }

    public BigDecimal getParametroNum() {
        return parametroNum;
    }

    public void setParametroNum(BigDecimal parametroNum) {
        this.parametroNum = parametroNum;
    }

    public Date getParametroDat() {
        return parametroDat;
    }

    public void setParametroDat(Date parametroDat) {
        this.parametroDat = parametroDat;
    }
    
}
