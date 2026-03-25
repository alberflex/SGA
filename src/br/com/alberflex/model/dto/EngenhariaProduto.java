/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package br.com.alberflex.model.dto;

import java.sql.Date;

/**
 *
 * @author tsutilo
 */
public class EngenhariaProduto {

    private String codEmpresa;
    private String codItem;
    private String numGrade1;
    private String numGrade2;
    private String numGrade3;
    private String numGrade4;
    private String numGrade5;
    private String tipGrade;
    private String codItemCompon;
    private String qtdNecessaria;
    private String denItem;
    private String denItemReduz;
    private String iesPlanejamento;
    private String espicificacaoItem;
    private String codRoteiro;
    private String denRoteiro;
    private String numAlternRoterio;
    private int numSeqOperac;
    private String codOperac;
    private String codCentTrab;
    private String codArranjo;
    private int codCentCusto;
    private double qtdPecasCiclo;
    private double qtdHoras;
    private double qtdHorasSetup;
    private String iesApontamento;
    private String iesImpressao;
    private String iesOperFinal;
    private Date datValidadeIni;
    private Date datValidadeFim;
    private Double pctRefug;
    private String demOperac;
    private String iesTipo;
    private String texProcesso;
    /*private Date datAlteracao;
    private String horAlteracao;
    private String usuAlteracao;*/
    private String iesTipItem;
    private String caminho;
    private int codPosicao;

    public String getCodEmpresa() {
        return codEmpresa;
    }

    public void setCodEmpresa(String codEmpresa) {
        this.codEmpresa = codEmpresa;
    }

    public String getCodItem() {
        return codItem;
    }

    public void setCodItem(String codItem) {
        this.codItem = codItem;
    }

    public String getCodItemCompon() {
        return codItemCompon;
    }

    public void setCodItemCompon(String codItemCompon) {
        this.codItemCompon = codItemCompon;
    }

    public String getNumGrade1() {
        return numGrade1;
    }

    public void setNumGrade1(String numGrade1) {
        this.numGrade1 = numGrade1;
    }

    public String getNumGrade2() {
        return numGrade2;
    }

    public void setNumGrade2(String numGrade2) {
        this.numGrade2 = numGrade2;
    }

    public String getNumGrade3() {
        return numGrade3;
    }

    public void setNumGrade3(String numGrade3) {
        this.numGrade3 = numGrade3;
    }

    public String getNumGrade4() {
        return numGrade4;
    }

    public void setNumGrade4(String numGrade4) {
        this.numGrade4 = numGrade4;
    }

    public String getNumGrade5() {
        return numGrade5;
    }

    public void setNumGrade5(String numGrade5) {
        this.numGrade5 = numGrade5;
    }

    public String getQtdNecessaria() {
        return qtdNecessaria;
    }

    public void setQtdNecessaria(String qtdNecessaria) {
        this.qtdNecessaria = qtdNecessaria;
    }

    public String getTipGrade() {
        return tipGrade;
    }

    public void setTipGrade(String tipGrade) {
        this.tipGrade = tipGrade;
    }

    public String getDenItem() {
        return denItem;
    }

    public void setDenItem(String denItem) {
        this.denItem = denItem;
    }

    public String getDenItemReduz() {
        return denItemReduz;
    }

    public void setDenItemReduz(String denItemReduz) {
        this.denItemReduz = denItemReduz;
    }

    public String getIesPlanejamento() {
        return iesPlanejamento;
    }

    public void setIesPlanejamento(String iesPlanejamento) {
        this.iesPlanejamento = iesPlanejamento;
    }

    public String getEspicificacaoItem() {
        return espicificacaoItem;
    }

    public void setEspicificacaoItem(String espicificacaoItem) {
        this.espicificacaoItem = espicificacaoItem;
    }

    public String getCodArranjo() {
        return codArranjo;
    }

    public void setCodArranjo(String codArranjo) {
        this.codArranjo = codArranjo;
    }

    public int getCodCentCusto() {
        return codCentCusto;
    }

    public void setCodCentCusto(int codCentCusto) {
        this.codCentCusto = codCentCusto;
    }

    public String getCodCentTrab() {
        return codCentTrab;
    }

