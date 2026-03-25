/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package br.com.alberflex.model.dto;

import java.util.Date;

/**
 *
 * @author ddalalibera
 */
public class AcompanhamentoPedidos {

    private int pedido;
    //private Date data; #46502
    private String cliente;
    private String item;
    private String grades;
    private int nivel;
    private String descricao;
    private double qtdNecess;
    private double qtdEstoq;
    private double qtdReservado;
    private double perc;
    
    // -- #46502
    private Date dataProd;
    private Date dataCli;
    private String filtroProducao;

    public String getGrades() {
        return grades;
    }

    public void setGrades(String grades) {
        this.grades = grades;
    }

    public double getPerc() {
        return perc;
    }

    public void setPerc(double perc) {
        this.perc = perc;
    }

    public double getQtdReservado() {
        return qtdReservado;
    }

    public void setQtdReservado(double qtdReservado) {
        this.qtdReservado = qtdReservado;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public String getItem() {
        return item;
    }

    public void setItem(String item) {
        this.item = item;
    }

    public int getNivel() {
        return nivel;
    }

    public void setNivel(int nivel) {
        this.nivel = nivel;
    }

    public String getCliente() {
        return cliente;
    }

    public void setCliente(String cliente) {
        this.cliente = cliente;
    }

    public double getQtdEstoq() {
        return qtdEstoq;
    }

    public void setQtdEstoq(double qtdEstoq) {
        this.qtdEstoq = qtdEstoq;
    }

    public double getQtdNecess() {
        return qtdNecess;
    }

    public void setQtdNecess(double qtdNecess) {
        this.qtdNecess = qtdNecess;
    }

    /*public Date getData() {
        return data;
    }

    public void setData(Date data) {
        this.data = data;
    }*/

    public int getPedido() {
        return pedido;
    }

    public void setPedido(int pedido) {
        this.pedido = pedido;
    }

    public Date getDataProd() {
        return dataProd;
    }

    public void setDataProd(Date dataProd) {
        this.dataProd = dataProd;
    }

    public Date getDataCli() {
        return dataCli;
    }

    public void setDataCli(Date dataCli) {
        this.dataCli = dataCli;
    }

    public String getFiltroProducao() {
        return filtroProducao;
    }

    public void setFiltroProducao(String filtroProducao) {
        this.filtroProducao = filtroProducao;
    }
}
