/*
 * Licencas.java
 *
 * Created on 18 de Dezembro de 2006, 10:27
 *
 * To change this template, choose Tools | Template Manager
 * and open the template in the editor.
 */
package Tabelas.Tecnologia;

import API.sysVariaveis;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;
import sistema.Tabela;
import util.Data;

/**
 *
 * @author fveloso
 */
public class Licencas extends Tabela {

    /**
     * Creates a new instance of Licencas
     */
    public Licencas() {
        setTabelas("intranet.licencas");
        setCampos(new String[]{
                    "cod_programa",
                    "num_licenca",
                    "cnpj_fornecedor",
                    "nota_fiscal",
                    "tip_licenca",
                    "qtd_licenca",
                    "dat_emissao",
                    "dat_validade",});
        setTipos(new String[]{
                    INTEGER,
                    STRING,
                    STRING,
                    INTEGER,
                    STRING,
                    INTEGER,
                    TIMESTAMP,
                    TIMESTAMP
                });
        setVarchar2CharSID(sysVariaveis.getSID());
    }

    public boolean Buscar(int cod_programa,
            String num_licenca,
            String cnpj_fornecedor,
            int nota_fiscal,
            String tip_licenca,
            int qtd_licenca,
            String emissao_dd_mm_aaaa,
            String validade_dd_mm_aaaa) {

        List param = new ArrayList();
        String where = "";

        if (cod_programa > 0) {
            if (where.trim().length() > 0) {
                where += " and ";
            }
            where += "cod_programa = ?";
            param.add(cod_programa);
        }

        if (num_licenca != null) {
            if (num_licenca.trim().length() > 0) {
                if (where.trim().length() > 0) {
                    where += " and ";
                }
                where += "num_licenca = ?";
                param.add(num_licenca);
            }
        }

        if (cnpj_fornecedor != null) {
            if (cnpj_fornecedor.trim().length() > 0) {
                if (where.trim().length() > 0) {
                    where += " and ";
                }
                where += "cnpj_fornecedor = ?";
                param.add(cnpj_fornecedor);
            }
        }

        if (tip_licenca != null) {
            if (tip_licenca.trim().length() > 0) {
                if (where.trim().length() > 0) {
                    where += " and ";
                }
                where += "tip_licenca = ?";
                param.add(tip_licenca);
            }
        }

        if (qtd_licenca > 0) {
            if (where.trim().length() > 0) {
                where += " and ";
            }
            where += "qtd_licenca = ?";
            param.add(qtd_licenca);
        }

        if (emissao_dd_mm_aaaa != null) {
            if (emissao_dd_mm_aaaa.trim().length() > 0) {
                if (where.trim().length() > 0) {
                    where += " and ";
                }
                where += "dat_emissao = ?";
                param.add(emissao_dd_mm_aaaa);
            }
        }

        if (validade_dd_mm_aaaa != null) {
            if (validade_dd_mm_aaaa.trim().length() > 0) {
                if (where.trim().length() > 0) {
                    where += " and ";
                }
                where += "dat_validade = ?";
                param.add(validade_dd_mm_aaaa);
            }
        }

        if (nota_fiscal != 0) {
            if (where.trim().length() > 0) {
                where += " and ";
            }
            where += "nota_fiscal = ?";
            param.add(nota_fiscal);
        }

        if (where.trim().length() > 0) {
            this.setWhere(where);
            this.setParam(param);
        }

        return this.Buscar();
    }

    public boolean Incluir(int cod_programa,
            String num_licenca,
            String cnpj_fornecedor,
            int nota_fiscal,
            String tip_licenca,
            int qtd_licenca,
            String emissao_dd_mm_aaaa,
            String validade_dd_mm_aaaa) {

        boolean ok = true;

        List param = new ArrayList();
        param.add(cod_programa);
        param.add(num_licenca);
        param.add(cnpj_fornecedor);
        param.add(nota_fiscal);
        param.add(tip_licenca);
        param.add(qtd_licenca);
        param.add(emissao_dd_mm_aaaa);
        param.add(validade_dd_mm_aaaa);

        Licencas lic = new Licencas();
        lic.setParam(param);

        try {
            lic.setAutoCommit(false);

            if (lic.Insert() == 1) {
                lic.commit();
            } else {
                lic.rollback();
                ok = false;
            }

        } catch (Exception exc) {
            exc.printStackTrace();
            lic.rollback();
            ok = false;
        }

        return ok;
    }

