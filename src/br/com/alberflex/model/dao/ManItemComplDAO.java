/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package br.com.alberflex.model.dao;

import br.com.alberflex.dba.DataBase;
import br.com.alberflex.model.dto.Empresa;
import br.com.alberflex.model.dto.ManItemCompl;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 * @author icorrea
 * @since 24/01/2020
 * @version 1.0
 */
public class ManItemComplDAO {
    
    public boolean inserirManItemCompl(Connection con, ManItemCompl manItemCompl) throws SQLException, Throwable {
        String insert = " INSERT INTO MAN_ITEM_COMPL "
                + "              (EMPRESA, ITEM, VAR_LOTE_PADRAO, RESERVADO_1, RESERVADO_2, RESERVADO_3, RESERVADO_4, "
                + "               RESERVADO_5, RESERVADO_6, RESERVADO_7, LOTE_PADRAO_PRODUCAO, DAT_ULTIMA_ALTERACAO, "
                + "               TEM_CONTROLE_QUARENTENA, TEM_RASTREAB, TIP_APONT, QTD_LIM_TEMPO_RESSUP, FATOR_MULTIPLO_1, "
                + "               TEMPO_ACRESCIMO_RESSUP_1, QTD_LIM_MULTIPLO_RESSUP, FATOR_MULTIPLO_2, TEMPO_ACRESCIMO_RESSUP_2, "
                + "               CONSIDERA_ESTOQUE, CONSIDERA_ORDEM, FORMA, CAPACIDADE_CAIXA, ITEM_BRINDE_ETIQUETA, CLASSIFICACAO_ITEM) "
                + "       VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?) ";
        PreparedStatement pstmt = con.prepareStatement(insert);
        int contParam = 1;
        pstmt.setString(contParam++, manItemCompl.getEmpresa().getCodEmpresa());
        pstmt.setString(contParam++, manItemCompl.getCodItem());
        pstmt.setBigDecimal(contParam++, manItemCompl.getVarLotePadrao());
        pstmt.setBigDecimal(contParam++, manItemCompl.getReservado1());
        pstmt.setBigDecimal(contParam++, manItemCompl.getReservado2());
        pstmt.setBigDecimal(contParam++, manItemCompl.getReservado3());
        pstmt.setBigDecimal(contParam++, manItemCompl.getReservado4());
        pstmt.setBigDecimal(contParam++, manItemCompl.getReservado5());
        pstmt.setBigDecimal(contParam++, manItemCompl.getReservado6());
        pstmt.setString(contParam++, manItemCompl.getReservado7());
        pstmt.setBigDecimal(contParam++, manItemCompl.getLotePadraoProducao());
        pstmt.setDate(contParam++, (manItemCompl.getDatUltimaAlteracao() == null ? null 
                : new Date(manItemCompl.getDatUltimaAlteracao().getTime())));
        pstmt.setString(contParam++, manItemCompl.getTemControleQuarentena());
        pstmt.setString(contParam++, manItemCompl.getTemRastreab());
        pstmt.setString(contParam++, manItemCompl.getTipApont());
        pstmt.setBigDecimal(contParam++, manItemCompl.getQtdLimTempoRessup());
        pstmt.setBigDecimal(contParam++, manItemCompl.getFatorMultiplo1());
        if (manItemCompl.getTempoAcrescimoRessup1() == 0) {
            pstmt.setString(contParam++, null);
        } else {
            pstmt.setInt(contParam++, manItemCompl.getTempoAcrescimoRessup1());
        }
        pstmt.setBigDecimal(contParam++, manItemCompl.getQtdLimMultiploRessup());
        pstmt.setBigDecimal(contParam++, manItemCompl.getFatorMultiplo2());
        if (manItemCompl.getTempoAcrescimoRessup2() == 0) {
            pstmt.setString(contParam++, null);
        } else {
            pstmt.setInt(contParam++, manItemCompl.getTempoAcrescimoRessup2());
        }
        pstmt.setString(contParam++, manItemCompl.getConsideraEstoque());
        pstmt.setString(contParam++, manItemCompl.getConsideraOrdem());
        pstmt.setString(contParam++, manItemCompl.getForma());
        pstmt.setBigDecimal(contParam++, manItemCompl.getCapacidadeCaixa());
        pstmt.setString(contParam++, manItemCompl.getItemBrindeEtiqueta());
        pstmt.setString(contParam++, manItemCompl.getClassificacaoItem());
        boolean toReturn = (pstmt.executeUpdate() == 1);
        pstmt.close();
        return toReturn;
    }
    
