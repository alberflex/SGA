/*
 * Estrut_Grade.java
 *
 * Created on 9 de Janeiro de 2007, 09:05
 *
 */
package Tabelas.Manufatura;

import sistema.Tabela;
import API.sysVariaveis;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author cmestre
 */
public class Estrut_Grade extends Tabela {

    public Estrut_Grade() {
        setTabelas("LOGIX.ESTRUT_GRADE ES1");
        setCampos(new String[]{
                    "LEVEL",
                    "COD_ITEM_COMPON",
                    "COD_ITEM_PAI",
                    "QTD_NECESSARIA",
                    " ( SELECT I.PRE_UNIT_ULT_COMPR FROM LOGIX.ITEM_SUP I WHERE I.COD_ITEM = ES1.COD_ITEM_COMPON AND I.COD_EMPRESA = ? ) AS PRE_UNIT",
                    " ( SELECT I.DEN_ITEM FROM LOGIX.ITEM I WHERE I.COD_ITEM = ES1.COD_ITEM_COMPON AND I.COD_EMPRESA = ? ) AS DEN_ITEM",
                    " ( SELECT I.COD_UNID_MED FROM LOGIX.ITEM I WHERE I.COD_ITEM = ES1.COD_ITEM_COMPON AND I.COD_EMPRESA = ? ) AS UNID_MED"
                });
        setTipos(new String[]{STRING, STRING, STRING, STRING, STRING, STRING, STRING});
        setVarchar2CharSID(sysVariaveis.getSID());
    }

    public boolean Buscar(String cod_empresa,
            String cod_item_pai,
            String cod_grade_1,
            String cod_grade_2,
            String cod_grade_3,
            String cod_grade_4,
            String cod_grade_5) {

        setConnectby(
                "         ES1.COD_ITEM_PAI = ? " +
                " AND     ES1.COD_EMPRESA = ? " +
                " AND     (ES1.COD_GRADE_1 = ? OR ES1.COD_GRADE_1 = ' ') " +
                " AND     (ES1.COD_GRADE_2 = ? OR ES1.COD_GRADE_2 = ' ') " +
                " AND     (ES1.COD_GRADE_3 = ? OR ES1.COD_GRADE_3 = ' ') " +
                " AND     (ES1.COD_GRADE_4 = ? OR ES1.COD_GRADE_4 = ' ') " +
                " AND     (ES1.COD_GRADE_5 = ? OR ES1.COD_GRADE_5 = ' ') " +
                " AND     ( " +
                "              (ES1.dat_validade_ini IS NULL AND ES1.dat_validade_fim IS NULL) " +
                "           OR (ES1.dat_validade_ini IS NULL AND ES1.dat_validade_fim >= SYSDATE) " +
                "           OR (ES1.dat_validade_fim IS NULL AND ES1.dat_validade_ini <= SYSDATE) " +
                "           OR (SYSDATE BETWEEN ES1.dat_validade_ini AND ES1.dat_validade_fim) " +
                "          ) ",
                " ES1.COD_ITEM_COMPON = ES1.COD_ITEM_PAI " +
                " AND     ES1.COD_EMPRESA = ? " +
                " AND     ( " +
                "              (ES1.dat_validade_ini IS NULL AND ES1.dat_validade_fim IS NULL) " +
                "           OR (ES1.dat_validade_ini IS NULL AND ES1.dat_validade_fim >= SYSDATE) " +
                "           OR (ES1.dat_validade_fim IS NULL AND ES1.dat_validade_ini <= SYSDATE) " +
                "           OR (SYSDATE BETWEEN ES1.dat_validade_ini AND ES1.dat_validade_fim) " +
                "          ) ");

        List param = new ArrayList();

        param.add(cod_empresa);
        param.add(cod_empresa);
        param.add(cod_empresa);
        param.add(cod_item_pai);
        param.add(cod_empresa);
        param.add(cod_grade_1);
        param.add(cod_grade_2);
        param.add(cod_grade_3);
        param.add(cod_grade_4);
        param.add(cod_grade_5);
        param.add(cod_empresa);

        setParam(param);

        return this.Buscar();
    }
    
}
