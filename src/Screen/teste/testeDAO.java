/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Screen.teste;

import static br.com.alberflex.dba.DataBase.getOraclePreparedStatement;
import br.com.alberflex.model.dao.ItemDAO;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import java.util.LinkedList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author ppereira
 */
public class testeDAO {
    
    
    public List<testeDTO> SQLBusca (int num_pedido) {
    List<testeDTO> toReturn = new LinkedList<testeDTO>();

    
        String sql ="SELECT \n" +
        "pi.num_pedido,\n" +
        "pi.num_sequencia,\n" +
        "pi.cod_item,\n" +
        "Decode(pig.cod_grade_1, null, ' ', pig.cod_grade_1)AS cod_grade_1,\n" +
        "Decode(pig.cod_grade_2, null, ' ', pig.cod_grade_2)AS cod_grade_2,\n" +
        "Decode(pig.cod_grade_3, null, ' ', pig.cod_grade_3)AS cod_grade_3,\n" +
        "Decode(pig.cod_grade_4, null, ' ', pig.cod_grade_4)AS cod_grade_4,\n" +
        "Decode(pig.cod_grade_5, null, ' ', pig.cod_grade_5)AS cod_grade_5,\n" +
        "pi.qtd_pecas_solic \n" +
        "FROM logix.ped_itens_grade pig, logix.ped_itens pi \n" +
        "WHERE pi.cod_empresa = pig.cod_empresa(+) \n" +
        "AND pi.num_pedido = pig.num_pedido(+) \n" +
        "AND pi.num_sequencia = pig.num_sequencia(+) \n" +
        "AND pi.num_pedido = ?  \n" +
        "ORDER BY pi.num_pedido, pi.num_sequencia ";
//        System.out.println("=================1====================");
//        System.out.println(sql);
//        System.out.println(num_pedido);
//        System.out.println("=================1====================");
    try {
            PreparedStatement stmt = getOraclePreparedStatement(sql);
            stmt.setInt(1, num_pedido);

            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                testeDTO dto = new testeDTO();
                dto.setNum_pedido(rs.getInt("num_pedido"));
                dto.setNum_sequencia(rs.getInt("num_sequencia"));
                dto.setCod_item(rs.getString("cod_item"));
                dto.setCod_grade_1(rs.getString("cod_grade_1")+"");
                dto.setCod_grade_2(rs.getString("cod_grade_2")+"");
                dto.setCod_grade_3(rs.getString("cod_grade_3")+"");
                dto.setCod_grade_4(rs.getString("cod_grade_4")+"");
                dto.setCod_grade_5(rs.getString("cod_grade_5")+"");
                dto.setQtd_pecas_solic(rs.getInt("qtd_pecas_solic"));
                toReturn.add(dto);
            }
            rs.close();
            stmt.close();
        } catch (Exception e) { System.out.println("ERRO11111 "+e);}
        return toReturn;
    }
    
    public List<testeDTO1> SQLBusca2 (String cod_item, String cod_grade_1, String cod_grade_2, String cod_grade_3, String cod_grade_4, String cod_grade_5) {
    List<testeDTO1> toReturn = new LinkedList<testeDTO1>();

        String sql ="SELECT \n" +
        "I.COD_EMPRESA, \n" +
        "COD_ITEM_PAI, \n" +
        "COD_ITEM_COMPON, \n" +
        "QTD_NECESSARIA,\n" +
        "I.DEN_ITEM,\n" +
        "LEVEL \n" +
        "FROM    \n" +
        "ESTRUT_GRADE ES1, \n" +
        "ITEM I \n" +
        "CONNECT BY PRIOR ES1.COD_ITEM_COMPON = ES1.COD_ITEM_PAI \n" +
        "AND ES1.COD_EMPRESA = '01' \n" +
        "AND ES1.COD_EMPRESA = I.COD_EMPRESA \n" +
        "AND ES1.COD_ITEM_COMPON = I.COD_ITEM \n" +
        "AND I.IES_SITUACAO = 'A' \n" +
        "AND LEVEL IN (1,2,3) \n" +
        " AND ((ES1.DAT_VALIDADE_INI IS NULL AND ES1.DAT_VALIDADE_FIM IS NULL)OR (ES1.DAT_VALIDADE_INI IS NULL AND ES1.DAT_VALIDADE_FIM >= SYSDATE) OR (ES1.DAT_VALIDADE_FIM IS NULL AND ES1.DAT_VALIDADE_INI <= SYSDATE)OR (SYSDATE BETWEEN ES1.DAT_VALIDADE_INI AND ES1.DAT_VALIDADE_FIM)) \n" +
        "START WITH ES1.COD_EMPRESA = '01' \n" +
        "AND ES1.COD_ITEM_PAI = RPAD( ? ,15,' ') \n"+
        "AND (ES1.COD_GRADE_1 = RPAD( ? ,15,' ') OR ES1.COD_GRADE_1 = ' ') \n" +
        "AND (ES1.COD_GRADE_2 = RPAD( ? ,15,' ') OR ES1.COD_GRADE_2 = ' ') \n" +
        "AND (ES1.COD_GRADE_3 = RPAD( ? ,15,' ') OR ES1.COD_GRADE_3 = ' ') \n" +
        "AND (ES1.COD_GRADE_4 = RPAD( ? ,15,' ') OR ES1.COD_GRADE_4 = ' ') \n" +
        "AND (ES1.COD_GRADE_5 = RPAD( ? ,15,' ') OR ES1.COD_GRADE_5 = ' ') \n" +
        "  AND ((ES1.DAT_VALIDADE_INI IS NULL AND ES1.DAT_VALIDADE_FIM IS NULL)OR (ES1.DAT_VALIDADE_INI IS NULL AND ES1.DAT_VALIDADE_FIM >= SYSDATE) OR (ES1.DAT_VALIDADE_FIM IS NULL AND ES1.DAT_VALIDADE_INI <= SYSDATE)OR (SYSDATE BETWEEN ES1.DAT_VALIDADE_INI AND ES1.DAT_VALIDADE_FIM))\n" +
        "AND ES1.COD_EMPRESA = I.COD_EMPRESA \n" +
        "AND ES1.COD_ITEM_COMPON = I.COD_ITEM \n" +
        "AND I.IES_SITUACAO = 'A' ";

        System.out.println("===================2==================");
        System.out.println(sql);
        System.out.println(cod_item);
        System.out.println(cod_grade_1);
        System.out.println(cod_grade_2);
        System.out.println(cod_grade_3);
        System.out.println(cod_grade_4);
        System.out.println(cod_grade_5);
        System.out.println("===================2==================");
        
    try {
            PreparedStatement stmt = getOraclePreparedStatement(sql);
                stmt.setString(1, cod_item);
                stmt.setString(2, cod_grade_1);
                stmt.setString(3, cod_grade_2);
                stmt.setString(4, cod_grade_3);
                stmt.setString(5, cod_grade_4);
                stmt.setString(6, cod_grade_5);

            ResultSet rs = stmt.executeQuery();               
            while (rs.next()) {
                testeDTO1 dto = new testeDTO1();
                dto.setCod_empresa(rs.getString("cod_empresa"));
                dto.setCod_item_pai(rs.getString("cod_item_pai"));
                dto.setCod_item_compon(rs.getString("cod_item_compon"));
                dto.setQtd_necessaria(rs.getString("qtd_necessaria"));
                dto.setDen_item(rs.getString("den_item"));
                dto.setLevel(rs.getInt("level"));
                toReturn.add(dto);
            }
            rs.close();
            stmt.close();
        } catch (Exception ex) {System.out.println(ex);}
        return toReturn;
    }
    
    
    public boolean teste(String cod_item) {
        boolean valor = false;
        try {
        String sql = " SELECT * FROM item WHERE cod_empresa = '01' AND cod_item = rpad(?,15) ";
        PreparedStatement stmt = getOraclePreparedStatement(sql);
        stmt.setString(1, cod_item);
        ResultSet rs = stmt.executeQuery();
        if (rs.next()) {      
            valor = true;
        }
        rs.close();
        stmt.close();
        } catch (IOException | ClassNotFoundException | SQLException e) {}
        return valor;
    }
    
}
