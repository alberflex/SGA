package br.com.alberflex.model.dao;

import API.sysVariaveis;
import br.com.alberflex.dba.DataBase;
import br.com.alberflex.model.dto.Cliente;
import br.com.alberflex.model.dto.PedidoBatch;
import br.com.alberflex.model.dto.Representante;
import br.com.alberflex.model.enumeracao.TiposVenda;
import java.io.IOException;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.LinkedList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * Classe de persistência, referente à classe ...model.dto.PedidoBatch
 * @author Israel Murat Corrêa
 * @since 27/10/2020
 */
public class PedidoBatchDAO {
    
    public List<PedidoBatch> listarRevendasPorCliente(Cliente cliente) throws Exception {
        
        List<PedidoBatch> pedidos = new LinkedList<>();
        PreparedStatement pStmt = null;
        ResultSet rs = null;
        String sql = " SELECT COD_EMPRESA, NUM_PEDIDO, COD_CLIENTE, DAT_EMIS_REPRES, COD_NAT_OPER, "
                + "           IES_FINALIDADE, IES_FRETE, COD_CND_PGTO, IES_TIP_ENTREGA, IES_SIT_PEDIDO, DAT_DIGITACAO, "
                + "           NUM_LIST_PRECO, COD_REPRES, COD_REPRES_ADIC "
                + "    FROM   LOGIX.PEDIDO_DIG_MEST "
                + "    WHERE  COD_EMPRESA = ? "
                + "    AND    IES_FINALIDADE = ? "
                + "    AND    COD_CLIENTE = RPAD(?, 15) ";
                
        try {
            pStmt = DataBase.getOraclePreparedStatement(sql);
            pStmt.setString(1, sysVariaveis.getCodEmpresa());
            pStmt.setInt(2, TiposVenda.REVENDA.getFinalidade());
            pStmt.setString(3, cliente.getCodCliente());
            rs = pStmt.executeQuery();
            while (rs.next()) {
                PedidoBatch pedido = new PedidoBatch();
                pedido.setCodEmpresa(rs.getString("COD_EMPRESA"));
                pedido.setNumPedido(rs.getString("NUM_PEDIDO"));
                pedido.setCliente(new Cliente(rs.getString("COD_CLIENTE")));
                pedido.setDatEmisRepres(rs.getString("DAT_EMIS_REPRES"));
                pedido.setCodNatOper(rs.getString("COD_NAT_OPER"));
                pedido.setIesFinalidade(rs.getString("IES_FINALIDADE"));
                pedido.setIesFrete(rs.getString("IES_FRETE"));
                pedido.setCodCndPgto(rs.getString("COD_CND_PGTO"));
                pedido.setIesTipEntrega(rs.getString("IES_TIP_ENTREGA"));
                pedido.setIesSitPedido(rs.getString("IES_SIT_PEDIDO"));
                pedido.setDataDigitacao(rs.getDate("DAT_DIGITACAO"));
                pedido.setNumListPreco(rs.getInt("NUM_LIST_PRECO"));
                pedido.setRepresentante(new Representante(rs.getInt("COD_REPRES")));
                pedido.setRepresAdicional(new Representante(rs.getInt("COD_REPRES_ADIC")));
                pedidos.add(pedido);
            }
        } catch (ClassNotFoundException | IOException | SQLException ex) {
            Logger.getLogger(PedidoBatchDAO.class.getName()).log(Level.SEVERE, null, ex);
            throw new Exception("Erro ao buscar dados do pedido!");
        } finally {
            if (pStmt != null) pStmt.close();
            if (rs != null) rs.close();
        }
        
        return pedidos;
        
    }
    
}
