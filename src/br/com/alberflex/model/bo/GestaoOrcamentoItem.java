package br.com.alberflex.model.bo;

import br.com.alberflex.model.dao.ItemProdutoDAO;
import br.com.alberflex.model.dto.OrcamentoItem;
import br.com.alberflex.model.enumeracao.Grades;
import br.com.alberflex.model.exception.NegocioException;
import java.io.IOException;
import java.math.BigDecimal;
import java.sql.SQLException;

/**
 * @author Israel Murat Corrêa
 * @since  14/10/2020
 * Classe de negócios, referente à classe ...model.dto.OrcamentoItem
 */
public class GestaoOrcamentoItem {
    
    public void definirPropriedadesItem(OrcamentoItem itemOrcamento) 
            throws IOException, ClassNotFoundException, SQLException {
            
        ItemProdutoBO boItemProd = new ItemProdutoBO();

        // Define se o item é válido
        boItemProd.validarItemFixo(itemOrcamento.getItem());    

        // Busca opções de grade do item.
        boItemProd.adicionarOpcoesGrade(itemOrcamento.getItem());

        // Valida grades inseridas no item.
        boItemProd.validarGrade(itemOrcamento.getItem(), Grades.GRADE_1);
        boItemProd.validarGrade(itemOrcamento.getItem(), Grades.GRADE_2);
        boItemProd.validarGrade(itemOrcamento.getItem(), Grades.GRADE_3);
        boItemProd.validarGrade(itemOrcamento.getItem(), Grades.GRADE_4);
        boItemProd.validarGrade(itemOrcamento.getItem(), Grades.GRADE_5);

        // Adiciona descricao completa no item
        itemOrcamento.getItem().setDescricaoCompleta(new ItemProdutoDAO().buscarDescricaoCompletaProduto(itemOrcamento.getItem()));
        
    }
    
    public void definirRegrasExportacaoItem(OrcamentoItem item) throws NegocioException {
        validarItemOrcamento(item);
        if (item.getAgrupamento() != null) {
            // Qtd. Agrup. será sempre 1, regra definida pelo setor Arquitetura.
            item.getAgrupamento().setQtdAgrup(BigDecimal.ONE);
        }
    }
    
    private void validarItemOrcamento(OrcamentoItem item) throws NegocioException {
        String erros = "";
        if (!item.getItem().isItemValido()) {
            erros += "Item + " + item.getItem().getProduto() + " inválido!\n";
        } else {
            if (!item.getItem().isValidaGrade1()) {
                erros += "Item " + item.getItem().getProduto() + ": Grade 1 inválida!\n";
            }
            if (!item.getItem().isValidaGrade2()) {
                erros += "Item " + item.getItem().getProduto() + ": Grade 2 inválida!\n";
            }
            if (!item.getItem().isValidaGrade3()) {
                erros += "Item " + item.getItem().getProduto() + ": Grade 3 inválida!\n";
            }
            if (!item.getItem().isValidaGrade4()) {
                erros += "Item " + item.getItem().getProduto() + ": Grade 4 inválida!\n";
            }
            if (!item.getItem().isValidaGrade5()) {
                erros += "Item " + item.getItem().getProduto() + ": Grade 5 inválida!\n";
            }
        }
        if (item.getQtdItem() == null || item.getQtdItem().compareTo(BigDecimal.ZERO) <= 0) {
            erros += "Item " + item.getItem().getProduto() + ": Quantidade dever ser maior que 0!\n";
        }
        if (!erros.trim().isEmpty()) {
            throw new NegocioException(erros);
        }
    }
    
}
