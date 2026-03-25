/*
 * ArquivosProibidos.java
 *
 * Created on 10 de Janeiro de 2007, 11:47
 *
 */

package Tabelas.Tecnologia;

import API.sysVariaveis;
import java.util.ArrayList;
import java.util.List;
import sistema.Tabela;

/**
 *
 * @author cmestre
 */
public class ArquivosProibidos extends Tabela {
    
    public ArquivosProibidos() {
        Clear();
        setCampos(new String[] {
            "C.COD_COMPUTADOR",
            "C.NOM_USUARIO",
            "C.IP_COMPUTADOR",
            "AE.TIP_ARQUIVO",
            "AE.CAMINHO"
        });
        setTipos(new String[] {
            INTEGER,
            STRING,
            STRING,
            STRING,
            STRING
        });
        setTabelas("INTRANET.ARQUIVOS_ENCONTRADOS AE, INTRANET.COMPUTADORES C");
        setWhereFix("AE.IP_COMPUTADOR = C.IP_COMPUTADOR");
        setVarchar2CharSID(sysVariaveis.getSID()); 
        
    }
    
    public boolean Buscar(String cod_computador) {
        List param = new ArrayList();
        String where = "";
        
        if ( cod_computador.trim().length() > 0 ) {
           param.add(cod_computador);
           where += "COD_COMPUTADOR = ?";
           this.setParam(param);
           this.setWhere(where);
        }
        
        //this.setOrder("depto, nom_usuario");
        
        return this.Buscar();
    }
}