/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package br.com.alberflex.model.dao;

import API.sysVariaveis;
import br.com.alberflex.dba.DataBase;
import br.com.alberflex.model.dto.Sman035;
import java.math.BigDecimal;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.text.SimpleDateFormat;
import java.util.LinkedList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author ddalalibera
 */
public class sman035dao {

    public List<Sman035> codItemLike(String item) {
        List<Sman035> toReturn = new LinkedList<Sman035>();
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
                Sman035 set = new Sman035();
                set.setCodItem(rs.getString("COD_ITEM").trim());
                set.setDescItem(rs.getString("DEN_ITEM").trim());
                toReturn.add(set);
            }

            rs.close();
            stmt.close();

        } catch (Exception ex) {
            Logger.getLogger(sman035dao.class.getName()).log(Level.SEVERE, null, ex);
        }
        return toReturn;
    }

    public boolean selectItem(String item) {
        boolean toReturn = false;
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
                toReturn = true;
            }

            rs.close();
            stmt.close();

        } catch (Exception ex) {
            Logger.getLogger(sman035dao.class.getName()).log(Level.SEVERE, null, ex);
        }
        return toReturn;
    }

    public boolean selectEstrutGrade(String itemPai, String itemCompon) {
        boolean toReturn = false;
        try {
            String sql = " SELECT cod_item_pai "
                    + " FROM estrut_grade "
                    + " WHERE cod_item_pai = rpad(?,15) "
                    + " AND cod_item_compon = rpad(?,15) "
                    + " AND cod_empresa = rpad(?,2)";

            PreparedStatement stmt = DataBase.getOracleConnection(sysVariaveis.getSID()).prepareStatement(sql);
            stmt.setString(1, itemPai);
            stmt.setString(2, itemCompon);
            stmt.setString(3, sysVariaveis.getCodEmpresa());
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                toReturn = true;
            }

            rs.close();
            stmt.close();

        } catch (Exception ex) {
            Logger.getLogger(sman035dao.class.getName()).log(Level.SEVERE, null, ex);
        }
        return toReturn;
    }

    public Sman035 selectEstrutGradeDto(String itemPai, String itemCompon) {
        Sman035 toReturn = new Sman035();
        try {
            String sql = " SELECT cod_item_pai, cod_item_compon,qtd_necessaria,pct_refug,dat_validade_ini, dat_validade_fim, tmp_ressup_sobr,cod_cent_cust "
                    + " FROM estrut_grade "
                    + " WHERE cod_item_pai = rpad(?,15) "
                    + " AND cod_item_compon = rpad(?,15)"
                    + " AND cod_empresa = rpad(?,2) ";

            PreparedStatement stmt = DataBase.getOracleConnection(sysVariaveis.getSID()).prepareStatement(sql);
            stmt.setString(1, itemPai);
            stmt.setString(2, itemCompon);
            stmt.setString(3, sysVariaveis.getCodEmpresa());
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                toReturn.setCodItem(rs.getString("cod_item_pai").trim());
                toReturn.setItemCompon(rs.getString("cod_item_compon").trim());
                toReturn.setQtd(rs.getBigDecimal("qtd_necessaria"));
                toReturn.setRefug(rs.getInt("pct_refug"));
                toReturn.setValidIni(rs.getDate("dat_validade_ini"));
                toReturn.setValidFim(rs.getDate("dat_validade_fim"));
                toReturn.setTR(rs.getInt("tmp_ressup_sobr"));
                toReturn.setCc(rs.getInt("cod_cent_cust"));
            }

            rs.close();
            stmt.close();

        } catch (Exception ex) {
            Logger.getLogger(sman035dao.class.getName()).log(Level.SEVERE, null, ex);
        }
        return toReturn;
    }

    public List<Sman035> descItemLike(String desc) {
        List<Sman035> toReturn = new LinkedList<Sman035>();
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
                Sman035 set = new Sman035();
                set.setCodItem(rs.getString("COD_ITEM").trim());
                set.setDescItem(rs.getString("DEN_ITEM").trim());
                toReturn.add(set);
            }

            rs.close();
            stmt.close();

        } catch (Exception ex) {
            Logger.getLogger(sman035dao.class.getName()).log(Level.SEVERE, null, ex);
        }
        return toReturn;
    }

    public List<Sman035> selectTabelaItemPaiDesc(String item) {
        List<Sman035> toReturn = new LinkedList<Sman035>();
        try {
            String sql = "  SELECT distinct e.cod_item_pai, i.den_item  "
                    + " FROM ESTRUT_GRADE e, item i "
                    + " WHERE e.cod_item_Pai like ? "
                    + " AND NOT e.cod_item_Pai = rpad(?,15) "
                    + " AND e.cod_empresa = ? "
                    + " AND e.cod_item_pai = i.cod_item "
                    + " AND e.cod_empresa = i.cod_empresa "
                    + " order by e.cod_item_pai ";

            PreparedStatement stmt = DataBase.getOracleConnection(sysVariaveis.getSID()).prepareStatement(sql);
            stmt.setString(1, item.substring(0, item.length() - 2) + "%");
            stmt.setString(2, item);
            stmt.setString(3, sysVariaveis.getCodEmpresa());
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                Sman035 set = new Sman035();
                set.setCodItem(rs.getString("cod_item_pai").trim());
                set.setDescItem(rs.getString("den_item").trim());
                toReturn.add(set);
            }

            rs.close();
            stmt.close();

        } catch (Exception ex) {
            Logger.getLogger(sman035dao.class.getName()).log(Level.SEVERE, null, ex);
        }
        return toReturn;
    }

    public void insertEstrutGrade(String codItemPai, String codItemCompon, BigDecimal qtdNecessaria, int pctRefug, String datIni, String datFim, int tr, String cc) {
        try {
            String sql = "  INSERT INTO estrut_grade (cod_empresa, cod_item_pai, cod_grade_1, cod_grade_2, cod_grade_3, cod_grade_4, cod_grade_5, "
                    + "     cod_item_compon, cod_grade_COMP_1, cod_grade_COMP_2, cod_grade_COMP_3, cod_grade_COMP_4, cod_grade_COMP_5, "
                    + "     qtd_necessaria, pct_refug, dat_validade_ini, dat_validade_fim, tmp_ressup_sobr, cod_cent_cust,cod_posicao)"
                    + "     VALUES (?,?,' ',' ',' ',' ',' ',?,' ',' ',' ',' ',' ',?,?,?,?,?,?,'0')";

            PreparedStatement stmt = DataBase.getOracleConnection(sysVariaveis.getSID()).prepareStatement(sql);
            stmt.setString(1, sysVariaveis.getCodEmpresa());
            stmt.setString(2, codItemPai);
            stmt.setString(3, codItemCompon);
            stmt.setBigDecimal(4, qtdNecessaria);
            stmt.setInt(5, pctRefug);
            stmt.setString(6, datIni);
            stmt.setString(7, datFim);
            stmt.setInt(8, tr);
            stmt.setString(9, cc);
            stmt.execute();
            stmt.close();

        } catch (Exception ex) {
            Logger.getLogger(sman035dao.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    public void updateEstrutGrade(Sman035 dto) {
        try {
            String sql = "  UPDATE      ESTRUT_GRADE "
                    + "     SET         COD_ITEM_COMPON = ?, "
                    + "                 QTD_NECESSARIA = ?, "
                    + "                 PCT_REFUG = ?, ";
            if (dto.getValidIni() != null) {
                sql += "                 DAT_VALIDADE_INI = ?, ";
            }
            if (dto.getValidFim() != null) {
                sql += "                 DAT_VALIDADE_FIM = ?, ";
            }
            sql += "                 TMP_RESSUP_SOBR = ?, "
                    + "                 COD_CENT_CUST = ? "
                    + "     WHERE       COD_ITEM_PAI = Rpad(?,15)  "
                    + "     AND         COD_ITEM_COMPON = rpad(?,15)  "
                    + "     AND         COD_EMPRESA = ? ";

            PreparedStatement stmt = DataBase.getOracleConnection(sysVariaveis.getSID()).prepareStatement(sql);
            int i=1;
            stmt.setString(i++, dto.getItemCompon());
            stmt.setBigDecimal(i++, dto.getQtd());
            stmt.setInt(i++, dto.getRefug());
            if (dto.getValidIni() != null) {
                stmt.setString(i++, new SimpleDateFormat("dd/MM/yyyy").format(dto.getValidIni()));
            }
            if (dto.getValidFim() != null) {
                stmt.setString(i++, new SimpleDateFormat("dd/MM/yyyy").format(dto.getValidFim()));
            }
            stmt.setInt(i++, dto.getTR());
            stmt.setInt(i++, dto.getCc());
            stmt.setString(i++, dto.getCodItem());
            stmt.setString(i++, dto.getItemComponAnt());
            stmt.setString(i++, sysVariaveis.getCodEmpresa());
            stmt.execute();
            stmt.close();

        } catch (Exception ex) {
            Logger.getLogger(sman035dao.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    public void deleteEstrutGrade(String itemPai, String itemCompon) {
        try {
            String sql = " DELETE FROM estrut_grade "
                    + " WHERE cod_item_pai = rpad(?,15) "
                    + " AND cod_item_compon = rpad(?,15) "
                    + " AND cod_empresa = rpad(?,2)";

            PreparedStatement stmt = DataBase.getOracleConnection(sysVariaveis.getSID()).prepareStatement(sql);
            stmt.setString(1, itemPai);
            stmt.setString(2, itemCompon);
            stmt.setString(3, sysVariaveis.getCodEmpresa());
            stmt.execute();
            stmt.close();

        } catch (Exception ex) {
            Logger.getLogger(sman035dao.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
}
