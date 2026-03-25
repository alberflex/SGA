/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package br.com.alberflex.model.dao;

import br.com.alberflex.dba.DataBase;
import br.com.alberflex.model.dto.AlbEstoqueFoFisico;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author ddalalibera
 */
public class AlbEstoqueFoFisicoDAO extends DataBase {

    public boolean insert(AlbEstoqueFoFisico estFoFis) {
        boolean toReturn = false;

        try {
            String sql = "INSERT INTO ALB_ESTOQUE_FO_FISICO (COD_EMPRESA, COD_ITEM, COD_GRADE_1, COD_GRADE_2, COD_GRADE_3, COD_GRADE_4, COD_GRADE_5, QTD)"
                    + " VALUES( ?, ?, ?, ?, ?, ?, ?, ?) ";

            PreparedStatement stmt = (new DataBase()).getOraclePreparedStatement(sql);

            stmt.setString(1, estFoFis.getCod_empresa());
            stmt.setString(2, estFoFis.getCod_item());
            stmt.setString(3, estFoFis.getCod_grade_1());
            stmt.setString(4, estFoFis.getCod_grade_2());
            stmt.setString(5, estFoFis.getCod_grade_3());
            stmt.setString(6, estFoFis.getCod_grade_4());
            stmt.setString(7, estFoFis.getCod_grade_5());
            stmt.setInt(8, estFoFis.getQtd());

            int ins = stmt.executeUpdate();
            if (ins > 0) {
                toReturn = true;
            }

        } catch (ClassNotFoundException ex) {
            Logger.getLogger(AlbEstoqueFoFisicoDAO.class.getName()).log(Level.SEVERE, null, ex);
        } catch (FileNotFoundException ex) {
            Logger.getLogger(AlbEstoqueFoFisicoDAO.class.getName()).log(Level.SEVERE, null, ex);
        } catch (IOException ex) {
            Logger.getLogger(AlbEstoqueFoFisicoDAO.class.getName()).log(Level.SEVERE, null, ex);
        } catch (SQLException ex) {
            Logger.getLogger(AlbEstoqueFoFisicoDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
        return toReturn;
    }

    public boolean delete(AlbEstoqueFoFisico estFoFis) {
        boolean toReturn = false;
        try {

            String sql = " DELETE FROM ALB_ESTOQUE_FO_FISICO"
                    + " WHERE COD_ITEM = ? "
                    + " AND   COD_GRADE_1 = ? "
                    + " AND   COD_GRADE_2 = ? "
                    + " AND   COD_GRADE_3 = ? "
                    + " AND   COD_GRADE_4 = ? "
                    + " AND   COD_GRADE_5 = ? "
                    + " AND   COD_EMPRESA = ? ";

            PreparedStatement stmt = (new DataBase()).getOraclePreparedStatement(sql);

            stmt.setString(1, estFoFis.getCod_item());
            stmt.setString(2, estFoFis.getCod_grade_1());
            stmt.setString(3, estFoFis.getCod_grade_2());
            stmt.setString(4, estFoFis.getCod_grade_3());
            stmt.setString(5, estFoFis.getCod_grade_4());
            stmt.setString(6, estFoFis.getCod_grade_5());
            stmt.setString(7, estFoFis.getCod_empresa());

            int del = stmt.executeUpdate();
            if (del > 0) {
                toReturn = true;
            }

        } catch (ClassNotFoundException ex) {
            Logger.getLogger(ItemDAO.class.getName()).log(Level.SEVERE, null, ex);
        } catch (FileNotFoundException ex) {
            Logger.getLogger(ItemDAO.class.getName()).log(Level.SEVERE, null, ex);
        } catch (IOException ex) {
            Logger.getLogger(ItemDAO.class.getName()).log(Level.SEVERE, null, ex);
        } catch (SQLException ex) {
            Logger.getLogger(ItemDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
        return toReturn;
    }
}
