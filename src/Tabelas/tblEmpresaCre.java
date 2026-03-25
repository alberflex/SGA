/*
 * tblEmpresaCre.java
 *
 * Created on 5 de Setembro de 2006, 14:23
 *
 * To change this template, choose Tools | Template Manager
 * and open the template in the editor.
 */

package Tabelas;

import API.sysVariaveis;
import java.util.ArrayList;
import java.util.List;
import sistema.Tabela;

/**
 *
 * @author fveloso
 */
public class tblEmpresaCre extends Tabela {
    
    /** Creates a new instance of tblEmpresaCre */
    public tblEmpresaCre() {
        setTabelas("logix.empresa_cre");
        setCampos(new String[]{"num_lote_docum"});
        setTipos(new String[]{INTEGER});
        setVarchar2CharSID(sysVariaveis.getSID());
    }
    
    public int getNumProxDocum() {
        tblEmpresaCre empcre = new tblEmpresaCre();

        empcre.setAutoCommit(false);
        
        List param = new ArrayList();
        
        empcre.Buscar();
        int numdocum = empcre.getInt("num_lote_docum") + 1;
        
        param.add(numdocum);
        
        empcre.setParam(param);
        if ( empcre.Update() != 1 ) {
            empcre.rollback();
            numdocum = 0;
        }
        
        return numdocum;
                
    }
}
