/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package br.com.alberflex.model.dto;

import java.time.LocalDate;
import java.util.Date;

/**
 *
 * @author ppereira
 */
public class AlbLiberacaoCarregamentoDTO {

    private String cod_empresa;
    private int num_pedido;
    private String ies_sit_pedido;
    private String num_pedido_repres;
    private String nom_cliente;
    private LocalDate prz_entrega;
    private int cod_repres;
    private String raz_social;
    private int cod_nat_oper;
    private String den_cidade;
    private String cod_uni_feder;
    private String tipo_item;
    private String versao_atual;
    private String aprovado;
    private String aprova_financ;
    private String rev_fin_user;
    private String tip_lock;
    private String cod_familia;
    private String aprova_exped;
    private LocalDate dat_unlock;
    private String usu_aprova_exped;
    private String dat_aprova_exped;
    private String motivo_lock;
    private String motivo_unlock;
    private LocalDate data_prev;
    private LocalDate data_entrega;
    private String obs;
    private String carro;
    private String data;
    private String ies_frete;
    private String cod_cliente;
    private String cod_tip_cli;
    private String previsaoCarregamento;
    private String DataProducao;

//      private int qtd_pecas_solic;
//      private int qtd_pecas_cancel;
//      private int qtd_pecas_atend;
    public String getCod_tip_cli() {
        return cod_tip_cli;
    }

    public void setCod_tip_cli(String cod_tip_cli) {
        this.cod_tip_cli = cod_tip_cli;
    }

    public String getCod_cliente() {
        return cod_cliente;
    }

    public void setCod_cliente(String cod_cliente) {
        this.cod_cliente = cod_cliente;
    }

    public String getIes_frete() {
        return ies_frete;
    }

    public void setIes_frete(String ies_frete) {
        this.ies_frete = ies_frete;
    }

    public String getData() {
        return data;
    }

    public void setData(String data) {
        this.data = data;
    }

    public String getCarro() {
        return carro;
    }

    public void setCarro(String carro) {
        this.carro = carro;
    }

    public LocalDate getData_entrega() {
        return data_entrega;
    }

    public void setData_entrega(LocalDate data_entrega) {
        this.data_entrega = data_entrega;
    }

    public String getObs() {
        return obs;
    }

    public void setObs(String obs) {
        this.obs = obs;
    }

    public LocalDate getData_prev() {
        return data_prev;
    }

    public void setData_prev(LocalDate data_prev) {
        this.data_prev = data_prev;
    }

    public String getMotivo_unlock() {
        return motivo_unlock;
    }

    public void setMotivo_unlock(String motivo_unlock) {
        this.motivo_unlock = motivo_unlock;
    }

    public String getMotivo_lock() {
        return motivo_lock;
    }

    public void setMotivo_lock(String motivo_lock) {
        this.motivo_lock = motivo_lock;
    }

    public String getDat_aprova_exped() {
        return dat_aprova_exped;
    }

    public void setDat_aprova_exped(String dat_aprova_exped) {
        this.dat_aprova_exped = dat_aprova_exped;
    }

    public LocalDate getDat_unlock() {
        return dat_unlock;
    }

    public void setDat_unlock(LocalDate dat_unlock) {
        this.dat_unlock = dat_unlock;
    }

    public String getUsu_aprova_exped() {
        return usu_aprova_exped;
    }

    public void setUsu_aprova_exped(String usu_aprova_exped) {
        this.usu_aprova_exped = usu_aprova_exped;
    }

    public String getAprova_exped() {
        return aprova_exped;
    }

    public void setAprova_exped(String aprova_exped) {
        this.aprova_exped = aprova_exped;
    }

    public String getCod_familia() {
        return cod_familia;
    }

    public void setCod_familia(String cod_familia) {
        this.cod_familia = cod_familia;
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

    public String getIes_sit_pedido() {
        return ies_sit_pedido;
    }

    public void setIes_sit_pedido(String ies_sit_pedido) {
        this.ies_sit_pedido = ies_sit_pedido;
    }

    public String getNum_pedido_repres() {
        return num_pedido_repres;
    }

    public void setNum_pedido_repres(String num_pedido_repres) {
        this.num_pedido_repres = num_pedido_repres;
    }

    public String getNom_cliente() {
        return nom_cliente;
    }

    public void setNom_cliente(String nom_cliente) {
        this.nom_cliente = nom_cliente;
    }

    public LocalDate getPrz_entrega() {
        return prz_entrega;
    }

    public void setPrz_entrega(LocalDate prz_entrega) {
        this.prz_entrega = prz_entrega;
    }

    public int getCod_repres() {
        return cod_repres;
    }

    public void setCod_repres(int cod_repres) {
        this.cod_repres = cod_repres;
    }

    public String getRaz_social() {
        return raz_social;
    }

    public void setRaz_social(String raz_social) {
        this.raz_social = raz_social;
    }

    public int getCod_nat_oper() {
        return cod_nat_oper;
    }

    public void setCod_nat_oper(int cod_nat_oper) {
        this.cod_nat_oper = cod_nat_oper;
    }

    public String getDen_cidade() {
        return den_cidade;
    }

    public void setDen_cidade(String den_cidade) {
        this.den_cidade = den_cidade;
    }

    public String getCod_uni_feder() {
        return cod_uni_feder;
    }

    public void setCod_uni_feder(String cod_uni_feder) {
        this.cod_uni_feder = cod_uni_feder;
    }

    public String getTipo_item() {
        return tipo_item;
    }

    public void setTipo_item(String tipo_item) {
        this.tipo_item = tipo_item;
    }

    public String getVersao_atual() {
        return versao_atual;
    }

    public void setVersao_atual(String versao_atual) {
        this.versao_atual = versao_atual;
    }

    public String getAprovado() {
        return aprovado;
    }

    public void setAprovado(String aprovado) {
        this.aprovado = aprovado;
    }

    public String getAprova_financ() {
        return aprova_financ;
    }

    public void setAprova_financ(String aprova_financ) {
        this.aprova_financ = aprova_financ;
    }

    public String getTip_lock() {
        return tip_lock;
    }

    public void setTip_lock(String tip_lock) {
        this.tip_lock = tip_lock;
    }

    public String getRev_fin_user() {
        return rev_fin_user;
    }

    public void setRev_fin_user(String rev_fin_user) {
        this.rev_fin_user = rev_fin_user;
    }

    public String getPrevisaoCarregamento() {
        return previsaoCarregamento;
    }

    public void setPrevisaoCarregamento(String previsaoCarregamento) {
        this.previsaoCarregamento = previsaoCarregamento;
    }

    public String getDataProducao() {
        return DataProducao;
    }

    public void setDataProducao(String DataPrevisao) {
        this.DataProducao = DataPrevisao;
    }

}
