/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package br.com.alberflex.model.dao;

import API.sysVariaveis;
import br.com.alberflex.dba.DataBase;
import br.com.alberflex.model.dto.cadItemImagem;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author ddalalibera
 */
public class cadItemImagemDAO {

    public String descItem(String codItem) {
        String toReturn = "Descrição não encontrada";
        try {
            String sql = " SELECT          DEN_ITEM "
                    + " FROM               ITEM "
                    + " WHERE              COD_EMPRESA = ? "
                    + " AND                COD_ITEM = RPAD( ? ,15,' ') ";
            PreparedStatement stmt = DataBase.getOracleConnection(sysVariaveis.getSID()).prepareStatement(sql);
            stmt.setString(1, sysVariaveis.getCodEmpresa());
            stmt.setString(2, codItem);

            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                toReturn = rs.getString("DEN_ITEM").trim();
            }
            rs.close();
            stmt.close();

        } catch (SQLException ex) {
            Logger.getLogger(cadItemImagemDAO.class.getName()).log(Level.SEVERE, null, ex);
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(cadItemImagemDAO.class.getName()).log(Level.SEVERE, null, ex);
        } catch (FileNotFoundException ex) {
            Logger.getLogger(cadItemImagemDAO.class.getName()).log(Level.SEVERE, null, ex);
        } catch (IOException ex) {
            Logger.getLogger(cadItemImagemDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
        return toReturn;
    }

    public List<String> codGrades(int numGrade, String codItem) {
        List<String> toReturn = new ArrayList<String>();
        String numeroGrade = null;
        String grupoGrade = null;
        try {
            String sql = "  SELECT     NUM_GRADE_" + numGrade + " AS GRADE "
                    + "     FROM       ITEM_CTR_GRADE "
                    + "     WHERE      COD_ITEM = RPAD( ? ,15,' ') "
                    + "     AND        COD_EMPRESA = ? ";
            PreparedStatement stmt = DataBase.getOracleConnection(sysVariaveis.getSID()).prepareStatement(sql);
            stmt.setString(1, codItem);
            stmt.setString(2, sysVariaveis.getCodEmpresa());

            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                numeroGrade = rs.getString("GRADE").trim();
            }

            rs.close();
            stmt.close();

            sql = "     SELECT      DISTINCT COD_GRUPO_GRADE AS GRUPO "
                    + " FROM        ITEM_GRADE "
                    + " WHERE       COD_ITEM = RPAD( ? ,15,' ') "
                    + " AND         NUM_GRADE = ? "
                    + " AND         COD_EMPRESA = ? ";
            stmt = DataBase.getOracleConnection(sysVariaveis.getSID()).prepareStatement(sql);
            stmt.setString(1, codItem);
            stmt.setString(2, numeroGrade);
            stmt.setString(3, sysVariaveis.getCodEmpresa());

            rs = stmt.executeQuery();

            if (rs.next()) {
                grupoGrade = rs.getString("GRUPO").trim();
            }
            rs.close();
            stmt.close();

            if (grupoGrade != null) {
                if (grupoGrade.equals("0")) {
                    sql = "     SELECT      COD_GRADE AS GRADE "
                            + " FROM        ITEM_GRADE "
                            + " WHERE       COD_ITEM = RPAD( ? ,15,' ') "
                            + " AND         NUM_GRADE = ? "
                            + " AND         COD_EMPRESA = ?";
                    stmt = DataBase.getOracleConnection(sysVariaveis.getSID()).prepareStatement(sql);
                    stmt.setString(1, codItem);
                    stmt.setString(2, numeroGrade);
                    stmt.setString(3, sysVariaveis.getCodEmpresa());

                    rs = stmt.executeQuery();

                    while (rs.next()) {
                        toReturn.add(rs.getString("GRADE").trim());
                    }
                    rs.close();
                    stmt.close();
                } else {
                    sql = "     SELECT      COD_GRADE AS GRADE "
                            + " FROM        GRUPO_GRADE "
                            + " WHERE       COD_GRUPO_GRADE = RPAD(?,15,' ') "
                            + " AND         NUM_GRADE = ? "
                            + " AND         COD_EMPRESA = ? ";
                    stmt = DataBase.getOracleConnection(sysVariaveis.getSID()).prepareStatement(sql);
                    stmt.setString(1, grupoGrade);
                    stmt.setString(2, numeroGrade);
                    stmt.setString(3, sysVariaveis.getCodEmpresa());

                    rs = stmt.executeQuery();

                    while (rs.next()) {
                        toReturn.add(rs.getString("GRADE").trim());
                    }
                    rs.close();
                    stmt.close();
                }
            }


        } catch (SQLException ex) {
            Logger.getLogger(cadItemImagemDAO.class.getName()).log(Level.SEVERE, null, ex);
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(cadItemImagemDAO.class.getName()).log(Level.SEVERE, null, ex);
        } catch (FileNotFoundException ex) {
            Logger.getLogger(cadItemImagemDAO.class.getName()).log(Level.SEVERE, null, ex);
        } catch (IOException ex) {
            Logger.getLogger(cadItemImagemDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
        return toReturn;
    }

    public List<Boolean> utilizaGrades(String item) {
        List<Boolean> toReturn = new ArrayList<Boolean>();
        try {
            String sql = " SELECT           NUM_GRADE_1, "
                    + "                     NUM_GRADE_2, "
                    + "                     NUM_GRADE_3, "
                    + "                     NUM_GRADE_4, "
                    + "                     NUM_GRADE_5  "
                    + "    FROM             ITEM_CTR_GRADE "
                    + "    WHERE            COD_ITEM = rpad( ? ,15,' ') "
                    + "    AND              COD_EMPRESA = ? ";
            PreparedStatement stmt = DataBase.getOracleConnection(sysVariaveis.getSID()).prepareStatement(sql);
            stmt.setString(1, item);
            stmt.setString(2, sysVariaveis.getCodEmpresa());

            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                if (rs.getString("NUM_GRADE_1") != null) {
                    toReturn.add(true);
                } else {
                    toReturn.add(false);
                }
                if (rs.getString("NUM_GRADE_2") != null) {
                    toReturn.add(true);
                } else {
                    toReturn.add(false);
                }
                if (rs.getString("NUM_GRADE_3") != null) {
                    toReturn.add(true);
                } else {
                    toReturn.add(false);
                }
                if (rs.getString("NUM_GRADE_4") != null) {
                    toReturn.add(true);
                } else {
                    toReturn.add(false);
                }
                if (rs.getString("NUM_GRADE_5") != null) {
                    toReturn.add(true);
                } else {
                    toReturn.add(false);
                }

            } else {
                toReturn.add(false);
                toReturn.add(false);
                toReturn.add(false);
                toReturn.add(false);
                toReturn.add(false);
            }
            rs.close();
            stmt.close();

        } catch (SQLException ex) {
            Logger.getLogger(cadItemImagemDAO.class.getName()).log(Level.SEVERE, null, ex);
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(cadItemImagemDAO.class.getName()).log(Level.SEVERE, null, ex);
        } catch (FileNotFoundException ex) {
            Logger.getLogger(cadItemImagemDAO.class.getName()).log(Level.SEVERE, null, ex);
        } catch (IOException ex) {
            Logger.getLogger(cadItemImagemDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
        return toReturn;
    }

    public boolean gravarImg(String item, String grade1, String grade2, String grade3, String grade4, String grade5, String arquivo) {
        boolean toReturn = false;
        try {
            String sql = " INSERT INTO ALB_ITEM_IMAGEM VALUES (?,?,?,?,?,?,?,?) ";
            PreparedStatement stmt = DataBase.getOracleConnection(sysVariaveis.getSID()).prepareStatement(sql);
            stmt.setString(1, sysVariaveis.getCodEmpresa());
            stmt.setString(2, item);
            stmt.setString(3, grade1);
            stmt.setString(4, grade2);
            stmt.setString(5, grade3);
            stmt.setString(6, grade4);
            stmt.setString(7, grade5);
            stmt.setString(8, arquivo);

            if (stmt.executeUpdate() > 0) {
                toReturn = true;
            }

            stmt.close();

        } catch (SQLException ex) {
            Logger.getLogger(cadItemImagemDAO.class.getName()).log(Level.SEVERE, null, ex);
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(cadItemImagemDAO.class.getName()).log(Level.SEVERE, null, ex);
        } catch (FileNotFoundException ex) {
            Logger.getLogger(cadItemImagemDAO.class.getName()).log(Level.SEVERE, null, ex);
        } catch (IOException ex) {
            Logger.getLogger(cadItemImagemDAO.class.getName()).log(Level.SEVERE, null, ex);
        }

        return toReturn;
    }

    public List<cadItemImagem> lstArquivoItem(String codItem) {
        List<cadItemImagem> toReturn = new LinkedList<cadItemImagem>();
        try {
            PreparedStatement stmt;
            if (codItem.equals("")) {
                String sql = "  SELECT          ARQUIVO, COD_ITEM "
                        + "     FROM            ALB_ITEM_IMAGEM "
                        + "     WHERE           COD_EMPRESA = ? "
                        + "     GROUP BY        ARQUIVO,COD_ITEM ";

                stmt = DataBase.getOracleConnection(sysVariaveis.getSID()).prepareStatement(sql);
                stmt.setString(1, sysVariaveis.getCodEmpresa());
            } else {
                String sql = "  SELECT          ARQUIVO, COD_ITEM "
                        + "     FROM            ALB_ITEM_IMAGEM "
                        + "     WHERE           COD_EMPRESA = ? "
                        + "     AND             COD_ITEM LIKE rpad( ? ,15,' ') "
                        + "     GROUP BY        ARQUIVO,COD_ITEM ";

                stmt = DataBase.getOracleConnection(sysVariaveis.getSID()).prepareStatement(sql);
                stmt.setString(1, sysVariaveis.getCodEmpresa());
                stmt.setString(2, codItem);
            }

            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                cadItemImagem cad = new cadItemImagem();
                cad.setArquivo(rs.getString("ARQUIVO").trim());
                cad.setCodItem(rs.getString("COD_ITEM").trim());
                toReturn.add(cad);
            }
            rs.close();
            stmt.close();

        } catch (SQLException ex) {
            Logger.getLogger(cadItemImagemDAO.class.getName()).log(Level.SEVERE, null, ex);
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(cadItemImagemDAO.class.getName()).log(Level.SEVERE, null, ex);
        } catch (FileNotFoundException ex) {
            Logger.getLogger(cadItemImagemDAO.class.getName()).log(Level.SEVERE, null, ex);
        } catch (IOException ex) {
            Logger.getLogger(cadItemImagemDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
        return toReturn;
    }

    public List<String> codGradesConsulta(int numGrade, String codItem, String arquivo) {
        List<String> toReturn = new ArrayList<String>();
        try {
            String sql = " SELECT           COD_GRADE_" + numGrade + " AS GRADE "
                    + "    FROM             ALB_ITEM_IMAGEM "
                    + "    WHERE            COD_EMPRESA = ? "
                    + "    AND              COD_ITEM = rpad( ? ,15,' ') "
                    + "    AND              ARQUIVO = ? ";
            PreparedStatement stmt = DataBase.getOracleConnection(sysVariaveis.getSID()).prepareStatement(sql);
            stmt.setString(1, sysVariaveis.getCodEmpresa());
            stmt.setString(2, codItem);
            stmt.setString(3, arquivo);

            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                toReturn.add(rs.getString("GRADE").trim());
            }
            rs.close();
            stmt.close();

        } catch (SQLException ex) {
            Logger.getLogger(cadItemImagemDAO.class.getName()).log(Level.SEVERE, null, ex);
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(cadItemImagemDAO.class.getName()).log(Level.SEVERE, null, ex);
        } catch (FileNotFoundException ex) {
            Logger.getLogger(cadItemImagemDAO.class.getName()).log(Level.SEVERE, null, ex);
        } catch (IOException ex) {
            Logger.getLogger(cadItemImagemDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
        return toReturn;
    }

    public boolean deleteImagemItem(String codItem, String arquivo) {
        boolean toReturn = false;
        try {
            String sql = "  DELETE          FROM ALB_ITEM_IMAGEM "
                    + "     WHERE           COD_EMPRESA = ? "
                    + "     AND             COD_ITEM = rpad( ? ,15,' ') "
                    + "     AND             ARQUIVO = ? ";
            PreparedStatement stmt = DataBase.getOracleConnection(sysVariaveis.getSID()).prepareStatement(sql);
            stmt.setString(1, sysVariaveis.getCodEmpresa());
            stmt.setString(2, codItem);
            stmt.setString(3, arquivo);

            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                toReturn = true;
            }
            stmt.close();

        } catch (SQLException ex) {
            Logger.getLogger(cadItemImagemDAO.class.getName()).log(Level.SEVERE, null, ex);
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(cadItemImagemDAO.class.getName()).log(Level.SEVERE, null, ex);
        } catch (FileNotFoundException ex) {
            Logger.getLogger(cadItemImagemDAO.class.getName()).log(Level.SEVERE, null, ex);
        } catch (IOException ex) {
            Logger.getLogger(cadItemImagemDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
        return toReturn;
    }
}
