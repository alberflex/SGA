/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package br.com.alberflex.model.dao;

import br.com.alberflex.dba.DataBase;
import br.com.alberflex.model.dto.Empresa;
import br.com.alberflex.model.dto.ItemVdp;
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
public class ItemVdpDAO extends ItemDAO {
    
    public boolean inserirItemVdp(Connection con, ItemVdp itemVdp) throws SQLException, Throwable {
        String insert = " INSERT INTO ITEM_VDP "
                + "              (COD_EMPRESA, COD_ITEM, PRE_UNIT_BRUT, COD_GRUPO_ITEM, "
                + "               IES_LISTA_PRECO, PRE_UNIT_BRUT_EXP, COD_TIP_CARTEIRA) "
                + "       VALUES (?, ?, ?, ?, ?, ?, ?) ";
        PreparedStatement pstmt = con.prepareStatement(insert);
        int contParam = 1;
        pstmt.setString(contParam++, itemVdp.getEmpresa().getCodEmpresa());
        pstmt.setString(contParam++, itemVdp.getCodItem());
        pstmt.setBigDecimal(contParam++, itemVdp.getPreUnitBrut());
        pstmt.setString(contParam++, itemVdp.getCodGrupoItem());
        pstmt.setString(contParam++, itemVdp.getIesListaPreco());
        pstmt.setBigDecimal(contParam++, itemVdp.getPreUnitBrutExp());
        pstmt.setString(contParam++, itemVdp.getCodTipCarteira());
        boolean toReturn = (pstmt.executeUpdate() == 1);
        pstmt.close();
        return toReturn;
    }
    
    public ItemVdp buscarItemVdp(ItemVdp itemVdp) 
            throws ClassNotFoundException, IOException, FileNotFoundException, SQLException {
        
        ItemVdp toReturn = null;
        String sql = " SELECT COD_EMPRESA, COD_ITEM, PRE_UNIT_BRUT, COD_GRUPO_ITEM, "
                + "           IES_LISTA_PRECO, PRE_UNIT_BRUT_EXP, COD_TIP_CARTEIRA "
                + "    FROM   ITEM_VDP "
                + "    WHERE  COD_EMPRESA = ? "
                + "    AND    COD_ITEM = RPAD(?,15) ";
        PreparedStatement pstmt = DataBase.getOraclePreparedStatement(sql);
        pstmt.setString(1, itemVdp.getEmpresa().getCodEmpresa());
        pstmt.setString(2, itemVdp.getCodItem());
        ResultSet rs = pstmt.executeQuery();
        if (rs.next()) {
            toReturn = new ItemVdp();
            toReturn.setEmpresa(new Empresa(rs.getString("COD_EMPRESA")));
            toReturn.setCodItem(rs.getString("COD_ITEM"));
            toReturn.setPreUnitBrut(rs.getBigDecimal("PRE_UNIT_BRUT"));
            toReturn.setCodGrupoItem(rs.getString("COD_GRUPO_ITEM"));
            toReturn.setIesListaPreco(rs.getString("IES_LISTA_PRECO"));
            toReturn.setPreUnitBrutExp(rs.getBigDecimal("PRE_UNIT_BRUT_EXP"));
            toReturn.setCodTipCarteira(rs.getString("COD_TIP_CARTEIRA"));
        }
        
        return toReturn;
        
    }
    
}
