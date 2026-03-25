/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package br.com.alberflex.model.dto;

import java.math.BigDecimal;

/**
 *
 * @author ddalalibera
 */
public class ValidadorEstrutura {

    private int nivel;
    private String codIemPai;
    private String codItemCompon;
    private BigDecimal qtdNecessaria;
    private String codUnid;
    private String denItem;

    public int getNivel() {
        return nivel;
    }

    public void setNivel(int nivel) {
        this.nivel = nivel;
    }

    public String getCodIemPai() {
        return codIemPai;
    }

    public void setCodIemPai(String codIemPai) {
        this.codIemPai = codIemPai;
    }

    public String getCodItemCompon() {
        return codItemCompon;
    }

    public void setCodItemCompon(String codItemCompon) {
        this.codItemCompon = codItemCompon;
    }

    public BigDecimal getQtdNecessaria() {
        return qtdNecessaria;
    }

    public void setQtdNecessaria(BigDecimal qtdNecessaria) {
        this.qtdNecessaria = qtdNecessaria;
    }

    public String getCodUnid() {
        return codUnid;
    }

    public void setCodUnid(String codUnid) {
        this.codUnid = codUnid;
    }

    public String getDenItem() {
        return denItem;
    }

    public void setDenItem(String denItem) {
        this.denItem = denItem;
    }
}
