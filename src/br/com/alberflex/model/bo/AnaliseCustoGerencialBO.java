package br.com.alberflex.model.bo;

import br.com.alberflex.model.dao.AnaliseCustoGerencialDAO;
import br.com.alberflex.model.dao.AnaliseCustoGerencialTblCustoDAO;
import br.com.alberflex.model.dto.AnaliseCustoGerencial;
import java.math.RoundingMode;

/**
 * Classe de negócio, referente à classe ..model.dto.AnaliseCustoGerencial 
 * @author Israel Murat Corrêa
 * @since 05/11/2020
 */
public class AnaliseCustoGerencialBO {
    
    /**
     * Recalcula a partir das alterações informadas.
     * @param analise
     * @param tipo
     * @return o próprio objeto com os dados recalculados
     */
    public AnaliseCustoGerencial recalcular(AnaliseCustoGerencial analise, AnaliseCustoGerencial.TiposAnalise tipo) {
        // Efetua os cálculos
        analise.setVr_unit(analise.getVr_unit().setScale(6, RoundingMode.HALF_EVEN));
        analise.setVr_total(analise.getQtdNecessaria().multiply(analise.getVr_unit())
                .setScale(2, RoundingMode.HALF_EVEN));
        analise.setVr_final(analise.getVr_total().multiply(analise.getMarkup()).setScale(2, RoundingMode.HALF_EVEN));
        // Atualiza no banco de acordo com o tipo
        switch (tipo) {
            case ENGENHARIA:
                new AnaliseCustoGerencialDAO().updateValores(analise);
                break;
            case CUSTOS:
                new AnaliseCustoGerencialTblCustoDAO().updateValores(analise);
                break;
            default:
                break;
        }
        return analise;
    }
    
}
