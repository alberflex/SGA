/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.alberflex.model.dto;

/**
 *
 * @author ppereira
 */
public class AlbRelacaoPedidosFaturamentoProducaoDTO {
    
    protected String pedido_pro;
    protected String pedido_fat;
    protected String cliente;
    
    protected String pedido;
    protected String seq;
    protected String cod_item;
    protected String pre_unit;
    protected String qtd_solic;
    protected String qtd_atend;
    protected String qtd_cancel;

    public String getCliente() {
        return cliente;
    }

    public void setCliente(String cliente) {
        this.cliente = cliente;
    }

    public String getPedido() {
        return pedido;
    }

    public void setPedido(String pedido) {
        this.pedido = pedido;
    }

    public String getSeq() {
        return seq;
    }

    public void setSeq(String seq) {
        this.seq = seq;
    }

    public String getCod_item() {
        return cod_item;
    }

    public void setCod_item(String cod_item) {
        this.cod_item = cod_item;
    }

    public String getPre_unit() {
        return pre_unit;
    }

    public void setPre_unit(String pre_unit) {
        this.pre_unit = pre_unit;
    }

    public String getQtd_solic() {
        return qtd_solic;
    }

    public void setQtd_solic(String qtd_solic) {
        this.qtd_solic = qtd_solic;
    }

    public String getQtd_atend() {
        return qtd_atend;
    }

    public void setQtd_atend(String qtd_atend) {
        this.qtd_atend = qtd_atend;
    }

    public String getQtd_cancel() {
        return qtd_cancel;
    }

    public void setQtd_cancel(String qtd_cancel) {
        this.qtd_cancel = qtd_cancel;
    }

    
    
    public String getPedido_pro() {
        return pedido_pro;
    }

    public void setPedido_pro(String pedido_pro) {
        this.pedido_pro = pedido_pro;
    }

    public String getPedido_fat() {
        return pedido_fat;
    }

    public void setPedido_fat(String pedido_fat) {
        this.pedido_fat = pedido_fat;
    }
    
    
    
}
