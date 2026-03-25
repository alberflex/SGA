package br.com.alberflex.model.bo;

import br.com.alberflex.model.dao.ClienteDAO;
import br.com.alberflex.model.dto.Cliente;

/**
 * Classe de negócio, referente à classe ...model.dto.Cliente
 * @author Israel Murat Corrêa
 * @since  29/10/2020
 */
public class ClienteBO {
    
    public Cliente buscarClienteAtivo(Cliente cliente) throws Exception {
        // Retorna cliente ativo
        return new ClienteDAO().buscarCliente(cliente, Cliente.SituacoesCliente.ATIVO);
    }
    
}
