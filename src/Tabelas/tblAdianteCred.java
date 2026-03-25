/*
 * tblAdianteCred.java
 *
 * Created on 24 de Julho de 2006, 13:44
 *
 * To change this template, choose Tools | Template Manager
 * and open the template in the editor.
 */

package Tabelas;

import API.sysVariaveis;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import sistema.Tabela;

/**
 *
 * @author fveloso
 */
public class tblAdianteCred extends Tabela {
    
    public tblAdianteCred() {
        setTabelas("logix.adiant_cred");
        setCampos(new String[]{"sum(val_adiant) as valor"});
        setTipos(new String[]{BIGDECIMAL});
        setVarchar2CharSID(sysVariaveis.getSID());
    }

    public void setTotal() {
        this.setTabelas("logix.adiant_cred");
        this.setCampos(new String[]{"sum(val_adiant) as valor"});
        this.setTipos(new String[]{BIGDECIMAL});
        this.setVarchar2CharSID(sysVariaveis.getSID());
    }

    
    public BigDecimal getValor( String cliente, int pedido, String codEmpresa) {
        tblAdianteCred adt = new tblAdianteCred();
        adt.setWhere("cod_cliente = ? and num_pedido = ? and cod_empresa = ? ");
        
        List lstAdt = new ArrayList();
        lstAdt.add(cliente);
        lstAdt.add( (new Integer(pedido)).toString() );
        lstAdt.add(codEmpresa);
        
        adt.setParam(lstAdt);
        BigDecimal result = new BigDecimal(0);
        if ( adt.Buscar() ) {
            result = adt.getBigDecimal("valor");
            if ( result == null )
                result = new BigDecimal(0);
        }
        return result;
    }
    
}
