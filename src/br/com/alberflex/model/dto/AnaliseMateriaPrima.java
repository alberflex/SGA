package br.com.alberflex.model.dto;

import java.math.BigDecimal;

/**
 * Representa a entidada que analisa o estoque de matéria prima
 * @author Israel Murat Corrêa
 * @since 04/11/2020
 */
public class AnaliseMateriaPrima {
    
    protected Empresa empresa;
    protected Item materiaPrima;
    protected Estoque estoque;
    protected EstrutGrade estrutGrade;
    protected BigDecimal saldoEstoque;
    protected BigDecimal saldoNecessidade;
    protected BigDecimal qtdNecessaria;
    protected BigDecimal saldoTotal;
    protected Pedido pedido;
    protected Orcamento orcamento;

    public AnaliseMateriaPrima() {
    }

    public AnaliseMateriaPrima(Empresa empresa, Item materiaPrima) {
        this.empresa = empresa;
        this.materiaPrima = materiaPrima;
    }

    public AnaliseMateriaPrima(Empresa empresa, Item materiaPrima, Estoque estoque, EstrutGrade estrutGrade, 
            BigDecimal saldoEstoque, BigDecimal saldoNecessidade, BigDecimal qtdNecessaria, BigDecimal saldoTotal) {
        this.empresa = empresa;
        this.materiaPrima = materiaPrima;
        this.estoque = estoque;
        this.estrutGrade = estrutGrade;
        this.saldoEstoque = saldoEstoque;
        this.saldoNecessidade = saldoNecessidade;
        this.qtdNecessaria = qtdNecessaria;
        this.saldoTotal = saldoTotal;
    }
    
    public int getNumero() {
        if (pedido != null)
            return Integer.parseInt(pedido.getNumPedido());
        else if (orcamento != null)
            return orcamento.getNumOrcamento();
        else
            return 0;
    }
    
    public String getBaseDados() {
        if (pedido != null)
            return pedido.getTipoPedido();
        else if (orcamento != null)
            return "FV";
        else
            return "";
    }

    public Empresa getEmpresa() {
        return empresa;
    }

    public void setEmpresa(Empresa empresa) {
        this.empresa = empresa;
    }

    public Item getMateriaPrima() {
        return materiaPrima;
    }

    public void setMateriaPrima(Item materiaPrima) {
        this.materiaPrima = materiaPrima;
    }
    
    public Estoque getEstoque() {
        return estoque;
    }

    public void setEstoque(Estoque estoque) {
        this.estoque = estoque;
    }

    public EstrutGrade getEstrutGrade() {
        return estrutGrade;
    }

    public void setEstrutGrade(EstrutGrade estrutGrade) {
        this.estrutGrade = estrutGrade;
    }

    public BigDecimal getSaldoEstoque() {
        return saldoEstoque;
    }

    public void setSaldoEstoque(BigDecimal saldoEstoque) {
        this.saldoEstoque = saldoEstoque;
    }

    public BigDecimal getSaldoNecessidade() {
        return saldoNecessidade;
    }

    public void setSaldoNecessidade(BigDecimal saldoNecessidade) {
        this.saldoNecessidade = saldoNecessidade;
    }

    public BigDecimal getQtdNecessaria() {
        return qtdNecessaria;
    }

    public void setQtdNecessaria(BigDecimal qtdNecessaria) {
        this.qtdNecessaria = qtdNecessaria;
    }

    public BigDecimal getSaldoTotal() {
        return saldoTotal;
    }

    public void setSaldoTotal(BigDecimal saldoTotal) {
        this.saldoTotal = saldoTotal;
    }

    public Pedido getPedido() {
        return pedido;
    }

    public void setPedido(Pedido pedido) {
        this.pedido = pedido;
    }

    public Orcamento getOrcamento() {
        return orcamento;
    }

    public void setOrcamento(Orcamento orcamento) {
        this.orcamento = orcamento;
    }
    
}