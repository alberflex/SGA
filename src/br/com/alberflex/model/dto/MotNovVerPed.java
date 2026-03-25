package br.com.alberflex.model.dto;

public class MotNovVerPed {

    private String codEmpresa;
    private int numPedido;
    private int numVersao;
    private String codMotivo;
    private String denMotivo;

    public String getDenMotivo() {
        return denMotivo;
    }

    public void setDenMotivo(String denMotivo) {
        this.denMotivo = denMotivo;
    }
    
    public String getCodEmpresa() {
        return codEmpresa;
    }

    public void setCodEmpresa(String codEmpresa) {
        this.codEmpresa = codEmpresa;
    }

    public int getNumPedido() {
        return numPedido;
    }

    public void setNumPedido(int numPedido) {
        this.numPedido = numPedido;
    }

    public int getNumVersao() {
        return numVersao;
    }

    public void setNumVersao(int numVersao) {
        this.numVersao = numVersao;
    }

    public String getCodMotivo() {
        return codMotivo;
    }

    public void setCodMotivo(String codMotivo) {
        this.codMotivo = codMotivo;
    }
    
    
    
}
