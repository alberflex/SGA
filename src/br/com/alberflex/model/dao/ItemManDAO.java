/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package br.com.alberflex.model.dao;

import br.com.alberflex.dba.DataBase;
import br.com.alberflex.model.dto.Empresa;
import br.com.alberflex.model.dto.ItemMan;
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
public class ItemManDAO extends ItemDAO {
    
    public boolean inserirItemMan(Connection con, ItemMan itemMan) throws SQLException, Throwable {
        String insert = " INSERT INTO ITEM_MAN "
                + "              (COD_EMPRESA, COD_ITEM, PCT_REFUG, FAT_CONVER, TMP_RESSUP, QTD_DIAS_EMIS, QTD_PROG_MINIMA, "
                + "               QTD_PROG_MAXIMA, QTD_PROG_MULTIPLA, QTD_PROG_FIXA, COD_LOCAL_PROD, IES_PLANEJAMENTO, COD_HORIZON, "
                + "               IES_ABERT_LIBER, IES_BAIXA_COMP, IES_LISTA_ORDEM, IES_LISTA_ROTEIRO, IES_APONTAMENTO, QTD_DIAS_MIN_ORD, "
                + "               NUM_NIVEL, COD_ROTEIRO, NUM_ALTERN_ROTEIRO, IES_TIP_APONT, QTD_ESTOQ_SEG, CUS_MAT_PRIMA_ACUM, CUS_UNIT_UP, "
                + "               CUS_ACUM_UP, CUS_UNIT, DAT_ATUALIZ_CUSTO, DAT_ATUALIZ_CAD, IES_SOFRE_BAIXA, NUM_DECIMAIS, IES_MRP_APONT, "
                + "               IES_FORCA_APONT, QTD_DIAS_SEG, COD_ETAPA, PARAMETROS) "
                + "       VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?) ";
        PreparedStatement pstmt = con.prepareStatement(insert);
        int contParam = 1;
        pstmt.setString(contParam++, itemMan.getEmpresa().getCodEmpresa());
        pstmt.setString(contParam++, itemMan.getCodItem());
        pstmt.setBigDecimal(contParam++, itemMan.getPctRefug());
        pstmt.setBigDecimal(contParam++, itemMan.getFatConver());
        pstmt.setInt(contParam++, itemMan.getTmpRessup());
        pstmt.setInt(contParam++, itemMan.getQtdDiasEmis());
        pstmt.setBigDecimal(contParam++, itemMan.getQtdProgMinima());
        pstmt.setBigDecimal(contParam++, itemMan.getQtdProgMaxima());
        pstmt.setBigDecimal(contParam++, itemMan.getQtdProgMultipla());
        pstmt.setBigDecimal(contParam++, itemMan.getQtdProgFixa());
        pstmt.setString(contParam++, itemMan.getCodLocalProd());
        pstmt.setString(contParam++, itemMan.getIesPlanejamento());
        pstmt.setInt(contParam++, itemMan.getCodHorizon());
        pstmt.setString(contParam++, itemMan.getIesAbertLiber());
        pstmt.setString(contParam++, itemMan.getIesBaixaComp());
        pstmt.setString(contParam++, itemMan.getIesListaOrdem());
        pstmt.setString(contParam++, itemMan.getIesListaRoteiro());
        pstmt.setString(contParam++, itemMan.getIesApontamento());
        pstmt.setInt(contParam++, itemMan.getQtdDiasMinOrd());
        pstmt.setInt(contParam++, itemMan.getNumNivel());
        pstmt.setString(contParam++, itemMan.getCodRoteiro());
        pstmt.setInt(contParam++, itemMan.getNumAlternRoteiro());
        pstmt.setString(contParam++, itemMan.getIesTipApont());
        pstmt.setBigDecimal(contParam++, itemMan.getQtdEstoqSeg());
        pstmt.setBigDecimal(contParam++, itemMan.getCusMatPrimaAcum());
        pstmt.setBigDecimal(contParam++, itemMan.getCusUnitUp());
        pstmt.setBigDecimal(contParam++, itemMan.getCusAcumUp());
        pstmt.setBigDecimal(contParam++, itemMan.getCusUnit());
        pstmt.setDate(contParam++, (itemMan.getDatAtualizCusto() == null ? null 
                : new Date(itemMan.getDatAtualizCusto().getTime())));
        pstmt.setDate(contParam++, (itemMan.getDatAtualizCad() == null ? null 
                : new Date(itemMan.getDatAtualizCad().getTime())));
        pstmt.setString(contParam++, itemMan.getIesSofreBaixa());
        pstmt.setString(contParam++, itemMan.getNumDecimais());
        pstmt.setString(contParam++, itemMan.getIesMrpApont());
        pstmt.setString(contParam++, itemMan.getIesForcaApont());
        pstmt.setInt(contParam++, itemMan.getQtdDiasSeg());
        pstmt.setString(contParam++, itemMan.getCodEtapa());
        pstmt.setString(contParam++, itemMan.getParametros());
        boolean toReturn = (pstmt.executeUpdate() == 1);
        pstmt.close();
        return toReturn;
    }
    
