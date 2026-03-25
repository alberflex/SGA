package br.com.alberflex.model.dto;

import API.sysVariaveis;
import java.math.BigDecimal;

/**
 * Armazena item de orçamento gerado em arquivo Excel.
 * @author Israel Murat Corrêa
 * @since 19/02/2021
 */
public class ExcelOrcamentoItem {
    
    private String nomeAmbiente;
    private String nomeAgrupamento;
    private String codItem;
    private String codGrade1;
    private String codGrade2;
    private String codGrade3;
    private String codGrade4;
    private String codGrade5;
    private BigDecimal qtdItem;
    
    public OrcamentoItem convertToOrcamentoItem() {
        Empresa empresa = new Empresa(sysVariaveis.getCodEmpresa());
        ItemProduto itemProduto = new ItemProduto(
                empresa, codItem, new AlbGrade(empresa, codGrade1), 
                new AlbGrade(empresa, codGrade2), new AlbGrade(empresa, codGrade3), 
                new AlbGrade(empresa, codGrade4), new AlbGrade(empresa, codGrade5)
        );
        OrcamentoItem item = new OrcamentoItem();
        item.setEmpresa(empresa);
        item.setItem(itemProduto);
        item.setQtdItem(qtdItem);
        item.setAmbiente(new Ambiente(empresa.getCodEmpresa(), nomeAmbiente));
        item.setAgrupamento(new Agrupamento(empresa.getCodEmpresa(), nomeAgrupamento));
        return item;
    }

    public String getNomeAmbiente() {
        return nomeAmbiente;
    }

    public void setNomeAmbiente(String nomeAmbiente) {
        this.nomeAmbiente = nomeAmbiente;
    }

    public String getNomeAgrupamento() {
        return nomeAgrupamento;
    }

    public void setNomeAgrupamento(String nomeAgrupamento) {
        this.nomeAgrupamento = nomeAgrupamento;
    }

    public String getCodItem() {
        return codItem;
    }

    public void setCodItem(String codItem) {
        this.codItem = codItem;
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

    public BigDecimal getQtdItem() {
        return qtdItem;
    }

    public void setQtdItem(BigDecimal qtdItem) {
        this.qtdItem = qtdItem;
    }
    
}
