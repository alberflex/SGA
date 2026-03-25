package br.com.alberflex.model.dto;

import API.sysVariaveis;
import br.com.alberflex.model.dao.AnaliseCustoGerencialDAO;
import java.math.BigDecimal;
import java.text.DecimalFormat;

/**
 *
 * @author ddalalibera
 */
public class AnaliseCustoGerencial {

    private String codItem;
    private String descItem;
    private String numGrade1;
    private String numGrade2;
    private String numGrade3;
    private String numGrade4;
    private String numGrade5;
    private String codItemCompon;
    private BigDecimal qtdNecessaria;
    private int nivel;
    private BigDecimal vr_unit;
    private BigDecimal vr_total;
    private BigDecimal vr_final;
    private BigDecimal markup;
    private String dataRef;
    private String linkPai;
    private AnaliseCustoGerencialDAO dao = new AnaliseCustoGerencialDAO();
    public enum TiposAnalise {ENGENHARIA, CUSTOS};

    @Override
    public String toString() {
        DecimalFormat formato = new DecimalFormat("0000.000000");
        String texto = codItemCompon + "   R$" + vr_total;
        try {
            texto = "[" + formato.format(qtdNecessaria) + "]  " + codItemCompon + " _R$" + lpad(vr_final.setScale(2, BigDecimal.ROUND_UP).toString(), 6, " ") + " - " + (dao.buscaItemDesc(codItemCompon, sysVariaveis.getCodEmpresa()))[0];
        } catch (Exception ex) {  }
        return texto;
    }

    public String getDataRef() {
        return dataRef;
    }

    public void setDataRef(String dataRef) {
        this.dataRef = dataRef;
    }

    public String getLinkPai() {
        return linkPai;
    }

    public void setLinkPai(String linkPai) {
        this.linkPai = linkPai;
    }

    public BigDecimal getMarkup() {
        return markup;
    }

    public void setMarkup(BigDecimal markup) {
        this.markup = markup;
    }

    public BigDecimal getVr_final() {
        return vr_final;
    }

    public void setVr_final(BigDecimal vr_final) {
        this.vr_final = vr_final;
    }

    public BigDecimal getVr_total() {
        return vr_total;
    }

    public void setVr_total(BigDecimal vr_total) {
        this.vr_total = vr_total;
    }

    public BigDecimal getVr_unit() {
        return vr_unit;
    }

    public void setVr_unit(BigDecimal vr_unit) {
        this.vr_unit = vr_unit;
    }

    public int getNivel() {
        return nivel;
    }

    public void setNivel(int nivel) {
        this.nivel = nivel;
    }

    public String getCodItemCompon() {
        return codItemCompon;
    }

    public void setCodItemCompon(String codItemCompon) {
        this.codItemCompon = codItemCompon;
    }

    public BigDecimal getQtdNecessaria() {
        return qtdNecessaria;
    }

    public void setQtdNecessaria(BigDecimal qtdNecessaria) {
        this.qtdNecessaria = qtdNecessaria;
    }

    public String getNumGrade1() {
        return numGrade1;
    }

    public void setNumGrade1(String numGrade1) {
        this.numGrade1 = numGrade1;
    }

    public String getNumGrade2() {
        return numGrade2;
    }

    public void setNumGrade2(String numGrade2) {
        this.numGrade2 = numGrade2;
    }

    public String getNumGrade3() {
        return numGrade3;
    }

    public void setNumGrade3(String numGrade3) {
        this.numGrade3 = numGrade3;
    }

    public String getNumGrade4() {
        return numGrade4;
    }

    public void setNumGrade4(String numGrade4) {
        this.numGrade4 = numGrade4;
    }

    public String getNumGrade5() {
        return numGrade5;
    }

    public void setNumGrade5(String numGrade5) {
        this.numGrade5 = numGrade5;
    }

    public String getCodItem() {
        return codItem;
    }

    public void setCodItem(String codItem) {
        this.codItem = codItem;
    }

    public String getDescItem() {
        return descItem;
    }

    public void setDescItem(String descItem) {
        this.descItem = descItem;
    }

    private String lpad(String valueToPad, int size, String filler) {
        while (valueToPad.length() < size) {
            valueToPad = filler + valueToPad;
        }
        return valueToPad;
    }

}
