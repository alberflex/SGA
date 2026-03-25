package br.com.alberflex.model.dto;

import java.util.Date;
import java.util.List;
import java.util.Objects;

/**
 * @author Israel Murat Corrêa
 * @since  05/10/2020
 * Referência à tabela FVLECOM.LEC_PED_DIG_MEST
 */
public class Orcamento {
    
    protected Empresa empresa;
    protected int numOrcamento;
    protected Cliente cliente;
    protected Date dataEmisRepres;
    protected NaturezaOperacao naturezaOperacao;
    protected String iesFinalidade;
    protected int iesFrete;
    protected int numListPreco;
    protected CondPgto condPgto;
    protected String ideStatus;
    protected Date dataDigitacao;
    protected Representante representante;
    protected Representante represAdicional; 
    protected List<Ambiente> ambientes;
    protected List<Agrupamento> agrupamentos;
    protected List<OrcamentoItem> itensAvulso;
    
    // enum
    public enum TiposStatus {
        ABERTO("A"), PEDIDO("P"), CANCELADO("C");
        private final String abreviacao;

        private TiposStatus(String abreviacao) {
            this.abreviacao = abreviacao;
        }

        public String getAbreviacao() {
            return abreviacao;
        }
        
    }

    public Orcamento() {
    }

    public Orcamento(Empresa empresa, int numOrcamento) {
        this.empresa = empresa;
        this.numOrcamento = numOrcamento;
    }

    public Empresa getEmpresa() {
        return empresa;
    }

    public void setEmpresa(Empresa empresa) {
        this.empresa = empresa;
    }

    public int getNumOrcamento() {
        return numOrcamento;
    }

    public void setNumOrcamento(int numOrcamento) {
        this.numOrcamento = numOrcamento;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public Date getDataEmisRepres() {
        return dataEmisRepres;
    }

    public void setDataEmisRepres(Date dataEmisRepres) {
        this.dataEmisRepres = dataEmisRepres;
    }

    public NaturezaOperacao getNaturezaOperacao() {
        return naturezaOperacao;
    }

    public void setNaturezaOperacao(NaturezaOperacao naturezaOperacao) {
        this.naturezaOperacao = naturezaOperacao;
    }

    public String getIesFinalidade() {
        return iesFinalidade;
    }

    public void setIesFinalidade(String iesFinalidade) {
        this.iesFinalidade = iesFinalidade;
    }

    public int getIesFrete() {
        return iesFrete;
    }

    public void setIesFrete(int iesFrete) {
        this.iesFrete = iesFrete;
    }

    public int getNumListPreco() {
        return numListPreco;
    }

    public void setNumListPreco(int numListPreco) {
        this.numListPreco = numListPreco;
    }

    public CondPgto getCondPgto() {
        return condPgto;
    }

    public void setCondPgto(CondPgto condPgto) {
        this.condPgto = condPgto;
    }

    public String getIdeStatus() {
        return ideStatus;
    }

    public void setIdeStatus(String ideStatus) {
        this.ideStatus = ideStatus;
    }

    public Date getDataDigitacao() {
        return dataDigitacao;
    }

    public void setDataDigitacao(Date dataDigitacao) {
        this.dataDigitacao = dataDigitacao;
    }

    public Representante getRepresentante() {
        return representante;
    }

    public void setRepresentante(Representante representante) {
        this.representante = representante;
    }

    public Representante getRepresAdicional() {
        return represAdicional;
    }

    public void setRepresAdicional(Representante represAdicional) {
        this.represAdicional = represAdicional;
    }

    public List<Ambiente> getAmbientes() {
        return ambientes;
    }

    public void setAmbientes(List<Ambiente> ambientes) {
        this.ambientes = ambientes;
    }

    public List<Agrupamento> getAgrupamentos() {
        return agrupamentos;
    }

    public void setAgrupamentos(List<Agrupamento> agrupamentos) {
        this.agrupamentos = agrupamentos;
    }

    public List<OrcamentoItem> getItensAvulso() {
        return itensAvulso;
    }

    public void setItensAvulso(List<OrcamentoItem> itensAvulso) {
        this.itensAvulso = itensAvulso;
    }

    @Override
    public int hashCode() {
        int hash = 5;
        hash = 89 * hash + Objects.hashCode(this.empresa);
        hash = 89 * hash + this.numOrcamento;
        return hash;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        final Orcamento other = (Orcamento) obj;
        if (this.numOrcamento != other.numOrcamento) {
            return false;
        }
        if (!Objects.equals(this.empresa, other.empresa)) {
            return false;
        }
        return true;
    }
    
}