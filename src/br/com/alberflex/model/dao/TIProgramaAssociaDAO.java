/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package br.com.alberflex.model.dao;

import br.com.alberflex.dba.DataBase;
import br.com.alberflex.model.dto.TIProgramaAssocia;
import java.io.IOException;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.LinkedList;
import java.util.List;

/**
 *
 * @author tsutilo
 */
public class TIProgramaAssociaDAO extends DataBase {


        /**
     *	O método retorna a listagem de todos os programas instalados.
     *	@author             Tiago Sutilo
     *	@since 03/11/2010
     *	@version 1
     *	@return             Retorna um List de programa instalados
     *   @throws SQLException
     */
    public List<TIProgramaAssocia> associaProgramas() throws SQLException, ClassNotFoundException, IOException {
        List<TIProgramaAssocia> associaProg = new LinkedList<TIProgramaAssocia>();
        String sql = " SELECT      DISTINCT DEN_REGISTRO "
                   + " FROM        INTRANET.PROGRAMAS_INSTALADOS "
                   + " WHERE NOT   DEN_REGISTRO IN ( SELECT  DEN_REGISTRO "
                   + "                               FROM    INTRANET.PROGRAMA_REGISTRO "
                   + "                              ) "
                   + " ORDER BY DEN_REGISTRO " ;
        PreparedStatement pstmt = getOraclePreparedStatement(sql);
        ResultSet rs = pstmt.executeQuery();
        while (rs.next()) {
            TIProgramaAssocia set = new TIProgramaAssocia();
            set.setDenRegistro(rs.getString("DEN_REGISTRO"));
            associaProg.add(set);
        }
        rs.close();
        pstmt.close();
        return associaProg;
    }


           /**
     *	O método retorna a listagem de todos os programas.
     *	@author             Tiago Sutilo
     *	@since 03/11/2010
     *	@version 1
     *	@return             Retorna um List de programa
     *   @throws SQLException
     */
    public List<TIProgramaAssocia> programas() throws SQLException, ClassNotFoundException, IOException {
        List<TIProgramaAssocia> Programas = new LinkedList<TIProgramaAssocia>();
        String sql = " SELECT     COD_PROGRAMA, "
                   + "            DEN_PROGRAMA "
                   + " FROM       INTRANET.PROGRAMAS "
                   + " ORDER BY   DEN_PROGRAMA";
        PreparedStatement pstmt = getOraclePreparedStatement(sql);
        ResultSet rs = pstmt.executeQuery();
        while (rs.next()) {
            TIProgramaAssocia set = new TIProgramaAssocia();
            set.setCodPrograma(rs.getInt("COD_PROGRAMA"));
            set.setDenRegistro(rs.getString("DEN_PROGRAMA"));
            Programas.add(set);
        }
        rs.close();
        pstmt.close();
        return Programas;
    }

              /**
     *	O método retorna a listagem de todos os programas.
     *	@author             Tiago Sutilo
     *	@since 03/11/2010
     *	@version 1
     *	@return             Retorna um List de programa
     *   @throws SQLException
     */
    public boolean associa(int codigo, String denPrograma) throws SQLException, ClassNotFoundException, IOException {
        boolean associa = false;
        int verifica = 0;
        String sql = " INSERT INTO  INTRANET.PROGRAMA_REGISTRO "
                   + "             ( COD_PROGRAMA, "
                   + "               DEN_REGISTRO "
                   + "             ) VALUES (?, ?)";
        PreparedStatement pstmt = getOraclePreparedStatement(sql);
        pstmt.setInt(1, codigo);
        pstmt.setString(2, denPrograma);
        verifica = pstmt.executeUpdate();
        if (verifica > 0) {
            associa =  true;
        }
        pstmt.close();
        return associa;
    }

}
