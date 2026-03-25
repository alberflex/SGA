/*
 * tblClientes.java
 *
 * Created on 6 de Março de 2007, 08:17
 *
 */

package Tabelas;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import sistema.Tabela;
import util.Data;
import util.FormatarNumero;
/**
 *
 * @author cmestre
 */
public class tblClientes extends Tabela {
    
    public tblClientes() {
        setTabelas("logix.clientes");
        setCampos(
            new String[] {
                "nom_cliente",
                "cod_cidade"
                }
            );
        setTipos(
            new String[] {
                STRING,
                STRING
            }
        );
    }
       
    public void Filtrar(String cod_cliente) {
        List param = new ArrayList();
        param.add(cod_cliente);
        setWhere("cod_cliente = ?");
        setParam(param);
    }
}
