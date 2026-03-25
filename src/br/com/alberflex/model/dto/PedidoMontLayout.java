/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package br.com.alberflex.model.dto;

import java.sql.Timestamp;

/**
 * @author Israel Murat Corrêa
 * @since 29/08/2019
 * @version 1.0
 */
public class PedidoMontLayout extends Pedido {
    
    private String codLayout;
    private String nomeCompleto;
    private Timestamp datHorCad;
    private Timestamp datHorAtu;

    public String getCodLayout() {
        return codLayout;
    }

    public void setCodLayout(String codLayout) {
        this.codLayout = codLayout;
    }

    public String getNomeCompleto() {
        return nomeCompleto;
    }

    public void setNomeCompleto(String nomeCompleto) {
        this.nomeCompleto = nomeCompleto;
    }

    public Timestamp getDatHorCad() {
        return datHorCad;
    }

    public void setDatHorCad(Timestamp datHorCad) {
        this.datHorCad = datHorCad;
    }

    public Timestamp getDatHorAtu() {
        return datHorAtu;
    }

    public void setDatHorAtu(Timestamp datHorAtu) {
        this.datHorAtu = datHorAtu;
    }
    
}
