/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package br.com.alberflex.model.dao;

import br.com.alberflex.dba.DataBase;
import br.com.alberflex.model.dto.Empresa;
import br.com.alberflex.model.dto.VdpParametroItem;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.sql.Connection;
import java.sql.Date;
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
public class VdpParametroItemDAO {
    
    public boolean inserir(Connection con, VdpParametroItem vdpParametroItem) throws SQLException, Throwable {
        String insert = " INSERT INTO VDP_PARAMETRO_ITEM "
                + "              (EMPRESA, ITEM, PARAMETRO, DES_PARAMETRO, PARAMETRO_IND, PARAMETRO_TEXTO, "
                + "               PARAMETRO_VAL, PARAMETRO_NUM, PARAMETRO_DAT) "
                + "       VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?) ";
        PreparedStatement pstmt = con.prepareStatement(insert);
        int contParam = 1;
        pstmt.setString(contParam++, vdpParametroItem.getEmpresa().getCodEmpresa());
        pstmt.setString(contParam++, vdpParametroItem.getCodItem());
        pstmt.setString(contParam++, vdpParametroItem.getParametro());
        pstmt.setString(contParam++, vdpParametroItem.getDesParametro());
        pstmt.setString(contParam++, vdpParametroItem.getParametroInd());
        pstmt.setString(contParam++, vdpParametroItem.getParametroTexto());
        pstmt.setBigDecimal(contParam++, vdpParametroItem.getParametroVal());
        pstmt.setBigDecimal(contParam++, vdpParametroItem.getParametroNum());
        pstmt.setDate(contParam++, (vdpParametroItem.getParametroDat() == null ? null 
                : new Date(vdpParametroItem.getParametroDat().getTime())));
        boolean toReturn = (pstmt.executeUpdate() == 1);
        pstmt.close();
        return toReturn;
    }
    
    public List<VdpParametroItem> listar(VdpParametroItem vdpParametroItem) 
            throws ClassNotFoundException, IOException, FileNotFoundException, SQLException {
        
        List<VdpParametroItem> toReturn = new LinkedList<>();
        String sql = " SELECT EMPRESA, ITEM, PARAMETRO, DES_PARAMETRO, PARAMETRO_IND, "
                + "           PARAMETRO_TEXTO, PARAMETRO_VAL, PARAMETRO_NUM, PARAMETRO_DAT "  
                + "    FROM   VDP_PARAMETRO_ITEM "
                + "    WHERE  EMPRESA = ? "
                + "    AND    ITEM = RPAD(?,15) "
                + "    ORDER BY PARAMETRO ";
        PreparedStatement pstmt = DataBase.getOraclePreparedStatement(sql);
        pstmt.setString(1, vdpParametroItem.getEmpresa().getCodEmpresa());
        pstmt.setString(2, vdpParametroItem.getCodItem());
        ResultSet rs = pstmt.executeQuery();
        while (rs.next()) {
            VdpParametroItem p = new VdpParametroItem();
            p.setEmpresa(new Empresa(rs.getString("EMPRESA")));
            p.setCodItem(rs.getString("ITEM"));
            p.setParametro(rs.getString("PARAMETRO"));
            p.setDesParametro(rs.getString("DES_PARAMETRO"));
            p.setParametroInd(rs.getString("PARAMETRO_IND"));
            p.setParametroTexto(rs.getString("PARAMETRO_TEXTO"));
            p.setParametroVal(rs.getBigDecimal("PARAMETRO_VAL"));
            p.setParametroNum(rs.getBigDecimal("PARAMETRO_NUM"));
            p.setParametroDat(rs.getDate("PARAMETRO_DAT"));
            toReturn.add(p);
        }
        
        return toReturn;
        
    }
    
}
