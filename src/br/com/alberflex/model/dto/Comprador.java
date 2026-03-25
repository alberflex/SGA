/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package br.com.alberflex.model.dto;

/**
 *
 * @author icorrea
 */
public class Comprador {
    private String codEmpresa;
    private int codComprador;
    private String nomComprador;

    public String getCodEmpresa() {
        return codEmpresa;
    }

    public void setCodEmpresa(String codEmpresa) {
        this.codEmpresa = codEmpresa;
    }

    public int getCodComprador() {
        return codComprador;
    }

    public void setCodComprador(int codComprador) {
        this.codComprador = codComprador;
    }

    public String getNomComprador() {
        return nomComprador;
    }

    public void setNomComprador(String nomComprador) {
        this.nomComprador = nomComprador;
    }
}
