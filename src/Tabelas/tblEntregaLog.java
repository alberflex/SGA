/*
 * tblEntregaLog.java
 *
 * Created on 22 de Agosto de 2006, 11:33
 *
 * To change this template, choose Tools | Template Manager
 * and open the template in the editor.
 */

package Tabelas;

import API.sysVariaveis;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import sistema.Tabela;
import util.Data;

/**
 *
 * @author fveloso
 */
public class tblEntregaLog extends Tabela {
    
    public tblEntregaLog() {
        setTabelas("logix.alb_pedido_entrega_log");
        setCampos(new String[]{"cod_empresa","num_pedido","dat_alteracao","cod_usuario","dat_anterior","dat_nova","cod_tipo"});
        setTipos(new String[]{STRING, INTEGER, TIMESTAMP, STRING, TIMESTAMP, TIMESTAMP, STRING});
    }
    
    public void setLog( String codEmpresa, int num_pedido, Timestamp data_anterior, String data_nova, String tipo) {
        List lstparam = new ArrayList();
        lstparam.add(codEmpresa);
        lstparam.add(num_pedido);
        lstparam.add(new Timestamp((new Date()).getTime()));
        lstparam.add(sysVariaveis.getUser());
        lstparam.add((new Data()).getDateSQL((new Data()).getData(data_anterior.getTime(), "dd/MM/yyyy"), "dd/MM/yyyy"));
        lstparam.add((new Data()).getDateSQL(data_nova, "dd/MM/yyyy"));
        lstparam.add(tipo);
        
        tblEntregaLog tmpTab = new tblEntregaLog();
        tmpTab.setParam(lstparam);
        tmpTab.setAutoCommit(false);
        
        if ( tmpTab.Insert() == 1 ) {
            tmpTab.commit();
        } else {
            tmpTab.rollback();
        }
    }
}
