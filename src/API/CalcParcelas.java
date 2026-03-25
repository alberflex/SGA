/*
 * CalcParcelas.java
 *
 * Created on 5 de Setembro de 2006, 16:45
 *
 * To change this template, choose Tools | Template Manager
 * and open the template in the editor.
 */

package API;

import Tabelas.tblComissaoControle;
import Tabelas.tblCondPgto;
import Tabelas.tblPedidosItens;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import util.Data;
import util.FormatarNumero;

/**
 *
 * @author fveloso
 */
public class CalcParcelas {
    
    //private String codEmpresa = (new sysVariaveis()).getCodEmpresa();

    /** Creates a new instance of CalcParcelas */
    public CalcParcelas() {
    }
    
    public List getParcelas(int pedido, String codEmpresa) {
        tblComissaoControle comisctrl = new tblComissaoControle();
        tblComissaoControle controle = new tblComissaoControle();
        tblPedidosItens peditens = new tblPedidosItens();
        tblCondPgto condpgto = new tblCondPgto();
        
        Data data = new Data();
        FormatarNumero fmt = new FormatarNumero();
        List parcelas = new ArrayList();

        peditens.Filtrar(pedido, codEmpresa);
        peditens.Buscar();
        
        comisctrl.Filtrar(pedido, codEmpresa);
        comisctrl.Buscar();
        
        condpgto.Filtrar( peditens.getInt("cod_cnd_pgto") );
        condpgto.Buscar();
        
        parcelas.clear();
        
        if ( controle.getCalculado(pedido, codEmpresa) ) {   //  Pedido não estiver Aprovado
            data.setData( peditens.getTimestamp("dat_emis_repres") );

            BigDecimal saldo = new BigDecimal(0);
            BigDecimal merc = new BigDecimal(0); //Controla Valor Liquido (base comissão)
            for ( int d=0; d<condpgto.getRows(); d++) {
                BigDecimal valor = new BigDecimal(0);
                valor = comisctrl.getBigDecimal("vr_ped_venda").multiply(condpgto.getBigDecimal("pct_valor_liquido")).divide(new BigDecimal(100));

                BigDecimal valorliq = new BigDecimal(0);
                valorliq = comisctrl.getBigDecimal("vr_ped_venda").subtract(comisctrl.getBigDecimal("vr_ped_ipi")).multiply(condpgto.getBigDecimal("pct_valor_liquido")).divide(new BigDecimal(100));

                // Arrendondar casas decimais
                valor = (new BigDecimal(valor.multiply(new BigDecimal(100)).intValue())).divide(new BigDecimal(100));
                valorliq = (new BigDecimal(valorliq.multiply(new BigDecimal(100)).intValue())).divide(new BigDecimal(100));
                
                // Vencimento da Parcela
                parcelas.add(data.getSomaDias(data.getDate(), condpgto.getInt("qtd_dias_sd")).getTime());

                // Calcula Saldo de Parcelas
                if ( d == (condpgto.getRows()-1) ) {
                    saldo = comisctrl.getBigDecimal("vr_ped_venda").subtract(saldo);
                    merc = comisctrl.getBigDecimal("vr_ped_venda").subtract(merc).subtract(comisctrl.getBigDecimal("vr_ped_ipi"));
                    parcelas.add(saldo);
                    parcelas.add(merc);
                } else {
                    saldo = saldo.add(valor);
                    merc = merc.add(valorliq);
                    parcelas.add(valor);
                    parcelas.add(valorliq);
                }
                condpgto.Proximo();
            }
        }
        return parcelas;
    }
    
}
