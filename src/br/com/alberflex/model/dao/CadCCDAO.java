/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package br.com.alberflex.model.dao;

import br.com.alberflex.dba.DataBase;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

/**
 *
 * @author icorrea
 */
public class CadCCDAO {
    public int validarCC(String codEmpresa, int codCentroCusto) {
        int qtd_registros = 0;
        
        try {
            
            String sql = " SELECT Count(*) as qtd "
                       + "   FROM cad_cc "
                       + "  WHERE cod_empresa = ? "                                                                                               
                       + "    AND cod_cent_cust = ? "
                       + "    AND ies_situa = 'A' ";   
            
            PreparedStatement stmt = DataBase.getOraclePreparedStatement(sql);
            stmt.setString(1, codEmpresa);
            stmt.setInt(2, codCentroCusto);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                qtd_registros = rs.getInt("qtd");
            }
            rs.close();
            stmt.close();
            
            
        } catch (Exception ex) {
            ex.printStackTrace();
        }

        return qtd_registros;
    }   
}
