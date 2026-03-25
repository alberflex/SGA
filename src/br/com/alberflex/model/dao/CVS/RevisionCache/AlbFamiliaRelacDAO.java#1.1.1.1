/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package br.com.alberflex.model.dao;

import API.sysVariaveis;
import br.com.alberflex.dba.DataBase;
import br.com.alberflex.model.dto.AlbFamiliaRelac;
import java.io.IOException;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;

/**
 *
 * @author azullo
 */
public class AlbFamiliaRelacDAO extends DataBase{
    public AlbFamiliaRelac ConsultaFamilia(String codFamilia) throws SQLException, ClassNotFoundException, IOException{
        AlbFamiliaRelac toReturn = new AlbFamiliaRelac();
        String sqlQuery = "";

        try {
            sqlQuery = " SELECT     cod_empresa, "
                    +  "            cod_familia, "
                    +  "            cod_familia_res "
                    +  " FROM alb_familia_relac "
                    +  " WHERE cod_empresa = ? "
                    +  " AND cod_familia = ? ";
            PreparedStatement pstmtcon = getOraclePreparedStatement(sqlQuery);
            pstmtcon.setString(1, sysVariaveis.getCodEmpresa());
            pstmtcon.setString(2, codFamilia);

            ResultSet rs = pstmtcon.executeQuery();

            if (rs.next()) {
                toReturn.setEmpresa(rs.getString("cod_empresa"));
                toReturn.setFamilia(rs.getString("cod_familia"));
                toReturn.setResumo(rs.getString("cod_familia_res"));
            }
            rs.close();
            pstmtcon.close();
        } catch (SQLException ex) {
            System.out.println(ex);
        }
        return toReturn;
    }
    
    public String descFamilia(String codFamilia) throws SQLException, ClassNotFoundException, IOException{
        String toReturn = "";
        try {
            String sql = " SELECT             den_familia "
                       + " FROM               familia "
                       + " WHERE              cod_empresa = ? "
                       + " AND                cod_familia = ? ";
            PreparedStatement stmt = getOraclePreparedStatement(sql);
            stmt.setString(1, sysVariaveis.getCodEmpresa());
            stmt.setString(2, codFamilia);

            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                toReturn = rs.getString("den_familia").trim();
            }
            rs.close();
            stmt.close();

        } catch (SQLException ex) {
            Logger.getLogger(AlbFamiliaRelacDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
        return toReturn;
    }
    
    public boolean Inserirfamilia(String codFamilia, String resumo) throws SQLException, ClassNotFoundException, IOException {
        boolean ok = false;
        String sql = "";
        sql = " INSERT INTO ALB_RELAC_FAMILIA(COD_EMPRESA, "
                + "                               COD_FAMILIA, "
                + "                               COD_FAMILIA_RES ,  "
                + "                     VALUES(?, ?, ?)";
        PreparedStatement stmt = getOraclePreparedStatement(sql);
        stmt.setString(1, sysVariaveis.getCodEmpresa());
        stmt.setString(2, codFamilia);
        stmt.setString(3, resumo);

        int ins = stmt.executeUpdate();
        if (ins > 0) {
            ok = true;
        }
        JOptionPane.showMessageDialog(null, "Família relacionada com sucesso");
        stmt.close();
        return ok;
    }
    
    public boolean AtualizaRelac(String codFamilia, String resumo) throws SQLException, ClassNotFoundException, IOException {
        boolean ok = false;
        String sql = "";
        sql = " UPDATE  ALB_FAMILIA_RELAC"
                + " SET     COD_FAMILIA_RES = ? "
                + " WHERE   COD_EMPRESA = ? "
                + " AND     COD_FAMILIA = ? ";
        PreparedStatement stmt = getOraclePreparedStatement(sql);
        stmt.setString(1, resumo);
        stmt.setString(2, sysVariaveis.getCodEmpresa());
        stmt.setString(3, codFamilia);
        if (stmt.execute()) {
            ok = true;
        }
        JOptionPane.showMessageDialog(null, "Relacionamento atualizado com sucesso");
        stmt.close();
        return ok;
    }
}
