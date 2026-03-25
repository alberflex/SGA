/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package br.com.alberflex.model.dto;

/**
 *
 * @author azullo
 */
public class Moeda {
    private int codMoeda;
    private String denMoeda;
    private String denMoedaAbrev;

    public int getCodMoeda() {
        return codMoeda;
    }

    public void setCodMoeda(int codMoeda) {
        this.codMoeda = codMoeda;
    }

    public String getDenMoeda() {
        return denMoeda;
    }

    public void setDenMoeda(String denMoeda) {
        this.denMoeda = denMoeda;
    }

    public String getDenMoedaAbrev() {
        return denMoedaAbrev;
    }

    public void setDenMoedaAbrev(String denMoedaAbrev) {
        this.denMoedaAbrev = denMoedaAbrev;
    }
    
    
    
}
