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
public class ParametroFreteMinMaxDTO {
    
  private int id_min_max;
  private BigDecimal minima;      
  private BigDecimal maxima;       
  private BigDecimal valor;       


    public BigDecimal getMinima() {
        return minima;
    }

    public void setMinima(BigDecimal minima) {
        this.minima = minima;
    }

    public BigDecimal getMaxima() {
        return maxima;
    }

    public void setMaxima(BigDecimal maxima) {
        this.maxima = maxima;
    }

    public BigDecimal getValor() {
        return valor;
    }

    public void setValor(BigDecimal valor) {
        this.valor = valor;
    }

    public int getId_min_max() {
        return id_min_max;
    }

    public void setId_min_max(int id_min_max) {
        this.id_min_max = id_min_max;
    }

  
}
