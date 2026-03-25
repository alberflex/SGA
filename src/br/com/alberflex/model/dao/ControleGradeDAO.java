/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package br.com.alberflex.model.dao;

import br.com.alberflex.dba.DataBase;
import br.com.alberflex.model.dto.ControleGrade;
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
 * @since  13/10/2020
 * Classe de persistência, referente à classe ...model.dto.ControleGrade
 */
public class ControleGradeDAO {
    
    public ControleGrade buscarPorGrade(Grade grade) throws ClassNotFoundException, IOException, SQLException {
        ControleGrade controlGrade = null;
        String sql = " SELECT CTR.COD_EMPRESA, CTR.COD_GRADE, CTR.NOM_TABELA_ZOOM, "
                + "           NVL(CTR.DESCR_COL_1_ZOOM, ' ') AS DESCR_COL_1_ZOOM, "
                + "           NVL(CTR.DESCR_COL_2_ZOOM, ' ') AS DESCR_COL_2_ZOOM, "
                + "           NVL(CTR.IES_CTR_EMPRESA, ' ') AS IES_CTR_EMPRESA "
                + "    FROM   LOGIX.GRADE G, LOGIX.CTR_GRADE CTR "
                + "    WHERE  G.COD_EMPRESA = CTR.COD_EMPRESA "
                + "    AND    G.COD_GRADE = CTR.COD_GRADE "
                + "    AND    G.COD_EMPRESA = ? "
                + "    AND    G.COD_GRADE = ? ";
        PreparedStatement pStmt = null;
        ResultSet rs = null;
        try {
            pStmt = DataBase.getOraclePreparedStatement(sql);
            pStmt.setString(1, grade.getEmpresa().getCodEmpresa());
            pStmt.setInt(2, grade.getNumGrade());
            rs = pStmt.executeQuery();
            if (rs.next()) {
                controlGrade = new ControleGrade();
                Empresa empresa = new Empresa(rs.getString("COD_EMPRESA"));
                controlGrade.setEmpresa(empresa);
                controlGrade.setGrade(new Grade(empresa, rs.getInt("COD_GRADE")));
                controlGrade.setNomTabelaZoom(rs.getString("NOM_TABELA_ZOOM").trim());
                controlGrade.setDescrColZoom1(rs.getString("DESCR_COL_1_ZOOM").trim());
                controlGrade.setDescrColZoom2(rs.getString("DESCR_COL_2_ZOOM").trim());
                controlGrade.setIesCtrEmpresa(rs.getString("IES_CTR_EMPRESA").trim());
            }
        } catch (ClassNotFoundException | IOException | SQLException ex) {
            Logger.getLogger(ControleGradeDAO.class.getName()).log(Level.SEVERE, null, ex);
            throw ex;
        } finally {
            if (pStmt != null) pStmt.close();
            if (rs != null) rs.close();
        }
        return controlGrade;
    }
    
}
