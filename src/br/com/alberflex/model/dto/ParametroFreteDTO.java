/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package br.com.alberflex.model.dto;

import java.math.BigDecimal;

/**
 *
 * @author ppereira
 */
public class ParametroFreteDTO {

    private int id_parametro;
    private String cod_empresa;
    private String cod_transpor;
    private String den_transpor;
    private String cod_cidade;
    private String den_cidade;
    private BigDecimal fixo_1;
    private BigDecimal fixo_2;
    private BigDecimal fixo_3;
    private BigDecimal acada_kg;
    private BigDecimal acada_valor;
    private BigDecimal acima_kg;
    private BigDecimal acima_valor;
    private BigDecimal suframa;
    private String cid_reg;

    private BigDecimal acada_m3;
    private BigDecimal valor_acada_m3;
    private BigDecimal acada_kg_porc;
    private BigDecimal porc_total_nf;

    public BigDecimal getAcada_m3() {
        return acada_m3;
    }

    public void setAcada_m3(BigDecimal acada_m3) {
        this.acada_m3 = acada_m3;
    }

    public BigDecimal getValor_acada_m3() {
        return valor_acada_m3;
    }

    public void setValor_acada_m3(BigDecimal valor_acada_m3) {
        this.valor_acada_m3 = valor_acada_m3;
    }

    public BigDecimal getAcada_kg_porc() {
        return acada_kg_porc;
    }

    public void setAcada_kg_porc(BigDecimal acada_kg_porc) {
        this.acada_kg_porc = acada_kg_porc;
    }

    public BigDecimal getPorc_total_nf() {
        return porc_total_nf;
    }

    public void setPorc_total_nf(BigDecimal porc_total_nf) {
        this.porc_total_nf = porc_total_nf;
    }

    public int getId_parametro() {
        return id_parametro;
    }

    public void setId_parametro(int id_parametro) {
        this.id_parametro = id_parametro;
    }

    public String getCod_empresa() {
        return cod_empresa;
    }

    public void setCod_empresa(String cod_empresa) {
        this.cod_empresa = cod_empresa;
    }

    public String getCod_transpor() {
        return cod_transpor;
    }

    public void setCod_transpor(String cod_transpor) {
        this.cod_transpor = cod_transpor;
    }

    public String getDen_transpor() {
        return den_transpor;
    }

    public void setDen_transpor(String den_transpor) {
        this.den_transpor = den_transpor;
    }

    public String getCod_cidade() {
        return cod_cidade;
    }

    public void setCod_cidade(String cod_cidade) {
        this.cod_cidade = cod_cidade;
    }

    public String getDen_cidade() {
        return den_cidade;
    }

    public void setDen_cidade(String den_cidade) {
        this.den_cidade = den_cidade;
    }

    public BigDecimal getFixo_1() {
        return fixo_1;
    }

    public void setFixo_1(BigDecimal fixo_1) {
        this.fixo_1 = fixo_1;
    }

    public BigDecimal getFixo_2() {
        return fixo_2;
    }

    public void setFixo_2(BigDecimal fixo_2) {
        this.fixo_2 = fixo_2;
    }

    public BigDecimal getFixo_3() {
        return fixo_3;
    }

    public void setFixo_3(BigDecimal fixo_3) {
        this.fixo_3 = fixo_3;
    }

    public BigDecimal getAcada_kg() {
        return acada_kg;
    }

    public void setAcada_kg(BigDecimal acada_kg) {
        this.acada_kg = acada_kg;
    }

    public BigDecimal getAcada_valor() {
        return acada_valor;
    }

    public void setAcada_valor(BigDecimal acada_valor) {
        this.acada_valor = acada_valor;
    }

    public BigDecimal getAcima_kg() {
        return acima_kg;
    }

    public void setAcima_kg(BigDecimal acima_kg) {
        this.acima_kg = acima_kg;
    }

    public BigDecimal getAcima_valor() {
        return acima_valor;
    }

    public void setAcima_valor(BigDecimal acima_valor) {
        this.acima_valor = acima_valor;
    }

    public BigDecimal getSuframa() {
        return suframa;
    }

    public void setSuframa(BigDecimal suframa) {
        this.suframa = suframa;
    }

    public String getCid_reg() {
        return cid_reg;
    }

    public void setCid_reg(String cid_reg) {
        this.cid_reg = cid_reg;
    }

}
