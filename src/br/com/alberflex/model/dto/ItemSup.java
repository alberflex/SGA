/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package br.com.alberflex.model.dto;

import java.math.BigDecimal;
import java.util.Date;

/**
 *
 * @author azullo
 * @version 2.0
 * @update 24/01/2020 - icorrea
 */
public class ItemSup extends Item {
    
    private String iesItemIso9000; 
    private String iesRateioCompra; 
    private int gruCtrDesp;
    private int codProgr; 
    private int codComprador; 
    private String codCor; 
    private int codTamanho;
    private String codLocalReceb; 
    private String numConta; 
    private Date datEspecif; 
    private Date datAtualizEsp;     
    private BigDecimal qtdLoteMinimo;
    private BigDecimal qtdLoteMaximo;
    private BigDecimal qtdLoteMultiplo;
    private BigDecimal qtdLoteEconomic; 
    private BigDecimal qtdPtPedid; 
    private BigDecimal qtdEstoqSeg;
    private BigDecimal qtdEstoqMax; 
    private String iesListaPtPed; 
    private int qtdDiasEstSeg;
    private int qtdDiasEstMax; 
    private int qtdMesesMedia; 
    private int vidUtil;
    private int tmpNecessarPPed; 
    private int tmpNecessarFabr; 
    private int tmpTranspor;
    private int tmpInspecao; 
    private int tmpNecessarCont; 
    private int tmpReposicEmerg;
    private Date datCompraFutura; 
    private BigDecimal preUnitUltCompr; 
    private String iesTipIncidIpi;
    private String iesTipIncidIcms; 
    private String codFiscal; 
    private int codTipDespesa;
    private String iesFreqEntrega;
    private ItemSupCompl itemSupCompl;
    
    public ItemSup() {
    }

    public ItemSup(Empresa empresa, String codItem) {
        super(empresa, codItem);
    }

    public ItemSup(Empresa empresa, String codItem, String iesItemIso9000, String iesRateioCompra, 
            int gruCtrDesp, int codProgr, int codComprador, String codCor, int codTamanho, 
            String codLocalReceb, String numConta, Date datEspecif, Date datAtualizEsp, 
            BigDecimal qtdLoteMinimo, BigDecimal qtdLoteMaximo, BigDecimal qtdLoteMultiplo, 
            BigDecimal qtdLoteEconomic, BigDecimal qtdPtPedid, BigDecimal qtdEstoqSeg, 
            BigDecimal qtdEstoqMax, String iesListaPtPed, int qtdDiasEstSeg, int qtdDiasEstMax, int qtdMesesMedia, 
            int vidUtil, int tmpNecessarPPed, int tmpNecessarFabr, int tmpTranspor, int tmpInspecao, int tmpNecessarCont, 
            int tmpReposicEmerg, Date datCompraFutura, BigDecimal preUnitUltCompr, String iesTipIncidIpi, String iesTipIncidIcms, 
            String codFiscal, int codTipDespesa, String iesFreqEntrega) {
        
        super(empresa, codItem);
        this.iesItemIso9000 = iesItemIso9000;
        this.iesRateioCompra = iesRateioCompra;
        this.gruCtrDesp = gruCtrDesp;
        this.codProgr = codProgr;
        this.codComprador = codComprador;
        this.codCor = codCor;
        this.codTamanho = codTamanho;
        this.codLocalReceb = codLocalReceb;
        this.numConta = numConta;
        this.datEspecif = datEspecif;
        this.datAtualizEsp = datAtualizEsp;
        this.qtdLoteMinimo = qtdLoteMinimo;
        this.qtdLoteMaximo = qtdLoteMaximo;
        this.qtdLoteMultiplo = qtdLoteMultiplo;
        this.qtdLoteEconomic = qtdLoteEconomic;
        this.qtdPtPedid = qtdPtPedid;
        this.qtdEstoqSeg = qtdEstoqSeg;
        this.qtdEstoqMax = qtdEstoqMax;
        this.iesListaPtPed = iesListaPtPed;
        this.qtdDiasEstSeg = qtdDiasEstSeg;
        this.qtdDiasEstMax = qtdDiasEstMax;
        this.qtdMesesMedia = qtdMesesMedia;
        this.vidUtil = vidUtil;
        this.tmpNecessarPPed = tmpNecessarPPed;
        this.tmpNecessarFabr = tmpNecessarFabr;
        this.tmpTranspor = tmpTranspor;
        this.tmpInspecao = tmpInspecao;
        this.tmpNecessarCont = tmpNecessarCont;
        this.tmpReposicEmerg = tmpReposicEmerg;
        this.datCompraFutura = datCompraFutura;
        this.preUnitUltCompr = preUnitUltCompr;
        this.iesTipIncidIpi = iesTipIncidIpi;
        this.iesTipIncidIcms = iesTipIncidIcms;
        this.codFiscal = codFiscal;
        this.codTipDespesa = codTipDespesa;
        this.iesFreqEntrega = iesFreqEntrega;
        
    }
    
