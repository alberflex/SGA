/*
 * tblComisCalc.java
 *
 * Created on 14 de Novembro de 2006, 09:51
 *
 * To change this template, choose Tools | Template Manager
 * and open the template in the editor.
 */

package Tabelas;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import javax.swing.JOptionPane;
import API.sysVariaveis;
import sistema.Tabela;
import util.Data;

/**
 *
 * @author fveloso
 */
public class tblComisCalc extends Tabela {
    
    public tblComisCalc() {
        setTabelas("logix.alb_comis_calculo");
        
        setCampos(new String[]{
            "cod_empresa",
            "num_pedido",
            "cod_operac",
            "percentual",
            "solicitante",
            "aprovador",
            "dat_solic",
            "dat_aprov",
            "motivo",
            "valor_desc"
        });
        
        setTipos( new String[] {
            STRING,
            INTEGER,
            STRING,
            BIGDECIMAL,
            STRING,
            STRING,
            TIMESTAMP,
            TIMESTAMP,
            STRING,
            BIGDECIMAL
        });
        setVarchar2CharSID(sysVariaveis.getSID());
    }
   
    public void Filtrar ( String codEmpresa, String num_pedido ) {
        this.setOrder("num_pedido, cod_operac");

        if ( num_pedido != null ) {
            try {
                int ped = (new Integer(num_pedido)).intValue();
                this.setWhere("cod_empresa = ? and num_pedido = ?");
                List param = new ArrayList();
                param.add(codEmpresa);
                param.add(ped);

                this.setParam(param);
            } catch ( Exception exc ) {
                this.setWhere(null);
                this.setParam(null);
            }
        }
        
    }
    
    public void Filtrar ( String codEmpresa, int pedido, String operacao ) {
        this.setWhere("cod_empresa = ? and num_pedido = ? and cod_operac = ?");
        List param = new ArrayList();
        param.add(codEmpresa);
        param.add(pedido);
        param.add(operacao);

        this.setParam(param);
    }
    
    // Filtra os registros por desconto em valor
    public void FiltrarPedido(String cod_oper, String codEmpresa) {
        this.setWhere("cod_operac = ? and cod_empresa = ? and aprovador is null");
        List param = new ArrayList();
        param.add(cod_oper);
        param.add(codEmpresa);
        
        this.setParam(param);
    }


    public void Aprovar( String codEmpresa, int pedido, String operacao ) {
        
        tblComisCalc tmpcalc = new tblComisCalc();

        tmpcalc.setCampos(new String[]{"aprovador","dat_aprov"});
        tmpcalc.setTipos(new String[]{STRING, TIMESTAMP});
        tmpcalc.setWhere("cod_empresa = ? and num_pedido = ? and cod_operac = ?");

        List param = new ArrayList();
        param.add( sysVariaveis.getUser() );
        param.add( (new Data()).getDate2Timestamp(new Date()) );
        param.add(codEmpresa);
        param.add(pedido);
        param.add(operacao);

        tmpcalc.setParam(param);
        tmpcalc.setAutoCommit(false);

        if ( tmpcalc.Update() == 1 ) {
            tmpcalc.commit();
        } else {
            JOptionPane.showMessageDialog(null, "Erro ao aprovar pedido", "ERRO", JOptionPane.ERROR_MESSAGE);
            tmpcalc.rollback();
        }

        tmpcalc.setAutoCommit(true);
        
    }
    
}
