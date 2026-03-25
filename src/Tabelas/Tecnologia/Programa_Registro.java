/*
 * Programa_Registro.java
 *
 * Created on 11 de Janeiro de 2007, 09:33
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
public class Programa_Registro extends Tabela {
    
    public Programa_Registro() 
    {
        setTabelas("intranet.PROGRAMA_REGISTRO");
        setCampos(new String[]{
            "COD_PROGRAMA",
            "DEN_REGISTRO"
        });
        setTipos(new String[]{
            STRING,
            STRING
        });
        setVarchar2CharSID(sysVariaveis.getSID());
    }
    
    public boolean isCadastrado(String cod_programa, String den_registro)
    {
        boolean ok = true;
        Programa_Registro pr = new Programa_Registro();
        try {
            List param = new ArrayList();
            param.add(Integer.parseInt(cod_programa));
            param.add(den_registro);
            pr.setWhere("cod_programa = ? and den_registro = ?");
            pr.setParam(param);
            pr.Buscar();
            if (pr.getRows() == 1) 
            {
                ok = true;
            } else {
                ok = false;
            }
        } catch (Exception ex) {
            ok = false;
        }
        return ok;
    }
    
    public boolean Incluir(String cod_programa, String den_registro)
    {
        boolean ok = true;
        Programa_Registro pr = new Programa_Registro();
        try {
            List param = new ArrayList();
            param.add(cod_programa);
            param.add(den_registro);
            pr.setAutoCommit(false);
            pr.setParam(param);
            if (pr.Insert() > 1) {
                pr.rollback();
                ok = false;
            } else {
                pr.commit();
            }
        } catch (Exception ex) {
            ok = false;
        }
        pr.setAutoCommit(true);
        return ok;
    }
    
    public boolean Delete(String cod_programa) {
        boolean ok = true;
        try {
            Programa_Registro pr = new Programa_Registro();
            pr.setWhere("cod_programa = ?");
            List param = new ArrayList();
            param.add(cod_programa);
            pr.setParam(param);
            pr.Delete();
        } catch ( Exception exc ) {
            ok = false;
        }
        
        return ok;
    }
}
