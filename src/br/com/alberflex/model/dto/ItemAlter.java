/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package br.com.alberflex.model.dto;

/**
 * Referente a tabela ITEM_ALTER
 * @author icorrea
 * @since 24/01/2020
 * @version 1.0
 */
public class ItemAlter extends Item {

    public ItemAlter() {
    }

    public ItemAlter(Empresa empresa, String codItem) {
        super(empresa, codItem);
    }
    
}
