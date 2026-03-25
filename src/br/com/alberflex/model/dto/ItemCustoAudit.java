/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package br.com.alberflex.model.dto;

import java.sql.Timestamp;

/**
 * Referente a tabela ITEM_CUSTO_AUDIT
 * @author icorrea
 * @since 24/01/2020
 * @version 1.0
 */
public class ItemCustoAudit extends ItemCusto {
    
    private long numVersao;
    private String iesVersaoAtual;
    private String nomUsuario;
    private Timestamp datHorProces;
    private String numPrograma;

    public ItemCustoAudit() {
    }

    public ItemCustoAudit(String iesVersaoAtual) {
        this.iesVersaoAtual = iesVersaoAtual;
    }

    public ItemCustoAudit(Empresa empresa, String codItem, String iesVersaoAtual) {
        super(empresa, codItem);
        this.iesVersaoAtual = iesVersaoAtual;
    }

    public long getNumVersao() {
        return numVersao;
    }

    public void setNumVersao(long numVersao) {
        this.numVersao = numVersao;
    }

    public String getIesVersaoAtual() {
        return iesVersaoAtual;
    }

    public void setIesVersaoAtual(String iesVersaoAtual) {
        this.iesVersaoAtual = iesVersaoAtual;
    }

    public String getNomUsuario() {
        return nomUsuario;
    }

    public void setNomUsuario(String nomUsuario) {
        this.nomUsuario = nomUsuario;
    }

    public Timestamp getDatHorProces() {
        return datHorProces;
    }

    public void setDatHorProces(Timestamp datHorProces) {
        this.datHorProces = datHorProces;
    }

    public String getNumPrograma() {
        return numPrograma;
    }

    public void setNumPrograma(String numPrograma) {
        this.numPrograma = numPrograma;
    }
    
}
