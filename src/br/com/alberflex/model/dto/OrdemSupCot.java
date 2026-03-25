package br.com.alberflex.model.dto;

import java.math.BigDecimal;
import java.util.Date;

public class OrdemSupCot {

    private String codEmpresa;
    private String codFornecedor;
    private String nomFornecedor;
    private int numCotacao;
    private int numVersao;
    private boolean versaoAtual;
    private int numOC;
    private String codUsuario;
    private Date datCotacao;
    private String codItem;
    private BigDecimal preUnitBase;
    private BigDecimal pctIPI;
    private BigDecimal valICMS;
    private String codUnidMed;
    private Date datCadastro;
    private String horCadastro;
    private Date datValidadeIni;
    private Date datValidadeFim;
    private BigDecimal preUnitLiquido;
    private int codCndPgto;
    private int codModEmbar;
    private String desCndPgto;

    public String getDesCndPgto() {
        return desCndPgto;
    }

    public void setDesCndPgto(String desCndPgto) {
        this.desCndPgto = desCndPgto;
    }

    public int getCodCndPgto() {
        return codCndPgto;
    }

    public void setCodCndPgto(int codCndPgto) {
        this.codCndPgto = codCndPgto;
    }

    public int getCodModEmbar() {
        return codModEmbar;
    }

    public void setCodModEmbar(int codModEmbar) {
        this.codModEmbar = codModEmbar;
    }

    
    public String getCodEmpresa() {
        return codEmpresa;
    }

    public BigDecimal getPreUnitLiquido() {
        return preUnitLiquido;
    }

    public void setPreUnitLiquido(BigDecimal preUnitLiquido) {
        this.preUnitLiquido = preUnitLiquido;
    }
    
    public void setCodEmpresa(String codEmpresa) {
        this.codEmpresa = codEmpresa;
    }

    public String getCodFornecedor() {
        return codFornecedor;
    }

    public void setCodFornecedor(String codFornecedor) {
        this.codFornecedor = codFornecedor;
    }

    public String getNomFornecedor() {
        return nomFornecedor;
    }

    public void setNomFornecedor(String nomFornecedor) {
        this.nomFornecedor = nomFornecedor;
    }

    public int getNumCotacao() {
        return numCotacao;
    }

    public void setNumCotacao(int numCotacao) {
        this.numCotacao = numCotacao;
    }

    public int getNumVersao() {
        return numVersao;
    }

    public void setNumVersao(int numVersao) {
        this.numVersao = numVersao;
    }

    public boolean isVersaoAtual() {
        return versaoAtual;
    }

    public void setVersaoAtual(boolean versaoAtual) {
        this.versaoAtual = versaoAtual;
    }

    public int getNumOC() {
        return numOC;
    }

    public void setNumOC(int numOC) {
        this.numOC = numOC;
    }

    public String getCodUsuario() {
        return codUsuario;
    }

    public void setCodUsuario(String codUsuario) {
        this.codUsuario = codUsuario;
    }

    public Date getDatCotacao() {
        return datCotacao;
    }

    public void setDatCotacao(Date datCotacao) {
        this.datCotacao = datCotacao;
    }

    public String getCodItem() {
        return codItem;
    }

    public void setCodItem(String codItem) {
        this.codItem = codItem;
    }

    public BigDecimal getPreUnitBase() {
        return preUnitBase;
    }

    public void setPreUnitBase(BigDecimal preUnitBase) {
        this.preUnitBase = preUnitBase;
    }

    public BigDecimal getPctIPI() {
        return pctIPI;
    }

    public void setPctIPI(BigDecimal pctIPI) {
        this.pctIPI = pctIPI;
    }

    public BigDecimal getValICMS() {
        return valICMS;
    }

    public void setValICMS(BigDecimal valICMS) {
        this.valICMS = valICMS;
    }

    public String getCodUnidMed() {
        return codUnidMed;
    }

    public void setCodUnidMed(String codUnidMed) {
        this.codUnidMed = codUnidMed;
    }

    public Date getDatCadastro() {
        return datCadastro;
    }

    public void setDatCadastro(Date datCadastro) {
        this.datCadastro = datCadastro;
    }

    public String getHorCadastro() {
        return horCadastro;
    }

    public void setHorCadastro(String horCadastro) {
        this.horCadastro = horCadastro;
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
    
}
