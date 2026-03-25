/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package br.com.alberflex.model.dao;

import br.com.alberflex.dba.DataBase;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.LinkedList;
import java.util.List;

/**
 *
 * @author tsutilo
 */
public class AlbEstoqueKardexDAO extends DataBase {

    public boolean AjustaEstoqueFO(String tipMovto, String Usuario, int num_pedido, String codEmpresa, Connection con) throws ClassNotFoundException, IOException, SQLException {
        boolean toReturn = false;

        String sql = " SELECT    PIG.COD_EMPRESA, "
                + "           PIG.NUM_PEDIDO, "
                + "           PIG.COD_ITEM, "
                + "           PIG.COD_GRADE_1,"
                + "           PIG.COD_GRADE_2,"
                + "           PIG.COD_GRADE_3,"
                + "           PIG.COD_GRADE_4,"
                + "           PIG.COD_GRADE_5 "
                + " FROM      PED_ITENS PI, "
                + "           PED_ITENS_GRADE PIG "
                + " WHERE    ( TRIM(PI.COD_ITEM), "
                + "           PIG.COD_GRADE_1, "
                + "           PIG.COD_GRADE_2, "
                + "           PIG.COD_GRADE_3, "
                + "           PIG.COD_GRADE_4, "
                + "           PIG.COD_GRADE_5 ) IN  ( SELECT  TRIM(COD_ITEM), "
                + "                                           DECODE(COD_GRADE_1,NULL,RPAD ('', 15),RPAD (COD_GRADE_1, 15)), "
                + "                                           DECODE(COD_GRADE_2,NULL,RPAD ('', 15),RPAD (COD_GRADE_2, 15)), "
                + "                                           DECODE(COD_GRADE_3,NULL,RPAD ('', 15),RPAD (COD_GRADE_3, 15)), "
                + "                                           DECODE(COD_GRADE_4,NULL,RPAD ('', 15),RPAD (COD_GRADE_4, 15)), "
                + "                                           DECODE(COD_GRADE_5,NULL,RPAD ('', 15),RPAD (COD_GRADE_5, 15)) "
                + "                                  FROM     ALB_ITENS_FO "
                + "                                  WHERE    COD_EMPRESA = ? ) "
                + " AND       PI.NUM_PEDIDO = PIG.NUM_PEDIDO "
                + " AND       PI.NUM_SEQUENCIA = PIG.NUM_SEQUENCIA "
                + " AND       PI.NUM_PEDIDO = ? "
                + " AND       PI.COD_EMPRESA = ? ";

        PreparedStatement pstmt =  con.prepareStatement(sql);
        pstmt.setString(1, codEmpresa);
        pstmt.setInt(2, num_pedido);
        pstmt.setString(3, codEmpresa);
        ResultSet rs = pstmt.executeQuery();
        if (rs.next()) { toReturn = true; }

        if (toReturn) {
            if( ! (tipMovto.equals("C"))){
                if (inserirKardex("FISICO", tipMovto, Usuario, num_pedido, codEmpresa, con)) {
                    if (KardexFO("FISICO", tipMovto, num_pedido, codEmpresa, con)) {
                       if(tipMovto.equals("E")){
                            if (inserirKardex("VIRTUAL", tipMovto, Usuario, num_pedido, codEmpresa, con)) {
                               if (KardexFO("VIRTUAL", tipMovto, num_pedido, codEmpresa, con)) { toReturn = true; }
                               else { toReturn = false; }
                           } else {toReturn = false; }
                        } else { toReturn = true; }
                      } else { toReturn = false; }
                } else { toReturn = false; }
            } else {
                if(verificaKardexFV(tipMovto, num_pedido, codEmpresa, con)){
                    toReturn = false;
                }else { 
                    if (inserirKardex("VIRTUAL", tipMovto, Usuario, num_pedido, codEmpresa, con)) {
                        if(CancelarKardexFV(tipMovto, num_pedido, codEmpresa, con)){
                            toReturn = true; 
                        }else { toReturn = false; }
                    }else { toReturn = false; }
                }
           }
    } else { toReturn = false; }

        return toReturn;
    }

