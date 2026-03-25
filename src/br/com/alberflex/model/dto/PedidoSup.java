/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package br.com.alberflex.model.dto;
import java.math.BigDecimal;
import java.util.Date;
import java.util.LinkedList;
import java.util.List;
/**
 *
 * @author azullo
 */
public class PedidoSup {
    
    private String CodEmpresa;
    private int NumPedido;
    private int codModEmbarque;
    private int NumVersaoPedido;
    private int CondPgtoPedido;
    private String DescPgtoPedido;
    private int CodCompPedido; //código comprador
    private String DescCompPedido; //descrição comprador
    private String CodFornecedorPedido;
    private String RazaoSocialFornec;
    private Date DataEmisPedido;
    private BigDecimal TotalPedido;
    private BigDecimal MediaFornecedor;
    private BigDecimal SaldoEstoque;
    private String CodLocalEstoque;
    private BigDecimal QtdNecessaria;
    private int MesNecessidade;
    private int AnoNecessidade;
    private boolean problema = false;
    private List<String> problemas = new LinkedList<String>();
    private List<OrdemSup> itens = new LinkedList<OrdemSup>();
    private String nomAprovador;
    private Date datAprovacao;
    private int numVersaoGrade;
    private String CodNivelAutorid;
    private String AprovCodNivelAutorid;
    private String AprovPermissao;
    private int AprovNumPedido;
    private int codMoeda;
    private int manutFrota;
    private int manutInd;
    private int montagem;
    private int refeitorio;
    private int demaisPed;
    private int beneficiados;
    private String iesVersaoAtual;
    private int numOC;
    private String codItem;
    private String denItem;
    private BigDecimal preUnitOC;
    private BigDecimal origPreUnitOC;
    private Moeda moeda;

    public int getCodMoeda() {
        return codMoeda;
    }

    public void setCodMoeda(int codMoeda) {
        this.codMoeda = codMoeda;
    }

    public int getNumVersaoGrade() {
        return numVersaoGrade;
    }

    public void setNumVersaoGrade(int numVersaoGrade) {
        this.numVersaoGrade = numVersaoGrade;
    }
    
    public String getNomAprovador() {
        return nomAprovador;
    }

    public void setNomAprovador(String nomAprovador) {
        this.nomAprovador = nomAprovador;
    }

    public Date getDatAprovacao() {
        return datAprovacao;
    }

    public void setDatAprovacao(Date datAprovacao) {
        this.datAprovacao = datAprovacao;
    }
    
    public List<OrdemSup> getItens() {
        return itens;
    }

    public void setItens(List<OrdemSup> itens) {
        this.itens = itens;
    }
    
    public boolean isProblema() {
        return problema;
    }

    public void setProblema(boolean existeProblema) {
        this.problema = existeProblema;
    }

    public int getCodModEmbarque() {
        return codModEmbarque;
    }

    public void setCodModEmbarque(int codModEmbarque) {
        this.codModEmbarque = codModEmbarque;
    }

    
    public List<String> getProblemas() {
        return problemas;
    }


    public void setProblemas(List<String> problemas) {
        this.problemas = problemas;
    }

    public void addProblema(String textoProblema) {
        this.problemas.add(textoProblema);
    }

    public void clearProblemas() {
        this.problemas.clear();
    }
    

    public int getMesNecessidade() {
        return MesNecessidade;
    }

    public void setMesNecessidade(int MesNecessidade) {
        this.MesNecessidade = MesNecessidade;
    }

    public int getAnoNecessidade() {
        return AnoNecessidade;
    }

    public void setAnoNecessidade(int AnoNecessidade) {
        this.AnoNecessidade = AnoNecessidade;
    }
    
    public String getCodLocalEstoque() {
        return CodLocalEstoque;
    }

    public void setCodLocalEstoque(String CodLocalEstoque) {
        this.CodLocalEstoque = CodLocalEstoque;
    }

    public int getCondPgtoPedido() {
        return CondPgtoPedido;
    }

    public void setCondPgtoPedido(int CondPgtoPedido) {
        this.CondPgtoPedido = CondPgtoPedido;
    }

    public BigDecimal getTotalPedido() {
        return TotalPedido;
    }

    public void setTotalPedido(BigDecimal TotalPedido) {
        this.TotalPedido = TotalPedido;
    }

    public BigDecimal getMediaFornecedor() {
        return MediaFornecedor;
    }

    public void setMediaFornecedor(BigDecimal MediaFornecedor) {
        this.MediaFornecedor = MediaFornecedor;
    }

    public BigDecimal getSaldoEstoque() {
        return SaldoEstoque;
    }

    public void setSaldoEstoque(BigDecimal SaldoEstoque) {
        this.SaldoEstoque = SaldoEstoque;
    }

    public BigDecimal getQtdNecessaria() {
        return QtdNecessaria;
    }

