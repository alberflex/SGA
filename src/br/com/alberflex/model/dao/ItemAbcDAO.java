/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package br.com.alberflex.model.dao;

import br.com.alberflex.dba.DataBase;
import br.com.alberflex.model.dto.Empresa;
import br.com.alberflex.model.dto.ItemAbc;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 * @author icorrea
 * @since 24/01/2020
 * @version 1.0
 */
public class ItemAbcDAO extends ItemDAO {
    
    public boolean inserirItemAbc(Connection con, ItemAbc itemAbc) throws SQLException, Throwable {
        String insert = " INSERT INTO ITEM_ABC "
                + "              (COD_EMPRESA, COD_ITEM, CLASSIFICACOES) "
                + "       VALUES (?, ?, ?) ";
        PreparedStatement pstmt = con.prepareStatement(insert);
        int contParam = 1;
        pstmt.setString(contParam++, itemAbc.getEmpresa().getCodEmpresa());
        pstmt.setString(contParam++, itemAbc.getCodItem());
        pstmt.setString(contParam++, itemAbc.getClassificacoes());
        boolean toReturn = (pstmt.executeUpdate() == 1);
        pstmt.close();
        return toReturn;
    }
    
    public ItemAbc buscarItemAbc(ItemAbc itemAbc) 
            throws ClassNotFoundException, IOException, FileNotFoundException, SQLException {
        
        ItemAbc toReturn = null;
        String sql = " SELECT COD_EMPRESA, COD_ITEM, CLASSIFICACOES "
                + "    FROM   ITEM_ABC "
                + "    WHERE  COD_EMPRESA = ? "
                + "    AND    COD_ITEM = RPAD(?,15) ";
        PreparedStatement pstmt = DataBase.getOraclePreparedStatement(sql);
        pstmt.setString(1, itemAbc.getEmpresa().getCodEmpresa());
        pstmt.setString(2, itemAbc.getCodItem());
        ResultSet rs = pstmt.executeQuery();
        if (rs.next()) {
            toReturn = new ItemAbc();
            toReturn.setEmpresa(new Empresa(rs.getString("COD_EMPRESA")));
            toReturn.setCodItem(rs.getString("COD_ITEM"));
            toReturn.setClassificacoes(rs.getString("CLASSIFICACOES"));
        }
        
        return toReturn;
        
    }
    
}
