package br.com.alberflex.model.dto;

/**
 * @author Israel Murat Corrêa
 * @since  30/10/2020
 * Referência à tabela LOGIX.CIDADES
 */
public class Cidade {
    
    private String codCidade;
    private String denCidade;
    private String codUniFeder;

    public Cidade(String codCidade) {
        this.codCidade = codCidade;
    }

    public String getCodCidade() {
        return codCidade;
    }

    public void setCodCidade(String codCidade) {
        this.codCidade = codCidade;
    }

    public String getDenCidade() {
        return denCidade;
    }

    public void setDenCidade(String denCidade) {
        this.denCidade = denCidade;
    }

    public String getCodUniFeder() {
        return codUniFeder;
    }

    public void setCodUniFeder(String codUniFeder) {
        this.codUniFeder = codUniFeder;
    }
    
}