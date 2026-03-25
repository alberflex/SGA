package br.com.alberflex.model.bo;

import br.com.alberflex.model.dao.ItemCtrGradeDAO;
import br.com.alberflex.model.dto.AlbGrade;
import br.com.alberflex.model.dto.ItemCtrGrade;
import br.com.alberflex.model.dto.ItemProduto;
import br.com.alberflex.model.enumeracao.Grades;
import java.io.IOException;
import java.sql.SQLException;
import java.util.LinkedList;
import java.util.List;

/**
 * @author Israel Murat Corrêa
 * @since  14/10/2020
 * Classe de negócios, referente à classe ...model.dto.ItemProduto
 */
public class ItemProdutoBO extends ItemBO {
    
    public void adicionarOpcoesGrade(ItemProduto itemProduto) throws ClassNotFoundException, SQLException, IOException {
        
        List<AlbGrade> grades1 = new LinkedList<>();
        List<AlbGrade> grades2 = new LinkedList<>();
        List<AlbGrade> grades3 = new LinkedList<>();
        List<AlbGrade> grades4 = new LinkedList<>();
        List<AlbGrade> grades5 = new LinkedList<>();
        
        // Buscar grades do item
        ItemCtrGrade ctrlItemGrade = new ItemCtrGradeDAO().buscar(itemProduto);
        if (ctrlItemGrade != null) {
            AlbGradeBO boAlbGrade = new AlbGradeBO();
            if (ctrlItemGrade.getGrade1() != null)
                grades1 = boAlbGrade.buscarGradesAlberflex(ctrlItemGrade.getItem(), ctrlItemGrade.getGrade1());
            if (ctrlItemGrade.getGrade2() != null)
                grades2 = boAlbGrade.buscarGradesAlberflex(ctrlItemGrade.getItem(), ctrlItemGrade.getGrade2());
            if (ctrlItemGrade.getGrade3() != null)
                grades3 = boAlbGrade.buscarGradesAlberflex(ctrlItemGrade.getItem(), ctrlItemGrade.getGrade3());
            if (ctrlItemGrade.getGrade4() != null)
                grades4 = boAlbGrade.buscarGradesAlberflex(ctrlItemGrade.getItem(), ctrlItemGrade.getGrade4());
            if (ctrlItemGrade.getGrade5() != null)
                grades5 = boAlbGrade.buscarGradesAlberflex(ctrlItemGrade.getItem(), ctrlItemGrade.getGrade5());
        }
        
        itemProduto.setOpcoesGrade1(grades1);
        itemProduto.setOpcoesGrade2(grades2);
        itemProduto.setOpcoesGrade3(grades3);
        itemProduto.setOpcoesGrade4(grades4);
        itemProduto.setOpcoesGrade5(grades5);
        
    }
    
    /**
     * @param itemProduto - item que deseja validar à grade
     * @param grade - do tipo Enum -> Grades: recebe à referência da grade que deseja validar.
     */
    public void validarGrade(ItemProduto itemProduto, Grades grade) {
        
        switch (grade) {
            case GRADE_1:
                itemProduto.setValidaGrade1(this.processarValidacaoGrade(itemProduto.getGrade1(), itemProduto.getOpcoesGrade1()));
                break;
            case GRADE_2:
                itemProduto.setValidaGrade2(this.processarValidacaoGrade(itemProduto.getGrade2(), itemProduto.getOpcoesGrade2()));
                break;
            case GRADE_3:
                itemProduto.setValidaGrade3(this.processarValidacaoGrade(itemProduto.getGrade3(), itemProduto.getOpcoesGrade3()));
                break;
            case GRADE_4:
                itemProduto.setValidaGrade4(this.processarValidacaoGrade(itemProduto.getGrade4(), itemProduto.getOpcoesGrade4()));
                break;
            case GRADE_5:
                itemProduto.setValidaGrade5(this.processarValidacaoGrade(itemProduto.getGrade5(), itemProduto.getOpcoesGrade5()));
                break;
            default:
                break;
        }
        
    }
    
    private boolean processarValidacaoGrade(AlbGrade albGrade, List<AlbGrade> opcoesGrade) {
        boolean gradeValida = false;
        if (albGrade != null && opcoesGrade != null && !opcoesGrade.isEmpty()) {
            for (AlbGrade g : opcoesGrade) {
                if (albGrade.getCodGrade().trim().equals(g.getCodGrade().trim())) {
                    gradeValida = true;
                    break;
                }
            }
        } else if ((albGrade == null || albGrade.getCodGrade().trim().isEmpty()) 
                && (opcoesGrade == null || opcoesGrade.isEmpty())) {
            gradeValida = true;
        }
        return gradeValida;
    }
    
}
