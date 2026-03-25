/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package br.com.alberflex.model.dto;

import java.math.BigDecimal;

/**
 * @author Israel Murat Corrêa
 * @since 27/03/2019
 * @version 1.0
 */
public class PedidoComis extends Pedido {
    
    private BigDecimal pctComissao2;
    private int codRepres3;
    private BigDecimal pctComissao3;

    public BigDecimal getPctComissao2() {
        return pctComissao2;
    }

    public void setPctComissao2(BigDecimal pctComissao2) {
        this.pctComissao2 = pctComissao2;
    }

    public int getCodRepres3() {
        return codRepres3;
    }

    public void setCodRepres3(int codRepres3) {
        this.codRepres3 = codRepres3;
    }

    public BigDecimal getPctComissao3() {
        return pctComissao3;
    }

    public void setPctComissao3(BigDecimal pctComissao3) {
        this.pctComissao3 = pctComissao3;
    }
    
}
