package br.com.alberflex.model.dao;

import br.com.alberflex.dba.DataBase;
import br.com.alberflex.model.dto.Rma;
import java.io.IOException;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author cmestre
 */

public class RmaDAO extends DataBase {
    

    public RmaDAO() throws SQLException {
    }   

    /**
    *	Finaliza uma RMA, alterando o status para F.
    *	@author             Vinicius Serpa
    *	@since 18/12/2008
    *   @param r            RMA que será finalizada
    *	@version 1    
    */
    public void finalizar(Rma r) throws SQLException, ClassNotFoundException, IOException {
        String sql = "UPDATE LOGIX.ALB_RMA SET IES_SITUACAO = 'F' WHERE COD_EMPRESA = ? AND NUM_RMA = ? ";
        PreparedStatement stmt = getOraclePreparedStatement(sql);
        stmt.setString(1, r.getCodEmpresa());
        stmt.setInt(2, r.getNumRma());
        stmt.executeQuery();
        stmt.close();
    }

    /**
    *	O método retorna a listagem de todos os Rmas.
    *	@author             Vinicius Serpa
    *	@since 15/12/2008
    *	@version 1
    *	@return             Retorna um List de Rmas
    */
    public List<Rma> getLista(String codEmpresa) throws SQLException, ClassNotFoundException, IOException {
        List<Rma> rmas = new ArrayList<Rma>();
        String sql =
                " SELECT   COD_EMPRESA, " +
                "          NUM_RMA, " +
                "          COD_REPRES, " +
                "          DAT_EMISSAO, " +
                "          NUM_NF, " +
                "          NUM_PEDIDO, " +
                "          NOM_CONTATO, " +
                "          NOM_CLIENTE, " +
                "          END_CLIENTE, " +
                "          COD_CIDADE, " +
                "          COD_CEP, " +
                "          NUM_TELEFONE, " +
                "          COD_TIP_RMA, " +
                "          OBS_TIP_RMA, " +
                "          IES_SITUACAO " +
                " FROM     LOGIX.ALB_RMA " +
                " where    cod_empresa = ? " +
                " ORDER    BY NUM_RMA DESC ";
        PreparedStatement ps = getOraclePreparedStatement(sql);
        ps.setString(1, codEmpresa);
        ResultSet rs = ps.executeQuery();
        while (rs.next()) {
            Rma r = new Rma();
            r.setCodEmpresa(rs.getString("COD_EMPRESA"));
            r.setNumRma(rs.getInt("NUM_RMA"));
            r.setCodRepres(rs.getInt("COD_REPRES"));
            r.setDatEmissao(rs.getString("DAT_EMISSAO"));
            r.setNumNf(rs.getInt("NUM_NF"));
            r.setNumPedido(rs.getInt("NUM_PEDIDO"));
            r.setNomContato(rs.getString("NOM_CONTATO"));
            r.setNomCliente(rs.getString("NOM_CLIENTE"));
            r.setEndCliente(rs.getString("END_CLIENTE"));
            r.setCodCidade(rs.getString("COD_CIDADE"));
            r.setCodCep(rs.getString("COD_CEP"));
            r.setNumTelefone(rs.getString("NUM_TELEFONE"));
            r.setCodTipRma(rs.getInt("COD_TIP_RMA"));
            r.setObsTipRma(rs.getString("OBS_TIP_RMA"));
            r.setIesSituacao(rs.getString("IES_SITUACAO"));
            rmas.add(r);
        }
        rs.close();
        return rmas;
    }


