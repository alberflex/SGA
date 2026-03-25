/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package br.com.alberflex.model.dto;

/**
 *
 * @author icorrea
 * Criada em 11/02/2019
 * 
 */

public class PedItensGrade extends PedItens {
    
    private String codGrade1;
    private String codGrade2;
    private String codGrade3;
    private String codGrade4;
    private String codGrade5;
    private String descItemGrade;
    private String codItemGrade;

    public String getCodGrade1() {
        return codGrade1;
    }

    public void setCodGrade1(String codGrade1) {
        this.codGrade1 = codGrade1;
    }

    public String getCodGrade2() {
        return codGrade2;
    }

    public void setCodGrade2(String codGrade2) {
        this.codGrade2 = codGrade2;
    }

    public String getCodGrade3() {
        return codGrade3;
    }

    public void setCodGrade3(String codGrade3) {
        this.codGrade3 = codGrade3;
    }

    public String getCodGrade4() {
        return codGrade4;
    }

    public void setCodGrade4(String codGrade4) {
        this.codGrade4 = codGrade4;
    }

    public String getCodGrade5() {
        return codGrade5;
    }

    public void setCodGrade5(String codGrade5) {
        this.codGrade5 = codGrade5;
    }

    public String getDescItemGrade() {
        return descItemGrade;
    }

    public void setDescItemGrade(String descItemGrade) {
        this.descItemGrade = descItemGrade;
    }

    public String getCodItemGrade() {
        return codItemGrade;
    }

    public void setCodItemGrade(String codItemGrade) {
        this.codItemGrade = codItemGrade;
    }
    
}
