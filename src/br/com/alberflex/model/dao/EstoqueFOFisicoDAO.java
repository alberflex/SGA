/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package br.com.alberflex.model.dao;

import br.com.alberflex.dba.DataBase;
import br.com.alberflex.model.dto.EstoqueFOFisico;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.LinkedList;
import java.util.List;

/**
 *
 * @author tsutilo
 */
public class EstoqueFOFisicoDAO extends DataBase {

    public List<EstoqueFOFisico> getEstoqueFOFisico(int num_pedido, String cod_empresa) throws SQLException, IOException, FileNotFoundException, ClassNotFoundException {
        List<EstoqueFOFisico> toReturn = new LinkedList<EstoqueFOFisico>();
        String sql =  " SELECT   E.COD_EMPRESA,"
                    + "          G.COD_ITEM, "
                    + "          G.COD_GRADE_1, "
                    + "          G.COD_GRADE_2, "
                    + "          G.COD_GRADE_3, "
                    + "          G.COD_GRADE_4, "
                    + "          G.COD_GRADE_5, "
                    + "          E.QTD, "
                    + "          SUM(P.QTD_PECAS_SOLIC - P.QTD_PECAS_CANCEL) AS QTD_PEDIDO "
                    + "FROM      PED_ITENS P, "
                    + "          PED_ITENS_GRADE G, "
                    + "          ALB_ESTOQUE_FO_FISICO E "
                    + "WHERE     P.NUM_PEDIDO = G.NUM_PEDIDO "
                    + "AND       P.NUM_SEQUENCIA = G.NUM_SEQUENCIA "
                    + "AND       P.COD_ITEM = E.COD_ITEM "
                    + "AND       G.COD_GRADE_1 = DECODE(E.COD_GRADE_1, NULL, RPAD (' ', 15), E.COD_GRADE_1) "
                    + "AND       G.COD_GRADE_2 = DECODE(E.COD_GRADE_2, NULL, RPAD (' ', 15), E.COD_GRADE_2) "
                    + "AND       G.COD_GRADE_3 = DECODE(E.COD_GRADE_3, NULL, RPAD (' ', 15), E.COD_GRADE_3) "
                    + "AND       G.COD_GRADE_4 = DECODE(E.COD_GRADE_4, NULL, RPAD (' ', 15), E.COD_GRADE_4) "
                    + "AND       G.COD_GRADE_5 = DECODE(E.COD_GRADE_5, NULL, RPAD (' ', 15), E.COD_GRADE_5) "
                    + "AND       P.NUM_PEDIDO = ? "
                    + "AND       E.COD_EMPRESA = ? "
                    + "GROUP BY  E.COD_EMPRESA, "
                    + "          G.COD_ITEM, "
                    + "          G.COD_GRADE_1,"
                    + "          G.COD_GRADE_2, "
                    + "          G.COD_GRADE_3, "
                    + "          G.COD_GRADE_4, "
                    + "          G.COD_GRADE_5, "
                    + "          E.QTD " ;
        PreparedStatement pstmt = getOraclePreparedStatement(sql);
        pstmt.setInt(1, num_pedido);
        pstmt.setString(2, cod_empresa);
        ResultSet rs = pstmt.executeQuery();
        while (rs.next()) {
            EstoqueFOFisico dto = new EstoqueFOFisico();
            populateEstFOFisico(dto, rs);
            toReturn.add(dto);
        }
        pstmt.close();
        rs.close();
        return toReturn;
    }

 
    private void populateEstFOFisico(EstoqueFOFisico dto, ResultSet rs) throws SQLException {
        dto.setCod_empresa(rs.getString("COD_EMPRESA"));
        dto.setCod_item(rs.getString("COD_ITEM"));
        dto.setCod_grade_1(rs.getString("COD_GRADE_1"));
        dto.setCod_grade_2(rs.getString("COD_GRADE_2"));
        dto.setCod_grade_3(rs.getString("COD_GRADE_3"));
        dto.setCod_grade_4(rs.getString("COD_GRADE_4"));
        dto.setCod_grade_5(rs.getString("COD_GRADE_5"));
        dto.setQtde(rs.getInt("QTD"));
        dto.setQtd_pedido(rs.getInt("QTD_PEDIDO"));
    }

      public boolean consistenciaItensFisicoFO(int num_pedido, String codEmpresa) throws ClassNotFoundException, FileNotFoundException, IOException, SQLException{
        boolean toReturn = true;
        String sql =  " SELECT     PIG.COD_EMPRESA, "
                    + "            PIG.NUM_PEDIDO, "
                    + "            PIG.COD_ITEM, "
                    + "            PIG.COD_GRADE_1,"
                    + "            PIG.COD_GRADE_2,"
                    + "            PIG.COD_GRADE_3,"
                    + "            PIG.COD_GRADE_4,"
                    + "            PIG.COD_GRADE_5 "
                    + "FROM        PED_ITENS PI, "
                    + "            PED_ITENS_GRADE PIG "
                    + "WHERE NOT   ( TRIM(PI.COD_ITEM), "
                    + "              PIG.COD_GRADE_1, "
                    + "              PIG.COD_GRADE_2, "
                    + "              PIG.COD_GRADE_3, "
                    + "              PIG.COD_GRADE_4, "
                    + "              PIG.COD_GRADE_5 ) IN  ( SELECT  TRIM(COD_ITEM), "
                    + "                                              DECODE(COD_GRADE_1,NULL,RPAD ('', 15),RPAD (COD_GRADE_1, 15)), "
                    + "                                              DECODE(COD_GRADE_2,NULL,RPAD ('', 15),RPAD (COD_GRADE_2, 15)), "
                    + "                                              DECODE(COD_GRADE_3,NULL,RPAD ('', 15),RPAD (COD_GRADE_3, 15)), "
                    + "                                              DECODE(COD_GRADE_4,NULL,RPAD ('', 15),RPAD (COD_GRADE_4, 15)), "
                    + "                                              DECODE(COD_GRADE_5,NULL,RPAD ('', 15),RPAD (COD_GRADE_5, 15)) "
                    + "                                     FROM     ALB_ITENS_FO"
                    + "                                     where    cod_empresa = ?  ) "
                    + "AND       PI.NUM_PEDIDO = PIG.NUM_PEDIDO "
                    + "AND       PI.NUM_SEQUENCIA = PIG.NUM_SEQUENCIA "
                    + "AND       PI.NUM_PEDIDO = ? "
                    + "and       pi.cod_empresa = ? ";
        PreparedStatement pstmt = getOraclePreparedStatement(sql);
        pstmt.setString(1, codEmpresa);
        pstmt.setInt(2, num_pedido);
        pstmt.setString(3, codEmpresa);
        ResultSet rs = pstmt.executeQuery();
        if (rs.next()) {
            toReturn = false;
        }
        pstmt.close();
        rs.close();

        return toReturn;
    }


}
