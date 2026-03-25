/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package br.com.alberflex.model.dao;

import API.sysVariaveis;
import br.com.alberflex.dba.DataBase;
import br.com.alberflex.model.dto.AlbXmlOc;
import br.com.alberflex.model.dto.UniFuncional;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.LinkedList;

/**
 *
 * @author icorrea
 */
public class UniFuncionalDAO {
    public LinkedList<UniFuncional> getUnidadeFuncional(){
        LinkedList<UniFuncional> lstUnidadeFuncional = new LinkedList<UniFuncional>();
        
        String sql = " SELECT cod_empresa, "
                   + "        cod_uni_funcio, "
                   + "        den_uni_funcio,"
                   + "        cod_centro_custo "
                   + "   FROM uni_funcional " 
                   + "  WHERE cod_empresa = ? " 
                   + "    AND dat_validade_fim >= SYSDATE "
                   + "  ORDER BY cod_uni_funcio ASC ";

        try {
            PreparedStatement stmt = DataBase.getOraclePreparedStatement(sql);
            stmt.setString(1, sysVariaveis.getCodEmpresa());
            ResultSet rs = stmt.executeQuery();
            
            while (rs.next()) {
                UniFuncional dtoUniFuncio = new UniFuncional();
                dtoUniFuncio.setCodEmpresa(rs.getString("cod_empresa"));
                dtoUniFuncio.setCodUniFuncio(rs.getInt("cod_uni_funcio"));
                dtoUniFuncio.setNomUniFuncio(rs.getString("den_uni_funcio"));
                dtoUniFuncio.setCodCentroCusto(rs.getInt("cod_centro_custo"));
                lstUnidadeFuncional.add(dtoUniFuncio);
            }
            rs.close();
            stmt.close();
        } catch (Exception ex) {
            ex.printStackTrace();
        }

        return lstUnidadeFuncional;
    }
}
