/*
 * tblRepresFrete.java
 *
 * Created on 31 de Julho de 2006, 14:22
 *
 * To change this template, choose Tools | Template Manager
 * and open the template in the editor.
 */

package Tabelas;

import API.sysVariaveis;
import java.util.ArrayList;
import java.util.List;
import sistema.Tabela;

public class tblRepresFrete extends Tabela {
    
    /** Creates a new instance of tblRepresFrete */
    public tblRepresFrete() {
        setTabelas("logix.alb_repres_frete r");
        setCampos(new String[]{"r.cod_repres", "r.perc_frete", "r.cod_cidade", "r.ies_padrao"});
        setTipos(new String[]{INTEGER, BIGDECIMAL, STRING, STRING});
        setOrder("r.cod_repres, r.ies_padrao, r.cod_cidade");
        setVarchar2CharSID(sysVariaveis.getSID());
    }
    
    public void setCompleto(boolean com_descricao) {
        if ( com_descricao ) {
            setTabelas("logix.alb_repres_frete r, logix.cidades c");
            setCampos(new String[]{"r.cod_repres", "r.perc_frete", "r.cod_cidade", "r.ies_padrao", "c.den_cidade", "c.cod_uni_feder"});
            setTipos(new String[]{INTEGER, BIGDECIMAL, STRING, STRING, STRING, STRING});
            setWhereFix("r.cod_cidade = c.cod_cidade(+)");
            setOrder("r.cod_repres, r.ies_padrao, c.den_cidade");
        } else {
            setTabelas("logix.alb_repres_frete r");
            setCampos(new String[]{"r.cod_repres", "r.perc_frete", "r.cod_cidade", "r.ies_padrao"});
            setTipos(new String[]{INTEGER, BIGDECIMAL, STRING, STRING});
            setOrder("r.cod_repres, r.ies_padrao, r.cod_cidade");
        }
    }
    
    public void Filtrar ( String cod_repres, String frete, String cidade ) {
        
        String tipo = " ";
        String where = " ";
        List paramCidade = new ArrayList();
        
        if ( cod_repres != null ) {
            if ( cod_repres.trim().length() > 0 ) {
                where = where.trim() + tipo.trim() + " r.cod_repres = ?";
                paramCidade.add( new Integer(cod_repres) );
                tipo = " and";
            }
        }
        
        if ( frete != null ) {
            if ( frete.trim().length() > 0 ) {
                where = where.trim() + tipo + " r.perc_frete = ?";
                paramCidade.add( new java.math.BigDecimal(frete) );
                tipo = " and";
            }
        }

        if ( cidade != null ) {
            if ( cidade.trim().length() > 0 ) {
                where = where.trim() + tipo + " r.cod_cidade = ?";
                paramCidade.add(cidade.trim());
                tipo = " and";
            }
        }

        if ( where.trim().length() > 0 ) {
            setWhere(where);
            setParam(paramCidade);
        }
        
        
    }
    
    
}
