package br.com.alberflex.model.dao;

import Errors.ExceptionEstruturaProduto;
import br.com.alberflex.dba.DataBase;
import br.com.alberflex.model.dto.AlbGrade;
import br.com.alberflex.model.dto.ControleGrade;
import br.com.alberflex.model.dto.Empresa;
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
 * Classe de persistência, referente à classe ...model.dto.AlbGrade
 * Alterado por icorrea - 13/10/2020
 */
public class AlbGradeDAO extends DataBase {

    public AlbGrade getRegistroCorPadrao(String codEmpresa, String numGrade, String codGrade) throws ExceptionEstruturaProduto {
        AlbGrade albGrade = new AlbGrade();
        String result = "erroErro indefinido.";

        try {
            String sql = "";
            sql = "SELECT * "
                    + " FROM alb_grade_" + numGrade.trim()
                    + " WHERE cod_empresa = ? "
                    + " AND tip_grade = rpad(?,5) ";

            PreparedStatement stmt = getOraclePreparedStatement(sql);
            stmt.setString(1, codEmpresa);
            stmt.setString(2, codGrade);

            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                if (rs.getString("TIP_GRD_DUPLICADOR").trim().equals("X")) {
                    result = codGrade;
                    albGrade = popular(rs);
                } else {
                    String sql2 = "select count(*) as QTD "
                            + " FROM alb_grade_" + numGrade.trim()
                            + " WHERE cod_empresa = ? "
                            + " AND TIP_GRD_DUPLICADOR = ? "
                            + " AND COR_GRD_DUPLICADOR = ? ";

                    PreparedStatement stmt2 = getOraclePreparedStatement(sql2);
                    stmt2.setString(1, codEmpresa);
                    stmt2.setString(2, rs.getString("TIP_GRD_DUPLICADOR"));
                    stmt2.setString(3, rs.getString("COD_PRECO_BASE"));

                    ResultSet rs2 = stmt2.executeQuery();

                    if (rs2.next()) {
                        if (rs2.getInt("QTD") != 1) {
                            result = "erroErro no relacionamento da cor padrão da grade " + numGrade + " = " + codGrade;
                        } else {
                            rs2.close();
                            stmt2.close();
                            sql2 = "select * "
                                    + " FROM alb_grade_" + numGrade.trim()
                                    + " WHERE cod_empresa = ? "
                                    + " AND TIP_GRD_DUPLICADOR = ? "
                                    + " AND COR_GRD_DUPLICADOR = ? ";

                            stmt2 = getOraclePreparedStatement(sql2);
                            stmt2.setString(1, codEmpresa);
                            stmt2.setString(2, rs.getString("TIP_GRD_DUPLICADOR"));
                            stmt2.setString(3, rs.getString("COD_PRECO_BASE"));

                            rs2 = stmt2.executeQuery();

                            if (rs2.next()) {
                                result = rs2.getString("tip_grade");
                                albGrade = popular(rs2);
                            } else {
                                result = "erroFalta cor padrão para a grade " + numGrade + " = " + codGrade;
                            }

                            rs2.close();
                            stmt2.close();
                        }
                    } else {
                        result = "erroFalta cor padrão para a grade " + numGrade + " = " + codGrade;
                    }

                    rs2.close();
                    stmt2.close();

                }
            }
            rs.close();
            stmt.close();
            
        } catch (Exception ex) {
            ex.printStackTrace();
        }

        if (result.contains("erro")) {
            throw new ExceptionEstruturaProduto(result.replace("erro", ""));
        }

