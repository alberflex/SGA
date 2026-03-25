/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package br.com.alberflex.model.dto;

/**
 * @author Israel Murat Corrêa
 * @since  09/10/2020
 * Referência à tabela LOGIX.FAMILIA
 */
public class Familia {
    
    protected Empresa empresa; 
    protected String codFamilia; 
    protected String denFamilia; 
    protected String codUnidMed;
    protected String iesTipFamilia;

    public Familia() {
    }

    public Familia(Empresa empresa, String codFamilia) {
        this.empresa = empresa;
        this.codFamilia = codFamilia;
    }

    public Empresa getEmpresa() {
        return empresa;
    }

    public void setEmpresa(Empresa empresa) {
        this.empresa = empresa;
    }

    public String getCodFamilia() {
        return codFamilia;
    }

    public void setCodFamilia(String codFamilia) {
        this.codFamilia = codFamilia;
    }

    public String getDenFamilia() {
        return denFamilia;
    }

    public void setDenFamilia(String denFamilia) {
        this.denFamilia = denFamilia;
    }

    public String getCodUnidMed() {
        return codUnidMed;
    }

    public void setCodUnidMed(String codUnidMed) {
        this.codUnidMed = codUnidMed;
    }

    public String getIesTipFamilia() {
        return iesTipFamilia;
    }

    public void setIesTipFamilia(String iesTipFamilia) {
        this.iesTipFamilia = iesTipFamilia;
    }
    
}
