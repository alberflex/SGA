/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package br.com.alberflex.model.dao;

import br.com.alberflex.dba.DataBase;
import br.com.alberflex.model.dto.ValidadorEstrutura;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.LinkedList;
import java.util.List;

/**
 *
 * @author ddalalibera
 */
public class ValidadorEstruturaDAO extends DataBase {

    public List<ValidadorEstrutura> select(String codEmpresa, String codItem, String codGrade1, String codGrade2, String codGrade3,
            String codGrade4, String codGrade5) {
        List<ValidadorEstrutura> toReturn = new LinkedList<ValidadorEstrutura>();

        String sql = " SELECT "
                + "    LEVEL,  "
                + "    COD_ITEM_PAI, "
                + "    COD_ITEM_COMPON, "
                + "    QTD_NECESSARIA, "
                + "    I.COD_UNID_MED, "
                + "    i.den_item "
                + "  FROM estrut_grade ES1, item i "
                + "  WHERE es1.cod_empresa = ? "
                + "  and es1.cod_empresa = i.cod_empresa "
                + "  AND ES1.COD_ITEM_COMPON = i.cod_item "
                + "  CONNECT BY PRIOR "
                + "    ES1.COD_ITEM_COMPON = ES1.COD_ITEM_PAI "
                + "    AND     ES1.COD_EMPRESA = ? "
                + "    AND     ( "
                + "    (ES1.dat_validade_ini IS NULL AND ES1.dat_validade_fim IS NULL) "
                + "    OR (ES1.dat_validade_ini IS NULL AND ES1.dat_validade_fim >= SYSDATE) "
                + "    OR (ES1.dat_validade_fim IS NULL AND ES1.dat_validade_ini <= SYSDATE) "
                + "    OR (SYSDATE BETWEEN ES1.dat_validade_ini AND ES1.dat_validade_fim)) "
                + "   START with "
                + "    ES1.COD_ITEM_PAI = rpad(Upper(?),15) "
                + "    AND     ES1.COD_EMPRESA = ? "
                + "    AND     (ES1.COD_GRADE_1 = rpad(Upper(?),15) OR ES1.COD_GRADE_1 = ' ') "
                + "    AND     (ES1.COD_GRADE_2 = rpad(Upper(?),15) OR ES1.COD_GRADE_2 = ' ') "
                + "    AND     (ES1.COD_GRADE_3 = rpad(Upper(?),15) OR ES1.COD_GRADE_3 = ' ') "
                + "    AND     (ES1.COD_GRADE_4 = rpad(Upper(?),15) OR ES1.COD_GRADE_4 = ' ') "
                + "    AND     (ES1.COD_GRADE_5 = rpad(Upper(?),15) OR ES1.COD_GRADE_5 = ' ') "
                + "    AND     ( "
                + "    (ES1.dat_validade_ini IS NULL AND ES1.dat_validade_fim IS NULL) "
                + "    OR (ES1.dat_validade_ini IS NULL AND ES1.dat_validade_fim >= SYSDATE) "
                + "    OR (ES1.dat_validade_fim IS NULL AND ES1.dat_validade_ini <= SYSDATE) "
                + "    OR (SYSDATE BETWEEN ES1.dat_validade_ini AND ES1.dat_validade_fim) "
                + "    )";
        try {
            PreparedStatement stmt = getOraclePreparedStatement(sql);
            stmt.setString(1, codEmpresa);
            stmt.setString(2, codEmpresa);
            stmt.setString(3, codItem);
            stmt.setString(4, codEmpresa);
            stmt.setString(5, codGrade1);
            stmt.setString(6, codGrade2);
            stmt.setString(7, codGrade3);
            stmt.setString(8, codGrade4);
            stmt.setString(9, codGrade5);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                ValidadorEstrutura val = new ValidadorEstrutura();
                val.setNivel(rs.getInt("LEVEL"));
                val.setCodIemPai(rs.getString("COD_ITEM_PAI").trim());
                val.setCodItemCompon(rs.getString("COD_ITEM_COMPON").trim());
                val.setQtdNecessaria(rs.getBigDecimal("QTD_NECESSARIA"));
                val.setCodUnid(rs.getString("COD_UNID_MED"));
                val.setDenItem(rs.getString("DEN_ITEM"));
                toReturn.add(val);
            }
            rs.close();
            stmt.close();
        } catch (Exception ex) {
            ex.printStackTrace();
        }

        return toReturn;
    }
}
