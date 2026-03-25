package br.com.alberflex.model.dto;

import java.math.BigDecimal;
import java.util.Date;

/**
 * Referênca à entidade de demanda do MRP -> tabela LOGIX.MRP_DEM_GRADE
 * @author Israel Murat Corrêa
 * @since 17/11/2020
 */
public class MrpDemGrade {
    
    protected Empresa empresa; 
    protected String numDocum; 
    protected Item item;
    protected AlbGrade grade1; 
    protected AlbGrade grade2;
    protected AlbGrade grade3; 
    protected AlbGrade grade4; 
    protected AlbGrade grade5; 
    protected Date przEntrega;
    protected BigDecimal qtdSaldo;
    protected Empresa empresaNecessidade; 
    protected PedidoItem itemPedido;

    public Empresa getEmpresa() {
        return empresa;
    }

    public void setEmpresa(Empresa empresa) {
        this.empresa = empresa;
    }

    public String getNumDocum() {
        return numDocum;
    }

    public void setNumDocum(String numDocum) {
        this.numDocum = numDocum;
    }

    public Item getItem() {
        return item;
    }

    public void setItem(Item item) {
        this.item = item;
    }

    public AlbGrade getGrade1() {
        return grade1;
    }

    public void setGrade1(AlbGrade grade1) {
        this.grade1 = grade1;
    }

    public AlbGrade getGrade2() {
        return grade2;
    }

    public void setGrade2(AlbGrade grade2) {
        this.grade2 = grade2;
    }

    public AlbGrade getGrade3() {
        return grade3;
    }

    public void setGrade3(AlbGrade grade3) {
        this.grade3 = grade3;
    }

    public AlbGrade getGrade4() {
        return grade4;
    }

    public void setGrade4(AlbGrade grade4) {
        this.grade4 = grade4;
    }

    public AlbGrade getGrade5() {
        return grade5;
    }

    public void setGrade5(AlbGrade grade5) {
        this.grade5 = grade5;
    }

    public Date getPrzEntrega() {
        return przEntrega;
    }

    public void setPrzEntrega(Date przEntrega) {
        this.przEntrega = przEntrega;
    }

    public BigDecimal getQtdSaldo() {
        return qtdSaldo;
    }

    public void setQtdSaldo(BigDecimal qtdSaldo) {
        this.qtdSaldo = qtdSaldo;
    }

    public Empresa getEmpresaNecessidade() {
        return empresaNecessidade;
    }

    public void setEmpresaNecessidade(Empresa empresaNecessidade) {
        this.empresaNecessidade = empresaNecessidade;
    }

    public PedidoItem getItemPedido() {
        return itemPedido;
    }

    public void setItemPedido(PedidoItem itemPedido) {
        this.itemPedido = itemPedido;
    }
    
}