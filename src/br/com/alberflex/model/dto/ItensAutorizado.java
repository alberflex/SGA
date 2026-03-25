/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package br.com.alberflex.model.dto;

import java.util.Date;

/**
 *
 * @author tsutilo
 */
public class ItensAutorizado {
    private String cod_empresa;
    private String cod_item;
    private String cod_grade_1;
    private String cod_grade_2;
    private String cod_grade_3;
    private String cod_grade_4;
    private String cod_grade_5;
    private int qtd_autorizada;
    private int qtd_utilizada;
    private String cod_cliente;
    private String nom_cliente;
    private Date dat_validade;

   //Criados os getter e setter da classe alb_itens_autorizado.

    public Date getDat_validade() {
        return dat_validade;
    }

    public void setDat_validade(Date dat_validade) {
        this.dat_validade = dat_validade;
    }

        public String getCod_empresa() {
        return cod_empresa;
    }

    public void setCod_empresa(String cod_empresa) {
        this.cod_empresa = cod_empresa;
    }

    public String getNom_cliente() {
        return nom_cliente;
    }

    public void setNom_cliente(String nom_cliente) {
        this.nom_cliente = nom_cliente;
    }

    public String getCod_cliente() {
        return cod_cliente;
    }

    public void setCod_cliente(String cod_cliente) {
        this.cod_cliente = cod_cliente;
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

    public int getQtd_autorizada() {
        return qtd_autorizada;
    }

    public void setQtd_autorizada(int qtd_autorizada) {
        this.qtd_autorizada = qtd_autorizada;
    }

    public int getQtd_utilizada() {
        return qtd_utilizada;
    }

    public void setQtd_utilizada(int qtd_utilizada) {
        this.qtd_utilizada = qtd_utilizada;
    }
}
