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
public class CadastroRegiaoDTO {
  private int cod_regiao;
  private String den_regiao;

    public int getCod_regiao() {
        return cod_regiao;
    }

    public void setCod_regiao(int cod_regiao) {
        this.cod_regiao = cod_regiao;
    }

    public String getDen_regiao() {
        return den_regiao;
    }

    public void setDen_regiao(String den_regiao) {
        this.den_regiao = den_regiao;
    }
  

}
