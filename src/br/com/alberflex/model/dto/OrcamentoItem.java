package br.com.alberflex.model.dto;

import java.math.BigDecimal;
import java.util.Objects;

/**
 * @author Israel Murat Corrêa
 * @since  05/10/2020
 * Referência aos itens do orçamento, tabelas: FVLECOM.LEC_PED_DIG_ITEM e FVLECOM.LEC_PED_DIG_GRADE
 */
public class OrcamentoItem implements Comparable<OrcamentoItem> {
    
    protected Empresa empresa;
    protected Orcamento orcamento;
    protected int numSequencia;
    protected ItemProduto item;
    protected BigDecimal qtdItem;
    protected BigDecimal precoUnit;
    protected Ambiente ambiente;
    protected Agrupamento agrupamento;

    public OrcamentoItem() {
    }

    public OrcamentoItem(Empresa empresa, Orcamento orcamento, int numSequencia) {
        this.empresa = empresa;
        this.orcamento = orcamento;
        this.numSequencia = numSequencia;
    }
    
    @Override
    public int compareTo(OrcamentoItem o) {
        String amb1 = (this.ambiente == null ? "" : this.ambiente.getNomeAmbiente());
        String amb2 = (o.getAmbiente() == null ? "" : o.getAmbiente().getNomeAmbiente());
        String agrup1 = (this.agrupamento == null ? "" : this.agrupamento.getDescricaoAgrup());
        String agrup2 = (o.getAgrupamento() == null ? "" : o.getAgrupamento().getDescricaoAgrup());
        return (amb1.compareTo(amb2) + agrup1.compareTo(agrup2)); 
    }

    public Empresa getEmpresa() {
        return empresa;
    }

    public void setEmpresa(Empresa empresa) {
        this.empresa = empresa;
    }

    public Orcamento getOrcamento() {
        return orcamento;
    }

    public void setOrcamento(Orcamento orcamento) {
        this.orcamento = orcamento;
    }

    public int getNumSequencia() {
        return numSequencia;
    }

    public void setNumSequencia(int numSequencia) {
        this.numSequencia = numSequencia;
    }

    public ItemProduto getItem() {
        return item;
    }

    public void setItem(ItemProduto item) {
        this.item = item;
    }

    public BigDecimal getQtdItem() {
        return qtdItem;
    }

    public void setQtdItem(BigDecimal qtdItem) {
        this.qtdItem = qtdItem;
    }

    public BigDecimal getPrecoUnit() {
        return precoUnit;
    }

    public void setPrecoUnit(BigDecimal precoUnit) {
        this.precoUnit = precoUnit;
    }

    public Ambiente getAmbiente() {
        return ambiente;
    }

    public void setAmbiente(Ambiente ambiente) {
        this.ambiente = ambiente;
    }

    public Agrupamento getAgrupamento() {
        return agrupamento;
    }

    public void setAgrupamento(Agrupamento agrupamento) {
        this.agrupamento = agrupamento;
    }

    @Override
    public int hashCode() {
        int hash = 5;
        hash = 71 * hash + Objects.hashCode(this.empresa);
        hash = 71 * hash + Objects.hashCode(this.orcamento);
        hash = 71 * hash + this.numSequencia;
        hash = 71 * hash + Objects.hashCode(this.item);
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
        final OrcamentoItem other = (OrcamentoItem) obj;
        if (this.numSequencia != other.numSequencia) {
            return false;
        }
        if (!Objects.equals(this.empresa, other.empresa)) {
            return false;
        }
        if (!Objects.equals(this.orcamento, other.orcamento)) {
            return false;
        }
        if (!Objects.equals(this.item, other.item)) {
            return false;
        }
        return true;
    }
    
}
