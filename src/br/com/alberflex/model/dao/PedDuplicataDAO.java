/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package br.com.alberflex.model.dao;

import br.com.alberflex.dba.DataBase;
import br.com.alberflex.model.dto.PedDuplicata;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.LinkedList;
import java.util.List;

/**
 * @author Israel Murat Corrêa
 * @since 14/01/2020
 * @version 1.0
 */
public class PedDuplicataDAO {
    
    public List<PedDuplicata> getPedDuplicata(PedDuplicata pedDuplict) 
            throws ClassNotFoundException, IOException, FileNotFoundException, SQLException {
        
        List<PedDuplicata> toReturn = new LinkedList<>();
        String sql = " SELECT COD_EMPRESA, NUM_PEDIDO, NUM_DUPLICATA, DIG_DUPLICATA, PCT_DESC_FINANC, "
                   + "        VAL_DUPLIC, DAT_VENCTO_SD, DAT_VENCTO_CD, COD_MOEDA, VAL_ANTECIPADO "
                   + " FROM   PED_DUPLICATA "
                   + " WHERE  COD_EMPRESA = ? "
                   + " AND    NUM_PEDIDO = ? "
                   + " ORDER BY COD_EMPRESA, NUM_PEDIDO, NUM_DUPLICATA, DIG_DUPLICATA ";
        
        PreparedStatement pstmt = DataBase.getOraclePreparedStatement(sql);
        pstmt.setString(1, pedDuplict.getCodEmpresa());
        pstmt.setInt(2, Integer.parseInt(pedDuplict.getNumPedido()));
        ResultSet rs = pstmt.executeQuery();
        
        while (rs.next()) {
            PedDuplicata p = new PedDuplicata();
            p.setCodEmpresa(rs.getString("COD_EMPRESA"));
            p.setNumPedido(String.valueOf(rs.getInt("NUM_PEDIDO")));
            p.setNumDuplicata(rs.getInt("NUM_DUPLICATA"));
            p.setDigDuplicata(rs.getInt("DIG_DUPLICATA"));
            p.setPctDescFinanc(rs.getBigDecimal("PCT_DESC_FINANC"));
            p.setValDuplic(rs.getBigDecimal("VAL_DUPLIC"));
            p.setDatVenctoSemDesc(rs.getDate("DAT_VENCTO_SD"));
            p.setDatVenctoComDesc(rs.getDate("DAT_VENCTO_CD"));
            p.setCodMoeda(String.valueOf(rs.getInt("COD_MOEDA")));
            p.setValAntecipado(rs.getBigDecimal("VAL_ANTECIPADO"));
            toReturn.add(p);
        }
        rs.close();
        pstmt.close();
        
        return toReturn;
        
    }
    
}
