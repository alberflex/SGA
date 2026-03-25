/*
 * Computador_Licenca.java
 *
 * Created on 27 de Dezembro de 2006, 11:57
 *
 * To change this template, choose Tools | Template Manager
 * and open the template in the editor.
 */

package Tabelas.Tecnologia;

import API.sysVariaveis;
import com.crystaldecisions.thirdparty.com.ooc.OCI.Param;
import java.util.ArrayList;
import java.util.List;
import sistema.Tabela;

/**
 *
 * @author fveloso
 */
public class Computador_Licenca extends Tabela {
    
    /** Creates a new instance of Computador_Licenca */
    public Computador_Licenca() {
        setTabelas("intranet.computador_licenca");
        setCampos(new String[]{
            "cod_computador",
            "cod_programa",
            "num_licenca",
            "cnpj_fornecedor",
            "tip_licenca"
        });
        setTipos(new String[]{
            INTEGER,
            INTEGER,
            STRING,
            STRING,
            STRING
        });
        setVarchar2CharSID(sysVariaveis.getSID());
        
    }
    
    public int getCod_programa() {
        return getInt("cod_programa");
    }
    
    public int getCod_computador() {
        return getInt("cod_computador");
    }
    
    public String getNum_licenca() {
        return getString("num_licenca");
    }
    
    public String getCNPJFornec() {
        return getString("cnpj_fornecedor");
    }
    
    public String getTipLicenca() {
        return getString("tip_licenca");
    }
    
    public void Filtrar(int cod_programa, String num_licenca, String fornecedor, String tip_licenca) {
       List param = new ArrayList();
       param.add(cod_programa);
       param.add(num_licenca);
       param.add(fornecedor);
       param.add(tip_licenca);
       
       this.setWhere("cod_programa = ? and num_licenca = ? and cnpj_fornecedor = ? and tip_licenca = ?");
       this.setParam(param);
    }
    
    public boolean Incluir(int cod_computador, int cod_programa, String num_licenca, String fornecedor, String tip_licenca) {
       List param = new ArrayList();
       param.add(cod_computador);
       param.add(cod_programa);
       param.add(num_licenca);
       param.add(fornecedor);
       param.add(tip_licenca);
       
       boolean ok = true;
       
       Computador_Licenca complic = new Computador_Licenca();
       complic.setParam(param);

       complic.setAutoCommit(false);
       
       try {
           if ( complic.Insert() > 1 ) {
               complic.rollback();
               ok = false;
           } else {
               complic.commit();
           }
       } catch ( Exception exc ) {
           complic.rollback();
           ok = false;
       }
       
       complic.setAutoCommit(true);
       return ok;
    }

    public boolean Excluir(int cod_computador, int cod_programa, String num_licenca, String fornecedor, String tip_licenca) {
       List param = new ArrayList();
       param.add(cod_computador);
       param.add(cod_programa);
       param.add(num_licenca);
       param.add(fornecedor);
       param.add(tip_licenca);
       
       boolean ok = true;
       
       Computador_Licenca complic = new Computador_Licenca();
       complic.setWhere("cod_computador = ? and cod_programa = ? and num_licenca = ? and cnpj_fornecedor = ? and tip_licenca = ?");
       complic.setParam(param);

       complic.setAutoCommit(false);
       
       try {
           if ( complic.Delete() > 1 ) {
               complic.rollback();
               ok = false;
           } else {
               complic.commit();
           }
       } catch ( Exception exc ) {
           complic.rollback();
           ok = false;
       }
       
       complic.setAutoCommit(true);
       return ok;
    }
    
}
