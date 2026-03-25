/*
 * tblItem.java
 *
 * Created on 27 de Novembro de 2006, 16:08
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
public class tblItem extends Tabela {
    
    public tblItem() {
        setTabelas("logix.item");
        setCampos(new String[]{"cod_item", "den_item_reduz"});
        setTipos(new String[]{STRING,STRING});
        setVarchar2CharSID(sysVariaveis.getSID());
    }
    
    public void filtrar(String cod_item, String codEmpresa) {
        List param = new ArrayList();
        param.add(cod_item.toUpperCase());
        param.add(codEmpresa);
        setWhere("trim(cod_item) like trim(?) || '%' and cod_empresa = ? ");
        setParam(param);
    }
    
    public void filtrar(String cod_item, String den_item, String codEmpresa) {
        List param = new ArrayList();
     
        param.add(cod_item.toUpperCase());
        param.add(den_item.toUpperCase());
        param.add(codEmpresa);
        setWhere("trim(cod_item) like trim(?) || '%' and trim(den_item) like trim(?) || '%' and cod_empresa = ? ");
        
        setParam(param);
    }
    
    public String getDescricao(String cod_item, String codEmpresa) {
        List param = new ArrayList();
        param.add(cod_item.toUpperCase());
        param.add(codEmpresa);
        
        tblItem item = new tblItem();
        item.setWhere("trim(cod_item) like trim(?) || '%' and cod_empresa = ? ");

        item.setParam(param);
        
        if ( item.Buscar() ) {
            return item.getString("den_item_reduz");
        } 
        
        return "<não encontrada>";
    }
    
}
