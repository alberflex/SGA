/*
 * tblADocumCapa.java
 *
 * Created on 5 de Setembro de 2006, 16:24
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
public class tblADocumCapa extends Tabela {
    
    /** Creates a new instance of tblADocumCapa */
    public tblADocumCapa() {
        setTabelas("logix.adocum_capa");
        setCampos(new String[]{"cod_empresa","num_lote","ies_orig_lote","ies_tip_docum","ies_situa_lote"});
        setTipos(new String[]{STRING,INTEGER,STRING,STRING,STRING});
        setVarchar2CharSID(sysVariaveis.getSID());
    }
    
    public boolean Incluir(int lote, String codEmpresa) {
        boolean ok = true;
        
        tblADocumCapa capa = new tblADocumCapa();
        capa.setAutoCommit(false);
        
        List param = new ArrayList();
        param.add( codEmpresa );
        param.add( lote );
        param.add( "M" );
        param.add( "DP" );
        param.add( "N" );
        
        capa.setParam( param );
        
        if ( capa.Insert() != 1 ) {
            capa.rollback();
            ok = false;
        }
        return ok;
    }
}
