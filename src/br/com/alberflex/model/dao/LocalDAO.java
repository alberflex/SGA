/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package br.com.alberflex.model.dao;

import br.com.alberflex.dba.DataBase;
import br.com.alberflex.model.dto.Empresa;
import br.com.alberflex.model.dto.ItemParametro;
import br.com.alberflex.model.dto.Local;
import br.com.alberflex.util.Facilidades;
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
 * @since 12/02/2020
 * @version 1.0
 */
public class LocalDAO {
    
    public List<Local> listarPorLocais(String codEmpresa, String[] locais) 
            throws ClassNotFoundException, IOException, FileNotFoundException, SQLException {
        
        List<Local> toReturn = new LinkedList<>();
        String l = Facilidades.arrayToStringSql(locais, ",");
        String sql = " SELECT COD_EMPRESA, COD_LOCAL, DEN_LOCAL, NUM_NIVEL "
                + "    FROM   LOCAL "
                + "    WHERE  COD_EMPRESA = ? "
                + (!l.trim().isEmpty() 
                ? "    AND COD_LOCAL IN (" + l + ") " 
                : "")
                + "    ORDER BY COD_LOCAL ";
        PreparedStatement pstmt = DataBase.getOraclePreparedStatement(sql);
        pstmt.setString(1, codEmpresa);
        ResultSet rs = pstmt.executeQuery();
        while (rs.next()) {
            Local local = new Local();
            local.setEmpresa(new Empresa(rs.getString("COD_EMPRESA")));
            local.setCodLocal(rs.getString("COD_LOCAL"));
            local.setDenLocal(rs.getString("DEN_LOCAL"));
            local.setNumNivel(rs.getInt("NUM_NIVEL"));
            toReturn.add(local);
        }
        
        return toReturn;
        
    }
    
}
