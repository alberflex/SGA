/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package br.com.alberflex.model.dto;

/**
 * Referente a tabela ITEM_ABC
 * @author icorrea
 * @since 24/01/2020
 * @version 1.0
 */
public class ItemAbc extends Item {
    
    private String classificacoes;

    public ItemAbc() {
    }

    public ItemAbc(Empresa empresa, String codItem) {
        super(empresa, codItem);
    }
    
    public String getClassificacoes() {
        return classificacoes;
    }
    
    public void setClassificacoes(String classificacoes) {
        this.classificacoes = classificacoes;
    }
    
}
