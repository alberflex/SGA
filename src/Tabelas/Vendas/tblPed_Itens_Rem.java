/*
 * tblPed_Itens_Rem.java
 *
 * Created on 5 de Fevereiro de 2007, 14:38
 *
 * To change this template, choose Tools | Template Manager
 * and open the template in the editor.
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
public class tblPed_Itens_Rem extends Tabela {
    
    public tblPed_Itens_Rem() {
        this.setTabelas("logix.ped_itens_rem pir, logix.ped_itens pi");
        this.setCampos(new String[] {"pi.num_pedido", "pir.cod_motivo_remessa"});
        this.setTipos(new String[] {STRING, STRING});
        this.setVarchar2CharSID(sysVariaveis.getSID());
    }
    
   public boolean Buscar(String num_pedido, String codEmpresa) {
       List Param = new ArrayList();
       Param.add(num_pedido);
       Param.add(codEmpresa);
       this.setWhere("num_pedido = ? and cod_empresa = ?");
       this.setParam(Param);
       return this.Buscar();
   }
   
   public boolean FiltrarMotivoRemessa(String num_pedido, String codEmpresa) {
       List Param = new ArrayList();
       Param.add(num_pedido);
       Param.add(codEmpresa);
       this.setWhere("pi.num_pedido = ? " +
                     " and pi.cod_empresa = ? " +
                     " and pi.num_pedido = pir.num_pedido(+) " +
                     " and pi.num_sequencia = pir.num_sequencia(+) " +
                     " and (pir.cod_motivo_remessa = ' ' or pir.cod_motivo_remessa is null) "
                    );
       this.setParam(Param);
       return this.Buscar();
   }
   
}
