package br.com.alberflex.model.dao;

import br.com.alberflex.dba.DataBase;
import br.com.alberflex.model.dto.ItemProduto;
import java.io.IOException;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * @author Israel Murat Corrêa
 * @since  19/10/2020
 * Classe de persistência, referente à classe ...model.dto.ItemProduto
 */
public class ItemProdutoDAO extends ItemDAO {
    
    public String buscarDescricaoCompletaProduto(ItemProduto itemProd) throws ClassNotFoundException, IOException, SQLException {
        String descricao = "";
        PreparedStatement pStmt = null;
        ResultSet rs = null;
        String sql = " SELECT LOGIX.ALB_DESC_ITEM(?, ?, ?, ?, ?, ?, ?) FROM DUAL ";
        try {
            pStmt = DataBase.getOraclePreparedStatement(sql);
            pStmt.setString(1, itemProd.getCodItem());
            pStmt.setString(2, (itemProd.getGrade1() == null ? null : itemProd.getGrade1().getCodGrade()));
            pStmt.setString(3, (itemProd.getGrade2() == null ? null : itemProd.getGrade2().getCodGrade()));
            pStmt.setString(4, (itemProd.getGrade3() == null ? null : itemProd.getGrade3().getCodGrade()));
            pStmt.setString(5, (itemProd.getGrade4() == null ? null : itemProd.getGrade4().getCodGrade()));
            pStmt.setString(6, (itemProd.getGrade5() == null ? null : itemProd.getGrade5().getCodGrade()));
            pStmt.setString(7, itemProd.getEmpresa().getCodEmpresa());
            rs = pStmt.executeQuery();
            if (rs.next()) {
                descricao = rs.getString(1);
            }
        } catch (ClassNotFoundException | IOException | SQLException ex) {
            Logger.getLogger(ItemProdutoDAO.class.getName()).log(Level.SEVERE, null, ex);
            throw ex;
        } finally {
            if (pStmt != null) pStmt.close();
            if (rs != null) rs.close();
        }
        return descricao;
    }
    
}