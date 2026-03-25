/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package br.com.alberflex.model.dto;

/**
 * @author Israel Murat Corrêa
 * @since  09/10/2020
 * Referência à tabela LOGIX.ITEM_GRADE
 */
public class ItemGrade extends Item {
    
    protected Grade grade;
    protected GrupoGrade grupoGrade;
    protected String codGradeIndividual;

    public ItemGrade() {
    }

    public ItemGrade(Empresa empresa, String codItem, Grade grade) {
        this.empresa = empresa;
        this.codItem = codItem;
        this.grade = grade;
    }

    public Grade getGrade() {
        return grade;
    }

    public void setGrade(Grade grade) {
        this.grade = grade;
    }

    public GrupoGrade getGrupoGrade() {
        return grupoGrade;
    }

    public void setGrupoGrade(GrupoGrade grupoGrade) {
        this.grupoGrade = grupoGrade;
    }

    public String getCodGradeIndividual() {
        return codGradeIndividual;
    }

    public void setCodGradeIndividual(String codGradeIndividual) {
        this.codGradeIndividual = codGradeIndividual;
    }
    
}
