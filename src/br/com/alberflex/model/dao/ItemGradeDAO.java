/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package br.com.alberflex.model.dao;

import br.com.alberflex.dba.DataBase;
import br.com.alberflex.model.dto.Empresa;
import br.com.alberflex.model.dto.Grade;
import br.com.alberflex.model.dto.GrupoGrade;
import br.com.alberflex.model.dto.ItemGrade;
import java.io.IOException;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.LinkedList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * @author Israel Murat Corrêa
 * @since  09/10/2020
 * Classe de persistência, referente à classe ...model.dto.ItemGrade
 */
public class ItemGradeDAO extends ItemDAO {
    
    public List<ItemGrade> listarItemPorGrade(ItemGrade dtoItemGrade) throws ClassNotFoundException, IOException, SQLException {
        List<ItemGrade> gradesItem = new LinkedList<>();
        String sql = " SELECT COD_EMPRESA, COD_ITEM, NUM_GRADE, COD_GRUPO_GRADE, COD_GRADE "
                + "    FROM   ITEM_GRADE "
                + "    WHERE  COD_EMPRESA = ? "
                + "    AND    COD_ITEM = RPAD(?, 15) "
                + "    AND    NUM_GRADE = ? "
                + "    ORDER BY COD_GRUPO_GRADE, COD_GRADE ";
        PreparedStatement pStmt = null;
        ResultSet rs = null;
        try {
            pStmt = DataBase.getOraclePreparedStatement(sql);
            pStmt.setString(1, dtoItemGrade.getEmpresa().getCodEmpresa());
            pStmt.setString(2, dtoItemGrade.getCodItem());
            pStmt.setInt(3, dtoItemGrade.getGrade().getNumGrade());
            rs = pStmt.executeQuery();
            while (rs.next()) {
                Empresa empresa = new Empresa(rs.getString("COD_EMPRESA"));
                ItemGrade itemGrade = new ItemGrade();
                itemGrade.setEmpresa(new Empresa(rs.getString("COD_EMPRESA")));
                itemGrade.setCodItem(rs.getString("COD_ITEM"));
                itemGrade.setGrade(new Grade(empresa, rs.getInt("NUM_GRADE")));
                itemGrade.setGrupoGrade(new GrupoGrade(empresa, itemGrade.getGrade(), 
                        rs.getString("COD_GRUPO_GRADE").trim()));
                itemGrade.setCodGradeIndividual(rs.getString("COD_GRADE").trim());
                gradesItem.add(itemGrade);
            }
        } catch (ClassNotFoundException | IOException | SQLException ex) {
            Logger.getLogger(ItemGradeDAO.class.getName()).log(Level.SEVERE, null, ex);
            throw ex;
        } finally {
            if (pStmt != null) pStmt.close();
            if (rs != null) rs.close();
        }
        return gradesItem;
    }
    
}
