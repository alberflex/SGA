/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package br.com.alberflex.model.dto;

import java.math.BigDecimal;

/**
 *
 * @author ppereira
 */
public class ConsultaMontagemDTO {

    private int id_parametro;
    private String cod_empresa;
    private int num_pedido;
    private String num_sequencia;
    private String cod_item;
    private BigDecimal qtd;
    private BigDecimal cubagem;
    private BigDecimal c_total;
    private BigDecimal peso;
    private BigDecimal p_total;
    private BigDecimal valor_und;
    private BigDecimal v_total;
    private String cod_cidade;
    private String den_cidade;
    private String nom_cliente;
    private String den_transpor;
    private String den_cidade2;
    private BigDecimal frete_total;
    private BigDecimal cubagem_toltal;
    private BigDecimal peso_total;
    private BigDecimal valor_total;
    private BigDecimal fixo_1;
    private BigDecimal fixo_2;
    private BigDecimal fixo_3;
    private BigDecimal acada_kg;
    private BigDecimal acada_valor;
    private BigDecimal acima_kg;
    private BigDecimal acima_valor;
    private BigDecimal suframa;
    private BigDecimal v_min;
    private BigDecimal v_max;
    private BigDecimal v_valor;
    private String usuario;
    private String data_cadastro;
    private String data_carregamento;
    private String placa;
    private BigDecimal acada_m3;
    private BigDecimal acada_valor_m3;
    private BigDecimal acada_kg_porc;
    private BigDecimal porc_valor_nf;
    private String text_formula;
    private String obs1;
    private String obs2;
    
    private String id;
    private String cod_usuario;
    private String data;
    private String acao;
    private int qtd_env;

    public int getQtd_env() {
        return qtd_env;
    }

    public void setQtd_env(int qtd_env) {
        this.qtd_env = qtd_env;
    }

    
    
    public String getCod_usuario() {
        return cod_usuario;
    }

    public void setCod_usuario(String cod_usuario) {
        this.cod_usuario = cod_usuario;
    }

    public String getObs1() {
        return obs1;
    }

    public void setObs1(String obs1) {
        this.obs1 = obs1;
    }

    public String getObs2() {
        return obs2;
    }

    public void setObs2(String obs2) {
        this.obs2 = obs2;
    }

    
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getData() {
        return data;
    }

    public void setData(String data) {
        this.data = data;
    }

    public String getAcao() {
        return acao;
    }

    public void setAcao(String acao) {
        this.acao = acao;
    }
    
    
    

    public BigDecimal getAcada_m3() {
        return acada_m3;
    }

    public void setAcada_m3(BigDecimal acada_m3) {
        this.acada_m3 = acada_m3;
    }

    public BigDecimal getAcada_valor_m3() {
        return acada_valor_m3;
    }

    public void setAcada_valor_m3(BigDecimal acada_valor_m3) {
        this.acada_valor_m3 = acada_valor_m3;
    }

    public BigDecimal getAcada_kg_porc() {
        return acada_kg_porc;
    }

    public void setAcada_kg_porc(BigDecimal acada_kg_porc) {
        this.acada_kg_porc = acada_kg_porc;
    }

    public BigDecimal getPorc_valor_nf() {
        return porc_valor_nf;
    }

    public void setPorc_valor_nf(BigDecimal porc_valor_nf) {
        this.porc_valor_nf = porc_valor_nf;
    }

    public String getText_formula() {
        return text_formula;
    }

    public void setText_formula(String text_formula) {
        this.text_formula = text_formula;
    }

    public String getNum_sequencia() {
        return num_sequencia;
    }

    public void setNum_sequencia(String num_sequencia) {
        this.num_sequencia = num_sequencia;
    }

    public String getData_carregamento() {
        return data_carregamento;
    }

    public void setData_carregamento(String data_carregamento) {
        this.data_carregamento = data_carregamento;
    }

    public String getPlaca() {
        return placa;
    }

    public void setPlaca(String placa) {
        this.placa = placa;
    }

    public int getId_parametro() {
        return id_parametro;
    }

    public void setId_parametro(int id_parametro) {
        this.id_parametro = id_parametro;
    }

    public String getCod_empresa() {
        return cod_empresa;
    }

    public void setCod_empresa(String cod_empresa) {
        this.cod_empresa = cod_empresa;
    }

    public int getNum_pedido() {
        return num_pedido;
    }

    public void setNum_pedido(int num_pedido) {
        this.num_pedido = num_pedido;
    }

    public String getCod_item() {
        return cod_item;
    }

    public void setCod_item(String cod_item) {
        this.cod_item = cod_item;
    }

    public BigDecimal getQtd() {
        return qtd;
    }

