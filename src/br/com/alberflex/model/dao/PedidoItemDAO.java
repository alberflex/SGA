package br.com.alberflex.model.dao;

import API.sysVariaveis;
import br.com.alberflex.dba.DataBase;
import br.com.alberflex.model.dto.AlbGrade;
import br.com.alberflex.model.dto.Empresa;
import br.com.alberflex.model.dto.ItemProduto;
import br.com.alberflex.model.dto.Pedido;
import br.com.alberflex.model.dto.PedidoItem;
import java.io.IOException;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Date;
import java.util.LinkedList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * Classe de persistência, referente à classe ...model.dto.PedidoItem
 * @author Israel Murat Corrêa
 * @since  11/11/2020
 */
public class PedidoItemDAO {
    
    public List<PedidoItem> listarPorPedido(Pedido Pedido) throws ClassNotFoundException, IOException, SQLException {
        List<PedidoItem> itensPedido = new LinkedList<>();
        PreparedStatement pStmt = null;
        ResultSet rs = null;
        String sql = " SELECT COD_EMPRESA, NUM_PEDIDO, NUM_SEQUENCIA, COD_ITEM, "
                + "           NVL(COD_GRADE_1, ' ') AS COD_GRADE_1, NVL(COD_GRADE_2, ' ') AS COD_GRADE_2, "
                + "           NVL(COD_GRADE_3, ' ') AS COD_GRADE_3, NVL(COD_GRADE_4, ' ') AS COD_GRADE_4, "
                + "           NVL(COD_GRADE_5, ' ') AS COD_GRADE_5, QTD_PECAS_SOLIC, "
                + "           QTD_PECAS_ATEND, QTD_PECAS_CANCEL, PRE_UNIT, PRZ_ENTREGA "
                + "    FROM   ( " + getUnion() + " ) "
                + "    WHERE  COD_EMPRESA = ? "
                + "    AND    NUM_PEDIDO = ? "
                + "    ORDER BY NUM_SEQUENCIA ";
        
        try {
            pStmt = DataBase.getOraclePreparedStatement(sql);
            pStmt.setString(1, Pedido.getCodEmpresa());
            pStmt.setString(2, Pedido.getNumPedido());
            rs = pStmt.executeQuery();
            while (rs.next()) {
                itensPedido.add(popular(rs));
            }
        } catch (ClassNotFoundException | IOException | SQLException ex) {
            Logger.getLogger(OrcamentoItemDAO.class.getName()).log(Level.SEVERE, null, ex);
            throw ex;
        } finally {
            if (pStmt != null) pStmt.close();
            if (rs != null) rs.close();
        }
        return itensPedido;
    } 
    
    public List<PedidoItem> listarPorPeriodo(Date dataInicial, Date dataFinal, boolean naoFaturados) throws ClassNotFoundException, IOException, SQLException {
        List<PedidoItem> itensPedido = new LinkedList<>();
        PreparedStatement pStmt = null;
        ResultSet rs = null;
        String sql = " SELECT COD_EMPRESA, NUM_PEDIDO, NUM_SEQUENCIA, COD_ITEM, "
                + "           NVL(COD_GRADE_1, ' ') AS COD_GRADE_1, NVL(COD_GRADE_2, ' ') AS COD_GRADE_2, "
                + "           NVL(COD_GRADE_3, ' ') AS COD_GRADE_3, NVL(COD_GRADE_4, ' ') AS COD_GRADE_4, "
                + "           NVL(COD_GRADE_5, ' ') AS COD_GRADE_5, QTD_PECAS_SOLIC, "
                + "           QTD_PECAS_ATEND, QTD_PECAS_CANCEL, PRE_UNIT, PRZ_ENTREGA "
                + "    FROM   ( " + getUnion() + " ) "
                + "    WHERE  COD_EMPRESA = ? "
                + "    AND    PRZ_ENTREGA BETWEEN ? AND ? ";
        if (naoFaturados) {
            sql += "   AND    (QTD_PECAS_SOLIC - QTD_PECAS_ATEND - QTD_PECAS_CANCEL) > 0 ";
        }
        sql += "       ORDER BY NUM_PEDIDO, NUM_SEQUENCIA ";
        
        try {
            pStmt = DataBase.getOraclePreparedStatement(sql);
            pStmt.setString(1, sysVariaveis.getCodEmpresa());
            pStmt.setDate(2, new java.sql.Date(dataInicial.getTime()));
            pStmt.setDate(3, new java.sql.Date(dataFinal.getTime()));
            rs = pStmt.executeQuery();
            while (rs.next()) {
                itensPedido.add(popular(rs));
            }
        } catch (ClassNotFoundException | IOException | SQLException ex) {
            Logger.getLogger(OrcamentoItemDAO.class.getName()).log(Level.SEVERE, null, ex);
            throw ex;
        } finally {
            if (pStmt != null) pStmt.close();
            if (rs != null) rs.close();
        }
        return itensPedido;
    } 
    
