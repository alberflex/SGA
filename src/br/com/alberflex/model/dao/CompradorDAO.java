/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package br.com.alberflex.model.dao;

import API.sysVariaveis;
import br.com.alberflex.dba.DataBase;
import br.com.alberflex.model.dto.Comprador;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.LinkedList;

/**
 *
 * @author icorrea
 */
public class CompradorDAO {
    public LinkedList<Comprador> getComprador(){
        LinkedList<Comprador> lstComprador = new LinkedList<Comprador>();
        
        String sql = " SELECT cod_empresa, "
                   + "        cod_comprador, "
                   + "        nom_comprador "
                   + "   FROM comprador "
                   + "  WHERE cod_empresa = ? "
                   + "  ORDER BY cod_comprador ASC ";

        try {
            PreparedStatement stmt = DataBase.getOraclePreparedStatement(sql);
            stmt.setString(1, sysVariaveis.getCodEmpresa());
            ResultSet rs = stmt.executeQuery();
            
            while (rs.next()) {
                Comprador dtoComp = new Comprador();
                dtoComp.setCodEmpresa(rs.getString("cod_empresa"));
                dtoComp.setCodComprador(rs.getInt("cod_comprador"));
                dtoComp.setNomComprador(rs.getString("nom_comprador"));
                lstComprador.add(dtoComp);
            }
            rs.close();
            stmt.close();
        } catch (Exception ex) {
            ex.printStackTrace();
        }

        return lstComprador;
    }
}
