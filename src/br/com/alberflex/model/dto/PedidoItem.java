/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package br.com.alberflex.model.dto;

import java.math.BigDecimal;
import java.util.Date;

/**
 * @author Israel Murat Corrêa
 * @since  10/09/2020
 * Referência aos itens do pedido, tabelas: LOGIX.PED_ITENS e LOGIX.PED_ITENS_GRADE
 */
public class PedidoItem {
    
    protected Empresa empresa;
    protected Pedido pedido;
    protected int numSequencia;
    protected ItemProduto itemProduto;
    protected BigDecimal pctDescAdic;
    protected BigDecimal preUnit;
    protected BigDecimal qtdPecasSolic;
    protected BigDecimal qtdPecasAtend;
    protected BigDecimal qtdPecasCancel;
    protected BigDecimal qtdPecasReserv;
    protected Date przEntrega;
    protected BigDecimal valDescComUnit;
    protected BigDecimal valFreteUnit;
    protected BigDecimal valSeguroUnit;
    protected BigDecimal qtdPecasRomaneio;
    protected BigDecimal pctDescBruto;

    public PedidoItem() {
    }

    public PedidoItem(Empresa empresa, Pedido pedido, int numSequencia) {
        this.empresa = empresa;
        this.pedido = pedido;
        this.numSequencia = numSequencia;
    }
    
    public PedidoItem(Empresa empresa, Pedido pedido, int numSequencia, ItemProduto itemProduto) {
        this.empresa = empresa;
        this.pedido = pedido;
        this.numSequencia = numSequencia;
        this.itemProduto = itemProduto;
    }

    public Empresa getEmpresa() {
        return empresa;
    }

    public void setEmpresa(Empresa empresa) {
        this.empresa = empresa;
    }

    public Pedido getPedido() {
        return pedido;
    }

    public void setPedido(Pedido pedido) {
        this.pedido = pedido;
    }

    public int getNumSequencia() {
        return numSequencia;
    }

    public void setNumSequencia(int numSequencia) {
        this.numSequencia = numSequencia;
    }

    public ItemProduto getItemProduto() {
        return itemProduto;
    }

    public void setItemProduto(ItemProduto itemProduto) {
        this.itemProduto = itemProduto;
    }

    public BigDecimal getPctDescAdic() {
        return pctDescAdic;
    }

    public void setPctDescAdic(BigDecimal pctDescAdic) {
        this.pctDescAdic = pctDescAdic;
    }

    public BigDecimal getPreUnit() {
        return preUnit;
    }

    public void setPreUnit(BigDecimal preUnit) {
        this.preUnit = preUnit;
    }

    public BigDecimal getQtdPecasSolic() {
        return qtdPecasSolic;
    }

    public void setQtdPecasSolic(BigDecimal qtdPecasSolic) {
        this.qtdPecasSolic = qtdPecasSolic;
    }

    public BigDecimal getQtdPecasAtend() {
        return qtdPecasAtend;
    }

    public void setQtdPecasAtend(BigDecimal qtdPecasAtend) {
        this.qtdPecasAtend = qtdPecasAtend;
    }

    public BigDecimal getQtdPecasCancel() {
        return qtdPecasCancel;
    }

    public void setQtdPecasCancel(BigDecimal qtdPecasCancel) {
        this.qtdPecasCancel = qtdPecasCancel;
    }

    public BigDecimal getQtdPecasReserv() {
        return qtdPecasReserv;
    }

    public void setQtdPecasReserv(BigDecimal qtdPecasReserv) {
        this.qtdPecasReserv = qtdPecasReserv;
    }

    public Date getPrzEntrega() {
        return przEntrega;
    }

    public void setPrzEntrega(Date przEntrega) {
        this.przEntrega = przEntrega;
    }

    public BigDecimal getValDescComUnit() {
        return valDescComUnit;
    }

    public void setValDescComUnit(BigDecimal valDescComUnit) {
        this.valDescComUnit = valDescComUnit;
    }

    public BigDecimal getValFreteUnit() {
        return valFreteUnit;
    }

    public void setValFreteUnit(BigDecimal valFreteUnit) {
        this.valFreteUnit = valFreteUnit;
    }

    public BigDecimal getValSeguroUnit() {
        return valSeguroUnit;
    }

    public void setValSeguroUnit(BigDecimal valSeguroUnit) {
        this.valSeguroUnit = valSeguroUnit;
    }

    public BigDecimal getQtdPecasRomaneio() {
        return qtdPecasRomaneio;
    }

    public void setQtdPecasRomaneio(BigDecimal qtdPecasRomaneio) {
        this.qtdPecasRomaneio = qtdPecasRomaneio;
    }

    public BigDecimal getPctDescBruto() {
        return pctDescBruto;
    }

    public void setPctDescBruto(BigDecimal pctDescBruto) {
        this.pctDescBruto = pctDescBruto;
    }
    
}
