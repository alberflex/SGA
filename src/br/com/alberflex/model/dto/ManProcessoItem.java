/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package br.com.alberflex.model.dto;

import java.math.BigDecimal;
import java.util.Date;

/**
 * Referente a tabela MAN_PROCESSO_ITEM
 * @author icorrea
 * @since 24/01/2020
 * @version 1.0
 */
public class ManProcessoItem extends ManProcesso {
    
    private String item;
    private String conteudoGrade1; 
    private String conteudoGrade2; 
    private String conteudoGrade3;
    private String conteudoGrade4; 
    private String conteudoGrade5; 
    private String roteiro;
    private int roteiroAlternativo; 
    private long seqOperacao; 
    private long prioridade; 
    private String operacao;
    private String centroTrabalho; 
    private String arranjo; 
    private int centroCusto; 
    private BigDecimal qtdTempo;
    private BigDecimal qtdPecasCiclo; 
    private BigDecimal qtdTempoSetup; 
    private String apontarOperacao;
    private String imprimirOperacao; 
    private String operacaoFinal; 
    private BigDecimal pctRetrabalho;
    private Date validadeInicial; 
    private Date validadeFinal; 
    private long seqOperacaoGrade;
    private long seqProcessoPrototipo; 
    private String textoOperacao;
    private String tipTempo; 
    private String consideraLocalDocum; 
    private String planejaOperacao;

    public String getItem() {
        return item;
    }

    public void setItem(String item) {
        this.item = item;
    }

    
    
    public String getConteudoGrade1() {
        return conteudoGrade1;
    }

    public void setConteudoGrade1(String conteudoGrade1) {
        this.conteudoGrade1 = conteudoGrade1;
    }

    public String getConteudoGrade2() {
        return conteudoGrade2;
    }

    public void setConteudoGrade2(String conteudoGrade2) {
        this.conteudoGrade2 = conteudoGrade2;
    }

    public String getConteudoGrade3() {
        return conteudoGrade3;
    }

    public void setConteudoGrade3(String conteudoGrade3) {
        this.conteudoGrade3 = conteudoGrade3;
    }

    public String getConteudoGrade4() {
        return conteudoGrade4;
    }

    public void setConteudoGrade4(String conteudoGrade4) {
        this.conteudoGrade4 = conteudoGrade4;
    }

    public String getConteudoGrade5() {
        return conteudoGrade5;
    }

    public void setConteudoGrade5(String conteudoGrade5) {
        this.conteudoGrade5 = conteudoGrade5;
    }

    public String getRoteiro() {
        return roteiro;
    }

    public void setRoteiro(String roteiro) {
        this.roteiro = roteiro;
    }

    public int getRoteiroAlternativo() {
        return roteiroAlternativo;
    }

    public void setRoteiroAlternativo(int roteiroAlternativo) {
        this.roteiroAlternativo = roteiroAlternativo;
    }

    public long getSeqOperacao() {
        return seqOperacao;
    }

    public void setSeqOperacao(long seqOperacao) {
        this.seqOperacao = seqOperacao;
    }

    public long getPrioridade() {
        return prioridade;
    }

    public void setPrioridade(long prioridade) {
        this.prioridade = prioridade;
    }

    public String getOperacao() {
        return operacao;
    }

    public void setOperacao(String operacao) {
        this.operacao = operacao;
    }

    public String getCentroTrabalho() {
        return centroTrabalho;
    }

    public void setCentroTrabalho(String centroTrabalho) {
        this.centroTrabalho = centroTrabalho;
    }

    public String getArranjo() {
        return arranjo;
    }

    public void setArranjo(String arranjo) {
        this.arranjo = arranjo;
    }

    public int getCentroCusto() {
        return centroCusto;
    }

    public void setCentroCusto(int centroCusto) {
        this.centroCusto = centroCusto;
    }

    public BigDecimal getQtdTempo() {
        return qtdTempo;
    }

    public void setQtdTempo(BigDecimal qtdTempo) {
        this.qtdTempo = qtdTempo;
    }

    public BigDecimal getQtdPecasCiclo() {
        return qtdPecasCiclo;
    }

    public void setQtdPecasCiclo(BigDecimal qtdPecasCiclo) {
        this.qtdPecasCiclo = qtdPecasCiclo;
    }

    public BigDecimal getQtdTempoSetup() {
        return qtdTempoSetup;
    }

    public void setQtdTempoSetup(BigDecimal qtdTempoSetup) {
        this.qtdTempoSetup = qtdTempoSetup;
    }

    public String getApontarOperacao() {
        return apontarOperacao;
    }

    public void setApontarOperacao(String apontarOperacao) {
        this.apontarOperacao = apontarOperacao;
    }

    public String getImprimirOperacao() {
        return imprimirOperacao;
    }

    public void setImprimirOperacao(String imprimirOperacao) {
        this.imprimirOperacao = imprimirOperacao;
    }

    public String getOperacaoFinal() {
        return operacaoFinal;
    }

    public void setOperacaoFinal(String operacaoFinal) {
        this.operacaoFinal = operacaoFinal;
    }

    public BigDecimal getPctRetrabalho() {
        return pctRetrabalho;
    }

    public void setPctRetrabalho(BigDecimal pctRetrabalho) {
        this.pctRetrabalho = pctRetrabalho;
    }

    public Date getValidadeInicial() {
        return validadeInicial;
    }

    public void setValidadeInicial(Date validadeInicial) {
        this.validadeInicial = validadeInicial;
    }

    public Date getValidadeFinal() {
        return validadeFinal;
    }

    public void setValidadeFinal(Date validadeFinal) {
        this.validadeFinal = validadeFinal;
    }

    public long getSeqOperacaoGrade() {
        return seqOperacaoGrade;
    }

    public void setSeqOperacaoGrade(long seqOperacaoGrade) {
        this.seqOperacaoGrade = seqOperacaoGrade;
    }

    public long getSeqProcessoPrototipo() {
        return seqProcessoPrototipo;
    }

    public void setSeqProcessoPrototipo(long seqProcessoPrototipo) {
        this.seqProcessoPrototipo = seqProcessoPrototipo;
    }

    public String getTextoOperacao() {
        return textoOperacao;
    }

    public void setTextoOperacao(String textoOperacao) {
        this.textoOperacao = textoOperacao;
    }

    public String getTipTempo() {
        return tipTempo;
    }

    public void setTipTempo(String tipTempo) {
        this.tipTempo = tipTempo;
    }

    public String getConsideraLocalDocum() {
        return consideraLocalDocum;
    }

    public void setConsideraLocalDocum(String consideraLocalDocum) {
        this.consideraLocalDocum = consideraLocalDocum;
    }

    public String getPlanejaOperacao() {
        return planejaOperacao;
    }

    public void setPlanejaOperacao(String planejaOperacao) {
        this.planejaOperacao = planejaOperacao;
    }
    
}
