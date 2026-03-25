/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package br.com.alberflex.model.dto;

import java.math.BigDecimal;

/**
 * Referente a tabela ALB_COMIS_REPRES
 * @author icorrea
 * @since 10/06/2020
 * @version 1.0
 */
public class AlbComisRepres {
    
    private String codEmpresa;
    private int codRepres1;
    private int codRepres2;
    private BigDecimal percComis;

    public String getCodEmpresa() {
        return codEmpresa;
    }

    public void setCodEmpresa(String codEmpresa) {
        this.codEmpresa = codEmpresa;
    }

    public int getCodRepres1() {
        return codRepres1;
    }

    public void setCodRepres1(int codRepres1) {
        this.codRepres1 = codRepres1;
    }

    public int getCodRepres2() {
        return codRepres2;
    }

    public void setCodRepres2(int codRepres2) {
        this.codRepres2 = codRepres2;
    }

    public BigDecimal getPercComis() {
        return percComis;
    }

    public void setPercComis(BigDecimal percComis) {
        this.percComis = percComis;
    }
    
}
