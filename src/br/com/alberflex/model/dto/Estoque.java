/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package br.com.alberflex.model.dto;

import java.math.BigDecimal;
import java.util.Date;

/**
 *
 * @author tsutilo
 * @version 2.0
 * @update 27/01/2020 - icorrea
 */
public class Estoque {

    protected static final long serialVersionUID = 1L;
    protected Empresa empresa;
    protected Item item;
    private String codGrade1;
    private String codGrade2;
    private String codGrade3;
    private String codGrade4;
    private String codGrade5;
    private int qtdTotal;
    private int qtdRetira;
    protected BigDecimal qtdLiberada; 
    protected BigDecimal qtdImpedida; 
    protected BigDecimal qtdRejeitada; 
    protected BigDecimal qtdLibExcep;
    protected BigDecimal qtdDispVenda; 
    protected BigDecimal qtdReservada; 
    protected Date datUltInvent;
    protected Date datUltEntrada; 
    protected Date datUltSaida;

        /**
     *
     * @author tsutilo
     */
    public Estoque(){
    }

    public Estoque(Empresa empresa, Item item) {
        this.empresa = empresa;
        this.item = item;
    }

    //Getter e Settter

    public Empresa getEmpresa() {
        return empresa;
    }

    public void setEmpresa(Empresa empresa) {
        this.empresa = empresa;
    }

    public Item getItem() {
        return item;
    }

    public void setItem(Item item) {
        this.item = item;
    }

    public String getCodGrade1() {
        return codGrade1;
    }

    public void setCodGrade1(String codGrade1) {
        this.codGrade1 = codGrade1;
    }

    public String getCodGrade2() {
        return codGrade2;
    }

    public void setCodGrade2(String codGrade2) {
        this.codGrade2 = codGrade2;
    }

    public String getCodGrade3() {
        return codGrade3;
    }

    public void setCodGrade3(String codGrade3) {
        this.codGrade3 = codGrade3;
    }

    public String getCodGrade4() {
        return codGrade4;
    }

    public void setCodGrade4(String codGrade4) {
        this.codGrade4 = codGrade4;
    }

    public String getCodGrade5() {
        return codGrade5;
    }

    public void setCodGrade5(String codGrade5) {
        this.codGrade5 = codGrade5;
    }

    public int getQtdTotal() {
        return qtdTotal;
    }

    public void setQtdTotal(int qtdTotal) {
        this.qtdTotal = qtdTotal;
    }

    public int getQtdRetira() {
        return qtdRetira;
    }

    public void setQtdRetira(int qtdRetira) {
        this.qtdRetira = qtdRetira;
    }

    public BigDecimal getQtdLiberada() {
        return qtdLiberada;
    }

    public void setQtdLiberada(BigDecimal qtdLiberada) {
        this.qtdLiberada = qtdLiberada;
    }

    public BigDecimal getQtdImpedida() {
        return qtdImpedida;
    }

    public void setQtdImpedida(BigDecimal qtdImpedida) {
        this.qtdImpedida = qtdImpedida;
    }

    public BigDecimal getQtdRejeitada() {
        return qtdRejeitada;
    }

    public void setQtdRejeitada(BigDecimal qtdRejeitada) {
        this.qtdRejeitada = qtdRejeitada;
    }

    public BigDecimal getQtdLibExcep() {
        return qtdLibExcep;
    }

    public void setQtdLibExcep(BigDecimal qtdLibExcep) {
        this.qtdLibExcep = qtdLibExcep;
    }

    public BigDecimal getQtdDispVenda() {
        return qtdDispVenda;
    }

    public void setQtdDispVenda(BigDecimal qtdDispVenda) {
        this.qtdDispVenda = qtdDispVenda;
    }

    public BigDecimal getQtdReservada() {
        return qtdReservada;
    }

    public void setQtdReservada(BigDecimal qtdReservada) {
        this.qtdReservada = qtdReservada;
    }

    public Date getDatUltInvent() {
        return datUltInvent;
    }

    public void setDatUltInvent(Date datUltInvent) {
        this.datUltInvent = datUltInvent;
    }

    public Date getDatUltEntrada() {
        return datUltEntrada;
    }

    public void setDatUltEntrada(Date datUltEntrada) {
        this.datUltEntrada = datUltEntrada;
    }

    public Date getDatUltSaida() {
        return datUltSaida;
    }

    public void setDatUltSaida(Date datUltSaida) {
        this.datUltSaida = datUltSaida;
    }

}
