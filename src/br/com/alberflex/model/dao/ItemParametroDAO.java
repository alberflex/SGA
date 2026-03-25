/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package br.com.alberflex.model.dao;

import br.com.alberflex.dba.DataBase;
import br.com.alberflex.model.dto.Empresa;
import br.com.alberflex.model.dto.ItemParametro;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.LinkedList;
import java.util.List;

/**
 * @author icorrea
 * @since 24/01/2020
 * @version 1.0
 */
public class ItemParametroDAO extends ItemDAO {
    
    public boolean inserirItemParametro(Connection con, ItemParametro itemParametro) throws SQLException, Throwable {
        String insert = " INSERT INTO ITEM_PARAMETRO "
                + "              (COD_EMPRESA, COD_ITEM, PARAMETROS) "
                + "       VALUES (?, ?, ?) ";
        PreparedStatement pstmt = con.prepareStatement(insert);
        int contParam = 1;
        pstmt.setString(contParam++, itemParametro.getEmpresa().getCodEmpresa());
        pstmt.setString(contParam++, itemParametro.getCodItem());
        pstmt.setString(contParam++, itemParametro.getParametros());
        boolean toReturn = (pstmt.executeUpdate() == 1);
        pstmt.close();
        return toReturn;
    }
    
    public List<ItemParametro> listarParametros(ItemParametro itemParametro) 
            throws ClassNotFoundException, IOException, FileNotFoundException, SQLException {
        
        List<ItemParametro> toReturn = new LinkedList<>();
        String sql = " SELECT COD_EMPRESA, COD_ITEM, PARAMETROS "
                + "    FROM   ITEM_PARAMETRO "
                + "    WHERE  COD_EMPRESA = ? "
                + "    AND    COD_ITEM = RPAD(?,15) ";
        PreparedStatement pstmt = DataBase.getOraclePreparedStatement(sql);
        pstmt.setString(1, itemParametro.getEmpresa().getCodEmpresa());
        pstmt.setString(2, itemParametro.getCodItem());
        ResultSet rs = pstmt.executeQuery();
        while (rs.next()) {
            ItemParametro i = new ItemParametro();
            i.setEmpresa(new Empresa(rs.getString("COD_EMPRESA")));
            i.setCodItem(rs.getString("COD_ITEM"));
            i.setParametros(rs.getString("PARAMETROS"));
            toReturn.add(i);
        }
        
        return toReturn;
        
    }
    
}
