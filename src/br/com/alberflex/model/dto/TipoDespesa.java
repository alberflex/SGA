/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package br.com.alberflex.model.dto;

/**
 *
 * @author icorrea
 */
public class TipoDespesa {
    private String codEmpresa;
    private int codTipoDespesa;
    private String nomTipoDespesa;

    public String getCodEmpresa() {
        return codEmpresa;
    }

    public void setCodEmpresa(String codEmpresa) {
        this.codEmpresa = codEmpresa;
    }

    public int getCodTipoDespesa() {
        return codTipoDespesa;
    }

    public void setCodTipoDespesa(int codTipoDespesa) {
        this.codTipoDespesa = codTipoDespesa;
    }

    public String getNomTipoDespesa() {
        return nomTipoDespesa;
    }

    public void setNomTipoDespesa(String nomTipoDespesa) {
        this.nomTipoDespesa = nomTipoDespesa;
    }
}
