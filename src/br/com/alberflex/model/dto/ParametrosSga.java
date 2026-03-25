package br.com.alberflex.model.dto;

import java.math.BigDecimal;

/**
 *
 * @author cmestre
 */
public class ParametrosSga {

    private String datPcpFechado;
    private String datCarregProgram;
    private String datLimiteMontagem;
    private int przEntregaMinimo;
    private int przEntregaMinimoEsp;
    private int qtdLimEstofSemana;
    private BigDecimal vrLimCarregDiario;
    private int qtdPrLimCarregDiario;
    private int variacaoEntrega;
    private String manutencao;
    private BigDecimal percDifToleraReceb;
    
    public String getManutencao() {
        return manutencao;
    }

    public void setManutencao(String manutencao) {
        this.manutencao = manutencao;
    }

    public int getPrzEntregaMinimoEsp() {
        return przEntregaMinimoEsp;
    }

    public void setPrzEntregaMinimoEsp(int przEntregaMinimoEsp) {
        this.przEntregaMinimoEsp = przEntregaMinimoEsp;
    }

    public String getDatLimiteMontagem() {
        return datLimiteMontagem;
    }

    public void setDatLimiteMontagem(String datLimiteMontagem) {
        this.datLimiteMontagem = datLimiteMontagem;
    }

    public String getDatCarregProgram() {
        return datCarregProgram;
    }

    public void setDatCarregProgram(String datCarregProgram) {
        this.datCarregProgram = datCarregProgram;
    }

    public String getDatPcpFechado() {
        return datPcpFechado;
    }

    public void setDatPcpFechado(String datPcpFechado) {
        this.datPcpFechado = datPcpFechado;
    }

    public int getPrzEntregaMinimo() {
        return przEntregaMinimo;
    }

    public void setPrzEntregaMinimo(int przEntregaMinimo) {
        this.przEntregaMinimo = przEntregaMinimo;
    }

    public int getQtdLimEstofSemana() {
        return qtdLimEstofSemana;
    }

    public void setQtdLimEstofSemana(int qtdLimEstofSemana) {
        this.qtdLimEstofSemana = qtdLimEstofSemana;
    }

    public int getQtdPrLimCarregDiario() {
        return qtdPrLimCarregDiario;
    }

    public void setQtdPrLimCarregDiario(int qtdPrLimcarregDiario) {
        this.qtdPrLimCarregDiario = qtdPrLimcarregDiario;
    }

    public int getVariacaoEntrega() {
        return variacaoEntrega;
    }

    public void setVariacaoEntrega(int variacaoEntrega) {
        this.variacaoEntrega = variacaoEntrega;
    }

    public BigDecimal getVrLimCarregDiario() {
        return vrLimCarregDiario;
    }

    public void setVrLimCarregDiario(BigDecimal vrLimCarregDiario) {
        this.vrLimCarregDiario = vrLimCarregDiario;
    }

    public BigDecimal getPercDifToleraReceb() {
        return percDifToleraReceb;
    }

    public void setPercDifToleraReceb(BigDecimal percDifToleraReceb) {
        this.percDifToleraReceb = percDifToleraReceb;
    }

}
