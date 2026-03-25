package br.com.alberflex.model.dto;

import java.util.Objects;

/**
 * Referência a todas as tabelas ALB_GRADE_X -> onde X é o número da Grade
 * Alterado por icorrea - 13/10/2020
 */
public class AlbGrade implements Comparable<AlbGrade> {
    
    protected Empresa empresa;
    
    // Referencia ao campo TIP_GRADE
    protected String codGrade;
    
    protected String des_tip_grade;
    protected String des_cor;
    protected String tip_grd_duplicador;
    protected String cor_grd_duplicador;
    protected String cod_preco_base;
    protected String par_grade;
    protected String grade;

    public AlbGrade() {
    }

    public AlbGrade(Empresa empresa) {
        this.empresa = empresa;
    }

    public AlbGrade(Empresa empresa, String codGrade) {
        this.empresa = empresa;
        this.codGrade = codGrade;
    }
    
    @Override
    public int compareTo(AlbGrade o) {
        return this.codGrade.compareTo(o.codGrade);
    }

    public Empresa getEmpresa() {
        return empresa;
    }

    public void setEmpresa(Empresa empresa) {
        this.empresa = empresa;
    }

    public String getCodGrade() {
        return codGrade;
    }

    public void setCodGrade(String codGrade) {
        this.codGrade = codGrade;
    }

    public String getDes_tip_grade() {
        return des_tip_grade;
    }

    public void setDes_tip_grade(String des_tip_grade) {
        this.des_tip_grade = des_tip_grade;
    }

    public String getDes_cor() {
        return des_cor;
    }

    public void setDes_cor(String des_cor) {
        this.des_cor = des_cor;
    }

    public String getTip_grd_duplicador() {
        return tip_grd_duplicador;
    }

    public void setTip_grd_duplicador(String tip_grd_duplicador) {
        this.tip_grd_duplicador = tip_grd_duplicador;
    }

    public String getCor_grd_duplicador() {
        return cor_grd_duplicador;
    }

    public void setCor_grd_duplicador(String cor_grd_duplicador) {
        this.cor_grd_duplicador = cor_grd_duplicador;
    }

    public String getCod_preco_base() {
        return cod_preco_base;
    }

    public void setCod_preco_base(String cod_preco_base) {
        this.cod_preco_base = cod_preco_base;
    }

    public String getPar_grade() {
        return par_grade;
    }

    public void setPar_grade(String par_grade) {
        this.par_grade = par_grade;
    }

    public String getGrade() {
        return grade;
    }

    public void setGrade(String grade) {
        this.grade = grade;
    }

    @Override
    public int hashCode() {
        int hash = 3;
        hash = 11 * hash + Objects.hashCode(this.empresa);
        hash = 11 * hash + Objects.hashCode(this.codGrade);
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
        final AlbGrade other = (AlbGrade) obj;
        if (!Objects.equals(this.codGrade, other.codGrade)) {
            return false;
        }
        if (!Objects.equals(this.empresa, other.empresa)) {
            return false;
        }
        return true;
    }
    
}
