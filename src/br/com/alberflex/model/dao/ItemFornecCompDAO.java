/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package br.com.alberflex.model.dao;

import br.com.alberflex.model.dto.OrdemSup;
import br.com.alberflex.model.dto.PedidoSup;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author azullo
 */
public class ItemFornecCompDAO extends ItemFornecDAO {
    private boolean verificaRegistroExistente(Connection con, String codEmpresa, String codFornecedor, String codItem){
       boolean toReturn = false;
        
            String sql = " SELECT * FROM ITEM_FORNEC_COMP  "
                       + " WHERE COD_EMPRESA = ? "
                       + " AND COD_FORNECEDOR = ? "
                       + " AND cod_item = rpad(?,15) ";
            try{
            PreparedStatement stmt = con.prepareStatement(sql);
            stmt.setString(1, codEmpresa);
            stmt.setString(2, codFornecedor);
            stmt.setString(3, codItem);
            
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                toReturn = true;
            }

            rs.close();
            stmt.close();
                       
        } catch (SQLException ex) {
            Logger.getLogger(ItemFornecCompDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
        return toReturn; 
    }
    public boolean setItemFornecedorComp(Connection con, PedidoSup infoPedido, OrdemSup infoOrdem) throws SQLException{
        boolean toReturn = false;
        String sql;
        if(verificaRegistroExistente(con, infoPedido.getCodEmpresa(), infoPedido.getCodFornecedorPedido(), infoOrdem.getCodItem()) == true){
            sql = "UPDATE ITEM_FORNEC_COMP SET DAT_COMPRA_3 = sysdate, "
                                                  + " PRE_UNIT_COMPRA_3 = ?, "
                                                  + " CND_PGTO_3 = ?, "
                                                  + " COD_MOD_EMBAR_3 = ?, "
                                                  + " COD_MOEDA_COMPRA_3 = ? "
                    + " WHERE COD_EMPRESA = ? "
                    + " AND COD_FORNECEDOR = ? "
                    + " AND cod_item = rpad(?,15) ";
        try {
        PreparedStatement stmt = con.prepareStatement(sql);

            stmt.setBigDecimal(1, infoOrdem.getPreUnitOc());
            stmt.setInt(2, infoPedido.getCondPgtoPedido());
            stmt.setInt(3, infoPedido.getCodModEmbarque());
            stmt.setInt(4, infoPedido.getCodMoeda());
            stmt.setString(5, infoPedido.getCodEmpresa());
            stmt.setString(6, infoPedido.getCodFornecedorPedido());
            stmt.setString(7, infoOrdem.getCodItem());

            toReturn = (stmt.executeUpdate() > 0);
            stmt.close();
            
        } catch (SQLException ex) {
            con.rollback();
            Logger.getLogger(ItemFornecCompDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
        
        }else{
            sql = "INSERT INTO ITEM_FORNEC_COMP VALUES(?, ?, ?, ?, sysdate, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";   
        try{
                  
            PreparedStatement stmt = con.prepareStatement(sql);
            
            stmt.setString(1, infoPedido.getCodEmpresa());
            stmt.setString(2, infoOrdem.getCodItem());
            stmt.setString(3, infoPedido.getCodFornecedorPedido());
            stmt.setString(4, null); //cod_inc_ipi -1
            stmt.setBigDecimal(5, infoOrdem.getPreUnitOc());
            stmt.setInt(6, infoPedido.getCondPgtoPedido());
            stmt.setInt(7, infoPedido.getCodModEmbarque());
            stmt.setInt(8, infoPedido.getCodMoeda());
            stmt.setString(9, null); //data_compra2
            stmt.setString(10, null); //preco_unit2
            stmt.setString(11, null); //cod_pag2
            stmt.setString(12, null); //cod_mod_emb2
            stmt.setString(13, null); //cod_moeda_compra2
            stmt.setString(14, null); //data_compra3
            stmt.setString(15, null); //preco_unit3
            stmt.setString(16, null); //cod_pag3
            stmt.setString(17, null); //cod_mod_emb3
            stmt.setString(18, null); //cod_moeda_compra3
            
            toReturn = (stmt.executeUpdate() > 0);
            stmt.close();
            } catch (SQLException ex) {
                con.rollback();
            Logger.getLogger(ItemFornecCompDAO.class.getName()).log(Level.SEVERE, null, ex);
            }
       
        }
        return toReturn;
        
    }
    
}
