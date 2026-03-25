package br.com.alberflex.model.dto;

import API.sysVariaveis;
import com.opencsv.bean.CsvBindByPosition;
import java.math.BigDecimal;

/**
 * Armazena item de orçamento gerado em arquivo CSV.
 * @author Israel Murat Corrêa
 * @since 18/02/2021
 */
public class CsvOrcamentoItem {
    
//    @CsvBindByName(column = "COD_ITEM")
    @CsvBindByPosition(position = 0)
    private String codItem;
    
//    @CsvBindByName(column = "COD_GRADE_1")
    @CsvBindByPosition(position = 1)
    private String codGrade1;
    
//    @CsvBindByName(column = "COD_GRADE_2")
    @CsvBindByPosition(position = 2)
    private String codGrade2;
    
//    @CsvBindByName(column = "COD_GRADE_3")
    @CsvBindByPosition(position = 3)
    private String codGrade3;
    
//    @CsvBindByName(column = "COD_GRADE_4")
    @CsvBindByPosition(position = 4)
    private String codGrade4;
    
//    @CsvBindByName(column = "COD_GRADE_5")
    @CsvBindByPosition(position = 5)
    private String codGrade5;
    
//    @CsvBindByName(column = "QTD_PECAS_SOLIC")
    @CsvBindByPosition(position = 6)
    private BigDecimal qtdPecasSolicitadas;
    
//    @CsvBindByName(column = "PRE_UNIT")
    @CsvBindByPosition(position = 7)
    private BigDecimal precoUnitario;
    
//    @CsvBindByName(column = "NOM_AMBIENTE")
    @CsvBindByPosition(position = 8)
    private String nomeAmbiente;
    
//    @CsvBindByName(column = "NOM_AGRUP")
    @CsvBindByPosition(position = 9)
    private String nomeAgrupamento;
    
//    @CsvBindByName(column = "IMG_AGRUP")
    @CsvBindByPosition(position = 10)
    private String imagemAgrupamento;
    
//    @CsvBindByName(column = "QTD_AGRUP")
    @CsvBindByPosition(position = 11)
    private BigDecimal qtdAgrupamento;
    
//    @CsvBindByName(column = "DEN_TEXTO_1")
    @CsvBindByPosition(position = 12)
    private String descricaoTexto1;
    
//    @CsvBindByName(column = "DEN_TEXTO_2")
    @CsvBindByPosition(position = 13)
    private String descricaoTexto2;
    
//    @CsvBindByName(column = "DEN_TEXTO_3")
    @CsvBindByPosition(position = 14)
    private String descricaoTexto3;
    
//    @CsvBindByName(column = "DEN_TEXTO_4")
    @CsvBindByPosition(position = 15)
    private String descricaoTexto4;
    
//    @CsvBindByName(column = "DEN_TEXTO_5")
    @CsvBindByPosition(position = 16)
    private String descricaoTexto5;
    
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
        item.setQtdItem(qtdPecasSolicitadas);
        item.setPrecoUnit(precoUnitario);
        item.setAmbiente(new Ambiente(empresa.getCodEmpresa(), nomeAmbiente));
        item.setAgrupamento(new Agrupamento(empresa.getCodEmpresa(), nomeAgrupamento));
        return item;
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

    public BigDecimal getQtdPecasSolicitadas() {
        return qtdPecasSolicitadas;
    }

    public void setQtdPecasSolicitadas(BigDecimal qtdPecasSolicitadas) {
        this.qtdPecasSolicitadas = qtdPecasSolicitadas;
    }

    public BigDecimal getPrecoUnitario() {
        return precoUnitario;
    }

    public void setPrecoUnitario(BigDecimal precoUnitario) {
        this.precoUnitario = precoUnitario;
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

    public String getImagemAgrupamento() {
        return imagemAgrupamento;
    }

    public void setImagemAgrupamento(String imagemAgrupamento) {
        this.imagemAgrupamento = imagemAgrupamento;
    }

    public BigDecimal getQtdAgrupamento() {
        return qtdAgrupamento;
    }

    public void setQtdAgrupamento(BigDecimal qtdAgrupamento) {
        this.qtdAgrupamento = qtdAgrupamento;
    }

    public String getDescricaoTexto1() {
        return descricaoTexto1;
    }

    public void setDescricaoTexto1(String descricaoTexto1) {
        this.descricaoTexto1 = descricaoTexto1;
    }

    public String getDescricaoTexto2() {
        return descricaoTexto2;
    }

    public void setDescricaoTexto2(String descricaoTexto2) {
        this.descricaoTexto2 = descricaoTexto2;
    }

    public String getDescricaoTexto3() {
        return descricaoTexto3;
    }

    public void setDescricaoTexto3(String descricaoTexto3) {
        this.descricaoTexto3 = descricaoTexto3;
    }

    public String getDescricaoTexto4() {
        return descricaoTexto4;
    }

    public void setDescricaoTexto4(String descricaoTexto4) {
        this.descricaoTexto4 = descricaoTexto4;
    }

    public String getDescricaoTexto5() {
        return descricaoTexto5;
    }

    public void setDescricaoTexto5(String descricaoTexto5) {
        this.descricaoTexto5 = descricaoTexto5;
    }
    
}
