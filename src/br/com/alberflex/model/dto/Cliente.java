package br.com.alberflex.model.dto;

/**
 * @author Israel Murat Corrêa
 * @since  05/10/2020
 * Referência à tabela LOGIX.CLIENTES
 */
public class Cliente {
    
    protected String codCliente;
    protected String nomeCliente;
    protected String codClass;
    protected String endCliente;
    protected String denBairro;
    protected Cidade cidade;
    protected String codCep;
    protected String numCaixaPostal;
    protected String numTelefone;
    protected String numCgcCpf;
    protected String insEstadual;
    protected String iesSituacao;
    
    // Enum
    public enum SituacoesCliente {
        ATIVO("A"),
        PENDENTE("P"),
        SUSPENSO("S"),
        CANCELADO("C");
        private final String abrev;
        private SituacoesCliente(String abrev) {
            this.abrev = abrev;
        }
        public String getAbrev() {
            return abrev;
        }
    }

    public Cliente() {
    }

    public Cliente(String codCliente) {
        this.codCliente = codCliente;
    }

    public Cliente(String codCliente, String nomeCliente) {
        this.codCliente = codCliente;
        this.nomeCliente = nomeCliente;
    }

    public String getCodCliente() {
        return codCliente;
    }

    public void setCodCliente(String codCliente) {
        this.codCliente = codCliente;
    }

    public String getNomeCliente() {
        return nomeCliente;
    }

    public void setNomeCliente(String nomeCliente) {
        this.nomeCliente = nomeCliente;
    }

    public String getCodClass() {
        return codClass;
    }

    public void setCodClass(String codClass) {
        this.codClass = codClass;
    }

    public String getEndCliente() {
        return endCliente;
    }

    public void setEndCliente(String endCliente) {
        this.endCliente = endCliente;
    }

    public String getDenBairro() {
        return denBairro;
    }

    public void setDenBairro(String denBairro) {
        this.denBairro = denBairro;
    }

    public Cidade getCidade() {
        return cidade;
    }

    public void setCidade(Cidade cidade) {
        this.cidade = cidade;
    }

    public String getCodCep() {
        return codCep;
    }

    public void setCodCep(String codCep) {
        this.codCep = codCep;
    }

    public String getNumCaixaPostal() {
        return numCaixaPostal;
    }

    public void setNumCaixaPostal(String numCaixaPostal) {
        this.numCaixaPostal = numCaixaPostal;
    }

    public String getNumTelefone() {
        return numTelefone;
    }

    public void setNumTelefone(String numTelefone) {
        this.numTelefone = numTelefone;
    }

    public String getNumCgcCpf() {
        return numCgcCpf;
    }

    public void setNumCgcCpf(String numCgcCpf) {
        this.numCgcCpf = numCgcCpf;
    }

    public String getInsEstadual() {
        return insEstadual;
    }

    public void setInsEstadual(String insEstadual) {
        this.insEstadual = insEstadual;
    }

    public String getIesSituacao() {
        return iesSituacao;
    }

    public void setIesSituacao(String iesSituacao) {
        this.iesSituacao = iesSituacao;
    }
    
}
