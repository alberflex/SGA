/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package br.com.alberflex.model.dao;

import br.com.alberflex.dba.DataBase;
import br.com.alberflex.model.dto.Demanda;
import java.io.IOException;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 *
 * @author tsutilo
 */
public class DemandaDAO extends DataBase {

    private static final long serialVersionUID = 1L;

    /**
     *
     * @author tsutilo
     * @Version 2.0
     */
    public DemandaDAO() throws SQLException{
    }

 /**
     * Execulta a procedure pelo item, pelo intervalo de data Inicial e final.
     * @author Tiago Sutilo
     * @since 21/12/2009
     * @version 1
     * @param datInicial
     * @param datFinal
     * @param codItem
     * @throws SQLException
     * */
    public void isProcedDemanda(Date datInicial, Date datFinal, String codItem, String codEmpresa)throws SQLException, ClassNotFoundException, IOException{
        String sql = "{call LOGIX.ALB_CALC_DEMANDA(?, ?, ?, ?)} ";
        PreparedStatement stmt = getOraclePreparedCall(sql);
        stmt.setDate(1,(java.sql.Date) datInicial);
        stmt.setDate(2,(java.sql.Date) datFinal);
        stmt.setString(3, codItem);
        stmt.setString(4, codEmpresa);
        stmt.execute();
        stmt.close();
    }


     /**
     * Execulta uma consulta pelo código do item e pelo intervalo de data Inicial e final.
     * @author   Tiago Sutilo
     * @since    21/12/2009
     * @version  1
     * @param    datInicial
     * @param    datFinal
     * @param    codItem
     * @throws   SQLException
     * @return   Retorna um Lista de todos os Item que estão na tabela de demanda por um intervalo de datas.
     * */
    public List<Demanda> buscaDemanda(String codItem, Date datInicial, Date datFinal, String codEmpresa) throws SQLException, ClassNotFoundException, IOException{
        List<Demanda> lista = new ArrayList<Demanda>();
        String sql = " SELECT   * " +
                     " FROM     ALB_DEMANDA" +
                     " WHERE    COD_EMPRESA = ? " +
                     " AND      COD_ITEM = ? " +
                     " AND      DATA BETWEEN ? AND ? " +
                     " ORDER BY DATA ";
        PreparedStatement pstmt = getOraclePreparedStatement(sql);
        pstmt.setString(1, codEmpresa);
        pstmt.setString(2, codItem);
        pstmt.setDate(3, (java.sql.Date) datInicial);
        pstmt.setDate(4, (java.sql.Date) datFinal);
        ResultSet rs = pstmt.executeQuery();
        while (rs.next()) {
            Demanda dto = new Demanda();
            dto.setCod_empresa(rs.getString("cod_empresa"));
            dto.setCod_item(rs.getString("cod_item"));
            dto.setData(rs.getDate("data"));
            dto.setQtd(rs.getInt("qtd"));
            dto.setNum_pedido(rs.getInt("num_pedido"));
            lista.add(dto);
        }
        rs.close();
        pstmt.close();
    return lista;
    }


