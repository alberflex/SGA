/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package br.com.alberflex.model.dao;

import br.com.alberflex.dba.DataBase;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Date;

/**
 *
 * @author icorrea
 */
public class SemanaSupDAO {
    public int validarFimDeSemana(String codEmpresa, int diaSemana) {
        int qtd_registros = 0;
        
        try {
            
            String sql = " SELECT Count(*) as qtd " 
                       + "   FROM semana_sup "
                       + "  WHERE cod_empresa = ? " 
                       +    " AND ies_dia_semana = ? "
                       + "    AND ies_situa = '3' ";
            
            PreparedStatement stmt = DataBase.getOraclePreparedStatement(sql);
            stmt.setString(1, codEmpresa);
            stmt.setInt(2, diaSemana);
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
