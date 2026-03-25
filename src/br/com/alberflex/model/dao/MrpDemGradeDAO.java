package br.com.alberflex.model.dao;

import br.com.alberflex.dba.DataBase;
import br.com.alberflex.model.dto.AlbGrade;
import br.com.alberflex.model.dto.Empresa;
import br.com.alberflex.model.dto.Item;
import br.com.alberflex.model.dto.MrpDemGrade;
import br.com.alberflex.model.dto.Pedido;
import br.com.alberflex.model.dto.PedidoItem;
import java.io.IOException;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.LinkedList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * Classe de persistência, referente à classe ..model.dto.MrpDemGrade
 * @author Israel Murat Corrêa
 * @since 17/11/2020
 */
public class MrpDemGradeDAO {
    
    public List<MrpDemGrade> listarDemandasPorPedido(Pedido pedido) throws ClassNotFoundException, IOException, SQLException {
        List<MrpDemGrade> demandasMrp = new LinkedList<>();
        PreparedStatement pStmt = null;
        ResultSet rs = null;
        String sql = " SELECT COD_EMPRESA, NUM_DOCUM, COD_ITEM, COD_GRADE_1, COD_GRADE_2, "
                + "           COD_GRADE_3, COD_GRADE_4, COD_GRADE_5, PRZ_ENTREGA, QTD_SALDO, "
                + "           EMPRESA_NECESSIDADE, PEDIDO, SEQ_ITEM_PEDIDO "
                + "    FROM   LOGIX.MRP_DEM_GRADE "
                + "    WHERE  COD_EMPRESA = ? "
                + "    AND    NUM_DOCUM = RPAD(?, 10) ";
        try {
            pStmt = DataBase.getOraclePreparedStatement(sql);
            pStmt.setString(1, pedido.getCodEmpresa());
            pStmt.setString(2, pedido.getNumPedido());
            rs = pStmt.executeQuery();
            while (rs.next()) {
                MrpDemGrade demanda = new MrpDemGrade();
                Empresa empresa = new Empresa(rs.getString("COD_EMPRESA"));
                demanda.setNumDocum(rs.getString("NUM_DOCUM").trim());
                demanda.setItem(new Item(empresa, rs.getString("COD_ITEM").trim()));
                demanda.setGrade1(new AlbGrade(empresa, rs.getString("COD_GRADE_1").trim()));
                demanda.setGrade2(new AlbGrade(empresa, rs.getString("COD_GRADE_2").trim()));
                demanda.setGrade3(new AlbGrade(empresa, rs.getString("COD_GRADE_3").trim()));
                demanda.setGrade4(new AlbGrade(empresa, rs.getString("COD_GRADE_4").trim()));
                demanda.setGrade5(new AlbGrade(empresa, rs.getString("COD_GRADE_5").trim()));
                demanda.setPrzEntrega(rs.getDate("PRZ_ENTREGA"));
                demanda.setQtdSaldo(rs.getBigDecimal("QTD_SALDO"));
                demanda.setEmpresaNecessidade(new Empresa(rs.getString("EMPRESA_NECESSIDADE")));
                demanda.setItemPedido(
                        new PedidoItem(
                                empresa, 
                                new Pedido(empresa.getCodEmpresa(), rs.getString("PEDIDO")), 
                                rs.getInt("SEQ_ITEM_PEDIDO")
                        )
                );
                demandasMrp.add(demanda);
            }
        } catch (ClassNotFoundException | IOException | SQLException ex) {
            Logger.getLogger(MrpDemGradeDAO.class.getName()).log(Level.SEVERE, null, ex);
            throw ex;
        } finally {
            if (rs != null) rs.close();
            if (pStmt != null) pStmt.close();
        }
        return demandasMrp;        
    }
}