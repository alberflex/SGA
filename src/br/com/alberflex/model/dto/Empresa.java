package br.com.alberflex.model.dto;

import java.util.Date;
import java.util.Objects;

/**
 * Referente a tabela LOGIX.EMPRESA
 * @author Israel Murat Corrêa
 * @since 05/02/2020
 */
public class Empresa {
    
    protected String codEmpresa; 
    protected String denEmpresa; 
    protected String denReduz; 
    protected String endEmpresa; 
    protected String denBairro;
    protected String denMunic; 
    protected String uniFeder; 
    protected String insEstadual; 
    protected String numCgc;
    protected String numCaixaPostal; 
    protected String codCep; 
    protected String numTelefone; 
    protected String numTelex; 
    protected String numFax;
    protected String endTelegraf; 
    protected String numRegJunta; 
    protected Date datIncluJunta; 
    protected String iesFilial;
    protected Date datFundacao; 
    protected String codCliente;

    public Empresa() {
    }
    
    public Empresa(String codEmpresa) {
        this.codEmpresa = codEmpresa;
    }

    public String getCodEmpresa() {
        return codEmpresa;
    }

    public void setCodEmpresa(String codEmpresa) {
        this.codEmpresa = codEmpresa;
    }

    public String getDenEmpresa() {
        return denEmpresa;
    }

    public void setDenEmpresa(String denEmpresa) {
        this.denEmpresa = denEmpresa;
    }

    public String getDenReduz() {
        return denReduz;
    }

    public void setDenReduz(String denReduz) {
        this.denReduz = denReduz;
    }

    public String getEndEmpresa() {
        return endEmpresa;
    }

    public void setEndEmpresa(String endEmpresa) {
        this.endEmpresa = endEmpresa;
    }

    public String getDenBairro() {
        return denBairro;
    }

    public void setDenBairro(String denBairro) {
        this.denBairro = denBairro;
    }

    public String getDenMunic() {
        return denMunic;
    }

    public void setDenMunic(String denMunic) {
        this.denMunic = denMunic;
    }

    public String getUniFeder() {
        return uniFeder;
    }

    public void setUniFeder(String uniFeder) {
        this.uniFeder = uniFeder;
    }

    public String getInsEstadual() {
        return insEstadual;
    }

    public void setInsEstadual(String insEstadual) {
        this.insEstadual = insEstadual;
    }

    public String getNumCgc() {
        return numCgc;
    }

    public void setNumCgc(String numCgc) {
        this.numCgc = numCgc;
    }

    public String getNumCaixaPostal() {
        return numCaixaPostal;
    }

    public void setNumCaixaPostal(String numCaixaPostal) {
        this.numCaixaPostal = numCaixaPostal;
    }

    public String getCodCep() {
        return codCep;
    }

    public void setCodCep(String codCep) {
        this.codCep = codCep;
    }

    public String getNumTelefone() {
        return numTelefone;
    }

    public void setNumTelefone(String numTelefone) {
        this.numTelefone = numTelefone;
    }

    public String getNumTelex() {
        return numTelex;
    }

    public void setNumTelex(String numTelex) {
        this.numTelex = numTelex;
    }

    public String getNumFax() {
        return numFax;
    }

    public void setNumFax(String numFax) {
        this.numFax = numFax;
    }

    public String getEndTelegraf() {
        return endTelegraf;
    }

    public void setEndTelegraf(String endTelegraf) {
        this.endTelegraf = endTelegraf;
    }

    public String getNumRegJunta() {
        return numRegJunta;
    }

    public void setNumRegJunta(String numRegJunta) {
        this.numRegJunta = numRegJunta;
    }

    public Date getDatIncluJunta() {
        return datIncluJunta;
    }

    public void setDatIncluJunta(Date datIncluJunta) {
        this.datIncluJunta = datIncluJunta;
    }

    public String getIesFilial() {
        return iesFilial;
    }

    public void setIesFilial(String iesFilial) {
        this.iesFilial = iesFilial;
    }

    public Date getDatFundacao() {
        return datFundacao;
    }

    public void setDatFundacao(Date datFundacao) {
        this.datFundacao = datFundacao;
    }

    public String getCodCliente() {
        return codCliente;
    }

    public void setCodCliente(String codCliente) {
        this.codCliente = codCliente;
    }
    
    @Override
    public int hashCode() {
        int hash = 5;
        hash = 97 * hash + Objects.hashCode(this.codEmpresa);
        return hash;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        final Empresa other = (Empresa) obj;
        if (!Objects.equals(this.codEmpresa, other.codEmpresa)) {
            return false;
        }
        return true;
    }
    
}
