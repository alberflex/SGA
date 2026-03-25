/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package br.com.alberflex.model.dao;

import br.com.alberflex.dba.DataBase;
import br.com.alberflex.model.dto.AlbAuditDataProd;
import br.com.alberflex.model.dto.AlbAuditDataVenda;
import java.io.IOException;
import java.sql.PreparedStatement;
import java.sql.SQLException;

/**
 *
 * @author tsutilo
 */
public class AlbAuditDataVendaDAO extends DataBase {

    private static final long serialVersionUID = 1L;


    /**
     *
     * @author tsutilo
     * @Version 2.0
     */
    public AlbAuditDataVendaDAO() throws SQLException {

    }

       /**
     * Insere os dados na tabela Alb_Tickets dos chamado que estão sendo abertos.
     * @author Tiago Sutilo
     * @since 21/05/2009
     * @version 1
     * @param dto
     * @return
     * @throws SQLException
     * */
    public void inserir(AlbAuditDataVenda dto) throws SQLException, ClassNotFoundException, IOException {
        String sql = "INSERT INTO Alb_Audit_VEN" +
                     "(cod_empresa, num_pedido, texto, num_programa, data, hora, usuario) " +
                     "VALUES(?, ?, ?, 'SGA -  SVEN015', ?, ?, ?) ";
        PreparedStatement stmt = getOraclePreparedStatement(sql);
        stmt.setString(1, dto.getCod_empresa());
        stmt.setInt(2, dto.getNum_pedido());
        stmt.setString(3, dto.getTexto());
        stmt.setTimestamp(4, dto.getData());
        stmt.setString(5, dto.getHora());
        stmt.setString(6, dto.getUsuario());
        stmt.executeQuery();
        stmt.close();
    }
    
    public void inserir(AlbAuditDataProd dto) throws SQLException, ClassNotFoundException, IOException {
        String sql = "INSERT INTO ALB_AUDIT_VEN" +
                     "(cod_empresa, num_pedido, texto, num_programa, data, hora, usuario) " +
                     "VALUES(?, ?, ?, 'SGA -  SMAN40', ?, ?, ?) ";
        PreparedStatement stmt = getOraclePreparedStatement(sql);
        stmt.setString(1, dto.getCod_empresa());
        stmt.setInt(2, dto.getNum_pedido());
        stmt.setString(3, dto.getTexto());
        stmt.setTimestamp(4, dto.getData());
        stmt.setString(5, dto.getHora());
        stmt.setString(6, dto.getUsuario());
        stmt.executeQuery();
        stmt.close();
    }

}
