/*
 * tblNat_Operacao.java
 *
 * Created on 1 de Fevereiro de 2007, 10:54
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
public class tblNat_Operacao extends Tabela {
    
    public tblNat_Operacao() {
        this.setTabelas("logix.nat_operacao");
        this.setCampos(new String[] {"ies_tip_controle"});
        this.setTipos(new String[] {STRING});
        this.setVarchar2CharSID(sysVariaveis.getSID());
    }
    
    public boolean Buscar(int CodNatOper) {
       List Param = new ArrayList();
       Param.add(CodNatOper);
       this.setWhere("cod_nat_oper = ?");
       this.setParam(Param);
       return this.Buscar();
   }
    
}
