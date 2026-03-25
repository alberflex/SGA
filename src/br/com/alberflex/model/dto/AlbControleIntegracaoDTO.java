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
public class AlbControleIntegracaoDTO {
    
    
    private String id;
private String cod_empresa;
private String entidade;
private String pk_entidade;
private String operacao;
private String integr_processada;
private String fluxo_entrada_saida;
private String id_ploomes;
private String data_registro;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getCod_empresa() {
        return cod_empresa;
    }

    public void setCod_empresa(String cod_empresa) {
        this.cod_empresa = cod_empresa;
    }

    public String getEntidade() {
        return entidade;
    }

    public void setEntidade(String entidade) {
        this.entidade = entidade;
    }

    public String getPk_entidade() {
        return pk_entidade;
    }

    public void setPk_entidade(String pk_entidade) {
        this.pk_entidade = pk_entidade;
    }

    public String getOperacao() {
        return operacao;
    }

    public void setOperacao(String operacao) {
        this.operacao = operacao;
    }

    public String getIntegr_processada() {
        return integr_processada;
    }

    public void setIntegr_processada(String integr_processada) {
        this.integr_processada = integr_processada;
    }

    public String getFluxo_entrada_saida() {
        return fluxo_entrada_saida;
    }

    public void setFluxo_entrada_saida(String fluxo_entrada_saida) {
        this.fluxo_entrada_saida = fluxo_entrada_saida;
    }

    public String getId_ploomes() {
        return id_ploomes;
    }

    public void setId_ploomes(String id_ploomes) {
        this.id_ploomes = id_ploomes;
    }

    public String getData_registro() {
        return data_registro;
    }

    public void setData_registro(String data_registro) {
        this.data_registro = data_registro;
    }



    
}
