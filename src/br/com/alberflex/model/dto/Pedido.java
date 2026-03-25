package br.com.alberflex.model.dto;

import br.com.alberflex.model.dao.PedidoDAO;
import java.io.IOException;
import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author cmestre
 */
public class Pedido {

    // Variáveis
    private String codEmpresa;
    private String numPedido;
    private Cliente cliente;
    private BigDecimal pctComissao;
    private String numPedidoRepres;
    private String datEmisRepres;
    private String codNatOper;
    private String codTranspor;
    private String codConsig;
    private String iesFinalidade;
    private String iesFrete;
    private String iesPreco;
    private String codCndPgto;
    private BigDecimal pctDescFinanc;
    private String iesEmbalPadrao;
    private String iesTipEntrega;
    private String iesAceite;
    private String iesSitPedido;
    private String datPedido;
    private String numPedidoCli;
    private BigDecimal pctDescAdic;
    private int numListPreco;
    private Representante representante;
    private Representante represAdicional;
    private String datAltSit;
    private String datCancel;
    private String codTipVenda;
    private String codMotivoCan;
    private String datUltFatur;
    private String codMoeda;
    private String iesComissao;
    private BigDecimal pctFrete;
    private String codTipCarteira;
    private int numVersaoLista;
    private String codLocalEstoq;
    private String przEntrega;
    private String tipItem;
    private String rma;
    private String przEntregaProd;
    private String observacao;
    private int numVersao;
    private String unidFederativa;
    private String tipo;
    
    // enum
    public enum TipoPedido {BATCH, ONLINE};

    public Pedido() {
    }

    public Pedido(String codEmpresa, String numPedido) {
        this.codEmpresa = codEmpresa;
        this.numPedido = numPedido;
    }
    
    public String getTipoPedido() {
        try {
            PedidoDAO pedidoDAO = new PedidoDAO();
            Pedido pedido = pedidoDAO.getPedido(numPedido, codEmpresa);
            if (pedido.getNumPedido() != null && !pedido.getNumPedido().trim().isEmpty()) {
                return TipoPedido.ONLINE.name();
            }
            pedido = pedidoDAO.getPedidoBatch(Integer.parseInt(numPedido));
            if (pedido.getNumPedido() != null && !pedido.getNumPedido().trim().isEmpty()) {
                return TipoPedido.BATCH.name();
            }
        } catch (SQLException | ClassNotFoundException | IOException ex) {
            Logger.getLogger(Pedido.class.getName()).log(Level.SEVERE, null, ex);
        }
        return "";
    }

    public String getRma() {
        return rma;
    }

    public void setRma(String rma) {
        this.rma = rma;
    }

    public String getPrzEntrega() {
        return przEntrega;
    }

    public void setPrzEntrega(String przEntrega) {
        this.przEntrega = przEntrega;
    }

    public String getTipItem() {
        return tipItem;
    }

