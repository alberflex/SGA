/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package br.com.alberflex.model.dto;

import java.math.BigDecimal;
import java.sql.Timestamp;

/**
 * Referencia a tabela ALB_COMIS_CALCULO
 * @author Israel Murat Corrêa
 * @since 14/01/2020
 * @version 1.0
 */
public class AlbComisCalculo extends Pedido {
    
    private String codOperac; 
    private BigDecimal percentual; 
    private String solicitante; 
    private String aprovador; 
    private Timestamp datSolic;
    private Timestamp datAprov; 
    private String motivo; 
    private BigDecimal valorDesc;

    public String getCodOperac() {
        return codOperac;
    }

    public void setCodOperac(String codOperac) {
        this.codOperac = codOperac;
    }

    public BigDecimal getPercentual() {
        return percentual;
    }

    public void setPercentual(BigDecimal percentual) {
        this.percentual = percentual;
    }

    public String getSolicitante() {
        return solicitante;
    }

    public void setSolicitante(String solicitante) {
        this.solicitante = solicitante;
    }

    public String getAprovador() {
        return aprovador;
    }

    public void setAprovador(String aprovador) {
        this.aprovador = aprovador;
    }

    public Timestamp getDatSolic() {
        return datSolic;
    }

    public void setDatSolic(Timestamp datSolic) {
        this.datSolic = datSolic;
    }

    public Timestamp getDatAprov() {
        return datAprov;
    }

    public void setDatAprov(Timestamp datAprov) {
        this.datAprov = datAprov;
    }

    public String getMotivo() {
        return motivo;
    }

    public void setMotivo(String motivo) {
        this.motivo = motivo;
    }

    public BigDecimal getValorDesc() {
        return valorDesc;
    }

    public void setValorDesc(BigDecimal valorDesc) {
        this.valorDesc = valorDesc;
    }
    
}
