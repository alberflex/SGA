/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package br.com.alberflex.model.dao;

import API.sysVariaveis;
import br.com.alberflex.dba.DataBase;
import br.com.alberflex.model.dto.ItemFornec;
import br.com.alberflex.model.dto.ItemSup;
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
public class ItemFornecDAO extends ItemDAO {

    private boolean verificaRegistroExistente(Connection con, String codEmpresa, String codFornecedor, String codItem) {
        boolean toReturn = false;
        try {
            String sql = " SELECT * FROM ITEM_FORNEC  "
                    + " WHERE COD_EMPRESA = ? "
                    + " AND COD_FORNECEDOR = ? "
                    + " AND COD_ITEM = ? ";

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
            Logger.getLogger(ItemFornecDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
        return toReturn;
    }

    public boolean setItemFornecedor(Connection con, String codEmpresa, String codFornecedor, OrdemSup infoOrdem, PedidoSup infoPedido, ItemSup planejCompras) throws SQLException {
        boolean toReturn = false;
        int ctrl = 0;
        String sql;
        if (verificaRegistroExistente(con, codEmpresa, codFornecedor, infoOrdem.getCodItem()) == true) {
                sql = "UPDATE ITEM_FORNEC SET CND_PGTO = ?, "
                        + " COD_MOD_EMBAR = ?, "
                        + " COD_MOEDA = ? "
                        + " WHERE COD_EMPRESA = ? "
                        + " AND COD_FORNECEDOR = ? "
                        + " AND COD_ITEM = ? ";

                try {

                    PreparedStatement stmt = con.prepareStatement(sql);

                    stmt.setInt(1, infoPedido.getCondPgtoPedido());
                    stmt.setInt(2, infoPedido.getCodModEmbarque());
                    stmt.setInt(3, infoPedido.getCodMoeda());
                    stmt.setString(4, infoPedido.getCodEmpresa());
                    stmt.setString(5, infoPedido.getCodFornecedorPedido());
                    stmt.setString(6, infoOrdem.getCodItem());
                    toReturn = (stmt.executeUpdate() > 0);
                    stmt.close();
                } catch (SQLException ex) {
                    con.rollback();
                    Logger.getLogger(ItemFornecDAO.class.getName()).log(Level.SEVERE, null, ex);
                  }
        } else {
            sql = "INSERT INTO ITEM_FORNEC VALUES(?, ?, ?, ?, ?, sysdate, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

            try {

                PreparedStatement stmt = con.prepareStatement(sql);

                stmt.setString(1, infoPedido.getCodEmpresa());
                stmt.setString(2, infoOrdem.getCodItem());
                stmt.setString(3, infoPedido.getCodFornecedorPedido());
                stmt.setString(4, null);
                stmt.setString(5, "N");
                stmt.setString(6, null);
                stmt.setInt(7, infoPedido.getCondPgtoPedido());
                stmt.setInt(8, infoPedido.getCodModEmbarque());
                stmt.setInt(9, infoPedido.getCodMoeda());
                stmt.setString(10, "N");
                stmt.setString(11, infoOrdem.getCodUnidMedida());
                stmt.setBigDecimal(12, infoOrdem.getFatConverUnid());
                stmt.setInt(13, 0);
                stmt.setString(14, infoOrdem.getIesTipEntrega());
                stmt.setInt(15, 0);//qtd_periodo_seg
                stmt.setBigDecimal(16, planejCompras.getQtdLoteMinimo()); // qtd_lote_minino
                stmt.setBigDecimal(17, planejCompras.getQtdLoteMaximo()); // qtd_lote_maximo
                stmt.setBigDecimal(18, planejCompras.getQtdLoteMultiplo()); // qtd_lote_multiplo
                stmt.setString(19, null); // qtd_max_mes
                stmt.setString(20, null); // qtd_dias_entrega
                stmt.setString(21, " "); // tipo_preco
                stmt.setString(22, null); // data_inicio_contrato
                stmt.setString(23, null); // data_fim_contrato
                stmt.setString(24, "N"); // item_tem_inspecao
                stmt.setString(25, null); // ies_tipo_inspecao
                stmt.setInt(26, 0); // qtd_inspecao
                stmt.setInt(27, 4); // tipo_aprovacao
                stmt.setString(28, null); // texto_observacao 
                stmt.setString(29, "N"); // IES_REG_ESPEC_ICMS
                stmt.setInt(30, 0); // QTD_ENTR_SEM_INSP

                toReturn = (stmt.executeUpdate() > 0);
                stmt.close();
            } catch (SQLException ex) {
                con.rollback();
                Logger.getLogger(ItemFornecDAO.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
        if(toReturn){            
            ItemFornecCompDAO itemFornecComp = new ItemFornecCompDAO();
            if (itemFornecComp.setItemFornecedorComp(con, infoPedido, infoOrdem)) {
              toReturn = true;
            } else {
              toReturn = false;
              con.rollback();
            }
        }
   
        return toReturn;
    }

    public ItemFornec getItem(String cod_empresa, String cod_item, String cod_fornecedor) {

        ItemFornec itemFornec = new ItemFornec();

        try {

            String sql = "select * from item_fornec "
                    + "where cod_empresa = ? "
                    + "and cod_item = rpad(?,15) "
                    + "and cod_fornecedor = rpad(?,15) ";

            PreparedStatement pmst = DataBase.getOraclePreparedStatement(sql);
            pmst.setString(1,cod_empresa);
            pmst.setString(2,cod_item);
            pmst.setString(3,cod_fornecedor);
            
            ResultSet rs = pmst.executeQuery();
            
            if ( rs.next() ) {
                itemFornec = popular(itemFornec, rs);
            }
            rs.close();
            pmst.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return itemFornec;

    }
    
    private ItemFornec popular ( ItemFornec itemFornec, ResultSet rs ) throws SQLException {
        itemFornec.setCodItem(rs.getString("cod_item"));
        itemFornec.setCodEmpresa(rs.getString("cod_empresa"));
        itemFornec.setCodFornecedor(rs.getString("cod_fornecedor"));
        itemFornec.setCodModEmbarque(rs.getInt("cod_mod_embar"));
        itemFornec.setCodMoeda(rs.getInt("cod_moeda"));
        itemFornec.setConPgto(rs.getInt("cnd_pgto"));
        itemFornec.setQtdLoteMaximo(rs.getBigDecimal("qtd_lote_maximo"));
        itemFornec.setQtdLoteMinimo(rs.getBigDecimal("qtd_lote_minimo"));
        itemFornec.setQtdLoteMultiplo(rs.getBigDecimal("qtd_lote_multiplo"));
        return itemFornec;
    }
    
    public int validarItemFornec(String codEmpresa, String codItem, String codFornecedor) {
        int qtd_registros = 0;
        
        try {
            
            String sql = " SELECT Count(*) as qtd " 
                       + "   FROM item_fornec "
                       + "  WHERE cod_empresa = ? "
                       + "    AND cod_item = RPad(?, 15) "
                       + "    AND cod_fornecedor = RPad(?, 15) ";

            
            PreparedStatement stmt = DataBase.getOraclePreparedStatement(sql);
            stmt.setString(1, codEmpresa);
            stmt.setString(2, codItem);
            stmt.setString(3, codFornecedor);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                qtd_registros = rs.getInt("qtd");
            }
            rs.close();
            stmt.close();
            
        } catch (Exception ex) {
            ex.printStackTrace();
        }

        return qtd_registros;
    }
    
    public ItemFornec getLoteMinimo(String cod_empresa, String cod_item, String cod_fornecedor) {

        ItemFornec itemFornec = new ItemFornec();

        try {

            String sql = "select qtd_lote_minimo from item_fornec "
                    + "where cod_empresa = ? "
                    + "and cod_item = rpad(?,15) "
                    + "and cod_fornecedor = rpad(?,15) ";

            PreparedStatement pmst = DataBase.getOraclePreparedStatement(sql);
            pmst.setString(1,cod_empresa);
            pmst.setString(2,cod_item);
            pmst.setString(3,cod_fornecedor);
            
            ResultSet rs = pmst.executeQuery();
            
            if ( rs.next() ) {
                itemFornec = popular(itemFornec, rs);
            }
            rs.close();
            pmst.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return itemFornec;

    }
}
