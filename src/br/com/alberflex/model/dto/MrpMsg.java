/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package br.com.alberflex.model.dto;

import java.sql.Date;

/**
 *
 * @author tsutilo
 */
public class MrpMsg {

    private static final long serialVersionUID = 1L;
    private String cod_empresa;
    private int num_nivel;
    private Date dat_erro;
    private String hora_erro;
    private String cod_item;
    private String num_docum;
    private Date dat_docum;
    private int qtd_item;
    private String msg_erro;

    /**
     * Construtor padrão
     *
     * @author tsutilo
     * @version 1.0
     */

   public MrpMsg(){

   }

    public String getCod_empresa() {
        return cod_empresa;
    }

    public void setCod_empresa(String cod_empresa) {
        this.cod_empresa = cod_empresa;
    }

    public String getCod_item() {
        return cod_item;
    }

    public void setCod_item(String cod_item) {
        this.cod_item = cod_item;
    }

    public Date getDat_docum() {
        return dat_docum;
    }

    public void setDat_docum(Date dat_docum) {
        this.dat_docum = dat_docum;
    }

    public Date getDat_erro() {
        return dat_erro;
    }

    public void setDat_erro(Date dat_erro) {
        this.dat_erro = dat_erro;
    }

    public String getHora_erro() {
        return hora_erro;
    }

    public void setHora_erro(String hora_erro) {
        this.hora_erro = hora_erro;
    }

    public String getMsg_erro() {
        return msg_erro;
    }

    public void setMsg_erro(String msg_erro) {
        this.msg_erro = msg_erro;
    }

    public String getNum_docum() {
        return num_docum;
    }

    public void setNum_docum(String num_docum) {
        this.num_docum = num_docum;
    }

    public int getNum_nivel() {
        return num_nivel;
    }

    public void setNum_nivel(int num_nivel) {
        this.num_nivel = num_nivel;
    }

    public int getQtd_item() {
        return qtd_item;
    }

    public void setQtd_item(int qtd_item) {
        this.qtd_item = qtd_item;
    }

   

}
