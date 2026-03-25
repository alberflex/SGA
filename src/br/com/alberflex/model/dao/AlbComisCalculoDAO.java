/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package br.com.alberflex.model.dao;

import br.com.alberflex.dba.DataBase;
import br.com.alberflex.model.dto.AlbComisAltera;
import br.com.alberflex.model.dto.AlbComisCalculo;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 * @author Israel Murat Corrêa
 * @since 15/01/2020
 * @version 1.0
 */
public class AlbComisCalculoDAO {
    
    public AlbComisCalculo getAlbComisCalculo(AlbComisCalculo comisCalculo) 
            throws ClassNotFoundException, IOException, FileNotFoundException, SQLException {
        
        AlbComisCalculo toReturn = null;
        String sql = " SELECT COD_EMPRESA, NUM_PEDIDO, COD_OPERAC, PERCENTUAL, SOLICITANTE, "
                   + "        APROVADOR, DAT_SOLIC, DAT_APROV, MOTIVO, VALOR_DESC "
                   + " FROM   ALB_COMIS_CALCULO "
                   + " WHERE  COD_EMPRESA = ? "
                   + " AND    NUM_PEDIDO = ? "
                   + " AND    COD_OPERAC = RPAD(?,30) ";
        PreparedStatement pstmt = DataBase.getOraclePreparedStatement(sql);
        pstmt.setString(1, comisCalculo.getCodEmpresa());
        pstmt.setInt(2, Integer.parseInt(comisCalculo.getNumPedido()));
        pstmt.setString(3, comisCalculo.getCodOperac());
        ResultSet rs = pstmt.executeQuery();
        if (rs.next()) {
            toReturn = new AlbComisCalculo();
            toReturn.setCodEmpresa(rs.getString("COD_EMPRESA"));
            toReturn.setNumPedido(String.valueOf(rs.getInt("NUM_PEDIDO")));
            toReturn.setCodOperac(rs.getString("COD_OPERAC"));
            toReturn.setPercentual(rs.getBigDecimal("PERCENTUAL"));
            toReturn.setSolicitante(rs.getString("SOLICITANTE"));
            toReturn.setAprovador(rs.getString("APROVADOR"));
            toReturn.setDatSolic(rs.getTimestamp("DAT_SOLIC"));
            toReturn.setDatAprov(rs.getTimestamp("DAT_APROV"));
            toReturn.setMotivo(rs.getString("MOTIVO"));
            toReturn.setValorDesc(rs.getBigDecimal("VALOR_DESC"));
        }
        rs.close();
        pstmt.close();
        return toReturn;
        
    }
    
    public boolean inserirAlbComisCalculoHist(Connection con, AlbComisCalculo comisCalculo) throws SQLException {
       String insert = " INSERT INTO ALB_COMIS_CALCULO_HIST "
                     + "        SELECT COD_EMPRESA, NUM_PEDIDO, COD_OPERAC, PERCENTUAL, SOLICITANTE, "
                     + "               APROVADOR, DAT_SOLIC, DAT_APROV, MOTIVO, VALOR_DESC "
                     + "        FROM   ALB_COMIS_CALCULO "
                     + "        WHERE  COD_EMPRESA = ? "
                     + "        AND    NUM_PEDIDO = ? "
                     + "        AND    COD_OPERAC = RPAD(?,30) ";
        PreparedStatement pstmt = con.prepareStatement(insert);
        int contParam = 1;
        pstmt.setString(contParam++, comisCalculo.getCodEmpresa());
        pstmt.setInt(contParam++, Integer.parseInt(comisCalculo.getNumPedido()));
        pstmt.setString(contParam++, comisCalculo.getCodOperac());
        boolean toReturn = (pstmt.executeUpdate() == 1);
        pstmt.close();
        return toReturn;
    }
    
    public boolean excluirAlbComisCalculo(Connection con, AlbComisCalculo comisCalculo) throws SQLException {
       String update = " DELETE FROM ALB_COMIS_CALCULO "
                     + " WHERE  COD_EMPRESA = ? "
                     + " AND    NUM_PEDIDO = ? "
                     + " AND    COD_OPERAC = RPAD(?,30) ";
        PreparedStatement pstmt = con.prepareStatement(update);
        int contParam = 1;
        pstmt.setString(contParam++, comisCalculo.getCodEmpresa());
        pstmt.setInt(contParam++, Integer.parseInt(comisCalculo.getNumPedido()));
        pstmt.setString(contParam++, comisCalculo.getCodOperac());
        boolean toReturn = (pstmt.executeUpdate() == 1);
        pstmt.close();
        return toReturn;
    }
    
}
