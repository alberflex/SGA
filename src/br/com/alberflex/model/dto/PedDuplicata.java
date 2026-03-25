/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package br.com.alberflex.model.dto;

import java.math.BigDecimal;
import java.util.Date;

/**
 * Referencia a tabela PED_DUPLICATA
 * @author Israel Murat Corrêa
 * @since 14/01/2020
 * @version 1.0
 */
public class PedDuplicata extends Pedido {
    
    private int numDuplicata; 
    private int digDuplicata; 
    private BigDecimal valDuplic;
    private Date datVenctoSemDesc; 
    private Date datVenctoComDesc; 
    private BigDecimal valAntecipado;

    public int getNumDuplicata() {
        return numDuplicata;
    }

    public void setNumDuplicata(int numDuplicata) {
        this.numDuplicata = numDuplicata;
    }

    public int getDigDuplicata() {
        return digDuplicata;
    }

    public void setDigDuplicata(int digDuplicata) {
        this.digDuplicata = digDuplicata;
    }

    public BigDecimal getValDuplic() {
        return valDuplic;
    }

    public void setValDuplic(BigDecimal valDuplic) {
        this.valDuplic = valDuplic;
    }

    public Date getDatVenctoSemDesc() {
        return datVenctoSemDesc;
    }

    public void setDatVenctoSemDesc(Date datVenctoSemDesc) {
        this.datVenctoSemDesc = datVenctoSemDesc;
    }

    public Date getDatVenctoComDesc() {
        return datVenctoComDesc;
    }

    public void setDatVenctoComDesc(Date datVenctoComDesc) {
        this.datVenctoComDesc = datVenctoComDesc;
    }

    public BigDecimal getValAntecipado() {
        return valAntecipado;
    }

    public void setValAntecipado(BigDecimal valAntecipado) {
        this.valAntecipado = valAntecipado;
    }
    
    
    
}
