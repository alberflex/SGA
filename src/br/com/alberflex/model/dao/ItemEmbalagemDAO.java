/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package br.com.alberflex.model.dao;

import br.com.alberflex.dba.DataBase;
import br.com.alberflex.model.dto.Empresa;
import br.com.alberflex.model.dto.ItemEmbalagem;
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
public class ItemEmbalagemDAO extends ItemDAO {
    
    public boolean inserir(Connection con, ItemEmbalagem itemEmbalagem) throws SQLException, Throwable {
        // NUM_TRANSAC = null
        String insert = " INSERT INTO ITEM_EMBALAGEM "
                + "              (COD_EMPRESA, COD_ITEM, COD_EMBAL, IES_TIP_EMBAL, QTD_PADR_EMBAL, "
                + "               VOL_PADR_EMBAL, IND_MULTI_VOLUME) "
                + "       VALUES (?, ?, ?, ?, ?, ?, ?) ";
        PreparedStatement pstmt = con.prepareStatement(insert);
        int contParam = 1;
        pstmt.setString(contParam++, itemEmbalagem.getEmpresa().getCodEmpresa());
        pstmt.setString(contParam++, itemEmbalagem.getCodItem());
        pstmt.setString(contParam++, itemEmbalagem.getCodEmbal());
        pstmt.setString(contParam++, itemEmbalagem.getIesTipEmbal());
        pstmt.setBigDecimal(contParam++, itemEmbalagem.getQtdPadrEmbal());
        pstmt.setBigDecimal(contParam++, itemEmbalagem.getVolPadrEmbal());
        pstmt.setString(contParam++, itemEmbalagem.getIndMultiVolume());
        boolean toReturn = (pstmt.executeUpdate() == 1);
        pstmt.close();
        return toReturn;
    }
    
    public ItemEmbalagem buscar(ItemEmbalagem itemEmbalagem) 
            throws ClassNotFoundException, IOException, FileNotFoundException, SQLException {
        
        ItemEmbalagem toReturn = null;
        String sql = " SELECT COD_EMPRESA, COD_ITEM, COD_EMBAL, IES_TIP_EMBAL, QTD_PADR_EMBAL, "
                + "           VOL_PADR_EMBAL, NUM_TRANSAC, IND_MULTI_VOLUME "
                + "    FROM   ITEM_EMBALAGEM "
                + "    WHERE  COD_EMPRESA = ? "
                + "    AND    COD_ITEM = RPAD(?,15) ";
        PreparedStatement pstmt = DataBase.getOraclePreparedStatement(sql);
        pstmt.setString(1, itemEmbalagem.getEmpresa().getCodEmpresa());
        pstmt.setString(2, itemEmbalagem.getCodItem());
        ResultSet rs = pstmt.executeQuery();
        if (rs.next()) {
            toReturn = new ItemEmbalagem();
            toReturn.setEmpresa(new Empresa(rs.getString("COD_EMPRESA")));
            toReturn.setCodItem(rs.getString("COD_ITEM"));
            toReturn.setCodEmbal(rs.getString("COD_EMBAL"));
            toReturn.setIesTipEmbal(rs.getString("IES_TIP_EMBAL"));
            toReturn.setQtdPadrEmbal(rs.getBigDecimal("QTD_PADR_EMBAL"));
            toReturn.setVolPadrEmbal(rs.getBigDecimal("VOL_PADR_EMBAL"));
            toReturn.setNumTransac(rs.getLong("NUM_TRANSAC"));
            toReturn.setIndMultiVolume(rs.getString("IND_MULTI_VOLUME"));
        }
        
        return toReturn;
        
    }
    
    
}
