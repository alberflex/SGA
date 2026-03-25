

package Tabelas;
import API.sysVariaveis;
import sistema.Tabela;

/**
 *
 * @author tsutilo
 */
public class tblAlbLogLogix extends Tabela {

    public tblAlbLogLogix(){
        setTabelas("logix.alb_log_logix");
        setCampos(new String[]{
                "data_hora",
                "usuario",
                "tabela",
                "chave",
                "descricao",
        });
        setTipos (new String[]{
                DATE,
                STRING,
                STRING,
                STRING,
                STRING
        });
        
        setVarchar2CharSID(sysVariaveis.getSID()); 
        
    }
}
       
    