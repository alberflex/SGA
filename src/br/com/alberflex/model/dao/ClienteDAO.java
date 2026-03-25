package br.com.alberflex.model.dao;

import br.com.alberflex.dba.DataBase;
import br.com.alberflex.model.dto.Cidade;
import br.com.alberflex.model.dto.Cliente;
import java.io.IOException;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * Classe de persistência, referente à classe ...model.dto.Cliente
 * @author Israel Murat Corrêa
 * @since  29/10/2020
 */
public class ClienteDAO {
    
    /**
     * @param dtoCliente - dados do cliente
     * @param situacao - situação de acordo com a enum Cliente.SituacoesCliente. Null para todas situações.
     * @return - Dados do cliente ou null se cliente não encontrado.
     * @throws java.lang.Exception
     */
    public Cliente buscarCliente(Cliente dtoCliente, Cliente.SituacoesCliente situacao) throws Exception {
        
        Cliente cliente = null;
        PreparedStatement pStmt = null;
        ResultSet rs = null;
        String sql = " SELECT COD_CLIENTE, COD_CLASS, NOM_CLIENTE, END_CLIENTE, DEN_BAIRRO, " 
                + "           COD_CIDADE, COD_CEP, NUM_CAIXA_POSTAL, NUM_TELEFONE, " 
                + "           NUM_CGC_CPF, INS_ESTADUAL, IES_SITUACAO "
                + "    FROM   LOGIX.CLIENTES "
                + "    WHERE  COD_CLIENTE = ? ";
        if (situacao != null) {
            sql += " AND IES_SITUACAO = ? ";
        }
        
        try {
            pStmt = DataBase.getOraclePreparedStatement(sql);
            int i = 1;
            pStmt.setString(i++, dtoCliente.getCodCliente());
            if (situacao != null) {
                pStmt.setString(i++, situacao.getAbrev());
            }
            rs = pStmt.executeQuery();
            if (rs.next()) {
                cliente = new Cliente(rs.getString("COD_CLIENTE"), rs.getString("NOM_CLIENTE").trim());
                cliente.setCodClass(rs.getString("COD_CLASS"));
                cliente.setEndCliente(rs.getString("END_CLIENTE"));
                cliente.setDenBairro(rs.getString("DEN_BAIRRO"));
                cliente.setCidade(new Cidade(rs.getString("COD_CIDADE")));
                cliente.setCodCep(rs.getString("COD_CEP"));
                cliente.setNumCaixaPostal(rs.getString("NUM_CAIXA_POSTAL"));
                cliente.setNumTelefone(rs.getString("NUM_TELEFONE"));
                cliente.setNumCgcCpf(rs.getString("NUM_CGC_CPF"));
                cliente.setInsEstadual(rs.getString("INS_ESTADUAL"));
                cliente.setIesSituacao(rs.getString("IES_SITUACAO"));
            }
        } catch (ClassNotFoundException | IOException | SQLException ex) {
            Logger.getLogger(ClienteDAO.class.getName()).log(Level.SEVERE, null, ex);
            throw new Exception("Erro ao buscar dados do cliente: " + ex.getMessage());
        } finally {
            if (pStmt != null) pStmt.close();
            if (rs != null) rs.close();
        }
        
        return cliente;
        
    }
    
}
