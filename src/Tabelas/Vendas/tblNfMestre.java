/*
 * tblNfMestre.java
 *
 * Created on 5 de Março de 2007, 09:51
 */

package Tabelas.Vendas;

import java.util.ArrayList;
import java.util.List;
import sistema.Tabela;

/**
 *
 * @author cmestre
 */
public class tblNfMestre extends Tabela {
    
    public tblNfMestre() {
        setTabelas("logix.nf_mestre");
        setCampos(
            new String[] {
                "dat_emissao",
                "val_tot_nff",
                "val_tot_ipi",
                "cod_cliente"
                }
            );
        setTipos(
            new String[] {
                TIMESTAMP,
                BIGDECIMAL,
                BIGDECIMAL,
                STRING
            }
        );
    }
    
    public void Filtrar(int num_nff, String codEmpresa) {
        List param = new ArrayList();
        param.add(num_nff);
        param.add(codEmpresa);
        setWhere("num_nff = ? and cod_empresa = ?");
        setParam(param);
    }
    
}
