/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package br.com.alberflex.model.bo;

import API.sysVariaveis;
import br.com.alberflex.model.dao.ManProcessoDAO;
import br.com.alberflex.model.dao.ManRetornoParametroDAO;
import br.com.alberflex.dba.DataBase;
import br.com.alberflex.model.dto.ManProcesso;
import br.com.alberflex.model.dto.ManRetornoParametro;
import java.sql.Connection;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * @author icorrea
 * @since 31/01/2020
 * @version 1.0
 */
public class ManProcessoBO {

    protected String erros = "";
    protected final Connection con = DataBase.getConexao();
    private ManProcesso manProcesso;
    private final ManProcessoDAO daoManProcesso = new ManProcessoDAO();
    protected final String PARAMETRO_MAN = "man_seq_processo";
    
    protected long getManSequencia(String codEmpresa){
        
        long seqProcesso = -1;
        try {
            
            con.setAutoCommit(false);
            manProcesso = daoManProcesso.getUltimaSeqProcesso(con, codEmpresa);
            seqProcesso = manProcesso.getManProcessoItem().getSeqProcesso();
            if (manProcesso.getManProcessoAlternativo().getSeqProcesso() > seqProcesso) {
                seqProcesso = manProcesso.getManProcessoAlternativo().getSeqProcesso();
            }
            if (manProcesso.getManProcessoPrototipo().getSeqProcesso() > seqProcesso) {
                seqProcesso = manProcesso.getManProcessoPrototipo().getSeqProcesso();
            }
            
            Connection conTmp = DataBase.getConexao();
            conTmp.setAutoCommit(false);
            seqProcesso++;
            String valParametro = String.valueOf(seqProcesso + ",0000000");
            ManRetornoParametro manRetParam = new ManRetornoParametro(sysVariaveis.getSessionId(), PARAMETRO_MAN, valParametro);
            if (new ManRetornoParametroDAO().inserir(conTmp, manRetParam)) {
                conTmp.commit();
            } else {
                conTmp.rollback();
            }
            
        } catch (Throwable ex) {
            seqProcesso = -1;
            erros += ex.getMessage() + "\n";
            Logger.getLogger(ManProcessoBO.class.getName()).log(Level.SEVERE, null, ex);
        }
        
        return seqProcesso;
        
    }

    public String getErros() {
        return erros;
    }
    
}
