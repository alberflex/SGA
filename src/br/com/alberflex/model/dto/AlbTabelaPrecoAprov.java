/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package br.com.alberflex.model.dto;

import br.com.alberflex.model.exception.NegocioException;
import java.math.BigDecimal;
import java.util.Date;

/**
 *
 * @author ddalalibera
 */
public class AlbTabelaPrecoAprov {

    private String usuario;
    private Date data;
    private String item;
    private String grade1;
    private String grade2;
    private String grade3;
    private String grade4;
    private String grade5;
    private String gradeEsp1;
    private String gradeEsp2;
    private String gradeEsp3;
    private String gradeEsp4;
    private String gradeEsp5;
    private BigDecimal valAnt;
    private BigDecimal valNovo;
    private BigDecimal valNovoIpi;
    private int tabela;
    private String sisGerador;
    private int moeda;
    private int moedaNovo;
    private BigDecimal percentual;
    private String descricao;
    private String aprovador;
    private Date aprovacao;
    private String especiais;
    
    public BigDecimal getValNovoIpi() {
        return valNovoIpi;
    }

    public void setValNovoIpi(BigDecimal valNovoIpi) {
        this.valNovoIpi = valNovoIpi;
    }

    public String getGradeEsp1() {
        return gradeEsp1;
    }

    public void setGradeEsp1(String gradeEsp1) {
        this.gradeEsp1 = gradeEsp1;
    }

    public String getGradeEsp2() {
        return gradeEsp2;
    }

    public void setGradeEsp2(String gradeEsp2) {
        this.gradeEsp2 = gradeEsp2;
    }

    public String getGradeEsp3() {
        return gradeEsp3;
    }

    public void setGradeEsp3(String gradeEsp3) {
        this.gradeEsp3 = gradeEsp3;
    }

    public String getGradeEsp4() {
        return gradeEsp4;
    }

    public void setGradeEsp4(String gradeEsp4) {
        this.gradeEsp4 = gradeEsp4;
    }

    public String getGradeEsp5() {
        return gradeEsp5;
    }

    public void setGradeEsp5(String gradeEsp5) {
        this.gradeEsp5 = gradeEsp5;
    }

    public BigDecimal getPercentual() {
        percentual = null;
        if (!valAnt.equals(BigDecimal.ZERO) && moeda == moedaNovo) {
            percentual = valNovo.multiply(new BigDecimal(100)).setScale(4);
            percentual = percentual.divide(valAnt, BigDecimal.ROUND_UP).setScale(2, BigDecimal.ROUND_CEILING);
            percentual = percentual.subtract(new BigDecimal(100));
        }
        return percentual;
    }

    public AlbTabelaPrecoAprov() {
        especiais = "";
    }

    public String getEspeciais() {
        return especiais;
    }

    public void addEspeciais(String especiais) {
        this.especiais += especiais;
    }

    public String getGrade1() {
        return grade1;
    }

    public void setGrade1(String grade1) {
        this.grade1 = grade1;
    }

    public String getAprovador() {
        return aprovador;
    }

    public void setAprovador(String aprovador) {
        this.aprovador = aprovador;
    }

    public Date getAprovacao() {
        return aprovacao;
    }

    public void setAprovacao(Date aprovacao) {
        this.aprovacao = aprovacao;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public String getGrade2() {
        return grade2;
    }

    public void setGrade2(String grade2) {
        this.grade2 = grade2;
    }

    public String getGrade3() {
        return grade3;
    }

    public void setGrade3(String grade3) {
        this.grade3 = grade3;
    }

    public String getGrade4() {
        return grade4;
    }

    public void setGrade4(String grade4) {
        this.grade4 = grade4;
    }

    public String getGrade5() {
        return grade5;
    }

    public void setGrade5(String grade5) {
        this.grade5 = grade5;
    }

    public int getMoeda() {
        return moeda;
    }

    public void setMoeda(int moeda) {
        this.moeda = moeda;
    }

    public int getMoedaNovo() {
        return moedaNovo;
    }

    public void setMoedaNovo(int moedaNovo) {
        this.moedaNovo = moedaNovo;
    }

    public String getSisGerador() {
        return sisGerador;
    }

    public void setSisGerador(String sisGerador) {
        this.sisGerador = sisGerador;
    }

    public int getTabela() {
        return tabela;
    }

    public void setTabela(int tabela) {
        this.tabela = tabela;
    }

    public String getUsuario() {
        return usuario;
    }

    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }

    public Date getData() {
        return data;
    }

    public void setData(Date data) {
        this.data = data;
    }

    /*    public String getGrades() {
     return grades;
     }

     public void setGrades(String grades) {
     this.grades = grades;
     }*/
    public String getItem() {
        return item;
    }

    public void setItem(String item) {
        this.item = item;
    }

    public BigDecimal getValAnt() {
        return valAnt;
    }

    public void setValAnt(BigDecimal valAnt) {
        this.valAnt = valAnt;
    }

    public BigDecimal getValNovo() {
        return valNovo;
    }

    public void setValNovo(BigDecimal valNovo) {
        this.valNovo = valNovo;

    }

    public String getCodigoSimilar() throws NegocioException {
            String cod = item;
            if (cod.subSequence(0, 2).equals("PE")) {
                cod = cod.substring(2, cod.length());
                try {
                    int pos = cod.indexOf(".");
                    cod = cod.substring(0, pos);
                } catch (Exception ex) {
                    throw new NegocioException("Código do Item " + item + " não está nos padrões de PE: 'PEXXXXXX.9999'");
                }
            }
            return cod;
        }
    }    
