/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package br.com.alberflex.model.dao;

import br.com.alberflex.dba.DataBase;
import br.com.alberflex.model.dto.Empresa;
import br.com.alberflex.model.dto.ItemCustoAudit;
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
public class ItemCustoAuditDAO extends ItemCustoDAO {
    
    public boolean inserirItemCustoAudit(Connection con, ItemCustoAudit itemCustoAudit) throws SQLException {
        // IES_VERSAO_ATUAL = S
        String insert = " INSERT INTO ITEM_CUSTO_AUDIT "
                + "              (COD_EMPRESA, COD_ITEM, NUM_VERSAO, IES_VERSAO_ATUAL, "
                + "               NOM_USUARIO, DAT_HOR_PROCES, NUM_PROGRAMA, CUS_UNIT_MEDIO, "
                + "               CUS_UNIT_FORTE, COD_COMP_CUSTO) "
                + "       VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?) ";
        PreparedStatement pstmt = con.prepareStatement(insert);
        int contParam = 1;
        pstmt.setString(contParam++, itemCustoAudit.getEmpresa().getCodEmpresa());
        pstmt.setString(contParam++, itemCustoAudit.getCodItem());
        pstmt.setLong(contParam++, itemCustoAudit.getNumVersao());
        pstmt.setString(contParam++, itemCustoAudit.getIesVersaoAtual());
        pstmt.setString(contParam++, itemCustoAudit.getNomUsuario());
        pstmt.setTimestamp(contParam++, itemCustoAudit.getDatHorProces());
        pstmt.setString(contParam++, itemCustoAudit.getNumPrograma());
        pstmt.setBigDecimal(contParam++, itemCustoAudit.getCusUnitMedio());
        pstmt.setBigDecimal(contParam++, itemCustoAudit.getCusUnitForte());
        pstmt.setString(contParam++, itemCustoAudit.getCodCompCust());
        boolean toReturn = (pstmt.executeUpdate() == 1);
        pstmt.close();
        return toReturn;
    }
    
    public boolean atualizarVersao(Connection con, ItemCustoAudit itemCustoAudit) throws SQLException {
        String update = " UPDATE ITEM_CUSTO_AUDIT "
                + "       SET    IES_VERSAO_ATUAL = 'N' "
                + "       WHERE  COD_EMPRESA = ? "
                + "       AND    COD_ITEM = RPAD(?,15) "
                + "       AND    IES_VERSAO_ATUAL = 'S' ";
        PreparedStatement pstmt = con.prepareStatement(update);
        int contParam = 1;
        pstmt.setString(contParam++, itemCustoAudit.getEmpresa().getCodEmpresa());
        pstmt.setString(contParam++, itemCustoAudit.getCodItem());
        boolean toReturn = (pstmt.executeUpdate() >= 0);
        pstmt.close();
        return toReturn;
    }
    
    public ItemCustoAudit buscarItemCustoAudit(ItemCustoAudit itemCustoAudit) 
            throws ClassNotFoundException, IOException, FileNotFoundException, SQLException {
        
        ItemCustoAudit toReturn = null;
        String sql = " SELECT COD_EMPRESA, COD_ITEM, NUM_VERSAO, IES_VERSAO_ATUAL, NOM_USUARIO, "
                + "           DAT_HOR_PROCES, NUM_PROGRAMA, CUS_UNIT_MEDIO, "
                + "           CUS_UNIT_FORTE, COD_COMP_CUSTO "
                + "    FROM   ITEM_CUSTO_AUDIT "
                + "    WHERE  COD_EMPRESA = ? "
                + "    AND    COD_ITEM = RPAD(?,15) "
                + (itemCustoAudit.getIesVersaoAtual().equals("S") 
                   ? " AND IES_VERSAO_ATUAL = ? " 
                   : " AND NUM_VERSAO = ? ");
        PreparedStatement pstmt = DataBase.getOraclePreparedStatement(sql);
        int contParam = 1;
        pstmt.setString(contParam++, itemCustoAudit.getEmpresa().getCodEmpresa());
        pstmt.setString(contParam++, itemCustoAudit.getCodItem());
        if (itemCustoAudit.getIesVersaoAtual().equals("S")) {
            pstmt.setString(contParam++, itemCustoAudit.getIesVersaoAtual());
        } else {
            pstmt.setLong(contParam++, itemCustoAudit.getNumVersao());
        }
        ResultSet rs = pstmt.executeQuery();
        if (rs.next()) {
            toReturn = new ItemCustoAudit();
            toReturn.setEmpresa(new Empresa(rs.getString("COD_EMPRESA")));
            toReturn.setCodItem(rs.getString("COD_ITEM"));
            toReturn.setNumVersao(rs.getLong("NUM_VERSAO"));
            toReturn.setIesVersaoAtual(rs.getString("IES_VERSAO_ATUAL"));
            toReturn.setNomUsuario(rs.getString("NOM_USUARIO"));
            toReturn.setDatHorProces(rs.getTimestamp("DAT_HOR_PROCES"));
            toReturn.setNumPrograma(rs.getString("NUM_PROGRAMA"));
            toReturn.setCusUnitMedio(rs.getBigDecimal("CUS_UNIT_MEDIO"));
            toReturn.setCusUnitForte(rs.getBigDecimal("CUS_UNIT_FORTE"));
            toReturn.setCodCompCust(rs.getString("COD_COMP_CUSTO"));
        }
        
        return toReturn;
        
    }
    
}
