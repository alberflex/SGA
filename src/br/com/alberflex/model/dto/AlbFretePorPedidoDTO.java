/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package br.com.alberflex.model.dto;

/**
 *
 * @author ppereira
 */
public class AlbFretePorPedidoDTO {
    
    private String id_carga;
    private String pedido;
    private String cod_cidade;
    private String total_valor;
    private String total_cube;
    private String total_peso;
    private String por_alber;
    private String frete_alber;
    private String frete_frac;
    private String frete_calculado;
    private String frete_cobrado;

    public String getId_carga() {
        return id_carga;
    }

    public void setId_carga(String id_carga) {
        this.id_carga = id_carga;
    }

    public String getPedido() {
        return pedido;
    }

    public void setPedido(String pedido) {
        this.pedido = pedido;
    }

    public String getCod_cidade() {
        return cod_cidade;
    }

    public void setCod_cidade(String cod_cidade) {
        this.cod_cidade = cod_cidade;
    }

    public String getTotal_valor() {
        return total_valor;
    }

    public void setTotal_valor(String total_valor) {
        this.total_valor = total_valor;
    }

    public String getTotal_cube() {
        return total_cube;
    }

    public void setTotal_cube(String total_cube) {
        this.total_cube = total_cube;
    }

    public String getTotal_peso() {
        return total_peso;
    }

    public void setTotal_peso(String total_peso) {
        this.total_peso = total_peso;
    }

    public String getPor_alber() {
        return por_alber;
    }

    public void setPor_alber(String por_alber) {
        this.por_alber = por_alber;
    }

    public String getFrete_alber() {
        return frete_alber;
    }

    public void setFrete_alber(String frete_alber) {
        this.frete_alber = frete_alber;
    }

    public String getFrete_frac() {
        return frete_frac;
    }

    public void setFrete_frac(String frete_frac) {
        this.frete_frac = frete_frac;
    }

    public String getFrete_calculado() {
        return frete_calculado;
    }

    public void setFrete_calculado(String frete_calculado) {
        this.frete_calculado = frete_calculado;
    }

    public String getFrete_cobrado() {
        return frete_cobrado;
    }

    public void setFrete_cobrado(String frete_cobrado) {
        this.frete_cobrado = frete_cobrado;
    }
    
    
    
    
    
}
