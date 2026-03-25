/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package br.com.alberflex.model.dto;

import java.math.BigDecimal;
import java.util.Date;

/**
 *
 * @author azullo
 */
public class PedidoCompraParametro {
    private String codEmpresa;
    private int pedidoCompra;
    private String parametro;
    private String descParametro;
    private String parInd;
    private String parTexto;
    private int parVal;
    private BigDecimal parNum;
    private Date parData;

    public String getCodEmpresa() {
        return codEmpresa;
    }

    public void setCodEmpresa(String codEmpresa) {
        this.codEmpresa = codEmpresa;
    }

    public int getPedidoCompra() {
        return pedidoCompra;
    }

    public void setPedidoCompra(int pedidoCompra) {
        this.pedidoCompra = pedidoCompra;
    }

    public String getParametro() {
        return parametro;
    }

    public void setParametro(String parametro) {
        this.parametro = parametro;
    }

    public String getDescParametro() {
        return descParametro;
    }

    public void setDescParametro(String descParametro) {
        this.descParametro = descParametro;
    }

    public String getParInd() {
        return parInd;
    }

    public void setParInd(String parInd) {
        this.parInd = parInd;
    }

    public String getParTexto() {
        return parTexto;
    }

    public void setParTexto(String parTexto) {
        this.parTexto = parTexto;
    }

    public int getParVal() {
        return parVal;
    }

    public void setParVal(int parVal) {
        this.parVal = parVal;
    }

    public BigDecimal getParNum() {
        return parNum;
    }

    public void setParNum(BigDecimal parNum) {
        this.parNum = parNum;
    }

    public Date getParData() {
        return parData;
    }

    public void setParData(Date parData) {
        this.parData = parData;
    }
    
    
}
