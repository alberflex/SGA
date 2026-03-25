/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package br.com.alberflex.model.dao;

import API.sysVariaveis;
import br.com.alberflex.dba.DataBase;
import br.com.alberflex.model.dto.AlbComisCndPgto;
import br.com.alberflex.model.dto.CondPgto;
import java.io.IOException;
import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.LinkedList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * DAO - tabela LOGIX.COND_PGTO
 * @author Israel Murat Corrêa
 * @since 14/03/2019
 * @version 1.0
 */
public class CondicaoPagamentoDAO {
    
    private CondPgto popularCondPgto(ResultSet rs) throws SQLException {
        CondPgto dtoCond = new CondPgto();
        dtoCond.setCodCndPgto(rs.getInt("cod_cnd_pgto"));
        dtoCond.setDenCndPgto(rs.getString("den_cnd_pgto"));
        dtoCond.setIesEmiteDupl(rs.getString("ies_emite_dupl"));
        dtoCond.setIesVencimento(rs.getString("ies_vencimento"));
        dtoCond.setPctDespFinan(rs.getBigDecimal("pct_desp_finan"));
        dtoCond.setIesTipo(rs.getString("ies_tipo"));
        dtoCond.setIesIntervManual(rs.getString("ies_interv_manual"));
        dtoCond.setPctDespFinFrt(rs.getBigDecimal("pct_desp_fin_frt"));
        return dtoCond;
    }
    
    private AlbComisCndPgto popularAlbComisCndPgto(ResultSet rs) throws SQLException {
        AlbComisCndPgto dtoComisCond = new AlbComisCndPgto();
        dtoComisCond.setCodCndPgto(rs.getInt("cod_cnd_pgto"));
        dtoComisCond.setPercentual(rs.getBigDecimal("percentual"));
        return dtoComisCond;
    }
    
    private AlbComisCndPgto popularAlbComisCndPgtoAprov(ResultSet rs) throws SQLException {
        AlbComisCndPgto dtoComisCond = new AlbComisCndPgto();
        dtoComisCond.setCodCndPgto(rs.getInt("cod_cnd_pgto"));
        dtoComisCond.setVersaoAtual(rs.getString("versao_atual"));
        dtoComisCond.setTipoProcesso(rs.getString("tipo_processo"));
        dtoComisCond.setPercentual(rs.getBigDecimal("percentual"));
        dtoComisCond.setUsuarioSolicitante(rs.getString("usu_solic"));
        dtoComisCond.setDataSolicitacao(rs.getTimestamp("data_solic"));
        dtoComisCond.setUsuarioAprovante(rs.getString("usu_aprov"));
        dtoComisCond.setDataAprovacao(rs.getTimestamp("data_aprov"));
        dtoComisCond.setMotivo(rs.getString("motivo"));
        return dtoComisCond;
    }
    
    public Object getCondPgto(int condPgto){
        
        Object toReturn = null;
        
        String sql = " SELECT cod_cnd_pgto, den_cnd_pgto, ies_emite_dupl, ies_vencimento, "
                   + "        pct_desp_finan, ies_tipo, ies_interv_manual, pct_desp_fin_frt "
                   + "   FROM cond_pgto "
                   + (condPgto > 0 ? " WHERE cod_cnd_pgto = ? " : "")
                   + "  ORDER BY cod_cnd_pgto ";
        
        try {
            PreparedStatement pstmt = DataBase.getOraclePreparedStatement(sql);
            if (condPgto > 0) pstmt.setInt(1, condPgto);
            ResultSet rs = pstmt.executeQuery();
            
            
            if (condPgto == 0) {
                // Retorna todas as cond. pagto.
                List<Object> lstGet = new LinkedList<Object>();
                while (rs.next()) {
                    Object dtoGet = this.popularCondPgto(rs);
                    lstGet.add(dtoGet);
                }
                toReturn = lstGet;
            } else {
                // Retorna a cond. pagto. filtrada.
                if (rs.next()) {
                    toReturn = this.popularCondPgto(rs);
                }
            }
            
            pstmt.close();
            rs.close();
            
        } catch (ClassNotFoundException | IOException | SQLException ex) {
            toReturn = null;
            Logger.getLogger(CondicaoPagamentoDAO.class.getName()).log(Level.SEVERE, null, ex);
        }

        return toReturn;
        
    }
    
