/*
 * tblCondPgto.java
 *
 * Created on 24 de Julho de 2006, 13:56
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
public class tblCondPgto extends Tabela {
    
    /** Creates a new instance of tblCondPgto */
    public tblCondPgto() {
        setTabelas("logix.cond_pgto p, logix.cond_pgto_item i");
        setCampos(new String[]{"p.cod_cnd_pgto", "p.den_cnd_pgto", "p.ies_emite_dupl", "i.sequencia", "i.qtd_dias_sd", "i.pct_valor_liquido"});
        setTipos(new String[]{INTEGER, STRING, STRING, INTEGER, INTEGER, BIGDECIMAL});
        setWhereFix("p.cod_cnd_pgto = i.cod_cnd_pgto");
        setOrder("p.cod_cnd_pgto, i.sequencia");
        setVarchar2CharSID(sysVariaveis.getSID());
    }
    
    public void Filtrar( int cod_cnd_pgto ) {
        this.setWhere("p.cod_cnd_pgto = ?");
        
        List lstCnd = new ArrayList();
        lstCnd.add(cod_cnd_pgto);
        
        this.setParam(lstCnd);
    }
    
}
