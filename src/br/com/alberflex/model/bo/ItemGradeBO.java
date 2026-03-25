/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package br.com.alberflex.model.bo;

import br.com.alberflex.model.dao.ItemGradeDAO;
import br.com.alberflex.model.dto.Grade;
import br.com.alberflex.model.dto.Item;
import br.com.alberflex.model.dto.ItemGrade;
import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

/**
 * @author Israel Murat Corrêa
 * @since  09/10/2020
 * Classe de negócios, referente à classe ...model.dto.ItemGrade
 */
public class ItemGradeBO extends ItemBO {
    
    public List<ItemGrade> listarItemPorGrade(Item item, Grade grade) throws ClassNotFoundException, IOException, SQLException {
        ItemGrade itemGrade = new ItemGrade(item.getEmpresa(), item.getCodItem(), grade);
        return new ItemGradeDAO().listarItemPorGrade(itemGrade);
    }
    
}