    /**
    *	O método retorna a listagem de todos os RMAs filtrados por Normais ou Finalizados.
    *	@author             Vinicius Serpa
    *	@since 15/12/2008
    *	@version 1
    *   @param filtro       Filtra as RMAs por Normais (N) ou Finalizadas (F)
    *	@return             Retorna um List de RMAs
    */
    public List<Rma> getLista(String filtro, String codEmpresa) throws SQLException, ClassNotFoundException, IOException {
        List<Rma> rmas = new ArrayList<Rma>();
        String sql = "";
        if (filtro.equals("T")) {
            sql =
                " SELECT   COD_EMPRESA, " +
                "          NUM_RMA, " +
                "          COD_REPRES, " +
                "          DAT_EMISSAO, " +
                "          NUM_NF, " +
                "          NUM_PEDIDO, " +
                "          NOM_CONTATO, " +
                "          NOM_CLIENTE, " +
                "          END_CLIENTE, " +
                "          COD_CIDADE, " +
                "          COD_CEP, " +
                "          NUM_TELEFONE, " +
                "          COD_TIP_RMA, " +
                "          OBS_TIP_RMA, " +
                "          IES_SITUACAO " +
                " FROM     LOGIX.ALB_RMA " +
                " where    cod_empresa = ? " +
                " ORDER    BY NUM_RMA DESC ";
        } else {
            sql =
                " SELECT   COD_EMPRESA, " +
                "          NUM_RMA, " +
                "          COD_REPRES, " +
                "          DAT_EMISSAO, " +
                "          NUM_NF, " +
                "          NUM_PEDIDO, " +
                "          NOM_CONTATO, " +
                "          NOM_CLIENTE, " +
                "          END_CLIENTE, " +
                "          COD_CIDADE, " +
                "          COD_CEP, " +
                "          NUM_TELEFONE, " +
                "          COD_TIP_RMA, " +
                "          OBS_TIP_RMA, " +
                "          IES_SITUACAO " +
                " FROM     LOGIX.ALB_RMA " +
                " WHERE    cod_empresa = ? " +
                " and      IES_SITUACAO = ? " +
                " ORDER    BY NUM_RMA DESC ";
        }
        PreparedStatement stmt = getOraclePreparedStatement(sql);
        stmt.setString(1, codEmpresa);
        if (!filtro.equals("T")) stmt.setString(2, filtro);
        ResultSet rs = stmt.executeQuery();
        while (rs.next()) {
            Rma r = new Rma();
            r.setCodEmpresa(rs.getString("COD_EMPRESA"));
            r.setNumRma(rs.getInt("NUM_RMA"));
            r.setCodRepres(rs.getInt("COD_REPRES"));
            r.setDatEmissao(rs.getString("DAT_EMISSAO"));
            r.setNumNf(rs.getInt("NUM_NF"));
            r.setNumPedido(rs.getInt("NUM_PEDIDO"));
            r.setNomContato(rs.getString("NOM_CONTATO"));
            r.setNomCliente(rs.getString("NOM_CLIENTE"));
            r.setEndCliente(rs.getString("END_CLIENTE"));
            r.setCodCidade(rs.getString("COD_CIDADE"));
            r.setCodCep(rs.getString("COD_CEP"));
            r.setNumTelefone(rs.getString("NUM_TELEFONE"));
            r.setCodTipRma(rs.getInt("COD_TIP_RMA"));
            r.setObsTipRma(rs.getString("OBS_TIP_RMA"));
            r.setIesSituacao(rs.getString("IES_SITUACAO"));
            rmas.add(r);
        }
        rs.close();
        stmt.close();
        return rmas;
    }

    /**
    *	O método retorna a listagem de todos os RMAs do Representante filtrados por Normais ou Finalizados.
    *	@author             Vinicius Serpa
    *	@since 06/04/2008
    *	@version 1
    *   @param filtro       Filtra as RMAs por Normais (N) ou Finalizadas (F)
    *   @param codRepres    Código do Representante
    *	@return             Retorna um List de RMAs
    */
    public List<Rma> getLista(String filtro, String codRepres, String codEmpresa) throws SQLException, ClassNotFoundException, IOException {
        List<Rma> rmas = new ArrayList<Rma>();
        String sql = "";
        if (filtro.equals("T")) {
            sql =
                " SELECT   COD_EMPRESA, " +
                "          NUM_RMA, " +
                "          COD_REPRES, " +
                "          DAT_EMISSAO, " +
                "          NUM_NF, " +
                "          NUM_PEDIDO, " +
                "          NOM_CONTATO, " +
                "          NOM_CLIENTE, " +
                "          END_CLIENTE, " +
                "          COD_CIDADE, " +
                "          COD_CEP, " +
                "          NUM_TELEFONE, " +
                "          COD_TIP_RMA, " +
                "          OBS_TIP_RMA, " +
                "          IES_SITUACAO " +
                " FROM     LOGIX.ALB_RMA " +
                " WHERE    COD_REPRES = ? " +
                " and      cod_empresa = ? " +
                " ORDER    BY NUM_RMA DESC ";
        } else {
            sql =
                " SELECT   COD_EMPRESA, " +
                "          NUM_RMA, " +
                "          COD_REPRES, " +
                "          DAT_EMISSAO, " +
                "          NUM_NF, " +
                "          NUM_PEDIDO, " +
                "          NOM_CONTATO, " +
                "          NOM_CLIENTE, " +
                "          END_CLIENTE, " +
                "          COD_CIDADE, " +
                "          COD_CEP, " +
                "          NUM_TELEFONE, " +
                "          COD_TIP_RMA, " +
                "          OBS_TIP_RMA, " +
                "          IES_SITUACAO " +
                " FROM     LOGIX.ALB_RMA " +
                " WHERE    COD_REPRES = ? " +
                " AND      cod_empresa = ? " +
                " and      IES_SITUACAO = ? " +
                " ORDER    BY NUM_RMA DESC ";
        }
        PreparedStatement stmt = getOraclePreparedStatement(sql);
        stmt.setString(1, codRepres);
        stmt.setString(2, codEmpresa);
        if (!filtro.equals("T")) stmt.setString(3, filtro);
        ResultSet rs = stmt.executeQuery();
        while (rs.next()) {
            Rma r = new Rma();
            r.setCodEmpresa(rs.getString("COD_EMPRESA"));
            r.setNumRma(rs.getInt("NUM_RMA"));
            r.setCodRepres(rs.getInt("COD_REPRES"));
            r.setDatEmissao(rs.getString("DAT_EMISSAO"));
            r.setNumNf(rs.getInt("NUM_NF"));
            r.setNumPedido(rs.getInt("NUM_PEDIDO"));
            r.setNomContato(rs.getString("NOM_CONTATO"));
            r.setNomCliente(rs.getString("NOM_CLIENTE"));
            r.setEndCliente(rs.getString("END_CLIENTE"));
            r.setCodCidade(rs.getString("COD_CIDADE"));
            r.setCodCep(rs.getString("COD_CEP"));
            r.setNumTelefone(rs.getString("NUM_TELEFONE"));
            r.setCodTipRma(rs.getInt("COD_TIP_RMA"));
            r.setObsTipRma(rs.getString("OBS_TIP_RMA"));
            r.setIesSituacao(rs.getString("IES_SITUACAO"));
            rmas.add(r);
        }
        rs.close();
        stmt.close();
        return rmas;
    }

