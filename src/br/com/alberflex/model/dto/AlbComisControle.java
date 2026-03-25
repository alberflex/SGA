/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package br.com.alberflex.model.dto;

import java.math.BigDecimal;
import java.util.Date;

/**
 * @author Israel Murat Corrêa
 * @since 27/03/2019
 * @version 1.1
 * @update 18/01/2020 - icorrea - correção de campos
 */
public class AlbComisControle extends Pedido {
    
    private String codUsuario;
    private Date dataCalculo;
    private int numVersao;
    private String versaoAtual;
    private BigDecimal vrTabMercadoria;
    private BigDecimal vrTabCndPgto;
    private BigDecimal vrTabDescIcms;
    private BigDecimal vrTabFrete;
    private BigDecimal vrPedVenda;
    private BigDecimal vrPedIpi;
    private BigDecimal over;
    private BigDecimal indice;
    private BigDecimal freteSp;
    private BigDecimal freteFora;
    private BigDecimal comissao;
    private String situacao;
    private String aprovado;
    private Date reversaoFinancData;
    private String reversaoFinancUser;
    private Date reversaoComercData;
    private String reversaoComercUser;
    private BigDecimal comissaoRepres1;
    private BigDecimal comissaoRepres2;
    private int codRepres3;
    private BigDecimal comissaoRepres3;
    private String aprovaFinanc;
    private String usuAprovaFinanc;
    private Date dataAprovaFinanc;
    private String aprovaExped;
    private String usuAprovaExped;
    private Date dataAprovaExped;
    private String reversaoComercMotivo;
    private String reversaoFinancMotivo;

    public String getCodUsuario() {
        return codUsuario;
    }

    public void setCodUsuario(String codUsuario) {
        this.codUsuario = codUsuario;
    }

    public Date getDataCalculo() {
        return dataCalculo;
    }

    public void setDataCalculo(Date dataCalculo) {
        this.dataCalculo = dataCalculo;
    }

    @Override
    public int getNumVersao() {
        return numVersao;
    }

    @Override
    public void setNumVersao(int numVersao) {
        this.numVersao = numVersao;
    }

    public String getVersaoAtual() {
        return versaoAtual;
    }

    public void setVersaoAtual(String versaoAtual) {
        this.versaoAtual = versaoAtual;
    }

    public BigDecimal getVrTabMercadoria() {
        return vrTabMercadoria;
    }

    public void setVrTabMercadoria(BigDecimal vrTabMercadoria) {
        this.vrTabMercadoria = vrTabMercadoria;
    }

    public BigDecimal getVrTabCndPgto() {
        return vrTabCndPgto;
    }

    public void setVrTabCndPgto(BigDecimal vrTabCndPgto) {
        this.vrTabCndPgto = vrTabCndPgto;
    }

    public BigDecimal getVrTabDescIcms() {
        return vrTabDescIcms;
    }

    public void setVrTabDescIcms(BigDecimal vrTabDescIcms) {
        this.vrTabDescIcms = vrTabDescIcms;
    }

    public BigDecimal getVrTabFrete() {
        return vrTabFrete;
    }

    public void setVrTabFrete(BigDecimal vrTabFrete) {
        this.vrTabFrete = vrTabFrete;
    }

    public BigDecimal getVrPedVenda() {
        return vrPedVenda;
    }

    public void setVrPedVenda(BigDecimal vrPedVenda) {
        this.vrPedVenda = vrPedVenda;
    }

    public BigDecimal getVrPedIpi() {
        return vrPedIpi;
    }

    public void setVrPedIpi(BigDecimal vrPedIpi) {
        this.vrPedIpi = vrPedIpi;
    }

    public BigDecimal getOver() {
        return over;
    }

    public void setOver(BigDecimal over) {
        this.over = over;
    }

    public BigDecimal getIndice() {
        return indice;
    }

    public void setIndice(BigDecimal indice) {
        this.indice = indice;
    }

    public BigDecimal getFreteSp() {
        return freteSp;
    }

    public void setFreteSp(BigDecimal freteSp) {
        this.freteSp = freteSp;
    }

