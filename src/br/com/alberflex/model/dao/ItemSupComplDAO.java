/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package br.com.alberflex.model.dao;

import br.com.alberflex.dba.DataBase;
import br.com.alberflex.model.dto.Empresa;
import br.com.alberflex.model.dto.ItemSupCompl;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 * Referente a tabela ITEM_SUP_COMPL
 * @author icorrea
 * @since 24/01/2020
 * @version 1.0
 */
public class ItemSupComplDAO extends ItemSupDAO {
    
    public boolean inserirItemSupCompl(Connection con, ItemSupCompl itemSupCompl) throws SQLException, Throwable {
        String insert = " INSERT INTO ITEM_SUP_COMPL "
                + "              (COD_EMPRESA, COD_ITEM, COD_FISCAL_COMPL, DAT_HR_ULT_ATUALIZ, "
                + "               USUARIO, PROGRAMA, OBSERVACAO, RESERVADO, DEMANDA_INTELIG, "
                + "               DEMANDA_MEDIA, DESVIO_DEMANDA, DESV_TEMPO_RESSUP, DESVIO_COMBINADO, "
                + "               VAL_FUNCAO, IND_DISTRIB_NORMAL) "
                + "       VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?) ";
        PreparedStatement pstmt = con.prepareStatement(insert);
        int contParam = 1;
        pstmt.setString(contParam++, itemSupCompl.getEmpresa().getCodEmpresa());
        pstmt.setString(contParam++, itemSupCompl.getCodItem());
        pstmt.setLong(contParam++, itemSupCompl.getCodFiscalCompl());
        pstmt.setTimestamp(contParam++, itemSupCompl.getDatHrUltAtualiz());
        pstmt.setString(contParam++, itemSupCompl.getUsuario());
        pstmt.setString(contParam++, itemSupCompl.getPrograma());
        pstmt.setString(contParam++, itemSupCompl.getObservacao());
        pstmt.setString(contParam++, itemSupCompl.getReservado());
        pstmt.setBigDecimal(contParam++, itemSupCompl.getDemandaIntelig());
        pstmt.setBigDecimal(contParam++, itemSupCompl.getDemandaMedia());
        pstmt.setBigDecimal(contParam++, itemSupCompl.getDesvioDemanda());
        pstmt.setBigDecimal(contParam++, itemSupCompl.getDesvTempoRessup());
        pstmt.setBigDecimal(contParam++, itemSupCompl.getDesvioCombinado());
        pstmt.setBigDecimal(contParam++, itemSupCompl.getValFuncao());
        pstmt.setBigDecimal(contParam++, itemSupCompl.getIndDistribNormal());
        boolean toReturn = (pstmt.executeUpdate() == 1);
        pstmt.close();
        return toReturn;
    }
    
    public ItemSupCompl buscarItemSupCompl(ItemSupCompl itemSupCompl) 
            throws ClassNotFoundException, IOException, FileNotFoundException, SQLException {
        
        ItemSupCompl toReturn = null;
        String sql = " SELECT COD_EMPRESA, COD_ITEM, COD_FISCAL_COMPL, DAT_HR_ULT_ATUALIZ, USUARIO, "
                + "           PROGRAMA, OBSERVACAO, RESERVADO, DEMANDA_INTELIG, DEMANDA_MEDIA, DESVIO_DEMANDA, "
                + "           DESV_TEMPO_RESSUP, DESVIO_COMBINADO, VAL_FUNCAO, IND_DISTRIB_NORMAL "
                + "    FROM   ITEM_SUP_COMPL "
                + "    WHERE  COD_EMPRESA = ? "
                + "    AND    COD_ITEM = RPAD(?,15) ";
        PreparedStatement pstmt = DataBase.getOraclePreparedStatement(sql);
        pstmt.setString(1, itemSupCompl.getEmpresa().getCodEmpresa());
        pstmt.setString(2, itemSupCompl.getCodItem());
        ResultSet rs = pstmt.executeQuery();
        if (rs.next()) {
            toReturn = new ItemSupCompl();
            toReturn.setEmpresa(new Empresa(rs.getString("COD_EMPRESA")));
            toReturn.setCodItem(rs.getString("COD_ITEM"));
            toReturn.setCodFiscalCompl(rs.getLong("COD_FISCAL_COMPL"));
            toReturn.setDatHrUltAtualiz(rs.getTimestamp("DAT_HR_ULT_ATUALIZ"));
            toReturn.setUsuario(rs.getString("USUARIO"));
            toReturn.setPrograma(rs.getString("PROGRAMA"));
            toReturn.setObservacao(rs.getString("OBSERVACAO"));
            toReturn.setReservado(rs.getString("RESERVADO"));
            toReturn.setDemandaIntelig(rs.getBigDecimal("DEMANDA_INTELIG"));
            toReturn.setDemandaMedia(rs.getBigDecimal("DEMANDA_MEDIA"));
            toReturn.setDesvioDemanda(rs.getBigDecimal("DESVIO_DEMANDA"));
            toReturn.setDesvTempoRessup(rs.getBigDecimal("DESV_TEMPO_RESSUP"));
            toReturn.setDesvioCombinado(rs.getBigDecimal("DESVIO_COMBINADO"));
            toReturn.setValFuncao(rs.getBigDecimal("VAL_FUNCAO"));
            toReturn.setIndDistribNormal(rs.getBigDecimal("IND_DISTRIB_NORMAL"));
        }
        
        return toReturn;
        
    }
    
}
