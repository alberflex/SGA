/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package br.com.alberflex.model.dto;

import java.math.BigDecimal;
import java.util.Date;

/**
 * Referente a tabela ITEM_MAN
 * @author icorrea
 * Criada por icorrea - 19/09/2018
 * @version 2.0
 * @update 24/01/2020 - icorrea
 */

public class ItemMan extends Item {
    
    private BigDecimal pctRefug; 
    private BigDecimal fatConver; 
    private int tmpRessup;
    private int qtdDiasEmis; 
    private BigDecimal qtdProgMinima; 
    private BigDecimal qtdProgMaxima;
    private BigDecimal qtdProgMultipla;
    private BigDecimal qtdProgFixa; 
    private String codLocalProd;
    private String iesPlanejamento; 
    private int codHorizon; 
    private String iesAbertLiber;
    private String iesBaixaComp; 
    private String iesListaOrdem; 
    private String iesListaRoteiro;
    private String iesApontamento; 
    private int qtdDiasMinOrd; 
    private int numNivel; 
    private String codRoteiro;
    private int numAlternRoteiro; 
    private String iesTipApont; 
    private BigDecimal qtdEstoqSeg;
    private BigDecimal cusMatPrimaAcum; 
    private BigDecimal cusUnitUp; 
    private BigDecimal cusAcumUp; 
    private BigDecimal cusUnit;
    private Date datAtualizCusto; 
    private Date datAtualizCad; 
    private String iesSofreBaixa;
    private String numDecimais; 
    private String iesMrpApont; 
    private String iesForcaApont;
    private int qtdDiasSeg;
    private String codEtapa; 
    private String parametros;
    private ManItemCompl manItemCompl;

    public ItemMan() {
    }

    public ItemMan(Empresa empresa, String codItem) {
        super(empresa, codItem);
    }

    public ItemMan(Empresa empresa, String codItem, BigDecimal pctRefug, BigDecimal fatConver, int tmpRessup, 
            int qtdDiasEmis, BigDecimal qtdProgMinima, BigDecimal qtdProgMaxima, BigDecimal qtdProgMultipla, 
            BigDecimal qtdProgFixa, String codLocalProd, String iesPlanejamento, int codHorizon, String iesAbertLiber, 
            String iesBaixaComp, String iesListaOrdem, String iesListaRoteiro, String iesApontamento, int qtdDiasMinOrd, 
            int numNivel, String codRoteiro, int numAlternRoteiro, String iesTipApont, BigDecimal qtdEstoqSeg, BigDecimal cusMatPrimaAcum, 
            BigDecimal cusUnitUp, BigDecimal cusAcumUp, BigDecimal cusUnit, Date datAtualizCusto, Date datAtualizCad, String iesSofreBaixa, 
            String numDecimais, String iesMrpApont, String iesForcaApont, int qtdDiasSeg, String codEtapa, String parametros) {
        
        super(empresa, codItem);
        this.pctRefug = pctRefug;
        this.fatConver = fatConver;
        this.tmpRessup = tmpRessup;
        this.qtdDiasEmis = qtdDiasEmis;
        this.qtdProgMinima = qtdProgMinima;
        this.qtdProgMaxima = qtdProgMaxima;
        this.qtdProgMultipla = qtdProgMultipla;
        this.qtdProgFixa = qtdProgFixa;
        this.codLocalProd = codLocalProd;
        this.iesPlanejamento = iesPlanejamento;
        this.codHorizon = codHorizon;
        this.iesAbertLiber = iesAbertLiber;
        this.iesBaixaComp = iesBaixaComp;
        this.iesListaOrdem = iesListaOrdem;
        this.iesListaRoteiro = iesListaRoteiro;
        this.iesApontamento = iesApontamento;
        this.qtdDiasMinOrd = qtdDiasMinOrd;
        this.numNivel = numNivel;
        this.codRoteiro = codRoteiro;
        this.numAlternRoteiro = numAlternRoteiro;
        this.iesTipApont = iesTipApont;
        this.qtdEstoqSeg = qtdEstoqSeg;
        this.cusMatPrimaAcum = cusMatPrimaAcum;
        this.cusUnitUp = cusUnitUp;
        this.cusAcumUp = cusAcumUp;
        this.cusUnit = cusUnit;
        this.datAtualizCusto = datAtualizCusto;
        this.datAtualizCad = datAtualizCad;
        this.iesSofreBaixa = iesSofreBaixa;
        this.numDecimais = numDecimais;
        this.iesMrpApont = iesMrpApont;
        this.iesForcaApont = iesForcaApont;
        this.qtdDiasSeg = qtdDiasSeg;
        this.codEtapa = codEtapa;
        this.parametros = parametros;
        
    }