        return albGrade;
    }

    public AlbGrade getRegistro(String codEmpresa, String numGrade, String codGrade) throws ExceptionEstruturaProduto {
        AlbGrade albGrade = new AlbGrade();

        try {
            String sql = "SELECT * "
                    + " FROM alb_grade_" + numGrade.trim()
                    + " WHERE cod_empresa = ? "
                    + " AND tip_grade = rpad(?,5) ";

            PreparedStatement stmt = getOraclePreparedStatement(sql);
            stmt.setString(1, codEmpresa);
            stmt.setString(2, codGrade);

            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                albGrade = popular(rs);
            }
            rs.close();
            stmt.close();
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return albGrade;
    }

    private AlbGrade popular(ResultSet rs) throws SQLException {
        AlbGrade ag = new AlbGrade();
        Empresa empresa = new Empresa();
        empresa.setCodEmpresa(rs.getString("cod_empresa"));
        ag.setEmpresa(empresa);
        ag.setCod_preco_base(rs.getString("cod_preco_base"));
        ag.setCor_grd_duplicador(rs.getString("cor_grd_duplicador"));
        ag.setDes_cor(rs.getString("des_cor"));
        ag.setDes_tip_grade(rs.getString("des_tip_grade"));
        ag.setGrade(rs.getString("grade"));
        ag.setPar_grade(rs.getString("par_grade"));
        ag.setCodGrade(rs.getString("tip_grade"));
        ag.setTip_grd_duplicador(rs.getString("tip_grd_duplicador"));
        return ag;
    }
    
    public AlbGrade getGradeIndividual(ControleGrade controlGrade, ItemGrade itemGrade)
            throws ClassNotFoundException, IOException, SQLException {
        
        AlbGrade gradeAlb = new AlbGrade();
        String tabela = controlGrade.getNomTabelaZoom();
        String valorGrade = controlGrade.getDescrColZoom1();
        String conteudoGrade = controlGrade.getDescrColZoom2();
        // Monta o select dinamicamente de acordo com os dados do controle
        String sql = " SELECT COD_EMPRESA, " + valorGrade + ", " + conteudoGrade + " "
                + "    FROM   LOGIX." + tabela + " "
                + "    WHERE  COD_EMPRESA = ? "
                + "    AND    " + valorGrade + " = RPAD(?, 5) "
                + "    AND    (COD_EMPRESA, RPAD(" + valorGrade + ", 15)) "
                + "            IN (SELECT COD_EMPRESA, COD_GRADE "
                + "                FROM   LOGIX.ITEM_GRADE "
                + "                WHERE  NUM_GRADE = ? "
                + "                AND    COD_ITEM = RPAD(?, 15)) "
                + "    ORDER BY COD_EMPRESA, " + valorGrade + " "; 
        PreparedStatement pStmt = null;
        ResultSet rs = null;
        try {
            pStmt = getOraclePreparedStatement(sql);
            pStmt.setString(1, itemGrade.getEmpresa().getCodEmpresa());
            pStmt.setString(2, itemGrade.getCodGradeIndividual());
            pStmt.setInt(3, itemGrade.getGrade().getNumGrade());
            pStmt.setString(4, itemGrade.getCodItem());
            rs = pStmt.executeQuery();
            if (rs.next()) {
                gradeAlb.setEmpresa(new Empresa(rs.getString("COD_EMPRESA")));
                gradeAlb.setCodGrade(rs.getString(valorGrade == null ? "" : valorGrade).trim());
                gradeAlb.setDes_tip_grade(rs.getString(conteudoGrade == null ? "" : conteudoGrade).trim());
            }
        } catch (ClassNotFoundException | IOException | SQLException ex) {
            Logger.getLogger(AlbGradeDAO.class.getName()).log(Level.SEVERE, null, ex);
            throw ex;
        } finally {
            if (pStmt != null) pStmt.close();
            if (rs != null) rs.close();
        }
        return gradeAlb;
        
    }
    
    public List<AlbGrade> listarPorGrupoGrade(ControleGrade controlGrade, GrupoGrade grupoGrade) 
            throws ClassNotFoundException, IOException, SQLException {
        List<AlbGrade> gradesAlb = new LinkedList<>();
        String tabela = controlGrade.getNomTabelaZoom();
        String valorGrade = controlGrade.getDescrColZoom1();
        String conteudoGrade = controlGrade.getDescrColZoom2();
        // Monta o select dinamicamente de acordo com os dados do controle
        String sql = " SELECT COD_EMPRESA, " + valorGrade + ", " + conteudoGrade + " "
                + "    FROM   LOGIX." + tabela + " "
                + "    WHERE  (COD_EMPRESA, RPAD(" + valorGrade + ", 15)) "
                + "            IN (SELECT COD_EMPRESA, COD_GRADE "
                + "                FROM   LOGIX.GRUPO_GRADE "
                + "                WHERE  TRIM(COD_EMPRESA) = ? "
                + "                AND    TRIM(COD_GRUPO_GRADE) = ? ) "
                + "    ORDER BY COD_EMPRESA, " + valorGrade + " ";   
        PreparedStatement pStmt = null;
        ResultSet rs = null;
        try {
            pStmt = getOraclePreparedStatement(sql);
            pStmt.setString(1, grupoGrade.getEmpresa().getCodEmpresa());
            pStmt.setString(2, grupoGrade.getCodGrupoGrade());
            rs = pStmt.executeQuery();
            while (rs.next()) {
                AlbGrade gradeAlb = new AlbGrade();
                gradeAlb.setEmpresa(new Empresa(rs.getString("COD_EMPRESA")));
                gradeAlb.setCodGrade(rs.getString(valorGrade == null ? "" : valorGrade).trim());
                gradeAlb.setDes_tip_grade(rs.getString(conteudoGrade == null ? "" : conteudoGrade).trim());
                gradesAlb.add(gradeAlb);
            }
        } catch (ClassNotFoundException | IOException | SQLException ex) {
            Logger.getLogger(AlbGradeDAO.class.getName()).log(Level.SEVERE, null, ex);
            throw ex;
        } finally {
            if (pStmt != null) pStmt.close();
            if (rs != null) rs.close();
        }
        return gradesAlb;
    }
    
}