     /**
     * Execulta uma consulta pelo Intervalo de data, pelo código do item e pelas grades do item.
     * @author   Tiago Sutilo
     * @since    23/02/2010
     * @version  1
     * @param    datInicial
     * @param    datFinal
     * @param    codItem
     * @param    codGrade1 
     * @param    codGrade2 
     * @param    codGrade3
     * @param    codGrade4
     * @param    codGrade5
     * @throws   SQLException
     * @return   Retorna um Lista das demanda dos itens escolhidos.
     * */
    public List<Demanda> buscaDemandaGrade(Date datInicial, Date datFinal, String codItem,
                                           String codGrade1, String codGrade2, String codGrade3,
                                           String codGrade4, String codGrade5, String codEmpresa ) throws SQLException, ClassNotFoundException, IOException{
        List<Demanda> lista = new ArrayList<Demanda>();
        String sql = " SELECT    AP.COD_EMPRESA, " +
                     "           AP.NUM_PEDIDO, " +
                     "           AP.COD_ITEM, " +
                     "           AP.COD_GRADE_1," +
                     "           AP.COD_GRADE_2, " +
                     "           AP.COD_GRADE_3," +
                     "           AP.COD_GRADE_4," +
                     "           AP.COD_GRADE_5," +
                     "           AP.TOTAL, " +
                     "           AP.PRZ_ENTREGA  " +
                     " FROM      ( SELECT       PI.COD_EMPRESA AS COD_EMPRESA, " +
                     "                          PI.NUM_PEDIDO AS NUM_PEDIDO, " +
                     "                          PI.COD_ITEM AS COD_ITEM, " +
                     "                          PG.COD_GRADE_1 AS COD_GRADE_1, " +
                     "                          PG.COD_GRADE_2 AS COD_GRADE_2, " +
                     "                          PG.COD_GRADE_3 AS COD_GRADE_3, " +
                     "                          PG.COD_GRADE_4 AS COD_GRADE_4, " +
                     "                          PG.COD_GRADE_5 AS COD_GRADE_5, " +
                     "                          PI.QTD_PECAS_SOLIC - PI.QTD_PECAS_CANCEL AS TOTAL, " +
                     "                          PI.PRZ_ENTREGA AS PRZ_ENTREGA " +
                     "              FROM        PED_ITENS PI, " +
                     "                          PED_ITENS_GRADE PG, " +
                     "                          PEDIDOS P " +
                     "              WHERE       PI.COD_EMPRESA = PG.COD_EMPRESA " +
                     "              AND         PI.NUM_PEDIDO = PG.NUM_PEDIDO " +
                     "              AND         PI.COD_EMPRESA = P.COD_EMPRESA " +
                     "              AND         PI.NUM_PEDIDO = P.NUM_PEDIDO " +
                     "              AND NOT     P.COD_NAT_OPER IN (34, 1001, 1101, 2009, 2102, 2109, 2129) " +
                     "              AND         P.COD_NAT_OPER < 1000 " +
                     "              AND         P.IES_SIT_PEDIDO <> '9' " +
                     "              AND         PI.QTD_PECAS_SOLIC - PI.QTD_PECAS_CANCEL > 0 " +
                     "              AND         (Trunc(PI.PRZ_ENTREGA) between ?  AND ? ) " +
                     "              AND         PI.COD_ITEM =  ?  " +
                     "              AND         PG.COD_GRADE_1 = ? " +
                     "              AND         PG.COD_GRADE_2 = ? " +
                     "              AND         PG.COD_GRADE_3 = ? " +
                     "              AND         PG.COD_GRADE_4 = ? " +
                     "              AND         PG.COD_GRADE_5 = ? " +
                     "              and         p.cod_empresa = ? " +
                     "              UNION ALL " +
                     "              SELECT      PI.COD_EMPRESA AS COD_EMPRESA, " +
                     "                          PI.NUM_PEDIDO AS NUM_PEDIDO, " +
                     "                          PI.COD_ITEM AS COD_ITEM, " +
                     "                          PG.COD_GRADE_1 AS COD_GRADE_1, " +
                     "                          PG.COD_GRADE_2 AS COD_GRADE_2, " +
                     "                          PG.COD_GRADE_3 AS COD_GRADE_3, " +
                     "                          PG.COD_GRADE_4 AS COD_GRADE_4, " +
                     "                          PG.COD_GRADE_5 AS COD_GRADE_5, " +
                     "                          PI.QTD_PECAS_SOLIC - PI.QTD_PECAS_CANCEL AS TOTAL, " +
                     "                          PI.PRZ_ENTREGA AS PRZ_ENTREGA " +
                     "              FROM        PED_ITENS_HIST PI, " +
                     "                          PED_ITENS_GRADE_H PG, " +
                     "                          PEDIDOS_HIST P " +
                     "              WHERE       PI.COD_EMPRESA = PG.COD_EMPRESA " +
                     "              AND         PI.NUM_PEDIDO = PG.NUM_PEDIDO " +
                     "              AND         PI.COD_EMPRESA = P.COD_EMPRESA " +
                     "              AND         PI.NUM_PEDIDO = P.NUM_PEDIDO " +
                     "              AND NOT     P.COD_NAT_OPER IN (34, 1001, 1101, 2009, 2102, 2109, 2129) " +
                     "              AND         P.COD_NAT_OPER < 1000 " +
                     "              AND         P.IES_SIT_PEDIDO <> '9' " +
                     "              AND         PI.QTD_PECAS_SOLIC - PI.QTD_PECAS_CANCEL > 0 " +
                     "              AND         (Trunc(PI.PRZ_ENTREGA) between ? AND ? ) " +
                     "              AND         PI.COD_ITEM = ? " +
                     "              AND         PG.COD_GRADE_1 = ? " +
                     "              AND         PG.COD_GRADE_2 = ? " +
                     "              AND         PG.COD_GRADE_3 = ? " +
                     "              AND         PG.COD_GRADE_4 = ? " +
                     "              AND         PG.COD_GRADE_5 = ? " +
                     "              and         p.cod_empresa = ? " +
                     "              )  AP " +
                     " GROUP BY     AP.COD_EMPRESA, " +
                     "              AP.NUM_PEDIDO, " +
                     "              AP.COD_ITEM, " +
                     "              AP.COD_GRADE_1, " +
                     "              AP.COD_GRADE_2, " +
                     "              AP.COD_GRADE_3, " +
                     "              AP.COD_GRADE_4, " +
                     "              AP.COD_GRADE_5, " +
                     "              AP.TOTAL, " +
                     "              AP.PRZ_ENTREGA " +
                     " ORDER BY     AP.PRZ_ENTREGA " ;
        PreparedStatement pstmt = getOraclePreparedStatement(sql);
        pstmt.setDate(1, (java.sql.Date) datInicial);
        pstmt.setDate(2, (java.sql.Date) datFinal);
        pstmt.setString(3, codItem);
        pstmt.setString(4, codGrade1);
        pstmt.setString(5, codGrade2);
        pstmt.setString(6, codGrade3);
        pstmt.setString(7, codGrade4);
        pstmt.setString(8, codGrade5);
        pstmt.setString(9, codEmpresa);
        pstmt.setDate(10, (java.sql.Date) datInicial);
        pstmt.setDate(12, (java.sql.Date) datFinal);
        pstmt.setString(12, codItem);
        pstmt.setString(13, codGrade1);
        pstmt.setString(14, codGrade2);
        pstmt.setString(15, codGrade3);
        pstmt.setString(16, codGrade4);
        pstmt.setString(17, codGrade5);
        pstmt.setString(18, codEmpresa);
        ResultSet rs = pstmt.executeQuery();
        while (rs.next()) {
            Demanda dto = new Demanda();
            dto.setCod_empresa(rs.getString("cod_empresa"));
            dto.setNum_pedido(rs.getInt("num_pedido"));
            dto.setCod_item(rs.getString("cod_item"));
            dto.setCod_grade_1(rs.getString("cod_grade_1"));
            dto.setCod_grade_2(rs.getString("cod_grade_2"));
            dto.setCod_grade_3(rs.getString("cod_grade_3"));
            dto.setCod_grade_4(rs.getString("cod_grade_4"));
            dto.setCod_grade_5(rs.getString("cod_grade_5"));
            dto.setQtd(rs.getInt("total"));
            dto.setData(rs.getDate("prz_entrega"));
            lista.add(dto);
        }
        rs.close();
        pstmt.close();
    return lista;
    }


}
