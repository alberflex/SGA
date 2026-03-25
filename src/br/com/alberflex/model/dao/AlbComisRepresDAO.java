/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package br.com.alberflex.model.dao;

import br.com.alberflex.model.dto.AlbComisRepres;

/**
 * @author icorrea
 * @since 10/06/2020
 * @version 1.0
 */
public class AlbComisRepresDAO {
    
    public AlbComisRepres getComisRepres(String codEmpresa, int codRepres1, int codRepres2) {
        AlbComisRepres toReturn = null;
        String sql = " SELECT CR.COD_EMPRESA, CR.COD_REPRES_1, CR.COD_REPRES_2, CR.PERC_COMIS "
                + "    FROM   CANAL_VENDA CV, ALB_COMIS_REPRES CR "
                + "    WHERE  CV.COD_NIVEL_2 = CR.COD_REPRES_1 "
                + "    AND    CV.COD_NIVEL_3 = CR.COD_REPRES_2 "
                + "    AND    CR.COD_EMPRESA = ? "
                + "    AND    CR.COD_REPRES_1 = ? "
                + "    AND    CR.COD_REPRES_2 = ? ";

        return toReturn;
    }
    
}
