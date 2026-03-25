/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package br.com.alberflex.model.dto;

import java.math.BigDecimal;
import java.util.Date;

/**
 * Referente a tabela MAN_ITEM_COMPL
 * @author icorrea
 * @since 24/01/2020
 * @version 1.0
 */
public class ManItemCompl extends ItemMan {
    
    private BigDecimal varLotePadrao; 
    private BigDecimal reservado1; 
    private BigDecimal reservado2; 
    private BigDecimal reservado3;
    private BigDecimal reservado4; 
    private BigDecimal reservado5; 
    private BigDecimal reservado6; 
    private String reservado7;
    private BigDecimal lotePadraoProducao; 
    private Date datUltimaAlteracao;
    private String temControleQuarentena; 
    private String temRastreab; 
    private String tipApont;
    private BigDecimal qtdLimTempoRessup; 
    private BigDecimal fatorMultiplo1;
    private int tempoAcrescimoRessup1; 
    private BigDecimal qtdLimMultiploRessup;
    private BigDecimal fatorMultiplo2; 
    private int tempoAcrescimoRessup2;
    private String consideraEstoque; 
    private String consideraOrdem; 
    private String forma; 
    private BigDecimal capacidadeCaixa;
    private String itemBrindeEtiqueta; 
    private String classificacaoItem;

    public ManItemCompl() {
    }

    public ManItemCompl(Empresa empresa, String codItem) {
        super(empresa, codItem);
    }

    public BigDecimal getVarLotePadrao() {
        return varLotePadrao;
    }

    public void setVarLotePadrao(BigDecimal varLotePadrao) {
        this.varLotePadrao = varLotePadrao;
    }

    public BigDecimal getReservado1() {
        return reservado1;
    }

    public void setReservado1(BigDecimal reservado1) {
        this.reservado1 = reservado1;
    }

    public BigDecimal getReservado2() {
        return reservado2;
    }

    public void setReservado2(BigDecimal reservado2) {
        this.reservado2 = reservado2;
    }

    public BigDecimal getReservado3() {
        return reservado3;
    }

    public void setReservado3(BigDecimal reservado3) {
        this.reservado3 = reservado3;
    }

    public BigDecimal getReservado4() {
        return reservado4;
    }

    public void setReservado4(BigDecimal reservado4) {
        this.reservado4 = reservado4;
    }

    public BigDecimal getReservado5() {
        return reservado5;
    }

    public void setReservado5(BigDecimal reservado5) {
        this.reservado5 = reservado5;
    }

    public BigDecimal getReservado6() {
        return reservado6;
    }

    public void setReservado6(BigDecimal reservado6) {
        this.reservado6 = reservado6;
    }

    public String getReservado7() {
        return reservado7;
    }

    public void setReservado7(String reservado7) {
        this.reservado7 = reservado7;
    }

    public BigDecimal getLotePadraoProducao() {
        return lotePadraoProducao;
    }

    public void setLotePadraoProducao(BigDecimal lotePadraoProducao) {
        this.lotePadraoProducao = lotePadraoProducao;
    }

    public Date getDatUltimaAlteracao() {
        return datUltimaAlteracao;
    }

    public void setDatUltimaAlteracao(Date datUltimaAlteracao) {
        this.datUltimaAlteracao = datUltimaAlteracao;
    }

    public String getTemControleQuarentena() {
        return temControleQuarentena;
    }

    public void setTemControleQuarentena(String temControleQuarentena) {
        this.temControleQuarentena = temControleQuarentena;
    }

    public String getTemRastreab() {
        return temRastreab;
    }

    public void setTemRastreab(String temRastreab) {
        this.temRastreab = temRastreab;
    }

    public String getTipApont() {
        return tipApont;
    }

    public void setTipApont(String tipApont) {
        this.tipApont = tipApont;
    }

    public BigDecimal getQtdLimTempoRessup() {
        return qtdLimTempoRessup;
    }

    public void setQtdLimTempoRessup(BigDecimal qtdLimTempoRessup) {
        this.qtdLimTempoRessup = qtdLimTempoRessup;
    }

    public BigDecimal getFatorMultiplo1() {
        return fatorMultiplo1;
    }

    public void setFatorMultiplo1(BigDecimal fatorMultiplo1) {
        this.fatorMultiplo1 = fatorMultiplo1;
    }

    public int getTempoAcrescimoRessup1() {
        return tempoAcrescimoRessup1;
    }

    public void setTempoAcrescimoRessup1(int tempoAcrescimoRessup1) {
        this.tempoAcrescimoRessup1 = tempoAcrescimoRessup1;
    }

    public BigDecimal getQtdLimMultiploRessup() {
        return qtdLimMultiploRessup;
    }

    public void setQtdLimMultiploRessup(BigDecimal qtdLimMultiploRessup) {
        this.qtdLimMultiploRessup = qtdLimMultiploRessup;
    }

    public BigDecimal getFatorMultiplo2() {
        return fatorMultiplo2;
    }

    public void setFatorMultiplo2(BigDecimal fatorMultiplo2) {
        this.fatorMultiplo2 = fatorMultiplo2;
    }

    public int getTempoAcrescimoRessup2() {
        return tempoAcrescimoRessup2;
    }

    public void setTempoAcrescimoRessup2(int tempoAcrescimoRessup2) {
        this.tempoAcrescimoRessup2 = tempoAcrescimoRessup2;
    }

    public String getConsideraEstoque() {
        return consideraEstoque;
    }

    public void setConsideraEstoque(String consideraEstoque) {
        this.consideraEstoque = consideraEstoque;
    }

    public String getConsideraOrdem() {
        return consideraOrdem;
    }

    public void setConsideraOrdem(String consideraOrdem) {
        this.consideraOrdem = consideraOrdem;
    }

    public String getForma() {
        return forma;
    }

    public void setForma(String forma) {
        this.forma = forma;
    }

    public BigDecimal getCapacidadeCaixa() {
        return capacidadeCaixa;
    }

    public void setCapacidadeCaixa(BigDecimal capacidadeCaixa) {
        this.capacidadeCaixa = capacidadeCaixa;
    }

    public String getItemBrindeEtiqueta() {
        return itemBrindeEtiqueta;
    }

    public void setItemBrindeEtiqueta(String itemBrindeEtiqueta) {
        this.itemBrindeEtiqueta = itemBrindeEtiqueta;
    }

    public String getClassificacaoItem() {
        return classificacaoItem;
    }

    public void setClassificacaoItem(String classificacaoItem) {
        this.classificacaoItem = classificacaoItem;
    }
    
}
