package br.com.alberflex.model.bo;

import br.com.alberflex.model.dao.PedidoBatchDAO;
import br.com.alberflex.model.dto.Cliente;
import br.com.alberflex.model.dto.PedidoBatch;
import java.util.List;

/**
 * Classe de negócio, referente à classe ...model.dto.PedidoBatch
 * @author Israel Murat Corrêa
 * @since  27/10/2020
 */
public class PedidoBatchBO {
    
    public List<PedidoBatch> listarRevendasPorCliente(Cliente cliente) throws Exception {
        return new PedidoBatchDAO().listarRevendasPorCliente(cliente);
    }
    
}
