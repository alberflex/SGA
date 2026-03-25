/*
 * tblTabelaPrecoHist.java
 *
 * Created on 24 de Julho de 2006, 08:56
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
public class tblTabelaPrecoHist extends Tabela {
    
    /** Creates a new instance of tblTabelaPrecoHist */
    public tblTabelaPrecoHist() {
        setTabelas("logix.alb_tabela_preco_log");
        setCampos(new String[]{"data","usuario", "descricao"});
        setTipos(new String[]{TIMESTAMP, STRING, STRING});
        setOrder("item, data");
        setVarchar2CharSID(sysVariaveis.getSID());
    }
    
    public void Filtar(String cod_item) {
        this.setTabelas("logix.alb_tabela_preco_log");
        this.setCampos(new String[]{"data","usuario", "descricao"});
        this.setTipos(new String[]{TIMESTAMP, STRING, STRING});
        this.setOrder("item, data");
        this.setWhere("item = ?");
        
        List paramHist = new ArrayList();
        paramHist.add(cod_item);
        
        this.setParam(paramHist);
    }
    
}
