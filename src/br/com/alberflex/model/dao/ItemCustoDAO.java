/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package br.com.alberflex.model.dao;

import br.com.alberflex.dba.DataBase;
import br.com.alberflex.model.dto.Empresa;
import br.com.alberflex.model.dto.ItemCusto;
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
public class ItemCustoDAO extends ItemDAO {
    
    public boolean inserirItemCusto(Connection con, ItemCusto itemCusto) throws SQLException, Throwable {
        // CUS_UNIT_MEDIO, CUS_UNIT_FORTE = 0
        String insert = " INSERT INTO ITEM_CUSTO "
                + "              (COD_EMPRESA, COD_ITEM, CUS_UNIT_MEDIO, CUS_UNIT_FORTE, COD_COMP_CUSTO) "
                + "       VALUES(?, ?, ?, ?, ?) ";
        PreparedStatement pstmt = con.prepareStatement(insert);
        int contParam = 1;
        pstmt.setString(contParam++, itemCusto.getEmpresa().getCodEmpresa());
        pstmt.setString(contParam++, itemCusto.getCodItem());
        pstmt.setBigDecimal(contParam++, itemCusto.getCusUnitMedio());
        pstmt.setBigDecimal(contParam++, itemCusto.getCusUnitForte());
        pstmt.setString(contParam++, itemCusto.getCodCompCust());
        boolean toReturn = (pstmt.executeUpdate() == 1);
        pstmt.close();
        return toReturn;
    }
    
    public ItemCusto buscarItemCusto(ItemCusto itemCusto) 
            throws ClassNotFoundException, IOException, FileNotFoundException, SQLException {
        
        ItemCusto toReturn = null;
        String sql = " SELECT COD_EMPRESA, COD_ITEM, CUS_UNIT_MEDIO, CUS_UNIT_FORTE, COD_COMP_CUSTO "
                + "    FROM   ITEM_CUSTO "
                + "    WHERE  COD_EMPRESA = ? "
                + "    AND    COD_ITEM = RPAD(?,15) ";
        PreparedStatement pstmt = DataBase.getOraclePreparedStatement(sql);
        pstmt.setString(1, itemCusto.getEmpresa().getCodEmpresa());
        pstmt.setString(2, itemCusto.getCodItem());
        ResultSet rs = pstmt.executeQuery();
        if (rs.next()) {
            toReturn = new ItemCusto();
            toReturn.setEmpresa(new Empresa(rs.getString("COD_EMPRESA")));
            toReturn.setCodItem(rs.getString("COD_ITEM"));
            toReturn.setCusUnitMedio(rs.getBigDecimal("CUS_UNIT_MEDIO"));
            toReturn.setCusUnitForte(rs.getBigDecimal("CUS_UNIT_FORTE"));
            toReturn.setCodCompCust(rs.getString("COD_COMP_CUSTO"));
        }
        
        return toReturn;
        
    }
    
}
