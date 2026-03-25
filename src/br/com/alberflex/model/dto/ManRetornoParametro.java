/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package br.com.alberflex.model.dto;

/**
 * Referente a tabela MAN_RETORNO_PARAMETRO
 * @author icorrea
 * @since 31/01/2020
 * @version 1.0
 */
public class ManRetornoParametro {
    
    private long numSecao;
    private String parametro;
    private String valParametro;

    public ManRetornoParametro() {
    }

    public ManRetornoParametro(long numSecao, String parametro) {
        this.numSecao = numSecao;
        this.parametro = parametro;
    }
    
    
    
    public ManRetornoParametro(long numSecao, String parametro, String valParametro) {
        this.numSecao = numSecao;
        this.parametro = parametro;
        this.valParametro = valParametro;
    }

    public long getNumSecao() {
        return numSecao;
    }

    public void setNumSecao(long numSecao) {
        this.numSecao = numSecao;
    }

    public String getParametro() {
        return parametro;
    }

    public void setParametro(String parametro) {
        this.parametro = parametro;
    }

    public String getValParametro() {
        return valParametro;
    }

    public void setValParametro(String valParametro) {
        this.valParametro = valParametro;
    }
    
}
