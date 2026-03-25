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
 * Referência à tabela LOGIX.GRADE
 */
public class Grade {
    
    protected Empresa empresa; 
    protected int numGrade; 
    protected String descGrade; 
    protected String descGradeReduz;
    protected List<GrupoGrade> gruposGrade;
    protected List<AlbGrade> gradesSemGrupo;

    public Grade() {
    }

    public Grade(Empresa empresa, int numGrade) {
        this.empresa = empresa;
        this.numGrade = numGrade;
    }

    public Empresa getEmpresa() {
        return empresa;
    }

    public void setEmpresa(Empresa empresa) {
        this.empresa = empresa;
    }

    public int getNumGrade() {
        return numGrade;
    }

    public void setNumGrade(int numGrade) {
        this.numGrade = numGrade;
    }

    public String getDescGrade() {
        return descGrade;
    }

    public void setDescGrade(String descGrade) {
        this.descGrade = descGrade;
    }

    public String getDescGradeReduz() {
        return descGradeReduz;
    }

    public void setDescGradeReduz(String descGradeReduz) {
        this.descGradeReduz = descGradeReduz;
    }

    public List<GrupoGrade> getGruposGrade() {
        return gruposGrade;
    }

    public void setGruposGrade(List<GrupoGrade> gruposGrade) {
        this.gruposGrade = gruposGrade;
    }

    public List<AlbGrade> getGradesSemGrupo() {
        return gradesSemGrupo;
    }

    public void setGradesSemGrupo(List<AlbGrade> gradesSemGrupo) {
        this.gradesSemGrupo = gradesSemGrupo;
    }
    
}