    public ItemMan buscarItemMan(ItemMan itemMan) 
            throws ClassNotFoundException, IOException, FileNotFoundException, SQLException {
        
        ItemMan toReturn = null;
        String sql = " SELECT COD_EMPRESA, COD_ITEM, PCT_REFUG, FAT_CONVER, TMP_RESSUP, QTD_DIAS_EMIS, "
                + "           QTD_PROG_MINIMA, QTD_PROG_MAXIMA, QTD_PROG_MULTIPLA, QTD_PROG_FIXA, COD_LOCAL_PROD, "
                + "           IES_PLANEJAMENTO, COD_HORIZON, IES_ABERT_LIBER, IES_BAIXA_COMP, IES_LISTA_ORDEM, "
                + "           IES_LISTA_ROTEIRO, IES_APONTAMENTO, QTD_DIAS_MIN_ORD, NUM_NIVEL, COD_ROTEIRO, "
                + "           NUM_ALTERN_ROTEIRO, IES_TIP_APONT, QTD_ESTOQ_SEG, CUS_MAT_PRIMA_ACUM, CUS_UNIT_UP, "
                + "           CUS_ACUM_UP, CUS_UNIT, DAT_ATUALIZ_CUSTO, DAT_ATUALIZ_CAD, IES_SOFRE_BAIXA, NUM_DECIMAIS, "
                + "           IES_MRP_APONT, IES_FORCA_APONT, QTD_DIAS_SEG, COD_ETAPA, PARAMETROS " 
                + "    FROM   ITEM_MAN "
                + "    WHERE  COD_EMPRESA = ? "
                + "    AND    COD_ITEM = ? ";
        PreparedStatement pstmt = DataBase.getOraclePreparedStatement(sql);
        pstmt.setString(1, itemMan.getEmpresa().getCodEmpresa());
        pstmt.setString(2, itemMan.getCodItem());
        ResultSet rs = pstmt.executeQuery();
        if (rs.next()) {
            toReturn = new ItemMan();
            toReturn.setEmpresa(new Empresa(rs.getString("COD_EMPRESA")));
            toReturn.setCodItem(rs.getString("COD_ITEM"));
            toReturn.setPctRefug(rs.getBigDecimal("PCT_REFUG"));
            toReturn.setFatConver(rs.getBigDecimal("FAT_CONVER"));
            toReturn.setTmpRessup(rs.getInt("TMP_RESSUP"));
            toReturn.setQtdDiasEmis(rs.getInt("QTD_DIAS_EMIS"));
            toReturn.setQtdProgMinima(rs.getBigDecimal("QTD_PROG_MINIMA"));
            toReturn.setQtdProgMaxima(rs.getBigDecimal("QTD_PROG_MAXIMA"));
            toReturn.setQtdProgMultipla(rs.getBigDecimal("QTD_PROG_MULTIPLA"));
            toReturn.setQtdProgFixa(rs.getBigDecimal("QTD_PROG_FIXA"));
            toReturn.setCodLocalProd(rs.getString("COD_LOCAL_PROD"));
            toReturn.setIesPlanejamento(rs.getString("IES_PLANEJAMENTO"));
            toReturn.setCodHorizon(rs.getInt("COD_HORIZON"));
            toReturn.setIesAbertLiber(rs.getString("IES_ABERT_LIBER"));
            toReturn.setIesBaixaComp(rs.getString("IES_BAIXA_COMP"));
            toReturn.setIesListaOrdem(rs.getString("IES_LISTA_ORDEM"));
            toReturn.setIesListaRoteiro(rs.getString("IES_LISTA_ROTEIRO"));
            toReturn.setIesApontamento(rs.getString("IES_APONTAMENTO"));
            toReturn.setQtdDiasMinOrd(rs.getInt("QTD_DIAS_MIN_ORD"));
            toReturn.setNumNivel(rs.getInt("NUM_NIVEL"));
            toReturn.setCodRoteiro(rs.getString("COD_ROTEIRO"));
            toReturn.setNumAlternRoteiro(rs.getInt("NUM_ALTERN_ROTEIRO"));
            toReturn.setIesTipApont(rs.getString("IES_TIP_APONT"));
            toReturn.setQtdEstoqSeg(rs.getBigDecimal("QTD_ESTOQ_SEG"));
            toReturn.setCusMatPrimaAcum(rs.getBigDecimal("CUS_MAT_PRIMA_ACUM"));
            toReturn.setCusUnitUp(rs.getBigDecimal("CUS_UNIT_UP"));
            toReturn.setCusAcumUp(rs.getBigDecimal("CUS_ACUM_UP"));
            toReturn.setCusUnit(rs.getBigDecimal("CUS_UNIT"));
            toReturn.setDatAtualizCusto(rs.getDate("DAT_ATUALIZ_CUSTO"));
            toReturn.setDatAtualizCad(rs.getDate("DAT_ATUALIZ_CAD"));
            toReturn.setIesSofreBaixa(rs.getString("IES_SOFRE_BAIXA"));
            toReturn.setNumDecimais(rs.getString("NUM_DECIMAIS"));
            toReturn.setIesMrpApont(rs.getString("IES_MRP_APONT"));
            toReturn.setIesForcaApont(rs.getString("IES_FORCA_APONT"));
            toReturn.setQtdDiasSeg(rs.getInt("QTD_DIAS_SEG"));
            toReturn.setCodEtapa(rs.getString("COD_ETAPA"));
            toReturn.setParametros(rs.getString("PARAMETROS"));
        }
        
        return toReturn;
        
    }
    
}
