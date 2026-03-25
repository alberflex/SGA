/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package br.com.alberflex.model.bo;

import API.sysVariaveis;
import br.com.alberflex.model.dao.ManProcessoItemDAO;
import br.com.alberflex.model.dao.ManRetornoParametroDAO;
import br.com.alberflex.model.dto.ManProcessoItem;
import br.com.alberflex.model.dto.ManRetornoParametro;
import java.sql.SQLException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * @author icorrea
 * @since 31/01/2020
 * @version 1.0
 */
public class ManProcessoItemBO extends ManProcessoBO {

    private final ManProcessoItemDAO daoManProcItem = new ManProcessoItemDAO();
    private List<ManProcessoItem> manProcessosItem;
    
    public boolean cadastrar() {
        for (ManProcessoItem manProcessoItem : manProcessosItem) {
            try {
                con.setAutoCommit(false);
                long seqProcesso = super.getManSequencia(manProcessoItem.getEmpresa());
                if (seqProcesso > -1) {
                    manProcessoItem.setSeqProcesso(seqProcesso);
                    if (daoManProcItem.inserir(con, manProcessoItem)) {
                        ManRetornoParametro manRetParam = new ManRetornoParametro(sysVariaveis.getSessionId(), super.PARAMETRO_MAN);
                        if (new ManRetornoParametroDAO().excluir(con, manRetParam)) {
                            con.commit();
                        } else {
                            con.rollback();
                        }
                    } else {
                        erros += "Erro ao cadastrar processo de produção - Seq. operação: " + manProcessoItem.getSeqOperacao() + "!\n";
                    }
                }
            } catch (SQLException ex) {
                erros += " - " + ex.getMessage();
                Logger.getLogger(ItemBO.class.getName()).log(Level.SEVERE, null, ex);
            } catch (Throwable ex) {
                erros += " - " + ex.getMessage();
                Logger.getLogger(ItemBO.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
        boolean cadastrado = (erros.trim().isEmpty());
        return cadastrado;
    }

    public void setManProcessosItem(List<ManProcessoItem> manProcessosItem) {
        this.manProcessosItem = manProcessosItem;
    }
    
}
