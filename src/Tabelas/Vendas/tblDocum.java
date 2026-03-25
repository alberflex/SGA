package Tabelas.Vendas;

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
 * @author cmestre
 */

public class tblDocum extends Tabela {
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
    
    /** Creates a new instance of tblDocum */
    public tblDocum() {
        setTabelas("logix.docum");
        String[] vcampos = new String[] {
            "nvl(pct_comis_1, 0) as pct_comis_1",
            "nvl(pct_comis_2, 0) as pct_comis_2",
            "nvl(pct_comis_3, 0) as pct_comis_3",
            "num_docum_origem",
            "val_fat",
            "val_saldo",
            "cod_cliente"
        };

        String[] vtipos = new String[] {
            BIGDECIMAL,
            BIGDECIMAL,
            BIGDECIMAL,
            STRING,
            BIGDECIMAL,
            BIGDECIMAL,
            STRING
        };
        setCampos(vcampos);
        setTipos(vtipos);
        setVarchar2CharSID(sysVariaveis.getSID());
    }

    public boolean Incluir(String codEmpresa) {
        boolean ok = true;
        FormatarNumero fmt = new FormatarNumero();
        Date data = new Date();
        
        tblDocum adoc = new tblDocum();
        adoc.setAutoCommit(false);
        
        List param = new ArrayList();
        param.add( codEmpresa );
        param.add( lote );
        param.add( "M" );
        param.add( "I" );
        param.add( (new Integer(this.pedido)).toString().trim()+"/"+fmt.getValor(this.parcela, "00") );
        param.add( "DP" );
        data.setTime(emissao);
        param.add( (new Data()).getDate2SQLDate(data) );
        param.add( null );
        param.add( new BigDecimal(0) );
        data.setTime(vencimento);
        param.add( (new Data()).getDate2SQLDate(data) );
        param.add( null );
        param.add( null );
        param.add( this.cod_cliente );
        if ( this.cod_repres_1 == 0 ) {
            param.add( null );
        } else {
            param.add( this.cod_repres_1 );
        }
        if ( this.cod_repres_2 == 0 ) {
            param.add( null );
        } else {
            param.add( this.cod_repres_2 );
        }
        if ( this.cod_repres_3 == 0 ) {
            param.add( null );
        } else {
            param.add( this.cod_repres_3 );
        }
        param.add( 1 );
        param.add( this.pct_comis_1 );
        param.add( this.pct_comis_2 );
        param.add( this.pct_comis_3 );
        param.add( null );
        param.add( new BigDecimal(0) );
        param.add( this.val_liq_parc );
        param.add( this.val_bru_parc );
        param.add( this.val_fat );
        param.add( (new Integer(pedido)).toString().trim() );
        param.add( "NF" );
        param.add( null );
        param.add( null );
        param.add( null );
        param.add( null );
        param.add( null );
        param.add( null );
        // Emissão de boleto
        if ( emissao == vencimento ) {
            param.add( "N" );
        } else {
            param.add( "S" );
        }
        param.add( 1 );
        param.add( "N" );
        param.add( "B" );
        param.add( "N" );
        param.add( null );
        param.add( (new Integer(pedido)).toString().trim() );
        param.add( null );
        param.add( null );
        param.add( "CR$" );
        param.add( null );
        param.add( "A" );
        param.add( "I" );
        
        adoc.setParam( param );
        
        if ( adoc.Insert() != 1 ) {
            adoc.rollback();
            ok = false;
        }
        return ok;
    }

    public void setCodEmpresa(String pcodEmpresa){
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
    
    public boolean Aberto(int pnumped, String codEmpresa) {
        tblDocum ad = new tblDocum();
        ad.setWhere("num_pedido = ? and cod_empresa = ? ");
        List param = new ArrayList();
        param.add((new Integer(pnumped)).toString().trim());
        param.add(codEmpresa);
        ad.setParam(param);
        return ( !ad.Buscar() );
    }
    
    public void Filtrar(String num_docum_origem, String codEmpresa) {
        List param = new ArrayList();
        param.add(num_docum_origem);
        param.add(codEmpresa);
        setWhere("num_docum_origem = ? and cod_empresa = ?");
        setParam(param);
    }

    public void FiltrarNota(String num_docum_origem, String codEmpresa) {
        List param = new ArrayList();
        param.add(num_docum_origem);
        param.add(codEmpresa);
        setWhere("ies_tip_docum_orig = 'NF' and num_docum_origem = ? and cod_empresa = ? ");
        setParam(param);
    }
    
    public void setDatEmissao( long data ) {
        this.emissao = data;
    }
    
    
}