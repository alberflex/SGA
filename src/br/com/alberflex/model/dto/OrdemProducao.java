package br.com.alberflex.model.dto;

import java.math.BigDecimal;
import java.util.Date;

/**
 * Referência à tabela LOGIX.ORDENS
 * @author Israel Murat Corrêa
 * @since 03/11/2020
 */
public class OrdemProducao {
    
    protected Empresa empresa;
    protected long numOrdem;
    protected Necessidade necessidade;
    protected int numVersao;
    protected Item item;
    protected Item itemPai;
    protected Date dataInicial;
    protected Date dataEntrega;
    protected Date dataAbertura;
    protected Date dataLiberacao;
    protected BigDecimal qtdPlanej;
    protected BigDecimal qtdBoas;
    protected BigDecimal qtdRefug;
    protected BigDecimal qtdSucata;
    protected Local localProducao;
    protected Local localEstoque;
    protected String numDocum;
    protected String iesSitua;

    public Empresa getEmpresa() {
        return empresa;
    }

    public void setEmpresa(Empresa empresa) {
        this.empresa = empresa;
    }

    public long getNumOrdem() {
        return numOrdem;
    }

    public void setNumOrdem(long numOrdem) {
        this.numOrdem = numOrdem;
    }

    public Necessidade getNecessidade() {
        return necessidade;
    }

    public void setNecessidade(Necessidade necessidade) {
        this.necessidade = necessidade;
    }

    public int getNumVersao() {
        return numVersao;
    }

    public void setNumVersao(int numVersao) {
        this.numVersao = numVersao;
    }

    public Item getItem() {
        return item;
    }

    public void setItem(Item item) {
        this.item = item;
    }

    public Item getItemPai() {
        return itemPai;
    }

    public void setItemPai(Item itemPai) {
        this.itemPai = itemPai;
    }

    public Date getDataInicial() {
        return dataInicial;
    }

    public void setDataInicial(Date dataInicial) {
        this.dataInicial = dataInicial;
    }

    public Date getDataEntrega() {
        return dataEntrega;
    }

    public void setDataEntrega(Date dataEntrega) {
        this.dataEntrega = dataEntrega;
    }

    public Date getDataAbertura() {
        return dataAbertura;
    }

    public void setDataAbertura(Date dataAbertura) {
        this.dataAbertura = dataAbertura;
    }

    public Date getDataLiberacao() {
        return dataLiberacao;
    }

    public void setDataLiberacao(Date dataLiberacao) {
        this.dataLiberacao = dataLiberacao;
    }

    public BigDecimal getQtdPlanej() {
        return qtdPlanej;
    }

    public void setQtdPlanej(BigDecimal qtdPlanej) {
        this.qtdPlanej = qtdPlanej;
    }

    public BigDecimal getQtdBoas() {
        return qtdBoas;
    }

    public void setQtdBoas(BigDecimal qtdBoas) {
        this.qtdBoas = qtdBoas;
    }

    public BigDecimal getQtdRefug() {
        return qtdRefug;
    }

    public void setQtdRefug(BigDecimal qtdRefug) {
        this.qtdRefug = qtdRefug;
    }

    public BigDecimal getQtdSucata() {
        return qtdSucata;
    }

    public void setQtdSucata(BigDecimal qtdSucata) {
        this.qtdSucata = qtdSucata;
    }

    public Local getLocalProducao() {
        return localProducao;
    }

    public void setLocalProducao(Local localProducao) {
        this.localProducao = localProducao;
    }

    public Local getLocalEstoque() {
        return localEstoque;
    }

    public void setLocalEstoque(Local localEstoque) {
        this.localEstoque = localEstoque;
    }

    public String getNumDocum() {
        return numDocum;
    }

    public void setNumDocum(String numDocum) {
        this.numDocum = numDocum;
    }

    public String getIesSitua() {
        return iesSitua;
    }

    public void setIesSitua(String iesSitua) {
        this.iesSitua = iesSitua;
    }
    
}