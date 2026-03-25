/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package br.com.alberflex.model.dto;

import java.math.BigDecimal;
import java.util.Date;

/**
 * DTO - tabela PROG_ORDEM_SUP
 * @author Israel Murat Corrêa
 * @since 19/03/2019
 * @version 1.0
 */
public class ProgOrdemSup extends OrdemSup {
    
    private int numProgEntrega;
    private String iesSituaProg;
    private String numPedidoFornec;
    private BigDecimal qtdTransito;
    private Date datPalpite;
    private String texObservacao;

    public int getNumProgEntrega() {
        return numProgEntrega;
    }

    public void setNumProgEntrega(int numProgEntrega) {
        this.numProgEntrega = numProgEntrega;
    }

    public String getIesSituaProg() {
        return iesSituaProg;
    }

    public void setIesSituaProg(String iesSituaProg) {
        this.iesSituaProg = iesSituaProg;
    }

    public String getNumPedidoFornec() {
        return numPedidoFornec;
    }

    public void setNumPedidoFornec(String numPedidoFornec) {
        this.numPedidoFornec = numPedidoFornec;
    }

    public BigDecimal getQtdTransito() {
        return qtdTransito;
    }

    public void setQtdTransito(BigDecimal qtdTransito) {
        this.qtdTransito = qtdTransito;
    }

    public Date getDatPalpite() {
        return datPalpite;
    }

    public void setDatPalpite(Date datPalpite) {
        this.datPalpite = datPalpite;
    }

    public String getTexObservacao() {
        return texObservacao;
    }

    public void setTexObservacao(String texObservacao) {
        this.texObservacao = texObservacao;
    }
    
}
