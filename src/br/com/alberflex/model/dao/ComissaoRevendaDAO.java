package br.com.alberflex.model.dao;

import br.com.alberflex.dba.DataBase;
import java.io.IOException;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * @author icorrea
 */

public class ComissaoRevendaDAO {
    
    public String temComissaoRevenda(final int codRepresentante, final int codNaturezaOperacao, int codRepre2) 
            throws ClassNotFoundException, IOException, SQLException {
        
        String temComissao = "";
        PreparedStatement pStmt = null;
        ResultSet rs = null;
        String sql = "SELECT logix.alb_repres_tem_comis_revenda(?, ?, ?) AS tem_comissao FROM dual";
        
        try {
            pStmt = DataBase.getOraclePreparedStatement(sql);
            pStmt.setInt(1, codRepresentante);
            pStmt.setInt(2, codNaturezaOperacao);
            pStmt.setInt(3, codRepre2);
            rs = pStmt.executeQuery();
            if (rs.next()) {
                temComissao = rs.getString("tem_comissao");
            }
        } catch (ClassNotFoundException | IOException | SQLException ex) {
            Logger.getLogger(ComissaoRevendaDAO.class.getName()).log(Level.SEVERE, null, ex);
            throw ex;
        } finally {
            if (rs != null) rs.close();
            if (pStmt != null) pStmt.close();
        }
        
        return temComissao;
        
    }
    
}