    public void setQtd(BigDecimal qtd) {
        this.qtd = qtd;
    }

    public BigDecimal getCubagem() {
        return cubagem;
    }

    public void setCubagem(BigDecimal cubagem) {
        this.cubagem = cubagem;
    }

    public BigDecimal getC_total() {
        return c_total;
    }

    public void setC_total(BigDecimal c_total) {
        this.c_total = c_total;
    }

    public BigDecimal getPeso() {
        return peso;
    }

    public void setPeso(BigDecimal peso) {
        this.peso = peso;
    }

    public BigDecimal getP_total() {
        return p_total;
    }

    public void setP_total(BigDecimal p_total) {
        this.p_total = p_total;
    }

    public BigDecimal getValor_und() {
        return valor_und;
    }

    public void setValor_und(BigDecimal valor_und) {
        this.valor_und = valor_und;
    }

    public BigDecimal getV_total() {
        return v_total;
    }

    public void setV_total(BigDecimal v_total) {
        this.v_total = v_total;
    }

    public String getCod_cidade() {
        return cod_cidade;
    }

    public void setCod_cidade(String cod_cidade) {
        this.cod_cidade = cod_cidade;
    }

    public String getDen_cidade() {
        return den_cidade;
    }

    public void setDen_cidade(String den_cidade) {
        this.den_cidade = den_cidade;
    }

    public String getNom_cliente() {
        return nom_cliente;
    }

    public void setNom_cliente(String nom_cliente) {
        this.nom_cliente = nom_cliente;
    }

    public String getDen_transpor() {
        return den_transpor;
    }

    public void setDen_transpor(String den_transpor) {
        this.den_transpor = den_transpor;
    }

    public String getDen_cidade2() {
        return den_cidade2;
    }

    public void setDen_cidade2(String den_cidade2) {
        this.den_cidade2 = den_cidade2;
    }

    public BigDecimal getFrete_total() {
        return frete_total;
    }

    public void setFrete_total(BigDecimal frete_total) {
        this.frete_total = frete_total;
    }

    public BigDecimal getCubagem_toltal() {
        return cubagem_toltal;
    }

    public void setCubagem_toltal(BigDecimal cubagem_toltal) {
        this.cubagem_toltal = cubagem_toltal;
    }

    public BigDecimal getPeso_total() {
        return peso_total;
    }

    public void setPeso_total(BigDecimal peso_total) {
        this.peso_total = peso_total;
    }

    public BigDecimal getValor_total() {
        return valor_total;
    }

    public void setValor_total(BigDecimal valor_total) {
        this.valor_total = valor_total;
    }

    public BigDecimal getFixo_1() {
        return fixo_1;
    }

    public void setFixo_1(BigDecimal fixo_1) {
        this.fixo_1 = fixo_1;
    }

    public BigDecimal getFixo_2() {
        return fixo_2;
    }

    public void setFixo_2(BigDecimal fixo_2) {
        this.fixo_2 = fixo_2;
    }

    public BigDecimal getFixo_3() {
        return fixo_3;
    }

    public void setFixo_3(BigDecimal fixo_3) {
        this.fixo_3 = fixo_3;
    }

    public BigDecimal getAcada_kg() {
        return acada_kg;
    }

    public void setAcada_kg(BigDecimal acada_kg) {
        this.acada_kg = acada_kg;
    }

    public BigDecimal getAcada_valor() {
        return acada_valor;
    }

    public void setAcada_valor(BigDecimal acada_valor) {
        this.acada_valor = acada_valor;
    }

    public BigDecimal getAcima_kg() {
        return acima_kg;
    }

    public void setAcima_kg(BigDecimal acima_kg) {
        this.acima_kg = acima_kg;
    }

    public BigDecimal getAcima_valor() {
        return acima_valor;
    }

    public void setAcima_valor(BigDecimal acima_valor) {
        this.acima_valor = acima_valor;
    }

    public BigDecimal getSuframa() {
        return suframa;
    }

    public void setSuframa(BigDecimal suframa) {
        this.suframa = suframa;
    }

    public BigDecimal getV_min() {
        return v_min;
    }

    public void setV_min(BigDecimal v_min) {
        this.v_min = v_min;
    }

    public BigDecimal getV_max() {
        return v_max;
    }

    public void setV_max(BigDecimal v_max) {
        this.v_max = v_max;
    }

    public BigDecimal getV_valor() {
        return v_valor;
    }

    public void setV_valor(BigDecimal v_valor) {
        this.v_valor = v_valor;
    }

    public String getUsuario() {
        return usuario;
    }

    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }

    public String getData_cadastro() {
        return data_cadastro;
    }

    public void setData_cadastro(String data_cadastro) {
        this.data_cadastro = data_cadastro;
    }

}
