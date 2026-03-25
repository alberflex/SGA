/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package br.com.alberflex.model.bo;

import java.util.ArrayList;

/**
 * @author Israel Murat Corrêa
 * @since 15/01/2020
 * @version 1.0
 */
public class ComisCalculoBO {
    
    public ArrayList<String> getOperacoes() {
        ArrayList<String> operacoes = new ArrayList();
        operacoes.add("FRETE");
        operacoes.add("ICMS");
        operacoes.add("PAGTO");
        operacoes.add("DESC");
        operacoes.add("VALOR");
        operacoes.add("OUTROS");
        return operacoes;
    }
    
}
