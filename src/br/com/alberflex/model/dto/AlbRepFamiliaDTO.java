/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package br.com.alberflex.model.dto;

/**
 *AlbRepFamiliaDTO
 * @author ppereira
 */
public class AlbRepFamiliaDTO {
 
    String cod_empresa;
    String cod_repres;
    String raz_social;
    String cod_familia;
    
    String cod_vendedor;
    String cod_nat_oper;
    String perc_comis;
    
    String tabela;
    
    String cod_usuario;
    String nom_usuario;
    String num_list_preco;

    public String getCod_usuario() {
        return cod_usuario;
    }

    public void setCod_usuario(String cod_usuario) {
        this.cod_usuario = cod_usuario;
    }

    public String getNom_usuario() {
        return nom_usuario;
    }

    public void setNom_usuario(String nom_usuario) {
        this.nom_usuario = nom_usuario;
    }

    public String getNum_list_preco() {
        return num_list_preco;
    }

    public void setNum_list_preco(String num_list_preco) {
        this.num_list_preco = num_list_preco;
    }

    
    
    public String getTabela() {
        return tabela;
    }

    public void setTabela(String tabela) {
        this.tabela = tabela;
    }
    
    

    public String getCod_vendedor() {
        return cod_vendedor;
    }

    public void setCod_vendedor(String cod_vendedor) {
        this.cod_vendedor = cod_vendedor;
    }

    public String getCod_nat_oper() {
        return cod_nat_oper;
    }

    public void setCod_nat_oper(String cod_nat_oper) {
        this.cod_nat_oper = cod_nat_oper;
    }

    public String getPerc_comis() {
        return perc_comis;
    }

    public void setPerc_comis(String perc_comis) {
        this.perc_comis = perc_comis;
    }
    
    
    

    public String getCod_empresa() {
        return cod_empresa;
    }

    public void setCod_empresa(String cod_empresa) {
        this.cod_empresa = cod_empresa;
    }

    public String getCod_repres() {
        return cod_repres;
    }

    public void setCod_repres(String cod_repres) {
        this.cod_repres = cod_repres;
    }

    public String getRaz_social() {
        return raz_social;
    }

    public void setRaz_social(String raz_social) {
        this.raz_social = raz_social;
    }

    public String getCod_familia() {
        return cod_familia;
    }

    public void setCod_familia(String cod_familia) {
        this.cod_familia = cod_familia;
    }
    
    
    
}
