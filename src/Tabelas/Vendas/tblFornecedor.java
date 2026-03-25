/*
 * tblFornecedor.java
 *
 * Created on 1 de Fevereiro de 2007, 10:53
 *
 */

package Tabelas.Vendas;

import API.sysVariaveis;
import java.util.ArrayList;
import java.util.List;
import sistema.Tabela;

/**
 *
 * @author cmestre
 */
public class tblFornecedor extends Tabela {
    
   public tblFornecedor() {
        this.setTabelas("logix.fornecedor");
        this.setCampos(new String[] {"num_cgc_cpf"});
        this.setTipos(new String[] {STRING});
        this.setVarchar2CharSID(sysVariaveis.getSID());
    }
    
   public boolean Buscar(String Cgc) {
       List Param = new ArrayList();
       Param.add(Cgc);
       this.setWhere("num_cgc_cpf = ?");
       this.setParam(Param);
       return this.Buscar();
   }
   
}
