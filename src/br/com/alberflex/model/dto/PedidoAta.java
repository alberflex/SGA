/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package br.com.alberflex.model.dto;

/**
 * @author Israel Murat Corrêa
 * @since 09/05/2019
 * @version 1.0
 */
public class PedidoAta extends Pedido {
    
    private String numAta;
    private String Texto;

    public String getNumAta() {
        return numAta;
    }

    public void setNumAta(String numAta) {
        this.numAta = numAta;
    }

    public String getTexto() {
        return Texto;
    }

    public void setTexto(String Texto) {
        this.Texto = Texto;
    }
    
    
    
}