    public void setTipItem(String tipItem) {
        this.tipItem = tipItem;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public String getCodCndPgto() {
        return codCndPgto;
    }

    public void setCodCndPgto(String codCndPgto) {
        this.codCndPgto = codCndPgto;
    }

    public String getCodConsig() {
        return codConsig;
    }

    public void setCodConsig(String codConsig) {
        this.codConsig = codConsig;
    }

    public String getCodEmpresa() {
        return codEmpresa;
    }

    public void setCodEmpresa(String codEmpresa) {
        this.codEmpresa = codEmpresa;
    }

    public String getCodLocalEstoq() {
        return codLocalEstoq;
    }

    public void setCodLocalEstoq(String codLocalEstoq) {
        this.codLocalEstoq = codLocalEstoq;
    }

    public String getCodMoeda() {
        return codMoeda;
    }

    public void setCodMoeda(String codMoeda) {
        this.codMoeda = codMoeda;
    }

    public String getCodMotivoCan() {
        return codMotivoCan;
    }

    public void setCodMotivoCan(String codMotivoCan) {
        this.codMotivoCan = codMotivoCan;
    }

    public String getCodNatOper() {
        return codNatOper;
    }

    public void setCodNatOper(String codNatOper) {
        this.codNatOper = codNatOper;
    }

    public Representante getRepresentante() {
        return representante;
    }

    public void setRepresentante(Representante representante) {
        this.representante = representante;
    }

    public Representante getRepresAdicional() {
        return represAdicional;
    }

    public void setRepresAdicional(Representante represAdicional) {
        this.represAdicional = represAdicional;
    }

    public String getCodTipCarteira() {
        return codTipCarteira;
    }

    public void setCodTipCarteira(String codTipCarteira) {
        this.codTipCarteira = codTipCarteira;
    }

    public String getCodTipVenda() {
        return codTipVenda;
    }

    public void setCodTipVenda(String codTipVenda) {
        this.codTipVenda = codTipVenda;
    }

    public String getCodTranspor() {
        return codTranspor;
    }

    public void setCodTranspor(String codTranspor) {
        this.codTranspor = codTranspor;
    }

    public String getDatAltSit() {
        return datAltSit;
    }

    public void setDatAltSit(String datAltSit) {
        this.datAltSit = datAltSit;
    }

    public String getDatCancel() {
        return datCancel;
    }

    public void setDatCancel(String datCancel) {
        this.datCancel = datCancel;
    }

    public String getDatEmisRepres() {
        return datEmisRepres;
    }

    public void setDatEmisRepres(String datEmisRepres) {
        this.datEmisRepres = datEmisRepres;
    }

    public String getDatPedido() {
        return datPedido;
    }

    public void setDatPedido(String datPedido) {
        this.datPedido = datPedido;
    }

    public String getDatUltFatur() {
        return datUltFatur;
    }

    public void setDatUltFatur(String datUltFatur) {
        this.datUltFatur = datUltFatur;
    }

    public String getIesAceite() {
        return iesAceite;
    }

    public void setIesAceite(String iesAceite) {
        this.iesAceite = iesAceite;
    }

    public String getIesComissao() {
        return iesComissao;
    }

    public void setIesComissao(String iesComissao) {
        this.iesComissao = iesComissao;
    }

    public String getIesEmbalPadrao() {
        return iesEmbalPadrao;
    }

    public void setIesEmbalPadrao(String iesEmbalPadrao) {
        this.iesEmbalPadrao = iesEmbalPadrao;
    }

    public String getIesFinalidade() {
        return iesFinalidade;
    }

    public void setIesFinalidade(String iesFinalidade) {
        this.iesFinalidade = iesFinalidade;
    }

    public String getIesFrete() {
        return iesFrete;
    }

    public void setIesFrete(String iesFrete) {
        this.iesFrete = iesFrete;
    }

    public String getIesPreco() {
        return iesPreco;
    }

    public void setIesPreco(String iesPreco) {
        this.iesPreco = iesPreco;
    }

    public String getIesSitPedido() {
        return iesSitPedido;
    }

    public void setIesSitPedido(String iesSitPedido) {
        this.iesSitPedido = iesSitPedido;
    }

    public String getIesTipEntrega() {
        return iesTipEntrega;
    }

    public void setIesTipEntrega(String iesTipEntrega) {
        this.iesTipEntrega = iesTipEntrega;
    }

    public int getNumListPreco() {
        return numListPreco;
    }

    public void setNumListPreco(int numListPreco) {
        this.numListPreco = numListPreco;
    }

    public String getNumPedido() {
        return numPedido;
    }

    public void setNumPedido(String numPedido) {
        this.numPedido = numPedido;
    }

    public String getNumPedidoCli() {
        return numPedidoCli;
    }

    public void setNumPedidoCli(String numPedidoCli) {
        this.numPedidoCli = numPedidoCli;
    }

    public String getNumPedidoRepres() {
        return numPedidoRepres;
    }

    public void setNumPedidoRepres(String numPedidoRepres) {
        this.numPedidoRepres = numPedidoRepres;
    }

    public int getNumVersaoLista() {
        return numVersaoLista;
    }

    public void setNumVersaoLista(int numVersaoLista) {
        this.numVersaoLista = numVersaoLista;
    }

    public BigDecimal getPctComissao() {
        return pctComissao;
    }

    public void setPctComissao(BigDecimal pctComissao) {
        this.pctComissao = pctComissao;
    }

    public BigDecimal getPctDescAdic() {
        return pctDescAdic;
    }

    public void setPctDescAdic(BigDecimal pctDescAdic) {
        this.pctDescAdic = pctDescAdic;
    }

    public BigDecimal getPctDescFinanc() {
        return pctDescFinanc;
    }

    public void setPctDescFinanc(BigDecimal pctDescFinanc) {
        this.pctDescFinanc = pctDescFinanc;
    }

    public BigDecimal getPctFrete() {
        return pctFrete;
    }

    public void setPctFrete(BigDecimal pctFrete) {
        this.pctFrete = pctFrete;
    }

    public String getPrzEntregaProd() {
        return przEntregaProd;
    }

    public void setPrzEntregaProd(String przEntregaProd) {
        this.przEntregaProd = przEntregaProd;
    }

    public String getObservacao() {
        return observacao;
    }

    public void setObservacao(String observacao) {
        this.observacao = observacao;
    }

    public int getNumVersao() {
        return numVersao;
    }

    public void setNumVersao(int numVersao) {
        this.numVersao = numVersao;
    }

    public String getUnidFederativa() {
        return unidFederativa;
    }

    public void setUnidFederativa(String unidFederativa) {
        this.unidFederativa = unidFederativa;
    }

}