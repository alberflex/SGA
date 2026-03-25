/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package br.com.alberflex.model.dao;

import br.com.alberflex.model.dto.ManProcesso;
import br.com.alberflex.model.dto.ManProcessoAlternativo;
import br.com.alberflex.model.dto.ManProcessoItem;
import br.com.alberflex.model.dto.ManProcessoPrototipo;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 * @author icorrea
 * @since 31/01/2020
 * @version 1.0
 */
public class ManProcessoDAO {
    
    
    
    public ManProcesso getUltimaSeqProcesso(Connection con, String codEmpresa) throws SQLException, Throwable {
        ManProcesso toReturn = new ManProcesso();
        ManProcessoItem manProcItem = new ManProcessoItem();
        ManProcessoAlternativo manProcAlt = new ManProcessoAlternativo();
        ManProcessoPrototipo manProcProt = new ManProcessoPrototipo();
        
        String sql = " SELECT I.SEQ_PROCESSO AS SEQ_PROCESSO_1, NVL(A.SEQ_PROCESSO,0) AS SEQ_PROCESSO_2, "
                + "           NVL(P.SEQ_PROCESSO,0) AS SEQ_PROCESSO_3 "
                + "    FROM   MAN_PROCESSO_ITEM I, MAN_PROCESSO_ALTERNATIVO A, MAN_PROCESSO_PROTOTIPO P "  
                + "    WHERE  I.EMPRESA = A.EMPRESA(+) "
                + "    AND    I.EMPRESA = P.EMPRESA(+) " 
                + "    AND    I.EMPRESA = ? " 
                + "    AND    I.SEQ_PROCESSO = (SELECT MAX(SEQ_PROCESSO) FROM MAN_PROCESSO_ITEM WHERE EMPRESA = I.EMPRESA) "
                + "    AND    NVL(A.SEQ_PROCESSO,0) = (SELECT NVL(MAX(SEQ_PROCESSO),0) FROM MAN_PROCESSO_ALTERNATIVO WHERE EMPRESA = I.EMPRESA) "
                + "    AND    NVL(P.SEQ_PROCESSO,0) = (SELECT NVL(MAX(SEQ_PROCESSO),0) FROM MAN_PROCESSO_PROTOTIPO WHERE EMPRESA = I.EMPRESA) "
                + "    FOR UPDATE ";
        PreparedStatement pstmt = con.prepareStatement(sql);
        pstmt.setString(1, codEmpresa);
        ResultSet rs = pstmt.executeQuery();
        if (rs.next()) {
            manProcItem.setSeqProcesso(rs.getLong("SEQ_PROCESSO_1"));
            manProcAlt.setSeqProcesso(rs.getLong("SEQ_PROCESSO_2"));
            manProcProt.setSeqProcesso(rs.getLong("SEQ_PROCESSO_3"));
        }
        toReturn.setManProcessoItem(manProcItem);
        toReturn.setManProcessoAlternativo(manProcAlt);
        toReturn.setManProcessoPrototipo(manProcProt);
        rs.close();
        pstmt.close();
        return toReturn;
    } 
    
}
