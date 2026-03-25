/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package br.com.alberflex.model.dao;

import br.com.alberflex.dba.DataBase;
import br.com.alberflex.model.dto.Empresa;
import br.com.alberflex.model.dto.Grade;
import java.io.IOException;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * @author Israel Murat Corrêa
 * @since  09/10/2020
 * Classe de persistência, referente à classe ...model.dto.Grade
 */
public class GradeDAO {
    
    public Grade buscarGrade(Grade dtoGrade) throws Exception {
        Grade grade = null;
        String sql = " SELECT COD_EMPRESA, COD_GRADE, DEN_GRADE, DEN_GRADE_REDUZ "
                + "    FROM   LOGIX.GRADE "
                + "    WHERE  COD_EMPRESA = ? "
                + "    AND    COD_GRADE = ? ";
        PreparedStatement pStmt = null;
        ResultSet rs = null;
        try {
            pStmt = DataBase.getOraclePreparedStatement(sql);
            pStmt.setString(1, dtoGrade.getEmpresa().getCodEmpresa());
            pStmt.setInt(2, dtoGrade.getNumGrade());
            rs = pStmt.executeQuery();
            if (rs.next()) {
                grade = new Grade();
                grade.setEmpresa(new Empresa(rs.getString("COD_EMPRESA")));
                grade.setNumGrade(rs.getInt("COD_GRADE"));
                grade.setDescGrade(rs.getString("DEN_GRADE").trim());
                grade.setDescGradeReduz(rs.getString("DEN_GRADE_REDUZ").trim());
            }
        } catch (ClassNotFoundException | IOException | SQLException ex) {
            Logger.getLogger(GradeDAO.class.getName()).log(Level.SEVERE, null, ex);
            throw new Exception("Erro ao buscar dados da tabela LOGIX.GRADE");
        } finally {
            if (pStmt != null) pStmt.close();
            if (rs != null) rs.close();
        }
        return grade;
    }
    
}