    public BigDecimal getPctRefug() {
        return pctRefug;
    }

    public void setPctRefug(BigDecimal pctRefug) {
        this.pctRefug = pctRefug;
    }

    public BigDecimal getFatConver() {
        return fatConver;
    }

    public void setFatConver(BigDecimal fatConver) {
        this.fatConver = fatConver;
    }

    public int getTmpRessup() {
        return tmpRessup;
    }

    public void setTmpRessup(int tmpRessup) {
        this.tmpRessup = tmpRessup;
    }

    public int getQtdDiasEmis() {
        return qtdDiasEmis;
    }

    public void setQtdDiasEmis(int qtdDiasEmis) {
        this.qtdDiasEmis = qtdDiasEmis;
    }

    public BigDecimal getQtdProgMinima() {
        return qtdProgMinima;
    }

    public void setQtdProgMinima(BigDecimal qtdProgMinima) {
        this.qtdProgMinima = qtdProgMinima;
    }

    public BigDecimal getQtdProgMaxima() {
        return qtdProgMaxima;
    }

    public void setQtdProgMaxima(BigDecimal qtdProgMaxima) {
        this.qtdProgMaxima = qtdProgMaxima;
    }

    public BigDecimal getQtdProgMultipla() {
        return qtdProgMultipla;
    }

    public void setQtdProgMultipla(BigDecimal qtdProgMultipla) {
        this.qtdProgMultipla = qtdProgMultipla;
    }

    public BigDecimal getQtdProgFixa() {
        return qtdProgFixa;
    }

    public void setQtdProgFixa(BigDecimal qtdProgFixa) {
        this.qtdProgFixa = qtdProgFixa;
    }

    public String getCodLocalProd() {
        return codLocalProd;
    }

    public void setCodLocalProd(String codLocalProd) {
        this.codLocalProd = codLocalProd;
    }

    public String getIesPlanejamento() {
        return iesPlanejamento;
    }

    public void setIesPlanejamento(String iesPlanejamento) {
        this.iesPlanejamento = iesPlanejamento;
    }

    public int getCodHorizon() {
        return codHorizon;
    }

    public void setCodHorizon(int codHorizon) {
        this.codHorizon = codHorizon;
    }

    public String getIesAbertLiber() {
        return iesAbertLiber;
    }

    public void setIesAbertLiber(String iesAbertLiber) {
        this.iesAbertLiber = iesAbertLiber;
    }

    public String getIesBaixaComp() {
        return iesBaixaComp;
    }

    public void setIesBaixaComp(String iesBaixaComp) {
        this.iesBaixaComp = iesBaixaComp;
    }

    public String getIesListaOrdem() {
        return iesListaOrdem;
    }

    public void setIesListaOrdem(String iesListaOrdem) {
        this.iesListaOrdem = iesListaOrdem;
    }

    public String getIesListaRoteiro() {
        return iesListaRoteiro;
    }

    public void setIesListaRoteiro(String iesListaRoteiro) {
        this.iesListaRoteiro = iesListaRoteiro;
    }

    public String getIesApontamento() {
        return iesApontamento;
    }

    public void setIesApontamento(String iesApontamento) {
        this.iesApontamento = iesApontamento;
    }

