/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package br.com.alberflex.model.dao;

import br.com.alberflex.dba.DataBase;
import br.com.alberflex.model.dto.ControleOrdensProducao;
import java.io.IOException;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author tsutilo
 */
public class ControleOrdensProducaoDAO extends DataBase {
    
    private static final long serialVersionUID = 1L;
    private boolean ok = false;

    public ControleOrdensProducaoDAO() throws SQLException {
    }

       /**
    *	O método para verificar se foi digitado corretamento o numero do pedido.
    *	@author             Tiago Sutilo
    *	@since 23/04/2010
    *	@version 1
    *	@return      Retorna um valor boolean como true ou false.
    */
    public boolean verficar(String pedido){
        if(!("".equals(pedido) || "000000".equals(pedido))){
            ok = true;
        }
        return ok;
    }

           /**
    *	O método para verificar se foi digitado corretamento o numero do pedido.
    *	@author             Tiago Sutilo
    *	@since 23/04/2010
    *	@version 1
    *	@return      Retorna um valor boolean como true ou false.
    */
    public boolean verificar(String  pedido, String pedido1){
        if(!(("".equals(pedido) || "000000".equals(pedido)) || ("".equals(pedido1) || "000000".equals(pedido1)))){
            ok = true;
        }
        return  ok;
    }
    
           /**
    *	O metodo que vai recuperar uma lista das ordens ja processadas.
    *	@author             Tiago Sutilo
    *	@since 23/04/2010
    *	@version 1
    *   @param     pedido
    *   @param     pedido1
    *   @param     abas selecionada
    *	@return      Retorna um valor boolean como true ou false.
    */
    public List<ControleOrdensProducao> preencheOrdens(int pedido, int pedido1, int aba, String codEmpresa) throws ClassNotFoundException, IOException, SQLException{
        List<ControleOrdensProducao> ordens = new ArrayList<ControleOrdensProducao>();
        String sql = "";
        if(aba == 0){
            sql =  " SELECT    NUM_PEDIDO,"
                 + "           DAT_PROCES "
                 + " FROM      ALB_ORDEM_CONTROLE "
                 + " WHERE     NUM_PEDIDO BETWEEN ? AND ? "
                 + " and       cod_empresa = ? "
                 + " ORDER BY  NUM_PEDIDO ";
        } else{
            sql =  " SELECT    NUM_PEDIDO,"
                 + "           DAT_PROCES "
                 + " FROM      ALB_ORDEM_CONTROLE "
                 + " WHERE     NUM_PEDIDO BETWEEN ? AND ? "
                 + " and       cod_empresa = ? "
                 + " ORDER BY  NUM_PEDIDO ";
        }
        PreparedStatement stmt = getOraclePreparedStatement(sql);
        stmt.setInt(1, pedido);
        stmt.setInt(2, pedido1);
        stmt.setString(3, codEmpresa);
        ResultSet rs = stmt.executeQuery();
        ControleOrdensProducao dto ;
        while(rs.next()){
            dto = new ControleOrdensProducao();
            dto.setNum_pedido(rs.getInt("num_pedido"));
            dto.setDat_proces(rs.getDate("dat_proces"));
            ordens.add(dto);
        }
        rs.close();
        stmt.close();
        return ordens;
    }

    /**
    *	O metodo que vai deletar uma lista das ordens ja processadas.
    *	@author             Tiago Sutilo
    *	@since 23/04/2010
    *	@version 1
    *   @param     pedido
    *	@return    Retorna um valor boolean como true ou false.
    */
    public boolean deletaOrdem(int numPedido, String codEmpresa) throws ClassNotFoundException, IOException, SQLException{
        boolean toReturn = false;
        String sql =  " DELETE  ALB_ORDEM_CONTROLE "
                    + " WHERE   NUM_PEDIDO = ? "
                    + " and     cod_empresa = ? ";
        PreparedStatement stmt = getOraclePreparedStatement(sql);
        stmt.setInt(1, numPedido);
        stmt.setString(2, codEmpresa);
        ResultSet rs = stmt.executeQuery();
        if(rs.next()){toReturn = true;}
        stmt.close();
        return toReturn;
    }

      /**
    *	O metodo que vai inserir na lista uma ordens .
    *	@author             Tiago Sutilo
    *	@since 27/04/2010
    *	@version 1
    *   @param     pedido
    *	@return    Retorna um valor boolean como true ou false.
    */
    public boolean insereOrdem( int numPedido, String codEmpresa) throws ClassNotFoundException, IOException, SQLException{
        boolean toReturn = false;
        String sql =  " INSERT INTO  ALB_ORDEM_CONTROLE(COD_EMPRESA, NUM_PEDIDO, DAT_PROCES) "
                    + " VALUES (?, ? , SYSDATE)  ";
        PreparedStatement stmt = getOraclePreparedStatement(sql);
        stmt.setString(1, codEmpresa);
        stmt.setInt(2, numPedido);
        ResultSet rs = stmt.executeQuery();
        while(rs.next()){
            toReturn = true;
        }
        rs.close();
        stmt.close();
        return toReturn;
    }
}
