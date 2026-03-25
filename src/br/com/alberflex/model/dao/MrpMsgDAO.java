/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package br.com.alberflex.model.dao;

import br.com.alberflex.dba.DataBase;
import br.com.alberflex.model.dto.MrpMsg;
import java.io.IOException;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.LinkedList;
import java.util.List;

/**
 *
 * @author tsutilo
 */
public class MrpMsgDAO extends DataBase {

    private static final long serialVersionUID = 1L;

    /**
     * Construtor padrão
     *
     * @author tsutilo
     * @version 1.0
     */

   public MrpMsgDAO(){

   }

    public List<MrpMsg> getMenssagemDeErro(String numPedidoInicial,
                                           String numPedidoFinal,
                                           Date dataInicial,
                                           Date dataFinal,
                                           int tipo,
                                           String codEmpresa) throws ClassNotFoundException, IOException, SQLException{
        List<MrpMsg> toReturn = new LinkedList<MrpMsg>();
        String sql = "";
        sql =  " SELECT  * "
            +  " FROM   MRP_MSG "
            +  " WHERE  COD_EMPRESA = ?";
        PreparedStatement ps;
        ResultSet rs;
        switch(tipo){
            case 0:
                sql += "AND   NUM_DOCUM BETWEEN ? AND ? ";
                sql += ordena(tipo);
                ps = getOraclePreparedStatement(sql);
                ps.setString(1, codEmpresa);
                ps.setString(2, numPedidoInicial);
                ps.setString(3, numPedidoFinal);
                rs = ps.executeQuery();
                while(rs.next()){
                    MrpMsg dto = new MrpMsg();
                    populateMrpMsg(dto, rs);
                    toReturn.add(dto);
                }
                ps.close();
                rs.close();
            break;
            case 1:
                sql += "AND   DAT_ERRO BETWEEN ? AND ? ";
                sql += ordena(tipo);
                ps = getOraclePreparedStatement(sql);
                ps.setString(1, codEmpresa);
                ps.setDate(2, dataInicial);
                ps.setDate(3, dataFinal);
                rs = ps.executeQuery();
                while(rs.next()){
                    MrpMsg dto = new MrpMsg();
                    populateMrpMsg(dto, rs);
                    toReturn.add(dto);
                }
                ps.close();
                rs.close();
            break;
        }
        
        return toReturn;
    }


    
    private void populateMrpMsg(MrpMsg dto, ResultSet rs) throws SQLException {
        dto.setNum_docum(rs.getString("num_docum"));
        dto.setCod_item(rs.getString("cod_item"));
        dto.setQtd_item(rs.getInt("qtd_item"));
        dto.setMsg_erro(rs.getString("msg_erro"));
    }

    private String ordena(int ordenar){
        String toReturn = "";
        switch(ordenar){
            case 0:
                toReturn = "ORDER BY NUM_PEDIDO ";
            break;
            case 1:
                toReturn = "ORDER BY DAT_ERRO ";
            break;
        }

        return toReturn;
    }
}
