/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package br.com.alberflex.model.dto;

import java.math.BigDecimal;
import java.util.Date;

/**
 * @author Israel Murat Corrêa
 * @version 1.0
 * @since  15/07/2019
 */
public class SupParOC extends PedidoSup {
    
    private String Parametro;
    private int seqParametro; 
    private String desParametro;
    private String parametroInd; 
    private String parametroTexto; 
    private BigDecimal parametroVal; 
    private BigDecimal parametroNum; 
    private Date parametroDat;

    public String getParametro() {
        return Parametro;
    }

    public void setParametro(String Parametro) {
        this.Parametro = Parametro;
    }

    public int getSeqParametro() {
        return seqParametro;
    }

    public void setSeqParametro(int seqParametro) {
        this.seqParametro = seqParametro;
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
