package br.com.alberflex.model.dao;

import API.sysVariaveis;
import br.com.alberflex.dba.DataBase;
import br.com.alberflex.model.dto.Cliente;
import br.com.alberflex.model.dto.CondPgto;
import br.com.alberflex.model.dto.Empresa;
import br.com.alberflex.model.dto.NaturezaOperacao;
import br.com.alberflex.model.dto.Orcamento;
import br.com.alberflex.model.dto.Representante;
import br.com.alberflex.model.enumeracao.TiposVenda;
import java.io.IOException;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.LinkedList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * Classe de persistência, referente à classe ...model.dto.Orcamento
 * @author Israel Murat Corrêa
 * @since  27/10/2020
 */
public class OrcamentoDAO {
    
    public List<Orcamento> listarRevendasPorCliente(Cliente cliente, Orcamento.TiposStatus status) throws Exception {
        
        List<Orcamento> orcamentos = new LinkedList<>();
        PreparedStatement pStmt = null;
        ResultSet rs = null;
        String sql = " SELECT COD_EMPRESA, NUM_PEDIDO AS NUM_ORCAMENTO, COD_CLIENTE, DAT_EMIS_REPRES, COD_NAT_OPER, "
                + "           IES_FINALIDADE, IES_FRETE, COD_CND_PGTO, IDE_STATUS, DAT_DIGITACAO, "
                + "           NUM_LIST_PRECO, COD_REPRES, COD_REPRES_ADIC "
                + "    FROM   FVLECOM.LEC_PED_DIG_MEST "
                + "    WHERE  COD_EMPRESA = ? "
                + "    AND    IES_FINALIDADE = ? "
                + "    AND    COD_CLIENTE = RPad(?, 15) ";
        
        if (status != null) {
            sql += " AND IDE_STATUS = ? ";
        }
                
        try {
            pStmt = DataBase.getOraclePreparedStatement(sql);
            int i = 1;
            pStmt.setString(i++, sysVariaveis.getCodEmpresa());
            pStmt.setInt(i++, TiposVenda.REVENDA.getFinalidade());
            pStmt.setString(i++, cliente.getCodCliente());
            if (status != null) {
                pStmt.setString(i++, status.getAbreviacao());
            }
            rs = pStmt.executeQuery();
            while (rs.next()) {
                Orcamento orcamento = new Orcamento();
                orcamento.setEmpresa(new Empresa(rs.getString("COD_EMPRESA")));
                orcamento.setNumOrcamento(rs.getInt("NUM_ORCAMENTO"));
                orcamento.setCliente(new Cliente(rs.getString("COD_CLIENTE")));
                orcamento.setDataEmisRepres(rs.getDate("DAT_EMIS_REPRES"));
                orcamento.setNaturezaOperacao(new NaturezaOperacao(rs.getInt("COD_NAT_OPER")));
                orcamento.setIesFinalidade(rs.getString("IES_FINALIDADE"));
                orcamento.setIesFrete(rs.getInt("IES_FRETE"));
                orcamento.setCondPgto(new CondPgto(rs.getInt("COD_CND_PGTO")));
                orcamento.setIdeStatus(rs.getString("IDE_STATUS"));
                orcamento.setDataDigitacao(rs.getDate("DAT_DIGITACAO"));
                orcamento.setNumListPreco(rs.getInt("NUM_LIST_PRECO"));
                orcamento.setRepresentante(new Representante(rs.getInt("COD_REPRES")));
                orcamento.setRepresAdicional(new Representante(rs.getInt("COD_REPRES_ADIC")));
                orcamentos.add(orcamento);
            }
        } catch (ClassNotFoundException | IOException | SQLException ex) {
            Logger.getLogger(OrcamentoDAO.class.getName()).log(Level.SEVERE, null, ex);
            throw new Exception("Erro ao buscar dados do orçamento!");
        } finally {
            if (pStmt != null) pStmt.close();
            if (rs != null) rs.close();
        }
        
        return orcamentos;
        
    }

}
