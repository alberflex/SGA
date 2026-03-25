/*
 * Usuario_Senha.java
 *
 * Created on 13 de Julho de 2006, 17:08
 *
 * To change this template, choose Tools | Template Manager
 * and open the template in the editor.
 */

package util.logix.tabela;

import API.sysVariaveis;
import sistema.Tabela;

/**
 *
 * @author fveloso
 */
public class Usuario_Senha extends Tabela {
    
    /** Creates a new instance of Usuario_Senha */
    public Usuario_Senha() {
        setTabelas("logix.usuario_senha");
        setCampos(new String[]{"cod_usuario", "senha"});
        setTipos(new String[]{STRING, STRING});
        setVarchar2CharSID(sysVariaveis.getSID());
    }

    
}
