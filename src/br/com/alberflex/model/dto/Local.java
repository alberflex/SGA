/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package br.com.alberflex.model.dto;

/**
 * Referente a tabela LOGIX.LOCAL
 * @author Israel Murat Corrêa
 * @since 12/02/2020
 */
public class Local {
    
    private Empresa empresa;
    private String codLocal;
    private String denLocal;
    private int numNivel;

    public Empresa getEmpresa() {
        return empresa;
    }

    public void setEmpresa(Empresa empresa) {
        this.empresa = empresa;
    }

    public String getCodLocal() {
        return codLocal;
    }

    public void setCodLocal(String codLocal) {
        this.codLocal = codLocal;
    }

    public String getDenLocal() {
        return denLocal;
    }

    public void setDenLocal(String denLocal) {
        this.denLocal = denLocal;
    }

    public int getNumNivel() {
        return numNivel;
    }

    public void setNumNivel(int numNivel) {
        this.numNivel = numNivel;
    }
    
}
