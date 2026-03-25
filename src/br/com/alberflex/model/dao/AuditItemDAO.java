/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package br.com.alberflex.model.dao;

import br.com.alberflex.dba.DataBase;
import br.com.alberflex.model.dto.AuditItem;
import java.io.IOException;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 *
 * @author tsutilo
 * @version 2.0
 * @update 24/01/2020 - icorrea
 */
public class AuditItemDAO extends DataBase {


    private static final long serialVersionUID = 1L;

    /**
     * Construtor padrão
     *
     * @author tsutilo
     * @version 1.0
     */

   public AuditItemDAO() {

   }

    public void insereLog(String codEmpresa, String codItem, String texto, String numPrograma,
                          Date datCadastro, Date datAtualizCad, int numRevisao,
                          String horaProcess, String usuario, Connection con ) throws ClassNotFoundException, IOException, SQLException{
        String sql = "INSERT INTO   AUDIT_ITEM (COD_EMPRESA, "
                   + "                          COD_ITEM, "
                   + "                          TEXTO, "
                   + "                          NUM_PROGRAMA, "
                   + "                          DAT_CADASTRO, "
                   + "                          DAT_ATUALIZ_CAD, "
                   + "                          NUM_REVISAO, "
                   + "                          HOR_PROCES, "
                   + "                          NOM_USUARIO) "
                   + "                          VALUES (?, ?, ?, ?, ?, "
                   + "                                  ?, ?, ?, ? ) ";
        //PreparedStatement ps = getOraclePreparedStatement(sql);
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setString(1, codEmpresa);
        ps.setString(2, codItem);
        ps.setString(3, texto);
        ps.setString(4, numPrograma);
        ps.setDate(5, datCadastro);
        ps.setDate(6, datAtualizCad);
        ps.setInt(7, numRevisao);
        ps.setString(8, horaProcess);
        ps.setString(9, usuario);
        ps.execute();
        ps.close();

    }

    public Date getDatCadastro(String codItem, String codEmpresa) throws ClassNotFoundException, IOException, SQLException{
        Date toReturn = null;
        PreparedStatement ps = getOraclePreparedStatement(" SELECT DAT_CADASTRO " 
                                                        + " FROM    ITEM " 
                                                        + " WHERE   COD_ITEM = '" + codItem + "'"
                                                        + " AND     COD_EMPRESA = '" + codEmpresa +"'");
        //ps.setString(1, codItem);
        //ps.setString(2, codEmpresa);
        ResultSet rs = ps.executeQuery();
        while (rs.next()) {            
            toReturn = rs.getDate("dat_cadastro");
        }
        ps.close();
        rs.close();
        return toReturn;
    }

    public Date getDatAtualizCad(String codItem, String codEmpresa) throws ClassNotFoundException, IOException, SQLException{
        Date toReturn = null;
        PreparedStatement ps = getOraclePreparedStatement(" SELECT DAT_ATUALIZ_CAD "
                                                        + " FROM    ITEM_MAN "
                                                        + " WHERE   COD_ITEM = '" + codItem + "'"
                                                        + " and     cod_empresa = '" + codEmpresa + "'");
        //ps.setString(1, codItem);
        //ps.setString(2, codEmpresa);
        ResultSet rs = ps.executeQuery();
        while (rs.next()) {
            toReturn = rs.getDate("dat_atualiz_cad");
        }
        ps.close();
        rs.close();
        return toReturn;
    }

     public int getNumRevisao(String codItem, String codEmpresa) throws ClassNotFoundException, IOException, SQLException{
        int toReturn = 0;
        PreparedStatement ps = getOraclePreparedStatement(" SELECT  MAX(NUM_REVISAO) AS REVISAO "
                                                        + " FROM    AUDIT_ITEM "
                                                        + " WHERE   TRIM(COD_ITEM) = '" + codItem + "'"
                                                        + " and     cod_empresa = '" + codEmpresa + "'");
        //ps.setString(1, codItem);
        //ps.setString(2, codEmpresa);
        ResultSet rs = ps.executeQuery();
        while (rs.next()) {
            toReturn = rs.getInt("revisao");
        }
        toReturn ++;
        ps.close();
        rs.close();
        return toReturn;
    }
     
    //// #50230 - icorrea - 24/01/2020
    public boolean inserirAuditItem(Connection con, AuditItem auditItem) throws SQLException, Throwable {
        String insert = " INSERT INTO AUDIT_ITEM "
                + "              (COD_EMPRESA, COD_ITEM, TEXTO, NUM_PROGRAMA, DAT_CADASTRO, "
                + "               DAT_ATUALIZ_CAD, NUM_REVISAO, HOR_PROCES, NOM_USUARIO) "
                + "       VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?) ";
        PreparedStatement pstmt = con.prepareStatement(insert);
        int contParam = 1;
        pstmt.setString(contParam++, auditItem.getEmpresa().getCodEmpresa());
        pstmt.setString(contParam++, auditItem.getCodItem());
        pstmt.setString(contParam++, auditItem.getTexto());
        pstmt.setString(contParam++, auditItem.getNumPrograma());
        pstmt.setDate(contParam++, new Date(auditItem.getDatCadastro().getTime()));
        pstmt.setDate(contParam++, new Date(auditItem.getDatAtualizCad().getTime()));
        pstmt.setLong(contParam++, auditItem.getNumRevisao());
        pstmt.setString(contParam++, auditItem.getHorProces());
        pstmt.setString(contParam++, auditItem.getNomUsuario());
        boolean toReturn = (pstmt.executeUpdate() == 1);
        pstmt.close();
        return toReturn;
    }

}