    public String getIesItemIso9000() {
        return iesItemIso9000;
    }

    public void setIesItemIso9000(String iesItemIso9000) {
        this.iesItemIso9000 = iesItemIso9000;
    }

    public String getIesRateioCompra() {
        return iesRateioCompra;
    }

    public void setIesRateioCompra(String iesRateioCompra) {
        this.iesRateioCompra = iesRateioCompra;
    }

    public int getGruCtrDesp() {
        return gruCtrDesp;
    }

    public void setGruCtrDesp(int gruCtrDesp) {
        this.gruCtrDesp = gruCtrDesp;
    }

    public int getCodProgr() {
        return codProgr;
    }

    public void setCodProgr(int codProgr) {
        this.codProgr = codProgr;
    }

    public int getCodComprador() {
        return codComprador;
    }

    public void setCodComprador(int codComprador) {
        this.codComprador = codComprador;
    }

    public String getCodCor() {
        return codCor;
    }

    public void setCodCor(String codCor) {
        this.codCor = codCor;
    }

    public int getCodTamanho() {
        return codTamanho;
    }

    public void setCodTamanho(int codTamanho) {
        this.codTamanho = codTamanho;
    }

    public String getCodLocalReceb() {
        return codLocalReceb;
    }

    public void setCodLocalReceb(String codLocalReceb) {
        this.codLocalReceb = codLocalReceb;
    }

    public String getNumConta() {
        return numConta;
    }

    public void setNumConta(String numConta) {
        this.numConta = numConta;
    }

    public Date getDatEspecif() {
        return datEspecif;
    }

    public void setDatEspecif(Date datEspecif) {
        this.datEspecif = datEspecif;
    }

    public Date getDatAtualizEsp() {
        return datAtualizEsp;
    }

    public void setDatAtualizEsp(Date datAtualizEsp) {
        this.datAtualizEsp = datAtualizEsp;
    }

    public BigDecimal getQtdLoteMinimo() {
        return qtdLoteMinimo;
    }

    public void setQtdLoteMinimo(BigDecimal qtdLoteMinimo) {
        this.qtdLoteMinimo = qtdLoteMinimo;
    }

    public BigDecimal getQtdLoteMaximo() {
        return qtdLoteMaximo;
    }

    public void setQtdLoteMaximo(BigDecimal qtdLoteMaximo) {
        this.qtdLoteMaximo = qtdLoteMaximo;
    }

    public BigDecimal getQtdLoteMultiplo() {
        return qtdLoteMultiplo;
    }

    public void setQtdLoteMultiplo(BigDecimal qtdLoteMultiplo) {
        this.qtdLoteMultiplo = qtdLoteMultiplo;
    }

    public BigDecimal getQtdLoteEconomic() {
        return qtdLoteEconomic;
    }

    public void setQtdLoteEconomic(BigDecimal qtdLoteEconomic) {
        this.qtdLoteEconomic = qtdLoteEconomic;
    }

    public BigDecimal getQtdPtPedid() {
        return qtdPtPedid;
    }

    public void setQtdPtPedid(BigDecimal qtdPtPedid) {
        this.qtdPtPedid = qtdPtPedid;
    }

    public BigDecimal getQtdEstoqSeg() {
        return qtdEstoqSeg;
    }

    public void setQtdEstoqSeg(BigDecimal qtdEstoqSeg) {
        this.qtdEstoqSeg = qtdEstoqSeg;
    }

    public BigDecimal getQtdEstoqMax() {
        return qtdEstoqMax;
    }

