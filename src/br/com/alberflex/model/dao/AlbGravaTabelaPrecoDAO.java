/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package br.com.alberflex.model.dao;

import br.com.alberflex.dba.DataBase;
import br.com.alberflex.model.dto.AlbCombinacaoTabelaDTO;
import br.com.alberflex.model.dto.AlbGravaTabelaPrecoDTO;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.LinkedList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

public class AlbGravaTabelaPrecoDAO {

    public List<AlbGravaTabelaPrecoDTO> Busca(String maxLinha, String item, String grade1, String grade2, String grade3, String grade4, String grade5, String moeda, String valor, String tabela) {
        List<AlbGravaTabelaPrecoDTO> toReturn = new LinkedList<AlbGravaTabelaPrecoDTO>();
        String sql = "SELECT cod_item,cod_grade_1,cod_grade_2,cod_grade_3,cod_grade_4,cod_grade_5,cod_moeda,valor,tabela "
                + " FROM alb_tabela_preco"
                + " WHERE 1 = 1 "
                + (item.equals("") ? "" : " AND cod_item in ('" + item.replace(",", "','").toUpperCase().trim() + "')")
                + (grade1.equals("") ? "" : " AND cod_grade_1 in ('" + grade1.replace(",", "','").toUpperCase().trim() + "')")
                + (grade2.equals("") ? "" : " AND cod_grade_2 in ('" + grade2.replace(",", "','").toUpperCase().trim() + "')")
                + (grade3.equals("") ? "" : " AND cod_grade_3 in ('" + grade3.replace(",", "','").toUpperCase().trim() + "')")
                + (grade4.equals("") ? "" : " AND cod_grade_4 in ('" + grade4.replace(",", "','").toUpperCase().trim() + "')")
                + (grade5.equals("") ? "" : " AND cod_grade_5 in ('" + grade5.replace(",", "','").toUpperCase().trim() + "')")
                + (moeda.equals("") ? "" : " AND cod_moeda in ('" + moeda.replace(",", "','").toUpperCase().trim() + "')")
                + (valor.equals("") ? "" : " AND valor = '" + valor.toUpperCase().trim() + "'")
                + (tabela.equals("") ? "" : " AND tabela in ('" + tabela.replace(",", "','").toUpperCase().trim() + "')")
                + " AND ROWNUM <= " + maxLinha + " ";
        System.out.println(sql);
        try {
            PreparedStatement stmt = (new DataBase()).getOraclePreparedStatement(sql);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                AlbGravaTabelaPrecoDTO dto = new AlbGravaTabelaPrecoDTO();
                dto.setCod_item(rs.getString("cod_item"));
                dto.setCod_grade_1(rs.getString("cod_grade_1"));
                dto.setCod_grade_2(rs.getString("cod_grade_2"));
                dto.setCod_grade_3(rs.getString("cod_grade_3"));
                dto.setCod_grade_4(rs.getString("cod_grade_4"));
                dto.setCod_grade_5(rs.getString("cod_grade_5"));
                dto.setCod_moeda(rs.getString("cod_moeda"));
                dto.setValor(rs.getString("valor"));
                dto.setTabela(rs.getString("tabela"));
                toReturn.add(dto);
            }
            rs.close();
            stmt.close();
        } catch (Exception e) {
            System.out.println("ERRO " + e);
        }
        return toReturn;
    }

    public String Deleta(String item, String grade1, String grade2, String grade3, String grade4, String grade5, String moeda, String valor, String tabela) {
        String returno = "";
        String sql = " DELETE FROM alb_tabela_preco WHERE cod_item = '" + item.toUpperCase() + "'"
                + " AND cod_grade_1 = '" + grade1.trim().toUpperCase() + "'"
                + " AND cod_grade_2  = '" + grade2.trim().toUpperCase() + "'"
                + " AND cod_grade_3  = '" + grade3.trim().toUpperCase() + "'"
                + " AND cod_grade_4  = '" + grade4.trim().toUpperCase() + "'"
                + " AND cod_grade_5  = '" + grade5.trim().toUpperCase() + "'"
                + " AND cod_moeda = " + moeda.trim()
                + " AND valor = " + valor.trim()
                + " AND tabela = " + tabela.trim();
        try {
            System.out.println(sql);
            PreparedStatement stmt = (new DataBase()).getOraclePreparedStatement(sql);
            stmt.execute();
            stmt.close();
            returno = "DELETE OK ";
        } catch (Exception e) {
            System.out.println("ERRO " + e);
            returno = "ERRO " + e;
        }
        return returno;
    }

    public String DuplicarTabela(String tabela, String tabelaNova) {
        String returno = "";
        String sql = "INSERT INTO alb_tabela_preco \n"
                + "SELECT "
                + "cod_item, "
                + "cod_grade_1, "
                + "cod_grade_2, "
                + "cod_grade_3, "
                + "cod_grade_4, "
                + "cod_grade_5, "
                + "cod_moeda,"
                + "valor, "
                + tabelaNova + " AS tabela, "
                + "data, "
                + "cod_usuario, "
                + "data_aprov, "
                + "usuario_aprov "
                + "FROM alb_tabela_preco WHERE tabela = " + tabela.trim();
        try {
            System.out.println(sql);
            PreparedStatement stmt = (new DataBase()).getOraclePreparedStatement(sql);
            stmt.execute();
            stmt.close();
            returno = "OK";
        } catch (Exception e) {
            System.out.println("ERRO " + e);
            returno = "ERRO " + e;
        }
        return returno;
    }

    public String GravarAlb_tabela_prec_h(String tabela) {
        String returno = "";
        String sql = "INSERT INTO alb_tabela_preco_h \n"
                + "SELECT "
                + "cod_item, "
                + "cod_grade_1, "
                + "cod_grade_2, "
                + "cod_grade_3, "
                + "cod_grade_4, "
                + "cod_grade_5, "
                + "tabela, "
                + "valor, "
                + "data, "
                + "cod_usuario, "
                + "cod_moeda,"
                + "sysdate AS dat_validade, "
                + "data_aprov, "
                + "usuario_aprov "
                + "FROM alb_tabela_preco WHERE tabela = " + tabela.trim();
        try {
            System.out.println(sql);
            PreparedStatement stmt = (new DataBase()).getOraclePreparedStatement(sql);
            stmt.execute();
            stmt.close();
            returno = "OK";
        } catch (Exception e) {
            System.out.println("ERRO " + e);
            returno = "ERRO " + e;
        }
        return returno;
    }

    public String AplicarDescontoOuAcrescimo(String tabela, String indice) {
        String returno = "";
        String sql = " UPDATE alb_tabela_preco SET valor = valor * " + indice + " WHERE tabela = " + tabela.trim();
        try {
            System.out.println(sql);
            PreparedStatement stmt = (new DataBase()).getOraclePreparedStatement(sql);
            stmt.execute();
            stmt.close();
            returno = "OK";
        } catch (Exception e) {
            System.out.println("ERRO " + e);
            returno = "ERRO " + e;
        }
        return returno;
    }

    public String Insert(String item, String grade1, String grade2, String grade3, String grade4, String grade5, String moeda, String valor, String tabela) {
        String returno = "";
        PreparedStatement stmt = null;
        String sql = " INSERT INTO alb_tabela_preco VALUES ('" + item.trim().toUpperCase() + "',"
                + (grade1.trim().equals("") ? " '               ', " : " '" + grade1.trim().toUpperCase() + "',")
                + (grade2.trim().equals("") ? " '               ', " : " '" + grade2.trim().toUpperCase() + "',")
                + (grade3.trim().equals("") ? " '               ', " : " '" + grade3.trim().toUpperCase() + "',")
                + (grade4.trim().equals("") ? " '               ', " : " '" + grade4.trim().toUpperCase() + "',")
                + (grade5.trim().equals("") ? " '               ', " : " '" + grade5.trim().toUpperCase() + "',")
                + moeda.trim().toUpperCase() + "," + valor.trim().toUpperCase() + "," + tabela.trim().toUpperCase() + ",SYSDATE,'SGA',SYSDATE,'SGA') ";
        try {
            //System.out.println(sql);
            stmt = (new DataBase()).getOraclePreparedStatement(sql);
            stmt.execute();
            stmt.close();
            returno = "INSERT OK ";
        } catch (Exception e) {
//            returno = "ERRO " + e;
            String sql2 = " UPDATE alb_tabela_preco SET "
                    //                + " cod_item = " + item + ", "
                    //                + " cod_grade_1 = " + grade1 + ", "
                    //                + " cod_grade_2 = " + grade2 + ", "
                    //                + " cod_grade_3 = " + grade3 + ", "
                    //                + " cod_grade_4 = " + grade4 + ", "
                    //                + " cod_grade_5 = " + grade5 + ", "
                    //                + " cod_moeda = " + moeda + ", "
                    + " valor = " + valor + " "
                    //                + " tabela = " + tabela + " "
                    + " WHERE cod_item = '" + item.trim().toUpperCase() + "'"
                    + (grade1.trim().equals("") ? " AND cod_grade_1 = '               ' " : " AND cod_grade_1 = '" + grade1.trim().toUpperCase() + "'")
                    + (grade2.trim().equals("") ? " AND cod_grade_2 = '               ' " : " AND cod_grade_2 = '" + grade2.trim().toUpperCase() + "'")
                    + (grade3.trim().equals("") ? " AND cod_grade_3 = '               ' " : " AND cod_grade_3 = '" + grade3.trim().toUpperCase() + "'")
                    + (grade4.trim().equals("") ? " AND cod_grade_4 = '               ' " : " AND cod_grade_4 = '" + grade4.trim().toUpperCase() + "'")
                    + (grade5.trim().equals("") ? " AND cod_grade_5 = '               ' " : " AND cod_grade_5 = '" + grade5.trim().toUpperCase() + "'")
                    + " AND cod_moeda = " + moeda.trim().toUpperCase()
                    //+ " AND valor = " + valor
                    + " AND tabela = " + tabela.trim().toUpperCase();
            try {
                //System.out.println(sql2);
                stmt.close();
                stmt = (new DataBase()).getOraclePreparedStatement(sql2);
                if (stmt.executeUpdate() == 0) {
                    returno = "Nao foi feito UPDATE";
                } else {
                    returno = "UPDATE OK ";
                }
                stmt.execute();
                stmt.close();
            } catch (Exception ee) {
                System.out.println(ee.toString().replace("java.sql.SQLException: ORA-00904: ", ""));
                returno = ee.toString();
            }
        }
        try {
            stmt.close();
        } catch (SQLException ex) {
            System.out.println(ex);
        }
        return returno;
    }

    public String conusltaID() {
        String returno = "";
        try {
            String sql0 = "SELECT Nvl(Max(id_comb),0)+1 as id FROM alb_tabela_combinacao";
            PreparedStatement stmt0 = (new DataBase()).getOraclePreparedStatement(sql0);
            ResultSet rs = stmt0.executeQuery();
            while (rs.next()) {
                returno = rs.getString("id");
            }
            stmt0.execute();
            stmt0.close();
        } catch (Exception e) {
            System.out.println("ERRO " + e);
            returno = "ERRO " + e;
        }
        return returno;
    }

    public String InsertCombinação(String item, String secGrade, String codgrade, String valor, String nome, String id) {
        String returno = "";
        String sql = " INSERT INTO alb_tabela_combinacao VALUES ("
                + "" + id + ", "
                + "'01', "
                + "'" + item + "',"
                + "'" + secGrade + "',"
                + "'" + codgrade + "',"
                + "" + valor + ","
                + "'" + nome + "',sysdate"
                + ")";
        try {
            System.out.println(sql);
            PreparedStatement stmt = (new DataBase()).getOraclePreparedStatement(sql);
            stmt.execute();
            stmt.close();
            returno = "OK";
        } catch (Exception e) {
            System.out.println("ERRO " + e);
            returno = "ERRO " + e;
        }
        return returno;
    }

    public List<AlbCombinacaoTabelaDTO> BuscaCombinacao() {
        List<AlbCombinacaoTabelaDTO> toReturn = new LinkedList<AlbCombinacaoTabelaDTO>();
        String sql = "SELECT id_comb,Nvl(nome,' ') as nome,To_Char(data,'dd/mm/yyyy') AS data,Nvl(Count(id_comb),0) AS Qtd FROM alb_tabela_combinacao GROUP BY id_comb, nome,data ";
        System.out.println(sql);
        try {
            PreparedStatement stmt = (new DataBase()).getOraclePreparedStatement(sql);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                AlbCombinacaoTabelaDTO dto = new AlbCombinacaoTabelaDTO();
                dto.setId_comb(rs.getString("id_comb"));
                dto.setNome(rs.getString("nome"));
                dto.setData(rs.getString("data"));
                dto.setQtd(rs.getString("Qtd"));
                toReturn.add(dto);
            }
            rs.close();
            stmt.close();
        } catch (Exception e) {
            System.out.println("ERRO " + e);
        }
        return toReturn;
    }

     public List<AlbCombinacaoTabelaDTO> BuscaCombinacaoNome(String id) {
        List<AlbCombinacaoTabelaDTO> toReturn = new LinkedList<AlbCombinacaoTabelaDTO>();
        String sql = "SELECT cod_item,sec_grade,cod_grade,valor,nome FROM alb_tabela_combinacao WHERE id_comb = "+id+"";
        System.out.println(sql);
        try {
            PreparedStatement stmt = (new DataBase()).getOraclePreparedStatement(sql);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                AlbCombinacaoTabelaDTO dto = new AlbCombinacaoTabelaDTO();
                dto.setItem(rs.getString("cod_item"));
                dto.setSecGrade(rs.getString("sec_grade"));
                dto.setCodGrade(rs.getString("cod_grade"));
                dto.setValor(rs.getString("valor"));
                dto.setNome(rs.getString("nome"));
                
                toReturn.add(dto);
            }
            rs.close();
            stmt.close();
        } catch (Exception e) {
            System.out.println("ERRO " + e);
        }
        return toReturn;
    }
     
    public String DeletarCombinacao(String id) {
        String returno = "";
        String sql = " delete from alb_tabela_combinacao where id_comb = " + id + "";
        try {
            System.out.println(sql);
            PreparedStatement stmt = (new DataBase()).getOraclePreparedStatement(sql);
            stmt.execute();
            stmt.close();
            returno = "OK";
        } catch (Exception e) {
            System.out.println("ERRO " + e);
            returno = "ERRO " + e;
        }
        return returno;
    }

}
