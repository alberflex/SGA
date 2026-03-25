/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package br.com.alberflex.model.dao;

import API.sysVariaveis;
import br.com.alberflex.dba.DataBase;
import br.com.alberflex.model.dto.TipoDespesa;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.LinkedList;

/**
 *
 * @author icorrea
 */
public class TipoDespesaDAO {
    public LinkedList<TipoDespesa> getTipoDespesa(){
        LinkedList<TipoDespesa> lstTipoDespesa = new LinkedList<TipoDespesa>();
        
        String sql = " SELECT cod_empresa, "
                   + "        cod_tip_despesa, "
                   + "        nom_tip_despesa "
                   + "   FROM tipo_despesa "
                   + "  WHERE cod_empresa = ? "
                   + "  ORDER BY cod_tip_despesa ASC ";

        try {
            PreparedStatement stmt = DataBase.getOraclePreparedStatement(sql);
            stmt.setString(1, sysVariaveis.getCodEmpresa());
            ResultSet rs = stmt.executeQuery();
            
            while (rs.next()) {
                TipoDespesa dtoTipDesp = new TipoDespesa();
                dtoTipDesp.setCodEmpresa(rs.getString("cod_empresa"));
                dtoTipDesp.setCodTipoDespesa(rs.getInt("cod_tip_despesa"));
                dtoTipDesp.setNomTipoDespesa(rs.getString("nom_tip_despesa"));
                lstTipoDespesa.add(dtoTipDesp);
            }
            rs.close();
            stmt.close();
        } catch (Exception ex) {
            ex.printStackTrace();
        }

        return lstTipoDespesa;
    }
}
