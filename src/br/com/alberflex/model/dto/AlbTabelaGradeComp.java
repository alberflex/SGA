package br.com.alberflex.model.dto;

import java.math.BigDecimal;

public class AlbTabelaGradeComp {
    
    private String codEmpresa;
    private String codItem;
    private int numGrade;
    private String conGrade;
    private BigDecimal valor;

    public String getCodEmpresa() {
        return codEmpresa;
    }

    public void setCodEmpresa(String codEmpresa) {
        this.codEmpresa = codEmpresa;
    }

    public String getCodItem() {
        return codItem;
    }

    public void setCodItem(String codItem) {
        this.codItem = codItem;
    }

    public int getNumGrade() {
        return numGrade;
    }

    public void setNumGrade(int numGrade) {
        this.numGrade = numGrade;
    }

    public String getConGrade() {
        return conGrade;
    }

    public void setConGrade(String conGrade) {
        this.conGrade = conGrade;
    }

    public BigDecimal getValor() {
        return valor;
    }

    public void setValor(BigDecimal valor) {
        this.valor = valor;
    }
    
    
            
}
