/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.alberflex.model.dao;

import br.com.alberflex.dba.DataBase;
import br.com.alberflex.model.dto.AlbTabelaAgrupAmbDTO;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.LinkedList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author daniel.pereira
 */
public class AlbTabelaAgrupAmbDAO {

    public List<AlbTabelaAgrupAmbDTO> BuscaPedidos(String empresa, String pedido) {
        List<AlbTabelaAgrupAmbDTO> toReturn = new LinkedList<AlbTabelaAgrupAmbDTO>();
        String sql = " SELECT PED.cod_cliente,nom_cliente,PED.num_pedido, ITENS.num_sequencia , nvl(AMB.cod_item,'Novo Item') AS cod_item_amb ,ITENS.cod_item\n"
                + ",nvl(cod_grade_1,' ') as cod_grade_1 \n"
                + ",nvl(cod_grade_2,' ') as cod_grade_2 \n"
                + ",nvl(cod_grade_3,' ') as cod_grade_3 \n"
                + ",nvl(cod_grade_4,' ') as cod_grade_4 \n"
                + ",nvl(cod_grade_5,' ') as cod_grade_5 \n"
                + ",ITENS.qtd_pecas_solic, ITENS.qtd_pecas_atend, ITENS.qtd_pecas_cancel\n"
                + ",dat_pedido \n"
                + ",nvl(nom_ambiente,' ') AS ambiente \n"
                + ",nvl(nom_agrupamento,' ') AS agrupamento   \n"
                + "FROM pedidos PED, ped_itens ITENS,ped_itens_grade grad, CLIENTES CLI, ALB_PED_ITENS_AMBIENTE AMB  \n"
                + "WHERE PED.num_pedido = " + pedido + " "
                + "AND  PED.cod_empresa = '" + empresa + "' \n"
                + "AND PED.num_pedido = ITENS.num_pedido(+)     \n"
                + "AND PED.cod_empresa = ITENS.cod_empresa(+) \n"
                + "AND ITENS.num_pedido = grad.num_pedido(+)     \n"
                + "AND ITENS.num_sequencia = grad.num_sequencia(+)  \n"
                + "AND ITENS.cod_empresa = grad.cod_empresa(+) \n"
                + "AND PED.cod_cliente = CLI.cod_cliente(+)    \n"
                + "AND PED.num_pedido = AMB.num_pedido(+)   \n"
                + "AND PED.cod_empresa = AMB.cod_empresa(+)  \n"
                + "AND ITENS.num_sequencia = AMB.num_sequencia(+) \n"
                + " ORDER BY num_sequencia ";
        System.out.println(sql);
        try {
            PreparedStatement stmt = (new DataBase()).getOraclePreparedStatement(sql);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                AlbTabelaAgrupAmbDTO dto = new AlbTabelaAgrupAmbDTO();
                dto.setCod_cliente(rs.getString("cod_cliente"));
                dto.setNom_cliente(rs.getString("nom_cliente"));
                dto.setNum_pedido(rs.getString("num_pedido"));
                dto.setSeq(rs.getString("num_sequencia"));
                dto.setCod_item(rs.getString("cod_item"));
                dto.setDat_pedido(rs.getString("dat_pedido"));
                dto.setAmbiente(rs.getString("ambiente"));
                dto.setAgrupamento(rs.getString("agrupamento"));
                dto.setCod_item_amb(rs.getString("cod_item_amb"));
                dto.setQtd_pecas_solic(rs.getString("qtd_pecas_solic"));
                dto.setQtd_pecas_atend(rs.getString("qtd_pecas_atend"));
                dto.setQtd_pecas_cancel(rs.getString("qtd_pecas_cancel"));
                dto.setCod_grade_1(rs.getString("cod_grade_1"));
                dto.setCod_grade_2(rs.getString("cod_grade_2"));
                dto.setCod_grade_3(rs.getString("cod_grade_3"));
                dto.setCod_grade_4(rs.getString("cod_grade_4"));
                dto.setCod_grade_5(rs.getString("cod_grade_5"));
                toReturn.add(dto);
            }
            rs.close();
            stmt.close();
        } catch (Exception e) {
            System.out.println("ERRO " + e);
        }
        return toReturn;
    }

    public String BuscaTextoPedidos(String pedido, String seq) {
        String toReturn = "";
        String sql = "  SELECT den_texto_1 as nom_cliente FROM ped_itens_texto WHERE num_pedido = " + pedido + " AND num_sequencia = " + seq + "";
        System.out.println(sql);
        try {
            PreparedStatement stmt = (new DataBase()).getOraclePreparedStatement(sql);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                toReturn = rs.getString("nom_cliente").toString();
            }
            rs.close();
            stmt.close();
        } catch (Exception e) {
            System.out.println("ERRO " + e);
        }
        return toReturn;
    }

