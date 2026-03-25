/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package br.com.alberflex.model.dao;

import br.com.alberflex.dba.DataBase;
import br.com.alberflex.model.dto.AlbAuditDataProd;
import java.io.IOException;
import java.sql.PreparedStatement;
import java.sql.SQLException;

/**
 *
 * @author tsutilo
 */
public class AlbAuditDataProdDAO extends DataBase {

    private static final long serialVersionUID = 1L;

    public void inserir(AlbAuditDataProd dto) throws SQLException, ClassNotFoundException, IOException {
        String sql = "INSERT INTO ALB_AUDIT_VEN" +
                     "(cod_empresa, num_pedido, texto, num_programa, data, hora, usuario) " +
                     "VALUES(?, ?, ?, 'SGA -  SMAN040', ?, ?, ?) ";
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
