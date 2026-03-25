/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package br.com.alberflex.model.dao;

import API.sysVariaveis;
import br.com.alberflex.dba.DataBase;
import br.com.alberflex.model.dto.AlbTabelaPrecoReprov;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.LinkedList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author vbignardi
 */
public class AlbTabelaPrecoReprovDAO {
    
    // Vinicius Bignardi 03/12/2020 - #51739
    public void insertValorTabelaReprov(Connection con, AlbTabelaPrecoReprov reprovPreco) throws Exception {

        String sql = " INSERT INTO ALB_TABELA_PRECO_REPROV (cod_item, "
                + "cod_grade_1,"
                + "cod_grade_2,"
                + "cod_grade_3,"
                + "cod_grade_4,"
                + "cod_grade_5,"
                + "moeda,"
                + "moeda_novo,"
                + "valor,"
                + "valor_novo,"
                + "tabela,"
                + "data,"
                + "cod_usuario,"
                + "data_reprov,"
                + "usuario_reprov)"
                + "VALUES(?,?,?,?,?,?,?,?,?,?,?,SYSDATE,?,SYSDATE,?)";
                
        try {
            PreparedStatement stmt = con.prepareStatement(sql);
            stmt.setString(1, reprovPreco.getItem());
            stmt.setString(2, reprovPreco.getGrade1().equals("") ? " " : reprovPreco.getGrade1());
            stmt.setString(3, reprovPreco.getGrade2().equals("") ? " " : reprovPreco.getGrade2());
            stmt.setString(4, reprovPreco.getGrade3().equals("") ? " " : reprovPreco.getGrade3());
            stmt.setString(5, reprovPreco.getGrade4().equals("") ? " " : reprovPreco.getGrade4());
            stmt.setString(6, reprovPreco.getGrade5().equals("") ? " " : reprovPreco.getGrade5());
            stmt.setInt(7, reprovPreco.getMoeda());
            stmt.setInt(8, reprovPreco.getMoedaNovo());
            stmt.setBigDecimal(9, reprovPreco.getValAnt());
            stmt.setBigDecimal(10, reprovPreco.getValNovo());
            stmt.setInt(11, reprovPreco.getTabela());
            stmt.setString(12, reprovPreco.getUsuario());
            stmt.setString(13, sysVariaveis.getUser());
            stmt.executeUpdate();

            stmt.close();

        } catch (SQLException ex) {
            Logger.getLogger(AlbTabelaPrecoAprovDAO.class
                    .getName()).log(Level.SEVERE, null, ex);
            throw new Exception(ex.getMessage());
        }
    }
    
    // Vinicius Bignardi 03/12/2020 - #51739
    public List<AlbTabelaPrecoReprov> listarReprovados(String codItem, String codGrade1, String codGrade2,
            String codGrade3, String codGrade4, String codGrade5, int tabela) {
        List<AlbTabelaPrecoReprov> listReprov = new LinkedList<AlbTabelaPrecoReprov>();

        String sql = " SELECT * "
                   + " FROM  logix.alb_tabela_preco_reprov "
                   + " WHERE cod_item = rpad(?,15) "
                   + " AND cod_grade_1 = rpad(?,15) "
                   + " AND cod_grade_2 = rpad(?,15) "
                   + " AND cod_grade_3 = rpad(?,15) "
                   + " AND cod_grade_4 = rpad(?,15) "
                   + " AND cod_grade_5 = rpad(?,15) "
                   + " AND tabela = ? ";

        try {
            PreparedStatement stmt = DataBase.getOraclePreparedStatement(sql);
            stmt.setString(1, codItem);
            stmt.setString(2, codGrade1.equals("") ? " " :codGrade1);
            stmt.setString(3, codGrade2.equals("") ? " " :codGrade2);
            stmt.setString(4, codGrade3.equals("") ? " " :codGrade3);
            stmt.setString(5, codGrade4.equals("") ? " " :codGrade4);
            stmt.setString(6, codGrade5.equals("") ? " " :codGrade5);
            stmt.setInt(7, tabela);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                AlbTabelaPrecoReprov dto = new AlbTabelaPrecoReprov();
                dto.setItem(rs.getString("cod_item").trim());
                dto.setGrade1(rs.getString("cod_grade_1").trim());
                dto.setGrade2(rs.getString("cod_grade_2").trim());
                dto.setGrade3(rs.getString("cod_grade_3").trim());
                dto.setGrade4(rs.getString("cod_grade_4").trim());
                dto.setGrade5(rs.getString("cod_grade_5").trim());
                dto.setMoeda(rs.getInt("moeda"));
                dto.setMoeda(rs.getInt("moeda_novo"));
                dto.setValAnt(rs.getBigDecimal("valor"));
                dto.setValAnt(rs.getBigDecimal("valor_novo"));
                dto.setTabela(rs.getInt("tabela"));
                dto.setData(rs.getDate("data"));
                dto.setUsuario(sysVariaveis.getUser());
                dto.setReprovacao(rs.getDate("data_reprov"));
                dto.setReprovador(rs.getString("usuario_reprov"));
                listReprov.add(dto);
            }

            rs.close();
            stmt.close();

        } catch (SQLException ex) {
            Logger.getLogger(AlbTabelaPrecoAprovDAO.class
                    .getName()).log(Level.SEVERE, null, ex);
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(AlbTabelaPrecoAprovDAO.class
                    .getName()).log(Level.SEVERE, null, ex);
        } catch (FileNotFoundException ex) {
            Logger.getLogger(AlbTabelaPrecoAprovDAO.class
                    .getName()).log(Level.SEVERE, null, ex);
        } catch (IOException ex) {
            Logger.getLogger(AlbTabelaPrecoAprovDAO.class
                    .getName()).log(Level.SEVERE, null, ex);
        }
        return listReprov;
    }
}
