package br.com.alberflex.model.dto;

import java.math.BigDecimal;
import java.sql.Timestamp;
import java.util.Date;

/**
 * @author Israel Murat Corrêa
 * @since  26/10/2020
 * Referencia a entidade de desconto de revenda por cliente -> tabela LOGIX.ALB_REVENDA_DESC
 */
public class DescontoRevenda {
    
    private Empresa empresa; 
    private Cliente cliente; 
    private BigDecimal desconto; 
    private String versaoAtual;
    private Timestamp dataHoraCadastro; 
    private Usuario usuario;
    
    // enum
    public enum TiposVersao {
        ATUAL("S"), NAO_ATUAL("N");
        private final String abrev;
        private TiposVersao(String abrev) {
            this.abrev = abrev;
        }
        public String getAbrev() {
            return abrev;
        }
    }

    public DescontoRevenda() {
    }

    public DescontoRevenda(Empresa empresa, Cliente cliente) {
        this.empresa = empresa;
        this.cliente = cliente;
    }

    public DescontoRevenda(Empresa empresa, Cliente cliente, BigDecimal desconto, 
            String versaoAtual, Timestamp dataHoraCadastro, Usuario usuario) {
        this.empresa = empresa;
        this.cliente = cliente;
        this.desconto = desconto;
        this.versaoAtual = versaoAtual;
        this.dataHoraCadastro = dataHoraCadastro;
        this.usuario = usuario;
    }

    public Empresa getEmpresa() {
        return empresa;
    }

    public void setEmpresa(Empresa empresa) {
        this.empresa = empresa;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public BigDecimal getDesconto() {
        return desconto;
    }

    public void setDesconto(BigDecimal desconto) {
        this.desconto = desconto;
    }

    public String getVersaoAtual() {
        return versaoAtual;
    }

    public void setVersaoAtual(String versaoAtual) {
        this.versaoAtual = versaoAtual;
    }

    public Timestamp getDataHoraCadastro() {
        return dataHoraCadastro;
    }

    public void setDataHoraCadastro(Timestamp dataHoraCadastro) {
        this.dataHoraCadastro = dataHoraCadastro;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }
    
}