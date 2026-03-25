/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package br.com.alberflex.model.dto;

/**
 *
 * @author ppereira
 */
public class CadastroRegiaoCidadeDTO {
  private int id_reg_cid;
  private String cod_regiao;
  private String den_regiao;
  private String uf;
  private String cod_cidade;
  private String den_cidade;

    public int getId_reg_cid() {
        return id_reg_cid;
    }

    public void setId_reg_cid(int id_reg_cid) {
        this.id_reg_cid = id_reg_cid;
    }
    
    public String getCod_regiao() {
        return cod_regiao;
    }

    public void setCod_regiao(String cod_regiao) {
        this.cod_regiao = cod_regiao;
    }

    public String getDen_regiao() {
        return den_regiao;
    }

    public void setDen_regiao(String den_regiao) {
        this.den_regiao = den_regiao;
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

    public String getUf() {
        return uf;
    }

    public void setUf(String uf) {
        this.uf = uf;
    }
  
    
}
