/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package br.com.alberflex.model.dto;

import java.math.BigDecimal;
import java.sql.Timestamp;
import java.util.Date;

/**
 * DTO - tabela LOGIX.ALB_COMIS_ALTERA
 * @author Israel Murat Corrêa
 * @since 11/04/2019
 * @version 1.0
 */
public class AlbComisAltera extends PedidoComis {
    
    private long numNf;
    private Timestamp dataSolicitacao;
    private String Solicitante;
    private String Situacao;
    private Timestamp dataAprovacao;
    private String Aprovador;
    private String Motivo;
    private BigDecimal rep1PercNovo;
    private BigDecimal rep2PercNovo;
    private BigDecimal rep3PercNovo;
    private String tipoDocumento;

    public long getNumNf() {
        return numNf;
    }

    public void setNumNf(long numNf) {
        this.numNf = numNf;
    }

    public Timestamp getDataSolicitacao() {
        return dataSolicitacao;
    }

    public void setDataSolicitacao(Timestamp dataSolicitacao) {
        this.dataSolicitacao = dataSolicitacao;
    }

    public String getSolicitante() {
        return Solicitante;
    }

    public void setSolicitante(String Solicitante) {
        this.Solicitante = Solicitante;
    }

    public String getSituacao() {
        return Situacao;
    }

    public void setSituacao(String Situacao) {
        this.Situacao = Situacao;
    }

    public Timestamp getDataAprovacao() {
        return dataAprovacao;
    }

    public void setDataAprovacao(Timestamp dataAprovacao) {
        this.dataAprovacao = dataAprovacao;
    }

    public String getAprovador() {
        return Aprovador;
    }

    public void setAprovador(String Aprovador) {
        this.Aprovador = Aprovador;
    }

    public String getMotivo() {
        return Motivo;
    }

    public void setMotivo(String Motivo) {
        this.Motivo = Motivo;
    }

    public BigDecimal getRep1PercNovo() {
        return rep1PercNovo;
    }

    public void setRep1PercNovo(BigDecimal rep1PercNovo) {
        this.rep1PercNovo = rep1PercNovo;
    }

    public BigDecimal getRep2PercNovo() {
        return rep2PercNovo;
    }

    public void setRep2PercNovo(BigDecimal rep2PercNovo) {
        this.rep2PercNovo = rep2PercNovo;
    }

    public BigDecimal getRep3PercNovo() {
        return rep3PercNovo;
    }

    public void setRep3PercNovo(BigDecimal rep3PercNovo) {
        this.rep3PercNovo = rep3PercNovo;
    }

    public String getTipoDocumento() {
        return tipoDocumento;
    }

    public void setTipoDocumento(String tipoDocumento) {
        this.tipoDocumento = tipoDocumento;
    }
    
}
