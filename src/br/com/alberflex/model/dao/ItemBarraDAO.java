/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package br.com.alberflex.model.dao;

import br.com.alberflex.dba.DataBase;
import br.com.alberflex.model.dto.Empresa;
import br.com.alberflex.model.dto.ItemBarra;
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
public class ItemBarraDAO extends ItemDAO {
    
    public boolean inserirItemBarra(Connection con, ItemBarra itemBarra) throws SQLException, Throwable {
        // COD_ITEM_BARRA_SER = sequencia do BD.
        String insert = " INSERT INTO ITEM_BARRA "
                      + "        (COD_EMPRESA, COD_ITEM, COD_ITEM_BARRA_SER, COD_ITEM_BARRA_DIG, "
                      + "         RESERVADO_01, RESERVADO_02, RESERVADO_03, RESERVADO_04) "
                      + " VALUES(?, ?, NULL, ?, ?, ?, ?, ?) ";
        PreparedStatement pstmt = con.prepareStatement(insert);
        int contParam = 1;
        pstmt.setString(contParam++, itemBarra.getEmpresa().getCodEmpresa());
        pstmt.setString(contParam++, itemBarra.getCodItem());
        pstmt.setLong(contParam++, itemBarra.getCodItemBarraDig());
        pstmt.setBigDecimal(contParam++, itemBarra.getReservado01());
        pstmt.setBigDecimal(contParam++, itemBarra.getReservado02());
        pstmt.setString(contParam++, itemBarra.getReservado03());
        pstmt.setString(contParam++, itemBarra.getReservado04());
        boolean toReturn = (pstmt.executeUpdate() == 1);
        pstmt.close();
        return toReturn;
    }
    
    public ItemBarra buscarItemBarra(ItemBarra itemBarra) 
            throws ClassNotFoundException, IOException, FileNotFoundException, SQLException {
        
        ItemBarra toReturn = null;
        String sql = " SELECT COD_EMPRESA, COD_ITEM, COD_ITEM_BARRA_SER, COD_ITEM_BARRA_DIG, "
                + "           RESERVADO_01, RESERVADO_02, RESERVADO_03, RESERVADO_04 "
                + "    FROM   ITEM_BARRA "
                + "    WHERE  COD_EMPRESA = ? "
                + "    AND    COD_ITEM = RPAD(?,15) ";
        PreparedStatement pstmt = DataBase.getOraclePreparedStatement(sql);
        pstmt.setString(1, itemBarra.getEmpresa().getCodEmpresa());
        pstmt.setString(2, itemBarra.getCodItem());
        ResultSet rs = pstmt.executeQuery();
        if (rs.next()) {
            toReturn = new ItemBarra();
            toReturn.setEmpresa(new Empresa(rs.getString("COD_EMPRESA")));
            toReturn.setCodItem(rs.getString("COD_ITEM"));
            toReturn.setCodItemBarraSer(rs.getLong("COD_ITEM_BARRA_SER"));
            toReturn.setCodItemBarraDig(rs.getLong("COD_ITEM_BARRA_DIG"));
            toReturn.setReservado01(rs.getBigDecimal("RESERVADO_01"));
            toReturn.setReservado02(rs.getBigDecimal("RESERVADO_02"));
            toReturn.setReservado03(rs.getString("RESERVADO_03"));
            toReturn.setReservado04(rs.getString("RESERVADO_04"));
        }
        
        return toReturn;
        
    }
    
}