    public boolean inserirKardex(String kardexTipo, String tip_movto, String usuario, int num_pedido, String codEmpresa, Connection con) throws ClassNotFoundException, FileNotFoundException, IOException, SQLException {
        boolean toReturn = false;
        String sql = "";

        if (kardexTipo.equals("VIRTUAL")) {
            sql = " INSERT INTO    ALB_ESTOQUE_FO_KARDEX_FV "
                    + "                (SELECT 	PI.COD_EMPRESA, "
                    + "				PI.NUM_PEDIDO, "
                    + "				PI.COD_ITEM, "
                    + "				PG.COD_GRADE_1, "
                    + "				PG.COD_GRADE_2, "
                    + "				PG.COD_GRADE_3, "
                    + "				PG.COD_GRADE_4, "
                    + "				PG.COD_GRADE_5, "
                    + "				? AS TIP_MOVTO, "
                    + "				SYSDATE AS DATA, "
                    + "				E.SALDO, "
                    + "				SUM (PI.QTD_PECAS_SOLIC) AS QTD_SOLIC, "
                    + "                         ?  AS USUARIO "
                    + " 		 FROM 	PED_ITENS PI, "
                    + "				PED_ITENS_GRADE PG, "
                    + "                         ALB_ESTOQUE_FO E "
                    + " 		 WHERE 	PI.COD_EMPRESA = PG.COD_EMPRESA "
                    + " 		 AND 	PI.NUM_PEDIDO = PG.NUM_PEDIDO "
                    + " 		 AND 	PI.NUM_SEQUENCIA = PG.NUM_SEQUENCIA "
                    + " 		 AND    PI.COD_EMPRESA = E.COD_EMPRESA "
                    + " 		 AND 	PI.COD_ITEM = E.COD_ITEM "
                    + " 		 AND    (PG.COD_GRADE_1 = E.COD_GRADE_1 OR E.COD_GRADE_1 IS NULL ) "
                    + " 		 AND    (PG.COD_GRADE_2 = E.COD_GRADE_2 OR E.COD_GRADE_2 IS NULL ) "
                    + " 		 AND    (PG.COD_GRADE_3 = E.COD_GRADE_3 OR E.COD_GRADE_3 IS NULL ) "
                    + " 		 AND    (PG.COD_GRADE_4 = E.COD_GRADE_4 OR E.COD_GRADE_4 IS NULL ) "
                    + " 		 AND    (PG.COD_GRADE_5 = E.COD_GRADE_5 OR E.COD_GRADE_5 IS NULL ) "
                    + " 		 AND 	PI.QTD_PECAS_SOLIC - PI.QTD_PECAS_CANCEL > 0 "
                    + " 		 AND 	PI.COD_ITEM LIKE 'FO%' "
                    + " 		 AND 	PI.NUM_PEDIDO = ? "
                    + "                  AND    PI.COD_EMPRESA = ? "
                    + "                  GROUP BY   PI.COD_EMPRESA, "
                    + "                             PI.NUM_PEDIDO, "
                    + "                             PI.COD_ITEM, "
                    + "                             PG.COD_GRADE_1, "
                    + "                             PG.COD_GRADE_2, "
                    + "                             PG.COD_GRADE_3, "
                    + "                             PG.COD_GRADE_4, "
                    + "                             PG.COD_GRADE_5, "
                    + "                             ?, "
                    + "                             SYSDATE, "
                    + "                             E.SALDO, "
                    + "                             ? )" ;
        } else {
            sql = " INSERT INTO    ALB_ESTOQUE_FO_KARDEX "
                    + "                (SELECT 	PI.COD_EMPRESA, "
                    + "				PI.NUM_PEDIDO, "
                    + "				PI.COD_ITEM, "
                    + "				PG.COD_GRADE_1, "
                    + "				PG.COD_GRADE_2, "
                    + "				PG.COD_GRADE_3, "
                    + "				PG.COD_GRADE_4, "
                    + "				PG.COD_GRADE_5, "
                    + "				? AS TIP_MOVTO, "
                    + "				SYSDATE AS DATA, "
                    + "				E.QTD, "
                    + "				SUM (PI.QTD_PECAS_SOLIC) AS QTD_SOLIC, "
                    + "                         ?  AS USUARIO "
                    + "                FROM 	PED_ITENS PI, "
                    + "				PED_ITENS_GRADE PG, "
                    + "                         ALB_ESTOQUE_FO_FISICO E "
                    + " 	       WHERE 	PI.COD_EMPRESA = PG.COD_EMPRESA "
                    + " 	       AND 	PI.NUM_PEDIDO = PG.NUM_PEDIDO "
                    + " 	       AND 	PI.NUM_SEQUENCIA = PG.NUM_SEQUENCIA "
                    + " 	       AND      PI.COD_EMPRESA = E.COD_EMPRESA "
                    + " 	       AND 	PI.COD_ITEM = E.COD_ITEM "
                    + " 	       AND      (PG.COD_GRADE_1 = E.COD_GRADE_1 OR E.COD_GRADE_1 IS NULL ) "
                    + " 	       AND      (PG.COD_GRADE_2 = E.COD_GRADE_2 OR E.COD_GRADE_2 IS NULL ) "
                    + " 	       AND      (PG.COD_GRADE_3 = E.COD_GRADE_3 OR E.COD_GRADE_3 IS NULL ) "
                    + " 	       AND      (PG.COD_GRADE_4 = E.COD_GRADE_4 OR E.COD_GRADE_4 IS NULL ) "
                    + " 	       AND      (PG.COD_GRADE_5 = E.COD_GRADE_5 OR E.COD_GRADE_5 IS NULL ) "
                    + " 	       AND 	PI.QTD_PECAS_SOLIC - PI.QTD_PECAS_CANCEL > 0 "
                    + " 	       AND 	PI.COD_ITEM LIKE 'FO%' "
                    + " 	       AND 	PI.NUM_PEDIDO = ? "
                    + "                AND      PI.COD_EMPRESA = ? "
                    + "                GROUP BY PI.COD_EMPRESA, "
                    + "                         PI.NUM_PEDIDO, "
                    + "                         PI.COD_ITEM, "
                    + "                         PG.COD_GRADE_1, "
                    + "                         PG.COD_GRADE_2, "
                    + "                         PG.COD_GRADE_3, "
                    + "                         PG.COD_GRADE_4, "
                    + "                         PG.COD_GRADE_5, "
                    + "                         ?, "
                    + "                         SYSDATE, "
                    + "                         E.QTD, "
                    + "                         ? )" ;
        }

        PreparedStatement pstmt = con.prepareStatement(sql);
        pstmt.setString(1, tip_movto.toUpperCase());
        pstmt.setString(2, usuario);
        pstmt.setInt(3, num_pedido);
        pstmt.setString(4, codEmpresa);
        pstmt.setString(5, tip_movto.toUpperCase());
        pstmt.setString(6, usuario);
        ResultSet rs = pstmt.executeQuery();
        if (rs.next()) {
            toReturn = true;
        }
        return toReturn;
    }

