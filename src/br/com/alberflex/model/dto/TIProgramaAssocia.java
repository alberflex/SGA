/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package br.com.alberflex.model.dto;

/**
 *
 * @author tsutilo
 */
public class TIProgramaAssocia {

    private String denRegistro;
    private int codPrograma;

    public int getCodPrograma() {
        return codPrograma;
    }

    public void setCodPrograma(int codPrograma) {
        this.codPrograma = codPrograma;
    }

    public String getDenRegistro() {
        return denRegistro;
    }

    public void setDenRegistro(String denRegistro) {
        this.denRegistro = denRegistro;
    }
}
