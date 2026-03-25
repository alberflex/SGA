/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package br.com.alberflex.model.dto;

import java.util.Date;

/**
 *
 * @author tsutilo
 * @version 2.0
 * @update 24/01/2020 - icorrea
 */
public class AuditItem extends Item {

    private static final long serialVersionUID = 1L;
    private String texto;
    private String numPrograma;
    private Date datCadastro;
    private Date datAtualizCad;
    private long numRevisao;
    private String horProces;
    private String nomUsuario;


    /**
     * Construtor padrão
     *
     * @author tsutilo
     * @version 1.0
     */

    public AuditItem(){
    }

    public AuditItem(Empresa empresa, String codItem, String texto, String numPrograma, 
            Date datCadastro, Date datAtualizCad, long numRevisao, String horProces, String nomUsuario) {
        
        super(empresa, codItem);
        this.texto = texto;
        this.numPrograma = numPrograma;
        this.datCadastro = datCadastro;
        this.datAtualizCad = datAtualizCad;
        this.numRevisao = numRevisao;
        this.horProces = horProces;
        this.nomUsuario = nomUsuario;
        
    }

    public String getTexto() {
        return texto;
    }

    public void setTexto(String texto) {
        this.texto = texto;
    }

    public String getNumPrograma() {
        return numPrograma;
    }

    public void setNumPrograma(String numPrograma) {
        this.numPrograma = numPrograma;
    }

    @Override
    public Date getDatCadastro() {
        return datCadastro;
    }

    @Override
    public void setDatCadastro(Date datCadastro) {
        this.datCadastro = datCadastro;
    }

    public Date getDatAtualizCad() {
        return datAtualizCad;
    }

    public void setDatAtualizCad(Date datAtualizCad) {
        this.datAtualizCad = datAtualizCad;
    }

    public long getNumRevisao() {
        return numRevisao;
    }

    public void setNumRevisao(long numRevisao) {
        this.numRevisao = numRevisao;
    }

    public String getHorProces() {
        return horProces;
    }

    public void setHorProces(String horProces) {
        this.horProces = horProces;
    }

    public String getNomUsuario() {
        return nomUsuario;
    }

    public void setNomUsuario(String nomUsuario) {
        this.nomUsuario = nomUsuario;
    }

}