    public void setQtdEstoqMax(BigDecimal qtdEstoqMax) {
        this.qtdEstoqMax = qtdEstoqMax;
    }

    public String getIesListaPtPed() {
        return iesListaPtPed;
    }

    public void setIesListaPtPed(String iesListaPtPed) {
        this.iesListaPtPed = iesListaPtPed;
    }

    public int getQtdDiasEstSeg() {
        return qtdDiasEstSeg;
    }

    public void setQtdDiasEstSeg(int qtdDiasEstSeg) {
        this.qtdDiasEstSeg = qtdDiasEstSeg;
    }

    public int getQtdDiasEstMax() {
        return qtdDiasEstMax;
    }

    public void setQtdDiasEstMax(int qtdDiasEstMax) {
        this.qtdDiasEstMax = qtdDiasEstMax;
    }

    public int getQtdMesesMedia() {
        return qtdMesesMedia;
    }

    public void setQtdMesesMedia(int qtdMesesMedia) {
        this.qtdMesesMedia = qtdMesesMedia;
    }

    public int getVidUtil() {
        return vidUtil;
    }

    public void setVidUtil(int vidUtil) {
        this.vidUtil = vidUtil;
    }

    public int getTmpNecessarPPed() {
        return tmpNecessarPPed;
    }

    public void setTmpNecessarPPed(int tmpNecessarPPed) {
        this.tmpNecessarPPed = tmpNecessarPPed;
    }

    public int getTmpNecessarFabr() {
        return tmpNecessarFabr;
    }

    public void setTmpNecessarFabr(int tmpNecessarFabr) {
        this.tmpNecessarFabr = tmpNecessarFabr;
    }

    public int getTmpTranspor() {
        return tmpTranspor;
    }

    public void setTmpTranspor(int tmpTranspor) {
        this.tmpTranspor = tmpTranspor;
    }

    public int getTmpInspecao() {
        return tmpInspecao;
    }

    public void setTmpInspecao(int tmpInspecao) {
        this.tmpInspecao = tmpInspecao;
    }

    public int getTmpNecessarCont() {
        return tmpNecessarCont;
    }

    public void setTmpNecessarCont(int tmpNecessarCont) {
        this.tmpNecessarCont = tmpNecessarCont;
    }

    public int getTmpReposicEmerg() {
        return tmpReposicEmerg;
    }

    public void setTmpReposicEmerg(int tmpReposicEmerg) {
        this.tmpReposicEmerg = tmpReposicEmerg;
    }

    public Date getDatCompraFutura() {
        return datCompraFutura;
    }

    public void setDatCompraFutura(Date datCompraFutura) {
        this.datCompraFutura = datCompraFutura;
    }

    public BigDecimal getPreUnitUltCompr() {
        return preUnitUltCompr;
    }

    public void setPreUnitUltCompr(BigDecimal preUnitUltCompr) {
        this.preUnitUltCompr = preUnitUltCompr;
    }

    public String getIesTipIncidIpi() {
        return iesTipIncidIpi;
    }

    public void setIesTipIncidIpi(String iesTipIncidIpi) {
        this.iesTipIncidIpi = iesTipIncidIpi;
    }

    public String getIesTipIncidIcms() {
        return iesTipIncidIcms;
    }

    public void setIesTipIncidIcms(String iesTipIncidIcms) {
        this.iesTipIncidIcms = iesTipIncidIcms;
    }

    public String getCodFiscal() {
        return codFiscal;
    }

    public void setCodFiscal(String codFiscal) {
        this.codFiscal = codFiscal;
    }

    public int getCodTipDespesa() {
        return codTipDespesa;
    }

    public void setCodTipDespesa(int codTipDespesa) {
        this.codTipDespesa = codTipDespesa;
    }

    public String getIesFreqEntrega() {
        return iesFreqEntrega;
    }

    public void setIesFreqEntrega(String iesFreqEntrega) {
        this.iesFreqEntrega = iesFreqEntrega;
    }

    public ItemSupCompl getItemSupCompl() {
        return itemSupCompl;
    }

    public void setItemSupCompl(ItemSupCompl itemSupCompl) {
        this.itemSupCompl = itemSupCompl;
    }
    
}
