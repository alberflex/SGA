/*
 * Programas_Instalados.java
 *
 * Created on 28 de Dezembro de 2006, 08:35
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
public class Programas_Instalados extends Tabela {
    
    public Programas_Instalados()
    {
            setTabelas("intranet.programas_instalados");
            setCampos(new String[]{
                "den_registro",
                "ip_computador"
            });
            setTipos(new String[]{
                STRING,
                STRING
            });
            setVarchar2CharSID(sysVariaveis.getSID());
            
    }
    
    // Recupera registros distintos encontrados nos computadores da Rede
    public boolean setModoDescricaoDistinta(boolean modo)
    {
        boolean ok;
        
        if (modo == true)
        {
            // Modifica select
            this.setCampos(new String[] {"den_registro"});
            this.setTipos(new String[] {STRING});
            this.setDistinct(true);
            this.setOrder("den_registro");
        
            // Realiza seleção
            ok = this.Buscar();
        } else {
            // Reconfigura select conforme definido no construtor
            this.setCampos(new String[] {"den_registro", "ip_computador"});
            this.setTipos(new String[] {STRING, STRING});
            this.setDistinct(false);
            this.setOrder("ip_computador");
            ok = true;
        }
        return ok;
    }
    
    // Método utilizado inicialmente pelo Scansoft
    public boolean ApagarTodos( String ip ) {
        boolean ok = true;
        try {
            Programas_Instalados tmpprog = new Programas_Instalados();
            tmpprog.setWhere("ip_computador = ?");

            List param = new ArrayList();
            param.add(ip);

            tmpprog.setParam(param);
        
            tmpprog.Delete();
        } catch ( Exception exc ) {
            ok = false;
        }
        
        return ok;
    }
    
    // Método utilizado inicialmente pelo Scansoft
    public boolean Incluir(String ip, String programa) {
        boolean ok = true;
        Programas_Instalados tmpprog = new Programas_Instalados();
        
        try {
            List param = new ArrayList();
            param.add(programa);
            param.add(ip);
            
            tmpprog.setAutoCommit(false);
            tmpprog.setParam(param);
            
            if ( tmpprog.Insert() > 1 ) {
                tmpprog.rollback();
                ok = false;
            } else {
                tmpprog.commit();
            }
            
        } catch ( Exception exc ) {
            ok = false;
        }

        tmpprog.setAutoCommit(true);
        
        return ok;
    }
    
}
