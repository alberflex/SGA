/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package br.com.alberflex.model.dto;

import java.util.Date;

/**
 *
 * @author tsutilo
 */
public class ControleOrdensProducao {

    private String cod_empresa;
    private int num_pedido;
    private Date dat_proces;

    public ControleOrdensProducao() {
    }

    
    public String getCod_empresa() {
        return cod_empresa;
    }

    public void setCod_empresa(String cod_empresa) {
        this.cod_empresa = cod_empresa;
    }

    public Date getDat_proces() {
        return dat_proces;
    }

    public void setDat_proces(Date dat_proces) {
        this.dat_proces = dat_proces;
    }

    public int getNum_pedido() {
        return num_pedido;
    }

    public void setNum_pedido(int num_pedido) {
        this.num_pedido = num_pedido;
    }


}
