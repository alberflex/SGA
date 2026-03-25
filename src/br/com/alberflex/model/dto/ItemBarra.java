/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package br.com.alberflex.model.dto;

import java.math.BigDecimal;

/**
 * Referente a tabela ITEM_BARRA
 * @author icorrea
 * @since 24/01/2020
 * @version 1.0
 */
public class ItemBarra extends Item {
    
    private long codItemBarraSer;
    private long codItemBarraDig; 
    private BigDecimal reservado01;
    private BigDecimal reservado02; 
    private String reservado03;
    private String reservado04;
    
    public ItemBarra() {
    }

    public ItemBarra(Empresa empresa, String codItem) {
        super(empresa, codItem);
    }

    public ItemBarra(Empresa empresa, String codItem, long codItemBarraDig, 
            BigDecimal reservado01, BigDecimal reservado02, String reservado03, String reservado04) {
        super(empresa, codItem);
        this.codItemBarraDig = codItemBarraDig;
        this.reservado01 = reservado01;
        this.reservado02 = reservado02;
        this.reservado03 = reservado03;
        this.reservado04 = reservado04;
    }
    
    

    public long getCodItemBarraSer() {
        return codItemBarraSer;
    }

    public void setCodItemBarraSer(long codItemBarraSer) {
        this.codItemBarraSer = codItemBarraSer;
    }

    public long getCodItemBarraDig() {
        return codItemBarraDig;
    }

    public void setCodItemBarraDig(long codItemBarraDig) {
        this.codItemBarraDig = codItemBarraDig;
    }

    public BigDecimal getReservado01() {
        return reservado01;
    }

    public void setReservado01(BigDecimal reservado01) {
        this.reservado01 = reservado01;
    }

    public BigDecimal getReservado02() {
        return reservado02;
    }

    public void setReservado02(BigDecimal reservado02) {
        this.reservado02 = reservado02;
    }

    public String getReservado03() {
        return reservado03;
    }

    public void setReservado03(String reservado03) {
        this.reservado03 = reservado03;
    }

    public String getReservado04() {
        return reservado04;
    }

    public void setReservado04(String reservado04) {
        this.reservado04 = reservado04;
    }
    
}
