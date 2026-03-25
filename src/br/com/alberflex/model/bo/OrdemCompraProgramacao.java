/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package br.com.alberflex.model.bo;

import br.com.alberflex.model.dto.ProgOrdemSup;
import java.text.SimpleDateFormat;
import java.util.List;

/**
 * Programações de Ordens de Compra
 * @author Israel Murat Corrêa
 * @since 19/03/2019
 * @version 1.0
 */
public class OrdemCompraProgramacao extends OrdemCompra {
    
    protected ProgOrdemSup dtoProg = new ProgOrdemSup();

    public String getProgramacaoEntrega() {
        
        String toReturn = "";
        List<ProgOrdemSup> lstProg = (List<ProgOrdemSup>) super.getDaoOrdemSup().getProgOrdemSup(super.getNumOrdemCompra(), 0, true);
        if (lstProg != null) {
            for (int i = 0; i < lstProg.size(); i++) {
                dtoProg = lstProg.get(i);
                if (i == 0) {
                    toReturn = "Qtd. solic.: " + dtoProg.getQtdSolic().toString().replace(".", ",") + " --> " 
                            + new SimpleDateFormat("dd/MM/yyyy").format(dtoProg.getDataEntrega());
                } else {
                    toReturn += " | " + "Qtd. solic.: " + dtoProg.getQtdSolic().toString().replace(".", ",") + " --> " 
                            + new SimpleDateFormat("dd/MM/yyyy").format(dtoProg.getDataEntrega());
                }
            }
        }
        
        return toReturn;
        
    }
    
}
