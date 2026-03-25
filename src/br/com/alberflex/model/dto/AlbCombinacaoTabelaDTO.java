/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package br.com.alberflex.model.dto;

/**
 *
 * @author ppereira
 */
public class AlbCombinacaoTabelaDTO {

    private String id_comb;
    private String nome;
    private String data;
    private String qtd;
    
    private String item;
    private String secGrade;
    private String codGrade;
    private String valor;

    public String getItem() {
        return item;
    }

    public void setItem(String item) {
        this.item = item;
    }

    public String getSecGrade() {
        return secGrade;
    }

    public void setSecGrade(String secGrade) {
        this.secGrade = secGrade;
    }

    public String getCodGrade() {
        return codGrade;
    }

    public void setCodGrade(String codGrade) {
        this.codGrade = codGrade;
    }

    public String getValor() {
        return valor;
    }

    public void setValor(String valor) {
        this.valor = valor;
    }
    

    public String getId_comb() {
        return id_comb;
    }

    public void setId_comb(String id_comb) {
        this.id_comb = id_comb;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getData() {
        return data;
    }

    public void setData(String data) {
        this.data = data;
    }

    public String getQtd() {
        return qtd;
    }

    public void setQtd(String qtd) {
        this.qtd = qtd;
    }

}
