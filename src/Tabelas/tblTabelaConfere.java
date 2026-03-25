/*
 * tblTabelaConfere.java
 *
 * Created on 19 de Julho de 2006, 12:00
 *
 * To change this template, choose Tools | Template Manager
 * and open the template in the editor.
 */

package Tabelas;

import API.sysVariaveis;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;
import sistema.Tabela;

/**
 *
 * @author fveloso
 */
public class tblTabelaConfere extends Tabela {
    
    public tblTabelaConfere() {
        setTabelas("logix.alb_tabela_confere");
        setCampos(new String[]{"item", "grade", "descricao", "tabela", "valor", "data", "cod_moeda" } );
        setTipos(new String[]{ STRING, STRING, STRING, INTEGER, BIGDECIMAL, TIMESTAMP, INTEGER });
        setOrder("item, grade");
        setVarchar2CharSID(sysVariaveis.getSID());
    }
    
    public void Filtrar(String item, int tabela) {
        setCampos(new String[]{"grade", "descricao", "valor", "cod_moeda"} );
        setTipos(new String[]{ STRING, STRING, BIGDECIMAL, INTEGER });
        setWhere("item = ? and tabela = ?");
        setOrder("item, grade");
        
        List paramItem = new ArrayList();
        paramItem.add(item);
        paramItem.add(tabela);
        
        this.setParam(paramItem);
    }
    
    public void setValor( String item, String tabela, String grade, BigDecimal valor ) {
        tblTabelaConfere tblupd = new tblTabelaConfere();
        tblupd.setCampos(new String[]{"valor"});
        tblupd.setTipos(new String[]{BIGDECIMAL});
        tblupd.setWhere("item = ? and grade = ? and tabela = ?");
        
        List paramUPD = new ArrayList();
        paramUPD.add(valor);
        paramUPD.add(item);
        paramUPD.add(grade);
        paramUPD.add( Integer.parseInt(tabela) );
       
        tblupd.setAutoCommit(false);
        tblupd.setParam(paramUPD);
        
        if ( tblupd.Update() == 1 ) {
            tblupd.commit();
        } else {
            JOptionPane.showMessageDialog(null,"Erro ao gravar registro","ERRO!",JOptionPane.ERROR_MESSAGE);
            tblupd.rollback();
        }
        tblupd.setAutoCommit(true);
    }
}