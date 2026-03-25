/*
 * prcTabelaConf.java
 *
 * Created on 20 de Julho de 2006, 09:20
 *
 * To change this template, choose Tools | Template Manager
 * and open the template in the editor.
 */

package Tabelas;

import br.com.alberflex.dba.DataBase;
import java.sql.PreparedStatement;


/**
 *
 * @author fveloso
 */
public class prcTabelaConf extends DataBase {
    private String item;
    private int tabela;
    private String codEmpresa;
    private int tipoCalc;
    private int semDescr;
    
    /** Creates a new instance of prcTabelaConf */
    public prcTabelaConf() {
    }

    public prcTabelaConf(String cod_item, int cod_tabela, String codEmpresa, int tipoCalc, boolean semDescricao) {
        this.item = cod_item;
        this.tabela = cod_tabela;
        this.codEmpresa = codEmpresa;
        this.tipoCalc = tipoCalc;
        this.semDescr = semDescricao ? 1 : 0;
    }

    
    public void processa(String cod_item, int cod_tabela, String codEmpresa, int tipoCalc, boolean semDescricao) {
        (new prcTabelaConf(cod_item, cod_tabela, codEmpresa, tipoCalc, semDescricao)).run();
    }
    
    public void run() {
        try {

        String query = "{call LOGIX.ALB_TABELA_CONF(?, ?, ?, ?, ?)}";
        PreparedStatement stmt = getOraclePreparedCall(query);
        stmt.setString(1, this.item);
        stmt.setInt(2, this.tabela);
        stmt.setString(3, this.codEmpresa);
        stmt.setInt(4, this.tipoCalc); // Adicionado em 09/09/2019 - icorrea - #49282
        stmt.setInt(5, this.semDescr); //0 = Completo e 1 = Sem preço e sem descrição
        stmt.execute();
        stmt.close();

        } catch ( Exception exc ) {
            exc.printStackTrace();
        }
    }
}
