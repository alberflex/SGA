/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package br.com.alberflex.model.bo;

import br.com.alberflex.model.dao.ConfigFiscalDAO;
import br.com.alberflex.model.dao.ItemDAO;
import java.math.BigDecimal;
import java.math.RoundingMode;

/**
 * Gerenciamento de Config. Fiscal
 * @author Israel Murat Corrêa
 * @since 05/04/2019
 * @version 1.0
 */
public class ConfiguracaoFiscal {
    
    protected String tipoTributo;
    protected String unidFederativa;
    protected int codNatOperacao;
    protected int Finalidade;
    protected boolean incideTributo = false;
    protected int numPedido;
    
    public void incideTributo(){
        
        String Incide = new ConfigFiscalDAO().AlbBuscaConfigFiscal(this.unidFederativa, this.codNatOperacao, 
                this.Finalidade, this.tipoTributo, this.numPedido);
        
        // Regras tributos.
        if (this.tipoTributo.equals("IPI")) {
            if (Incide.equals("1")) {
                this.incideTributo = true;
            }
        }
        
    }
    
    public BigDecimal calcularTributoItem(BigDecimal valItem, String codItem){
        
        if (this.incideTributo) {
            
            if (this.tipoTributo.equals("IPI")) {
            
                BigDecimal pctIPI = BigDecimal.ZERO;
                BigDecimal indiceIPI = BigDecimal.ZERO;

                pctIPI = this.getIpiItem(codItem);
                if (pctIPI.compareTo(BigDecimal.ZERO) > 0) {
                    indiceIPI = BigDecimal.ONE.add(pctIPI.divide(new BigDecimal("100"), 3, RoundingMode.HALF_EVEN));
                    if (indiceIPI.compareTo(BigDecimal.ZERO) > 0) {
                      //  valItem = valItem.multiply(indiceIPI);
                    }
                }
            
            }
            
        }
        
        return valItem;
        
    }
    
    public BigDecimal getIpiItem(String codItem){
        
        BigDecimal pctIPI = new ItemDAO().getIpiItem(codItem);
        return pctIPI;
        
    }

    public String getTipoTributo() {
        return tipoTributo;
    }

    public void setTipoTributo(String tipoTributo) {
        this.tipoTributo = tipoTributo;
    }

    public String getUnidFederativa() {
        return unidFederativa;
    }

    public void setUnidFederativa(String unidFederativa) {
        this.unidFederativa = unidFederativa;
    }

    public int getCodNatOperacao() {
        return codNatOperacao;
    }

    public void setCodNatOperacao(int codNatOperacao) {
        this.codNatOperacao = codNatOperacao;
    }

    public int getFinalidade() {
        return Finalidade;
    }

    public void setFinalidade(int Finalidade) {
        this.Finalidade = Finalidade;
    }

    public boolean isIncideTributo() {
        return incideTributo;
    }

    public void setIncideTributo(boolean incideTributo) {
        this.incideTributo = incideTributo;
    }

    public int getNumPedido() {
        return numPedido;
    }

    public void setNumPedido(int numPedido) {
        this.numPedido = numPedido;
    }
    
}
