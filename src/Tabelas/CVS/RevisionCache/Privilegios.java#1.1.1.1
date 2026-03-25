/*
 * Privilegios.java
 *
 * Created on 19 de Julho de 2006, 09:44
 *
 * To change this template, choose Tools | Template Manager
 * and open the template in the editor.
 */
package Tabelas;

import API.sysVariaveis;
import java.util.ArrayList;
import java.util.Hashtable;
import java.util.List;
import sistema.Tabela;

/**
 *
 * @author fveloso
 */
public class Privilegios extends Tabela {

    private Hashtable privTable = new Hashtable();

    /**
     * Creates a new instance of Privilegios
     */
    public Privilegios() {
        setCampos(new String[]{"cod_usuario", "cod_rotina", "cod_acesso"});
        setTipos(new String[]{STRING, STRING, INTEGER});
        setTabelas("logix.alb_ped_users");
        setVarchar2CharSID(sysVariaveis.getSID());
        privTable.put("C", 1);
        privTable.put("A", 2);
        privTable.put("E", 4);
        privTable.put("I", 8);
    }

    public void Filtrar(String usuario) {
        this.Clear();
        this.setWhere("cod_usuario = ?");
        List paramUser = new ArrayList();
        paramUser.add(usuario);
        this.setParam(paramUser);
    }

    public void setUserGrant(String usuario, String rotina, String operacao) {

        Privilegios privs = new Privilegios();
        privs.setCampos(new String[]{"cod_usuario", "cod_rotina", "cod_acesso"});
        privs.setTipos(new String[]{STRING, STRING, INTEGER});
        privs.setTabelas("logix.alb_ped_users");

        List paramPriv = new ArrayList();
        paramPriv.add(usuario);
        paramPriv.add(rotina);

        privs.setWhere("cod_usuario = ? and cod_rotina = ?");
        privs.setParam(paramPriv);

        if (privs.Buscar()) {
            if (!getPrivilegio(privs.getInt("cod_acesso"), operacao)) {
                int nivel = privs.getInt("cod_acesso") + ((Integer) privTable.get(operacao)).intValue();
                paramPriv.clear();
                paramPriv.add(usuario);
                paramPriv.add(rotina);
                paramPriv.add(nivel);
                paramPriv.add(usuario);
                paramPriv.add(rotina);

                privs.setParam(paramPriv);
                privs.Update();
            }
        } else {
            int nivel = ((Integer) privTable.get(operacao)).intValue();
            privs.Clear();
            paramPriv.clear();
            paramPriv.add(usuario);
            paramPriv.add(rotina);
            paramPriv.add(nivel);

            privs.setParam(paramPriv);
            privs.Insert();
        }
    }

    public void setUserRevoke(String usuario, String rotina, String operacao) {

        Privilegios privs = new Privilegios();

        List paramPriv = new ArrayList();
        paramPriv.add(usuario);
        paramPriv.add(rotina);

        privs.setWhere("cod_usuario = ? and cod_rotina = ?");
        privs.setParam(paramPriv);

        if (privs.Buscar()) {
            if (getPrivilegio(privs.getInt("cod_acesso"), operacao)) {
                int nivel = privs.getInt("cod_acesso") - ((Integer) privTable.get(operacao)).intValue();

                privs.Clear();
                privs.setWhere("cod_usuario = ? and cod_rotina = ?");

                if (nivel > 0) {
                    paramPriv.clear();
                    paramPriv.add(usuario);
                    paramPriv.add(rotina);
                    paramPriv.add(nivel);
                    paramPriv.add(usuario);
                    paramPriv.add(rotina);

                    privs.setParam(paramPriv);
                    privs.Update();
                } else {
                    paramPriv.clear();
                    paramPriv.add(usuario);
                    paramPriv.add(rotina);

                    privs.setParam(paramPriv);
                    privs.Delete();
                }
            }
        }
    }

    public boolean getUserGrant(String usuario, String rotina, String operacao) {
        boolean res = false;

        Privilegios privs = new Privilegios();
        privs.setCampos(new String[]{"cod_rotina", "cod_acesso"});
        privs.setTipos(new String[]{STRING, INTEGER});
        privs.setTabelas("logix.alb_ped_users");

        List paramPriv = new ArrayList();
        paramPriv.add(usuario);
        paramPriv.add(rotina);

        privs.setWhere("cod_usuario = ? and (cod_rotina = ? or cod_rotina = 'ADMIN')");
        privs.setParam(paramPriv);

        if (privs.Buscar()) {
            if (privs.getString("cod_rotina").equals("ADMIN")) {
                res = true;
            } else {
                res = getPrivilegio(privs.getInt("cod_acesso"), operacao);
            }
        } else {
            res = false;
        }
        return res;
    }

    private boolean getPrivilegio(int valor, String Operacao_C_A_E_I) {
        List ctrlPriv = new ArrayList();

        if (valor >= 8) {
            ctrlPriv.add("I");
            valor -= 8;
        }
        if (valor >= 4) {
            ctrlPriv.add("E");
            valor -= 4;
        }
        if (valor >= 2) {
            ctrlPriv.add("A");
            valor -= 2;
        }
        if (valor >= 1) {
            ctrlPriv.add("C");
            valor -= 1;
        }

        return (ctrlPriv.contains(Operacao_C_A_E_I.toUpperCase()));
    }
}
