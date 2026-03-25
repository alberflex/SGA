/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package br.com.alberflex.model.dto;

/**
 *
 * @author icorrea
 */
public class UniFuncional {
    private String codEmpresa;
    private int codUniFuncio;
    private String nomUniFuncio;
    private int codCentroCusto;

    public String getCodEmpresa() {
        return codEmpresa;
    }

    public void setCodEmpresa(String codEmpresa) {
        this.codEmpresa = codEmpresa;
    }

    public int getCodUniFuncio() {
        return codUniFuncio;
    }

    public void setCodUniFuncio(int codUniFuncio) {
        this.codUniFuncio = codUniFuncio;
    }

    public String getNomUniFuncio() {
        return nomUniFuncio;
    }

    public void setNomUniFuncio(String nomUniFuncio) {
        this.nomUniFuncio = nomUniFuncio;
    }

    public int getCodCentroCusto() {
        return codCentroCusto;
    }

    public void setCodCentroCusto(int codCentroCusto) {
        this.codCentroCusto = codCentroCusto;
    }
}
