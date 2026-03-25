/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package br.com.alberflex.model.dao;

import br.com.alberflex.dba.DataBase;
import br.com.alberflex.model.dto.Empresa;
import br.com.alberflex.model.dto.ItemAlter;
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
public class ItemAlterDAO extends ItemDAO {
    
    public boolean inserirItemAlter(Connection con, ItemAlter itemAlter) throws SQLException, Throwable {
        String insert = " INSERT INTO ITEM_ALTER "
                + "              (COD_EMPRESA, COD_ITEM) "
                + "       VALUES (?, ?) ";
        PreparedStatement pstmt = con.prepareStatement(insert);
        int contParam = 1;
        pstmt.setString(contParam++, itemAlter.getEmpresa().getCodEmpresa());
        pstmt.setString(contParam++, itemAlter.getCodItem());
        boolean toReturn = (pstmt.executeUpdate() == 1);
        pstmt.close();
        return toReturn;
    }
    
    public ItemAlter buscarItemAlter(ItemAlter itemAlter) 
            throws ClassNotFoundException, IOException, FileNotFoundException, SQLException {
        
        ItemAlter toReturn = null;
        String sql = " SELECT COD_EMPRESA, COD_ITEM "
                + "    FROM   ITEM_ALTER "
                + "    WHERE  COD_EMPRESA = ? "
                + "    AND    COD_ITEM = RPAD(?,15) ";
        PreparedStatement pstmt = DataBase.getOraclePreparedStatement(sql);
        pstmt.setString(1, itemAlter.getEmpresa().getCodEmpresa());
        pstmt.setString(2, itemAlter.getCodItem());
        ResultSet rs = pstmt.executeQuery();
        if (rs.next()) {
            toReturn = new ItemAlter();
            toReturn.setEmpresa(new Empresa(rs.getString("COD_EMPRESA")));
            toReturn.setCodItem(rs.getString("COD_ITEM"));
        }
        
        return toReturn;
        
    }
    
}
