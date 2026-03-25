package br.com.alberflex.model.bo;

import br.com.alberflex.model.dao.EstoqueDAO;
import br.com.alberflex.dba.DataBase;
import br.com.alberflex.model.dto.Estoque;
import br.com.alberflex.model.dto.Item;
import java.io.IOException;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * @author icorrea
 * @since 28/01/2020
 * @version 1.0
 */
public class EstoqueBO {

    private String erros = "";
    private final Connection con = DataBase.getConexao();
    private EstoqueDAO daoEstoque;
    private Estoque estoque;

    public EstoqueBO() {
        try {
            daoEstoque = new EstoqueDAO();
        } catch (SQLException ex) {
            erros = " - " + ex.getMessage();
            Logger.getLogger(EstoqueBO.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    
    public boolean cadastrarEstoque() {
        try {
            if (!daoEstoque.inserirEstoque(con, estoque)) {
                erros += " - Erro ao inserir na tabela ESTOQUE!\n";
            }
        } catch (SQLException ex) {
            erros = " - " + ex.getMessage();
            Logger.getLogger(EstoqueBO.class.getName()).log(Level.SEVERE, null, ex);
        } catch (Throwable ex) {
            erros = " - " + ex.getMessage();
            Logger.getLogger(EstoqueBO.class.getName()).log(Level.SEVERE, null, ex);
        }
        boolean cadastrado = (erros.trim().isEmpty());
        return cadastrado;
    }
    
    public Estoque buscarEstoque(Item item) throws ClassNotFoundException, IOException, SQLException {
        Estoque buscaEstoque = new Estoque(item.getEmpresa(), item);
        try {
            return daoEstoque.buscarEstoque(buscaEstoque);
        } catch (ClassNotFoundException | IOException | SQLException ex) {
            Logger.getLogger(EstoqueBO.class.getName()).log(Level.SEVERE, null, ex);
            throw ex;
        }
    }

    public void setEstoque(Estoque estoque) {
        this.estoque = estoque;
    }

    public String getErros() {
        return erros;
    }
    
}
