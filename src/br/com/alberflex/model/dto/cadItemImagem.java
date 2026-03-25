/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package br.com.alberflex.model.dto;

/**
 *
 * @author ddalalibera
 */
public class cadItemImagem {

    private String codItem;
    private String arquivo;

    public String getArquivo() {
        return arquivo;
    }

    public void setArquivo(String arquivo) {
        this.arquivo = arquivo;
    }

    public String getCodItem() {
        return codItem;
    }

    public void setCodItem(String codItem) {
        this.codItem = codItem;
    }
}
