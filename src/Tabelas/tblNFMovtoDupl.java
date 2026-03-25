/*
 * tblNFMovtoDupl.java
 *
 * Created on 5 de Setembro de 2006, 15:31
 *
 * To change this template, choose Tools | Template Manager
 * and open the template in the editor.
 */

package Tabelas;

import API.sysVariaveis;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import sistema.Tabela;
import util.Data;

/**
 *
 * @author fveloso
 */
public class tblNFMovtoDupl extends Tabela {
    
    /** Creates a new instance of tblNFMovtoDupl */
    public tblNFMovtoDupl() {
        setTabelas("logix.nf_movto_dupl");
        setCampos(new String[]{"cod_empresa", "num_nff", "dat_operacao", "ies_operacao", "num_lote"});
        setTipos(new String[]{STRING, INTEGER, DATE, STRING, INTEGER});
        setVarchar2CharSID(sysVariaveis.getSID());
    }
    
    public boolean Incluir(int pedido, int lote) {
        boolean ok = true;
        
        tblNFMovtoDupl dupl = new tblNFMovtoDupl();
        dupl.setAutoCommit(false);
        
        List param = new ArrayList();
        param.add( "01" );
        param.add( pedido );
        param.add( (new Data()).getDate2SQLDate(new Date()) );
        param.add( "I" );
        param.add( lote );
        
        dupl.setParam( param );
        
        if ( dupl.Insert() != 1 ) {
            dupl.rollback();
            ok = false;
        }
        return ok;
    }
}
