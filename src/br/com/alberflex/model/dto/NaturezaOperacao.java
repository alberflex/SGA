package br.com.alberflex.model.dto;

/**
 * @author Israel Murat Corrêa
 * @since  27/10/2020
 * Referência à tabela LOGIX.NAT_OPERACAO
 */
public class NaturezaOperacao {
    
    protected long codNatOper;
    protected String denNatOper;

    public NaturezaOperacao() {
    }
    
    public NaturezaOperacao(long codNatOper) {
        this.codNatOper = codNatOper;
    }

    public long getCodNatOper() {
        return codNatOper;
    }

    public void setCodNatOper(long codNatOper) {
        this.codNatOper = codNatOper;
    }

    public String getDenNatOper() {
        return denNatOper;
    }

    public void setDenNatOper(String denNatOper) {
        this.denNatOper = denNatOper;
    }
    
}