package br.com.alberflex.model.dto;

/**
 * @author Israel Murat Corrêa
 * @since  13/10/2020
 * Referencia a tabela LOGIX.CTR_GRADE
 */
public class ControleGrade {
    
    protected Empresa empresa; 
    protected String codTipGrade; 
    protected Grade grade; 
    protected String descrCabecZoom;
    protected String nomTabelaZoom; 
    protected String descrColZoom1;
    protected String descrColZoom2;
    protected String codProgrManut; 
    protected String iesCtrEmpresa;
    protected String nomZoomMetadado;
    protected String nomImagemGrade;

    public Empresa getEmpresa() {
        return empresa;
    }

    public void setEmpresa(Empresa empresa) {
        this.empresa = empresa;
    }

    public String getCodTipGrade() {
        return codTipGrade;
    }

    public void setCodTipGrade(String codTipGrade) {
        this.codTipGrade = codTipGrade;
    }

    public Grade getGrade() {
        return grade;
    }

    public void setGrade(Grade grade) {
        this.grade = grade;
    }

    public String getDescrCabecZoom() {
        return descrCabecZoom;
    }

    public void setDescrCabecZoom(String descrCabecZoom) {
        this.descrCabecZoom = descrCabecZoom;
    }

    public String getNomTabelaZoom() {
        return nomTabelaZoom;
    }

    public void setNomTabelaZoom(String nomTabelaZoom) {
        this.nomTabelaZoom = nomTabelaZoom;
    }

    public String getDescrColZoom1() {
        return descrColZoom1;
    }

    public void setDescrColZoom1(String descrColZoom1) {
        this.descrColZoom1 = descrColZoom1;
    }

    public String getDescrColZoom2() {
        return descrColZoom2;
    }

    public void setDescrColZoom2(String descrColZoom2) {
        this.descrColZoom2 = descrColZoom2;
    }

    public String getCodProgrManut() {
        return codProgrManut;
    }

    public void setCodProgrManut(String codProgrManut) {
        this.codProgrManut = codProgrManut;
    }

    public String getIesCtrEmpresa() {
        return iesCtrEmpresa;
    }

    public void setIesCtrEmpresa(String iesCtrEmpresa) {
        this.iesCtrEmpresa = iesCtrEmpresa;
    }

    public String getNomZoomMetadado() {
        return nomZoomMetadado;
    }

    public void setNomZoomMetadado(String nomZoomMetadado) {
        this.nomZoomMetadado = nomZoomMetadado;
    }

    public String getNomImagemGrade() {
        return nomImagemGrade;
    }

    public void setNomImagemGrade(String nomImagemGrade) {
        this.nomImagemGrade = nomImagemGrade;
    }
    
}
