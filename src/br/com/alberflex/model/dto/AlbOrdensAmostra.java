package br.com.alberflex.model.dto;

public class AlbOrdensAmostra {

    private String codEmpresa;
    private String numOrdem;
    private String codItem;
    private String codItemPai;
    private String datEntrega;
    private String qtdPlanej;
    private String numPedido;
    private String cod_familia;
    private String den_familia;

    public String getCod_familia() {
        return cod_familia;
    }

    public void setCod_familia(String cod_familia) {
        this.cod_familia = cod_familia;
    }

    public String getDen_familia() {
        return den_familia;
    }

    public void setDen_familia(String den_familia) {
        this.den_familia = den_familia;
    }

    public String getCodEmpresa() {
        return codEmpresa;
    }

    public void setCodEmpresa(String codEmpresa) {
        this.codEmpresa = codEmpresa;
    }

    public String getCodItem() {
        return codItem;
    }

    public void setCodItem(String codItem) {
        this.codItem = codItem;
    }

    public String getCodItemPai() {
        return codItemPai;
    }

    public void setCodItemPai(String codItemPai) {
        this.codItemPai = codItemPai;
    }

    public String getDatEntrega() {
        return datEntrega;
    }

    public void setDatEntrega(String datEntrega) {
        this.datEntrega = datEntrega;
    }

    public String getNumOrdem() {
        return numOrdem;
    }

    public void setNumOrdem(String numOrdem) {
        this.numOrdem = numOrdem;
    }

    public String getNumPedido() {
        return numPedido;
    }

    public void setNumPedido(String numPedido) {
        this.numPedido = numPedido;
    }

    public String getQtdPlanej() {
        return qtdPlanej;
    }

    public void setQtdPlanej(String qtdPlanej) {
        this.qtdPlanej = qtdPlanej;
    }

}