    public void setCodCentTrab(String codCentTrab) {
        this.codCentTrab = codCentTrab;
    }

    public String getCodOperac() {
        return codOperac;
    }

    public void setCodOperac(String codOperac) {
        this.codOperac = codOperac;
    }

    public String getCodRoteiro() {
        return codRoteiro;
    }

    public void setCodRoteiro(String codRoteiro) {
        this.codRoteiro = codRoteiro;
    }

    public Date getDatValidadeFim() {
        return datValidadeFim;
    }

    public void setDatValidadeFim(Date datValidadeFim) {
        this.datValidadeFim = datValidadeFim;
    }

    public Date getDatValidadeIni() {
        return datValidadeIni;
    }

    public void setDatValidadeIni(Date datValidadeIni) {
        this.datValidadeIni = datValidadeIni;
    }

    public String getDenRoteiro() {
        return denRoteiro;
    }

    public void setDenRoteiro(String denRoteiro) {
        this.denRoteiro = denRoteiro;
    }

    public String getIesApontamento() {
        return iesApontamento;
    }

    public void setIesApontamento(String iesApontamento) {
        this.iesApontamento = iesApontamento;
    }

    public String getIesImpressao() {
        return iesImpressao;
    }

    public void setIesImpressao(String iesImpressao) {
        this.iesImpressao = iesImpressao;
    }

    public String getIesOperFinal() {
        return iesOperFinal;
    }

    public void setIesOperFinal(String iesOperFinal) {
        this.iesOperFinal = iesOperFinal;
    }

    public String getNumAlternRoterio() {
        return numAlternRoterio;
    }

    public void setNumAlternRoterio(String numAlternRoterio) {
        this.numAlternRoterio = numAlternRoterio;
    }

    public int getNumSeqOperac() {
        return numSeqOperac;
    }

    public void setNumSeqOperac(int numSeqOperac) {
        this.numSeqOperac = numSeqOperac;
    }

    public Double getPctRefug() {
        return pctRefug;
    }

    public void setPctRefug(Double pctRefug) {
        this.pctRefug = pctRefug;
    }

    public double getQtdHoras() {
        return qtdHoras;
    }

    public void setQtdHoras(double qtdHoras) {
        this.qtdHoras = qtdHoras;
    }

    public double getQtdHorasSetup() {
        return qtdHorasSetup;
    }

    public void setQtdHorasSetup(double qtdHorasSetup) {
        this.qtdHorasSetup = qtdHorasSetup;
    }

    public double getQtdPecasCiclo() {
        return qtdPecasCiclo;
    }

    public void setQtdPecasCiclo(double qtdPecasCiclo) {
        this.qtdPecasCiclo = qtdPecasCiclo;
    }

    /*public Date getDatAlteracao() {
        return datAlteracao;
    }

    public void setDatAlteracao(Date datAlteracao) {
        this.datAlteracao = datAlteracao;
    }*/

    public String getDemOperac() {
        return demOperac;
    }

    public void setDemOperac(String demOperac) {
        this.demOperac = demOperac;
    }

    /*public String getHorAlteracao() {
        return horAlteracao;
    }

    public void setHorAlteracao(String horAlteracao) {
        this.horAlteracao = horAlteracao;
    }*/

    public String getIesTipo() {
        return iesTipo;
    }

    public void setIesTipo(String iesTipo) {
        this.iesTipo = iesTipo;
    }

    public String getTexProcesso() {
        return texProcesso;
    }

    public void setTexProcesso(String texProcesso) {
        this.texProcesso = texProcesso;
    }

    /*public String getUsuAlteracao() {
        return usuAlteracao;
    }

    public void setUsuAlteracao(String usuAlteracao) {
        this.usuAlteracao = usuAlteracao;
    }*/

    public String getCaminho() {
        return caminho;
    }

    public void setCaminho(String caminho) {
        this.caminho = caminho;
    }

    public String getIesTipItem() {
        return iesTipItem;
    }

    public void setIesTipItem(String iesTipItem) {
        this.iesTipItem = iesTipItem;
    }

    public int getCodPosicao() {
        return codPosicao;
    }

    public void setCodPosicao(int codPosicao) {
        this.codPosicao = codPosicao;
    }
    
}
