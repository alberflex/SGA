/*
 * tblNFDuplicata.java
 *
 * Created on 5 de Setembro de 2006, 16:31
 *
 * To change this template, choose Tools | Template Manager
 * and open the template in the editor.
 */

package Tabelas;

import API.sysVariaveis;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import sistema.Tabela;
import util.Data;

/**
 *
 * @author fveloso
 */
public class tblNFDuplicata extends Tabela {
    
    /** Creates a new instance of tblNFDuplicata */
    public tblNFDuplicata() {
        setTabelas("logix.nf_duplicata");
        setCampos(new String[]{ "cod_empresa",
                                "num_nff",
                                "num_duplicata",
                                "dig_duplicata",
                                "pct_desc_financ",
                                "val_duplic",
                                "dat_vencto_sd",
                                "dat_vencto_cd",
                                "cod_moeda"
        });
        setTipos(new String[]{  STRING,
                                INTEGER,
                                INTEGER,
                                INTEGER,
                                BIGDECIMAL,
                                BIGDECIMAL,
                                DATE,
                                DATE,
                                INTEGER
        });
        setVarchar2CharSID(sysVariaveis.getSID());
    }

    public boolean Incluir(int pedido, int lote, int parcela, BigDecimal valor, long vencimento) {
        boolean ok = true;
        Date data = new Date();
        data.setTime(vencimento);
        
        tblNFDuplicata dupl = new tblNFDuplicata();
        dupl.setAutoCommit(false);
        
        List param = new ArrayList();
        param.add( "01" );
        param.add( pedido );
        param.add( pedido );
        param.add( parcela );
        param.add( new BigDecimal(0) );
        param.add( valor );
        param.add( (new Data()).getDate2SQLDate(data) );
        data = null;
        param.add( data );
        param.add( 0 );
        
        dupl.setParam(param);
        
        if ( dupl.Insert() != 1 ) {
            dupl.rollback();
            ok = false;
        }
        return ok;
    }

}
