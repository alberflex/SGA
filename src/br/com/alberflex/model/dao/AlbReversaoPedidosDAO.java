/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package br.com.alberflex.model.dao;

import br.com.alberflex.dba.DataBase;
import br.com.alberflex.model.dto.AlbReversaoPedidos;
import br.com.alberflex.model.dto.Cliente;
import br.com.alberflex.model.dto.Usuario;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.LinkedList;
import java.util.List;

/**
 * @author icorrea
 * @since 13/01/2020
 * @version 1.0
 */
public class AlbReversaoPedidosDAO {
    
    public AlbReversaoPedidos getReversaoPedidos(AlbReversaoPedidos dtoReversPed) 
            throws IOException, ClassNotFoundException, FileNotFoundException, SQLException {
        
        AlbReversaoPedidos toReturn = null;
        String sql = " SELECT cod_empresa, num_pedido, tipo_reversao, oper_calculo, num_versao, versao_atual, "
                   + "        motivo, usu_solic, dat_solic, aprovado, usu_aprov, dat_aprov, log " 
                   + " FROM   alb_reversao_pedidos "
                   + " WHERE  cod_empresa = ? "
                   + " AND    num_pedido = ? "
                   + " AND    tipo_reversao = ? "
                   + " AND    oper_calculo = ? "
                   + " AND    versao_atual = ? ";
        
        PreparedStatement pstmt = DataBase.getOraclePreparedStatement(sql);
        int contParam = 1;
        pstmt.setString(contParam++, dtoReversPed.getCodEmpresa());
        pstmt.setInt(contParam++, Integer.parseInt(dtoReversPed.getNumPedido()));
        pstmt.setString(contParam++, dtoReversPed.getTipoReversao());
        pstmt.setString(contParam++, dtoReversPed.getOperCalculo());
        pstmt.setString(contParam++, dtoReversPed.getVersaoAtual());
        ResultSet rs = pstmt.executeQuery();
        if (rs.next()) {
            toReturn = new AlbReversaoPedidos();
            toReturn.setCodEmpresa(rs.getString("COD_EMPRESA"));
            toReturn.setNumPedido(String.valueOf(rs.getInt("NUM_PEDIDO")));
            toReturn.setTipoReversao(rs.getString("TIPO_REVERSAO"));
            toReturn.setOperCalculo(rs.getString("OPER_CALCULO"));
            toReturn.setNumVersao(rs.getInt("NUM_VERSAO"));
            toReturn.setVersaoAtual(rs.getString("VERSAO_ATUAL"));
            toReturn.setMotivo(rs.getString("MOTIVO"));
            toReturn.setUsuSolic(rs.getString("USU_SOLIC"));
            toReturn.setDatSolic(rs.getTimestamp("DAT_SOLIC"));
            toReturn.setAprovado(rs.getString("APROVADO"));
            toReturn.setUsuAprov(rs.getString("USU_APROV"));
            toReturn.setDatAprov(rs.getTimestamp("DAT_APROV"));
            toReturn.setLog(rs.getString("LOG"));
        }
        rs.close();
        pstmt.close();
        
        return toReturn;
        
    }
    
