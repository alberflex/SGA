/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package br.com.alberflex.model.dto;

import java.sql.Timestamp;
import java.util.List;

/**
 * Referente a tabela ALB_REVERSAO_PEDIDOS
 * @author icorrea
 * @since 13/01/2020
 * @version 1.0
 */
public class AlbReversaoPedidos extends Pedido {
    
    private String tipoReversao;
    private int numVersao;
    private String versaoAtual;
    private String operCalculo;
    private String motivo;
    private String usuSolic;
    private Timestamp datSolic;
    private String aprovado;
    private String usuAprov;
    private Timestamp datAprov;
    private String log;
    private AlbComisControle comisControle;
    private AlbComisCalculo comisCalculo;
    private AlbComisAltera comisAltera;
    private Usuario usuario;
    private List<PedDuplicata> listPedDuplicata;
    private String NomCliente;

    public String getNomCliente() {
        return NomCliente;
    }

    public void setNomCliente(String NomCliente) {
        this.NomCliente = NomCliente;
    }
    
    

    public String getTipoReversao() {
        return tipoReversao;
    }

    public void setTipoReversao(String tipoReversao) {
        this.tipoReversao = tipoReversao;
    }
    
    public String getOperCalculo() {
        return operCalculo;
    }

    public void setOperCalculo(String operCalculo) {
        this.operCalculo = operCalculo;
    }

    @Override
    public int getNumVersao() {
        return numVersao;
    }

    @Override
    public void setNumVersao(int numVersao) {
        this.numVersao = numVersao;
    }

    public String getVersaoAtual() {
        return versaoAtual;
    }

    public void setVersaoAtual(String versaoAtual) {
        this.versaoAtual = versaoAtual;
    }

    public String getMotivo() {
        return motivo;
    }

    public void setMotivo(String motivo) {
        this.motivo = motivo;
    }

    public String getUsuSolic() {
        return usuSolic;
    }

    public void setUsuSolic(String usuSolic) {
        this.usuSolic = usuSolic;
    }

    public Timestamp getDatSolic() {
        return datSolic;
    }

    public void setDatSolic(Timestamp datSolic) {
        this.datSolic = datSolic;
    }

    public String getAprovado() {
        return aprovado;
    }

    public void setAprovado(String aprovado) {
        this.aprovado = aprovado;
    }

    public String getUsuAprov() {
        return usuAprov;
    }

    public void setUsuAprov(String usuAprov) {
        this.usuAprov = usuAprov;
    }

    public Timestamp getDatAprov() {
        return datAprov;
    }

    public void setDatAprov(Timestamp datAprov) {
        this.datAprov = datAprov;
    }

    public String getLog() {
        return log;
    }

    public void setLog(String log) {
        this.log = log;
    }

    public AlbComisControle getComisControle() {
        return comisControle;
    }

    public void setComisControle(AlbComisControle comisControle) {
        this.comisControle = comisControle;
    }

    public AlbComisCalculo getComisCalculo() {
        return comisCalculo;
    }

    public void setComisCalculo(AlbComisCalculo comisCalculo) {
        this.comisCalculo = comisCalculo;
    }

    public AlbComisAltera getComisAltera() {
        return comisAltera;
    }

    public void setComisAltera(AlbComisAltera comisAltera) {
        this.comisAltera = comisAltera;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

    public List<PedDuplicata> getListPedDuplicata() {
        return listPedDuplicata;
    }

    public void setListPedDuplicata(List<PedDuplicata> listPedDuplicata) {
        this.listPedDuplicata = listPedDuplicata;
    }
    
}
