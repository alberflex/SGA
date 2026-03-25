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
public class PlanoContasDAO {
    public int validarContasemCC(String codEmpresa, String numContaDebDesp) {
        int qtd_registros = 0;
        
        try {
            
            String sql = " SELECT Count(*) as qtd "
                       + "   FROM plano_contas "                                                                                    
                       + "  WHERE cod_empresa = ? "         
                       + "    AND num_conta_reduz = RPad(?,10) "
                       + "    AND ies_sit_conta = 'A' "
                       + "    AND ies_tip_conta <> 8 ";   
            
            PreparedStatement stmt = DataBase.getOraclePreparedStatement(sql);
            stmt.setString(1, codEmpresa);
            stmt.setString(2, numContaDebDesp);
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
    
    public int validarContacomCC(String codEmpresa, String numContaDebDesp) {
        int qtd_registros = 0;
        
        try {
            
            String sql = " SELECT Count(*) as qtd "
                       + "   FROM plano_contas "                                                                                    
                       + "  WHERE cod_empresa = ? "         
                       + "    AND num_conta_reduz = RPad(?,10) "
                       + "    AND ies_sit_conta = 'A' "
                       + "    AND ies_tip_conta = 8 ";   
            
            PreparedStatement stmt = DataBase.getOraclePreparedStatement(sql);
            stmt.setString(1, codEmpresa);
            stmt.setString(2, numContaDebDesp);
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
