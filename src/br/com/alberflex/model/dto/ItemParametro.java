/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package br.com.alberflex.model.dto;

/**
 * Referente a tabela ITEM_PARAMETRO
 * @author icorrea
 * @since 24/01/2020
 * @version 1.0
 */
public class ItemParametro extends Item {
    
    private String parametros;

    public ItemParametro() {
    }

    public ItemParametro(Empresa empresa, String codItem) {
        super(empresa, codItem);
    }

    public String getParametros() {
        return parametros;
    }

    public void setParametros(String parametros) {
        this.parametros = parametros;
    }
    
}
