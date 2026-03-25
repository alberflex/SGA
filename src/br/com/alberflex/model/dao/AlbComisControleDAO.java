/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package br.com.alberflex.model.dao;

import br.com.alberflex.dba.DataBase;
import br.com.alberflex.model.dto.AlbComisControle;
import br.com.alberflex.model.dto.Representante;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 * @author icorrea
 * @since 18/01/2019
 * @version 1.0
 */
public class AlbComisControleDAO {

    private AlbComisControle popular(ResultSet rs) throws SQLException {
        AlbComisControle c = new AlbComisControle();
        c.setCodEmpresa(rs.getString("COD_EMPRESA"));
        c.setNumPedido(String.valueOf(rs.getInt("NUM_PEDIDO")));
        c.setCodUsuario(rs.getString("COD_USUARIO"));
        c.setDataCalculo(rs.getTimestamp("DATA"));
        c.setNumVersao(rs.getInt("NUM_VERSAO"));
        c.setVersaoAtual(rs.getString("VERSAO_ATUAL"));
        c.setVrTabMercadoria(rs.getBigDecimal("VR_TAB_MERCADORIA"));
        c.setVrTabCndPgto(rs.getBigDecimal("VR_TAB_CND_PGTO"));
        c.setVrTabDescIcms(rs.getBigDecimal("VR_TAB_DESC_ICMS"));
        c.setVrTabFrete(rs.getBigDecimal("VR_TAB_FRETE"));
        c.setVrPedVenda(rs.getBigDecimal("VR_PED_VENDA"));
        c.setVrPedIpi(rs.getBigDecimal("VR_PED_IPI"));
        c.setOver(rs.getBigDecimal("OVER"));
        c.setIndice(rs.getBigDecimal("INDICE"));
        c.setFreteSp(rs.getBigDecimal("FRETE_SP"));
        c.setFreteFora(rs.getBigDecimal("FRETE_FORA"));
        c.setComissao(rs.getBigDecimal("COMISSAO"));
        c.setSituacao(rs.getString("SITUACAO"));
        c.setAprovado(rs.getString("APROVADO"));
        c.setReversaoFinancData(rs.getTimestamp("REV_FIN_DATA"));
        c.setReversaoFinancUser(rs.getString("REV_FIN_USER"));
        c.setReversaoComercData(rs.getTimestamp("REV_COM_DATA"));
        c.setReversaoComercUser(rs.getString("REV_COM_USER"));
        c.setRepresentante(new Representante(rs.getInt("COD_REPRES1")));
        c.setComissaoRepres1(rs.getBigDecimal("COM_REPRES1"));
        c.setRepresAdicional(new Representante(rs.getInt("COD_REPRES2")));
        c.setComissaoRepres2(rs.getBigDecimal("COM_REPRES2"));
        c.setCodRepres3(rs.getInt("COD_REPRES3"));
        c.setComissaoRepres3(rs.getBigDecimal("COM_REPRES3"));
        c.setAprovaFinanc(rs.getString("APROVA_FINANC"));
        c.setUsuAprovaFinanc(rs.getString("USU_APROVA_FINANC"));
        c.setDataAprovaFinanc(rs.getTimestamp("DAT_APROVA_FINANC"));
        c.setAprovaExped(rs.getString("APROVA_EXPED"));
        c.setUsuAprovaExped(rs.getString("USU_APROVA_EXPED"));
        c.setDataAprovaExped(rs.getTimestamp("DAT_APROVA_EXPED"));
        c.setReversaoComercMotivo(rs.getString("REV_COM_MOTIVO"));
        c.setReversaoFinancMotivo(rs.getString("REV_FIN_MOTIVO"));
        return c;
    }
    
    public AlbComisControle getAlbComisControle(AlbComisControle comisControle) 
            throws ClassNotFoundException, IOException, FileNotFoundException, SQLException {
        
        AlbComisControle toReturn = null;
        String sql = " SELECT COD_EMPRESA, NUM_PEDIDO, COD_USUARIO, DATA, NUM_VERSAO, VERSAO_ATUAL, "
                   + "        VR_TAB_MERCADORIA, VR_TAB_CND_PGTO, VR_TAB_DESC_ICMS, VR_TAB_FRETE, "
                   + "        VR_PED_VENDA, VR_PED_IPI, OVER, INDICE, FRETE_SP, FRETE_FORA, COMISSAO, "
                   + "        SITUACAO, APROVADO, REV_FIN_DATA, REV_FIN_USER, REV_COM_DATA, REV_COM_USER, "
                   + "        COD_REPRES1, COM_REPRES1, COD_REPRES2, COM_REPRES2, COD_REPRES3, COM_REPRES3, "
                   + "        APROVA_FINANC, USU_APROVA_FINANC, DAT_APROVA_FINANC, APROVA_EXPED, "
                   + "        USU_APROVA_EXPED, DAT_APROVA_EXPED, REV_COM_MOTIVO, REV_FIN_MOTIVO " 
                   + " FROM   ALB_COMIS_CONTROLE "
                   + " WHERE  COD_EMPRESA = ? "
                   + " AND    NUM_PEDIDO = ? "
                   + " AND    VERSAO_ATUAL = ? ";
        PreparedStatement pstmt = DataBase.getOraclePreparedStatement(sql);
        pstmt.setString(1, comisControle.getCodEmpresa());
        pstmt.setInt(2, Integer.parseInt(comisControle.getNumPedido()));
        pstmt.setString(3, comisControle.getVersaoAtual());
        ResultSet rs = pstmt.executeQuery();
        if (rs.next()) {
            toReturn = this.popular(rs);
        }
        rs.close();
        pstmt.close();
        return toReturn;
        
    }
    
    public boolean reverterCarregamento(Connection con, AlbComisControle comisControle) throws SQLException {
       String update = " UPDATE ALB_COMIS_CONTROLE "
                     + " SET    APROVA_EXPED = NULL, USU_APROVA_EXPED = NULL, DAT_APROVA_EXPED = NULL "
                     + " WHERE  COD_EMPRESA = ? " 
                     + " AND    NUM_PEDIDO = ? "
                     + " AND    VERSAO_ATUAL = 'S' "
                     + " AND    APROVA_EXPED IS NULL "
                     + " AND    USU_APROVA_EXPED IS NULL "
                     + " AND    DAT_APROVA_EXPED IS NULL ";
        PreparedStatement pstmt = con.prepareStatement(update);
        int contParam = 1;
        pstmt.setString(contParam++, comisControle.getCodEmpresa());
        pstmt.setInt(contParam++, Integer.parseInt(comisControle.getNumPedido()));
        boolean toReturn = (pstmt.executeUpdate() == 1);
        pstmt.close();
        return toReturn;
    }
    
}
