/*
 * tblComisCompl.java
 *
 * Created on 14 de Agosto de 2006, 15:38
 *
 * To change this template, choose Tools | Template Manager
 * and open the template in the editor.
 */

package Tabelas;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;
import sistema.Tabela;

/**
 *
 * @author fveloso
 */
public class tblComisCompl extends Tabela {
    
    /** Creates a new instance of tblComisCompl */
    public tblComisCompl() {
        setTabelas("logix.pedido_comis");
        setCampos(new String[]{"cod_empresa","num_pedido","pct_comissao_2","cod_repres_3","pct_comissao_3"});
        setTipos(new String[]{STRING, INTEGER, BIGDECIMAL, INTEGER, BIGDECIMAL});
    }
    
    public void Filtra( int num_pedido, String codEmpresa ) {
        List paramPed = new ArrayList();
        paramPed.add(num_pedido);
        paramPed.add(codEmpresa);
        
        this.setWhere("num_pedido = ? and cod_empresa = ? ");
        this.setParam(paramPed);
    }
    
    public boolean setComissao(int num_pedido, String codEmpresa, BigDecimal Comissao2, int cod_repres3, BigDecimal Comissao3) {
        tblComisCompl tmpcomis = new tblComisCompl();
        
        List paramPed = new ArrayList();

        tmpcomis.setWhere("num_pedido = ? and cod_empresa = ? ");

        paramPed.add(num_pedido);
        paramPed.add(codEmpresa);
        tmpcomis.setParam(paramPed);

        if ( tmpcomis.Buscar() ) {
            paramPed.clear();
            paramPed.add(codEmpresa);
            paramPed.add(num_pedido);
            paramPed.add(Comissao2);
            paramPed.add(cod_repres3);
            paramPed.add(Comissao3);
            paramPed.add(num_pedido);
            paramPed.add(codEmpresa);
            tmpcomis.setParam(paramPed);
            
            tmpcomis.setAutoCommit(false);

            if ( tmpcomis.Update() == 1 ) {
                tmpcomis.commit();
                return true;
            } else {
                tmpcomis.rollback();
                JOptionPane.showMessageDialog(null, "Erro ao gravar comissão complementar.");
            }
        } else {
            paramPed.clear();
            paramPed.add(codEmpresa);
            paramPed.add(num_pedido);
            paramPed.add(Comissao2);
            paramPed.add(cod_repres3);
            paramPed.add(Comissao3);
            tmpcomis.setParam(paramPed);
            
            tmpcomis.setAutoCommit(false);
            if ( tmpcomis.Insert() == 1 ) {
                tmpcomis.commit();
                return true;
            } else {
                tmpcomis.rollback();
                JOptionPane.showMessageDialog(null, "Erro ao gravar comissão complementar.");
            }
        }
        return false;
    }
    
}