    public boolean Alterar(int cod_programa_pk,
            String num_licenca_pk,
            String cnpj_fornecedor_pk,
            int nota_fiscal,
            String tip_licenca_pk,
            int qtd_licenca,
            String emissao_dd_mm_aaaa,
            String validade_dd_mm_aaaa) {

        boolean ok = true;

        List param = new ArrayList();
        param.add(qtd_licenca);
        param.add(emissao_dd_mm_aaaa);
        param.add(validade_dd_mm_aaaa);
        param.add(nota_fiscal);
        param.add(cod_programa_pk);
        param.add(num_licenca_pk);
        param.add(cnpj_fornecedor_pk);
        param.add(tip_licenca_pk);

        Licencas lic = new Licencas();
        lic.setCampos(new String[]{
                    "qtd_licenca",
                    "dat_emissao",
                    "dat_validade",});
        lic.setTipos(new String[]{
                    INTEGER,
                    TIMESTAMP,
                    TIMESTAMP
                });
        lic.setWhere("nota_fiscal = ? and cod_programa = ? and num_licenca = ? and cnpj_fornecedor = ? and tip_licenca = ?");
        lic.setParam(param);

        try {
            lic.setAutoCommit(false);

            if (lic.Update() == 1) {
                lic.commit();
            } else {
                lic.rollback();
                ok = false;
            }

        } catch (Exception exc) {
            exc.printStackTrace();
            lic.rollback();
            ok = false;
        }

        lic.setAutoCommit(true);
        return ok;
    }

    public boolean Excluir(int cod_programa_pk,
            String num_licenca_pk,
            String cnpj_fornecedor_pk,
            String tip_licenca_pk) {

        boolean ok = true;

        List param = new ArrayList();
        param.add(cod_programa_pk);
        param.add(num_licenca_pk);
        param.add(cnpj_fornecedor_pk);
        param.add(tip_licenca_pk);

        Licencas lic = new Licencas();
        lic.setWhere("cod_programa = ? and num_licenca = ? and cnpj_fornecedor = ? and tip_licenca = ?");
        lic.setParam(param);
        lic.setDEBUG(true);
        try {
            lic.setAutoCommit(false);

            if (lic.Delete() == 1) {
                lic.commit();
            } else {
                lic.rollback();
                ok = false;
            }

        } catch (Exception exc) {
            exc.printStackTrace();
            lic.rollback();
            ok = false;
        }

        lic.setAutoCommit(true);
        return ok;
    }

    public int getCodPrograma() {
        return this.getInt("cod_programa");
    }

    public String getNumLicenca() {
        return this.getString("num_licenca");
    }

    public String getCNPJFornecedor() {
        return this.getString("cnpj_fornecedor");
    }

    public String getTipLicenca() {
        return this.getString("tip_licenca");
    }

    public int getQtdLicenca() {
        return this.getInt("qtd_licenca");
    }

    public Timestamp getEmissao() {
        return getTimestamp("dat_emissao");
    }

    public String getEmissaoStr() {
        String dtaemis = " ";
        Data data = new Data();

        if (getTimestamp("dat_emissao") != null) {
            dtaemis = data.getData(getTimestamp("dat_emissao").getTime(), "dd/MM/yyyy");
        }

        return dtaemis;
    }

    public Timestamp getValidade() {
        return getTimestamp("dat_validade");
    }

    public String getValidadeStr() {
        String dtaval = " ";
        Data data = new Data();

        if (getTimestamp("dat_validade") != null) {
            dtaval = data.getData(getTimestamp("dat_validade").getTime(), "dd/MM/yyyy");
        }

        return dtaval;
    }
}
