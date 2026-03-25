/*
 * tblUF.java
 *
 * Created on 31 de Julho de 2006, 10:49
 *
 * To change this template, choose Tools | Template Manager
 * and open the template in the editor.
 */

package Tabelas;

import sistema.Tabela;

/**
 *
 * @author fveloso
 */
public class tblUF extends Tabela {
    
    /** Creates a new instance of tblUF */
    public tblUF() {
        setTabelas("logix.uni_feder");
        setCampos(new String[]{"cod_uni_feder","den_uni_feder"});
        setTipos(new String[]{STRING, STRING});
        setOrder("cod_uni_feder");
    }
    
}