    public int getQtdDiasMinOrd() {
        return qtdDiasMinOrd;
    }

    public void setQtdDiasMinOrd(int qtdDiasMinOrd) {
        this.qtdDiasMinOrd = qtdDiasMinOrd;
    }

    public int getNumNivel() {
        return numNivel;
    }

    public void setNumNivel(int numNivel) {
        this.numNivel = numNivel;
    }

    public String getCodRoteiro() {
        return codRoteiro;
    }

    public void setCodRoteiro(String codRoteiro) {
        this.codRoteiro = codRoteiro;
    }

    public int getNumAlternRoteiro() {
        return numAlternRoteiro;
    }

    public void setNumAlternRoteiro(int numAlternRoteiro) {
        this.numAlternRoteiro = numAlternRoteiro;
    }

    public String getIesTipApont() {
        return iesTipApont;
    }

    public void setIesTipApont(String iesTipApont) {
        this.iesTipApont = iesTipApont;
    }

    public BigDecimal getQtdEstoqSeg() {
        return qtdEstoqSeg;
    }

    public void setQtdEstoqSeg(BigDecimal qtdEstoqSeg) {
        this.qtdEstoqSeg = qtdEstoqSeg;
    }

    public BigDecimal getCusMatPrimaAcum() {
        return cusMatPrimaAcum;
    }

    public void setCusMatPrimaAcum(BigDecimal cusMatPrimaAcum) {
        this.cusMatPrimaAcum = cusMatPrimaAcum;
    }

    public BigDecimal getCusUnitUp() {
        return cusUnitUp;
    }

    public void setCusUnitUp(BigDecimal cusUnitUp) {
        this.cusUnitUp = cusUnitUp;
    }

    public BigDecimal getCusAcumUp() {
        return cusAcumUp;
    }

    public void setCusAcumUp(BigDecimal cusAcumUp) {
        this.cusAcumUp = cusAcumUp;
    }

    public BigDecimal getCusUnit() {
        return cusUnit;
    }

    public void setCusUnit(BigDecimal cusUnit) {
        this.cusUnit = cusUnit;
    }

    public Date getDatAtualizCusto() {
        return datAtualizCusto;
    }

    public void setDatAtualizCusto(Date datAtualizCusto) {
        this.datAtualizCusto = datAtualizCusto;
    }

    public Date getDatAtualizCad() {
        return datAtualizCad;
    }

    public void setDatAtualizCad(Date datAtualizCad) {
        this.datAtualizCad = datAtualizCad;
    }

    public String getIesSofreBaixa() {
        return iesSofreBaixa;
    }

    public void setIesSofreBaixa(String iesSofreBaixa) {
        this.iesSofreBaixa = iesSofreBaixa;
    }

    public String getNumDecimais() {
        return numDecimais;
    }

    public void setNumDecimais(String numDecimais) {
        this.numDecimais = numDecimais;
    }

    public String getIesMrpApont() {
        return iesMrpApont;
    }

    public void setIesMrpApont(String iesMrpApont) {
        this.iesMrpApont = iesMrpApont;
    }

    public String getIesForcaApont() {
        return iesForcaApont;
    }

    public void setIesForcaApont(String iesForcaApont) {
        this.iesForcaApont = iesForcaApont;
    }

    public int getQtdDiasSeg() {
        return qtdDiasSeg;
    }

    public void setQtdDiasSeg(int qtdDiasSeg) {
        this.qtdDiasSeg = qtdDiasSeg;
    }

    public String getCodEtapa() {
        return codEtapa;
    }

    public void setCodEtapa(String codEtapa) {
        this.codEtapa = codEtapa;
    }

    public String getParametros() {
        return parametros;
    }

    public void setParametros(String parametros) {
        this.parametros = parametros;
    }

    public ManItemCompl getManItemCompl() {
        return manItemCompl;
    }

    public void setManItemCompl(ManItemCompl manItemCompl) {
        this.manItemCompl = manItemCompl;
    }
    
}
