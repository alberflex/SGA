/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package br.com.alberflex.model.dao;

import br.com.alberflex.dba.DataBase;
import br.com.alberflex.model.dto.Empresa;
import br.com.alberflex.model.dto.Familia;
import br.com.alberflex.model.dto.Grade;
import br.com.alberflex.model.dto.Item;
import br.com.alberflex.model.dto.ItemCtrGrade;
import java.io.IOException;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * @author Israel Murat Corrêa
 * @since  09/10/2020
 * Classe de persistência, referente à classe ...model.dto.ItemCtrGrade
 */
public class ItemCtrGradeDAO extends ItemGradeDAO {
    
    public ItemCtrGrade buscar(Item item) throws ClassNotFoundException, IOException, SQLException {
        ItemCtrGrade controle = null;
        String sql = " SELECT COD_EMPRESA, COD_FAMILIA, COD_ITEM, NUM_GRADE_1, "
                + "           NUM_GRADE_2, NUM_GRADE_3, NUM_GRADE_4, NUM_GRADE_5 "
                + "    FROM   LOGIX.ITEM_CTR_GRADE "
                + "    WHERE  COD_EMPRESA = ? "
                + "    AND    COD_ITEM = RPAD(?, 15) "
                + "    AND    ( NUM_GRADE_1 IS NOT NULL "
                + "             OR NUM_GRADE_2 IS NOT NULL "
                + "             OR NUM_GRADE_3 IS NOT NULL "
                + "             OR NUM_GRADE_4 IS NOT NULL "
                + "             OR NUM_GRADE_5 IS NOT NULL) ";
        PreparedStatement pStmt = null;
        ResultSet rs = null;
        try {
            pStmt = DataBase.getOraclePreparedStatement(sql);
            pStmt.setString(1, item.getEmpresa().getCodEmpresa());
            pStmt.setString(2, item.getCodItem());
            rs = pStmt.executeQuery();
            if (rs.next()) {
                controle = new ItemCtrGrade();
                Empresa empresa = new Empresa(rs.getString("COD_EMPRESA"));
                controle.setEmpresa(empresa);
                controle.setFamilia(new Familia(empresa, rs.getString("COD_FAMILIA")));
                controle.setItem(new Item(empresa, rs.getString("COD_ITEM")));
                controle.setGrade1(rs.getObject("NUM_GRADE_1") == null ? null : new Grade(empresa, rs.getInt("NUM_GRADE_1")));
                controle.setGrade2(rs.getObject("NUM_GRADE_2") == null ? null : new Grade(empresa, rs.getInt("NUM_GRADE_2")));
                controle.setGrade3(rs.getObject("NUM_GRADE_3") == null ? null : new Grade(empresa, rs.getInt("NUM_GRADE_3")));
                controle.setGrade4(rs.getObject("NUM_GRADE_4") == null ? null : new Grade(empresa, rs.getInt("NUM_GRADE_4")));
                controle.setGrade5(rs.getObject("NUM_GRADE_5") == null ? null : new Grade(empresa, rs.getInt("NUM_GRADE_5")));
            }
        } catch (ClassNotFoundException | IOException | SQLException ex) {
            Logger.getLogger(ItemCtrGradeDAO.class.getName()).log(Level.SEVERE, null, ex);
            throw ex;
        } finally {
            if (pStmt != null) pStmt.close();
            if (rs != null) rs.close();
        }
        return controle;
    }
    
}
