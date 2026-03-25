/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package br.com.alberflex.model.dao;

import API.sysVariaveis;
import br.com.alberflex.dba.DataBase;
import br.com.alberflex.model.dto.TabelaPreco;
import java.math.BigDecimal;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author ddalalibera
 */
public class TabelaPrecoDAO {

    private String tabelaTemp = "ALB_TMP_PRECO_COMB_" + sysVariaveis.getUser().toUpperCase();

    public List<TabelaPreco> tblInit(int numListPreco) {
        List<TabelaPreco> toReturn = new LinkedList<TabelaPreco>();
        String sql = "  SELECT      I.COD_ITEM, I.DEN_ITEM, DECODE(A.PRE_UNIT,NULL,0,A.PRE_UNIT) PRE_UNIT"
                + "     FROM        ITEM I, (SELECT * FROM ALB_PRECO_ITEM AI "
                + "                         WHERE AI.NUM_LIST_PRECO = " + numListPreco + " "
                + "                         AND AI.COD_EMPRESA = " + sysVariaveis.getCodEmpresa() + ") A"
                + "     WHERE       I.IES_TIP_ITEM = 'F' "
                + "     AND         I.COD_EMPRESA = ? "
                + "     AND         SUBSTR(I.COD_ITEM,0,2) NOT IN ('PE','FL','EM') "
                + "     AND         I.COD_EMPRESA = A.COD_EMPRESA(+) "
                + "     AND         I.COD_ITEM = A.COD_ITEM(+) "
                + "     ORDER BY    I.COD_ITEM ";
        try {
            PreparedStatement stmt = DataBase.getOracleConnection(sysVariaveis.getSID()).prepareStatement(sql);
            stmt.setString(1, sysVariaveis.getCodEmpresa());
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                TabelaPreco tbl = new TabelaPreco();

                tbl.setCodItem(rs.getString("COD_ITEM").trim());
                tbl.setDescricao(rs.getString("DEN_ITEM").trim());
                tbl.setVlBase(rs.getBigDecimal("PRE_UNIT"));

                toReturn.add(tbl);
            }

            rs.close();
            stmt.close();
        } catch (Exception ex) {
            Logger.getLogger(TabelaPrecoDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
        return toReturn;
    }

    public List<TabelaPreco> tblSelect(String item, int numListPreco) {
        List<TabelaPreco> toReturn = new LinkedList<TabelaPreco>();
        String sql = "  SELECT      I.COD_ITEM, I.DEN_ITEM, DECODE(A.PRE_UNIT,NULL,0,A.PRE_UNIT) PRE_UNIT"
                + "     FROM        ITEM I, (SELECT * FROM ALB_PRECO_ITEM AI "
                + "                         WHERE AI.NUM_LIST_PRECO = " + numListPreco + " "
                + "                         AND AI.COD_EMPRESA = " + sysVariaveis.getCodEmpresa() + ") A"
                + "     WHERE       I.COD_EMPRESA = ? ";
        if (item.indexOf("%") >= 0) {
            sql += "     AND         I.COD_ITEM LIKE ? ";
        } else {
            sql += "     AND         I.COD_ITEM = RPAD(?,15) ";
        }
        sql += "     AND         I.COD_EMPRESA = A.COD_EMPRESA(+) "
                + "     AND         I.COD_ITEM = A.COD_ITEM(+) "
                + "     AND         I.IES_TIP_ITEM IN ('F','P') "
                + "     ORDER BY    I.COD_ITEM ";
        try {
            PreparedStatement stmt = DataBase.getOracleConnection(sysVariaveis.getSID()).prepareStatement(sql);
            stmt.setString(1, sysVariaveis.getCodEmpresa());
            stmt.setString(2, item);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                TabelaPreco tbl = new TabelaPreco();

                tbl.setCodItem(rs.getString("COD_ITEM").trim());
                tbl.setDescricao(rs.getString("DEN_ITEM").trim());
                tbl.setVlBase(rs.getBigDecimal("PRE_UNIT"));

                toReturn.add(tbl);
            }

            rs.close();
            stmt.close();
        } catch (Exception ex) {
            Logger.getLogger(TabelaPrecoDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
        return toReturn;
    }

    public void atualizaPreco(String item, BigDecimal valor, int numListPreco) {
        String sql = " SELECT COUNT(*) "
                + " FROM ALB_PRECO_ITEM "
                + " WHERE COD_ITEM = RPAD(?,15) "
                + " AND NUM_LIST_PRECO = ? "
                + " AND COD_EMPRESA = ? ";
        try {
            PreparedStatement stmt = DataBase.getOracleConnection(sysVariaveis.getSID()).prepareStatement(sql);
            stmt.setString(1, item);
            stmt.setInt(2, numListPreco);
            stmt.setString(3, sysVariaveis.getCodEmpresa());
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                if (rs.getInt(1) > 0) {
                    sql = " UPDATE ALB_PRECO_ITEM "
                            + " SET PRE_UNIT = ? "
                            + " WHERE COD_ITEM = RPAD(?,15) "
                            + " AND NUM_LIST_PRECO = ? "
                            + " AND COD_EMPRESA = ?";
                    try {
                        PreparedStatement stm = DataBase.getOracleConnection(sysVariaveis.getSID()).prepareStatement(sql);
                        stm.setBigDecimal(1, valor);
                        stm.setString(2, item);
                        stm.setInt(3, numListPreco);
                        stm.setString(4, sysVariaveis.getCodEmpresa());
                        stm.execute();

                        stm.close();
                    } catch (Exception ex) {
                        Logger.getLogger(TabelaPrecoDAO.class.getName()).log(Level.SEVERE, null, ex);
                    }
                } else {
                    sql = " INSERT INTO ALB_PRECO_ITEM "
                            + " (COD_EMPRESA,COD_ITEM,NUM_LIST_PRECO, PRE_UNIT) "
                            + " VALUES(?,?,?,?)";
                    try {
                        PreparedStatement stm = DataBase.getOracleConnection(sysVariaveis.getSID()).prepareStatement(sql);
                        stm.setString(1, sysVariaveis.getCodEmpresa());
                        stm.setString(2, item);
                        stm.setInt(3, numListPreco);
                        stm.setBigDecimal(4, valor);
                        stm.execute();

                        stm.close();
                    } catch (Exception ex) {
                        Logger.getLogger(TabelaPrecoDAO.class.getName()).log(Level.SEVERE, null, ex);
                    }
                }
            }

            rs.close();
            stmt.close();
        } catch (Exception ex) {
            Logger.getLogger(TabelaPrecoDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    public void atualizaPrecoGrade(String item, int numGrade, String grade, int numListPreco, BigDecimal valor) {
        String sql = " SELECT COUNT(*) "
                + " FROM ALB_PRECO_ITEM_GRADE "
                + " WHERE COD_EMPRESA = ? "
                + " AND COD_ITEM = RPAD(?,15) "
                + " AND NUM_LIST_PRECO = ? "
                + " AND NUM_GRADE = ? "
                + " AND COD_GRADE = RPAD(?,15) ";
        try {
            PreparedStatement stmt = DataBase.getOracleConnection(sysVariaveis.getSID()).prepareStatement(sql);
            stmt.setString(1, sysVariaveis.getCodEmpresa());
            stmt.setString(2, item);
            stmt.setInt(3, numListPreco);
            stmt.setInt(4, numGrade);
            stmt.setString(5, grade);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                if (rs.getInt(1) > 0) {
                    sql = " UPDATE ALB_PRECO_ITEM_GRADE "
                            + " SET PRE_UNIT = ? "
                            + " WHERE COD_EMPRESA = ? "
                            + " AND COD_ITEM = RPAD(?,15) "
                            + " AND NUM_LIST_PRECO = ? "
                            + " AND NUM_GRADE = ? "
                            + " AND COD_GRADE = RPAD(?,15) ";
                    try {
                        PreparedStatement stm = DataBase.getOracleConnection(sysVariaveis.getSID()).prepareStatement(sql);
                        stm.setBigDecimal(1, valor);
                        stm.setString(2, sysVariaveis.getCodEmpresa());
                        stm.setString(3, item);
                        stm.setInt(4, numListPreco);
                        stm.setInt(5, numGrade);
                        stm.setString(6, grade);
                        stm.execute();

                        stm.close();
                    } catch (Exception ex) {
                        Logger.getLogger(TabelaPrecoDAO.class.getName()).log(Level.SEVERE, null, ex);
                    }
                } else {
                    sql = " INSERT INTO ALB_PRECO_ITEM_GRADE "
                            + " (COD_EMPRESA,COD_ITEM,NUM_LIST_PRECO,NUM_GRADE,COD_GRADE,PRE_UNIT) "
                            + " VALUES(?,?,?,?,?,?)";
                    try {
                        PreparedStatement stm = DataBase.getOracleConnection(sysVariaveis.getSID()).prepareStatement(sql);
                        stm.setString(1, sysVariaveis.getCodEmpresa());
                        stm.setString(2, item);
                        stm.setInt(3, numListPreco);
                        stm.setInt(4, numGrade);
                        stm.setString(5, grade);
                        stm.setBigDecimal(6, valor);
                        stm.execute();

                        stm.close();
                    } catch (Exception ex) {
                        Logger.getLogger(TabelaPrecoDAO.class.getName()).log(Level.SEVERE, null, ex);
                    }
                }
            }

            rs.close();
            stmt.close();
        } catch (Exception ex) {
            Logger.getLogger(TabelaPrecoDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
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
                if (rs.getString("GRADE") != null) {
                    numeroGrade = rs.getString("GRADE").trim();
                }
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
        } catch (Exception ex) {
            Logger.getLogger(TabelaPrecoDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
        return toReturn;
    }

    public String descGrade(String item, int numGrade, String grade) {
        String toReturn = "";
        String sql = " SELECT ALB_DESC_GRADE ( ?, ?, ?,?)FROM DUAL ";
        try {
            PreparedStatement stmt = DataBase.getOracleConnection(sysVariaveis.getSID()).prepareStatement(sql);
            stmt.setString(1, item);
            stmt.setInt(2, numGrade);
            stmt.setString(3, grade);
            stmt.setString(4, sysVariaveis.getCodEmpresa());
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                toReturn = rs.getString(1);
            }

            rs.close();
            stmt.close();
        } catch (Exception ex) {
            Logger.getLogger(TabelaPrecoDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
        return toReturn;
    }

    public BigDecimal preUnitGrade(String item, int numListaPreco, int numGrade, String grade) {
        BigDecimal toReturn = BigDecimal.ZERO;
        String sql = "  SELECT      PRE_UNIT "
                + "     FROM        ALB_PRECO_ITEM_GRADE "
                + "     WHERE       COD_EMPRESA = ? "
                + "     AND         COD_ITEM = RPAD(?,15) "
                + "     AND         NUM_LIST_PRECO = ? "
                + "     AND         NUM_GRADE = ? "
                + "     AND         COD_GRADE = RPAD(?,15) ";
        try {
            PreparedStatement stmt = DataBase.getOracleConnection(sysVariaveis.getSID()).prepareStatement(sql);
            stmt.setString(1, sysVariaveis.getCodEmpresa());
            stmt.setString(2, item);
            stmt.setInt(3, numListaPreco);
            stmt.setInt(4, numGrade);
            stmt.setString(5, grade);

            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                toReturn = rs.getBigDecimal(1);
            }

            rs.close();
            stmt.close();
        } catch (Exception ex) {
            Logger.getLogger(TabelaPrecoDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
        return toReturn;
    }

    public List<String> listPreco() {
        List<String> toReturn = new ArrayList<String>();
        String sql = "  SELECT      NUM_LIST_PRECO, DEN_LIST_PRECO "
                + "     FROM        DESC_PRECO_MEST "
                + "     WHERE       DAT_FIM_VIG > SYSDATE "
                + "     AND         COD_EMPRESA = ? ";
        try {
            PreparedStatement stmt = DataBase.getOracleConnection(sysVariaveis.getSID()).prepareStatement(sql);
            stmt.setString(1, sysVariaveis.getCodEmpresa());

            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                toReturn.add(rs.getString(1).trim() + ";" + rs.getString(2).trim());
            }

            rs.close();
            stmt.close();
        } catch (Exception ex) {
            Logger.getLogger(TabelaPrecoDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
        return toReturn;
    }

    public String nomeGrade(int numGrade, String codItem) {
        String toReturn = "X";
        String numeroGrade = "X";
        try {
            String sql = "  SELECT     decode(NUM_GRADE_" + numGrade + ",null,'X',NUM_GRADE_" + numGrade + ") AS GRADE "
                    + "     FROM       ITEM_CTR_GRADE "
                    + "     WHERE      COD_ITEM = RPAD( ? ,15,' ') "
                    + "     AND        COD_EMPRESA = ? ";
            PreparedStatement stmt1 = DataBase.getOracleConnection(sysVariaveis.getSID()).prepareStatement(sql);
            stmt1.setString(1, codItem);
            stmt1.setString(2, sysVariaveis.getCodEmpresa());

            ResultSet rs1 = stmt1.executeQuery();

            if (rs1.next()) {
                numeroGrade = rs1.getString("GRADE").trim();
            }

            rs1.close();
            stmt1.close();

            if (!numeroGrade.equals("X")) {
                sql = " SELECT DEN_GRADE_REDUZ FROM GRADE WHERE COD_GRADE = ? AND COD_EMPRESA = ? ";
                PreparedStatement stmt = DataBase.getOracleConnection(sysVariaveis.getSID()).prepareStatement(sql);
                stmt.setString(1, numeroGrade);
                stmt.setString(2, sysVariaveis.getCodEmpresa());

                ResultSet rs = stmt.executeQuery();

                if (rs.next()) {
                    toReturn = rs.getString("DEN_GRADE_REDUZ").trim();
                }
                rs.close();
                stmt.close();
            }

        } catch (Exception ex) {
            Logger.getLogger(TabelaPrecoDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
        return toReturn;
    }

    public List<TabelaPreco> selectGradeCombinado(String codItem) {
        List<TabelaPreco> toReturn = new ArrayList<TabelaPreco>();
        String sql = " SELECT COD_GRADE_1,COD_GRADE_2,COD_GRADE_3,COD_GRADE_4,COD_GRADE_5,PRE_UNIT "
                + " FROM ALB_PRECO_ITEM_GRADE_COMB "
                + " WHERE COD_EMPRESA  = ? "
                + " AND COD_ITEM = RPAD(?,15) ";
        try {
            PreparedStatement stmt = DataBase.getOracleConnection(sysVariaveis.getSID()).prepareStatement(sql);
            stmt.setString(1, sysVariaveis.getCodEmpresa());
            stmt.setString(2, codItem);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                TabelaPreco tab = new TabelaPreco();

                tab.setCodGrade1(rs.getString("COD_GRADE_1"));
                tab.setCodGrade2(rs.getString("COD_GRADE_2"));
                tab.setCodGrade3(rs.getString("COD_GRADE_3"));
                tab.setCodGrade4(rs.getString("COD_GRADE_4"));
                tab.setCodGrade5(rs.getString("COD_GRADE_5"));
                tab.setVlBase(rs.getBigDecimal("PRE_UNIT"));

                toReturn.add(tab);
            }

            rs.close();
            stmt.close();
        } catch (Exception ex) {
            Logger.getLogger(TabelaPrecoDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
        return toReturn;
    }

    public void deleteGradeComb(String item, int numListPreco, String grade1, String grade2, String grade3, String grade4, String grade5) {
        String sql = " DELETE FROM ALB_PRECO_ITEM_GRADE_COMB "
                + " WHERE COD_EMPRESA = ? "
                + " AND COD_ITEM = RPAD(?,15) "
                + " AND NUM_LIST_PRECO = ? "
                + " AND COD_GRADE_1 = RPAD(?,15) "
                + " AND COD_GRADE_2 = RPAD(?,15) "
                + " AND COD_GRADE_3 = RPAD(?,15) "
                + " AND COD_GRADE_4 = RPAD(?,15) "
                + " AND COD_GRADE_5 = RPAD(?,15) ";
        try {
            PreparedStatement stmt = DataBase.getOracleConnection(sysVariaveis.getSID()).prepareStatement(sql);
            stmt.setString(1, sysVariaveis.getCodEmpresa());
            stmt.setString(2, item);
            stmt.setInt(3, numListPreco);
            stmt.setString(4, grade1);
            stmt.setString(5, grade2);
            stmt.setString(6, grade3);
            stmt.setString(7, grade4);
            stmt.setString(8, grade5);
            stmt.execute();
            stmt.close();
        } catch (Exception ex) {
            Logger.getLogger(TabelaPrecoDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    public boolean deleteGradeComb(String item, int numListPreco) {
        boolean toReturn = false;
        String sql = " DELETE FROM ALB_PRECO_ITEM_GRADE_COMB "
                + " WHERE COD_EMPRESA = ? "
                + " AND COD_ITEM = RPAD(?,15) "
                + " AND NUM_LIST_PRECO = ? ";
        try {
            PreparedStatement stmt = DataBase.getOracleConnection(sysVariaveis.getSID()).prepareStatement(sql);
            stmt.setString(1, sysVariaveis.getCodEmpresa());
            stmt.setString(2, item);
            stmt.setInt(3, numListPreco);
            if (stmt.execute()) {
                toReturn = true;
            }
            stmt.close();
        } catch (Exception ex) {
            Logger.getLogger(TabelaPrecoDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
        return toReturn;
    }

    public boolean insertGradeComb(String item, int numListPreco, String grade1, String grade2, String grade3, String grade4, String grade5, BigDecimal valor) {
        boolean toReturn = false;
        String sql = " INSERT INTO ALB_PRECO_ITEM_GRADE_COMB "
                + " (cod_empresa, cod_item, cod_grade_1, cod_grade_2, cod_grade_3, cod_grade_4, cod_grade_5,num_list_preco,pre_unit) "
                + " VALUES (?,?,?,?,?,?,?,?,?) ";
        try {
            PreparedStatement stmt = DataBase.getOracleConnection(sysVariaveis.getSID()).prepareStatement(sql);
            stmt.setString(1, sysVariaveis.getCodEmpresa());
            stmt.setString(2, item);
            stmt.setString(3, grade1);
            stmt.setString(4, grade2);
            stmt.setString(5, grade3);
            stmt.setString(6, grade4);
            stmt.setString(7, grade5);
            stmt.setInt(8, numListPreco);
            stmt.setBigDecimal(9, valor);
            if (stmt.execute()) {
                toReturn = true;
            }
            stmt.close();
        } catch (Exception ex) {
            Logger.getLogger(TabelaPrecoDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
        return toReturn;
    }

    public void criarTabelaUser(String codItem, int numListPreco) {
        String sql = " SELECT TABLE_NAME "
                + " FROM USER_TABLES "
                + " WHERE TABLE_NAME = ? ";
        try {
            PreparedStatement stm = DataBase.getOracleConnection(sysVariaveis.getSID()).prepareStatement(sql);
            stm.setString(1, tabelaTemp);
            ResultSet rs = stm.executeQuery();
            String sql1;
            while (rs.next()) {
                sql1 = " DROP TABLE " + tabelaTemp;
                PreparedStatement stmt = DataBase.getOracleConnection(sysVariaveis.getSID()).prepareStatement(sql1);
                stmt.execute();
                stmt.close();
            }
            sql1 = " CREATE TABLE " + tabelaTemp + " as "
                    + " SELECT * FROM ALB_PRECO_ITEM_GRADE_COMB "
                    + " WHERE COD_ITEM = RPAD('"+codItem+"',15) "
                    + " AND NUM_LIST_PRECO = '"+numListPreco+"' "
                    + " AND COD_EMPRESA = '"+sysVariaveis.getCodEmpresa()+"' ";

            PreparedStatement stmt = DataBase.getOracleConnection(sysVariaveis.getSID()).prepareStatement(sql1);
            stmt.execute();
            stmt.close();

            rs.close();
            stm.close();

        } catch (Exception ex) {
            Logger.getLogger(AnaliseCustoGerencialDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
}
