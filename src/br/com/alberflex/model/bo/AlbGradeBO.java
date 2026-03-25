package br.com.alberflex.model.bo;

import br.com.alberflex.model.dao.AlbGradeDAO;
import br.com.alberflex.model.dao.ControleGradeDAO;
import br.com.alberflex.model.dto.AlbGrade;
import br.com.alberflex.model.dto.ControleGrade;
import br.com.alberflex.model.dto.Grade;
import br.com.alberflex.model.dto.GrupoGrade;
import br.com.alberflex.model.dto.Item;
import br.com.alberflex.model.dto.ItemGrade;
import java.io.IOException;
import java.sql.SQLException;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;

/**
 * @author Israel Murat Corrêa
 * @since  09/10/2020
 * Classe de negócios, referente à classe ...model.dto.AlbGrade
 */
public class AlbGradeBO {
    
    public List<AlbGrade> buscarGradesAlberflex(Item item, Grade grade) throws ClassNotFoundException, IOException, SQLException {
        
        List<AlbGrade> gradesAlb = new LinkedList<>();
        
        // Listar Grades do Item
        List<ItemGrade> gradesItem = new ItemGradeBO().listarItemPorGrade(item, grade);
        
        // Controle da grade
        if (gradesItem.size() > 0) {
            ControleGrade controlGrade = new ControleGradeDAO().buscarPorGrade(grade);
            
            if (controlGrade != null) {
                
                // Define se a busca das grades será por grupo ou individuais
                List<GrupoGrade> gruposGrade = new LinkedList<>();
                List<ItemGrade> gradesIndividuais = new LinkedList<>();
                gradesItem.forEach((itemGrade) -> {
                    if (itemGrade.getGrupoGrade().getCodGrupoGrade().equals("0")) {
                        gradesIndividuais.add(itemGrade);
                    } else {
                        gruposGrade.add(itemGrade.getGrupoGrade());
                    }
                });
                
                if (!gruposGrade.isEmpty() || !gradesIndividuais.isEmpty()) {
                    // Retorna as grades de acordo com os parâmetros (Grupo ou individual)
                    for (GrupoGrade grupo : gruposGrade) {
                        gradesAlb.addAll(new AlbGradeDAO().listarPorGrupoGrade(controlGrade, grupo));
                    }
                    for (ItemGrade gradeInd : gradesIndividuais) {
                        gradesAlb.add(new AlbGradeDAO().getGradeIndividual(controlGrade, gradeInd));
                    }
                    Collections.sort(gradesAlb);
                }
                
            }
            
        }
        
        return gradesAlb;
        
    }
    
}
