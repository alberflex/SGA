package br.com.alberflex.model.dao;

import API.sysVariaveis;
import br.com.alberflex.dba.DataBase;
import br.com.alberflex.model.dto.AlbTabelaPrecoH;
import java.math.BigDecimal;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.LinkedList;
import java.util.List;

public class AlbTabelaPrecoHDAO extends DataBase {

    public List<AlbTabelaPrecoH> getHistorico(String codItem, String codGrade1, String codGrade2, String codGrade3, String codGrade4, String codGrade5) {
        List<AlbTabelaPrecoH> lista = new LinkedList<AlbTabelaPrecoH>();

        PreparedStatement pmst = null;
        ResultSet rs = null;
        try {

            /*String sql = "select * from alb_tabela_preco "
             + "where cod_item = rpad(?,15) "
             + "and cod_grade_1 = rpad(?,15) "
             + "and cod_grade_2 = rpad(?,15) "
             + "and cod_grade_3 = rpad(?,15) "
             + "and cod_grade_4 = rpad(?,15) "
             + "and cod_grade_5 = rpad(?,15) "
             + "order by data desc ";*/
            String sql = "SELECT A.*,ROUND(A.VALOR * (1+(I.PCT_IPI/100)),2) AS VALOR_IPI "
                    + " FROM ALB_TABELA_PRECO A, ITEM I "
                    + " WHERE A.COD_ITEM = I.COD_ITEM "
                    + " AND A.COD_ITEM = RPAD(?,15) "
                    + " AND A.COD_GRADE_1 = RPAD(?,15) "
                    + " AND A.COD_GRADE_2 = RPAD(?,15) "
                    + " AND A.COD_GRADE_3 = RPAD(?,15) "
                    + " AND A.COD_GRADE_4 = RPAD(?,15) "
                    + " AND A.COD_GRADE_5 = RPAD(?,15) "
                    + " AND I.COD_EMPRESA = ? "
                    + " ORDER BY A.DATA DESC";

            pmst = getOraclePreparedStatement(sql);
            pmst.setString(1, codItem);
            pmst.setString(2, codGrade1.equals("") ? " " : codGrade1);
            pmst.setString(3, codGrade2.equals("") ? " " : codGrade2);
            pmst.setString(4, codGrade3.equals("") ? " " : codGrade3);
            pmst.setString(5, codGrade4.equals("") ? " " : codGrade4);
            pmst.setString(6, codGrade5.equals("") ? " " : codGrade5);
            pmst.setString(7, sysVariaveis.getCodEmpresa());

            rs = pmst.executeQuery();

            while (rs.next()) {
                AlbTabelaPrecoH tab = new AlbTabelaPrecoH();
                tab.setAprovacao(rs.getDate("data_aprov"));
                tab.setAprovador(rs.getString("usuario_aprov"));
                tab.setCodItem(rs.getString("cod_item"));
                tab.setCodMoeda(rs.getInt("cod_moeda"));
                tab.setCod_grade_1(rs.getString("cod_grade_1"));
                tab.setCod_grade_2(rs.getString("cod_grade_2"));
                tab.setCod_grade_3(rs.getString("cod_grade_3"));
                tab.setCod_grade_4(rs.getString("cod_grade_4"));
                tab.setCod_grade_5(rs.getString("cod_grade_5"));
                tab.setData(rs.getDate("data"));
                tab.setTabela(rs.getInt("tabela"));
                tab.setUsuario(rs.getString("cod_usuario"));
                tab.setValidade(null);
                tab.setValor(rs.getBigDecimal("valor"));
                tab.setValor_ipi(rs.getBigDecimal("VALOR_IPI"));
                lista.add(tab);
            }

            rs.close();
            pmst.close();

            /*sql = "select * from alb_tabela_preco_h "
             + "where cod_item = rpad(?,15) "
             + "and cod_grade_1 = rpad(?,15) "
             + "and cod_grade_2 = rpad(?,15) "
             + "and cod_grade_3 = rpad(?,15) "
             + "and cod_grade_4 = rpad(?,15) "
             + "and cod_grade_5 = rpad(?,15) "
             + "order by data desc, dat_validade desc";*/
            sql = "SELECT A.*,ROUND(A.VALOR * (1+(I.PCT_IPI/100)),2) AS VALOR_IPI "
                    + " FROM ALB_TABELA_PRECO_H A, ITEM I "
                    + " WHERE A.COD_ITEM = I.COD_ITEM "
                    + " AND A.COD_ITEM = RPAD(?,15) "
                    + " AND A.COD_GRADE_1 = RPAD(?,15) "
                    + " AND A.COD_GRADE_2 = RPAD(?,15) "
                    + " AND A.COD_GRADE_3 = RPAD(?,15) "
                    + " AND A.COD_GRADE_4 = RPAD(?,15) "
                    + " AND A.COD_GRADE_5 = RPAD(?,15) "
                    + " AND I.COD_EMPRESA = ? "
                    + " ORDER BY A.DATA DESC";

            pmst = getOraclePreparedStatement(sql);
            pmst.setString(1, codItem);
            pmst.setString(2, codGrade1.equals("") ? " " : codGrade1);
            pmst.setString(3, codGrade2.equals("") ? " " : codGrade2);
            pmst.setString(4, codGrade3.equals("") ? " " : codGrade3);
            pmst.setString(5, codGrade4.equals("") ? " " : codGrade4);
            pmst.setString(6, codGrade5.equals("") ? " " : codGrade5);
            pmst.setString(7, sysVariaveis.getCodEmpresa());

            rs = pmst.executeQuery();

            while (rs.next()) {
                AlbTabelaPrecoH tabH = new AlbTabelaPrecoH();
                lista.add(popular(tabH, rs));
            }
            rs.close();
            pmst.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return lista;
    }

    private AlbTabelaPrecoH popular(AlbTabelaPrecoH tab, ResultSet rs) throws SQLException {

        tab.setAprovacao(rs.getDate("data_aprov"));
        tab.setAprovador(rs.getString("usuario_aprov"));
        tab.setCodItem(rs.getString("cod_item"));
        tab.setCodMoeda(rs.getInt("cod_moeda"));
        tab.setCod_grade_1(rs.getString("cod_grade_1"));
        tab.setCod_grade_2(rs.getString("cod_grade_2"));
        tab.setCod_grade_3(rs.getString("cod_grade_3"));
        tab.setCod_grade_4(rs.getString("cod_grade_4"));
        tab.setCod_grade_5(rs.getString("cod_grade_5"));
        tab.setData(rs.getDate("data"));
        tab.setTabela(rs.getInt("tabela"));
        tab.setUsuario(rs.getString("cod_usuario"));
        tab.setValidade(rs.getDate("dat_validade"));
        tab.setValor(rs.getBigDecimal("valor"));
        tab.setValor_ipi(rs.getBigDecimal("VALOR_IPI"));

        return tab;

    }
}
