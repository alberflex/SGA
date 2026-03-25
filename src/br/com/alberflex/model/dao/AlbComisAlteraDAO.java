/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package br.com.alberflex.model.dao;

import API.sysVariaveis;
import br.com.alberflex.dba.DataBase;
import br.com.alberflex.model.dto.AlbComisAltera;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * @author Israel Murat Corrêa
 * @since 11/04/2019
 * @version 1.0
 */
public class AlbComisAlteraDAO extends DataBase {
    
    private AlbComisAltera popularAlbComisAltera(ResultSet rs) throws SQLException {
        AlbComisAltera dtoComis = new AlbComisAltera();
        dtoComis.setCodEmpresa(rs.getString("cod_empresa"));
        dtoComis.setNumPedido(String.valueOf(rs.getInt("num_pedido")));
        dtoComis.setNumNf(rs.getLong("num_nf"));
        dtoComis.setDataSolicitacao(rs.getTimestamp("dat_solic"));
        dtoComis.setSolicitante(rs.getString("solicitante"));
        dtoComis.setSituacao(rs.getString("situacao"));
        dtoComis.setDataAprovacao(rs.getTimestamp("dat_aprov"));
        dtoComis.setAprovador(rs.getString("aprovador"));
        dtoComis.setMotivo(rs.getString("motivo"));
        dtoComis.setPctComissao(rs.getBigDecimal("rep1_perc_a"));
        dtoComis.setPctComissao2(rs.getBigDecimal("rep2_perc_a"));
        dtoComis.setPctComissao3(rs.getBigDecimal("rep3_perc_a"));
        dtoComis.setRep1PercNovo(rs.getBigDecimal("rep1_perc_n"));
        dtoComis.setRep2PercNovo(rs.getBigDecimal("rep2_perc_n"));
        dtoComis.setRep3PercNovo(rs.getBigDecimal("rep3_perc_n"));
        dtoComis.setTipoDocumento(rs.getString("ies_tip_docum"));
        return dtoComis;
    }
    
