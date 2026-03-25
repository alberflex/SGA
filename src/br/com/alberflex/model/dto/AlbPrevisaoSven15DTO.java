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
public class AlbPrevisaoSven15DTO {
    String cod_empresa;
    String num_pedido;
    String data_previsao;
    String solicitante;
    String data_solic;
    String aprovante;
    String data_aprov;
    String status;
    int prazo;

    public String getCod_empresa() {
        return cod_empresa;
    }

    public void setCod_empresa(String cod_empresa) {
        this.cod_empresa = cod_empresa;
    }

    public int getPrazo() {
        return prazo;
    }

    public void setPrazo(int prazo) {
        this.prazo = prazo;
    }
    
    public String getNum_pedido() {
        return num_pedido;
    }

    public void setNum_pedido(String num_pedido) {
        this.num_pedido = num_pedido;
    }

    public String getData_previsao() {
        return data_previsao;
    }

    public void setData_previsao(String data_previsao) {
        this.data_previsao = data_previsao;
    }

    public String getSolicitante() {
        return solicitante;
    }

    public void setSolicitante(String solicitante) {
        this.solicitante = solicitante;
    }

    public String getData_solic() {
        return data_solic;
    }

    public void setData_solic(String data_solic) {
        this.data_solic = data_solic;
    }

    public String getAprovante() {
        return aprovante;
    }

    public void setAprovante(String aprovante) {
        this.aprovante = aprovante;
    }

    public String getData_aprov() {
        return data_aprov;
    }

    public void setData_aprov(String data_aprov) {
        this.data_aprov = data_aprov;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    
    
    
}
