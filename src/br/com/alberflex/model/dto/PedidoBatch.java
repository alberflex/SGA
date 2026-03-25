package br.com.alberflex.model.dto;

import java.util.Date;

/**
 * @author Israel Murat Corrêa
 * @since  27/10/2020
 * Referencia a tabela LOGIX.PEDIDO_DIG_MEST
 */
public class PedidoBatch extends Pedido {
    
    private Date dataDigitacao;

    public Date getDataDigitacao() {
        return dataDigitacao;
    }

    public void setDataDigitacao(Date dataDigitacao) {
        this.dataDigitacao = dataDigitacao;
    }
    
}