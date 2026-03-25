package br.com.alberflex.model.bo;

import br.com.alberflex.model.dao.PedidoDAO;
import br.com.alberflex.model.dto.Cliente;
import br.com.alberflex.model.dto.Pedido;
import java.util.List;

/**
 * Classe de negócio, referente à classe ...model.dto.Pedido
 * @author Israel Murat Corrêa
 * @since  27/10/2020
 */
public class PedidoBO {
    
    public List<Pedido> listarRevendasPorCliente(Cliente cliente) throws Exception {
        return new PedidoDAO().listarRevendasPorCliente(cliente, PedidoDAO.NAO_FATURADOS);
    }
    
}
