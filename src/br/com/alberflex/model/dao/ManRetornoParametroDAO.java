/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package br.com.alberflex.model.dao;

import br.com.alberflex.model.dto.ManRetornoParametro;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

/**
 * @author icorrea
 * @since 31/01/2020
 * @version 1.0
 */
public class ManRetornoParametroDAO {
    
    public boolean inserir(Connection con, ManRetornoParametro manRetParam) throws SQLException, Throwable {
        String insert = " INSERT INTO MAN_RETORNO_PARAMETRO "
                + "              (NUM_SECAO, PARAMETRO, VAL_PARAMETRO) "
                + "       VALUES (?, ?, ?) ";
        PreparedStatement pstmt = con.prepareStatement(insert);
        int contParam = 1;
        pstmt.setLong(contParam++, manRetParam.getNumSecao());
        pstmt.setString(contParam++, manRetParam.getParametro());
        pstmt.setString(contParam++, manRetParam.getValParametro());
        boolean toReturn = (pstmt.executeUpdate() == 1);
        pstmt.close();
        return toReturn;
    }
    
    public boolean excluir(Connection con, ManRetornoParametro manRetParam) throws SQLException, Throwable {
        String delete = " DELETE FROM MAN_RETORNO_PARAMETRO "
                + "       WHERE  NUM_SECAO = ? "
                + "       AND    PARAMETRO = RPAD(?,30) "; 
        PreparedStatement pstmt = con.prepareStatement(delete);
        int contParam = 1;
        pstmt.setLong(contParam++, manRetParam.getNumSecao());
        pstmt.setString(contParam++, manRetParam.getParametro());
        boolean toReturn = (pstmt.executeUpdate() == 1);
        pstmt.close();
        return toReturn;
    }
    
}
