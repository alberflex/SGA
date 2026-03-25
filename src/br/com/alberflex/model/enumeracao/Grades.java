package br.com.alberflex.model.enumeracao;

/**
 * @author Israel Murat Corrêa
 * @since  15/10/2020
 * Enum que referencia as grades que são utilizadas nos produtos.
 */
public enum Grades {
    
    GRADE_1(1),
    GRADE_2(2), 
    GRADE_3(3), 
    GRADE_4(4), 
    GRADE_5(5);
    
    private final int numGrade;

    private Grades(int numGrade) {
        this.numGrade = numGrade;
    }

    public int getNumGrade() {
        return numGrade;
    }
    
}
