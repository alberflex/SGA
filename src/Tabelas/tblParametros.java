package Tabelas;

import API.sysVariaveis;
import java.util.ArrayList;
import java.util.List;
import sistema.Tabela;

// A tabela alb_sga_parametros possui apenas 1 linha. Portanto, não há métodos de filtros.

public class tblParametros extends Tabela {
    
    public tblParametros() {
        setTabelas("logix.alb_sga_parametros");
        setCampos(new String[]{
                "dat_pcp_fechado", 
                "dat_carreg_program", 
                "prz_entrega_minimo",
                "prz_entrega_minimo_especial",
                "qtd_lim_estof_semana",
                "vr_lim_carreg_diario",
                "qtd_ped_lim_carreg_diario"
        });
        setTipos(new String[]{
                TIMESTAMP, 
                TIMESTAMP, 
                INTEGER,
                INTEGER,
                INTEGER,
                BIGDECIMAL,
                INTEGER
        });
        setVarchar2CharSID(sysVariaveis.getSID());
    }                
    
}
