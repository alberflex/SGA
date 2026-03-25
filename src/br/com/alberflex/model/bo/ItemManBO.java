/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package br.com.alberflex.model.bo;

import br.com.alberflex.model.dao.ItemManDAO;
import br.com.alberflex.model.dao.ManItemComplDAO;
import br.com.alberflex.model.dto.ItemMan;
import br.com.alberflex.model.dto.ManItemCompl;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * @author icorrea
 * @since 04/02/2020
 * @version 1.0
 */
public class ItemManBO extends ItemBO {

    private final ItemManDAO daoItemMan = new ItemManDAO();
    private ItemMan itemMan;

    public ItemManBO() {
    }
    
    public ItemManBO(ItemMan itemMan) {
        this.itemMan = itemMan;
    }
    
    public boolean cadastrar() {
        try {
            if (this.validar()) {
                if (daoItemMan.inserirItemMan(con, itemMan)) {
                    ManItemCompl compl = itemMan.getManItemCompl();
                    if (compl instanceof ManItemCompl) {
                        if (!new ManItemComplDAO().inserirManItemCompl(con, compl)) {
                            erros += " - Erro ao inserir na tabela MAN_ITEM_COMPL!\n";
                        }
                    }
                } else {
                    erros += " - Erro ao inserir na tabela ITEM_MAN!\n";
                }
            }
        } catch (SQLException ex) {
            erros += " - " + ex.getMessage() + "\n";
            Logger.getLogger(ItemManBO.class.getName()).log(Level.SEVERE, null, ex);
        } catch (Throwable ex) {
            erros += " - " + ex.getMessage() + "\n";
            Logger.getLogger(ItemManBO.class.getName()).log(Level.SEVERE, null, ex);
        }
        boolean cadastrado = (erros.trim().isEmpty());
        return cadastrado;
    }
    
    private boolean validar() {
        String errosItem = "";
        if (itemMan.getCodLocalProd() == null || itemMan.getCodLocalProd().trim().isEmpty()) {
            errosItem += "Local de produção do item " + itemMan.getCodItem().trim() + " deve ser informado!\n";
        }
        if (itemMan.getIesSofreBaixa() == null || itemMan.getIesSofreBaixa().trim().isEmpty() 
                || (!itemMan.getIesSofreBaixa().trim().equals("S") && !itemMan.getIesSofreBaixa().trim().equals("N"))) {
            errosItem += "Item " + itemMan.getCodItem().trim() + " deve ser informado se sofre baixa, com S ou N!\n";
        }
        boolean validado = (errosItem.trim().isEmpty());
        this.erros += errosItem;
        return validado;
    }
    
    public String getErros() {
        return erros;
    }

    public boolean isProcessado() {
        return processado;
    }
    
}
