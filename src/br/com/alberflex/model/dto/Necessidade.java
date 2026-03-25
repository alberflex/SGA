package br.com.alberflex.model.dto;

import java.math.BigDecimal;
import java.util.Date;

/**
 * Referência à tabela LOGIX.NECESSIDADES
 * @author Israel Murat Corrêa
 * @since 03/11/2020
 */
public class Necessidade {
    
    protected Empresa empresa;
    protected long numNeces; 
    protected int numVersao; 
    protected Item item; 
    protected Item itemPai; 
    protected OrdemProducao ordem;
    protected Date dataNeces; 
    protected BigDecimal qtdNecessaria; 
    protected BigDecimal qtdSaida; 
    protected String numDocum; 
    protected String iesOrigem;
    protected String iesSitua; 
    protected long numNecesConsol;

    public Empresa getEmpresa() {
        return empresa;
    }

    public void setEmpresa(Empresa empresa) {
        this.empresa = empresa;
    }

    public long getNumNeces() {
        return numNeces;
    }

    public void setNumNeces(long numNeces) {
        this.numNeces = numNeces;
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

    public OrdemProducao getOrdem() {
        return ordem;
    }

    public void setOrdem(OrdemProducao ordem) {
        this.ordem = ordem;
    }

    public Date getDataNeces() {
        return dataNeces;
    }

    public void setDataNeces(Date dataNeces) {
        this.dataNeces = dataNeces;
    }

    public BigDecimal getQtdNecessaria() {
        return qtdNecessaria;
    }

    public void setQtdNecessaria(BigDecimal qtdNecessaria) {
        this.qtdNecessaria = qtdNecessaria;
    }

    public BigDecimal getQtdSaida() {
        return qtdSaida;
    }

    public void setQtdSaida(BigDecimal qtdSaida) {
        this.qtdSaida = qtdSaida;
    }

    public String getNumDocum() {
        return numDocum;
    }

    public void setNumDocum(String numDocum) {
        this.numDocum = numDocum;
    }

    public String getIesOrigem() {
        return iesOrigem;
    }

    public void setIesOrigem(String iesOrigem) {
        this.iesOrigem = iesOrigem;
    }

    public String getIesSitua() {
        return iesSitua;
    }

    public void setIesSitua(String iesSitua) {
        this.iesSitua = iesSitua;
    }

    public long getNumNecesConsol() {
        return numNecesConsol;
    }

    public void setNumNecesConsol(long numNecesConsol) {
        this.numNecesConsol = numNecesConsol;
    }
    
}