    public List<AlbReversaoPedidos> getReversaoPedidosAprovacao(AlbReversaoPedidos dtoReversPed) 
            throws IOException, ClassNotFoundException, FileNotFoundException, SQLException {
        
        List<AlbReversaoPedidos> toReturn = new LinkedList<>(); 
        String sql = " SELECT P.COD_EMPRESA, P.NUM_PEDIDO, C.COD_CLIENTE, C.NOM_CLIENTE, RP.TIPO_REVERSAO, RP.OPER_CALCULO, "
                   + "        RP.NUM_VERSAO, RP.VERSAO_ATUAL, RP.MOTIVO, RP.USU_SOLIC, U.NOM_FUNCIONARIO, "
                   + "        RP.DAT_SOLIC, RP.APROVADO, RP.USU_APROV, RP.DAT_APROV, RP.LOG " 
                   + " FROM   PEDIDOS P, CLIENTES C, USUARIOS U, ALB_REVERSAO_PEDIDOS RP "
                   + " WHERE  P.COD_EMPRESA = RP.COD_EMPRESA "
                   + " AND    P.NUM_PEDIDO = RP.NUM_PEDIDO "
                   + " AND    P.COD_CLIENTE = C.COD_CLIENTE "
                   + " AND    U.COD_USUARIO = RP.USU_SOLIC "
                   + " AND    P.COD_EMPRESA = ? " 
                   + " AND    RP.VERSAO_ATUAL = ? "
                   + " AND    RP.APROVADO IS NULL "
                   + " ORDER BY P.COD_EMPRESA, P.NUM_PEDIDO, RP.TIPO_REVERSAO, RP.OPER_CALCULO ";
        
        PreparedStatement pstmt = DataBase.getOraclePreparedStatement(sql);
        int contParam = 1;
        pstmt.setString(contParam++, dtoReversPed.getCodEmpresa());
        pstmt.setString(contParam++, dtoReversPed.getVersaoAtual());
        ResultSet rs = pstmt.executeQuery();
        while (rs.next()) {
            AlbReversaoPedidos a = new AlbReversaoPedidos();
            a.setCodEmpresa(rs.getString("COD_EMPRESA"));
            a.setNumPedido(String.valueOf(rs.getInt("NUM_PEDIDO")));
            a.setCliente(new Cliente(rs.getString("COD_CLIENTE"), rs.getString("NOM_CLIENTE")));
            a.setTipoReversao(rs.getString("TIPO_REVERSAO"));
            a.setOperCalculo(rs.getString("OPER_CALCULO"));
            a.setNumVersao(rs.getInt("NUM_VERSAO"));
            a.setVersaoAtual(rs.getString("VERSAO_ATUAL"));
            a.setMotivo(rs.getString("MOTIVO"));
            a.setUsuSolic(rs.getString("USU_SOLIC"));
            Usuario u = new Usuario();
            u.setNomeFuncionario(rs.getString("NOM_FUNCIONARIO"));
            a.setUsuario(u);
            a.setDatSolic(rs.getTimestamp("DAT_SOLIC"));
            a.setAprovado(rs.getString("APROVADO"));
            a.setUsuAprov(rs.getString("USU_APROV"));
            a.setDatAprov(rs.getTimestamp("DAT_APROV"));
            a.setLog(rs.getString("LOG"));
            toReturn.add(a);
        }
        rs.close();
        pstmt.close();
        
        return toReturn;
        
    }
    
    public boolean inserirReversaoPedidos(Connection con, AlbReversaoPedidos dtoReversPed) throws SQLException {
        String insert = " INSERT INTO ALB_REVERSAO_PEDIDOS "
                      + "        (COD_EMPRESA, NUM_PEDIDO, TIPO_REVERSAO, OPER_CALCULO, "
                      + "         NUM_VERSAO, VERSAO_ATUAL, MOTIVO, USU_SOLIC, DAT_SOLIC) "
                      + " VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?) ";
        PreparedStatement pstmt = con.prepareStatement(insert);
        int contParam = 1;
        pstmt.setString(contParam++, dtoReversPed.getCodEmpresa());
        pstmt.setInt(contParam++, Integer.parseInt(dtoReversPed.getNumPedido()));
        pstmt.setString(contParam++, dtoReversPed.getTipoReversao());
        pstmt.setString(contParam++, dtoReversPed.getOperCalculo());
        pstmt.setInt(contParam++, dtoReversPed.getNumVersao());
        pstmt.setString(contParam++, dtoReversPed.getVersaoAtual());
        pstmt.setString(contParam++, dtoReversPed.getMotivo());
        pstmt.setString(contParam++, dtoReversPed.getUsuSolic());
        pstmt.setTimestamp(contParam++, dtoReversPed.getDatSolic());
        boolean toReturn = (pstmt.executeUpdate() == 1);
        pstmt.close();
        return toReturn;
    }
    
    public boolean atualizarReversaoPedidos(Connection con, AlbReversaoPedidos revPedCamposChave, 
            AlbReversaoPedidos dtoReversPed) throws SQLException {
        String update = " UPDATE ALB_REVERSAO_PEDIDOS "
                      + " SET    TIPO_REVERSAO = ?, OPER_CALCULO = ?, MOTIVO = ?, "
                      + "        USU_SOLIC = ?, DAT_SOLIC = ? "
                      + " WHERE  COD_EMPRESA = ? "
                      + " AND    NUM_PEDIDO = ? "
                      + " AND    TIPO_REVERSAO = ? "
                      + " AND    OPER_CALCULO = ? "
                      + " AND    VERSAO_ATUAL = ? "
                      + " AND    APROVADO IS NULL ";
        PreparedStatement pstmt = con.prepareStatement(update);
        int contParam = 1;
        pstmt.setString(contParam++, dtoReversPed.getTipoReversao());
        pstmt.setString(contParam++, dtoReversPed.getOperCalculo());
        pstmt.setString(contParam++, dtoReversPed.getMotivo());
        pstmt.setString(contParam++, dtoReversPed.getUsuSolic());
        pstmt.setTimestamp(contParam++, dtoReversPed.getDatSolic());
        pstmt.setString(contParam++, revPedCamposChave.getCodEmpresa());
        pstmt.setInt(contParam++, Integer.parseInt(revPedCamposChave.getNumPedido()));
        pstmt.setString(contParam++, revPedCamposChave.getTipoReversao());
        pstmt.setString(contParam++, revPedCamposChave.getOperCalculo());
        pstmt.setString(contParam++, revPedCamposChave.getVersaoAtual());
        boolean toReturn = (pstmt.executeUpdate() == 1);
        pstmt.close();
        return toReturn;
    }
    
