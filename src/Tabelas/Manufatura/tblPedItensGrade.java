/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package Tabelas.Manufatura;

import API.sysVariaveis;
import java.util.ArrayList;
import java.util.List;
import sistema.Tabela;

/**
 *
 * @author cmestre
 */
public class tblPedItensGrade extends Tabela {

    public tblPedItensGrade() {
        setTabelas("logix.ped_itens pi, logix.ped_itens_grade pig, logix.item i ");
        setCampos(new String[]{"pi.cod_empresa", "pi.num_pedido", "pi.cod_item", "Nvl(pig.cod_grade_1, ' ') AS cod_grade_1", "Nvl(pig.cod_grade_2, ' ') AS cod_grade_2", "Nvl(pig.cod_grade_3, ' ') AS cod_grade_3", "Nvl(pig.cod_grade_4, ' ') AS cod_grade_4", "Nvl(pig.cod_grade_5, ' ') AS cod_grade_5", "pi.qtd_pecas_solic", "pi.qtd_pecas_cancel", "i.den_item"});
        setTipos(new String[]{STRING, INTEGER, STRING, STRING, STRING, STRING, STRING, STRING, INTEGER, INTEGER, STRING});
        setWhereFix("i.cod_empresa = pi.cod_empresa and i.cod_item = pi.cod_item and pi.cod_empresa = pig.cod_empresa(+) AND pi.num_pedido = pig.num_pedido(+) AND pi.cod_item = pig.cod_item(+) AND pi.num_sequencia = pig.num_sequencia(+) ");
        setVarchar2CharSID(sysVariaveis.getSID());
    }

    public void Filtrar(String num_pedidoInicial, String num_pedidoFinal, String codEmpresa) {
        List param = new ArrayList();
        param.add(num_pedidoInicial);
        param.add(num_pedidoFinal);
        param.add(codEmpresa);
        setWhere("pi.num_pedido between ? and ? and pi.cod_empresa = ? ");
        setParam(param);
    }

    public void FiltrarData(String dataInicial, String dataFinal, String codEmpresa) {
        List param = new ArrayList();
        param.add(dataInicial);
        param.add(dataFinal);
        param.add(codEmpresa);
        setWhere("pi.prz_entrega between ? and ? and pi.cod_empresa = ? ");
        setParam(param);
    }

    public void FiltrarPedidoData(String dataInicial, String dataFinal, String num_pedidoInicial, String num_pedidoFinal, String codEmpresa) {
        List param = new ArrayList();
        param.add(num_pedidoInicial);
        param.add(num_pedidoFinal);
        param.add(codEmpresa);
        param.add(dataInicial);
        param.add(dataFinal);
        setWhere( "pi.num_pedido between ? and ? "
                + "and pi.cod_empresa = ? "
                + "and pi.prz_entrega between ? and ? ");
        setParam(param);
    }
    
    
    public void FiltrarItemMan(String num_pedido, String codEmpresa) {
        List param = new ArrayList();
        param.add(num_pedido);
        param.add(codEmpresa);
        setTabelas("logix.ped_itens pi, logix.ped_itens_grade pig, logix.item i, logix.item_man im");
        setWhereFix("i.cod_empresa = pi.cod_empresa and i.cod_item = pi.cod_item and pi.cod_empresa = pig.cod_empresa(+) AND pi.num_pedido = pig.num_pedido(+) AND pi.cod_item = pig.cod_item(+) AND pi.num_sequencia = pig.num_sequencia(+) AND pi.cod_empresa = im.cod_empresa AND pi.cod_item = im.cod_item AND im.ies_planejamento <> 9");
        setWhere("pi.num_pedido = ? and pi.cod_empresa = ? ");
        setParam(param);
    }
}