    public boolean KardexFO(String kardexTipo, String tip_movto, int num_pedido, String codEmpresa, Connection con) throws ClassNotFoundException, FileNotFoundException, IOException, SQLException {
        List<String> lista = new LinkedList<String>();
        boolean toReturn = false;
        String sql = "";

        if (tip_movto.equals("E")) {
            if (kardexTipo.equals("FISICO")) {
                sql = "	SELECT 	    'UPDATE ALB_ESTOQUE_FO_FISICO SET QTD = QTD + '||SUM(QTD_PECAS_SOLIC - QTD_PECAS_CANCEL)||' '|| "
                        + "                 'WHERE COD_EMPRESA = '''||COD_EMPRESA||''' '|| "
                        + "       	    'AND COD_ITEM = '''||RPAD(COD_ITEM, 15)||''' '|| "
                        + "       	    'AND COD_GRADE_1 = '''||RPAD(COD_GRADE_1, 15)||''' '|| "
                        + "       	    'AND (COD_GRADE_2 = '''||RPAD(COD_GRADE_2, 15)||''' OR COD_GRADE_2 IS NULL) '|| "
                        + "       	    'AND (COD_GRADE_3 = '''||RPAD(COD_GRADE_3, 15)||''' OR COD_GRADE_3 IS NULL) '|| "
                        + "       	    'AND (COD_GRADE_4 = '''||RPAD(COD_GRADE_4, 15)||''' OR COD_GRADE_4 IS NULL) '|| "
                        + "       	    'AND (COD_GRADE_5 = '''||RPAD(COD_GRADE_5, 15)||''' OR COD_GRADE_5 IS NULL) '  AS COMANDO "
                        + "	FROM 	     PED_ITENS_GRADE "
                        + "	WHERE 	     NUM_PEDIDO = ? "
                        + "     AND          COD_EMPRESA = ? "
                        + "     GROUP BY     COD_EMPRESA, COD_ITEM, COD_GRADE_1, COD_GRADE_2, COD_GRADE_3, COD_GRADE_4, COD_GRADE_5";

            } else if (kardexTipo.equals("VIRTUAL")) {

                sql = "	SELECT 	    'UPDATE ALB_ESTOQUE_FO SET SALDO = SALDO + '||SUM(QTD_PECAS_SOLIC - QTD_PECAS_CANCEL)||' '|| "
                        + "                 'WHERE COD_ITEM = '''||RPAD (COD_ITEM, 15)||''' '|| "
                        + "       	    'AND COD_GRADE_1 = '''||RPAD (COD_GRADE_1, 15)||''' '|| "
                        + "       	    'AND (COD_GRADE_2 = '''||RPAD (COD_GRADE_2, 15)||''' OR COD_GRADE_2 IS NULL  ) '|| "
                        + "       	    'AND (COD_GRADE_3 = '''||RPAD (COD_GRADE_3, 15)||''' OR COD_GRADE_3 IS NULL) '|| "
                        + "       	    'AND (COD_GRADE_4 = '''||RPAD (COD_GRADE_4, 15)||''' OR COD_GRADE_4 IS NULL) '|| "
                        + "       	    'AND (COD_GRADE_5 = '''||RPAD (COD_GRADE_5, 15)||''' OR COD_GRADE_5 IS NULL) '|| "
                        + "       	    'AND COD_EMPRESA = '''||COD_EMPRESA||''' '  AS COMANDO "
                        + "	FROM 	     PED_ITENS_GRADE "
                        + "	WHERE 	     NUM_PEDIDO = ? "
                        + "     AND          COD_EMPRESA = ? "
                        + "     GROUP BY     COD_EMPRESA, COD_ITEM, COD_GRADE_1, COD_GRADE_2, COD_GRADE_3, COD_GRADE_4, COD_GRADE_5";
            }

        } else if (tip_movto.equals("S")) {

            if (kardexTipo.equals("FISICO")) {
                sql = "	SELECT 	    'UPDATE ALB_ESTOQUE_FO_FISICO SET QTD = QTD - '||SUM(QTD_PECAS_SOLIC - QTD_PECAS_CANCEL)||' '|| "
                        + "                 'WHERE COD_EMPRESA = '''||COD_EMPRESA||''' '|| "
                        + "       	    'AND COD_ITEM = '''||RPAD(COD_ITEM, 15)||''' '|| "
                        + "       	    'AND COD_GRADE_1 = '''||RPAD(COD_GRADE_1, 15)||''' '|| "
                        + "       	    'AND (COD_GRADE_2 = '''||RPAD(COD_GRADE_2, 15)||''' OR COD_GRADE_2 IS NULL) '|| "
                        + "       	    'AND (COD_GRADE_3 = '''||RPAD(COD_GRADE_3, 15)||''' OR COD_GRADE_3 IS NULL) '|| "
                        + "       	    'AND (COD_GRADE_4 = '''||RPAD(COD_GRADE_4, 15)||''' OR COD_GRADE_4 IS NULL) '|| "
                        + "       	    'AND (COD_GRADE_5 = '''||RPAD(COD_GRADE_5, 15)||''' OR COD_GRADE_5 IS NULL) '  AS COMANDO "
                        + "	FROM 	     PED_ITENS_GRADE "
                        + "	WHERE 	     NUM_PEDIDO = ? "
                        + "     AND          COD_EMPRESA = ? "
                        + "     GROUP BY     COD_EMPRESA, COD_ITEM, COD_GRADE_1, COD_GRADE_2, COD_GRADE_3, COD_GRADE_4, COD_GRADE_5";

            }
        }
        PreparedStatement pstmt =  con.prepareStatement(sql);
        pstmt.setInt(1, num_pedido);
        pstmt.setString(2, codEmpresa);
        ResultSet rs = pstmt.executeQuery();
        while (rs.next()) { lista.add(rs.getString("comando")); }
        for (int i = 0; i < lista.size(); i++) {
            String sql1 = lista.get(i).toString();
            PreparedStatement stmt =  con.prepareStatement(sql1);
            stmt.execute();
            toReturn = true;
        }
        return toReturn;
    }

