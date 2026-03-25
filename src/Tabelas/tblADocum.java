/*
 * tblADocum.java
 *
 * Created on 5 de Setembro de 2006, 16:24
 *
 * To change this template, choose Tools | Template Manager
 * and open the template in the editor.
 */

package Tabelas;

import API.sysVariaveis;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import sistema.Tabela;
import util.Data;
import util.FormatarNumero;

/**
 *
 * @author fveloso
 */
public class tblADocum extends Tabela {
    private int lote, pedido, parcela;
    private long vencimento, emissao;
    private String cod_cliente, cod_empresa;
    private int cod_repres_1, cod_repres_2, cod_repres_3;
    private BigDecimal  pct_comis_1, 
                        pct_comis_2, 
                        pct_comis_3, 
                        val_liq_parc, 
                        val_bru_parc,
                        val_fat;
    
    public tblADocum() {
        setTabelas("logix.adocum");
        String[] vcampos = new String[] {
            "cod_empresa",
            "num_lote",
            "ies_orig_lote",
            "ies_tip_reg",
            "num_docum",
            "ies_tip_docum",
            "dat_emis",
            "dat_vencto_c_desc",
            "pct_desc",
            "dat_vencto_s_desc",
            "dat_prorrogada",
            "pct_juro_mora",
            "cod_cliente",
            "cod_repres_1",
            "cod_repres_2",
            "cod_repres_3",
            "cod_tip_comis",
            "pct_comis_1",
            "pct_comis_2",
            "pct_comis_3",
            "dat_competencia",
            "val_desc_comis",
            "val_liquido",
            "val_bruto",
            "val_fat",
            "num_docum_origem",
            "ies_tip_docum_orig",
            "ies_serie_fat",
            "cod_portador",
            "ies_tip_portador",
            "cod_agencia",
            "dig_agencia",
            "num_titulo_banco",
            "ies_emis_boleto",
            "cod_cnd_pgto",
            "ies_docum_suspenso",
            "ies_tip_port_defin",
            "ies_situa_docum",
            "cod_local_fat",
            "num_pedido",
            "cod_deb_cred_cl",
            "cod_moeda",
            "ies_cotacao",
            "DAT_CANCEL",
            "IES_SITUA_DADOS",
            "cod_mercado"
        };

        String[] vtipos = new String[] {
            STRING,
            INTEGER,
            STRING,
            STRING,
            STRING,
            STRING,
            TIMESTAMP,
            TIMESTAMP,
            BIGDECIMAL,
            TIMESTAMP,
            TIMESTAMP,
            BIGDECIMAL,
            STRING,
            INTEGER,
            INTEGER,
            INTEGER,
            INTEGER,
            BIGDECIMAL,
            BIGDECIMAL,
            BIGDECIMAL,
            TIMESTAMP,
            BIGDECIMAL,
            BIGDECIMAL,
            BIGDECIMAL,
            BIGDECIMAL,
            STRING,
            STRING,
            STRING,
            INTEGER,
            STRING,
            INTEGER,
            STRING,
            STRING,
            STRING,
            INTEGER,
            STRING,
            STRING,
            STRING,
            INTEGER,
            STRING,
            INTEGER,
            INTEGER,
            STRING,
            TIMESTAMP,
            STRING,
            STRING
        };
        setCampos(vcampos);
        setTipos(vtipos);
        // Método está causando erro no insert:
        setVarchar2CharSID(sysVariaveis.getSID());
    }

