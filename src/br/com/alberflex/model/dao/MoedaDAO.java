/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package br.com.alberflex.model.dao;

import API.sysVariaveis;
import br.com.alberflex.dba.DataBase;
import br.com.alberflex.model.dto.Moeda;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.LinkedList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.apache.batik.dom.util.HashTable;

/**
 *
 * @author azullo
 */
public class MoedaDAO {
    
    public List<Moeda> getMoeda() {
        List<Moeda> retMoeda = new LinkedList<Moeda>();
    
        String sql = " SELECT cod_moeda, den_moeda, den_moeda_abrev FROM moeda ";
        
        PreparedStatement stmt;
        try {
            stmt = DataBase.getOraclePreparedStatement(sql);
        

        ResultSet rs = stmt.executeQuery();

        while (rs.next()) {
            Moeda moeda = new Moeda();
            moeda = popular(moeda, rs);
            retMoeda.add(moeda);
        }
       
        rs.close();
        stmt.close();
        
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(MoedaDAO.class.getName()).log(Level.SEVERE, null, ex);
        } catch (FileNotFoundException ex) {
            Logger.getLogger(MoedaDAO.class.getName()).log(Level.SEVERE, null, ex);
        } catch (IOException ex) {
            Logger.getLogger(MoedaDAO.class.getName()).log(Level.SEVERE, null, ex);
        } catch (SQLException ex) {
            Logger.getLogger(MoedaDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
        
        return retMoeda;
    }
    
    public HashTable getListaAbrev() {
        HashTable ht = new HashTable();
        
        List<Moeda> lista = new LinkedList<Moeda>();
        lista = getMoeda();
        
        for ( int i=0; i<lista.size(); i++ ) {
            ht.put(lista.get(i).getCodMoeda(), lista.get(i).getDenMoedaAbrev() );
        }
        
        return ht;
    }
    
    private Moeda popular(Moeda moeda, ResultSet rs)throws SQLException, ClassNotFoundException, FileNotFoundException, IOException{
        moeda.setCodMoeda(rs.getInt("cod_moeda"));
        moeda.setDenMoeda(rs.getString("den_moeda"));
        moeda.setDenMoedaAbrev(rs.getString("den_moeda_abrev"));
        return moeda;  
    }
    
    public String getDenMoedaAbrev(int codMoeda) {
        String retMoeda = "";
    
        String sql = " SELECT den_moeda_abrev FROM moeda "
                   + " WHERE cod_moeda = ? ";
        try {
        PreparedStatement stmt = DataBase.getOraclePreparedStatement(sql);
        stmt.setInt(1, codMoeda);

        ResultSet rs = stmt.executeQuery();

        while (rs.next()) {
            retMoeda = rs.getString("den_moeda_abrev");
        }
       
        rs.close();
        stmt.close();
        
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(MoedaDAO.class.getName()).log(Level.SEVERE, null, ex);
        } catch (FileNotFoundException ex) {
            Logger.getLogger(MoedaDAO.class.getName()).log(Level.SEVERE, null, ex);
        } catch (IOException ex) {
            Logger.getLogger(MoedaDAO.class.getName()).log(Level.SEVERE, null, ex);
        } catch (SQLException ex) {
            Logger.getLogger(MoedaDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
        
        return retMoeda;
    }
    
}