    public boolean CancelarKardexFV(String tip_movto, int num_pedido, String codEmpresa, Connection con) throws ClassNotFoundException, FileNotFoundException, IOException, SQLException {
        List<String> lista = new LinkedList<String>();
        boolean toReturn = false;

        String sql = "	SELECT 	    'UPDATE ALB_ESTOQUE_FO SET SALDO = SALDO - '||QTD_MOVTO||' '|| "
                + "                 'WHERE COD_ITEM = '''||RPAD (COD_ITEM, 15)||''' '|| "
                + "       	    'AND COD_GRADE_1 = '''||RPAD (COD_GRADE_1, 15)||''' '|| "
                + "       	    'AND (COD_GRADE_2 = '''||RPAD (COD_GRADE_2, 15)||''' OR COD_GRADE_2 IS NULL  ) '|| "
                + "       	    'AND (COD_GRADE_3 = '''||RPAD (COD_GRADE_3, 15)||''' OR COD_GRADE_3 IS NULL) '|| "
                + "       	    'AND (COD_GRADE_4 = '''||RPAD (COD_GRADE_4, 15)||''' OR COD_GRADE_4 IS NULL) '|| "
                + "       	    'AND (COD_GRADE_5 = '''||RPAD (COD_GRADE_5, 15)||''' OR COD_GRADE_5 IS NULL) '|| "
                + "       	    'AND COD_EMPRESA = '''||COD_EMPRESA||''' '  AS COMANDO "
                + "	FROM 	     ALB_ESTOQUE_FO_KARDEX_FV "
                + "	WHERE 	     NUM_PEDIDO = ? "
                + "     AND          TIP_MOVTO =  ? "
                + "     AND          COD_EMPRESA = ? ";

        PreparedStatement pstmt = con.prepareStatement(sql);
        pstmt.setInt(1, num_pedido);
        pstmt.setString(2, tip_movto);
        pstmt.setString(3, codEmpresa);
        ResultSet rs = pstmt.executeQuery();
        while (rs.next()) { lista.add(rs.getString("comando")); }
        for (int i = 0; i < lista.size(); i++) {
            String sql1 = lista.get(i).toString();
            PreparedStatement stmt = con.prepareStatement(sql1);
            stmt.execute();
            toReturn = true;
        }
    return toReturn;
    }


