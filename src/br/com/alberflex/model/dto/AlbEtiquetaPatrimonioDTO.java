package br.com.alberflex.model.dto;

public class AlbEtiquetaPatrimonioDTO {

    private String num_pedido;
    private String num_sequencia;
    private String cod_item;
    private String den_item;
    private String qtd_pecas_solic;

    public String getNum_pedido() {
        return num_pedido;
    }

    public void setNum_pedido(String num_pedido) {
        this.num_pedido = num_pedido;
    }

    public String getNum_sequencia() {
        return num_sequencia;
    }

    public void setNum_sequencia(String num_sequencia) {
        this.num_sequencia = num_sequencia;
    }

    public String getCod_item() {
        return cod_item;
    }

    public void setCod_item(String cod_item) {
        this.cod_item = cod_item;
    }

    public String getDen_item() {
        return den_item;
    }

    public void setDen_item(String den_item) {
        this.den_item = den_item;
    }

    public String getQtd_pecas_solic() {
        return qtd_pecas_solic;
    }

    public void setQtd_pecas_solic(String qtd_pecas_solic) {
        this.qtd_pecas_solic = qtd_pecas_solic;
    }
    
    

}