//    public void AlterarAmbiente(String repre, String vendedor, String oper, String comis) {
//        String sql = " UPDATE alb_comis_vendedor SET perc_comis = " + comis + " WHERE cod_repres = ? AND cod_vendedor = ? AND cod_nat_oper = ? ";
//        try {
//            PreparedStatement stmt = (new DataBase()).getOraclePreparedStatement(sql);
//            stmt.setString(1, repre);
//            stmt.setString(2, vendedor);
//            stmt.setString(3, oper);
//            stmt.execute();
//            stmt.close();
//        } catch (Exception ex) {
//            Logger.getLogger(AlbConsultaForcaVendasDAO.class.getName()).log(Level.SEVERE, null, ex);
//        }
//    }
//    public void ExcluirComissao(String repre, String vendedor, String oper) {
//        String sql = " DELETE FROM logix.alb_comis_vendedor WHERE cod_repres = ? AND cod_vendedor = ? AND cod_nat_oper = ? ";
//        try {
//            PreparedStatement stmt = (new DataBase()).getOraclePreparedStatement(sql);
//            stmt.setString(1, repre);
//            stmt.setString(2, vendedor);
//            stmt.setString(3, oper);
//            stmt.execute();
//            stmt.close();
//        } catch (Exception ex) {
//            Logger.getLogger(AlbConsultaForcaVendasDAO.class.getName()).log(Level.SEVERE, null, ex);
//        }
//    }
//
    public boolean AlterarAmbiente(String empresa, String pedido, String item, String seq, String ambiente) {
        boolean toReturn = false;
        String sqlUpdate = " UPDATE ALB_PED_ITENS_AMBIENTE SET nom_ambiente = '" + ambiente + "' WHERE cod_empresa = '" + empresa + "' AND num_pedido = " + pedido + " AND num_sequencia = " + seq + "" //                + " AND cod_item = '" + item + "' "
                ;
        System.out.println(sqlUpdate);
        try {
            PreparedStatement stmt = (new DataBase()).getOraclePreparedStatement(sqlUpdate);
            if (stmt.executeUpdate() > 0) {
                toReturn = true;
            }
            stmt.close();
        } catch (Exception e) {
            System.out.println("ERRO " + e);
        }
        return toReturn;
    }

    //
    public boolean GravarNovoItem(String empresa, String pedido, String item, String seq, String agrupamento, String ambiente) {
        boolean toReturn = false;
        String sqlUpdate = " INSERT INTO ALB_PED_ITENS_AMBIENTE VALUES ('" + empresa + "', " + pedido + ", " + seq + ", '" + item + "','" + ambiente + "','" + agrupamento + "') ";
        System.out.println(sqlUpdate);
        try {
            PreparedStatement stmt = (new DataBase()).getOraclePreparedStatement(sqlUpdate);
            if (stmt.executeUpdate() > 0) {
                toReturn = true;
            }
            stmt.close();
        } catch (Exception e) {
            System.out.println("ERRO " + e);
        }
        return toReturn;
    }

    public boolean AlterarAgrupamento(String empresa, String pedido, String item, String seq, String agrupamento) {
        boolean toReturn = false;
        String sqlUpdate = " UPDATE ALB_PED_ITENS_AMBIENTE SET nom_agrupamento = '" + agrupamento + "' WHERE cod_empresa = '" + empresa + "' AND num_pedido = " + pedido + " AND num_sequencia = " + seq + "" //                + " AND cod_item = '" + item + "' "
                ;
        System.out.println(sqlUpdate);
        try {
            PreparedStatement stmt = (new DataBase()).getOraclePreparedStatement(sqlUpdate);
            if (stmt.executeUpdate() > 0) {
                toReturn = true;
            }
            stmt.close();
        } catch (Exception e) {
            System.out.println("ERRO " + e);
        }
        return toReturn;
    }

    public boolean AlterarTexto(String pedido, String seq, String texto) {
        boolean toReturn = false;
        String sqlUpdate = " UPDATE ped_itens_texto SET den_texto_1 = '" + texto + "' WHERE num_pedido = '" + pedido + "' AND num_sequencia = " + seq + " ";
        System.out.println(sqlUpdate);
        try {
            PreparedStatement stmt = (new DataBase()).getOraclePreparedStatement(sqlUpdate);
            if (stmt.executeUpdate() > 0) {
                toReturn = true;
            }
            stmt.close();
        } catch (Exception e) {
            System.out.println("ERRO " + e);
        }
        return toReturn;
    }

    public boolean PedidoProcessado(String empresa, String pedido) {
        boolean toReturn = false;
        String sqlUpdate = " INSERT INTO alb_controle_processo_agrup VALUES ('" + empresa + "', " + pedido + ", 'S') ";
        System.out.println(sqlUpdate);
        try {
            PreparedStatement stmt = (new DataBase()).getOraclePreparedStatement(sqlUpdate);
            if (stmt.executeUpdate() > 0) {
                toReturn = true;
            }
            stmt.close();
        } catch (Exception e) {
            System.out.println("ERRO " + e);
        }
        return toReturn;
    }

    public boolean PedidoJaFoiProcessado(String empresa, String pedido) {
        boolean toReturn = false;
        String sql = " SELECT COUNT(*) FROM alb_controle_processo_agrup WHERE cod_empresa = '" + empresa + "' AND num_pedido = " + pedido + " AND processado = 'S' ";
        try {
            PreparedStatement stmt = (new DataBase()).getOraclePreparedStatement(sql);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                if (rs.getInt(1) > 0) {
                    toReturn = true;
                }
            }
            rs.close();
            stmt.close();
        } catch (Exception e) {
            System.out.println("ERRO " + e);
        }
        return toReturn;
    }

}
