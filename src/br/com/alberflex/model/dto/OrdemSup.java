/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package br.com.alberflex.model.dto;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

/**
 *
 * @author azullo
 */
public class OrdemSup {
      private BigDecimal MediaItem;  
      private String CodItem;
      private int NumOrdem;
      private BigDecimal qtdSolic = BigDecimal.ZERO;
      private BigDecimal qtdRecebida = BigDecimal.ZERO;
      private BigDecimal PreUnitOc;
      private BigDecimal TotalItemOC;
      private String IesVersaoAtualOC;
      private int NumVersao;
      private boolean problema = false;
      private boolean versaoAtual;
      private List<String[]> problemas;
      private List<String> observacoes;
      private Date dataEmissao;
      private Date dataEntrega;
      private int codTipDespesa;
      private int numPedido;
      private String codUnidMedida;
      private BigDecimal fatConverUnid;
      private String iesTipEntrega;
      private Date datOrigem;
      private String codEmpresa;
      private String codFornecedor;
      private ItemFornec itemFornec;
      private Item item;

    public String getIesTipEntrega() {
        return iesTipEntrega;
    }

    public void setIesTipEntrega(String iesTipEntrega) {
        this.iesTipEntrega = iesTipEntrega;
    }

    public BigDecimal getFatConverUnid() {
        return fatConverUnid;
    }

    public void setFatConverUnid(BigDecimal fatConverUnid) {
        this.fatConverUnid = fatConverUnid;
    }

    public String getCodUnidMedida() {
        return codUnidMedida;
    }

    public void setCodUnidMedida(String codUnidMedida) {
        this.codUnidMedida = codUnidMedida;
    }

    public boolean isVersaoAtual() {
        return versaoAtual;
    }

    public void setVersaoAtual(boolean versaoAtual) {
        this.versaoAtual = versaoAtual;
    }

    public BigDecimal getQtdRecebida() {
        return qtdRecebida;
    }

    public void setQtdRecebida(BigDecimal qtdRecebida) {
        this.qtdRecebida = qtdRecebida;
    }

    public Date getDataEntrega() {
        return dataEntrega;
    }

    public int getNumPedido() {
        return numPedido;
    }

    public void setNumPedido(int numPedido) {
        this.numPedido = numPedido;
    }
    
    public void setDataEntrega(Date dataEntrega) {
        this.dataEntrega = dataEntrega;
    }
      
    public int getCodTipDespesa() {
        return codTipDespesa;
    }

    public void setCodTipDespesa(int codTipDespesa) {
        this.codTipDespesa = codTipDespesa;
    }
 
    public boolean isProblema() {
        return problema;
    }

    public void setProblema(boolean problema) {
        this.problema = problema;
    }

    public Date getDataEmissao() {
        return dataEmissao;
    }

    public void setDataEmissao(Date dataEmissao) {
        this.dataEmissao = dataEmissao;
    }

    public List<String[]> getProblemas() {
        return problemas;
    }

    public List<String> getObservacoes() {
        return observacoes;
    }

    public void setObservacoes(List<String> observacoes) {
        this.observacoes = observacoes;
    }
    
    public void setProblemas(List<String[]> problemas) {
        this.problemas = problemas;
    }

    public void addProblemas(String[] problemas) {
        this.problemas.add(problemas);
    }

    public void clearProblemas() {
        this.problemas.clear();
    }
   
    public int getNumVersao() {
        return NumVersao;
    }

    public void setNumVersao(int numVersao) {
        this.NumVersao = numVersao;
    }
    public String getIesVersaoAtualOC() {
        return IesVersaoAtualOC;
    }

    public void setIesVersaoAtualOC(String IesVersaoAtualOC) {
        this.IesVersaoAtualOC = IesVersaoAtualOC;
    }

    public BigDecimal getMediaItem() {
        return MediaItem;
    }

    public void setMediaItem(BigDecimal MediaItem) {
        this.MediaItem = MediaItem;
    }

    public BigDecimal getQtdSolic() {
        return qtdSolic;
    }

    public void setQtdSolic(BigDecimal qtdSolic) {
        this.qtdSolic = qtdSolic;
    }

    public BigDecimal getPreUnitOc() {
        return PreUnitOc;
    }

    public void setPreUnitOc(BigDecimal PreUnitOc) {
        this.PreUnitOc = PreUnitOc;
    }

    public BigDecimal getTotalItemOC_() {
        return TotalItemOC;
    }

    public void setTotalItemOC(BigDecimal TotalItemOC) {
        this.TotalItemOC = TotalItemOC;
    }

    public BigDecimal getQtdSaldo() {
        return qtdSolic.subtract(qtdRecebida);
    }
    
    public String getCodItem() {
        return CodItem;
    }

    public void setCodItem(String codItem) {
        this.CodItem = codItem;
    }
    
    public int getNumOrdem() {
        return NumOrdem;
    }

    public void setNumOrdem(int numOrdem) {
        this.NumOrdem = numOrdem;
    }

    public Date getDatOrigem() {
        return datOrigem;
    }

    public void setDatOrigem(Date datOrigem) {
        this.datOrigem = datOrigem;
    }

    public String getCodEmpresa() {
        return codEmpresa;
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
    
    public ItemFornec getItemFornec() {
        return itemFornec;
    }

    public void setItemFornec(ItemFornec itemFornec) {
        this.itemFornec = itemFornec;
    }

    public Item getItem() {
        return item;
    }

    public void setItem(Item item) {
        this.item = item;
    }
    
}