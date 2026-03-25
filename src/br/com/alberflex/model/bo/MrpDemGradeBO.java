package br.com.alberflex.model.bo;

import br.com.alberflex.model.dao.MrpDemGradeDAO;
import br.com.alberflex.model.dto.MrpDemGrade;
import br.com.alberflex.model.dto.Pedido;
import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

/**
 * Classe de negócio, referente à classe ..model.dto.MrpDemGrade
 * @author Israel Murat Corrêa
 * @since 17/11/2020
 */
public class MrpDemGradeBO {
    
    protected final MrpDemGradeDAO daoMrpDemanda;

    public MrpDemGradeBO() {
        daoMrpDemanda = new MrpDemGradeDAO();
    }
    
    public List<MrpDemGrade> listarDemandasPorPedido(Pedido pedido) throws ClassNotFoundException, IOException, SQLException {
        return daoMrpDemanda.listarDemandasPorPedido(pedido);
    }
    
}