    public void setQtdNecessaria(BigDecimal QtdNecessaria) {
        this.QtdNecessaria = QtdNecessaria;
    }

    public String getDescPgtoPedido() {
        return DescPgtoPedido;
    }

    public void setDescPgtoPedido(String DescPgtoPedido) {
        this.DescPgtoPedido = DescPgtoPedido;
    }

    public int getCodCompPedido() {
        return CodCompPedido;
    }

    public void setCodCompPedido(int CodCompPedido) {
        this.CodCompPedido = CodCompPedido;
    }

    public String getDescCompPedido() {
        return DescCompPedido;
    }

    public void setDescCompPedido(String DescCompPedido) {
        this.DescCompPedido = DescCompPedido;
    }

    public String getCodFornecedorPedido() {
        return CodFornecedorPedido;
    }

    public void setCodFornecedorPedido(String CodFornecedorPedido) {
        this.CodFornecedorPedido = CodFornecedorPedido;
    }

    public String getRazaoSocialFornec() {
        return RazaoSocialFornec;
    }

    public void setRazaoSocialFornec(String RazaoSocialFornec) {
        this.RazaoSocialFornec = RazaoSocialFornec;
    }

    public String getCodEmpresa() {
        return CodEmpresa;
    }

    public void setCodEmpresa(String codEmpresa) {
        this.CodEmpresa = codEmpresa;
    }

    public int getNumPedido() {
        return NumPedido;
    }

    public void setNumPedido(int numPedido) {
        this.NumPedido = numPedido;
    }

    public int getNumVersaoPedido() {
        return NumVersaoPedido;
    }

    public void setNumVersaoPedido(int numVersaoPedido) {
        this.NumVersaoPedido = numVersaoPedido;
    }


    public Date getDataEmisPedido() {
        return DataEmisPedido;
    }

    public void setDataEmisPedido(Date DataEmisPedido) {
        this.DataEmisPedido = DataEmisPedido;
    }

    public int getManutFrota() {
        return manutFrota;
    }

    public void setManutFrota(int manutFrota) {
        this.manutFrota = manutFrota;
    }

    public int getManutInd() {
        return manutInd;
    }

    public void setManutInd(int manutInd) {
        this.manutInd = manutInd;
    }

    public int getMontagem() {
        return montagem;
    }

    public void setMontagem(int montagem) {
        this.montagem = montagem;
    }

    public int getRefeitorio() {
        return refeitorio;
    }

    public void setRefeitorio(int refeitorio) {
        this.refeitorio = refeitorio;
    }

    public int getDemaisPed() {
        return demaisPed;
    }

    public void setDemaisPed(int demaisPed) {
        this.demaisPed = demaisPed;
    }
    
    public int getBeneficiados() {
        return beneficiados;
    }

    public void setBeneficiados(int beneficiados) {
        this.beneficiados = beneficiados;
    }

    public String getAprovCodNivelAutorid() {
        return AprovCodNivelAutorid;
    }

    public void setAprovCodNivelAutorid(String AprovCodNivelAutorid) {
        this.AprovCodNivelAutorid = AprovCodNivelAutorid;
    }

    public int getAprovNumPedido() {
        return AprovNumPedido;
    }

    public void setAprovNumPedido(int AprovNumPedido) {
        this.AprovNumPedido = AprovNumPedido;
    }

    public String getAprovPermissao() {
        return AprovPermissao;
    }

    public void setAprovPermissao(String AprovPermissao) {
        this.AprovPermissao = AprovPermissao;
    }

    public String getCodNivelAutorid() {
        return CodNivelAutorid;
    }

    public void setCodNivelAutorid(String CodNivelAutorid) {
        this.CodNivelAutorid = CodNivelAutorid;
    }

    public String getIesVersaoAtual() {
        return iesVersaoAtual;
    }

    public void setIesVersaoAtual(String iesVersaoAtual) {
        this.iesVersaoAtual = iesVersaoAtual;
    }

    public int getNumOC() {
        return numOC;
    }

    public void setNumOC(int numOC) {
        this.numOC = numOC;
    }

    public String getCodItem() {
        return codItem;
    }

    public void setCodItem(String codItem) {
        this.codItem = codItem;
    }

    public String getDenItem() {
        return denItem;
    }

    public void setDenItem(String denItem) {
        this.denItem = denItem;
    }

    public BigDecimal getPreUnitOC() {
        return preUnitOC;
    }

    public void setPreUnitOC(BigDecimal preUnitOC) {
        this.preUnitOC = preUnitOC;
    }

    public BigDecimal getOrigPreUnitOC() {
        return origPreUnitOC;
    }

    public void setOrigPreUnitOC(BigDecimal origPreUnitOC) {
        this.origPreUnitOC = origPreUnitOC;
    }

    public Moeda getMoeda() {
        return moeda;
    }

    public void setMoeda(Moeda moeda) {
        this.moeda = moeda;
    }
    
}
