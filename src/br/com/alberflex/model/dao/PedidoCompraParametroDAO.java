/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package br.com.alberflex.model.dao;

import API.sysVariaveis;
import br.com.alberflex.dba.DataBase;
import br.com.alberflex.model.dto.PedidoCompraParametro;
import com.crystaldecisions.thirdparty.com.ooc.OCI.ConnectCB;
import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;
import util.FormatarNumero;

/**
 *
 * @author azullo
 */
public class PedidoCompraParametroDAO {

    FormatarNumero fmt = new FormatarNumero();

    private PedidoCompraParametro getUltimaVarValor(Connection con, String codEmpresa, int numPedido) {

        PedidoCompraParametro pedPar = new PedidoCompraParametro();
        String sql = " select * from sup_par_ped_compra "
                + " where empresa = ? "
                + " and pedido_compra = ? "
                + " and parametro_val in ( select max(parametro_val) from sup_par_ped_compra "
                + "                        where empresa = ? "
                + "                        and pedido_compra = ? "
                + "                        and PARAMETRO like ?  "
                + "                      ) "
                + "and PARAMETRO like ?";
        try {
            PreparedStatement pmst = DataBase.getOraclePreparedStatement(sql);
            pmst.setString(1, codEmpresa);
            pmst.setInt(2, numPedido);
            pmst.setString(3, codEmpresa);
            pmst.setInt(4, numPedido);
            pmst.setString(5, "val_ver_aprov_ped%");
            pmst.setString(6, "val_ver_aprov_ped%");

            ResultSet rs = pmst.executeQuery();

            if (rs.next()) {
                pedPar = popular(pedPar, rs);
            }
            rs.close();
            pmst.close();
        } catch (Exception e) {
            e.printStackTrace();
        }

        return pedPar;
    }

    private PedidoCompraParametro popular(PedidoCompraParametro pedCompraPar, ResultSet rs) throws SQLException {
        pedCompraPar.setCodEmpresa(rs.getString("empresa"));
        pedCompraPar.setPedidoCompra(rs.getInt("pedido_compra"));
        pedCompraPar.setParametro(rs.getString("parametro"));
        pedCompraPar.setParametro(rs.getString("des_parametro"));
        pedCompraPar.setParametro(rs.getString("parametro_ind"));
        pedCompraPar.setParTexto(rs.getString("parametro_texto"));
        pedCompraPar.setParVal(rs.getInt("parametro_val"));
        pedCompraPar.setParNum(rs.getBigDecimal("parametro_num"));
        pedCompraPar.setParData(rs.getDate("parametro_dat"));

        return pedCompraPar;
    }

    public boolean setPedidoCompraParametro(Connection con, String codEmpresa, int numPedido, int numVersao, BigDecimal vlrTotal) throws SQLException {
        boolean toReturn = false;
        PedidoCompraParametro pedPar = (new PedidoCompraParametroDAO().getUltimaVarValor(con, codEmpresa, numPedido));
        BigDecimal vrAtual = pedPar.getParNum() == null ? BigDecimal.ZERO : pedPar.getParNum();
        if ( vlrTotal.compareTo(vrAtual) != 0) {
            String sql = " INSERT INTO SUP_PAR_PED_COMPRA (EMPRESA, "
                    + "                                 PEDIDO_COMPRA, "
                    + "                                 PARAMETRO, "
                    + "                                 DES_PARAMETRO, "
                    + "                                 PARAMETRO_IND, "
                    + "                                 PARAMETRO_TEXTO, "
                    + "                                 PARAMETRO_VAL, "
                    + "                                 PARAMETRO_NUM, "
                    + "                                 PARAMETRO_DAT) "
                    + " VALUES(?, ?, ?, 'Dif. valor total do pedido de compra na aprovação da versão', NULL, ?, ?, ?, TRUNC(SYSDATE))";

            try {
                PreparedStatement stmt = con.prepareStatement(sql);
                stmt.setString(1, codEmpresa);
                stmt.setInt(2, numPedido);
                stmt.setString(3, "val_ver_aprov_ped" + fmt.getValor(numVersao, "000"));
                stmt.setString(4, sysVariaveis.getUser());
                stmt.setInt(5, numVersao);
                stmt.setBigDecimal(6, vlrTotal.subtract(vrAtual));

                toReturn = (stmt.executeUpdate() > 0);
                stmt.close();
            } catch (SQLException ex) {
                toReturn = false;
                Logger.getLogger(PedidoCompraParametroDAO.class.getName()).log(Level.SEVERE, null, ex);
            }
        } else {
            toReturn = true;
        }
        
        return toReturn;
    }

    public PedidoCompraParametro getParAprov(String cod_empresa, String cod_item, String cod_fornecedor) {

        PedidoCompraParametro itemFornec = new PedidoCompraParametro();

        try {

            String sql = "select * from  "
                    + "where cod_empresa = ? "
                    + "and cod_item = rpad(?,15) "
                    + "and cod_fornecedor = rpad(?,15) ";

            PreparedStatement pmst = DataBase.getOraclePreparedStatement(sql);
            pmst.setString(1, cod_empresa);
            pmst.setString(2, cod_item);
            pmst.setString(3, cod_fornecedor);

            ResultSet rs = pmst.executeQuery();

            if (rs.next()) {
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
