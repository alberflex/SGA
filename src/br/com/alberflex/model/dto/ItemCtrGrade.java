/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package br.com.alberflex.model.dto;

/**
 * @author Israel Murat Corrêa
 * @since  09/10/2020
 * Referencia à tabela LOGIX.ITEM_CTR_GRADE
 */
public class ItemCtrGrade {
    
    protected Empresa empresa;
    protected Familia familia;
    protected Item item;
    protected Grade grade1;
    protected Grade grade2;
    protected Grade grade3;
    protected Grade grade4;
    protected Grade grade5;

    public Empresa getEmpresa() {
        return empresa;
    }

    public void setEmpresa(Empresa empresa) {
        this.empresa = empresa;
    }

    public Familia getFamilia() {
        return familia;
    }

    public void setFamilia(Familia familia) {
        this.familia = familia;
    }

    public Item getItem() {
        return item;
    }

    public void setItem(Item item) {
        this.item = item;
    }

    public Grade getGrade1() {
        return grade1;
    }

    public void setGrade1(Grade grade1) {
        this.grade1 = grade1;
    }

    public Grade getGrade2() {
        return grade2;
    }

    public void setGrade2(Grade grade2) {
        this.grade2 = grade2;
    }

    public Grade getGrade3() {
        return grade3;
    }

    public void setGrade3(Grade grade3) {
        this.grade3 = grade3;
    }

    public Grade getGrade4() {
        return grade4;
    }

    public void setGrade4(Grade grade4) {
        this.grade4 = grade4;
    }

    public Grade getGrade5() {
        return grade5;
    }

    public void setGrade5(Grade grade5) {
        this.grade5 = grade5;
    }
    
}
