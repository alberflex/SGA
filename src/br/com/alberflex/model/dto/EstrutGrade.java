/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package br.com.alberflex.model.dto;

import java.math.BigDecimal;
import java.sql.Date;

/**
 *
 * @author tsutilo
 * @version 2.0
 * @update 24/01/2020 - icorrea
 */
public class EstrutGrade {

    private static final long serialVersionUID = 1L;
    protected Empresa empresa;
    protected Item itemPai;
    private String codGrade1;
    private String codGrade2;
    private String codGrade3;
    private String codGrade4;
    private String codGrade5;
    protected Item itemCompon;
    private String codGradeComp1;
    private String codGradeComp2;
    private String codGradeComp3;
    private String codGradeComp4;
    private String codGradeComp5;
    private BigDecimal qtdNecessaria;
    private BigDecimal pctRefug;
    private Date datValidadeIni;
    private Date datValidadeFim;
    private int tmpRessupSobr;
    private int codCentCusto;
    private String codCompCusto;
    private long numSequencia;
    private String parametros;
    private int codPosicao;
    private String texto;
    private long seqPrototipo;
    private int nivelEstrutura;
    
    //// Verificar porque está aqui.
    private String denItem;



    /**
     * Construtor padrão
     *
     * @author tsutilo
     */
    public EstrutGrade(){
    }

    public EstrutGrade(Empresa empresa, Item itemPai, String codGrade1, 
            String codGrade2, String codGrade3, String codGrade4, String codGrade5) {
        this.empresa = empresa;
        this.itemPai = itemPai;
        this.codGrade1 = codGrade1;
        this.codGrade2 = codGrade2;
        this.codGrade3 = codGrade3;
        this.codGrade4 = codGrade4;
        this.codGrade5 = codGrade5;
    }

    public Empresa getEmpresa() {
        return empresa;
    }

    public void setEmpresa(Empresa empresa) {
        this.empresa = empresa;
    }

    public Item getItemPai() {
        return itemPai;
    }

    public void setItemPai(Item itemPai) {
        this.itemPai = itemPai;
    }

    public String getCodGrade1() {
        return codGrade1;
    }

    public void setCodGrade1(String codGrade1) {
        this.codGrade1 = codGrade1;
    }

    public String getCodGrade2() {
        return codGrade2;
    }

    public void setCodGrade2(String codGrade2) {
        this.codGrade2 = codGrade2;
    }

    public String getCodGrade3() {
        return codGrade3;
    }

    public void setCodGrade3(String codGrade3) {
        this.codGrade3 = codGrade3;
    }

    public String getCodGrade4() {
        return codGrade4;
    }

    public void setCodGrade4(String codGrade4) {
        this.codGrade4 = codGrade4;
    }

    public String getCodGrade5() {
        return codGrade5;
    }

    public void setCodGrade5(String codGrade5) {
        this.codGrade5 = codGrade5;
    }

    public Item getItemCompon() {
        return itemCompon;
    }

    public void setItemCompon(Item itemCompon) {
        this.itemCompon = itemCompon;
    }

    public String getCodGradeComp1() {
        return codGradeComp1;
    }

    public void setCodGradeComp1(String codGradeComp1) {
        this.codGradeComp1 = codGradeComp1;
    }

    public String getCodGradeComp2() {
        return codGradeComp2;
    }

    public void setCodGradeComp2(String codGradeComp2) {
        this.codGradeComp2 = codGradeComp2;
    }

    public String getCodGradeComp3() {
        return codGradeComp3;
    }

    public void setCodGradeComp3(String codGradeComp3) {
        this.codGradeComp3 = codGradeComp3;
    }

    public String getCodGradeComp4() {
        return codGradeComp4;
    }

    public void setCodGradeComp4(String codGradeComp4) {
        this.codGradeComp4 = codGradeComp4;
    }

    public String getCodGradeComp5() {
        return codGradeComp5;
    }

    public void setCodGradeComp5(String codGradeComp5) {
        this.codGradeComp5 = codGradeComp5;
    }

    public BigDecimal getQtdNecessaria() {
        return qtdNecessaria;
    }

    public void setQtdNecessaria(BigDecimal qtdNecessaria) {
        this.qtdNecessaria = qtdNecessaria;
    }

    public BigDecimal getPctRefug() {
        return pctRefug;
    }

    public void setPctRefug(BigDecimal pctRefug) {
        this.pctRefug = pctRefug;
    }

    public Date getDatValidadeIni() {
        return datValidadeIni;
    }

    public void setDatValidadeIni(Date datValidadeIni) {
        this.datValidadeIni = datValidadeIni;
    }

    public Date getDatValidadeFim() {
        return datValidadeFim;
    }

    public void setDatValidadeFim(Date datValidadeFim) {
        this.datValidadeFim = datValidadeFim;
    }

    public int getTmpRessupSobr() {
        return tmpRessupSobr;
    }

    public void setTmpRessupSobr(int tmpRessupSobr) {
        this.tmpRessupSobr = tmpRessupSobr;
    }

    public int getCodCentCusto() {
        return codCentCusto;
    }

    public void setCodCentCusto(int codCentCusto) {
        this.codCentCusto = codCentCusto;
    }

    public String getCodCompCusto() {
        return codCompCusto;
    }

    public void setCodCompCusto(String codCompCusto) {
        this.codCompCusto = codCompCusto;
    }

    public long getNumSequencia() {
        return numSequencia;
    }

    public void setNumSequencia(long numSequencia) {
        this.numSequencia = numSequencia;
    }

    public String getParametros() {
        return parametros;
    }

    public void setParametros(String parametros) {
        this.parametros = parametros;
    }

    public int getCodPosicao() {
        return codPosicao;
    }

    public void setCodPosicao(int codPosicao) {
        this.codPosicao = codPosicao;
    }

    public String getTexto() {
        return texto;
    }

    public void setTexto(String texto) {
        this.texto = texto;
    }

    public long getSeqPrototipo() {
        return seqPrototipo;
    }

    public void setSeqPrototipo(long seqPrototipo) {
        this.seqPrototipo = seqPrototipo;
    }

    public String getDenItem() {
        return denItem;
    }

    public void setDenItem(String denItem) {
        this.denItem = denItem;
    }

    public int getNivelEstrutura() {
        return nivelEstrutura;
    }

    public void setNivelEstrutura(int nivelEstrutura) {
        this.nivelEstrutura = nivelEstrutura;
    }
   
}
