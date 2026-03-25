package br.com.alberflex.model.bo;

import br.com.alberflex.model.dao.ItemSupDAO;
import br.com.alberflex.model.dto.Item;
import br.com.alberflex.model.dto.ItemSup;
import java.io.IOException;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * Classe de negócio, referente à classe ..model.dto.ItemSup
 * @author Israel Murat Corrêa
 * @since 03/11/2020
 */
public class ItemSupBO extends ItemBO {
    
    public ItemSup buscarItemSup(Item item) throws ClassNotFoundException, IOException, SQLException {
        try {
            return new ItemSupDAO().buscarItemSup(new ItemSup(item.getEmpresa(), item.getCodItem()));
        } catch (ClassNotFoundException | IOException | SQLException ex) {
            Logger.getLogger(ItemSupBO.class.getName()).log(Level.SEVERE, null, ex);
            throw ex;
        }
    }
    
}
