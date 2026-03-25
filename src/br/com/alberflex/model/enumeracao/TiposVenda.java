package br.com.alberflex.model.enumeracao;

/**
 * Enum dos tipos de venda com os códigos das Finalidades de cada tipo 
 * @author Israel Murat Corrêa
 * @since 27/10/2020
 */
public enum TiposVenda {
    
    REVENDA(1),
    VENDA_DIRETA(2);
    
    private final int finalidade;

    private TiposVenda(int finalidade) {
        this.finalidade = finalidade;
    }

    public int getFinalidade() {
        return finalidade;
    }
    
}
