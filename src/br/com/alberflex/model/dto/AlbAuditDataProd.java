/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package br.com.alberflex.model.dto;

import java.sql.Timestamp;

/**
 *
 * @author azullo
 */
public class AlbAuditDataProd {
private static final long serialVersionUID = 1L;
    private String cod_empresa;
    private int num_pedido;
    private String texto;
    private String num_programa;
    private Timestamp data;
    private String hora;
    private String usuario;

    /**
     *
     * @author tsutilo
     * @Version 2.0
     */
    public AlbAuditDataProd(){
    }

    public String getCod_empresa() {
        return cod_empresa;
    }

    public void setCod_empresa(String cod_empresa) {
        this.cod_empresa = cod_empresa;
    }

    public Timestamp getData() {
        return data;
    }

    public void setData(Timestamp data) {
        this.data = data;
    }

    public String getHora() {
        return hora;
    }

    public void setHora(String hora) {
        this.hora = hora;
    }

    public int getNum_pedido() {
        return num_pedido;
    }

    public void setNum_pedido(int num_pedido) {
        this.num_pedido = num_pedido;
    }

    public String getNum_programa() {
        return num_programa;
    }

    public void setNum_programa(String num_programa) {
        this.num_programa = num_programa;
    }

    public String getTexto() {
        return texto;
    }

    public void setTexto(String texto) {
        this.texto = texto;
    }

    public String getUsuario() {
        return usuario;
    }

    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }    
}
