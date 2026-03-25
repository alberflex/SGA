package br.com.alberflex.model.dto;

/**
 *
 * @author cmestre
 */
public class Rma {

    private String codEmpresa;
    private int numRma;
    private int codRepres;
    private String datEmissao;
    private int numNf;
    private int numPedido;
    private String nomContato;
    private String nomCliente;
    private String endCliente;
    private String codCidade;
    private String codCep;
    private String numTelefone;
    private int codTipRma;
    private String obsTipRma;
    private String iesSituacao;

    public String getCodCep() {
        return codCep;
    }

    public void setCodCep(String codCep) {
        this.codCep = codCep;
    }

    public String getCodCidade() {
        return codCidade;
    }

    public void setCodCidade(String codCidade) {
        this.codCidade = codCidade;
    }

    public String getCodEmpresa() {
        return codEmpresa;
    }

    public void setCodEmpresa(String codEmpresa) {
        this.codEmpresa = codEmpresa;
    }

    public int getCodRepres() {
        return codRepres;
    }

    public void setCodRepres(int codRepres) {
        this.codRepres = codRepres;
    }

    public int getCodTipRma() {
        return codTipRma;
    }

    public void setCodTipRma(int codTipRma) {
        this.codTipRma = codTipRma;
    }

    public String getDatEmissao() {
        return datEmissao;
    }

    public void setDatEmissao(String datEmissao) {
        this.datEmissao = datEmissao;
    }

    public String getEndCliente() {
        return endCliente;
    }

    public void setEndCliente(String endCliente) {
        this.endCliente = endCliente;
    }

    public String getIesSituacao() {
        return iesSituacao;
    }

    public void setIesSituacao(String iesSituacao) {
        this.iesSituacao = iesSituacao;
    }

    public String getNomCliente() {
        return nomCliente;
    }

    public void setNomCliente(String nomCliente) {
        this.nomCliente = nomCliente;
    }

    public String getNomContato() {
        return nomContato;
    }

    public void setNomContato(String nomContato) {
        this.nomContato = nomContato;
    }

    public int getNumNf() {
        return numNf;
    }

    public void setNumNf(int numNf) {
        this.numNf = numNf;
    }

    public int getNumPedido() {
        return numPedido;
    }

    public void setNumPedido(int numPedido) {
        this.numPedido = numPedido;
    }

    public int getNumRma() {
        return numRma;
    }

    public void setNumRma(int numRma) {
        this.numRma = numRma;
    }

    public String getNumTelefone() {
        return numTelefone;
    }

    public void setNumTelefone(String numTelefone) {
        this.numTelefone = numTelefone;
    }

    public String getObsTipRma() {
        return obsTipRma;
    }

    public void setObsTipRma(String obsTipRma) {
        this.obsTipRma = obsTipRma;
    }
  
}
