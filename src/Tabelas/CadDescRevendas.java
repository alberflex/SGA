/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package Tabelas;

import sistema.Tabela;
import API.sysVariaveis;
import java.util.ArrayList;
import java.util.List;
/**
 *
 * @author tsutilo
 */
public class CadDescRevendas extends Tabela {

    
    public CadDescRevendas() {
        setTabelas("logix.alb_revenda_desc");
        setCampos(new String[]{
            "cod_cliente",
            "desconto",  
        });
        setTipos( new String[] {
            STRING,
            INTEGER,
        });
        
        setVarchar2CharSID(sysVariaveis.getSID());
     
    } 
    
        public String getDesconto(String codCliente) {
        
        String result;
        
        List param = new ArrayList();
        param.add(codCliente);

        CadDescRevendas ie = new CadDescRevendas();
        ie.setCampos(new String[] {"desconto"});
        ie.setTipos(new String[] {STRING});
        ie.setParam(param);
        ie.setWhere("cod_cliente = ?");
        
        if (ie.Buscar()) {
            result = ie.getString("desconto");
        } else {
            result = "";
        }
        
        return result;
    }


}
