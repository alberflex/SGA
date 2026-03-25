package br.com.alberflex.model.dto;

import java.math.BigDecimal;

/**
 *
 * @author ppereira
 */
public class CadastroCubagemPesoDTO {
    private String codItem;
    private String codGrade1;
    private String codGrade2;
    private String codGrade3;
    private String codGrade4;
    private String codGrade5;
    private BigDecimal cubagem;
    private BigDecimal peso;

    public String getCodItem() {
        return codItem;
    }

    public void setCodItem(String codItem) {
        this.codItem = codItem;
    }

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

    public BigDecimal getCubagem() {
        return cubagem;
    }

    public void setCubagem(BigDecimal cubagem) {
        this.cubagem = cubagem;
    }

    public BigDecimal getPeso() {
        return peso;
    }

    public void setPeso(BigDecimal peso) {
        this.peso = peso;
    }
    
    
    
}
