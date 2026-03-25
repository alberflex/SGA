/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package br.com.alberflex.model.dao;

import br.com.alberflex.dba.DataBase;
import br.com.alberflex.model.dto.AlbEstoqueFoKardex;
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
public class AlbEstoqueFoKardexDAO extends DataBase {

    public boolean insert(AlbEstoqueFoKardex estFoKardex) {
        boolean toReturn = false;

        try {
            String sql = "INSERT INTO ALB_ESTOQUE_FO_KARDEX (COD_EMPRESA, NUM_PEDIDO, COD_ITEM, COD_GRADE_1, COD_GRADE_2, COD_GRADE_3, COD_GRADE_4, COD_GRADE_5, TIP_MOVTO, DAT_MOVTO, QTD_ANT, QTD_MOVTO, USUARIO) "
                    + " VALUES ( ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?) ";

            PreparedStatement stmt = (new DataBase()).getOraclePreparedStatement(sql);

            stmt.setString(1, estFoKardex.getCod_empresa());
            stmt.setInt(2, estFoKardex.getNum_pedido());
            stmt.setString(3, estFoKardex.getCod_item());
            stmt.setString(4, estFoKardex.getCod_grade_1());
            stmt.setString(5, estFoKardex.getCod_grade_2());
            stmt.setString(6, estFoKardex.getCod_grade_3());
            stmt.setString(7, estFoKardex.getCod_grade_4());
            stmt.setString(8, estFoKardex.getCod_grade_5());
            stmt.setString(9, estFoKardex.getTip_movto());
            stmt.setDate(10, (java.sql.Date) estFoKardex.getDat_movto());
            stmt.setInt(11, estFoKardex.getQtd_ant());
            stmt.setInt(12, estFoKardex.getQtd_movto());
            stmt.setString(13, estFoKardex.getUsuario());


            int ins = stmt.executeUpdate();
            if (ins > 0) {
                toReturn = true;
            }
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(AlbEstoqueFoKardexDAO.class.getName()).log(Level.SEVERE, null, ex);
        } catch (FileNotFoundException ex) {
            Logger.getLogger(AlbEstoqueFoKardexDAO.class.getName()).log(Level.SEVERE, null, ex);
        } catch (IOException ex) {
            Logger.getLogger(AlbEstoqueFoKardexDAO.class.getName()).log(Level.SEVERE, null, ex);
        } catch (SQLException ex) {
            Logger.getLogger(AlbEstoqueFoKardexDAO.class.getName()).log(Level.SEVERE, null, ex);
        }

        return toReturn;
    }

    public boolean delete(AlbEstoqueFoKardex estFoKardex) {
        boolean toReturn = false;
        try {

            String sql = " DELETE FROM ALB_ESTOQUE_FO_KARDEX"
                    + " WHERE COD_ITEM = ? "
                    + " AND   COD_GRADE_1 = ? "
                    + " AND   COD_GRADE_2 = ? "
                    + " AND   COD_GRADE_3 = ? "
                    + " AND   COD_GRADE_4 = ? "
                    + " AND   COD_GRADE_5 = ? "
                    + " AND   COD_EMPRESA = ? ";

            PreparedStatement stmt = (new DataBase()).getOraclePreparedStatement(sql);

            stmt.setString(1, estFoKardex.getCod_item());
            stmt.setString(2, estFoKardex.getCod_grade_1());
            stmt.setString(3, estFoKardex.getCod_grade_2());
            stmt.setString(4, estFoKardex.getCod_grade_3());
            stmt.setString(5, estFoKardex.getCod_grade_4());
            stmt.setString(6, estFoKardex.getCod_grade_5());
            stmt.setString(7, estFoKardex.getCod_empresa());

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
