/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package br.com.alberflex.model.dao;

import br.com.alberflex.dba.DataBase;
import br.com.alberflex.model.dto.Empresa;
import br.com.alberflex.model.dto.ObfParametroItem;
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
public class ObfParametroItemDAO {
    
    public boolean inserirObfParametroItem(Connection con, ObfParametroItem obfParametroItem) throws SQLException, Throwable {
        String insert = " INSERT INTO OBF_PARAMETRO_ITEM "
                + "              (EMPRESA, ITEM, CAMPO, DESCRICAO_CAMPO, CAMPO_TEXTO, CAMPO_DATA, "
                + "               CAMPO_INTEIRO, CAMPO_DECIMAL) "
                + "       VALUES (?, ?, ?, ?, ?, ?, ?, ?) ";
        PreparedStatement pstmt = con.prepareStatement(insert);
        int contParam = 1;
        pstmt.setString(contParam++, obfParametroItem.getEmpresa().getCodEmpresa());
        pstmt.setString(contParam++, obfParametroItem.getCodItem());
        pstmt.setString(contParam++, obfParametroItem.getCampo());
        pstmt.setString(contParam++, obfParametroItem.getDescricaoCampo());
        pstmt.setString(contParam++, obfParametroItem.getCampoTexto());
        pstmt.setDate(contParam++, obfParametroItem.getCampoData() == null ? null 
                : new Date(obfParametroItem.getCampoData().getTime()));
        if (obfParametroItem.getCampoInteiro() == 0) {
            pstmt.setString(contParam++, null);
        } else {
            pstmt.setLong(contParam++, obfParametroItem.getCampoInteiro());
        }
        pstmt.setBigDecimal(contParam++, obfParametroItem.getCampoDecimal());
        boolean toReturn = (pstmt.executeUpdate() == 1);
        pstmt.close();
        return toReturn;
    }
    
    public List<ObfParametroItem> listarObfParametroItem(ObfParametroItem obfParametroItem) 
            throws ClassNotFoundException, IOException, FileNotFoundException, SQLException {
        
        List<ObfParametroItem> toReturn = new LinkedList<>();
        String sql = " SELECT EMPRESA, ITEM, CAMPO, DESCRICAO_CAMPO, CAMPO_TEXTO, "
                + "           CAMPO_DATA, CAMPO_INTEIRO, CAMPO_DECIMAL "
                + "    FROM   OBF_PARAMETRO_ITEM "
                + "    WHERE  EMPRESA = ? "
                + "    AND    ITEM = RPAD(?,15) "
                + "    ORDER BY CAMPO ";
        PreparedStatement pstmt = DataBase.getOraclePreparedStatement(sql);
        pstmt.setString(1, obfParametroItem.getEmpresa().getCodEmpresa());
        pstmt.setString(2, obfParametroItem.getCodItem());
        ResultSet rs = pstmt.executeQuery();
        while (rs.next()) {
            ObfParametroItem p = new ObfParametroItem();
            p.setEmpresa(new Empresa(rs.getString("EMPRESA")));
            p.setCodItem(rs.getString("ITEM"));
            p.setCampo(rs.getString("CAMPO"));
            p.setDescricaoCampo(rs.getString("DESCRICAO_CAMPO"));
            p.setCampoTexto(rs.getString("CAMPO_TEXTO"));
            p.setCampoData(rs.getDate("CAMPO_DATA"));
            p.setCampoInteiro(rs.getLong("CAMPO_INTEIRO"));
            p.setCampoDecimal(rs.getBigDecimal("CAMPO_DECIMAL"));
            toReturn.add(p);
        }
        
        return toReturn;
        
    }
    
}