    public BigDecimal getFreteFora() {
        return freteFora;
    }

    public void setFreteFora(BigDecimal freteFora) {
        this.freteFora = freteFora;
    }

    public BigDecimal getComissao() {
        return comissao;
    }

    public void setComissao(BigDecimal comissao) {
        this.comissao = comissao;
    }

    public String getSituacao() {
        return situacao;
    }

    public void setSituacao(String situacao) {
        this.situacao = situacao;
    }

    public String getAprovado() {
        return aprovado;
    }

    public void setAprovado(String aprovado) {
        this.aprovado = aprovado;
    }

    public Date getReversaoFinancData() {
        return reversaoFinancData;
    }

    public void setReversaoFinancData(Date reversaoFinancData) {
        this.reversaoFinancData = reversaoFinancData;
    }

    public String getReversaoFinancUser() {
        return reversaoFinancUser;
    }

    public void setReversaoFinancUser(String reversaoFinancUser) {
        this.reversaoFinancUser = reversaoFinancUser;
    }

    public Date getReversaoComercData() {
        return reversaoComercData;
    }

    public void setReversaoComercData(Date reversaoComercData) {
        this.reversaoComercData = reversaoComercData;
    }

    public String getReversaoComercUser() {
        return reversaoComercUser;
    }

    public void setReversaoComercUser(String reversaoComercUser) {
        this.reversaoComercUser = reversaoComercUser;
    }

    public BigDecimal getComissaoRepres1() {
        return comissaoRepres1;
    }

    public void setComissaoRepres1(BigDecimal comissaoRepres1) {
        this.comissaoRepres1 = comissaoRepres1;
    }

    public BigDecimal getComissaoRepres2() {
        return comissaoRepres2;
    }

    public void setComissaoRepres2(BigDecimal comissaoRepres2) {
        this.comissaoRepres2 = comissaoRepres2;
    }

    public int getCodRepres3() {
        return codRepres3;
    }

    public void setCodRepres3(int codRepres3) {
        this.codRepres3 = codRepres3;
    }

    public BigDecimal getComissaoRepres3() {
        return comissaoRepres3;
    }

    public void setComissaoRepres3(BigDecimal comissaoRepres3) {
        this.comissaoRepres3 = comissaoRepres3;
    }

    public String getAprovaFinanc() {
        return aprovaFinanc;
    }

    public void setAprovaFinanc(String aprovaFinanc) {
        this.aprovaFinanc = aprovaFinanc;
    }

    public String getUsuAprovaFinanc() {
        return usuAprovaFinanc;
    }

    public void setUsuAprovaFinanc(String usuAprovaFinanc) {
        this.usuAprovaFinanc = usuAprovaFinanc;
    }

    public Date getDataAprovaFinanc() {
        return dataAprovaFinanc;
    }

    public void setDataAprovaFinanc(Date dataAprovaFinanc) {
        this.dataAprovaFinanc = dataAprovaFinanc;
    }

    public String getAprovaExped() {
        return aprovaExped;
    }

    public void setAprovaExped(String aprovaExped) {
        this.aprovaExped = aprovaExped;
    }

    public String getUsuAprovaExped() {
        return usuAprovaExped;
    }

    public void setUsuAprovaExped(String usuAprovaExped) {
        this.usuAprovaExped = usuAprovaExped;
    }

    public Date getDataAprovaExped() {
        return dataAprovaExped;
    }

    public void setDataAprovaExped(Date dataAprovaExped) {
        this.dataAprovaExped = dataAprovaExped;
    }

    public String getReversaoComercMotivo() {
        return reversaoComercMotivo;
    }

    public void setReversaoComercMotivo(String reversaoComercMotivo) {
        this.reversaoComercMotivo = reversaoComercMotivo;
    }

    public String getReversaoFinancMotivo() {
        return reversaoFinancMotivo;
    }

    public void setReversaoFinancMotivo(String reversaoFinancMotivo) {
        this.reversaoFinancMotivo = reversaoFinancMotivo;
    }
    
}
