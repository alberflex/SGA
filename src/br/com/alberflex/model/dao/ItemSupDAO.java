/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package br.com.alberflex.model.dao;

import br.com.alberflex.dba.DataBase;
import br.com.alberflex.model.dto.Empresa;
import br.com.alberflex.model.dto.ItemSup;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author azullo
 * @version 2.0
 * @update 27/01/2020 - icorrea
 */
public class ItemSupDAO extends ItemDAO {
    
    public ItemSup getPlanejamentoCompras(Connection con, String codEmpresa, String codItem){
        ItemSup itemSup = new ItemSup();
        try{
        String sql = " SELECT * from item_sup "
                   + " WHERE cod_empresa = ? "
                   + " AND cod_item = rpad(?,15) ";
        
         PreparedStatement stmt = con.prepareStatement(sql);

            stmt.setString(1, codEmpresa);
            stmt.setString(2, codItem);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                itemSup.setEmpresa(new Empresa(rs.getString("cod_empresa")));
                itemSup.setCodItem(rs.getString("cod_item"));
                itemSup.setQtdLoteMinimo(rs.getBigDecimal("qtd_lote_minimo"));
                itemSup.setQtdLoteMaximo(rs.getBigDecimal("qtd_lote_maximo"));
                itemSup.setQtdLoteMultiplo(rs.getBigDecimal("qtd_lote_multiplo"));
            }
            rs.close();
            stmt.close();
        } catch (SQLException ex) {
            Logger.getLogger(ItemFornecCompDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
        return itemSup;
    }

    public ItemSup getPlanejamentoCompras(String codEmpresa, String codItem){
        ItemSup itemSup = new ItemSup();
        try{
        String sql = " SELECT * from item_sup "
                   + " WHERE cod_empresa = ? "
                   + " AND cod_item = rpad(?,15) ";
        
         PreparedStatement stmt = DataBase.getOraclePreparedStatement(sql);

            stmt.setString(1, codEmpresa);
            stmt.setString(2, codItem);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                itemSup.setEmpresa(new Empresa(rs.getString("cod_empresa")));
                itemSup.setCodItem(rs.getString("cod_item"));
                itemSup.setQtdLoteMinimo(rs.getBigDecimal("qtd_lote_minimo"));
                itemSup.setQtdLoteMaximo(rs.getBigDecimal("qtd_lote_maximo"));
                itemSup.setQtdLoteMultiplo(rs.getBigDecimal("qtd_lote_multiplo"));
            }
            rs.close();
            stmt.close();
        } catch (Exception ex) {
            Logger.getLogger(ItemFornecCompDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
        return itemSup;
    }
    
    public int validarItemSup(String codEmpresa, String codItem) {
        int qtd_registros = 0;
        
        try {
            
            String sql = " SELECT Count(*) as qtd " 
                       + "   FROM item_sup "
                       + "  WHERE cod_empresa = ? "
                       + "    AND cod_item = RPad(?, 15) ";
            
            PreparedStatement stmt = DataBase.getOraclePreparedStatement(sql);
            stmt.setString(1, codEmpresa);
            stmt.setString(2, codItem);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                qtd_registros = rs.getInt("qtd");
            }
            rs.close();
            stmt.close();
            
        } catch (Exception ex) {
            ex.printStackTrace();
        }

        return qtd_registros;
    }
    
    // #50230 - 27/01/2020 - icorrea
    public boolean inserirItemSup(Connection con, ItemSup itemSup) throws SQLException, Throwable {
        String insert = " INSERT INTO ITEM_SUP "
                + "              (COD_EMPRESA, COD_ITEM, IES_ITEM_ISO_9000, IES_RATEIO_COMPRA, "
                + "               GRU_CTR_DESP, COD_PROGR, COD_COMPRADOR, COD_COR, COD_TAMANHO, "
                + "               COD_LOCAL_RECEB, NUM_CONTA, DAT_ESPECIF, DAT_ATUALIZ_ESP, QTD_LOTE_MINIMO, "
                + "               QTD_LOTE_MAXIMO, QTD_LOTE_MULTIPLO, QTD_LOTE_ECONOMIC, QTD_PT_PEDID, QTD_ESTOQ_SEG, "
                + "               QTD_ESTOQ_MAX, IES_LISTA_PT_PED, QTD_DIAS_EST_SEG, QTD_DIAS_EST_MAX, QTD_MESES_MEDIA, "
                + "               VID_UTIL, TMP_NECESSAR_P_PED, TMP_NECESSAR_FABR, TMP_TRANSPOR, TMP_INSPECAO, TMP_NECESSAR_CONT, "
                + "               TMP_REPOSIC_EMERG, DAT_COMPRA_FUTURA, PRE_UNIT_ULT_COMPR, IES_TIP_INCID_IPI, IES_TIP_INCID_ICMS, "
                + "               COD_FISCAL, COD_TIP_DESPESA, IES_FREQ_ENTREGA) "
                + "       VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, "
                + "               ?, ?, ?, ?, ?, ?, ?, ?) ";
        PreparedStatement pstmt = con.prepareStatement(insert);
        int contParam = 1;
        pstmt.setString(contParam++, itemSup.getEmpresa().getCodEmpresa());
        pstmt.setString(contParam++, itemSup.getCodItem());
        pstmt.setString(contParam++, itemSup.getIesItemIso9000());
        pstmt.setString(contParam++, itemSup.getIesRateioCompra());
        if (itemSup.getGruCtrDesp() == 0) {
            pstmt.setString(contParam++, null);
        } else {
            pstmt.setInt(contParam++, itemSup.getGruCtrDesp());
        }
        pstmt.setInt(contParam++, itemSup.getCodProgr());
        pstmt.setInt(contParam++, itemSup.getCodComprador());
        pstmt.setString(contParam++, itemSup.getCodCor());
        if (itemSup.getCodTamanho() == 0) {
            pstmt.setString(contParam++, null);
        } else {
            pstmt.setInt(contParam++, itemSup.getCodTamanho());
        }
        pstmt.setString(contParam++, itemSup.getCodLocalReceb());
        pstmt.setString(contParam++, itemSup.getNumConta());
        pstmt.setDate(contParam++, (itemSup.getDatEspecif() == null ? null 
                : new Date(itemSup.getDatEspecif().getTime())));
        pstmt.setDate(contParam++, (itemSup.getDatAtualizEsp() == null ? null 
                : new Date(itemSup.getDatAtualizEsp().getTime())));
        pstmt.setBigDecimal(contParam++, itemSup.getQtdLoteMinimo());
        pstmt.setBigDecimal(contParam++, itemSup.getQtdLoteMaximo());
        pstmt.setBigDecimal(contParam++, itemSup.getQtdLoteMultiplo());
        pstmt.setBigDecimal(contParam++, itemSup.getQtdLoteEconomic());
        pstmt.setBigDecimal(contParam++, itemSup.getQtdPtPedid());
        pstmt.setBigDecimal(contParam++, itemSup.getQtdEstoqSeg());
        pstmt.setBigDecimal(contParam++, itemSup.getQtdEstoqMax());
        pstmt.setString(contParam++, itemSup.getIesListaPtPed());
        pstmt.setInt(contParam++, itemSup.getQtdDiasEstSeg());
        pstmt.setInt(contParam++, itemSup.getQtdDiasEstMax());
        pstmt.setInt(contParam++, itemSup.getQtdMesesMedia());
        pstmt.setInt(contParam++, itemSup.getVidUtil());
        pstmt.setInt(contParam++, itemSup.getTmpNecessarPPed());
        pstmt.setInt(contParam++, itemSup.getTmpNecessarFabr());
        pstmt.setInt(contParam++, itemSup.getTmpTranspor());
        pstmt.setInt(contParam++, itemSup.getTmpInspecao());
        pstmt.setInt(contParam++, itemSup.getTmpNecessarCont());
        pstmt.setInt(contParam++, itemSup.getTmpReposicEmerg());
        pstmt.setDate(contParam++, new Date(itemSup.getDatCompraFutura().getTime()));
        pstmt.setBigDecimal(contParam++, itemSup.getPreUnitUltCompr());
        pstmt.setString(contParam++, itemSup.getIesTipIncidIpi());
        pstmt.setString(contParam++, itemSup.getIesTipIncidIcms());
        pstmt.setString(contParam++, itemSup.getCodFiscal());
        pstmt.setInt(contParam++, itemSup.getCodTipDespesa());
        pstmt.setString(contParam++, itemSup.getIesFreqEntrega());
        boolean toReturn = (pstmt.executeUpdate() == 1);
        pstmt.close();
        return toReturn;
    }
    
    // #50230 - 29/01/2020 - icorrea
    public ItemSup buscarItemSup(ItemSup itemSup) 
            throws ClassNotFoundException, IOException, FileNotFoundException, SQLException {
        
        ItemSup toReturn = null;
        String sql = " SELECT COD_EMPRESA, COD_ITEM, IES_ITEM_ISO_9000, IES_RATEIO_COMPRA, "
                + "           GRU_CTR_DESP, COD_PROGR, COD_COMPRADOR, COD_COR, COD_TAMANHO, "
                + "           COD_LOCAL_RECEB, NUM_CONTA, DAT_ESPECIF, DAT_ATUALIZ_ESP, QTD_LOTE_MINIMO, "
                + "           QTD_LOTE_MAXIMO, QTD_LOTE_MULTIPLO, QTD_LOTE_ECONOMIC, QTD_PT_PEDID, QTD_ESTOQ_SEG, "
                + "           QTD_ESTOQ_MAX, IES_LISTA_PT_PED, QTD_DIAS_EST_SEG, QTD_DIAS_EST_MAX, QTD_MESES_MEDIA, "
                + "           VID_UTIL, TMP_NECESSAR_P_PED, TMP_NECESSAR_FABR, TMP_TRANSPOR, TMP_INSPECAO, TMP_NECESSAR_CONT, "
                + "           TMP_REPOSIC_EMERG, DAT_COMPRA_FUTURA, PRE_UNIT_ULT_COMPR, IES_TIP_INCID_IPI, IES_TIP_INCID_ICMS, "
                + "           COD_FISCAL, COD_TIP_DESPESA, IES_FREQ_ENTREGA "
                + "    FROM   ITEM_SUP "
                + "    WHERE  COD_EMPRESA = ? "
                + "    AND    COD_ITEM = RPAD(?,15) ";
        PreparedStatement pstmt = DataBase.getOraclePreparedStatement(sql);
        pstmt.setString(1, itemSup.getEmpresa().getCodEmpresa());
        pstmt.setString(2, itemSup.getCodItem());
        ResultSet rs = pstmt.executeQuery();
        if (rs.next()) {
            toReturn = new ItemSup();
            toReturn.setEmpresa(new Empresa(rs.getString("COD_EMPRESA")));
            toReturn.setCodItem(rs.getString("COD_ITEM"));
            toReturn.setIesItemIso9000(rs.getString("IES_ITEM_ISO_9000"));
            toReturn.setIesRateioCompra(rs.getString("IES_RATEIO_COMPRA"));
            toReturn.setGruCtrDesp(rs.getInt("GRU_CTR_DESP"));
            toReturn.setCodProgr(rs.getInt("COD_PROGR"));
            toReturn.setCodComprador(rs.getInt("COD_COMPRADOR"));
            toReturn.setCodCor(rs.getString("COD_COR"));
            toReturn.setCodTamanho(rs.getInt("COD_TAMANHO"));
            toReturn.setCodLocalReceb(rs.getString("COD_LOCAL_RECEB"));
            toReturn.setNumConta(rs.getString("NUM_CONTA"));
            toReturn.setDatEspecif(rs.getDate("DAT_ESPECIF"));
            toReturn.setDatAtualizEsp(rs.getDate("DAT_ATUALIZ_ESP"));
            toReturn.setQtdLoteMinimo(rs.getBigDecimal("QTD_LOTE_MINIMO"));
            toReturn.setQtdLoteMaximo(rs.getBigDecimal("QTD_LOTE_MAXIMO"));
            toReturn.setQtdLoteMultiplo(rs.getBigDecimal("QTD_LOTE_MULTIPLO"));
            toReturn.setQtdLoteEconomic(rs.getBigDecimal("QTD_LOTE_ECONOMIC"));
            toReturn.setQtdPtPedid(rs.getBigDecimal("QTD_PT_PEDID"));
            toReturn.setQtdEstoqSeg(rs.getBigDecimal("QTD_ESTOQ_SEG"));
            toReturn.setQtdEstoqMax(rs.getBigDecimal("QTD_ESTOQ_MAX"));
            toReturn.setIesListaPtPed(rs.getString("IES_LISTA_PT_PED"));
            toReturn.setQtdDiasEstSeg(rs.getInt("QTD_DIAS_EST_SEG"));
            toReturn.setQtdDiasEstMax(rs.getInt("QTD_DIAS_EST_MAX"));
            toReturn.setQtdMesesMedia(rs.getInt("QTD_MESES_MEDIA"));
            toReturn.setVidUtil(rs.getInt("VID_UTIL"));
            toReturn.setTmpNecessarPPed(rs.getInt("TMP_NECESSAR_P_PED"));
            toReturn.setTmpNecessarFabr(rs.getInt("TMP_NECESSAR_FABR"));
            toReturn.setTmpTranspor(rs.getInt("TMP_TRANSPOR"));
            toReturn.setTmpInspecao(rs.getInt("TMP_INSPECAO"));
            toReturn.setTmpNecessarCont(rs.getInt("TMP_NECESSAR_CONT"));
            toReturn.setTmpReposicEmerg(rs.getInt("TMP_REPOSIC_EMERG"));
            toReturn.setDatCompraFutura(rs.getDate("DAT_COMPRA_FUTURA"));
            toReturn.setPreUnitUltCompr(rs.getBigDecimal("PRE_UNIT_ULT_COMPR"));
            toReturn.setIesTipIncidIpi(rs.getString("IES_TIP_INCID_IPI"));
            toReturn.setIesTipIncidIcms(rs.getString("IES_TIP_INCID_ICMS"));
            toReturn.setCodFiscal(rs.getString("COD_FISCAL"));
            toReturn.setCodTipDespesa(rs.getInt("COD_TIP_DESPESA"));
            toReturn.setIesFreqEntrega(rs.getString("IES_FREQ_ENTREGA"));
        }
        rs.close();
        pstmt.close();
        
        return toReturn;
        
    }
    
}
