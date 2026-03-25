/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package br.com.alberflex.model.dto;

import java.math.BigDecimal;

/**
 * @author icorrea
 * @since 28/01/2020
 * @version 1.0
 */
public class ItemEngenharia {
    
    private String codItemFinal;
    private String codItemPai;
    private String codItemComponente;
    private String acabamento;
    private String nivel;
    private BigDecimal quantidade;
    private String descricao;
    private String material;
    private String tinta;
    private BigDecimal peso;

    public ItemEngenharia(String codItemFinal, String codItemPai, String codItemComponente, 
            String acabamento, String nivel, BigDecimal quantidade, String descricao, 
            String material, String tinta, BigDecimal peso) {
        
        this.codItemFinal = codItemFinal;
        this.codItemPai = codItemPai;
        this.codItemComponente = codItemComponente;
        this.acabamento = acabamento;
        this.nivel = nivel;
        this.quantidade = quantidade;
        this.descricao = descricao;
        this.material = material;
        this.tinta = tinta;
        this.peso = peso;
    }
    
    public String getCodItemFinal() {
        return codItemFinal;
    }

    public void setCodItemFinal(String codItemFinal) {
        this.codItemFinal = codItemFinal;
    }

    public String getCodItemPai() {
        return codItemPai;
    }

    public void setCodItemPai(String codItemPai) {
        this.codItemPai = codItemPai;
    }

    public String getCodItemComponente() {
        return codItemComponente;
    }

    public void setCodItemComponente(String codItemComponente) {
        this.codItemComponente = codItemComponente;
    }

    public String getAcabamento() {
        return acabamento;
    }

    public void setAcabamento(String acabamento) {
        this.acabamento = acabamento;
    }

    public String getNivel() {
        return nivel;
    }

    public void setNivel(String nivel) {
        this.nivel = nivel;
    }

    public BigDecimal getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(BigDecimal quantidade) {
        this.quantidade = quantidade;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public String getMaterial() {
        return material;
    }

    public void setMaterial(String material) {
        this.material = material;
    }

    public String getTinta() {
        return tinta;
    }

    public void setTinta(String tinta) {
        this.tinta = tinta;
    }

    public BigDecimal getPeso() {
        return peso;
    }

    public void setPeso(BigDecimal peso) {
        this.peso = peso;
    }
    
}