    public ManItemCompl buscarManItemCompl(ManItemCompl manItemCompl) 
            throws ClassNotFoundException, IOException, FileNotFoundException, SQLException {
        
        ManItemCompl toReturn = null;
        String sql = " SELECT EMPRESA, ITEM, VAR_LOTE_PADRAO, RESERVADO_1, RESERVADO_2, RESERVADO_3, "
                + "           RESERVADO_4, RESERVADO_5, RESERVADO_6, RESERVADO_7, LOTE_PADRAO_PRODUCAO, "
                + "           DAT_ULTIMA_ALTERACAO, TEM_CONTROLE_QUARENTENA, TEM_RASTREAB, TIP_APONT, "
                + "           QTD_LIM_TEMPO_RESSUP, FATOR_MULTIPLO_1, TEMPO_ACRESCIMO_RESSUP_1, QTD_LIM_MULTIPLO_RESSUP, "
                + "           FATOR_MULTIPLO_2, TEMPO_ACRESCIMO_RESSUP_2, CONSIDERA_ESTOQUE, CONSIDERA_ORDEM, FORMA, "
                + "           CAPACIDADE_CAIXA, ITEM_BRINDE_ETIQUETA, CLASSIFICACAO_ITEM "
                + "    FROM   MAN_ITEM_COMPL "
                + "    WHERE  EMPRESA = ? "
                + "    AND    ITEM = RPAD(?,15) ";
        PreparedStatement pstmt = DataBase.getOraclePreparedStatement(sql);
        pstmt.setString(1, manItemCompl.getEmpresa().getCodEmpresa());
        pstmt.setString(2, manItemCompl.getCodItem());
        ResultSet rs = pstmt.executeQuery();
        if (rs.next()) {
            toReturn = new ManItemCompl();
            toReturn.setEmpresa(new Empresa(rs.getString("EMPRESA")));
            toReturn.setCodItem(rs.getString("ITEM"));
            toReturn.setVarLotePadrao(rs.getBigDecimal("VAR_LOTE_PADRAO"));
            toReturn.setReservado1(rs.getBigDecimal("RESERVADO_1"));
            toReturn.setReservado2(rs.getBigDecimal("RESERVADO_2"));
            toReturn.setReservado3(rs.getBigDecimal("RESERVADO_3"));
            toReturn.setReservado4(rs.getBigDecimal("RESERVADO_4"));
            toReturn.setReservado5(rs.getBigDecimal("RESERVADO_5"));
            toReturn.setReservado6(rs.getBigDecimal("RESERVADO_6"));
            toReturn.setReservado7(rs.getString("RESERVADO_7"));
            toReturn.setLotePadraoProducao(rs.getBigDecimal("LOTE_PADRAO_PRODUCAO"));
            toReturn.setDatUltimaAlteracao(rs.getDate("DAT_ULTIMA_ALTERACAO"));
            toReturn.setTemControleQuarentena(rs.getString("TEM_CONTROLE_QUARENTENA"));
            toReturn.setTemRastreab(rs.getString("TEM_RASTREAB"));
            toReturn.setTipApont(rs.getString("TIP_APONT"));
            toReturn.setQtdLimTempoRessup(rs.getBigDecimal("QTD_LIM_TEMPO_RESSUP"));
            toReturn.setFatorMultiplo1(rs.getBigDecimal("FATOR_MULTIPLO_1"));
            toReturn.setTempoAcrescimoRessup1(rs.getInt("TEMPO_ACRESCIMO_RESSUP_1"));
            toReturn.setQtdLimMultiploRessup(rs.getBigDecimal("QTD_LIM_MULTIPLO_RESSUP"));
            toReturn.setFatorMultiplo2(rs.getBigDecimal("FATOR_MULTIPLO_2"));
            toReturn.setTempoAcrescimoRessup2(rs.getInt("TEMPO_ACRESCIMO_RESSUP_2"));
            toReturn.setConsideraEstoque(rs.getString("CONSIDERA_ESTOQUE"));
            toReturn.setConsideraOrdem(rs.getString("CONSIDERA_ORDEM"));
            toReturn.setForma(rs.getString("FORMA"));
            toReturn.setCapacidadeCaixa(rs.getBigDecimal("CAPACIDADE_CAIXA"));
            toReturn.setItemBrindeEtiqueta(rs.getString("ITEM_BRINDE_ETIQUETA"));
            toReturn.setClassificacaoItem(rs.getString("CLASSIFICACAO_ITEM"));
        }
        
        return toReturn;
        
    }
    
}