    public boolean Incluir() {
        
        boolean ok = true;
        FormatarNumero fmt = new FormatarNumero();
        Date data = new Date();
        
        tblADocum adoc = new tblADocum();
        adoc.setAutoCommit(false);
        adoc.setVarchar2Char(false);
        
        List param = new ArrayList();
        
        param.add(cod_empresa); // 01
        param.add(lote); // 02 
        param.add("M"); // 03
        param.add("I"); // 04
        param.add((new Integer(this.pedido)).toString().trim() + "/" + fmt.getValor(this.parcela, "00")); // 05
        param.add("DP"); // 06
        data.setTime(emissao);
        param.add((new Data()).getDate2SQLDate(data)); // 07 
        param.add(null); // 08
        param.add(new BigDecimal(0)); // 09
        data.setTime(vencimento);
        param.add((new Data()).getDate2SQLDate(data)); // 10
        param.add(null); // 11
        param.add(null); // 12
        param.add(this.cod_cliente); // 13
        if ( this.cod_repres_1 == 0 ) { // 14
            param.add( null );
        } else {
            param.add( this.cod_repres_1 );
        }
        if ( this.cod_repres_2 == 0 ) { // 15
            param.add( null );
        } else {
            param.add( this.cod_repres_2 );
        }
        if ( this.cod_repres_3 == 0 ) { // 16
            param.add( null );
        } else {
            param.add( this.cod_repres_3 );
        }
        param.add(1); // 17
        param.add(this.pct_comis_1); // 18
        param.add(this.pct_comis_2); // 19
        param.add(this.pct_comis_3); // 20
        param.add(null); // 21
        param.add(new BigDecimal(0)); // 22
        param.add(this.val_liq_parc); // 23
        param.add(this.val_bru_parc); // 24
        param.add(this.val_fat); // 25
        param.add((new Integer(pedido)).toString().trim()); // 26
        param.add("NF"); // 27
        param.add(null); // 28
        param.add(null); // 29
        param.add(null); // 30
        param.add(null); // 31
        param.add(null); // 32
        param.add(null); // 33
        // Emissão de boleto
        if ( emissao == vencimento ) { // 34
            param.add("N");
        } else {
            param.add("S");
        }
        param.add(1); // 35
        param.add("N"); // 36
        param.add("B"); // 37
        param.add("N"); // 38
        param.add(null); // 39
        param.add((new Integer(pedido)).toString().trim()); // 40
        param.add(null); // 41
        param.add(null); // 42
        param.add("CR$"); // 43
        param.add(null); // 44
        param.add("A"); // 45
        param.add("I"); // 46
        
        adoc.setParam( param );
        if ( adoc.Insert() != 1 ) {
            adoc.rollback();
            ok = false;
        } else {
            adoc.commit();
            ok = true;
        }
            
        adoc.setVarchar2CharSID(sysVariaveis.getSID());
        
        return ok;
    }

    public void setCodEmpresa(String pcodEmpresa) {
        this.cod_empresa = pcodEmpresa;
    }

    public void setPedido(int ppedido) {
        this.pedido = ppedido;
    }

    public void setParcela(int pparcela) {
        this.parcela = pparcela;
    }
    
    public void setLote(int plote) {
        this.lote = plote;
    }
    
    public void setVencimento(long pvenc) {
        this.vencimento = pvenc;
    }
    
    public void setCodCliente(String codcli) {
        this.cod_cliente = codcli;
    }
    
    public void setComis1(int codrepr, BigDecimal perc) {
        this.cod_repres_1 = codrepr;
        this.pct_comis_1 = perc;
    }
    
    public void setComis2(int codrepr, BigDecimal perc) {
        this.cod_repres_2 = codrepr;
        this.pct_comis_2 = perc;
    }
    
    public void setComis3(int codrepr, BigDecimal perc) {
        this.cod_repres_3 = codrepr;
        this.pct_comis_3 = perc;
    }
    
    public void setVrParcelaBruta( BigDecimal valor ) {
        this.val_bru_parc = valor;
    }

    public void setVrParcelaLiq( BigDecimal valor ) {
        this.val_liq_parc = valor;
    }

    public void setVrTotNF( BigDecimal valor ) {
        this.val_fat = valor;
    }
    
    public boolean Aberto(int pnumped) {
        tblADocum ad = new tblADocum();
        ad.setWhere("trim(num_pedido) = ?");
        
        List param = new ArrayList();
        param.add((new Integer(pnumped)).toString().trim());
        
        ad.setParam(param);
        
        return (!ad.Buscar());
    }
    
    public void setDatEmissao( long data ) {
        this.emissao = data;
    }
}