    public AlbComisAltera getAlbComisAlteraAprov(int numPedido, String tipoDocum, String Situacao, boolean ultimaAprovacao) {
        
        AlbComisAltera toReturn = null;
        
        String sql = " SELECT cod_empresa, num_pedido, num_nf, dat_solic, solicitante, situacao, dat_aprov, aprovador, motivo, "
                   + "        rep1_perc_a, rep2_perc_a, rep3_perc_a, rep1_perc_n, rep2_perc_n, rep3_perc_n, ies_tip_docum "
                   + "   FROM alb_comis_altera "
                   + "  WHERE cod_empresa = ? "
                   + "    AND num_pedido = ? "
                   + (!tipoDocum.isEmpty() ? " AND ies_tip_docum = RPad(?, 2) " : "")
                   + (!Situacao.isEmpty() ? " AND situacao = ? " : "")
                   + (ultimaAprovacao ? " AND dat_aprov IN (SELECT Max(dat_aprov) FROM alb_comis_altera "
                   +                                   " WHERE cod_empresa = ? "
                   +                                   "   AND num_pedido = ? "
                   +                                   (!tipoDocum.isEmpty() ? " AND ies_tip_docum = RPad(?, 2) " : "")
                   +                                   (!Situacao.isEmpty() ? " AND situacao = ?) " : "") 
                                  : "");
        
        try {
            
            PreparedStatement pstmt = DataBase.getOraclePreparedStatement(sql);
            int contParam = 1;
            pstmt.setString(contParam++, sysVariaveis.getCodEmpresa());
            pstmt.setInt(contParam++, numPedido);
            if (!tipoDocum.isEmpty()) pstmt.setString(contParam++, tipoDocum);
            if (!Situacao.isEmpty()) pstmt.setString(contParam++, Situacao);
            if (ultimaAprovacao) {
                pstmt.setString(contParam++, sysVariaveis.getCodEmpresa());
                pstmt.setInt(contParam++, numPedido);
                if (!tipoDocum.isEmpty()) pstmt.setString(contParam++, tipoDocum);
                if (!Situacao.isEmpty()) pstmt.setString(contParam++, Situacao);
            }
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                toReturn = this.popularAlbComisAltera(rs);
            }
            
            rs.close();
            pstmt.close();
            
        } catch (ClassNotFoundException | IOException | SQLException ex) {
            toReturn = null;
            Logger.getLogger(AlbComisAlteraDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
        
        return toReturn;
        
    }
    
    public AlbComisAltera getAlbComisAltera(AlbComisAltera comisAltera) 
            throws ClassNotFoundException, IOException, FileNotFoundException, SQLException {
        
        AlbComisAltera toReturn = null;
        String sql = " SELECT COD_EMPRESA, NUM_PEDIDO, NUM_NF, DAT_SOLIC, SOLICITANTE, "
                   + "        SITUACAO, DAT_APROV, APROVADOR, MOTIVO, REP1_PERC_A, "
                   + "        REP2_PERC_A, REP3_PERC_A, REP1_PERC_N, REP2_PERC_N, "
                   + "        REP3_PERC_N, IES_TIP_DOCUM "
                   + " FROM   ALB_COMIS_ALTERA A "
                   + " WHERE  A.COD_EMPRESA = ? "
                   + " AND    A.NUM_PEDIDO = ? "
                   + " AND    A.NUM_NF = ? "
                   + " AND    A.DAT_SOLIC = (SELECT MAX(DAT_SOLIC) FROM ALB_COMIS_ALTERA " // -> exibe a versão atual
                   + "                       WHERE  COD_EMPRESA = A.COD_EMPRESA "
                   + "                       AND    NUM_PEDIDO = A.NUM_PEDIDO "
                   + "                       AND    NUM_NF = A.NUM_NF) ";
        PreparedStatement pstmt = DataBase.getOraclePreparedStatement(sql);
        pstmt.setString(1, comisAltera.getCodEmpresa());
        pstmt.setInt(2, Integer.parseInt(comisAltera.getNumPedido()));
        pstmt.setLong(3, comisAltera.getNumNf());
        ResultSet rs = pstmt.executeQuery();
        if (rs.next()) {
            toReturn = this.popularAlbComisAltera(rs);
        }
        rs.close();
        pstmt.close();
        return toReturn;
        
    }
    
    public boolean inserirAlbComisAlteraHist(Connection con, AlbComisAltera comisAltera) throws SQLException {
       String insert = " INSERT INTO ALB_COMIS_ALTERA_HIST "
                     + "        SELECT COD_EMPRESA, NUM_PEDIDO, NUM_NF, DAT_SOLIC, SOLICITANTE, "
                     + "               SITUACAO, DAT_APROV, APROVADOR, MOTIVO, REP1_PERC_A, "
                     + "               REP2_PERC_A, REP3_PERC_A, REP1_PERC_N, REP2_PERC_N, "
                     + "               REP3_PERC_N, IES_TIP_DOCUM "
                     + "        FROM   ALB_COMIS_ALTERA "
                     + "        WHERE  COD_EMPRESA = ? "  
                     + "        AND    NUM_PEDIDO = ? " 
                     + "        AND    NUM_NF = ? " 
                     + "        AND    DAT_SOLIC = ? ";
        PreparedStatement pstmt = con.prepareStatement(insert);
        int contParam = 1;
        pstmt.setString(contParam++, comisAltera.getCodEmpresa());
        pstmt.setInt(contParam++, Integer.parseInt(comisAltera.getNumPedido()));
        pstmt.setLong(contParam++, comisAltera.getNumNf());
        pstmt.setTimestamp(contParam++, comisAltera.getDataSolicitacao());
        boolean toReturn = (pstmt.executeUpdate() == 1);
        pstmt.close();
        return toReturn;
    }
    
    public boolean excluirAlbComisAltera(Connection con, AlbComisAltera comisAltera) throws SQLException {
       String update = " DELETE FROM ALB_COMIS_ALTERA "
                     + " WHERE  COD_EMPRESA = ? " 
                     + " AND    NUM_PEDIDO = ? "
                     + " AND    NUM_NF = ? "
                     + " AND    DAT_SOLIC = ? ";
        PreparedStatement pstmt = con.prepareStatement(update);
        int contParam = 1;
        pstmt.setString(contParam++, comisAltera.getCodEmpresa());
        pstmt.setInt(contParam++, Integer.parseInt(comisAltera.getNumPedido()));
        pstmt.setLong(contParam++, comisAltera.getNumNf());
        pstmt.setTimestamp(contParam++, comisAltera.getDataSolicitacao());
        boolean toReturn = (pstmt.executeUpdate() == 1);
        pstmt.close();
        return toReturn;
    }
    
}
