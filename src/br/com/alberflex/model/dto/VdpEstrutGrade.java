package br.com.alberflex.model.dto;

import java.math.BigDecimal;

/**
 * Representa a entidada da Estrutura VDP -> tabela LOGIX.VDP_ESTRUT_GRADE
 * @author Israel Murat Corrêa
 * @since 12/11/2020
 */
public class VdpEstrutGrade {
    
    protected Empresa empresa; 
    protected Item item; 
    protected AlbGrade grade1; 
    protected AlbGrade grade2;
    protected AlbGrade grade3; 
    protected AlbGrade grade4; 
    protected AlbGrade grade5;
    protected Item itemComponente; 
    protected AlbGrade gradeComponente1; 
    protected AlbGrade gradeComponente2;
    protected AlbGrade gradeComponente3; 
    protected AlbGrade gradeComponente4; 
    protected AlbGrade gradeComponente5;
    protected BigDecimal qtdNecessaria;

    public VdpEstrutGrade() {
    }

    public VdpEstrutGrade(Empresa empresa, Item item) {
        this.empresa = empresa;
        this.item = item;
    }

    public VdpEstrutGrade(Empresa empresa, Item item, AlbGrade grade1, 
            AlbGrade grade2, AlbGrade grade3, AlbGrade grade4, AlbGrade grade5) {
        this.empresa = empresa;
        this.item = item;
        this.grade1 = grade1;
        this.grade2 = grade2;
        this.grade3 = grade3;
        this.grade4 = grade4;
        this.grade5 = grade5;
    }

    public Empresa getEmpresa() {
        return empresa;
    }

    public void setEmpresa(Empresa empresa) {
        this.empresa = empresa;
    }

    public Item getItem() {
        return item;
    }

    public void setItem(Item item) {
        this.item = item;
    }

    public AlbGrade getGrade1() {
        return grade1;
    }

    public void setGrade1(AlbGrade grade1) {
        this.grade1 = grade1;
    }

    public AlbGrade getGrade2() {
        return grade2;
    }

    public void setGrade2(AlbGrade grade2) {
        this.grade2 = grade2;
    }

    public AlbGrade getGrade3() {
        return grade3;
    }

    public void setGrade3(AlbGrade grade3) {
        this.grade3 = grade3;
    }

    public AlbGrade getGrade4() {
        return grade4;
    }

    public void setGrade4(AlbGrade grade4) {
        this.grade4 = grade4;
    }

    public AlbGrade getGrade5() {
        return grade5;
    }

    public void setGrade5(AlbGrade grade5) {
        this.grade5 = grade5;
    }

    public Item getItemComponente() {
        return itemComponente;
    }

    public void setItemComponente(Item itemComponente) {
        this.itemComponente = itemComponente;
    }

    public AlbGrade getGradeComponente1() {
        return gradeComponente1;
    }

    public void setGradeComponente1(AlbGrade gradeComponente1) {
        this.gradeComponente1 = gradeComponente1;
    }

    public AlbGrade getGradeComponente2() {
        return gradeComponente2;
    }

    public void setGradeComponente2(AlbGrade gradeComponente2) {
        this.gradeComponente2 = gradeComponente2;
    }

    public AlbGrade getGradeComponente3() {
        return gradeComponente3;
    }

    public void setGradeComponente3(AlbGrade gradeComponente3) {
        this.gradeComponente3 = gradeComponente3;
    }

    public AlbGrade getGradeComponente4() {
        return gradeComponente4;
    }

    public void setGradeComponente4(AlbGrade gradeComponente4) {
        this.gradeComponente4 = gradeComponente4;
    }

    public AlbGrade getGradeComponente5() {
        return gradeComponente5;
    }

    public void setGradeComponente5(AlbGrade gradeComponente5) {
        this.gradeComponente5 = gradeComponente5;
    }

    public BigDecimal getQtdNecessaria() {
        return qtdNecessaria;
    }

    public void setQtdNecessaria(BigDecimal qtdNecessaria) {
        this.qtdNecessaria = qtdNecessaria;
    }
    
}