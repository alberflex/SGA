/*
 * tblCidades.java
 *
 * Created on 31 de Julho de 2006, 11:18
 *
 * To change this template, choose Tools | Template Manager
 * and open the template in the editor.
 */

package Tabelas;

import API.sysVariaveis;
import java.util.ArrayList;
import java.util.List;
import sistema.Tabela;

/**
 *
 * @author fveloso
 */
public class tblCidades extends Tabela {
    
    /** Creates a new instance of tblCidades */
    public tblCidades() {
        setTabelas("logix.cidades");
        setCampos(new String[]{"cod_cidade", "den_cidade", "cod_uni_feder"});
        setTipos(new String[]{STRING, STRING, STRING});
        setOrder("den_cidade");
        setVarchar2CharSID(sysVariaveis.getSID());
    }
    
    public void Filtar( String cod_cidade, String uf, String descricao ) {
        String desc = null;
        String tipo = " ";
        String where = " ";
        List paramCidade = new ArrayList();
        
        if ( cod_cidade != null ) {
            if ( cod_cidade.trim().length() > 0 ) {
                where = where.trim() + tipo.trim() + " cod_cidade = ?";
                paramCidade.add(cod_cidade);
                tipo = " and";
            }
        }
        
        if ( uf != null ) {
            if ( uf.trim().length() > 0 ) {
                where = where.trim() + tipo + " cod_uni_feder = ?";
                paramCidade.add(uf);
                tipo = " and";
            }
        }

        if ( descricao != null ) {
            if ( descricao.trim().length() > 0 ) {
                desc = descricao.trim().replace("*","%");
                where = where.trim() + tipo + " den_cidade like ?";
                paramCidade.add(desc);
                tipo = " and";
            }
        }
        
        if ( where.trim().length() > 0 ) {
            setWhere(where);
            setParam(paramCidade);
        }
    }
    
}
