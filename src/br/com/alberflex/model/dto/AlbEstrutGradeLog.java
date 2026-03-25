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
public class AlbEstrutGradeLog {

    private static final long serialVersionUID = 1L;
    private String cod_empresa ;
    private String cod_item_pai ;
    private String cod_grade_1 ;
    private String cod_grade_2 ;
    private String cod_grade_3 ;
    private String cod_grade_4 ;
    private String cod_grade_5 ;
    private String cod_item_compon_antigo ;
    private String cod_item_compon_novo ;
    private Date dat_validade_ini_antigo ;
    private Date dat_validade_ini_novo ;
    private Date dat_validade_fim_antigo ;
    private Date dat_validade_fim_novo ;
    private Date dat_atualizacao ;
    private String usuario ;

    /**
     * Construtor padrão
     *
     * @author tsutilo
     * @version 1.0
     */

   public AlbEstrutGradeLog(){

   }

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

    public String getCod_item_compon_antigo() {
        return cod_item_compon_antigo;
    }

    public void setCod_item_compon_antigo(String cod_item_compon_antigo) {
        this.cod_item_compon_antigo = cod_item_compon_antigo;
    }

    public String getCod_item_compon_novo() {
        return cod_item_compon_novo;
    }

    public void setCod_item_compon_novo(String cod_item_compon_novo) {
        this.cod_item_compon_novo = cod_item_compon_novo;
    }

    public String getCod_item_pai() {
        return cod_item_pai;
    }

    public void setCod_item_pai(String cod_item_pai) {
        this.cod_item_pai = cod_item_pai;
    }

    public Date getDat_atualizacao() {
        return dat_atualizacao;
    }

    public void setDat_atualizacao(Date dat_atualizacao) {
        this.dat_atualizacao = dat_atualizacao;
    }

    public Date getDat_validade_fim_antigo() {
        return dat_validade_fim_antigo;
    }

    public void setDat_validade_fim_antigo(Date dat_validade_fim_antigo) {
        this.dat_validade_fim_antigo = dat_validade_fim_antigo;
    }

    public Date getDat_validade_fim_novo() {
        return dat_validade_fim_novo;
    }

    public void setDat_validade_fim_novo(Date dat_validade_fim_novo) {
        this.dat_validade_fim_novo = dat_validade_fim_novo;
    }

    public Date getDat_validade_ini_antigo() {
        return dat_validade_ini_antigo;
    }

    public void setDat_validade_ini_antigo(Date dat_validade_ini_antigo) {
        this.dat_validade_ini_antigo = dat_validade_ini_antigo;
    }

    public Date getDat_validade_ini_novo() {
        return dat_validade_ini_novo;
    }

    public void setDat_validade_ini_novo(Date dat_validade_ini_novo) {
        this.dat_validade_ini_novo = dat_validade_ini_novo;
    }

    public String getUsuario() {
        return usuario;
    }

    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }



}
