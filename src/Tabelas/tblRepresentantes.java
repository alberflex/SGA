/*
 * tblRepresentantes.java
 *
 * Created on 31 de Julho de 2006, 10:38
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
public class tblRepresentantes extends Tabela {
    
    /** Creates a new instance of tblRepresentantes */
    public tblRepresentantes() {
        setTabelas("logix.representante");
        setCampos(new String[]{"cod_repres", "raz_social"});
        setTipos(new String[]{STRING, STRING});
        setOrder("cod_repres");
        setVarchar2CharSID(sysVariaveis.getSID());
    }
    
    public void Filtrar( String cod_repres ) {
        this.setWhere("cod_repres = ?");
        
        List paramRepres = new ArrayList();
        paramRepres.add(cod_repres);
        
        this.setParam(paramRepres);
    }
    
    
}
