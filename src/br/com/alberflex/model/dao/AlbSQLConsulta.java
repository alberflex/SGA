/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package br.com.alberflex.model.dao;

import Screen.ForcaVendas.SqlDTO;
import br.com.alberflex.dba.DataBase;
import br.com.alberflex.model.dto.Alb_campos;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.LinkedList;
import java.util.List;

/**
 *
 * @author ppereira
 */
public class AlbSQLConsulta {

    public List<Alb_campos> BuscaSql(String sql) {
        List<Alb_campos> toReturn = new LinkedList<Alb_campos>();
        try {
            PreparedStatement stmt = (new DataBase()).getOraclePreparedStatement("SELECT "+sql);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                Alb_campos dto = new Alb_campos();
                dto.setCampo1(rs.getString(1));
                dto.setCampo2(rs.getString(2));
                dto.setCampo3(rs.getString(3));
                toReturn.add(dto);
            }
            rs.close();
            stmt.close();
        } catch (Exception e) {
            System.out.println("ERRO " + e);
        }
        return toReturn;
    }

    public List<String> BuscaColunas(String tabela) {
        List<String> toReturn = new LinkedList<String>();
        String sql = " SELECT column_name FROM USER_TAB_COLUMNS  WHERE table_name = '" + tabela.toUpperCase() + "' ";
        try {
            PreparedStatement stmt = (new DataBase()).getOraclePreparedStatement(sql);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                toReturn.add(rs.getString("column_name"));
            }
            rs.close();
            stmt.close();
        } catch (Exception e) {
            System.out.println("ERRO " + e);
        }
        return toReturn;
    }

    public List<SqlDTO> BuscaDados(String tabela, List<String> ListaCampos, List<String> ListWhere, String rownum) {
        List<SqlDTO> toReturn = new LinkedList<SqlDTO>();
        String sql = " SELECT " + ListaCampos.toString().replace("[", "").replace("]", "") + " "
                + " FROM " + tabela.toUpperCase()
                + " WHERE 1=1 " + ListWhere.toString().replace("[", "").replace("]", "").replace(",", "").replace("@", ",")
                + " AND ROWNUM <= " + rownum + " ";
        try {
            PreparedStatement stmt = (new DataBase()).getOraclePreparedStatement(sql);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                SqlDTO dto = new SqlDTO();
                dto.setCampo1((ListaCampos.size() > 0 ? (rs.getString(ListaCampos.get(0)) == null ? "" : rs.getString(ListaCampos.get(0))) : ""));
                dto.setCampo2((ListaCampos.size() > 1 ? (rs.getString(ListaCampos.get(1)) == null ? "" : rs.getString(ListaCampos.get(1))) : ""));
                dto.setCampo3((ListaCampos.size() > 2 ? (rs.getString(ListaCampos.get(2)) == null ? "" : rs.getString(ListaCampos.get(2))) : ""));
                dto.setCampo4((ListaCampos.size() > 3 ? (rs.getString(ListaCampos.get(3)) == null ? "" : rs.getString(ListaCampos.get(3))) : ""));
                dto.setCampo5((ListaCampos.size() > 4 ? (rs.getString(ListaCampos.get(4)) == null ? "" : rs.getString(ListaCampos.get(4))) : ""));
                dto.setCampo6((ListaCampos.size() > 5 ? (rs.getString(ListaCampos.get(5)) == null ? "" : rs.getString(ListaCampos.get(5))) : ""));
                dto.setCampo7((ListaCampos.size() > 6 ? (rs.getString(ListaCampos.get(6)) == null ? "" : rs.getString(ListaCampos.get(6))) : ""));
                dto.setCampo8((ListaCampos.size() > 7 ? (rs.getString(ListaCampos.get(7)) == null ? "" : rs.getString(ListaCampos.get(7))) : ""));
                dto.setCampo9((ListaCampos.size() > 8 ? (rs.getString(ListaCampos.get(8)) == null ? "" : rs.getString(ListaCampos.get(8))) : ""));
                dto.setCampo10((ListaCampos.size() > 9 ? (rs.getString(ListaCampos.get(9)) == null ? "" : rs.getString(ListaCampos.get(9))) : ""));
                dto.setCampo11((ListaCampos.size() > 10 ? (rs.getString(ListaCampos.get(10)) == null ? "" : rs.getString(ListaCampos.get(10))) : ""));
                dto.setCampo12((ListaCampos.size() > 11 ? (rs.getString(ListaCampos.get(11)) == null ? "" : rs.getString(ListaCampos.get(11))) : ""));
                dto.setCampo13((ListaCampos.size() > 12 ? (rs.getString(ListaCampos.get(12)) == null ? "" : rs.getString(ListaCampos.get(12))) : ""));
                dto.setCampo14((ListaCampos.size() > 13 ? (rs.getString(ListaCampos.get(13)) == null ? "" : rs.getString(ListaCampos.get(13))) : ""));
                dto.setCampo15((ListaCampos.size() > 14 ? (rs.getString(ListaCampos.get(14)) == null ? "" : rs.getString(ListaCampos.get(14))) : ""));
                dto.setCampo16((ListaCampos.size() > 15 ? (rs.getString(ListaCampos.get(15)) == null ? "" : rs.getString(ListaCampos.get(15))) : ""));
                dto.setCampo17((ListaCampos.size() > 16 ? (rs.getString(ListaCampos.get(16)) == null ? "" : rs.getString(ListaCampos.get(16))) : ""));
                dto.setCampo18((ListaCampos.size() > 17 ? (rs.getString(ListaCampos.get(17)) == null ? "" : rs.getString(ListaCampos.get(17))) : ""));
                dto.setCampo19((ListaCampos.size() > 18 ? (rs.getString(ListaCampos.get(18)) == null ? "" : rs.getString(ListaCampos.get(18))) : ""));
                dto.setCampo20((ListaCampos.size() > 19 ? (rs.getString(ListaCampos.get(19)) == null ? "" : rs.getString(ListaCampos.get(19))) : ""));
                dto.setCampo21((ListaCampos.size() > 20 ? (rs.getString(ListaCampos.get(20)) == null ? "" : rs.getString(ListaCampos.get(20))) : ""));
                dto.setCampo22((ListaCampos.size() > 21 ? (rs.getString(ListaCampos.get(21)) == null ? "" : rs.getString(ListaCampos.get(21))) : ""));
                dto.setCampo23((ListaCampos.size() > 22 ? (rs.getString(ListaCampos.get(22)) == null ? "" : rs.getString(ListaCampos.get(22))) : ""));
                dto.setCampo24((ListaCampos.size() > 23 ? (rs.getString(ListaCampos.get(23)) == null ? "" : rs.getString(ListaCampos.get(23))) : ""));
                dto.setCampo25((ListaCampos.size() > 24 ? (rs.getString(ListaCampos.get(24)) == null ? "" : rs.getString(ListaCampos.get(24))) : ""));
                dto.setCampo26((ListaCampos.size() > 25 ? (rs.getString(ListaCampos.get(25)) == null ? "" : rs.getString(ListaCampos.get(25))) : ""));
                dto.setCampo27((ListaCampos.size() > 26 ? (rs.getString(ListaCampos.get(26)) == null ? "" : rs.getString(ListaCampos.get(26))) : ""));
                dto.setCampo28((ListaCampos.size() > 27 ? (rs.getString(ListaCampos.get(27)) == null ? "" : rs.getString(ListaCampos.get(27))) : ""));
                dto.setCampo29((ListaCampos.size() > 28 ? (rs.getString(ListaCampos.get(28)) == null ? "" : rs.getString(ListaCampos.get(28))) : ""));
                dto.setCampo30((ListaCampos.size() > 29 ? (rs.getString(ListaCampos.get(29)) == null ? "" : rs.getString(ListaCampos.get(29))) : ""));
                dto.setCampo31((ListaCampos.size() > 30 ? (rs.getString(ListaCampos.get(30)) == null ? "" : rs.getString(ListaCampos.get(30))) : ""));
                dto.setCampo32((ListaCampos.size() > 31 ? (rs.getString(ListaCampos.get(31)) == null ? "" : rs.getString(ListaCampos.get(31))) : ""));
                dto.setCampo33((ListaCampos.size() > 32 ? (rs.getString(ListaCampos.get(32)) == null ? "" : rs.getString(ListaCampos.get(32))) : ""));
                dto.setCampo34((ListaCampos.size() > 33 ? (rs.getString(ListaCampos.get(33)) == null ? "" : rs.getString(ListaCampos.get(33))) : ""));
                dto.setCampo35((ListaCampos.size() > 34 ? (rs.getString(ListaCampos.get(34)) == null ? "" : rs.getString(ListaCampos.get(34))) : ""));
                dto.setCampo36((ListaCampos.size() > 35 ? (rs.getString(ListaCampos.get(35)) == null ? "" : rs.getString(ListaCampos.get(35))) : ""));
                dto.setCampo37((ListaCampos.size() > 36 ? (rs.getString(ListaCampos.get(36)) == null ? "" : rs.getString(ListaCampos.get(36))) : ""));
                dto.setCampo38((ListaCampos.size() > 37 ? (rs.getString(ListaCampos.get(37)) == null ? "" : rs.getString(ListaCampos.get(37))) : ""));
                dto.setCampo39((ListaCampos.size() > 38 ? (rs.getString(ListaCampos.get(38)) == null ? "" : rs.getString(ListaCampos.get(38))) : ""));
                dto.setCampo40((ListaCampos.size() > 39 ? (rs.getString(ListaCampos.get(39)) == null ? "" : rs.getString(ListaCampos.get(39))) : ""));

                toReturn.add(dto);
            }
            rs.close();
            stmt.close();
        } catch (Exception e) {
            System.out.println("ERRO " + e);
        }
        return toReturn;
    }
}
