/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package br.com.alberflex.model.dto;

import java.util.List;

/**
 * @author Israel Murat Corrêa
 * @since  09/10/2020
 * Referência à tabela LOGIX.GRUPO_GRADE
 */
public class GrupoGrade {
    
    protected Empresa empresa;
    protected Grade grade;
    protected String codGrupoGrade;
    protected List<AlbGrade> grades;

    public GrupoGrade() {
    }

    public GrupoGrade(Empresa empresa, Grade grade, String codGrupoGrade) {
        this.empresa = empresa;
        this.grade = grade;
        this.codGrupoGrade = codGrupoGrade;
    }

    public Empresa getEmpresa() {
        return empresa;
    }

    public void setEmpresa(Empresa empresa) {
        this.empresa = empresa;
    }

    public Grade getGrade() {
        return grade;
    }

    public void setGrade(Grade grade) {
        this.grade = grade;
    }

    public String getCodGrupoGrade() {
        return codGrupoGrade;
    }

    public void setCodGrupoGrade(String codGrupoGrade) {
        this.codGrupoGrade = codGrupoGrade;
    }

    public List<AlbGrade> getGrades() {
        return grades;
    }

    public void setGrades(List<AlbGrade> grades) {
        this.grades = grades;
    }
    
}
