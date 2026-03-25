/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package br.com.alberflex.model.dao;

import API.sysVariaveis;
import br.com.alberflex.dba.DataBase;
import java.io.IOException;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * @author Israel Murat Corrêa
 * @since 05/04/2019
 * @version 1.0
 */
public class ConfigFiscalDAO extends DataBase{
    
    public String AlbBuscaConfigFiscal(String UF, int codNatOper, int Finalidade, String Tributo, int numPedido){
        
        String toReturn = "";
        String sql = " SELECT alb_busca_config_fiscal(?, ?, ?, ?, ?, ?) FROM dual ";
        
        try {
            PreparedStatement pstmt = DataBase.getOraclePreparedStatement(sql);
            int contParam = 1;
            pstmt.setString(contParam++, sysVariaveis.getCodEmpresa());
            pstmt.setString(contParam++, UF);
            pstmt.setInt(contParam++, codNatOper);
            pstmt.setInt(contParam++, Finalidade);
            pstmt.setString(contParam++, Tributo);
            pstmt.setInt(contParam++, numPedido);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()){
                toReturn = rs.getString(1);
            }
            
            rs.close();
            pstmt.close();
            
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(ConfigFiscalDAO.class.getName()).log(Level.SEVERE, null, ex);
        } catch (IOException ex) {
            Logger.getLogger(ConfigFiscalDAO.class.getName()).log(Level.SEVERE, null, ex);
        } catch (SQLException ex) {
            Logger.getLogger(ConfigFiscalDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
        
        
        return toReturn;
    }
    
}