    /**
    *	O método retorna um RMA determinado pelo parâmetro.
    *	@author             Vinicius Serpa
    *	@since 15/12/2008
    *	@version 1
    *   @param numRma       Número do RMA que será retornado
    *	@return             Retorna um RMA
    */
    public Rma getRma(int numRma, String codEmpresa) throws SQLException, ClassNotFoundException, IOException {
        List<Rma> rmas = new ArrayList<Rma>(); 
        String sql =
            " SELECT   COD_EMPRESA, " +
            "          NUM_RMA, " +
            "          COD_REPRES, " +
            "          DAT_EMISSAO, " +
            "          NUM_NF, " +
            "          NUM_PEDIDO, " +
            "          NOM_CONTATO, " +
            "          NOM_CLIENTE, " +
            "          END_CLIENTE, " +
            "          COD_CIDADE, " +
            "          COD_CEP, " +
            "          NUM_TELEFONE, " +
            "          COD_TIP_RMA, " +
            "          OBS_TIP_RMA, " +
            "          IES_SITUACAO " +
            " FROM     LOGIX.ALB_RMA " +
            " WHERE    NUM_RMA = ? " +
            " and      cod_empresa = ? " +
            " ORDER    BY NUM_RMA DESC ";    
        PreparedStatement stmt = getOraclePreparedStatement(sql);
        stmt.setInt(1, numRma);
        stmt.setString(2, codEmpresa);
        ResultSet rs = stmt.executeQuery();
        Rma r = new Rma();
        while (rs.next()) {        
            r.setCodEmpresa(rs.getString("COD_EMPRESA"));
            r.setNumRma(rs.getInt("NUM_RMA"));
            r.setCodRepres(rs.getInt("COD_REPRES"));
            r.setDatEmissao(rs.getString("DAT_EMISSAO"));
            r.setNumNf(rs.getInt("NUM_NF"));
            r.setNumPedido(rs.getInt("NUM_PEDIDO"));
            r.setNomContato(rs.getString("NOM_CONTATO"));
            r.setNomCliente(rs.getString("NOM_CLIENTE"));
            r.setEndCliente(rs.getString("END_CLIENTE"));
            r.setCodCidade(rs.getString("COD_CIDADE"));
            r.setCodCep(rs.getString("COD_CEP"));
            r.setNumTelefone(rs.getString("NUM_TELEFONE"));
            r.setCodTipRma(rs.getInt("COD_TIP_RMA"));
            r.setObsTipRma(rs.getString("OBS_TIP_RMA"));
            r.setIesSituacao(rs.getString("IES_SITUACAO"));            
        }
        rs.close();
        stmt.close();
        return r;
    }

}
