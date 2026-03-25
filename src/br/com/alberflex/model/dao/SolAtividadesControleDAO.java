package br.com.alberflex.model.dao;

import br.com.alberflex.dba.DataBase;
import br.com.alberflex.model.dto.SolAtividadesControle;
import br.com.alberflex.model.dto.SolAtividadesUsuarios;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Date;
import java.util.LinkedList;
import java.util.List;
import util.Data;

public class SolAtividadesControleDAO {

    public static int LISTARTODOS = 0;
    public static int LISTARATUAL = 1;

    public List<SolAtividadesControle> getAtividadesDia(List<String> usuarios, int tipoListar, Date data) {

        List<SolAtividadesControle> lst = new LinkedList<SolAtividadesControle>();

        try {

            String sql = "select * FROM sol_atividades_controle ";

            if (tipoListar == LISTARATUAL) {
                sql += "WHERE trunc(data_hora_ini) = trunc(sysdate) ";
            } else {
                sql += "WHERE trunc(data_hora_ini) = ? ";
            }
            sql += "AND ( cod_usuario = ? ";

            for (int i = 1; i < usuarios.size(); i++) {
                sql += "      OR cod_usuario = ? ";
            }

            sql += ") ";

            if (tipoListar == LISTARATUAL) {
                sql += "AND data_hora_fim IS null ";
            }

            sql += "ORDER BY cod_usuario, data_hora_ini";

            PreparedStatement pmst = DataBase.getOraclePreparedStatement(sql);
            int p = 1;
            if (tipoListar == LISTARTODOS) {
                pmst.setDate(p++, (new Data()).getDate2SQLDate(data));
            }
            pmst.setString(p, usuarios.get(0));

            for (int i = 1; i < usuarios.size(); i++) {
                pmst.setString(i + p, usuarios.get(i));
            }

            ResultSet rs = pmst.executeQuery();

            while (rs.next()) {
                SolAtividadesControle ativ = new SolAtividadesControle();
                ativ = popular(rs, ativ);
                lst.add(ativ);
            }

            rs.close();
            pmst.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return lst;
    }

    private SolAtividadesControle popular(ResultSet rs, SolAtividadesControle ativ) throws SQLException {
        ativ.setCodUsuario(rs.getString("cod_usuario"));
        ativ.setDataHoraAtu(rs.getTimestamp("data_hora_atu"));
        ativ.setDataHoraFim(rs.getTimestamp("data_hora_fim"));
        ativ.setDataHoraIni(rs.getTimestamp("data_hora_ini"));
        ativ.setDescricao(rs.getString("descricao"));
        return ativ;
    }
}
