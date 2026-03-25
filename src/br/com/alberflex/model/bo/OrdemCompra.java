/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package br.com.alberflex.model.bo;

import br.com.alberflex.model.dao.OrdemSupDAO;
import br.com.alberflex.model.dto.OrdemSup;
import java.math.RoundingMode;

/**
 * Gerenciamento de Ordens de Compra
 * @author Israel Murat Corrêa
 * @since 18/03/2019
 * @update 09/10/2019 | 23/10/2019
 * @version 2.1
 */
public class OrdemCompra {
    
    protected OrdemSup ordemSup = new OrdemSup();
    protected OrdemSupDAO daoOrdemSup = new OrdemSupDAO();
    protected int numOrdemCompra;
    
    // Constantes de casas decimais
    protected final int CD_VALOR = 4;
    protected final int CD_QTD = 3;
    
    /**
     * @param tipo 0 = Aplica o fator da OC | 1 = Converte para o valor original sem fator. 
     * @return  Objeto com valor nulo caso não tenha efetuado a conversao, ou com os valores convertidos.
     */
    public OrdemSup aplicarFatorConversao(int tipo) {
        
        OrdemSup ordSupConvert = null;
        
        if (ordemSup.getItemFornec().getCodUnidMedForn() != null) {
            if (!ordemSup.getItemFornec().getCodUnidMedForn().equals(ordemSup.getItem().getCodUnidMed())) {
        
                if (tipo == 0) {
                    ordSupConvert = new OrdemSup();
                    ordSupConvert.setQtdSolic(ordemSup.getQtdSolic().divide(ordemSup.getFatConverUnid(), CD_QTD, RoundingMode.HALF_EVEN));
                    ordSupConvert.setPreUnitOc(ordemSup.getPreUnitOc().multiply(ordemSup.getFatConverUnid())
                            .setScale(CD_VALOR, RoundingMode.HALF_EVEN));
                } else {
                    ordSupConvert = new OrdemSup();
                    ordSupConvert.setQtdSolic(ordemSup.getQtdSolic()
                            .multiply(ordemSup.getFatConverUnid()).setScale(CD_QTD, RoundingMode.HALF_EVEN));
                    ordSupConvert.setPreUnitOc(ordemSup.getPreUnitOc()
                            .divide(ordemSup.getFatConverUnid(), CD_VALOR, RoundingMode.HALF_EVEN));
                }
            
            }
        
        }
        
        return ordSupConvert;
        
    }
    
    public int getNumOrdemCompra() {
        return numOrdemCompra;
    }

    public void setNumOrdemCompra(int numOrdemCompra) {
        this.numOrdemCompra = numOrdemCompra;
    }

    public OrdemSup getOrdemSup() {
        return ordemSup;
    }

    public void setOrdemSup(OrdemSup ordemSup) {
        this.ordemSup = ordemSup;
    }

    public OrdemSupDAO getDaoOrdemSup() {
        return daoOrdemSup;
    }

}
