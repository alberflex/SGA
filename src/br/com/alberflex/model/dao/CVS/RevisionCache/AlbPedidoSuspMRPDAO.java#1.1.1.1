package br.com.alberflex.model.dao;

import static br.com.alberflex.dba.DataBase.getOraclePreparedStatement;
import br.com.alberflex.model.dto.AlbPedidoSuspMRP;
import java.io.IOException;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 *
 * @author ppereira
 */
public class AlbPedidoSuspMRPDAO {

    public AlbPedidoSuspMRP consulta(String codempresa, int pedido) {
        AlbPedidoSuspMRP toReturn = new AlbPedidoSuspMRP();
        String sql = " SELECT * FROM alb_pedido_susp_mrp WHERE COD_EMPRESA = ? AND num_pedido = ? ";
        try {
            PreparedStatement stmt = getOraclePreparedStatement(sql);
            stmt.setString(1, codempresa);
            stmt.setInt(2, pedido);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                toReturn.setCodEmpresa(rs.getString("COD_EMPRESA"));
                toReturn.setNumpedido(rs.getString("NUM_PEDIDO"));
            }
            rs.close();
            stmt.close();
        } catch (Exception e) {
        }
        return toReturn;
    }

    public String consultaTabelaPedidos(int pedido, String codempresa) {
        String toReturn = "";
        String sql = " SELECT count(*) FROM pedidos WHERE num_pedido = ? AND COD_EMPRESA = ? ";
        try {
            PreparedStatement stmt = getOraclePreparedStatement(sql);
            stmt.setInt(1, pedido);
            stmt.setString(2, codempresa);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                toReturn = rs.getString(1);
            }
            rs.close();
            stmt.close();
        } catch (Exception e) {
        }
        return toReturn;
    }

    public String consultaTabelaPedidosAlb_pedido_susp_mrp(int pedido, String codempresa) {
        String toReturn = "";
        String sql = " SELECT count(*) FROM alb_pedido_susp_mrp WHERE num_pedido = ? AND COD_EMPRESA = ? ";
        try {
            PreparedStatement stmt = getOraclePreparedStatement(sql);
            stmt.setInt(1, pedido);
            stmt.setString(2, codempresa);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                toReturn = rs.getString(1);
            }
            rs.close();
            stmt.close();
        } catch (Exception e) {
        }
        return toReturn;
    }

    public AlbPedidoSuspMRP consultaTabelaPedidosCliente(int pedido, String codempresa) {
        AlbPedidoSuspMRP toReturn = new AlbPedidoSuspMRP();
        String sql = "  SELECT nom_cliente FROM clientes WHERE cod_cliente = (SELECT cod_cliente FROM pedidos  WHERE num_pedido = ? AND COD_EMPRESA = ?) ";
        try {
            PreparedStatement stmt = getOraclePreparedStatement(sql);
            stmt.setInt(1, pedido);
            stmt.setString(2, codempresa);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                toReturn.setCidade(rs.getString(1));
            }
            rs.close();
            stmt.close();
        } catch (Exception e) {
        }
        return toReturn;
    }

    public void insertTabela(String codempresa, int pedido) throws SQLException, ClassNotFoundException, IOException {
        String sql = " INSERT INTO logix.alb_pedido_susp_mrp VALUES (?, ?) ";
        try {
            PreparedStatement stmt = getOraclePreparedStatement(sql);
            stmt.setString(1, codempresa);
            stmt.setInt(2, pedido);
            stmt.execute();
            stmt.close();
        } catch (SQLException e) {
        }
    }

    public void deleteTabela(String codempresa, int pedido) throws SQLException, ClassNotFoundException, IOException {
        String sql = " DELETE alb_pedido_susp_mrp WHERE COD_EMPRESA = ? AND NUM_PEDIDO = ? ";
        try {
            PreparedStatement stmt = getOraclePreparedStatement(sql);
            stmt.setString(1, codempresa);
            stmt.setInt(2, pedido);
            stmt.execute();
            stmt.close();
        } catch (SQLException e) {
        }
    }

    public String consultaCodRepreDoPedido(int pedido) {
        String toReturn = "";
        String sql = " SELECT cod_repres FROM pedidos WHERE num_pedido = ? AND cod_empresa = '01' ";
        try {
            PreparedStatement stmt = getOraclePreparedStatement(sql);
            stmt.setInt(1, pedido);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                toReturn = rs.getString(1);
            }
            rs.close();
            stmt.close();
        } catch (Exception e) {
        }
        return toReturn;
    }

    public void insertAlb_tipo_desp_repr(int pedido,String tipo) {
        String sql = " INSERT INTO alb_tipo_desp_repr VALUES ('01', ?, ?) ";
        deleteAlb_tipo_desp_repr(pedido);
        try {
            PreparedStatement stmt = getOraclePreparedStatement(sql);
            stmt.setInt(1, pedido);
            stmt.setString(2, tipo);
            stmt.execute();
            stmt.close();
        } catch (Exception e) {
        }
    }

    public void deleteAlb_tipo_desp_repr(int pedido) {
        String sql = " DELETE FROM alb_tipo_desp_repr WHERE num_pedido = ? AND cod_empresa = '01' ";
        try {
            PreparedStatement stmt = getOraclePreparedStatement(sql);
            stmt.setInt(1, pedido);
            stmt.execute();
            stmt.close();
        } catch (Exception e) {
        }
    }

}
