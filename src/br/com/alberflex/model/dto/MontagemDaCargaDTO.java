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
public class MontagemDaCargaDTO {
    
  private String codEmpresa; 
  private String numPedido;
  private String codItem;    
  private String codGrade1; 
  private String codGrade2;
  private String codGrade3;
  private String codGrade4;
  private String codGrade5;
  private BigDecimal cubagem;
  private BigDecimal peso;
  private BigDecimal pre_unit;
  private BigDecimal valor;
  private String codCidade;
  private String denCidade;
  private String nomCliente;
  private String qtdItem;
  private String num_sequencia;

    public BigDecimal getPre_unit() {
        return pre_unit;
    }

    public void setPre_unit(BigDecimal pre_unit) {
        this.pre_unit = pre_unit;
    }

    public String getNum_sequencia() {
        return num_sequencia;
    }

    public void setNum_sequencia(String num_sequencia) {
        this.num_sequencia = num_sequencia;
    }
  
    public String getCodEmpresa() {
        return codEmpresa;
    }

    public void setCodEmpresa(String codEmpresa) {
        this.codEmpresa = codEmpresa;
    }

    public String getNumPedido() {
        return numPedido;
    }

    public void setNumPedido(String numPedido) {
        this.numPedido = numPedido;
    }

    public String getCodItem() {
        return codItem;
    }

    public void setCodItem(String codItem) {
        this.codItem = codItem;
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

    public BigDecimal getCubagem() {
        return cubagem;
    }

    public void setCubagem(BigDecimal cubagem) {
        this.cubagem = cubagem;
    }

    public BigDecimal getPeso() {
        return peso;
    }

    public void setPeso(BigDecimal peso) {
        this.peso = peso;
    }

    public String getCodCidade() {
        return codCidade;
    }

    public void setCodCidade(String codCidade) {
        this.codCidade = codCidade;
    }

    public String getDenCidade() {
        return denCidade;
    }

    public void setDenCidade(String denCidade) {
        this.denCidade = denCidade;
    }

    public String getNomCliente() {
        return nomCliente;
    }

    public void setNomCliente(String nomCliente) {
        this.nomCliente = nomCliente;
    }

    public BigDecimal getValor() {
        return valor;
    }

    public void setValor(BigDecimal valor) {
        this.valor = valor;
    }

    public String getQtdItem() {
        return qtdItem;
    }

    public void setQtdItem(String qtdItem) {
        this.qtdItem = qtdItem;
    } 

    
}
