package br.com.alberflex.model.dto;

import java.math.BigDecimal;

/**
 * Representa a entidada que analisa o estoque de matéria prima comprada.
 * @author Israel Murat Corrêa
 * @since 04/11/2020
 */
public class AnaliseMateriaPrimaComprada extends AnaliseMateriaPrima {
    
    public AnaliseMateriaPrimaComprada() {
    }

    public AnaliseMateriaPrimaComprada(Empresa empresa, ItemSup materiaPrima) {
        super(empresa, materiaPrima);
    }

    public AnaliseMateriaPrimaComprada(Empresa empresa, ItemSup materiaPrimaComprada, 
            Estoque estoque, EstrutGrade estrutGrade, BigDecimal saldoEstoque, 
            BigDecimal saldoNecessidade, BigDecimal qtdNecessaria, BigDecimal saldoTotal) {
        super(empresa, materiaPrimaComprada, estoque, estrutGrade, saldoEstoque, saldoNecessidade, qtdNecessaria, saldoTotal);
    }

    public void setMateriaPrima(ItemSup materiaPrima) {
        this.materiaPrima = materiaPrima;
    }
    
}