/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package br.com.alberflex.model.dao;

import API.sysVariaveis;
import br.com.alberflex.dba.DataBase;
import br.com.alberflex.model.dto.AnaliseCustoGerencial;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.math.BigDecimal;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import br.com.alberflex.util.StrMethods;

/**
 *
 * @author ddalalibera
 */
public class AnaliseCustoGerencialTblCustoDAO {

    private final String tabela = "ALB_SGA_GER004";
    private static int sequencia = 0;

    public static int getSeq() {
        return ++sequencia;
    }

    public List<AnaliseCustoGerencial> codItemLike(String item) {
        List<AnaliseCustoGerencial> toReturn = new LinkedList<AnaliseCustoGerencial>();
        try {
            String sql = "  SELECT      COD_ITEM, DEN_ITEM "
                    + "     FROM        ITEM "
                    + "     WHERE       (COD_ITEM LIKE ? OR COD_ITEM = RPAD(?,15,' ')) "
                    + "     AND         COD_EMPRESA = ? "
                    + "     ORDER BY    COD_ITEM ";

            PreparedStatement stmt = DataBase.getOracleConnection(sysVariaveis.getSID()).prepareStatement(sql);
            stmt.setString(1, item);
            stmt.setString(2, item);
            stmt.setString(3, sysVariaveis.getCodEmpresa());
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                AnaliseCustoGerencial set = new AnaliseCustoGerencial();
                set.setCodItem(rs.getString("COD_ITEM").trim());
                set.setDescItem(rs.getString("DEN_ITEM").trim());
                toReturn.add(set);
            }

            rs.close();
            stmt.close();

        } catch (ClassNotFoundException ex) {
            Logger.getLogger(AnaliseCustoGerencialTblCustoDAO.class.getName()).log(Level.SEVERE, null, ex);
        } catch (FileNotFoundException ex) {
            Logger.getLogger(AnaliseCustoGerencialTblCustoDAO.class.getName()).log(Level.SEVERE, null, ex);
        } catch (IOException ex) {
            Logger.getLogger(AnaliseCustoGerencialTblCustoDAO.class.getName()).log(Level.SEVERE, null, ex);
        } catch (SQLException ex) {
            Logger.getLogger(AnaliseCustoGerencialTblCustoDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
        return toReturn;
    }

    public boolean utilizaGrades(String item) {
        boolean toReturn = false;
        try {
            String sql = " SELECT           NUM_GRADE_1  "
                    + "    FROM             ITEM_CTR_GRADE "
                    + "    WHERE            COD_ITEM = rpad( ? ,15,' ') "
                    + "    AND              COD_EMPRESA = ? ";
            PreparedStatement stmt = DataBase.getOracleConnection(sysVariaveis.getSID()).prepareStatement(sql);
            stmt.setString(1, item);
            stmt.setString(2, sysVariaveis.getCodEmpresa());

            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                if (rs.getString("NUM_GRADE_1") != null) {
                    toReturn = true;
                } else {
                    toReturn = false;
                }
            } else {
                toReturn = false;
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

    public String codItem(String item) {
        String toReturn = "";
        try {
            String sql = "  SELECT      COD_ITEM, DEN_ITEM "
                    + "     FROM        ITEM "
                    + "     WHERE       COD_ITEM = RPAD(?,15,' ') "
                    + "     AND         COD_EMPRESA = ? "
                    + "     ORDER BY    COD_ITEM ";

            PreparedStatement stmt = DataBase.getOracleConnection(sysVariaveis.getSID()).prepareStatement(sql);
            stmt.setString(1, item);
            stmt.setString(2, sysVariaveis.getCodEmpresa());
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                toReturn = (rs.getString("DEN_ITEM").trim());
            }

            rs.close();
            stmt.close();

        } catch (ClassNotFoundException ex) {
            Logger.getLogger(AnaliseCustoGerencialTblCustoDAO.class.getName()).log(Level.SEVERE, null, ex);
        } catch (FileNotFoundException ex) {
            Logger.getLogger(AnaliseCustoGerencialTblCustoDAO.class.getName()).log(Level.SEVERE, null, ex);
        } catch (IOException ex) {
            Logger.getLogger(AnaliseCustoGerencialTblCustoDAO.class.getName()).log(Level.SEVERE, null, ex);
        } catch (SQLException ex) {
            Logger.getLogger(AnaliseCustoGerencialTblCustoDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
        return toReturn;
    }

    public BigDecimal sumItemPai_path(String link_pai) {
        BigDecimal toReturn = null;
        try {
            String sql = "  SELECT      Sum(vr_final) VALOR"
                    + "     FROM        " + tabela + " "
                    + "     WHERE       link_pai = ? "
                    + "     and cod_empresa = ? "
                    + "     and cod_usuario = rpad(?,8,' ')";

            PreparedStatement stmt = DataBase.getOracleConnection(sysVariaveis.getSID()).prepareStatement(sql);
            stmt.setString(1, link_pai);
            stmt.setString(2, sysVariaveis.getCodEmpresa());
            stmt.setString(3, sysVariaveis.getUser());
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                toReturn = (rs.getBigDecimal("VALOR"));
            }

            rs.close();
            stmt.close();

        } catch (ClassNotFoundException ex) {
            Logger.getLogger(AnaliseCustoGerencialTblCustoDAO.class.getName()).log(Level.SEVERE, null, ex);
        } catch (FileNotFoundException ex) {
            Logger.getLogger(AnaliseCustoGerencialTblCustoDAO.class.getName()).log(Level.SEVERE, null, ex);
        } catch (IOException ex) {
            Logger.getLogger(AnaliseCustoGerencialTblCustoDAO.class.getName()).log(Level.SEVERE, null, ex);
        } catch (SQLException ex) {
            Logger.getLogger(AnaliseCustoGerencialTblCustoDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
        return toReturn;
    }

    public List<AnaliseCustoGerencial> descItemLike(String desc) {
        List<AnaliseCustoGerencial> toReturn = new LinkedList<AnaliseCustoGerencial>();
        try {
            String sql = "  SELECT      COD_ITEM, DEN_ITEM "
                    + "     FROM        ITEM "
                    + "     WHERE       DEN_ITEM LIKE ? "
                    + "     AND         COD_EMPRESA = ? "
                    + "     ORDER BY    COD_ITEM ";

            PreparedStatement stmt = DataBase.getOracleConnection(sysVariaveis.getSID()).prepareStatement(sql);
            stmt.setString(1, desc);
            stmt.setString(2, sysVariaveis.getCodEmpresa());
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                AnaliseCustoGerencial set = new AnaliseCustoGerencial();
                set.setCodItem(rs.getString("COD_ITEM").trim());
                set.setDescItem(rs.getString("DEN_ITEM").trim());
                toReturn.add(set);
            }

            rs.close();
            stmt.close();

        } catch (ClassNotFoundException ex) {
            Logger.getLogger(AnaliseCustoGerencialTblCustoDAO.class.getName()).log(Level.SEVERE, null, ex);
        } catch (FileNotFoundException ex) {
            Logger.getLogger(AnaliseCustoGerencialTblCustoDAO.class.getName()).log(Level.SEVERE, null, ex);
        } catch (IOException ex) {
            Logger.getLogger(AnaliseCustoGerencialTblCustoDAO.class.getName()).log(Level.SEVERE, null, ex);
        } catch (SQLException ex) {
            Logger.getLogger(AnaliseCustoGerencialTblCustoDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
        return toReturn;
    }

    public List<String> codGrades(int numGrade, String codItem) {
        List<String> toReturn = new ArrayList<String>();
        String numeroGrade = "X";
        String grupoGrade = null;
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
                sql = "     SELECT      DISTINCT COD_GRUPO_GRADE AS GRUPO "
                        + " FROM        ITEM_GRADE "
                        + " WHERE       COD_ITEM = RPAD( ? ,15,' ') "
                        + " AND         NUM_GRADE = ? "
                        + " AND         COD_EMPRESA = ? ";
                PreparedStatement stmt = DataBase.getOracleConnection(sysVariaveis.getSID()).prepareStatement(sql);
                stmt.setString(1, codItem);
                stmt.setString(2, numeroGrade);
                stmt.setString(3, sysVariaveis.getCodEmpresa());

                ResultSet rs = stmt.executeQuery();

                if (rs.next()) {
                    grupoGrade = rs.getString("GRUPO").trim();
                }
                rs.close();
                stmt.close();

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
                        toReturn.add(rs.getString("GRADE").trim() + " - " + descGrade(codItem, numGrade, rs.getString("GRADE")));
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
                        toReturn.add(rs.getString("GRADE").trim() + " - " + descGrade(codItem, numGrade, rs.getString("GRADE")));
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

    public String nomeGrade(int numGrade, String codItem) {
        String toReturn = null;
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

    public String descGrade(String codItem, int numGrade, String codGrade) {
        String toReturn = "";
        try {
            String sql = " SELECT Decode(ALB_DESC_GRADE (?,?,?,?),NULL,' ',ALB_DESC_GRADE (?,?,?,?)) AS DEN_GRADE "
                    + " FROM DUAL ";

            PreparedStatement stmt = DataBase.getOracleConnection(sysVariaveis.getSID()).prepareStatement(sql);
            stmt.setString(1, codItem);
            stmt.setInt(2, numGrade);
            stmt.setString(3, codGrade);
            stmt.setString(4, sysVariaveis.getCodEmpresa());
            stmt.setString(5, codItem);
            stmt.setInt(6, numGrade);
            stmt.setString(7, codGrade);
            stmt.setString(8, sysVariaveis.getCodEmpresa());
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                toReturn = rs.getString("DEN_GRADE").trim();
            }

            rs.close();
            stmt.close();

        } catch (ClassNotFoundException ex) {
            Logger.getLogger(AnaliseCustoGerencialTblCustoDAO.class.getName()).log(Level.SEVERE, null, ex);
        } catch (FileNotFoundException ex) {
            Logger.getLogger(AnaliseCustoGerencialTblCustoDAO.class.getName()).log(Level.SEVERE, null, ex);
        } catch (IOException ex) {
            Logger.getLogger(AnaliseCustoGerencialTblCustoDAO.class.getName()).log(Level.SEVERE, null, ex);
        } catch (SQLException ex) {
            Logger.getLogger(AnaliseCustoGerencialTblCustoDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
        return toReturn;
    }

    public String[] buscaItemDesc(String codItem, String codEmpresa) throws ClassNotFoundException, FileNotFoundException, IOException, SQLException {
        String[] desc = new String[2];
        String sql = " SELECT    DEN_ITEM,"
                + "           IES_TIP_ITEM "
                + " FROM      ITEM "
                + " WHERE     COD_ITEM = RPAD(?,15,' ') "
                + " AND       COD_EMPRESA = ?";
        PreparedStatement pstmt = DataBase.getOracleConnection(sysVariaveis.getSID()).prepareStatement(sql);
        pstmt.setString(1, codItem);
        pstmt.setString(2, codEmpresa);
        ResultSet rs = pstmt.executeQuery();
        if (rs.next()) {
            desc[0] = rs.getString("DEN_ITEM");
            desc[1] = rs.getString("IES_TIP_ITEM");
        } else {
            desc[0] = "Não Encontrado";
            desc[1] = "Não Encontrado";
        }
        pstmt.close();
        rs.close();
        return desc;
    }

    public void listComponItens(String item, String grade1, String grade2, String grade3, String grade4, String grade5, double qtd, double markup, int tipoDeValor, String codVersaoCusto) {
        limparTabelaUser();
        boolean usarEstrut = false;
        String sql = " select count(*) from consumo_teorico_gr "
                + " where cod_item_pai = RPAD(?,15) "
                + " and COD_EMPRESA = ? ";
        try {
            PreparedStatement stmt = DataBase.getOracleConnection(sysVariaveis.getSID()).prepareStatement(sql);
            stmt.setString(1, item.trim());
            stmt.setString(2, sysVariaveis.getCodEmpresa());

            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                usarEstrut = rs.getInt(1) > 0;
            }
            rs.close();
            stmt.close();
        } catch (Exception e) {
            e.printStackTrace();
        }

        if (usarEstrut) {
            sql = " INSERT INTO " + tabela + " "
                    + "     SELECT "
                    + "             I.COD_EMPRESA, "
                    + "             COD_ITEM_PAI, "
                    + "             COD_ITEM_COMPON, "
                    + "             QTD_NECESSARIA,"
                    + "             I.DEN_ITEM,"
                    + "             0, "
                    + "             0, "
                    + "             0, "
                    + "             999999, "
                    + "             0, "
                    + "             ?,"
                    + "             SYS_CONNECT_BY_PATH (Trim(COD_ITEM_PAI),'_') "
                    + "     FROM    consumo_teorico_gr ES1, "
                    + "             ITEM I "
                    + "     CONNECT BY PRIOR "
                    + "             ES1.COD_ITEM_COMPON = ES1.COD_ITEM_PAI"
                    + "     AND     ES1.COD_EMPRESA = ? "
                    + "     AND     ES1.COD_EMPRESA = I.COD_EMPRESA "
                    + "     AND     ES1.COD_ITEM_COMPON = I.COD_ITEM "
                    + "     AND     I.IES_SITUACAO = 'A' "
                    + "     AND     NUM_VERSAO_CUS = ? "
                    /*+ "     AND     ( "
                    + "     (ES1.DAT_VALIDADE_INI IS NULL AND ES1.DAT_VALIDADE_FIM IS NULL) "
                    + "     OR (ES1.DAT_VALIDADE_INI IS NULL AND ES1.DAT_VALIDADE_FIM >= SYSDATE) "
                    + "     OR (ES1.DAT_VALIDADE_FIM IS NULL AND ES1.DAT_VALIDADE_INI <= SYSDATE) "
                    + "     OR (SYSDATE BETWEEN ES1.DAT_VALIDADE_INI AND ES1.DAT_VALIDADE_FIM)) "*/
                    + "     START WITH "
                    + "     ES1.COD_ITEM_PAI = RPAD(?,15,' ') "
                    + "     AND     ES1.COD_EMPRESA = ? "
                    + "     AND     NUM_VERSAO_CUS = ? "
                    + "     AND     (ES1.COD_GRADE_1 = RPAD(?,15,' ') OR ES1.COD_GRADE_1 = ' ') "
                    + "     AND     (ES1.COD_GRADE_2 = RPAD(?,15,' ') OR ES1.COD_GRADE_2 = ' ') "
                    + "     AND     (ES1.COD_GRADE_3 = RPAD(?,15,' ') OR ES1.COD_GRADE_3 = ' ') "
                    + "     AND     (ES1.COD_GRADE_4 = RPAD(?,15,' ') OR ES1.COD_GRADE_4 = ' ') "
                    + "     AND     (ES1.COD_GRADE_5 = RPAD(?,15,' ') OR ES1.COD_GRADE_5 = ' ') "
                    /*+ "     AND     ( "
                    + "     (ES1.DAT_VALIDADE_INI IS NULL AND ES1.DAT_VALIDADE_FIM IS NULL) "
                    + "     OR (ES1.DAT_VALIDADE_INI IS NULL AND ES1.DAT_VALIDADE_FIM >= SYSDATE) "
                    + "     OR (ES1.DAT_VALIDADE_FIM IS NULL AND ES1.DAT_VALIDADE_INI <= SYSDATE) "
                    + "     OR (SYSDATE BETWEEN ES1.DAT_VALIDADE_INI AND ES1.DAT_VALIDADE_FIM))"*/
                    + "     AND     ES1.COD_EMPRESA = I.COD_EMPRESA "
                    + "     AND     ES1.COD_ITEM_COMPON = I.COD_ITEM "
                    + "     AND     I.IES_SITUACAO = 'A' ";
            try {
                PreparedStatement stmt = DataBase.getOracleConnection(sysVariaveis.getSID()).prepareStatement(sql);

                int i = 1;
                stmt.setString(i++, sysVariaveis.getUser());
                stmt.setString(i++, sysVariaveis.getCodEmpresa());
                stmt.setString(i++, codVersaoCusto.split("-")[0].trim());
                stmt.setString(i++, item.trim());
                stmt.setString(i++, sysVariaveis.getCodEmpresa());
                stmt.setString(i++, codVersaoCusto.split("-")[0].trim());
                stmt.setString(i++, grade1);
                stmt.setString(i++, grade2);
                stmt.setString(i++, grade3);
                stmt.setString(i++, grade4);
                stmt.setString(i++, grade5);

                ResultSet rs = stmt.executeQuery();

                rs.close();
                stmt.close();
                updateValor_link("_" + item.trim(), markup, tipoDeValor, codVersaoCusto);


            } catch (Exception e) {
                e.printStackTrace();
            }
        } else {
            sql = " INSERT INTO " + tabela + " "
                    + "values (?,rpad(?,15),0,1,'SEM ESTRUTURA',999999.99,999999.99,999999.99,999999,1,?,rpad(?,15))";
            try {
                PreparedStatement stmt = DataBase.getOracleConnection(sysVariaveis.getSID()).prepareStatement(sql);

                int i = 1;
                stmt.setString(i++, sysVariaveis.getCodEmpresa());
                stmt.setString(i++, item.trim());
                stmt.setString(i++, sysVariaveis.getUser());
                stmt.setString(i++, item.trim());

                ResultSet rs = stmt.executeQuery();

                rs.close();
                stmt.close();
                updateValor_link("_" + item.trim(), markup, tipoDeValor, codVersaoCusto);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public String IES_TIP_ITEM(String codItem) {

        String toReturn = "";
        try {

            String sql = "   SELECT      IES_TIP_ITEM "
                    + "      FROM        ITEM "
                    + "      WHERE       COD_ITEM = RPAD(?,15,' ') "
                    + "      AND         COD_EMPRESA = ?";
            PreparedStatement stmt = DataBase.getOracleConnection(sysVariaveis.getSID()).prepareStatement(sql);
            stmt.setString(1, codItem);
            stmt.setString(2, sysVariaveis.getCodEmpresa());
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                toReturn = rs.getString("IES_TIP_ITEM").trim();
            }
            rs.close();
            stmt.close();

        } catch (ClassNotFoundException ex) {
            Logger.getLogger(AnaliseCustoGerencialTblCustoDAO.class.getName()).log(Level.SEVERE, null, ex);
        } catch (FileNotFoundException ex) {
            Logger.getLogger(AnaliseCustoGerencialTblCustoDAO.class.getName()).log(Level.SEVERE, null, ex);
        } catch (IOException ex) {
            Logger.getLogger(AnaliseCustoGerencialTblCustoDAO.class.getName()).log(Level.SEVERE, null, ex);
        } catch (SQLException ex) {
            Logger.getLogger(AnaliseCustoGerencialTblCustoDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
        return toReturn;
    }

    public String COD_UNID_MED(String codItem) {

        String toReturn = "";
        try {

            String sql = "   SELECT      COD_UNID_MED "
                    + "      FROM        ITEM "
                    + "      WHERE       COD_ITEM = RPAD(?,15,' ') "
                    + "      AND         COD_EMPRESA = ?";
            PreparedStatement stmt = DataBase.getOracleConnection(sysVariaveis.getSID()).prepareStatement(sql);
            stmt.setString(1, codItem);
            stmt.setString(2, sysVariaveis.getCodEmpresa());
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                toReturn = rs.getString("COD_UNID_MED").trim();
            }
            rs.close();
            stmt.close();

        } catch (ClassNotFoundException ex) {
            Logger.getLogger(AnaliseCustoGerencialTblCustoDAO.class.getName()).log(Level.SEVERE, null, ex);
        } catch (FileNotFoundException ex) {
            Logger.getLogger(AnaliseCustoGerencialTblCustoDAO.class.getName()).log(Level.SEVERE, null, ex);
        } catch (IOException ex) {
            Logger.getLogger(AnaliseCustoGerencialTblCustoDAO.class.getName()).log(Level.SEVERE, null, ex);
        } catch (SQLException ex) {
            Logger.getLogger(AnaliseCustoGerencialTblCustoDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
        return toReturn;
    }

    public String dataReferencia(String codItem, int tipoDeValor) {
        String toReturn = "";
        String sql = "";
        try {
            // 0 = Contábil Médio
            // 1 = Contábil Reposição
            // 2 = Última Compra
            // 3 = Custo Gerencial
            if (tipoDeValor == 0 || tipoDeValor == 1) {
                sql = "  SELECT      DECODE(MAX(ANO_MES_REF),NULL,'000000',MAX(ANO_MES_REF)) DATA "
                        + "     FROM        ESTOQUE_HIST "
                        + "     WHERE       COD_ITEM = rpad(?,15,' ') "
                        + "     AND         COD_EMPRESA = ? ";
            } else {
                sql = " SELECT DECODE(Max(DAT_INCLUSAO_SEQ),NULL,'000000',to_char(MAX(DAT_INCLUSAO_SEQ),'YYYYMM')) DATA "
                        + " FROM aviso_rec "
                        + " WHERE COD_ITEM = rpad(?,15,' ') "
                        + " and cod_empresa = ? ";
            }
            PreparedStatement stmt = DataBase.getOracleConnection(sysVariaveis.getSID()).prepareStatement(sql);
            stmt.setString(1, codItem);
            stmt.setString(2, sysVariaveis.getCodEmpresa());
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                toReturn = rs.getString("DATA").trim();
            }
            rs.close();
            stmt.close();

        } catch (ClassNotFoundException ex) {
            Logger.getLogger(AnaliseCustoGerencialTblCustoDAO.class.getName()).log(Level.SEVERE, null, ex);
        } catch (FileNotFoundException ex) {
            Logger.getLogger(AnaliseCustoGerencialTblCustoDAO.class.getName()).log(Level.SEVERE, null, ex);
        } catch (IOException ex) {
            Logger.getLogger(AnaliseCustoGerencialTblCustoDAO.class.getName()).log(Level.SEVERE, null, ex);
        } catch (SQLException ex) {
            Logger.getLogger(AnaliseCustoGerencialTblCustoDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
        return toReturn;
    }

    public double vr_unit(String codItem, String dataRef, int tipoDeValor, String codVersaoCusto, String link) {
        double toReturn = 999999.99;;
        try {
            String sql = "";
            // 0 = Contábil Médio
            // 1 = Contábil Reposição
            // 2 = Última Compra
            // 3 = Custo Gerencial
            switch (tipoDeValor) {
                case 0:
                    if (codItem.trim().equals("SERVICO")) {
                        sql = "SELECT          VR_UNIT AS CUSTO "
                                + " FROM            ALB_SGA_GER004  "
                                + " WHERE           link_pai = ? "
                                + " AND             COD_EMPRESA = ? "
                                + " AND             cod_item = ? "
                                + " AND             COD_USUARIO = RPAD(?,8, ' ') ";
                    } else {
                        sql = " SELECT CUS_UNIT_MEDIO ";
                        sql += " AS CUSTO "
                                + "     FROM        ESTOQUE_HIST "
                                + "     WHERE       ANO_MES_REF = ? "
                                + "     AND         COD_ITEM = ? "
                                + "     AND         COD_EMPRESA = ?"
                                + "     ORDER BY    COD_ITEM ";
                    }
                    break;
                case 1:
                    if (codItem.trim().equals("SERVICO")) {
                        sql = "SELECT          VR_UNIT AS CUSTO "
                                + " FROM            ALB_SGA_GER004  "
                                + " WHERE           link_pai = ? "
                                + " AND             COD_EMPRESA = ? "
                                + " AND             cod_item = ? "
                                + " AND             COD_USUARIO = RPAD(?,8, ' ') ";
                    } else {
                        sql = " SELECT CUS_UNIT_MEDIO_REP ";
                        sql += " AS CUSTO "
                                + "     FROM        ESTOQUE_HIST "
                                + "     WHERE       ANO_MES_REF = ? "
                                + "     AND         COD_ITEM = ? "
                                + "     AND         COD_EMPRESA = ?"
                                + "     ORDER BY    COD_ITEM ";
                    }
                    break;
                case 2:
                    if (codItem.trim().equals("SERVICO")) {
                        sql = "SELECT          VR_UNIT AS CUSTO "
                                + " FROM            ALB_SGA_GER004  "
                                + " WHERE           link_pai = ? "
                                + " AND             COD_EMPRESA = ? "
                                + " AND             cod_item = ? "
                                + " AND             COD_USUARIO = RPAD(?,8, ' ') ";
                    } else {
                        sql = "SELECT Round((a.PRE_UNIT_NF - ( a.VAL_ICMS_ITEM_C / a.QTD_RECEBIDA )) / Decode(s.FAT_CONVER_UNID,NULL,1,s.FAT_CONVER_UNID),6) "
                                + "AS CUSTO "
                                + "FROM aviso_rec a, ordem_sup s "
                                + "WHERE a.cod_empresa = ? "
                                + "AND a.cod_empresa = s.cod_empresa(+) "
                                + "AND a.num_oc = s.num_oc(+) "
                                + "AND (s.num_oc IS NULL OR s.IES_VERSAO_ATUAL = 'S') "
                                + "AND a.cod_item = ? "
                                + "and a.num_aviso_rec IN (SELECT Max(num_aviso_rec) "
                                + "                        FROM aviso_rec"
                                + "                      WHERE cod_empresa = ? "
                                + "                      AND cod_item = ? )";
                    }
                    break;
                case 3:
                    if (codItem.trim().equals("SERVICO")) {
                        sql = "SELECT          VR_UNIT AS CUSTO "
                                + " FROM            ALB_SGA_GER004  "
                                + " WHERE           link_pai = ? "
                                + " AND             COD_EMPRESA = ? "
                                + " AND             cod_item = ? "
                                + " AND             COD_USUARIO = RPAD(?,8, ' ') ";
                    } else {
                        sql = " SELECT VAL_BASE AS CUSTO  "
                                + " FROM ITEM_CUSTO_REP "
                                + " WHERE COD_EMPRESA = ? "
                                + " AND COD_ITEM = ? "
                                + " AND NUM_VERSAO_CUS = ? ";
                    }
                    break;

            }

            PreparedStatement stmt = DataBase.getOracleConnection(sysVariaveis.getSID()).prepareStatement(sql);
            // 0 = Contábil Médio
            // 1 = Contábil Reposição
            // 2 = Última Compra
            // 3 = Custo Gerencial
            if (codItem.trim().equals("SERVICO")) {
                stmt.setString(1, link);
                stmt.setString(2, sysVariaveis.getCodEmpresa());
                stmt.setString(3, codItem);
                stmt.setString(4, sysVariaveis.getUser());
            } else {
                if (tipoDeValor == 0 || tipoDeValor == 1) {
                    stmt.setString(1, dataRef);
                    stmt.setString(2, codItem);
                    stmt.setString(3, sysVariaveis.getCodEmpresa());
                } else {
                    if (tipoDeValor == 2) {
                        stmt.setString(1, sysVariaveis.getCodEmpresa());
                        stmt.setString(2, StrMethods.rpad(codItem, " ", 15));
                        stmt.setString(3, sysVariaveis.getCodEmpresa());
                        stmt.setString(4, StrMethods.rpad(codItem, " ", 15));
                    } else {
                        stmt.setString(1, sysVariaveis.getCodEmpresa());
                        stmt.setString(2, StrMethods.rpad(codItem, " ", 15));
                        stmt.setString(3, codVersaoCusto.split("-")[0].trim());

                    }
                }
            }
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                toReturn = rs.getDouble("CUSTO");
            }
            rs.close();
            stmt.close();

        } catch (ClassNotFoundException ex) {
            Logger.getLogger(AnaliseCustoGerencialTblCustoDAO.class.getName()).log(Level.SEVERE, null, ex);
        } catch (FileNotFoundException ex) {
            Logger.getLogger(AnaliseCustoGerencialTblCustoDAO.class.getName()).log(Level.SEVERE, null, ex);
        } catch (IOException ex) {
            Logger.getLogger(AnaliseCustoGerencialTblCustoDAO.class.getName()).log(Level.SEVERE, null, ex);
        } catch (SQLException ex) {
            Logger.getLogger(AnaliseCustoGerencialTblCustoDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
        return toReturn;
    }

    public void insertTMP_old(ResultSet rs, double vr_unit, double markup, String dataRef, int numSeq) {
        try {
            String sql1 = " INSERT INTO " + tabela
                    + " VALUES(?,?,?,?,?,?,?,?,?,?,?) ";
            PreparedStatement stm = DataBase.getOracleConnection(sysVariaveis.getSID()).prepareStatement(sql1);

            int i = 1;
            stm.setString(i++, sysVariaveis.getCodEmpresa());
            stm.setString(i++, rs.getString("ITEM_PAI").trim());
            stm.setString(i++, rs.getString("ITEM").trim());
            stm.setDouble(i++, rs.getDouble("QTD"));
            stm.setString(i++, rs.getString("DESCRICAO").trim());
            stm.setDouble(i++, vr_unit);
            stm.setDouble(i++, vr_unit * rs.getDouble("QTD"));
            stm.setDouble(i++, (vr_unit * rs.getDouble("QTD")) * markup);
            stm.setString(i++, dataRef);
            stm.setInt(i++, numSeq);
            stm.setString(i++, sysVariaveis.getUser());
            stm.execute();
            stm.close();

        } catch (ClassNotFoundException ex) {
            Logger.getLogger(AnaliseCustoGerencialTblCustoDAO.class.getName()).log(Level.SEVERE, null, ex);
        } catch (FileNotFoundException ex) {
            Logger.getLogger(AnaliseCustoGerencialTblCustoDAO.class.getName()).log(Level.SEVERE, null, ex);
        } catch (IOException ex) {
            Logger.getLogger(AnaliseCustoGerencialTblCustoDAO.class.getName()).log(Level.SEVERE, null, ex);
        } catch (SQLException ex) {
            Logger.getLogger(AnaliseCustoGerencialTblCustoDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    public void limparTabelaUser() {

        String sql = " delete from  " + tabela
                + " WHERE COD_EMPRESA = ? "
                + " AND COD_USUARIO = RPAD(?,8,' ') ";

        try {
            PreparedStatement stm = DataBase.getOracleConnection(sysVariaveis.getSID()).prepareStatement(sql);
            stm.setString(1, sysVariaveis.getCodEmpresa());
            stm.setString(2, sysVariaveis.getUser());

            stm.executeUpdate();
            stm.close();

        } catch (ClassNotFoundException ex) {
            Logger.getLogger(AnaliseCustoGerencialTblCustoDAO.class.getName()).log(Level.SEVERE, null, ex);
        } catch (FileNotFoundException ex) {
            Logger.getLogger(AnaliseCustoGerencialTblCustoDAO.class.getName()).log(Level.SEVERE, null, ex);
        } catch (IOException ex) {
            Logger.getLogger(AnaliseCustoGerencialTblCustoDAO.class.getName()).log(Level.SEVERE, null, ex);
        } catch (SQLException ex) {
            Logger.getLogger(AnaliseCustoGerencialTblCustoDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    /*
     public String criarTabelaUser() {

     String sql = " SELECT TABLE_NAME "
     + " FROM USER_TABLES "
     + " WHERE TABLE_NAME = ? ";
     try {
     PreparedStatement stm = DataBase.getOracleConnection(sysVariaveis.getSID()).prepareStatement(sql);
     stm.setString(1, tabela);
     ResultSet rs = stm.executeQuery();

     while (rs.next()) {
     String sql1 = " DROP TABLE " + tabela;
     PreparedStatement stmt = DataBase.getOracleConnection(sysVariaveis.getSID()).prepareStatement(sql1);
     stmt.execute();
     stmt.close();
     }
     String sql1 = " CREATE TABLE " + tabela + " ("
     + "  COD_ITEM_PAI   VARCHAR2(15) NOT NULL, "
     + "  COD_ITEM       VARCHAR2(15) NOT NULL, "
     + "  QTD            NUMBER(14,7) NOT NULL, "
     + "  DESCRICAO      VARCHAR2(76) NOT NULL, "
     + "  VR_UNIT        NUMBER(20,7) NULL, "
     + "  VR_TOTAL       NUMBER(20,7) NULL, "
     + "  VR_FINAL       NUMBER(20,7) NULL, "
     + "  DATA_REF       VARCHAR2(6)  NULL, "
     + "  MARKUP         NUMBER(14,7) NULL, "
     + "  constraint " + tabela + "_pk PRIMARY KEY (COD_ITEM_PAI,COD_ITEM"
     + "))";

     PreparedStatement stmt = DataBase.getOracleConnection(sysVariaveis.getSID()).prepareStatement(sql1);
     stmt.execute();
     stmt.close();

     rs.close();
     stm.close();

     } catch (ClassNotFoundException ex) {
     Logger.getLogger(AnaliseCustoGerencialDAO.class.getName()).log(Level.SEVERE, null, ex);
     } catch (FileNotFoundException ex) {
     Logger.getLogger(AnaliseCustoGerencialDAO.class.getName()).log(Level.SEVERE, null, ex);
     } catch (IOException ex) {
     Logger.getLogger(AnaliseCustoGerencialDAO.class.getName()).log(Level.SEVERE, null, ex);
     } catch (SQLException ex) {
     Logger.getLogger(AnaliseCustoGerencialDAO.class.getName()).log(Level.SEVERE, null, ex);
     }
     return tabela;
     }
     */
    public List<AnaliseCustoGerencial> selectEstrutura_path(String link_pai) {
        List<AnaliseCustoGerencial> toReturn = new LinkedList<AnaliseCustoGerencial>();
        try {
            String sql = " SELECT       COD_ITEM_PAI, "
                    + "                 COD_ITEM, "
                    + "                 DESCRICAO, "
                    + "                 QTD, "
                    + "                 VR_UNIT, "
                    + "                 VR_TOTAL, "
                    + "                 VR_FINAL,"
                    + "                 LINK_PAI "
                    + " FROM            " + tabela + " "
                    + " WHERE           link_pai = ? "
                    + " and             cod_empresa = ? "
                    + " and             cod_usuario = rpad(?, 8, ' ') ";

            PreparedStatement pstmt = DataBase.getOracleConnection(sysVariaveis.getSID()).prepareStatement(sql);
            pstmt.setString(1, link_pai);
            pstmt.setString(2, sysVariaveis.getCodEmpresa());
            pstmt.setString(3, sysVariaveis.getUser());
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                AnaliseCustoGerencial dto = new AnaliseCustoGerencial();
                populateEstrut(dto, rs);
                toReturn.add(dto);
            }
            pstmt.close();
            rs.close();
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(AnaliseCustoGerencialTblCustoDAO.class.getName()).log(Level.SEVERE, null, ex);
        } catch (FileNotFoundException ex) {
            Logger.getLogger(AnaliseCustoGerencialTblCustoDAO.class.getName()).log(Level.SEVERE, null, ex);
        } catch (IOException ex) {
            Logger.getLogger(AnaliseCustoGerencialTblCustoDAO.class.getName()).log(Level.SEVERE, null, ex);
        } catch (SQLException ex) {
            Logger.getLogger(AnaliseCustoGerencialTblCustoDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
        return toReturn;
    }

    private void populateEstrut(AnaliseCustoGerencial dto, ResultSet rs) throws SQLException {
        dto.setCodItem(rs.getString("COD_ITEM_PAI"));
        dto.setCodItemCompon(rs.getString("COD_ITEM"));
        dto.setDescItem(rs.getString("DESCRICAO"));
        dto.setQtdNecessaria(rs.getBigDecimal("QTD"));
        dto.setVr_unit(rs.getBigDecimal("VR_UNIT"));
        dto.setVr_total(rs.getBigDecimal("VR_TOTAL"));
        dto.setVr_final(rs.getBigDecimal("VR_FINAL"));
        dto.setLinkPai(rs.getString("link_pai"));
    }

    public double update(String codItemPai, String codItemCompon, double vr_unit, double vr_total, double vr_final, String data_ref, double markup) {
        double toReturn = 0;
        try {
            String sql = "  UPDATE      " + tabela + " "
                    + "     SET         VR_UNIT  = ?, "
                    + "                 VR_TOTAL = ?, "
                    + "                 VR_FINAL = ?, "
                    + "                 DATA_REF = ?, "
                    + "                 MARKUP = ? "
                    + "     WHERE       COD_ITEM_PAI = RPAD(?,15,' ') "
                    + "     AND         COD_ITEM = RPAD(?,15,' ') "
                    + "     and         COD_EMPRESA = ? "
                    + "     AND         COD_USUARIO = RPAD(?,8,' ') ";

            PreparedStatement pstmt = DataBase.getOracleConnection(sysVariaveis.getSID()).prepareStatement(sql);
            int i = 1;
            pstmt.setDouble(i++, vr_unit);
            pstmt.setDouble(i++, vr_total);
            pstmt.setDouble(i++, vr_final);
            pstmt.setString(i++, data_ref);
            pstmt.setDouble(i++, markup);
            pstmt.setString(i++, codItemPai);
            pstmt.setString(i++, codItemCompon);
            pstmt.setString(i++, sysVariaveis.getCodEmpresa());
            pstmt.setString(i++, sysVariaveis.getUser());

            pstmt.executeUpdate();
            pstmt.close();

        } catch (ClassNotFoundException ex) {
            Logger.getLogger(AnaliseCustoGerencialTblCustoDAO.class.getName()).log(Level.SEVERE, null, ex);
        } catch (FileNotFoundException ex) {
            Logger.getLogger(AnaliseCustoGerencialTblCustoDAO.class.getName()).log(Level.SEVERE, null, ex);
        } catch (IOException ex) {
            Logger.getLogger(AnaliseCustoGerencialTblCustoDAO.class.getName()).log(Level.SEVERE, null, ex);
        } catch (SQLException ex) {
            Logger.getLogger(AnaliseCustoGerencialTblCustoDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
        return toReturn;
    }

    public void insertServico(String codItemPai, String codItemCompon, double qtd, double vr_unit, double vr_total, double vr_final, String data_ref, double markup, String link_pai) {
        double toReturn = 0;
        try {
            String sql = "  INSERT INTO " + tabela + " "
                    + " (COD_EMPRESA, COD_ITEM_PAI, COD_ITEM, QTD, DESCRICAO, VR_UNIT, VR_TOTAL, VR_FINAL, DATA_REF, MARKUP, COD_USUARIO, LINK_PAI) "
                    + "VALUES(?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?) ";

            PreparedStatement pstmt = DataBase.getOracleConnection(sysVariaveis.getSID()).prepareStatement(sql);
            int i = 1;
            pstmt.setString(i++, sysVariaveis.getCodEmpresa());
            pstmt.setString(i++, codItemPai);
            pstmt.setString(i++, codItemCompon);
            pstmt.setDouble(i++, qtd);
            pstmt.setString(i++, "SERVIÇO");
            pstmt.setDouble(i++, vr_unit);
            pstmt.setDouble(i++, vr_total);
            pstmt.setDouble(i++, vr_final);
            pstmt.setString(i++, data_ref);
            pstmt.setDouble(i++, markup);
            pstmt.setString(i++, sysVariaveis.getUser());
            pstmt.setString(i++, link_pai);

            pstmt.execute();
            pstmt.close();

        } catch (ClassNotFoundException ex) {
            Logger.getLogger(AnaliseCustoGerencialTblCustoDAO.class.getName()).log(Level.SEVERE, null, ex);
        } catch (FileNotFoundException ex) {
            Logger.getLogger(AnaliseCustoGerencialTblCustoDAO.class.getName()).log(Level.SEVERE, null, ex);
        } catch (IOException ex) {
            Logger.getLogger(AnaliseCustoGerencialTblCustoDAO.class.getName()).log(Level.SEVERE, null, ex);
        } catch (SQLException ex) {
            Logger.getLogger(AnaliseCustoGerencialTblCustoDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    
    public void updateMarkup(String codItem, BigDecimal markup) {
        try {
            String sql = "  UPDATE      " + tabela + " "
                    + "     SET         MARKUP = ?, vr_final = ? * vr_total "
                    + "     WHERE       COD_ITEM = RPAD(?,15,' ') "
                    + "     AND         COD_EMPRESA = ? "
                    + "     AND         COD_USUARIO = RPAD(?,8,' ') ";

            PreparedStatement pstmt = DataBase.getOracleConnection(sysVariaveis.getSID()).prepareStatement(sql);
            pstmt.setBigDecimal(1, markup);
            pstmt.setBigDecimal(2, markup);
            pstmt.setString(3, codItem);
            pstmt.setString(4, sysVariaveis.getCodEmpresa());
            pstmt.setString(5, sysVariaveis.getUser());

            pstmt.executeUpdate();
            pstmt.close();

        } catch (ClassNotFoundException ex) {
            Logger.getLogger(AnaliseCustoGerencialTblCustoDAO.class.getName()).log(Level.SEVERE, null, ex);
        } catch (FileNotFoundException ex) {
            Logger.getLogger(AnaliseCustoGerencialTblCustoDAO.class.getName()).log(Level.SEVERE, null, ex);
        } catch (IOException ex) {
            Logger.getLogger(AnaliseCustoGerencialTblCustoDAO.class.getName()).log(Level.SEVERE, null, ex);
        } catch (SQLException ex) {
            Logger.getLogger(AnaliseCustoGerencialTblCustoDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    public void updateValores(AnaliseCustoGerencial dtoAnalise) {
        try {
            String sql = "  UPDATE      " + tabela + " "
                    + "     SET         QTD = ?, VR_UNIT = ?, VR_TOTAL = ?, "
                    + "                 MARKUP = ?, vr_final = ? "
                    + "     WHERE       COD_ITEM = RPAD(?,15,' ') "
                    + "     AND         COD_EMPRESA = ? "
                    + "     AND         COD_USUARIO = RPAD(?,8,' ') ";

            PreparedStatement pstmt = DataBase.getOracleConnection(sysVariaveis.getSID()).prepareStatement(sql);
            pstmt.setBigDecimal(1, dtoAnalise.getQtdNecessaria());
            pstmt.setBigDecimal(2, dtoAnalise.getVr_unit());
            pstmt.setBigDecimal(3, dtoAnalise.getVr_total());
            pstmt.setBigDecimal(4, dtoAnalise.getMarkup());
            pstmt.setBigDecimal(5, dtoAnalise.getVr_final());
            pstmt.setString(6, dtoAnalise.getCodItemCompon());
            pstmt.setString(7, sysVariaveis.getCodEmpresa());
            pstmt.setString(8, sysVariaveis.getUser());

            pstmt.executeUpdate();
            pstmt.close();

        } catch (ClassNotFoundException ex) {
            Logger.getLogger(AnaliseCustoGerencialTblCustoDAO.class.getName()).log(Level.SEVERE, null, ex);
        } catch (FileNotFoundException ex) {
            Logger.getLogger(AnaliseCustoGerencialTblCustoDAO.class.getName()).log(Level.SEVERE, null, ex);
        } catch (IOException ex) {
            Logger.getLogger(AnaliseCustoGerencialTblCustoDAO.class.getName()).log(Level.SEVERE, null, ex);
        } catch (SQLException ex) {
            Logger.getLogger(AnaliseCustoGerencialTblCustoDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    public double updateValor_link(String link_pai, double markup, int tipoDeValor, String codVersaoCusto) {
        double toReturn = 0;
        String dat_ref;
        double vr_unit;
        double markup_compon;
        try {

            String sql = " SELECT       COD_ITEM_PAI, "
                    + "                 COD_ITEM, "
                    + "                 QTD, "
                    + "                 LINK_PAI "
                    + " FROM            " + tabela + " "
                    + " WHERE           link_pai = ? "
                    + " AND             COD_EMPRESA = ? "
                    + " AND             COD_USUARIO = RPAD(?,8, ' ') ";

            PreparedStatement pstmt = DataBase.getOracleConnection(sysVariaveis.getSID()).prepareStatement(sql);
            pstmt.setString(1, link_pai);
            pstmt.setString(2, sysVariaveis.getCodEmpresa());
            pstmt.setString(3, sysVariaveis.getUser());

            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                if (rs.getString("COD_ITEM").trim().equals("100179.98")) {
                    System.out.println("TESTE");
                }
                if (rs.getString("COD_ITEM").trim().equals("SERVICO")) {
                    toReturn += vr_unit(rs.getString("COD_ITEM"), "111111", tipoDeValor, codVersaoCusto, link_pai);
                }
                if (IES_TIP_ITEM(rs.getString("COD_ITEM").trim()).equals("C")) {
                    if (COD_UNID_MED(rs.getString("COD_ITEM")).equals("PC")) {
                        markup_compon = sysVariaveis.getMarkupCompradosPecas();
                    } else {
                        markup_compon = sysVariaveis.getMarkupCompradosOutros();
                    }
                    // 0 = Contábil Médio
                    // 1 = COntábil Reposição
                    // 2 = Última Compra
                    // 3 = Custo Gerencial

                    dat_ref = dataReferencia(rs.getString("COD_ITEM").trim(), tipoDeValor);
                    if (dat_ref.equals("000000") && tipoDeValor != 3) {
                        vr_unit = 999999.99;
                    } else {
                        vr_unit = vr_unit(rs.getString("COD_ITEM"), dat_ref, tipoDeValor, codVersaoCusto, link_pai);
                    }
                    update(rs.getString("COD_ITEM_PAI"), rs.getString("COD_ITEM"), vr_unit, vr_unit * rs.getDouble("QTD"),
                            (vr_unit * rs.getDouble("QTD")) * markup_compon, dat_ref, markup_compon);
                    toReturn += (vr_unit * rs.getDouble("QTD") * markup_compon);
                } else {
                    if (IES_TIP_ITEM(rs.getString("COD_ITEM").trim()).equals("B")) {
                        dat_ref = dataReferencia(rs.getString("COD_ITEM").trim(), tipoDeValor);
                        if (dat_ref.equals("000000") && tipoDeValor != 3) {
                            vr_unit = 999999.99;
                        } else {
                            vr_unit = vr_unit(rs.getString("COD_ITEM"), dat_ref, tipoDeValor, codVersaoCusto, link_pai);
                        }
                        //insert
                        //(String codItemPai, String codItemCompon,double qtd, double vr_unit, double vr_total, double vr_final, String data_ref, double markup, String link_pai)
                        insertServico(rs.getString("COD_ITEM"), "SERVICO", 1, vr_unit, vr_unit, vr_unit, "111111", markup, link_pai + "_" + rs.getString("COD_ITEM").trim());

                        // toReturn += (rs.getDouble("QTD")*vr_unit);
                    }
                    vr_unit = updateValor_link(link_pai + "_" + rs.getString("COD_ITEM").trim(), markup, tipoDeValor, codVersaoCusto);
                    update(rs.getString("COD_ITEM_PAI"), rs.getString("COD_ITEM"), vr_unit, vr_unit * rs.getDouble("QTD"),
                            (vr_unit * rs.getDouble("QTD")) * markup, "999999", markup);
                    toReturn += (vr_unit * rs.getDouble("QTD") * markup);
                }
            }
            pstmt.close();
            rs.close();

        } catch (ClassNotFoundException ex) {
            Logger.getLogger(AnaliseCustoGerencialTblCustoDAO.class.getName()).log(Level.SEVERE, null, ex);
        } catch (FileNotFoundException ex) {
            Logger.getLogger(AnaliseCustoGerencialTblCustoDAO.class.getName()).log(Level.SEVERE, null, ex);
        } catch (IOException ex) {
            Logger.getLogger(AnaliseCustoGerencialTblCustoDAO.class.getName()).log(Level.SEVERE, null, ex);
        } catch (SQLException ex) {
            Logger.getLogger(AnaliseCustoGerencialTblCustoDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
        return toReturn;
    }

    public double updateValor_path(String link_pai) {
        double toReturn = 0;
        String dat_ref;
        double vr_unit;
        try {

            String sql = " SELECT       COD_ITEM_PAI, "
                    + "                 COD_ITEM, "
                    + "                 QTD, "
                    + "                 MARKUP, "
                    + "                 VR_UNIT, "
                    + "                 DATA_REF, "
                    + "                 LINK_PAI "
                    + " FROM            " + tabela + " "
                    + " WHERE           link_pai = ? "
                    + " AND             COD_EMPRESA = ? "
                    + " AND             COD_USUARIO = rpad(?,8,' ') ";

            PreparedStatement pstmt = DataBase.getOracleConnection(sysVariaveis.getSID()).prepareStatement(sql);
            pstmt.setString(1, link_pai);
            pstmt.setString(2, sysVariaveis.getCodEmpresa());
            pstmt.setString(3, sysVariaveis.getUser());

            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                if (rs.getString("COD_ITEM").equals("100179.98")) {
                    System.out.println("TESTE");
                }
                if (IES_TIP_ITEM(rs.getString("COD_ITEM")).equals("C")) {
                    update(link_pai, rs.getString("COD_ITEM"), rs.getDouble("VR_UNIT"), rs.getDouble("VR_UNIT") * rs.getDouble("QTD"),
                            (rs.getDouble("VR_UNIT") * rs.getDouble("QTD")) * rs.getDouble("MARKUP"), rs.getString("DATA_REF"), rs.getDouble("MARKUP"));
                    toReturn += (rs.getDouble("VR_UNIT") * rs.getDouble("QTD") * rs.getDouble("MARKUP"));
                } else {
                    vr_unit = updateValor_path(rs.getString("LINK_PAI") + "_" + rs.getString("COD_ITEM"));
                    update(rs.getString("COD_ITEM_PAI"), rs.getString("COD_ITEM"), vr_unit, vr_unit * rs.getDouble("QTD"),
                            (vr_unit * rs.getDouble("QTD")) * rs.getDouble("MARKUP"), "999999", rs.getDouble("MARKUP"));
                    toReturn += (vr_unit * rs.getDouble("QTD") * rs.getDouble("MARKUP"));
                }
            }
            pstmt.close();
            rs.close();

        } catch (ClassNotFoundException ex) {
            Logger.getLogger(AnaliseCustoGerencialTblCustoDAO.class.getName()).log(Level.SEVERE, null, ex);
        } catch (FileNotFoundException ex) {
            Logger.getLogger(AnaliseCustoGerencialTblCustoDAO.class.getName()).log(Level.SEVERE, null, ex);
        } catch (IOException ex) {
            Logger.getLogger(AnaliseCustoGerencialTblCustoDAO.class.getName()).log(Level.SEVERE, null, ex);
        } catch (SQLException ex) {
            Logger.getLogger(AnaliseCustoGerencialTblCustoDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
        return toReturn;
    }

    public AnaliseCustoGerencial selectCompon(String codItem) {
        AnaliseCustoGerencial toReturn = new AnaliseCustoGerencial();
        try {
            String sql = "  SELECT      COD_ITEM, "
                    + "                 DESCRICAO, "
                    + "                 QTD, "
                    + "                 VR_UNIT, "
                    + "                 VR_TOTAL, "
                    + "                 VR_FINAL, "
                    + "                 DECODE(DATA_REF,'999999',("
                    + "                 SELECT MIN(DATA_REF) FROM " + tabela
                    + "                 ),DATA_REF) AS DATA_REF, "
                    + "                 MARKUP  "
                    + "     FROM        " + tabela + " "
                    + "     WHERE       COD_ITEM = RPAD(?,15,' ') "
                    + "     AND         COD_EMPRESA = ? "
                    + "     AND         COD_USUARIO = RPAD(?,8,' ') ";

            PreparedStatement pstmt = DataBase.getOracleConnection(sysVariaveis.getSID()).prepareStatement(sql);
            pstmt.setString(1, codItem);
            pstmt.setString(2, sysVariaveis.getCodEmpresa());
            pstmt.setString(3, sysVariaveis.getUser());

            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                toReturn.setCodItemCompon(rs.getString("COD_ITEM").trim());
                toReturn.setDescItem(rs.getString("DESCRICAO").trim());
                toReturn.setQtdNecessaria(rs.getBigDecimal("QTD"));
                toReturn.setVr_unit(rs.getBigDecimal("VR_UNIT"));
                toReturn.setVr_total(rs.getBigDecimal("VR_TOTAL"));
                toReturn.setVr_final(rs.getBigDecimal("VR_FINAL"));
                toReturn.setMarkup(rs.getBigDecimal("MARKUP"));
                toReturn.setDataRef(rs.getString("DATA_REF").trim());
            }
            pstmt.close();
            rs.close();
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(AnaliseCustoGerencialTblCustoDAO.class.getName()).log(Level.SEVERE, null, ex);
        } catch (FileNotFoundException ex) {
            Logger.getLogger(AnaliseCustoGerencialTblCustoDAO.class.getName()).log(Level.SEVERE, null, ex);
        } catch (IOException ex) {
            Logger.getLogger(AnaliseCustoGerencialTblCustoDAO.class.getName()).log(Level.SEVERE, null, ex);
        } catch (SQLException ex) {
            Logger.getLogger(AnaliseCustoGerencialTblCustoDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
        return toReturn;
    }

    public AnaliseCustoGerencial selectCompon(String codItem, BigDecimal qtd) {
        AnaliseCustoGerencial toReturn = new AnaliseCustoGerencial();
        try {
            String sql = "  SELECT      COD_ITEM, "
                    + "                 DESCRICAO, "
                    + "                 QTD, "
                    + "                 VR_UNIT, "
                    + "                 VR_TOTAL, "
                    + "                 VR_FINAL, "
                    + "                 DECODE(DATA_REF,'999999',("
                    + "                 SELECT MIN(DATA_REF) FROM " + tabela
                    + "                 ),DATA_REF) AS DATA_REF, "
                    + "                 MARKUP  "
                    + "     FROM        " + tabela + " "
                    + "     WHERE       COD_ITEM = RPAD(?,15,' ') "
                    + "     AND         QTD = ? "
                    + "     AND         COD_EMPRESA = ? "
                    + "     AND         COD_USUARIO = RPAD(?,8,' ') ";

            PreparedStatement pstmt = DataBase.getOracleConnection(sysVariaveis.getSID()).prepareStatement(sql);
            pstmt.setString(1, codItem);
            pstmt.setBigDecimal(2, qtd);
            pstmt.setString(3, sysVariaveis.getCodEmpresa());
            pstmt.setString(4, sysVariaveis.getUser());
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                toReturn.setCodItemCompon(rs.getString("COD_ITEM").trim());
                toReturn.setDescItem(rs.getString("DESCRICAO").trim());
                toReturn.setQtdNecessaria(rs.getBigDecimal("QTD"));
                toReturn.setVr_unit(rs.getBigDecimal("VR_UNIT"));
                toReturn.setVr_total(rs.getBigDecimal("VR_TOTAL"));
                toReturn.setVr_final(rs.getBigDecimal("VR_FINAL"));
                toReturn.setMarkup(rs.getBigDecimal("MARKUP"));
                toReturn.setDataRef(rs.getString("DATA_REF").trim());
            }
            pstmt.close();
            rs.close();
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(AnaliseCustoGerencialTblCustoDAO.class.getName()).log(Level.SEVERE, null, ex);
        } catch (FileNotFoundException ex) {
            Logger.getLogger(AnaliseCustoGerencialTblCustoDAO.class.getName()).log(Level.SEVERE, null, ex);
        } catch (IOException ex) {
            Logger.getLogger(AnaliseCustoGerencialTblCustoDAO.class.getName()).log(Level.SEVERE, null, ex);
        } catch (SQLException ex) {
            Logger.getLogger(AnaliseCustoGerencialTblCustoDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
        return toReturn;
    }

    public List<AnaliseCustoGerencial> selectComponList_path(String link_pai) {
        List<AnaliseCustoGerencial> toReturn = new LinkedList<AnaliseCustoGerencial>();
        try {
            String sql = "  SELECT      COD_ITEM, "
                    + "                 DESCRICAO, "
                    + "                 QTD, "
                    + "                 VR_UNIT, "
                    + "                 VR_TOTAL, "
                    + "                 VR_FINAL, "
                    + "                 DECODE(DATA_REF,'999999',("
                    + "                 SELECT MIN(DATA_REF) FROM " + tabela
                    + "                 ),DATA_REF) AS DATA_REF, "
                    + "                 MARKUP  "
                    + "     FROM        " + tabela + " "
                    + "     WHERE       link_pai = ? "
                    + "     AND         COD_EMPRESA = ? "
                    + "     AND         COD_USUARIO = RPAD(?,8,' ') ";

            PreparedStatement pstmt = DataBase.getOracleConnection(sysVariaveis.getSID()).prepareStatement(sql);
            pstmt.setString(1, link_pai);
            pstmt.setString(2, sysVariaveis.getCodEmpresa());
            pstmt.setString(3, sysVariaveis.getUser());

            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                AnaliseCustoGerencial set = new AnaliseCustoGerencial();
                set.setCodItemCompon(rs.getString("COD_ITEM").trim());
                set.setDescItem(rs.getString("DESCRICAO").trim());
                set.setQtdNecessaria(rs.getBigDecimal("QTD"));
                set.setVr_unit(rs.getBigDecimal("VR_UNIT"));
                set.setVr_total(rs.getBigDecimal("VR_TOTAL"));
                set.setVr_final(rs.getBigDecimal("VR_FINAL"));
                set.setMarkup(rs.getBigDecimal("MARKUP"));
                set.setDataRef(rs.getString("DATA_REF").trim());
                toReturn.add(set);
            }
            pstmt.close();
            rs.close();
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(AnaliseCustoGerencialTblCustoDAO.class.getName()).log(Level.SEVERE, null, ex);
        } catch (FileNotFoundException ex) {
            Logger.getLogger(AnaliseCustoGerencialTblCustoDAO.class.getName()).log(Level.SEVERE, null, ex);
        } catch (IOException ex) {
            Logger.getLogger(AnaliseCustoGerencialTblCustoDAO.class.getName()).log(Level.SEVERE, null, ex);
        } catch (SQLException ex) {
            Logger.getLogger(AnaliseCustoGerencialTblCustoDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
        return toReturn;
    }

    public String minDataRef() {
        String toReturn = null;
        try {
            String sql = "  SELECT MIN(DATA_REF) AS DATA "
                    + "     FROM    " + tabela
                    + " WHERE COD_EMPRESA = ? "
                    + " AND COD_USUARIO = RPAD(?,8,' ') ";

            PreparedStatement pstmt = DataBase.getOracleConnection(sysVariaveis.getSID()).prepareStatement(sql);

            pstmt.setString(1, sysVariaveis.getCodEmpresa());
            pstmt.setString(2, sysVariaveis.getUser());

            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                toReturn = rs.getString("DATA").trim();
            }
            pstmt.close();
            rs.close();
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(AnaliseCustoGerencialTblCustoDAO.class.getName()).log(Level.SEVERE, null, ex);
        } catch (FileNotFoundException ex) {
            Logger.getLogger(AnaliseCustoGerencialTblCustoDAO.class.getName()).log(Level.SEVERE, null, ex);
        } catch (IOException ex) {
            Logger.getLogger(AnaliseCustoGerencialTblCustoDAO.class.getName()).log(Level.SEVERE, null, ex);
        } catch (SQLException ex) {
            Logger.getLogger(AnaliseCustoGerencialTblCustoDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
        return toReturn;
    }

    public void insertAlbTabelaPrecoAprov(String codItem, String grade, BigDecimal valor, BigDecimal valorNovo, String tabela, String descricao) {
        try {
            String sql1 = " INSERT INTO ALB_TABELA_PRECO_APROV "
                    + " (COD_ITEM, GRADE,VALOR,VALOR_NOVO,TABELA,DESCRICAO,DATA,COD_USUARIO,SIS_GERADOR)"
                    + " VALUES(?,?,?,?,?,?,SYSDATE,?,'E') ";
            PreparedStatement stm = DataBase.getOracleConnection(sysVariaveis.getSID()).prepareStatement(sql1);
            stm.setString(1, codItem);
            stm.setString(2, grade);
            stm.setBigDecimal(3, valor);
            stm.setBigDecimal(4, valorNovo);
            stm.setString(5, tabela);
            stm.setString(6, descricao);
            stm.setString(7, sysVariaveis.getUser());
            stm.execute();
            stm.close();

        } catch (ClassNotFoundException ex) {
            Logger.getLogger(AnaliseCustoGerencialTblCustoDAO.class.getName()).log(Level.SEVERE, null, ex);
        } catch (FileNotFoundException ex) {
            Logger.getLogger(AnaliseCustoGerencialTblCustoDAO.class.getName()).log(Level.SEVERE, null, ex);
        } catch (IOException ex) {
            Logger.getLogger(AnaliseCustoGerencialTblCustoDAO.class.getName()).log(Level.SEVERE, null, ex);
        } catch (SQLException ex) {
            Logger.getLogger(AnaliseCustoGerencialTblCustoDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    public List<String> selectVersoesCusto() {
        List<String> toReturn = new LinkedList<String>();
        try {
            String sql = "  SELECT NUM_VERSAO_CUS, DEN_VERSAO_CUS  "
                    + " FROM VERSAO_CUS_REAL "
                    //#42270
                    + " WHERE IES_VERSAO_CONTAB = 'E' "
                    + " ORDER BY NUM_VERSAO_CUS DESC ";

            PreparedStatement pstmt = DataBase.getOracleConnection(sysVariaveis.getSID()).prepareStatement(sql);

            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                toReturn.add(rs.getString("NUM_VERSAO_CUS").trim() + " - " + rs.getString("DEN_VERSAO_CUS").trim());
            }
            pstmt.close();
            rs.close();
        } catch (Exception ex) {
            Logger.getLogger(AnaliseCustoGerencialTblCustoDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
        return toReturn;
    }
}
