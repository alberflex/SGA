/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package br.com.alberflex.model.dao;

import static br.com.alberflex.dba.DataBase.getOraclePreparedStatement;
import java.io.IOException;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.Date;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author icorrea
 */
public class DualDAO {
    
    public Date getDataBanco(){
    
        Timestamp data = null;
        String sql = " SELECT SYSDATE "
                   + "   FROM DUAL ";
        try {
            
            PreparedStatement stmt = getOraclePreparedStatement(sql);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                data = rs.getTimestamp("SYSDATE");
            }
            rs.close();
            stmt.close();
        
        } catch (ClassNotFoundException ex) {
            data = null;
            Logger.getLogger(DualDAO.class.getName()).log(Level.SEVERE, null, ex);
        } catch (IOException ex) {
            data = null;
            Logger.getLogger(DualDAO.class.getName()).log(Level.SEVERE, null, ex);    
        } catch (SQLException ex) {
            Logger.getLogger(DualDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
        
        return data;
        
    }
    
    public Date getTempoFabrica(){
        
        Timestamp data = null;
        String sql = " SELECT (SYSDATE - 7/24) tempo_fabrica " 
                   + "   FROM dual ";
        try {
            
            PreparedStatement stmt = getOraclePreparedStatement(sql);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                data = rs.getTimestamp("tempo_fabrica");
            }
            rs.close();
            stmt.close();
        
        } catch (ClassNotFoundException ex) {
            data = null;
            Logger.getLogger(DualDAO.class.getName()).log(Level.SEVERE, null, ex);
        } catch (IOException ex) {
            data = null;
            Logger.getLogger(DualDAO.class.getName()).log(Level.SEVERE, null, ex);     
        } catch (SQLException ex) {
            Logger.getLogger(DualDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
        
        return data;
        
    }
    
    public int getQtdDias(Date data){
        int toReturn = 0;
        
        String sql = " SELECT (? - Trunc(SYSDATE)) AS qtd_dias "
                   + "   FROM dual ";
        
        try {
            
            PreparedStatement pstmt = getOraclePreparedStatement(sql);
            pstmt.setDate(1, new java.sql.Date(data.getTime()));
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                toReturn = rs.getInt("qtd_dias");
            }
            rs.close();
            pstmt.close();
            
        } catch (ClassNotFoundException ex) {
            toReturn = 0;
            Logger.getLogger(DualDAO.class.getName()).log(Level.SEVERE, null, ex);
        } catch (IOException ex) {
            toReturn = 0;
            Logger.getLogger(DualDAO.class.getName()).log(Level.SEVERE, null, ex);
        } catch (SQLException ex) {
            toReturn = 0;
            Logger.getLogger(DualDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
        
        return toReturn;
    }
    
    public Timestamp getDataHoraHoje(){
    
        Timestamp data = null;
        String sql = " SELECT SYSDATE "
                   + "   FROM DUAL ";
        try {
            
            PreparedStatement stmt = getOraclePreparedStatement(sql);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                data = rs.getTimestamp("SYSDATE");
            }
            
            rs.close();
            stmt.close();
            
        } catch (ClassNotFoundException ex) {
            data = null;
            Logger.getLogger(DualDAO.class.getName()).log(Level.SEVERE, null, ex);
        } catch (IOException ex) {
            data = null;
            Logger.getLogger(DualDAO.class.getName()).log(Level.SEVERE, null, ex);
        } catch (SQLException ex) {
            data = null;
            Logger.getLogger(DualDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
        
        return data;
        
    }
    
    public String getHoraBanco(){
    
        String toReturn = "";
        String sql = " SELECT To_Char(SYSDATE,'hh24:mi:ss') AS hora "
                   + "   FROM dual ";
        try {
            
            PreparedStatement stmt = getOraclePreparedStatement(sql);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                toReturn = rs.getString("hora");
            }
            
            rs.close();
            stmt.close();
            
        } catch (ClassNotFoundException ex) {
            toReturn = "";
            Logger.getLogger(DualDAO.class.getName()).log(Level.SEVERE, null, ex);
        } catch (IOException ex) {
            toReturn = "";
            Logger.getLogger(DualDAO.class.getName()).log(Level.SEVERE, null, ex);
        } catch (SQLException ex) {
            toReturn = "";
            Logger.getLogger(DualDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
        
        return toReturn;
        
    }
    
    public Date getDataHoje(){
    
        Date data = null;
        String sql = " SELECT SYSDATE "
                   + "   FROM DUAL ";
        try {
            
            PreparedStatement stmt = getOraclePreparedStatement(sql);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                data = rs.getDate("SYSDATE");
            }
            
            rs.close();
            stmt.close();
            
        } catch (ClassNotFoundException ex) {
            data = null;
            Logger.getLogger(DualDAO.class.getName()).log(Level.SEVERE, null, ex);
        } catch (IOException ex) {
            data = null;
            Logger.getLogger(DualDAO.class.getName()).log(Level.SEVERE, null, ex);
        } catch (SQLException ex) {
            data = null;
            Logger.getLogger(DualDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
        
        return data;
        
    }
    
}
