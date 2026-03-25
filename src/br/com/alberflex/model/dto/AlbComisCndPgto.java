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
 * @since 10/04/2019
 * @version 1.0
 */
public class AlbComisCndPgto extends CondPgto {
    
    private BigDecimal Percentual;
    private String versaoAtual;
    private String tipoProcesso;
    private String usuarioSolicitante;
    private Date dataSolicitacao;
    private String usuarioAprovante;
    private Date dataAprovacao;
    private String Motivo;

    public BigDecimal getPercentual() {
        return Percentual;
    }

    public void setPercentual(BigDecimal Percentual) {
        this.Percentual = Percentual;
    }

    public String getVersaoAtual() {
        return versaoAtual;
    }

    public void setVersaoAtual(String versaoAtual) {
        this.versaoAtual = versaoAtual;
    }

    public String getTipoProcesso() {
        return tipoProcesso;
    }

    public void setTipoProcesso(String tipoProcesso) {
        this.tipoProcesso = tipoProcesso;
    }

    public String getUsuarioSolicitante() {
        return usuarioSolicitante;
    }

    public void setUsuarioSolicitante(String usuarioSolicitante) {
        this.usuarioSolicitante = usuarioSolicitante;
    }

    public Date getDataSolicitacao() {
        return dataSolicitacao;
    }

    public void setDataSolicitacao(Date dataSolicitacao) {
        this.dataSolicitacao = dataSolicitacao;
    }

    public String getUsuarioAprovante() {
        return usuarioAprovante;
    }

    public void setUsuarioAprovante(String usuarioAprovante) {
        this.usuarioAprovante = usuarioAprovante;
    }

    public Date getDataAprovacao() {
        return dataAprovacao;
    }

    public void setDataAprovacao(Date dataAprovacao) {
        this.dataAprovacao = dataAprovacao;
    }

    public String getMotivo() {
        return Motivo;
    }

    public void setMotivo(String Motivo) {
        this.Motivo = Motivo;
    }
    
}
