package br.com.alberflex.model.bo;

import br.com.alberflex.model.dao.VdpEstrutGradeDAO;
import br.com.alberflex.model.dto.Item;
import br.com.alberflex.model.dto.VdpEstrutGrade;
import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

/**
 * Classe de negócios, referente à classe ...model.dto.VdpEstrutGrade
 * @author Israel Murat Corrêa
 * @since  12/11/2020
 */
public class VdpEstrutGradeBO {
    
    public List<VdpEstrutGrade> listarEstruturaVDPPorItem(Item item) throws ClassNotFoundException, IOException, SQLException {
        return new VdpEstrutGradeDAO().listarEstruturaVDP(item);
    }
    
}