    private String getUnion() {
        String sql = " SELECT PI.COD_EMPRESA, PI.NUM_PEDIDO, PI.NUM_SEQUENCIA, PI.COD_ITEM, "
                + "           NVL(PIG.COD_GRADE_1, ' ') AS COD_GRADE_1, NVL(PIG.COD_GRADE_2, ' ') AS COD_GRADE_2, "
                + "           NVL(PIG.COD_GRADE_3, ' ') AS COD_GRADE_3, NVL(PIG.COD_GRADE_4, ' ') AS COD_GRADE_4, "
                + "           NVL(PIG.COD_GRADE_5, ' ') AS COD_GRADE_5, PI.QTD_PECAS_SOLIC, "
                + "           PI.QTD_PECAS_ATEND, PI.QTD_PECAS_CANCEL, PI.PRE_UNIT, PI.PRZ_ENTREGA "
                + "    FROM   LOGIX.PEDIDOS P, LOGIX.PED_ITENS PI, LOGIX.PED_ITENS_GRADE PIG "
                + "    WHERE  P.COD_EMPRESA = PI.COD_EMPRESA "
                + "    AND    P.NUM_PEDIDO = PI.NUM_PEDIDO "
                + "    AND    PI.COD_EMPRESA = PIG.COD_EMPRESA(+) "
                + "    AND    PI.NUM_PEDIDO = PIG.NUM_PEDIDO(+) "
                + "    AND    PI.NUM_SEQUENCIA = PIG.NUM_SEQUENCIA(+) "
                + "    UNION ALL "
                + "    SELECT PI.COD_EMPRESA, PI.NUM_PEDIDO, PI.NUM_SEQUENCIA, PI.COD_ITEM, "
                + "           NVL(PIG.COD_GRADE_1, ' ') AS COD_GRADE_1, NVL(PIG.COD_GRADE_2, ' ') AS COD_GRADE_2, "
                + "           NVL(PIG.COD_GRADE_3, ' ') AS COD_GRADE_3, NVL(PIG.COD_GRADE_4, ' ') AS COD_GRADE_4, "
                + "           NVL(PIG.COD_GRADE_5, ' ') AS COD_GRADE_5, PI.QTD_PECAS_SOLIC, "
                + "           0, 0, PI.PRE_UNIT, PI.PRZ_ENTREGA "
                + "    FROM   LOGIX.PEDIDO_DIG_MEST P, LOGIX.PEDIDO_DIG_ITEM PI, LOGIX.PED_DIG_ITENS_GRAD PIG "
                + "    WHERE  P.COD_EMPRESA = PI.COD_EMPRESA "
                + "    AND    P.NUM_PEDIDO = PI.NUM_PEDIDO "
                + "    AND    PI.COD_EMPRESA = PIG.COD_EMPRESA(+) "
                + "    AND    PI.NUM_PEDIDO = PIG.NUM_PEDIDO(+) "
                + "    AND    PI.NUM_SEQUENCIA = PIG.NUM_SEQUENCIA(+) ";
        return sql;
    }
    
    private PedidoItem popular(ResultSet rs) throws SQLException {
        PedidoItem itemPed = new PedidoItem();
        Empresa empresa = new Empresa(rs.getString("COD_EMPRESA"));
        itemPed.setEmpresa(empresa);
        itemPed.setPedido(new Pedido(empresa.getCodEmpresa(), rs.getString("NUM_PEDIDO")));
        itemPed.setNumSequencia(rs.getInt("NUM_SEQUENCIA"));
        itemPed.setItemProduto(
                new ItemProduto(empresa, rs.getString("COD_ITEM").trim(), 
                new AlbGrade(empresa, rs.getString("COD_GRADE_1").trim()), 
                new AlbGrade(empresa, rs.getString("COD_GRADE_2").trim()), 
                new AlbGrade(empresa, rs.getString("COD_GRADE_3").trim()), 
                new AlbGrade(empresa, rs.getString("COD_GRADE_4").trim()), 
                new AlbGrade(empresa, rs.getString("COD_GRADE_5").trim()))
        );
        itemPed.setQtdPecasSolic(rs.getBigDecimal("QTD_PECAS_SOLIC"));
        itemPed.setQtdPecasAtend(rs.getBigDecimal("QTD_PECAS_ATEND"));
        itemPed.setQtdPecasCancel(rs.getBigDecimal("QTD_PECAS_CANCEL"));
        itemPed.setPreUnit(rs.getBigDecimal("PRE_UNIT"));
        itemPed.setPrzEntrega(rs.getDate("PRZ_ENTREGA"));
        return itemPed;
    }
    
}