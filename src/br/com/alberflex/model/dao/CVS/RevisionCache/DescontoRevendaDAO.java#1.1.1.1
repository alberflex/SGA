package br.com.alberflex.model.dao;

import API.sysVariaveis;
import br.com.alberflex.dba.DataBase;
import br.com.alberflex.model.dto.Cliente;
import br.com.alberflex.model.dto.DescontoRevenda;
import br.com.alberflex.model.dto.Empresa;
import br.com.alberflex.model.dto.Usuario;
import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * Classe de persistência, referente à classe ...model.dto.DescontoRevenda
 * @author Israel Murat Corrêa
 * @since 27/10/2020
 */
public class DescontoRevendaDAO {
    
    private final Connection connection;

    public DescontoRevendaDAO() throws SQLException {
        this.connection = DataBase.getConexao();
        connection.setAutoCommit(false);
    }

    public void inserir(DescontoRevenda descRev, boolean commitar) throws Exception {
        PreparedStatement pStmt = null;
        String insert = " INSERT INTO LOGIX.ALB_REVENDA_DESC "
                + "         (COD_EMPRESA, COD_CLIENTE, DESCONTO, VERSAO_ATUAL, DAT_HOR_CAD, COD_USUARIO) "
                + "       VALUES "
                + "         (?, ?, ?, ?, ?, ?) ";
        try {
            pStmt = connection.prepareStatement(insert);
            int i = 1;
            pStmt.setString(i++, descRev.getEmpresa().getCodEmpresa());
            pStmt.setString(i++, descRev.getCliente().getCodCliente());
            pStmt.setBigDecimal(i++, descRev.getDesconto());
            pStmt.setString(i++, descRev.getVersaoAtual());
            pStmt.setTimestamp(i++, descRev.getDataHoraCadastro());
            pStmt.setString(i++, descRev.getUsuario().getCodUsuario());
            pStmt.execute();
            if (commitar) {
                connection.commit();
            }
        } catch (SQLException ex) {
            connection.rollback();
            Logger.getLogger(DescontoRevendaDAO.class.getName()).log(Level.SEVERE, null, ex);
            throw new Exception("Erro ao inserir na tabela LOGIX.ALB_REVENDA_DESC: " + ex.getMessage());
        } finally {
            if (pStmt != null) pStmt.close();
        }
    }
    
    public void desabilitarVersaoAtual(DescontoRevenda descRev, boolean commitar) throws Exception {
        
        PreparedStatement pStmt = null;
        String update = " UPDATE LOGIX.ALB_REVENDA_DESC "
                + "       SET    VERSAO_ATUAL = ? "
                + "       WHERE  COD_EMPRESA = ? "
                + "       AND    COD_CLIENTE = RPAD(?, 15) "
                + "       AND    VERSAO_ATUAL = ? ";
        
        try {    
            pStmt = connection.prepareStatement(update);
            pStmt.setString(1, DescontoRevenda.TiposVersao.NAO_ATUAL.getAbrev());
            pStmt.setString(2, descRev.getEmpresa().getCodEmpresa());
            pStmt.setString(3, descRev.getCliente().getCodCliente());
            pStmt.setString(4, DescontoRevenda.TiposVersao.ATUAL.getAbrev());
            pStmt.execute();
            if (commitar) {
                connection.commit();
            }
        } catch (SQLException ex) {
            connection.rollback();
            Logger.getLogger(DescontoRevendaDAO.class.getName()).log(Level.SEVERE, null, ex);
            throw new Exception("Erro ao desabilitar versão atual: " + ex.getMessage());
        } finally {
            if (pStmt != null) pStmt.close();
        }
        
    }
    
    public DescontoRevenda buscarDescontoAtualCliente(Cliente cliente) throws Exception {

        DescontoRevenda descRev = null;
        PreparedStatement pStmt = null;
        ResultSet rs = null;
        String sql = " SELECT D.COD_EMPRESA, D.DESCONTO, D.VERSAO_ATUAL, D.DAT_HOR_CAD, "
                + "           D.COD_CLIENTE, D.COD_USUARIO, "
                + "           NVL(C.NOM_CLIENTE, ' ') AS NOM_CLIENTE, "
                + "           NVL(U.NOM_FUNCIONARIO, ' ') AS NOM_FUNCIONARIO "
                + "    FROM   LOGIX.ALB_REVENDA_DESC D, LOGIX.CLIENTES C, LOGIX.USUARIOS U "
                + "    WHERE  D.COD_CLIENTE = C.COD_CLIENTE(+) "
                + "    AND    D.COD_USUARIO = U.COD_USUARIO(+) "
                + "    AND    D.COD_EMPRESA = ? "
                + "    AND    D.COD_CLIENTE = RPAD(?, 15) "
                + "    AND    D.VERSAO_ATUAL = ? ";

        try {
            pStmt = DataBase.getOraclePreparedStatement(sql);
            // Utiliza empresa do sysVariaveis pois cliente não é vinculado à empresa
            pStmt.setString(1, sysVariaveis.getCodEmpresa());
            pStmt.setString(2, cliente.getCodCliente());
            pStmt.setString(3, DescontoRevenda.TiposVersao.ATUAL.getAbrev());
            rs = pStmt.executeQuery();
            while (rs.next()) {
                descRev = new DescontoRevenda();
                descRev.setEmpresa(new Empresa(rs.getString("COD_EMPRESA")));
                descRev.setCliente(new Cliente(rs.getString("COD_CLIENTE").trim(), rs.getString("NOM_CLIENTE").trim()));
                descRev.setDesconto(rs.getBigDecimal("DESCONTO"));
                descRev.setVersaoAtual(rs.getString("VERSAO_ATUAL"));
                descRev.setDataHoraCadastro(rs.getTimestamp("DAT_HOR_CAD"));
                descRev.setUsuario(new Usuario(rs.getString("COD_USUARIO"), rs.getString("NOM_FUNCIONARIO").trim()));
            }
        } catch (ClassNotFoundException | IOException | SQLException ex) {
            Logger.getLogger(DescontoRevendaDAO.class.getName()).log(Level.SEVERE, null, ex);
            throw new Exception(ex.getMessage());
        } finally {
            if (pStmt != null) pStmt.close();
            if (rs != null) rs.close();
        }
        
        return descRev;
        
    }

}