   public int verificaPedidoNoKardex(int num_pedido, String tip_movto, String codEmpresa) throws ClassNotFoundException, FileNotFoundException, IOException, SQLException {
        int toReturn = 0;
            String sql = " SELECT    COUNT(*) AS VALOR"
                    + " FROM      ALB_ESTOQUE_FO_KARDEX "
                    + " WHERE     NUM_PEDIDO = ? "
                    + " AND       TIP_MOVTO = ? "
                    + " and       cod_empresa = ? ";
            PreparedStatement pstmt = getOraclePreparedStatement(sql);
            pstmt.setInt(1, num_pedido);
            pstmt.setString(2, tip_movto);
            pstmt.setString(3, codEmpresa);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                toReturn = rs.getInt("VALOR");
            }
            pstmt.close();
            rs.close();

        return toReturn;
    }

     public boolean verificaKardexFV( String tip_movto, int num_pedido, String codEmpresa, Connection con) throws ClassNotFoundException, FileNotFoundException, IOException, SQLException {
        boolean toReturn = false;

        String sql = " SELECT    COD_EMPRESA, "
                + "           NUM_PEDIDO, "
                + "           COD_ITEM, "
                + "           COD_GRADE_1, "
                + "           COD_GRADE_2, "
                + "           COD_GRADE_3, "
                + "           COD_GRADE_4, "
                + "           COD_GRADE_5, "
                + "           TIP_MOVTO, "
                + "           DAT_MOVTO, "
                + "           QTD_ANT, "
                + "           QTD_MOVTO, "
                + "           USUARIO "
                + " FROM      ALB_ESTOQUE_FO_KARDEX_FV "
                + " WHERE     NUM_PEDIDO = ? "
                + " AND       TIP_MOVTO = ? "
                + " and       cod_empresa = ? " ;
        PreparedStatement pstmt = con.prepareStatement(sql);
        pstmt.setInt(1, num_pedido);
        pstmt.setString(2, tip_movto);
        pstmt.setString(3, codEmpresa);
        ResultSet rs = pstmt.executeQuery();
        if (rs.next()) {
            toReturn = true;
        }
        pstmt.close();
        rs.close();
        return toReturn;
    }
}