    public Object getAlbComisCndPgto (int condPgto) {
        
        Object toReturn = null;
        
        String sql = " SELECT c.cod_cnd_pgto, a.percentual "
                   + "   FROM cond_pgto c, alb_comis_cndpgto a "
                   + "  WHERE c.cod_cnd_pgto = a.cod_condicao "
                   + (condPgto > 0 ? " AND c.cod_cnd_pgto = ? " : "")
                   + "  ORDER BY a.cod_condicao ";
        
        try {
            PreparedStatement pstmt = DataBase.getOraclePreparedStatement(sql);
            int contParam = 1;
            if (condPgto > 0) pstmt.setInt(contParam++, condPgto);
            
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                toReturn = popularAlbComisCndPgto(rs);
            }
            
            rs.close();
            pstmt.close();
        } catch (ClassNotFoundException ex) {
            toReturn = null;
            Logger.getLogger(CondicaoPagamentoDAO.class.getName()).log(Level.SEVERE, null, ex);
        } catch (IOException ex) {
            toReturn = null;
            Logger.getLogger(CondicaoPagamentoDAO.class.getName()).log(Level.SEVERE, null, ex);
        } catch (SQLException ex) {
            toReturn = null;
            Logger.getLogger(CondicaoPagamentoDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
        
        return toReturn;
        
    }
    
    public Object getAlbComisCndPgtoAprov (int condPgto, boolean versaoAtual, boolean Aprovado, boolean Listar) {
        
        Object toReturn = null;
        
        String sql = " SELECT cod_cnd_pgto, versao_atual, tipo_processo, percentual, usu_solic, data_solic, usu_aprov, data_aprov, motivo " 
                   + "   FROM alb_comis_cndpgto_aprov "
                   + (versaoAtual ? " WHERE versao_atual = 'S' " : " WHERE versao_atual = 'N' ")
                   + (Aprovado ? " AND data_aprov IS NOT NULL " : " AND data_aprov IS NULL ")
                   + (condPgto > 0 ? " AND cod_cnd_pgto = ? " : "");
        
        try {
            PreparedStatement pstmt = DataBase.getOraclePreparedStatement(sql);
            int contParam = 1;
            if (condPgto > 0) {
                pstmt.setInt(contParam++, condPgto);
            }   
            ResultSet rs = pstmt.executeQuery();
            
            if (Listar) {
                List<AlbComisCndPgto> lstDados = new LinkedList<AlbComisCndPgto>();
                while (rs.next()) {
                    AlbComisCndPgto dtoGet = popularAlbComisCndPgtoAprov(rs);
                    lstDados.add(dtoGet);
                }
                toReturn = lstDados;
            } else {
                if (rs.next()) {
                    toReturn = popularAlbComisCndPgtoAprov(rs);
                }
            }
            
            rs.close();
            pstmt.close();
        } catch (ClassNotFoundException | IOException | SQLException ex) {
            toReturn = null;
            Logger.getLogger(CondicaoPagamentoDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
        
        return toReturn;
        
    }
    
    public boolean inserirAlbComisCndPgto(Connection con, int codCndPgto, BigDecimal Percentual){
        
        boolean toReturn = false;
        String insert = " INSERT INTO alb_comis_cndpgto "
                      + "        (cod_condicao, percentual) "
                      + " VALUES (?, ?) ";
        
        try {
            PreparedStatement pstmt = con.prepareStatement(insert);
            pstmt.setInt(1, codCndPgto);
            pstmt.setBigDecimal(2, Percentual);
            toReturn = (pstmt.executeUpdate() == 1);
            pstmt.close();
        } catch (SQLException ex) {
            toReturn = false;
            Logger.getLogger(CondicaoPagamentoDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
        
        return toReturn;
        
    }
    
    public boolean inserirComissaoAprov(Connection con, int codCndPgto, String tipoProcesso, BigDecimal Percentual, String Motivo) {
        
        boolean toReturn = false;
        String insert = " INSERT INTO alb_comis_cndpgto_aprov "
                      + "        (cod_cnd_pgto, versao_atual, tipo_processo, percentual, usu_solic, data_solic, motivo) "
                      + " VALUES (?, 'N', ?, ?, ?, SYSDATE, ?) ";
        
        try {
            PreparedStatement pstmt = con.prepareStatement(insert);
            int contParam = 1;
            pstmt.setInt(contParam++, codCndPgto);
            pstmt.setString(contParam++, tipoProcesso);
            pstmt.setBigDecimal(contParam++, Percentual);
            pstmt.setString(contParam++, sysVariaveis.getUser());
            pstmt.setString(contParam++, Motivo);
            toReturn = (pstmt.executeUpdate() == 1);
            pstmt.close();
        } catch (SQLException ex) {
            toReturn = false;
            Logger.getLogger(CondicaoPagamentoDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
        
        return toReturn;
        
    }
    
    public boolean atualizarPercComissao(Connection con, int codCndPgto, BigDecimal Percentual){
        
        boolean toReturn = false;
        String update = " UPDATE alb_comis_cndpgto "
                      + "    SET percentual = ? "
                      + "  WHERE cod_condicao = ? ";
        
        try {
            PreparedStatement pstmt = con.prepareStatement(update);
            pstmt.setBigDecimal(1, Percentual);
            pstmt.setInt(2, codCndPgto);
            toReturn = (pstmt.executeUpdate() == 1);
            pstmt.close();
        } catch (SQLException ex) {
            toReturn = false;
            Logger.getLogger(CondicaoPagamentoDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
        
        return toReturn;
        
    }
    
    public boolean atualizarComissaoAprov(Connection con, int codCndPgto, BigDecimal Percentual, String Motivo, boolean Aprovacao) {
        
        boolean toReturn = false;
        String update = " UPDATE alb_comis_cndpgto_aprov "
                      + (Aprovacao ? " SET versao_atual = 'S', usu_aprov = ?, data_aprov = SYSDATE " 
                                   : " SET percentual = ?, usu_solic = ?, data_solic = SYSDATE, motivo = ? ")
                      + "  WHERE cod_cnd_pgto = ? "
                      + "    AND versao_atual = 'N' " 
                      + "    AND data_aprov IS NULL ";
        
        try {
            PreparedStatement pstmt = con.prepareStatement(update);
            int contParam = 1;
            if (Aprovacao) {
                pstmt.setString(contParam++, sysVariaveis.getUser());
            } else {
                pstmt.setBigDecimal(contParam++, Percentual);
                pstmt.setString(contParam++, sysVariaveis.getUser());
                pstmt.setString(contParam++, Motivo);
            }
            pstmt.setInt(contParam++, codCndPgto);
            toReturn = (pstmt.executeUpdate() == 1);
            pstmt.close();
        } catch (SQLException ex) {
            toReturn = false;
            Logger.getLogger(CondicaoPagamentoDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
        
        return toReturn;
        
    }
    
    public boolean atualizarVersaoAprov(Connection con, int codCndPgto, int contReg) {
        
        boolean toReturn;
        
        String update = " UPDATE alb_comis_cndpgto_aprov "
                      + "    SET versao_atual = 'N' "
                      + "  WHERE cod_cnd_pgto = ? "
                      + "    AND versao_atual = 'S' ";
        
        try {
            PreparedStatement pstmt = con.prepareStatement(update);
            int contParam = 1;
            pstmt.setInt(contParam++, codCndPgto);
            toReturn = (pstmt.executeUpdate() >= contReg);
            pstmt.close();
        } catch (SQLException ex) {
            toReturn = false;
            Logger.getLogger(CondicaoPagamentoDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
        
        return toReturn;
        
    }
    
    public boolean excluirAlbComisCndPgto(Connection con, int codCndPgto){
        
        boolean toReturn = false;
        String delete = " DELETE FROM alb_comis_cndpgto "
                      + "  WHERE cod_condicao = ? ";
        
        try {
            PreparedStatement pstmt = con.prepareStatement(delete);
            pstmt.setInt(1, codCndPgto);
            toReturn = (pstmt.executeUpdate() == 1);
            pstmt.close();
        } catch (SQLException ex) {
            toReturn = false;
            Logger.getLogger(CondicaoPagamentoDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
        
        return toReturn;
        
    }
    
    public boolean excluirAlbComisCndPgtoAprov(Connection con, int codCndPgto, boolean versaoAtual, boolean Aprovado){
        
        boolean toReturn = false;
        String delete = " DELETE FROM alb_comis_cndpgto_aprov "
                      + "  WHERE cod_cnd_pgto = ? "
                      + (versaoAtual ? " AND versao_atual = 'S' " : " AND versao_atual = 'N' ")
                      + (Aprovado ? " AND data_aprov IS NOT NULL " : " AND data_aprov IS NULL ");
        
        try {
            PreparedStatement pstmt = con.prepareStatement(delete);
            pstmt.setInt(1, codCndPgto);
            toReturn = (pstmt.executeUpdate() == 1);
            pstmt.close();
        } catch (SQLException ex) {
            Logger.getLogger(CondicaoPagamentoDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
        
        return toReturn;
    
    }
    
}