/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package br.com.alberflex.model.dto;

import java.sql.Date;

/**
 *
 * @author tsutilo
 */
public class AlbNecessidade {

    private static final long serialVersionUID = 1L;
    private String cod_empresa;
    private String cod_item;
    private String cod_item_pai;
    private Date dat_entrega;
    private double qtd_planej;
    private String num_docum;
    private String cod_grade_1;
    private String cod_grade_2;
    private String cod_grade_3;
    private String cod_grade_4;
    private String cod_grade_5;
    private String cod_familia;
    private String ies_situa;
    private String gera_ordem;
    private int sequencia;

   public AlbNecessidade(){

   }

    public String getCod_empresa() {
        return cod_empresa;
    }

    public void setCod_empresa(String cod_empresa) {
        this.cod_empresa = cod_empresa;
    }

    public String getCod_familia() {
        return cod_familia;
    }

    public void setCod_familia(String cod_familia) {
        this.cod_familia = cod_familia;
    }

    public String getCod_grade_1() {
        return cod_grade_1;
    }

    public void setCod_grade_1(String cod_grade_1) {
        this.cod_grade_1 = cod_grade_1;
    }

    public String getCod_grade_2() {
        return cod_grade_2;
    }

    public void setCod_grade_2(String cod_grade_2) {
        this.cod_grade_2 = cod_grade_2;
    }

    public String getCod_grade_3() {
        return cod_grade_3;
    }

    public void setCod_grade_3(String cod_grade_3) {
        this.cod_grade_3 = cod_grade_3;
    }

    public String getCod_grade_4() {
        return cod_grade_4;
    }

    public void setCod_grade_4(String cod_grade_4) {
        this.cod_grade_4 = cod_grade_4;
    }

    public String getCod_grade_5() {
        return cod_grade_5;
    }

    public void setCod_grade_5(String cod_grade_5) {
        this.cod_grade_5 = cod_grade_5;
    }

    public String getCod_item() {
        return cod_item;
    }

    public void setCod_item(String cod_item) {
        this.cod_item = cod_item;
    }

    public String getCod_item_pai() {
        return cod_item_pai;
    }

    public void setCod_item_pai(String cod_item_pai) {
        this.cod_item_pai = cod_item_pai;
    }

    public Date getDat_entrega() {
        return dat_entrega;
    }

    public void setDat_entrega(Date dat_entrega) {
        this.dat_entrega = dat_entrega;
    }

    public String getGera_ordem() {
        return gera_ordem;
    }

    public void setGera_ordem(String gera_ordem) {
        this.gera_ordem = gera_ordem;
    }

    public String getIes_situa() {
        return ies_situa;
    }

    public void setIes_situa(String ies_situa) {
        this.ies_situa = ies_situa;
    }

    public String getNum_docum() {
        return num_docum;
    }

    public void setNum_docum(String num_docum) {
        this.num_docum = num_docum;
    }

    public double getQtd_planej() {
        return qtd_planej;
    }

    public void setQtd_planej(double qtd_planej) {
        this.qtd_planej = qtd_planej;
    }

    public int getSequencia() {
        return sequencia;
    }

    public void setSequencia(int sequencia) {
        this.sequencia = sequencia;
    }

   

}
