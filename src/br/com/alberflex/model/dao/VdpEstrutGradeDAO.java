package br.com.alberflex.model.dao;

import br.com.alberflex.dba.DataBase;
import br.com.alberflex.model.bo.VdpEstrutGradeBO;
import br.com.alberflex.model.dto.AlbGrade;
import br.com.alberflex.model.dto.Empresa;
import br.com.alberflex.model.dto.Item;
import br.com.alberflex.model.dto.VdpEstrutGrade;
import java.io.IOException;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.LinkedList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * Classe de persitência, referente à classe ...model.dto.VdpEstrutGrade
 * @author Israel Murat Corrêa
 * @since  12/11/2020
 */
public class VdpEstrutGradeDAO {
    
    public List<VdpEstrutGrade> listarEstruturaVDP(Item item) throws ClassNotFoundException, IOException, SQLException {
        List<VdpEstrutGrade> itensEstrutVDP = new LinkedList<>();
        PreparedStatement pStmt = null;
        ResultSet rs = null;
        String sql = " SELECT EMPRESA, ITEM, GRADE_1, GRADE_2, GRADE_3, GRADE_4, GRADE_5, "
                + "           ITEM_COMPONENTE, GRADE_COMPONENTE_1, GRADE_COMPONENTE_2, GRADE_COMPONENTE_3, "
                + "           GRADE_COMPONENTE_4, GRADE_COMPONENTE_5, QTD_NECESSARIA "
                + "    FROM   LOGIX.VDP_ESTRUT_GRADE "
                + "    WHERE  EMPRESA = ? "
                + "    AND    ITEM = RPAD(?, 15) ";
        try {
            pStmt = DataBase.getOraclePreparedStatement(sql);
            pStmt.setString(1, item.getEmpresa().getCodEmpresa());
            pStmt.setString(2, item.getCodItem());
            rs = pStmt.executeQuery();
            while (rs.next()) {
                Empresa empresa = new Empresa(rs.getString("EMPRESA"));
                VdpEstrutGrade vdpEstrut = new VdpEstrutGrade(
                        empresa, new Item(empresa, rs.getString("ITEM").trim()), 
                        new AlbGrade(empresa, rs.getString("GRADE_1").trim()), 
                        new AlbGrade(empresa, rs.getString("GRADE_2").trim()), 
                        new AlbGrade(empresa, rs.getString("GRADE_3").trim()), 
                        new AlbGrade(empresa, rs.getString("GRADE_4").trim()), 
                        new AlbGrade(empresa, rs.getString("GRADE_5").trim())
                );
                vdpEstrut.setItemComponente(new Item(empresa, rs.getString("ITEM_COMPONENTE").trim()));
                vdpEstrut.setGradeComponente1(new AlbGrade(empresa, rs.getString("GRADE_COMPONENTE_1").trim()));
                vdpEstrut.setGradeComponente2(new AlbGrade(empresa, rs.getString("GRADE_COMPONENTE_2").trim()));
                vdpEstrut.setGradeComponente3(new AlbGrade(empresa, rs.getString("GRADE_COMPONENTE_3").trim()));
                vdpEstrut.setGradeComponente4(new AlbGrade(empresa, rs.getString("GRADE_COMPONENTE_4").trim()));
                vdpEstrut.setGradeComponente5(new AlbGrade(empresa, rs.getString("GRADE_COMPONENTE_5").trim()));
                vdpEstrut.setQtdNecessaria(rs.getBigDecimal("QTD_NECESSARIA"));
                itensEstrutVDP.add(vdpEstrut);
            }
        } catch (ClassNotFoundException | IOException | SQLException ex) {
            Logger.getLogger(VdpEstrutGradeBO.class.getName()).log(Level.SEVERE, null, ex);
            throw ex;
        } finally {
            if (pStmt != null) pStmt.close();
            if (rs != null) rs.close();
        }
        return itensEstrutVDP;
    }
    
}