    public boolean excluirReversaoPedidos(Connection con, AlbReversaoPedidos dtoReversPed) throws SQLException {
        String update = " DELETE FROM ALB_REVERSAO_PEDIDOS "
                      + " WHERE  COD_EMPRESA = ? "
                      + " AND    NUM_PEDIDO = ? "
                      + " AND    TIPO_REVERSAO = ? "
                      + " AND    OPER_CALCULO = ? "
                      + " AND    VERSAO_ATUAL = ? "
                      + " AND    APROVADO IS NULL ";
        PreparedStatement pstmt = con.prepareStatement(update);
        int contParam = 1;
        pstmt.setString(contParam++, dtoReversPed.getCodEmpresa());
        pstmt.setInt(contParam++, Integer.parseInt(dtoReversPed.getNumPedido()));
        pstmt.setString(contParam++, dtoReversPed.getTipoReversao());
        pstmt.setString(contParam++, dtoReversPed.getOperCalculo());
        pstmt.setString(contParam++, dtoReversPed.getVersaoAtual());
        boolean toReturn = (pstmt.executeUpdate() == 1);
        pstmt.close();
        return toReturn;
    }
    
    public boolean atualizarVersaoAtual(Connection con, AlbReversaoPedidos dtoReversPed) throws SQLException {
        String update = " UPDATE ALB_REVERSAO_PEDIDOS "
                      + " SET    VERSAO_ATUAL = 'N' "
                      + " WHERE  COD_EMPRESA = ? "
                      + " AND    NUM_PEDIDO = ? "
                      + " AND    TIPO_REVERSAO = ? "
                      + " AND    OPER_CALCULO = ? ";
                    /*  + " AND    VERSAO_ATUAL = ? "
                      + " AND    APROVADO IS NULL ";*/
        PreparedStatement pstmt = con.prepareStatement(update);
        int contParam = 1;
        pstmt.setString(contParam++, dtoReversPed.getCodEmpresa());
        pstmt.setInt(contParam++, Integer.parseInt(dtoReversPed.getNumPedido()));
        pstmt.setString(contParam++, dtoReversPed.getTipoReversao());
        pstmt.setString(contParam++, dtoReversPed.getOperCalculo());
        //pstmt.setString(contParam++, dtoReversPed.getVersaoAtual());
        boolean toReturn = (pstmt.executeUpdate() >= 0);
        pstmt.close();
        return toReturn;
    }
    
    public boolean aprovacaoReversao(Connection con, AlbReversaoPedidos reversPed) throws SQLException {
        String update = " UPDATE ALB_REVERSAO_PEDIDOS "
                      + " SET    APROVADO = ?, USU_APROV = ?, DAT_APROV = ?, LOG = ? "
                      + " WHERE  COD_EMPRESA = ? "
                      + " AND    NUM_PEDIDO = ? "
                      + " AND    TIPO_REVERSAO = ? "
                      + " AND    OPER_CALCULO = ? "
                      + " AND    NUM_VERSAO = ? ";
        PreparedStatement pstmt = con.prepareStatement(update);
        int contParam = 1;
        pstmt.setString(contParam++, reversPed.getAprovado());
        pstmt.setString(contParam++, reversPed.getUsuAprov());
        pstmt.setTimestamp(contParam++, reversPed.getDatAprov());
        pstmt.setString(contParam++, reversPed.getLog());
        pstmt.setString(contParam++, reversPed.getCodEmpresa());
        pstmt.setInt(contParam++, Integer.parseInt(reversPed.getNumPedido()));
        pstmt.setString(contParam++, reversPed.getTipoReversao());
        pstmt.setString(contParam++, reversPed.getOperCalculo());
        pstmt.setInt(contParam++, reversPed.getNumVersao());
        boolean toReturn = (pstmt.executeUpdate() == 1);
        pstmt.close();
        return toReturn;
    }
    
}
