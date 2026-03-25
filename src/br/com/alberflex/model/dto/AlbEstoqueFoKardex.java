/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package br.com.alberflex.model.dto;

import java.sql.Date;

/**
 *
 * @author ddalalibera
 */
public class AlbEstoqueFoKardex {

    private String cod_empresa;
    private int num_pedido;
    private String cod_item;
    private String cod_grade_1;
    private String cod_grade_2;
    private String cod_grade_3;
    private String cod_grade_4;
    private String cod_grade_5;
    private String tip_movto;
    private Date dat_movto;
    private int qtd_ant;
    private int qtd_movto;
    private String usuario;

    public String getCod_empresa() {
        return cod_empresa;
    }

    public void setCod_empresa(String cod_empresa) {
        this.cod_empresa = cod_empresa;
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

    public Date getDat_movto() {
        return dat_movto;
    }

    public void setDat_movto(Date dat_movto) {
        this.dat_movto = dat_movto;
    }

    public int getNum_pedido() {
        return num_pedido;
    }

    public void setNum_pedido(int num_pedido) {
        this.num_pedido = num_pedido;
    }

    public int getQtd_ant() {
        return qtd_ant;
    }

    public void setQtd_ant(int qtd_ant) {
        this.qtd_ant = qtd_ant;
    }

    public int getQtd_movto() {
        return qtd_movto;
    }

    public void setQtd_movto(int qtd_movto) {
        this.qtd_movto = qtd_movto;
    }

    public String getTip_movto() {
        return tip_movto;
    }

    public void setTip_movto(String tip_movto) {
        this.tip_movto = tip_movto;
    }

    public String getUsuario() {
        return usuario;
    }

    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }
}
