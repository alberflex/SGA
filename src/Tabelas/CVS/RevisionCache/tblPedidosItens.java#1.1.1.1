/*
 *   Os itens 500010.00 e 500020.00 não são considerados.
 *   A natureza de operação 222 do pedido indica brinde e também não poderá aparecer.
 */
package Tabelas;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import javax.swing.JOptionPane;
import API.sysVariaveis;
import java.sql.PreparedStatement;
import sistema.Tabela;
import util.Data;
import java.sql.Timestamp;
import sistema.Database;

/**
 *
 * @author fveloso
 */
public class tblPedidosItens extends Tabela {

    public static int TIPO_BATCH = 0;
    public static int TIPO_ONLINE = 1;

    /**
     * Creates a new instance of tblPedidosItens
     */
    public tblPedidosItens() {

        setTabelas("logix.pedidos p, logix.representante r, logix.clientes c, logix.ped_itens pi, logix.item i, logix.cond_pgto cp, logix.alb_pedidos ap, logix.alb_pedido_entrega e, logix.cond_pgto_item cpi");

        setCampos(new String[]{
                    "p.cod_empresa",
                    "p.num_pedido",
                    "p.cod_cliente",
                    "p.cod_repres",
                    "p.num_pedido_repres",
                    "p.cod_repres_adic",
                    "c.nom_cliente",
                    "c.num_cgc_cpf",
                    "c.ins_estadual",
                    "p.ies_sit_pedido",
                    "p.dat_emis_repres",
                    "p.cod_cnd_pgto",
                    "pi.cod_item",
                    "pi.prz_entrega",
                    "nvl(ap.vr_mercadoria, 0) as vr_mercadoria", 
                    "nvl(ap.vr_total, 0) as vr_total",
                    "e.dat_entrega",
                    "cp.den_cnd_pgto",
                    "p.ies_finalidade",
                    "p.cod_nat_oper",
                    "p.ies_comissao",
                    "p.dat_pedido",
                    "i.cod_familia",
                    "r.cod_repres",
                    "r.raz_social",
                    "p.num_pedido_cli" // --> #48482
                });

        setTipos(new String[]{
                    STRING,
                    INTEGER,
                    STRING,
                    INTEGER,
                    STRING,
                    INTEGER,
                    STRING,
                    STRING,
                    STRING,
                    STRING,
                    TIMESTAMP,
                    INTEGER,
                    STRING,
                    TIMESTAMP,
                    BIGDECIMAL,
                    BIGDECIMAL,
                    TIMESTAMP,
                    STRING,
                    INTEGER,
                    INTEGER,
                    STRING,
                    TIMESTAMP,
                    STRING,
                    STRING,
                    STRING,
                    STRING
                });

        setWhereFix("p.cod_empresa = pi.cod_empresa "
                + "and p.num_pedido = pi.num_pedido "
                + "and pi.cod_empresa = i.cod_empresa "
                + "and pi.cod_item = i.cod_item "
                + "and p.cod_cliente = c.cod_cliente "
                + "and p.cod_repres = r.cod_repres "
                + "and pi.qtd_pecas_solic - pi.qtd_pecas_cancel > pi.qtd_pecas_atend "
                + "and p.cod_cnd_pgto = cp.cod_cnd_pgto "
                + "and p.cod_empresa = ap.cod_empresa "
                + "and p.num_pedido = ap.num_pedido "
                + "and p.cod_empresa = e.cod_empresa (+) "
                + "and p.num_pedido = e.num_pedido (+) "
                + "and cp.cod_cnd_pgto = cpi.cod_cnd_pgto "
                + "and cpi.sequencia = 1 ");
        //"and p.cod_nat_oper < 1000");

        setOrder("p.num_pedido, pi.num_sequencia");
        setVarchar2CharSID(sysVariaveis.getSID());
    }

    
       
    public boolean alb_pr_dig_item_tabela_ped(int numpedido ) {
       try {
            Database db = new Database();
            if ( db.link() == null ) {
                db.Conectar();
            }
            PreparedStatement pmst = db.link().prepareCall("{call logix.alb_pr_dig_item_tabela_ped(?)}");
            pmst.setInt(1, numpedido);
            pmst.execute();
            
       } catch ( Exception exp ) { 
           exp.printStackTrace(); 
           return false;
       }
       return true;
    }
    
    
    public tblPedidosItens(int tipo) {

        if (tipo == TIPO_ONLINE) {

            setTabelas("logix.pedidos p, logix.representante r, logix.clientes c, logix.ped_itens pi, logix.item i, logix.cond_pgto cp, logix.alb_pedidos ap, logix.alb_pedido_entrega e, logix.cond_pgto_item cpi");

            setCampos(new String[]{
                        "p.cod_empresa",
                        "p.num_pedido",
                        "p.cod_cliente",
                        "p.cod_repres",
                        "p.num_pedido_repres",
                        "p.cod_repres_adic",
                        "c.nom_cliente",
                        "c.num_cgc_cpf",
                        "c.ins_estadual",
                        "p.ies_sit_pedido",
                        "p.dat_emis_repres",
                        "p.cod_cnd_pgto",
                        "pi.cod_item",
                        "pi.prz_entrega",  
                        "nvl(ap.vr_total, 0) as vr_total",
                        "e.dat_entrega",
                        "cp.den_cnd_pgto",
                        "p.ies_finalidade",
                        "p.cod_nat_oper",
                        "p.ies_comissao",
                        "p.dat_pedido",
                        "i.cod_familia",
                        "r.cod_repres",
                        "r.raz_social",
                        "p.num_pedido_cli" // --> #48541
                    });

            setTipos(new String[]{
                        STRING,
                        INTEGER,
                        STRING,
                        INTEGER,
                        STRING,
                        INTEGER,
                        STRING,
                        STRING,
                        STRING,
                        STRING,
                        TIMESTAMP,
                        INTEGER,
                        STRING,
                        TIMESTAMP,
                        BIGDECIMAL,
                        TIMESTAMP,
                        STRING,
                        INTEGER,
                        INTEGER,
                        STRING,
                        TIMESTAMP,
                        STRING,
                        STRING,
                        STRING,
                        STRING
                    });

            setWhereFix("p.cod_empresa = pi.cod_empresa "
                    + "and p.num_pedido = pi.num_pedido "
                    + "and pi.cod_empresa = i.cod_empresa "
                    + "and pi.cod_item = i.cod_item "
                    + "and p.cod_cliente = c.cod_cliente "
                    + "and p.cod_repres = r.cod_repres "
                    + "and pi.qtd_pecas_solic - pi.qtd_pecas_cancel > pi.qtd_pecas_atend "
                    + "and p.cod_cnd_pgto = cp.cod_cnd_pgto "
                    + "and p.cod_empresa = ap.cod_empresa "
                    + "and p.num_pedido = ap.num_pedido "
                    + "and p.cod_empresa = e.cod_empresa (+) "
                    + "and p.num_pedido = e.num_pedido (+) "
                    + "and cp.cod_cnd_pgto = cpi.cod_cnd_pgto "
                    + "and cpi.sequencia = 1 ");
            //"and p.cod_nat_oper < 1000");

            setOrder("p.num_pedido, pi.num_sequencia");
            setVarchar2CharSID(sysVariaveis.getSID());
        }

        if (tipo == TIPO_BATCH) {

            setTabelas("logix.pedido_dig_mest p, logix.representante r, logix.clientes c, logix.pedido_dig_item pi, logix.item i, logix.cond_pgto cp, logix.cond_pgto_item cpi");

            setCampos(new String[]{
                        "p.cod_empresa",
                        "p.num_pedido",
                        "p.cod_cliente",
                        "p.cod_repres",
                        "p.num_pedido_repres",
                        "p.cod_repres_adic",
                        "c.nom_cliente",
                        "c.num_cgc_cpf",
                        "c.ins_estadual",
                        "p.ies_sit_pedido",
                        "p.dat_emis_repres",
                        "p.cod_cnd_pgto",
                        "pi.cod_item",
                        "pi.prz_entrega",
                        "cp.den_cnd_pgto",
                        "p.ies_finalidade",
                        "p.cod_nat_oper",
                        "p.ies_comissao",
                        "i.cod_familia",
                        "r.cod_repres",
                        "r.raz_social",
                        "p.num_pedido_cli" // --> #48541
                    });

            setTipos(new String[]{
                        STRING,
                        INTEGER,
                        STRING,
                        INTEGER,
                        STRING,
                        INTEGER,
                        STRING,
                        STRING,
                        STRING,
                        STRING,
                        TIMESTAMP,
                        INTEGER,
                        STRING,
                        TIMESTAMP,
                        STRING,
                        INTEGER,
                        INTEGER,
                        STRING,
                        STRING,
                        STRING,
                        STRING,
                        STRING
                    });

            setWhereFix("p.cod_empresa = pi.cod_empresa "
                    + "and p.num_pedido = pi.num_pedido "
                    + "and pi.cod_empresa = i.cod_empresa "
                    + "and pi.cod_item = i.cod_item "
                    + "and p.cod_cliente = c.cod_cliente "
                    + "and p.cod_repres = r.cod_repres "
                    + "and p.cod_cnd_pgto = cp.cod_cnd_pgto "
                    + "and cp.cod_cnd_pgto = cpi.cod_cnd_pgto "
                    + "and cpi.sequencia = 1 ");

            setOrder("p.num_pedido, pi.num_sequencia");
            setVarchar2CharSID(sysVariaveis.getSID());
        }

    }

    public void setFiltraDDP(String codEmpresa) {
        setWhereFix("p.num_pedido = pi.num_pedido "
                + "and pi.cod_item = i.cod_item "
                + "and p.cod_cliente = c.cod_cliente "
                + "and p.cod_repres = r.cod_repres "
                + "and pi.qtd_pecas_solic - pi.qtd_pecas_cancel > pi.qtd_pecas_atend "
                + "and p.cod_cnd_pgto = cp.cod_cnd_pgto "
                + "and p.num_pedido = ap.num_pedido "
                + "and cp.ies_emite_dupl = 'N' "
                + "and cp.den_cnd_pgto like '%DDP%' "
                + "and p.cod_empresa = e.cod_empresa (+) "
                + "and p.num_pedido = e.num_pedido (+) "
                + "and cp.cod_cnd_pgto = cpi.cod_cnd_pgto "
                + "and cpi.sequencia = 1 "
                + "and p.cod_empresa = ? ");

        List paramPed = new ArrayList();
        paramPed.add(codEmpresa);


        this.setParam(paramPed);
    }

    // Filtra por pedidos ddp's e antecipados
    // #49981 - Incluido filtro por pedidos de sinal - icorrea - 12/03/2020
    public void setFiltraDDPAntecSinal(String codEmpresa) {
        setWhereFix("p.num_pedido = pi.num_pedido "
                + "and pi.cod_item = i.cod_item "
                + "and p.cod_cliente = c.cod_cliente "
                + "and p.cod_repres = r.cod_repres "
                + "and pi.qtd_pecas_solic - pi.qtd_pecas_cancel > pi.qtd_pecas_atend "
                + "and p.cod_cnd_pgto = cp.cod_cnd_pgto "
                + "and p.num_pedido = ap.num_pedido "
                + "and p.cod_empresa = e.cod_empresa (+) "
                + "and p.num_pedido = e.num_pedido (+) "
                + "and ((cp.den_cnd_pgto like '%DDP%' and cp.ies_emite_dupl = 'N') OR (cpi.qtd_dias_sd = 0 and cpi.cod_cnd_pgto <> '999')"
                + "     OR (cp.den_cnd_pgto like '%SINAL%')) "
                + "and cp.cod_cnd_pgto = cpi.cod_cnd_pgto "
                + "and cpi.sequencia = 1 "
                + "and p.cod_empresa = ? ");

        List paramPed = new ArrayList();
        paramPed.add(codEmpresa);


        this.setParam(paramPed);
    }

    public void setFiltraDDPAntecipadoFinanc(String codEmpresa) {
        setTabelas("logix.pedidos p, logix.clientes c, logix.representante r, logix.ped_itens pi, logix.item i, logix.cond_pgto cp, logix.alb_pedidos ap, logix.alb_pedido_entrega e, logix.cond_pgto_item cpi, logix.alb_comis_controle acc");
        setWhereFix("p.num_pedido = pi.num_pedido "
                + "and pi.cod_item = i.cod_item "
                + "and p.cod_cliente = c.cod_cliente "
                + "and p.cod_repres = r.cod_repres "
                + "and pi.qtd_pecas_solic - pi.qtd_pecas_cancel > pi.qtd_pecas_atend "
                + "and p.cod_cnd_pgto = cp.cod_cnd_pgto "
                + "and p.num_pedido = ap.num_pedido "
                + "and p.cod_empresa = e.cod_empresa (+) "
                + "and p.num_pedido = e.num_pedido (+) "
                + "and ((cp.den_cnd_pgto like '%DDP%' and cp.ies_emite_dupl = 'N') OR (cpi.qtd_dias_sd = 0 and cpi.cod_cnd_pgto <> '999')) "
                + "and cp.cod_cnd_pgto = cpi.cod_cnd_pgto "
                + "and cpi.sequencia = 1 "
                + "and acc.cod_empresa = pi.cod_empresa "
                + "and acc.num_pedido = pi.num_pedido "
                + "and acc.versao_atual = 'S' "
                + "and acc.aprovado = 'S' "
                + "and (acc.aprova_financ = 'N' or acc.aprova_financ is null) "
                + "and acc.rev_fin_user is null "
                + "and p.cod_empresa = ? ");

        List paramPed = new ArrayList();
        paramPed.add(codEmpresa);


        this.setParam(paramPed);
    }

    public void setFiltraDDPAntecipadoExped(String codEmpresa) {
        setTabelas("logix.pedidos p, logix.clientes c, logix.ped_itens pi, logix.item i, logix.cond_pgto cp, logix.alb_pedidos ap, logix.alb_pedido_entrega e, logix.cond_pgto_item cpi, logix.alb_comis_controle acc");
        setWhereFix("p.num_pedido = pi.num_pedido "
                + "and pi.cod_item = i.cod_item "
                + "and p.cod_cliente = c.cod_cliente "
                + "and p.cod_repres = r.cod_repres "
                + "and pi.qtd_pecas_solic - pi.qtd_pecas_cancel > pi.qtd_pecas_atend "
                + "and p.cod_cnd_pgto = cp.cod_cnd_pgto "
                + "and p.num_pedido = ap.num_pedido "
                + "and p.cod_empresa = e.cod_empresa (+) "
                + "and p.num_pedido = e.num_pedido (+) "
                + "and ((cp.den_cnd_pgto like '%DDP%' and cp.ies_emite_dupl = 'N') OR (cpi.qtd_dias_sd = 0 and cpi.cod_cnd_pgto <> '999')) "
                + "and cp.cod_cnd_pgto = cpi.cod_cnd_pgto "
                + "and cpi.sequencia = 1 "
                + "and acc.cod_empresa(+) = pi.cod_empresa "
                + "and acc.num_pedido(+) = pi.num_pedido "
                + "and (acc.versao_atual = 'S' or acc.versao_atual is null) "
                + "and (acc.aprova_exped = 'N' or acc.aprova_exped is null) "
                //"and acc.aprovado = 'S' " +
                //"and acc.aprova_financ = 'S' " +
                + "and p.cod_empresa = ? ");

        List paramPed = new ArrayList();
        paramPed.add(codEmpresa);


        this.setParam(paramPed);
    }

    public void setFiltraNoDDP(String codEmpresa) {
        setWhereFix("p.num_pedido = pi.num_pedido "
                + "and pi.cod_item = i.cod_item "
                + "and p.cod_cliente = c.cod_cliente "
                + "and p.cod_repres = r.cod_repres "
                + "and pi.qtd_pecas_solic - pi.qtd_pecas_cancel > pi.qtd_pecas_atend "
                + "and p.cod_cnd_pgto = cp.cod_cnd_pgto "
                + "and p.num_pedido = ap.num_pedido "
                + "and not cp.den_cnd_pgto like '%DDP%' "
                + "and p.cod_empresa = e.cod_empresa (+) "
                + "and p.num_pedido = e.num_pedido (+) "
                + "and cp.cod_cnd_pgto = cpi.cod_cnd_pgto "
                + "and cpi.sequencia = 1 "
                + "and p.cod_empresa = ? ");

        List paramPed = new ArrayList();
        paramPed.add(codEmpresa);


        this.setParam(paramPed);
    }

    // Filtra por pedidos não ddp's e não antecipados
    // #49981 - Incluido para não filtrar pedidos de sinal - icorrea - 12/03/2020
    public void setFiltraNoDDPAntecSinal(String codEmpresa) {
        setWhereFix("p.num_pedido = pi.num_pedido "
                + "and pi.cod_item = i.cod_item "
                + "and p.cod_cliente = c.cod_cliente "
                + "and p.cod_repres = r.cod_repres "
                + "and pi.qtd_pecas_solic - pi.qtd_pecas_cancel > pi.qtd_pecas_atend "
                + "and p.cod_cnd_pgto = cp.cod_cnd_pgto "
                + "and p.num_pedido = ap.num_pedido "
                + "and p.cod_empresa = e.cod_empresa (+) "
                + "and p.num_pedido = e.num_pedido (+) "
                + "and not ((cp.den_cnd_pgto like '%DDP%' AND cp.ies_emite_dupl = 'N') OR (cpi.qtd_dias_sd = 0 AND cpi.cod_cnd_pgto <> '999')"
                + "         OR cp.den_cnd_pgto like '%SINAL%') "
                + "and cp.cod_cnd_pgto = cpi.cod_cnd_pgto "
                + "and cpi.sequencia = 1 "
                + "and p.cod_empresa = ? ");

        List paramPed = new ArrayList();
        paramPed.add(codEmpresa);


        this.setParam(paramPed);
    }

    public void setFiltraNoDDPAntecipadoFinanc(String codEmpresa) {
        setTabelas("logix.pedidos p, logix.clientes c, logix.representante r, logix.ped_itens pi, logix.item i, logix.cond_pgto cp, logix.alb_pedidos ap, logix.alb_pedido_entrega e, logix.cond_pgto_item cpi, logix.alb_comis_controle acc");
        setWhereFix("p.num_pedido = pi.num_pedido "
                + "and pi.cod_item = i.cod_item "
                + "and p.cod_cliente = c.cod_cliente "
                + "and p.cod_repres = r.cod_repres "
                + "and pi.qtd_pecas_solic - pi.qtd_pecas_cancel > pi.qtd_pecas_atend "
                + "and p.cod_cnd_pgto = cp.cod_cnd_pgto "
                + "and p.num_pedido = ap.num_pedido "
                + "and p.cod_empresa = e.cod_empresa (+) "
                + "and p.num_pedido = e.num_pedido (+) "
                + "and not ((cp.den_cnd_pgto like '%DDP%' AND cp.ies_emite_dupl = 'N') OR (cpi.qtd_dias_sd = 0 AND cpi.cod_cnd_pgto <> '999')) "
                + "and cp.cod_cnd_pgto = cpi.cod_cnd_pgto "
                + "and cpi.sequencia = 1 "
                + "and acc.cod_empresa = pi.cod_empresa "
                + "and acc.num_pedido = pi.num_pedido "
                + "and acc.versao_atual = 'S' "
                + "and acc.aprovado = 'S' "
                + "and (acc.aprova_financ = 'N' or acc.aprova_financ is null) "
                + "and acc.rev_fin_user is null "
                + "and p.cod_empresa = ? ");

        List paramPed = new ArrayList();
        paramPed.add(codEmpresa);


        this.setParam(paramPed);
    }

    public void setFiltraNoDDPAntecipadoExped(String codEmpresa) {
        setTabelas("logix.pedidos p, logix.clientes c, logix.ped_itens pi, logix.item i, logix.cond_pgto cp, logix.alb_pedidos ap, logix.alb_pedido_entrega e, logix.cond_pgto_item cpi, logix.alb_comis_controle acc");
        setWhereFix("p.num_pedido = pi.num_pedido "
                + "and pi.cod_item = i.cod_item "
                + "and p.cod_cliente = c.cod_cliente "
                + "and p.cod_repres = r.cod_repres "
                + "and pi.qtd_pecas_solic - pi.qtd_pecas_cancel > pi.qtd_pecas_atend "
                + "and p.cod_cnd_pgto = cp.cod_cnd_pgto "
                + "and p.num_pedido = ap.num_pedido "
                + "and p.cod_empresa = e.cod_empresa (+) "
                + "and p.num_pedido = e.num_pedido (+) "
                + "and not ((cp.den_cnd_pgto like '%DDP%' AND cp.ies_emite_dupl = 'N') OR (cpi.qtd_dias_sd = 0 AND cpi.cod_cnd_pgto <> '999')) "
                + "and cp.cod_cnd_pgto = cpi.cod_cnd_pgto "
                + "and cpi.sequencia = 1 "
                + "and acc.cod_empresa(+) = pi.cod_empresa "
                + "and acc.num_pedido(+) = pi.num_pedido "
                + "and (acc.versao_atual = 'S' or acc.versao_atual is null) "
                + "and (acc.aprova_exped = 'N' or acc.aprova_exped is null) "
                //"and acc.aprovado = 'S' " +
                //"and acc.aprova_financ = 'S' " +
                + "and p.cod_empresa = ? ");

        List paramPed = new ArrayList();
        paramPed.add(codEmpresa);


        this.setParam(paramPed);
    }

    // Filtra por um pedido
    public void Filtrar(int num_pedido, String codEmpresa) {
        this.setWhere("p.num_pedido = ? and p.cod_empresa = ? ");

        List lstCnd = new ArrayList();
        lstCnd.add(num_pedido);
        lstCnd.add(codEmpresa);

        this.setParam(lstCnd);
    }

    // Filtra por intervalo de pedidos
    public void Filtrar(String codEmpresa, int de_pedido, int ate_pedido) {
        this.setWhere("p.cod_empresa = ? and p.num_pedido between ? and ?");

        List paramPed = new ArrayList();
        paramPed.add(codEmpresa);
        paramPed.add(de_pedido);
        paramPed.add(ate_pedido);

        this.setParam(paramPed);
    }

    // Filtra por intervalo de datas
    public void Filtrar(String codEmpresa, String de_data, String ate_data) {
        this.setWhere("p.cod_empresa = ? and pi.prz_entrega between ? and ?");

        List paramPed = new ArrayList();
        paramPed.add(codEmpresa);
        paramPed.add((new Data()).getDate2Timestamp((new Data()).getDateSQL(de_data, "dd/MM/yyy")));
        paramPed.add((new Data()).getDate2Timestamp((new Data()).getDateSQL(ate_data, "dd/MM/yyy")));

        this.setParam(paramPed);
    }

    public boolean filtraApontado(String codEmpresa, int num_pedido) {

        Tabela tmpBloqueado = new Tabela();
        tmpBloqueado.setTabelas("logix.alb_pedido_montagem");
        tmpBloqueado.setCampos(new String[]{"num_pedido"});
        tmpBloqueado.setTipos(new String[]{INTEGER});

        List paramPed = new ArrayList();
        paramPed.add(codEmpresa);
        paramPed.add(num_pedido);

        tmpBloqueado.setWhere("cod_empresa = ? and num_pedido = ?");
        tmpBloqueado.setAutoCommit(false);
        tmpBloqueado.setParam(paramPed);

        if (tmpBloqueado.Buscar()) {
            return true;
        } else {
            return false;
        }
    }

    public boolean filtraBloqueado(String codEmpresa, int num_pedido) {

        Tabela tmpBloqueado = new Tabela();
        tmpBloqueado.setTabelas("logix.alb_pedido_bloq");
        tmpBloqueado.setCampos(new String[]{"num_pedido"});
        tmpBloqueado.setTipos(new String[]{INTEGER});

        List paramPed = new ArrayList();
        paramPed.add(codEmpresa);
        paramPed.add(num_pedido);

        tmpBloqueado.setWhere("cod_empresa = ? and dat_unlock IS NULL and num_pedido = ?");
        tmpBloqueado.setAutoCommit(false);
        tmpBloqueado.setParam(paramPed);

        if (tmpBloqueado.Buscar()) {
            return true;
        } else {
            return false;
        }
    }

    // Reduz quantidade de campos (tira o cod_item)
    public void ReduzirCampos() {
        setCampos(new String[]{
                    "p.cod_empresa",
                    "p.num_pedido",
                    "p.cod_cliente",
                    "p.cod_repres",
                    "p.num_pedido_repres",
                    "p.cod_repres_adic",
                    "c.nom_cliente",
                    "c.num_cgc_cpf",
                    "c.ins_estadual",
                    "p.ies_sit_pedido",
                    "p.dat_emis_repres",
                    "p.cod_cnd_pgto",
                    "pi.prz_entrega",
                    "ap.vr_total",
                    "e.dat_entrega",
                    "cp.den_cnd_pgto",
                    "p.ies_finalidade",
                    "p.cod_nat_oper",
                    "p.ies_comissao"
                });

        setTipos(new String[]{STRING,
                    INTEGER,
                    STRING,
                    INTEGER,
                    INTEGER,
                    STRING,
                    STRING,
                    STRING,
                    STRING,
                    STRING,
                    TIMESTAMP,
                    INTEGER,
                    TIMESTAMP,
                    BIGDECIMAL,
                    TIMESTAMP,
                    STRING,
                    INTEGER,
                    INTEGER,
                    STRING
                });
    }

    public boolean setComissao(int num_pedido, BigDecimal comissao, String codEmpresa) {

        Tabela tmpPedido = new Tabela();
        tmpPedido.setTabelas("logix.pedidos");
        tmpPedido.setCampos(new String[]{"pct_comissao"});
        tmpPedido.setTipos(new String[]{BIGDECIMAL});

        List paramPed = new ArrayList();
        paramPed.add(comissao);
        paramPed.add(num_pedido);
        paramPed.add(codEmpresa);

        tmpPedido.setWhere("num_pedido = ? and cod_empresa = ? ");
        tmpPedido.setAutoCommit(false);
        tmpPedido.setParam(paramPed);
        if (tmpPedido.Update() == 1) {
            tmpPedido.commit();
            return true;
        } else {
            tmpPedido.rollback();
            System.out.println(tmpPedido.Erro);
            JOptionPane.showMessageDialog(null, "Erro ao atualizar comissão\n"+tmpPedido.Erro);
        }
        return false;
    }

    public long getDataLimite(int num_pedido, String codEmpresa) {

        Tabela tmpPedido = new Tabela();
        tmpPedido.setTabelas("logix.pedidos");
        tmpPedido.setCampos(new String[]{"dat_pedido"});
        tmpPedido.setTipos(new String[]{TIMESTAMP});

        List paramPed = new ArrayList();
        paramPed.add(num_pedido);
        paramPed.add(codEmpresa);

        tmpPedido.setWhere("num_pedido = ? and cod_empresa = ? ");
        tmpPedido.setParam(paramPed);

        long datalimite = (new Date()).getTime();

        if (tmpPedido.Buscar()) {
            Data data = new Data();
            data.setData(tmpPedido.getTimestamp("dat_pedido"));
            data.setData(data.getSomaDias(data.getDate(), isEspecial(codEmpresa, num_pedido) ? sysVariaveis.getPrazoPedidoEspecial() : sysVariaveis.getPrazoPedidoNormal()));
            datalimite = data.getLong();
        }

        return datalimite;

    }
    
    public long getDataProducao(int num_pedido, String codEmpresa) {

        Tabela tmpPedido = new Tabela();
        tmpPedido.setTabelas("logix.alb_mrp_dem_grade");
        tmpPedido.setCampos(new String[]{"prz_entrega"});
        tmpPedido.setTipos(new String[]{TIMESTAMP});

        List paramPed = new ArrayList();
        paramPed.add(num_pedido);
        paramPed.add(codEmpresa);

        tmpPedido.setWhere("num_docum = ? and cod_empresa = ? ");
        tmpPedido.setParam(paramPed);

        long dataprod = (new Date()).getTime();

        if (tmpPedido.Buscar()) {
            Data data = new Data();
            data.setData(tmpPedido.getTimestamp("prz_entrega"));            
            dataprod = data.getLong();
        }

        return dataprod;

    }

    public void AtualizaTotal(int num_pedido, String codEmpresa) {

        Tabela tmpPedido = new Tabela();
        tmpPedido.setTabelas("logix.pedidos");
        tmpPedido.setCampos(new String[]{"ies_sit_pedido"});
        tmpPedido.setTipos(new String[]{STRING});

        List paramPed = new ArrayList();
        paramPed.add(num_pedido);
        paramPed.add(codEmpresa);

        tmpPedido.setWhere("num_pedido = ? and cod_empresa = ?");
        tmpPedido.setParam(paramPed);

        if (tmpPedido.Buscar()) {
            String situacao = tmpPedido.getString("ies_sit_pedido");

            // faz update para acionar o gatilho que atualiza os totais
            tmpPedido.Clear();
            paramPed.clear();

            paramPed.add(situacao);
            paramPed.add(num_pedido);
            paramPed.add(codEmpresa);

            tmpPedido.setWhere("num_pedido = ? and cod_empresa = ?");
            tmpPedido.setParam(paramPed);

            tmpPedido.Update();
        }
    }

    public void setExibirTodos() {
        this.setWhereFix("p.num_pedido = pi.num_pedido "
                + "and pi.cod_item = i.cod_item "
                + "and p.cod_cliente = c.cod_cliente "
                + "and p.cod_repres = r.cod_repres "
                + "and p.cod_cnd_pgto = cp.cod_cnd_pgto "
                + "and p.num_pedido = ap.num_pedido "
                + "and not cp.den_cnd_pgto like '%DDP%' "
                + "and p.cod_empresa = e.cod_empresa (+) "
                + "and p.num_pedido = e.num_pedido (+) "
                + "and cp.cod_cnd_pgto = cpi.cod_cnd_pgto "
                + "and cpi.sequencia = 1 ");
    }

    public void setExibirAbertos() {
        this.setWhereFix("p.num_pedido = pi.num_pedido "
                + "and pi.cod_item = i.cod_item "
                + "and p.cod_cliente = c.cod_cliente "
                + "and p.cod_repres = r.cod_repres "
                + "and pi.qtd_pecas_solic - pi.qtd_pecas_cancel > pi.qtd_pecas_atend "
                + "and p.cod_cnd_pgto = cp.cod_cnd_pgto "
                + "and p.num_pedido = ap.num_pedido "
                + "and not cp.den_cnd_pgto like '%DDP%' "
                + "and p.cod_empresa = e.cod_empresa (+) "
                + "and p.num_pedido = e.num_pedido (+) "
                + "and cp.cod_cnd_pgto = cpi.cod_cnd_pgto "
                + "and cpi.sequencia = 1 ");
    }

    // Modifica data de entrega do pedido
    public void setEntrega(int num_pedido, String data_dd_mm_yyyy, String codEmpresa) {

        Data ctrlData = new Data();
        ctrlData.setData((new Data()).getDateSQL(data_dd_mm_yyyy, "dd/mm/yyyy").getTime());
        Data datalimite = new Data();
        datalimite.setData((new tblPedidosItens()).getDataLimite(num_pedido, codEmpresa));
        if (ctrlData.getTrunc() > datalimite.getTrunc()) {
            JOptionPane.showMessageDialog(null, "Atenção!!!\n\nA data de entrega prevista para o pedido " + num_pedido + "\né superior a data limite permitida.", "Estouro de Data Limite", JOptionPane.WARNING_MESSAGE);
        }

        Tabela tblGrava = new Tabela();
        tblGrava.setTabelas("logix.ped_itens");
        tblGrava.setCampos(new String[]{"prz_entrega"});
        tblGrava.setTipos(new String[]{TIMESTAMP});
        List paramGrava = new ArrayList();
        paramGrava.add(codEmpresa);
        paramGrava.add(num_pedido);
        tblGrava.setWhere("cod_empresa = ? and num_pedido = ? and qtd_pecas_solic - qtd_pecas_cancel > qtd_pecas_atend");
        tblGrava.setParam(paramGrava);

        if (tblGrava.Buscar()) {

            // Cria Log de alteração
            tblEntregaLog log = new tblEntregaLog();
            Timestamp dtaanterior = tblGrava.getTimestamp("prz_entrega");
            log.setLog(codEmpresa, num_pedido, dtaanterior, data_dd_mm_yyyy, "PRODUCAO");

            // Configura valores de parâmetros
            paramGrava.clear();
            paramGrava.add((new Data()).getDate2Timestamp((new Data()).getDateSQL(data_dd_mm_yyyy, "dd/MM/yyyy")));
            paramGrava.add(codEmpresa);
            paramGrava.add(num_pedido);

            Tabela ped_itens = new Tabela();
            ped_itens.setTabelas("logix.ped_itens");
            ped_itens.setCampos(new String[]{"prz_entrega"});
            ped_itens.setTipos(new String[]{TIMESTAMP});
            ped_itens.setWhere("cod_empresa = ? and num_pedido = ?");
            ped_itens.setParam(paramGrava);
            ped_itens.setAutoCommit(true);
            ped_itens.Update();

            // Atualiza tabela ordens
            Tabela ordens = new Tabela();
            ordens.setTabelas("logix.ordens");
            ordens.setCampos(new String[]{"dat_entrega"});
            ordens.setTipos(new String[]{TIMESTAMP});
            ordens.setWhere("cod_empresa = ? and trim(num_docum) = trim(to_char(?))");
            ordens.setParam(paramGrava);
            ordens.setAutoCommit(true);
            ordens.Update();

            // Atualiza tabela mrp_dem_grade
            Tabela mrp_dem_grade = new Tabela();
            mrp_dem_grade.setTabelas("logix.mrp_dem_grade");
            mrp_dem_grade.setCampos(new String[]{"prz_entrega"});
            mrp_dem_grade.setTipos(new String[]{TIMESTAMP});
            mrp_dem_grade.setWhere("cod_empresa = ? and trim(num_docum) = trim(to_char(?))");
            mrp_dem_grade.setParam(paramGrava);
            mrp_dem_grade.setAutoCommit(true);
            mrp_dem_grade.Update();

            /* Retirado pois não é mais utilizado a tabela PED_DEM_GRADE no Logix 12 - icorrea - 07/06/2018
            // Atualiza tabela ped_dem_grade
            Tabela ped_dem_grade = new Tabela();
            ped_dem_grade.setTabelas("logix.ped_dem_grade");
            ped_dem_grade.setCampos(new String[]{"prz_entrega"});
            ped_dem_grade.setTipos(new String[]{TIMESTAMP});
            ped_dem_grade.setWhere("cod_empresa = ? and trim(num_pedido) = trim(to_char(?))");
            ped_dem_grade.setParam(paramGrava);
            ped_dem_grade.setAutoCommit(true);
            ped_dem_grade.Update(); */

        } else {
            JOptionPane.showMessageDialog(null, "O Pedido selecionado não foi encontrado!", "ERRO!", JOptionPane.ERROR_MESSAGE);
        }
    }

    // Modifica data de entrega do pedido
    @SuppressWarnings("unchecked")
    public void setEntrega(int num_pedido, String data_dd_mm_yyyy, boolean permissaoIncluir, String usuario, String codEmpresa) {

        if (permissaoIncluir) {

            Data ctrlData = new Data();
            ctrlData.setData((new Data()).getDateSQL(data_dd_mm_yyyy, "dd/mm/yyyy").getTime());
            Data datalimite = new Data();
            datalimite.setData((new tblPedidosItens()).getDataLimite(num_pedido, codEmpresa));
            if (ctrlData.getTrunc() > datalimite.getTrunc()) {
                JOptionPane.showMessageDialog(null, "Atenção!!!\n\nA data de entrega prevista para o pedido " + num_pedido + "\né superior a data limite permitida.", "Estouro de Data Limite", JOptionPane.WARNING_MESSAGE);
            }

            /* Tabela tblGrava = new Tabela();
             tblGrava.setTabelas("logix.ped_itens");
             tblGrava.setCampos(new String[]{"prz_entrega"});
             tblGrava.setTipos(new String[]{TIMESTAMP});
             List paramGrava = new ArrayList();
             paramGrava.add(num_pedido);
             tblGrava.setWhere("cod_empresa = '01' and num_pedido = ? and qtd_pecas_solic - qtd_pecas_cancel > qtd_pecas_atend");
             tblGrava.setParam(paramGrava);*/

            Tabela alb_ped_agenda = new Tabela();
            alb_ped_agenda.setTabelas("logix.alb_pedido_agenda");
            alb_ped_agenda.setCampos(new String[]{"dat_prog", "den_motivo"});
            alb_ped_agenda.setTipos(new String[]{TIMESTAMP, STRING});
            List paramGrava1 = new ArrayList();
            paramGrava1.add(codEmpresa);
            paramGrava1.add(num_pedido);
            alb_ped_agenda.setWhere("cod_empresa = ? and trim(num_pedido) = trim(?)");
            alb_ped_agenda.setParam(paramGrava1);

            //tblGrava.setDEBUG(true);

            if (alb_ped_agenda.Buscar()) {
                String descricao = alb_ped_agenda.getString("den_motivo");
                if ("PROGRAMACAO AUTOMATICA".equals(descricao.trim())) {
                    descricao = " ";
                }
                paramGrava1.clear();
                paramGrava1.add((new Data()).getDate2Timestamp((new Data()).getDateSQL(data_dd_mm_yyyy, "dd/MM/yyyy")));
                paramGrava1.add(descricao);
                paramGrava1.add(codEmpresa);
                paramGrava1.add(num_pedido);

                // Atualiza tabela alb_pedido_agenda
            /*Tabela alb_pedido_agenda = new Tabela();
                 alb_pedido_agenda.setTabelas("logix.alb_pedido_agenda");
                 alb_pedido_agenda.setCampos(new String[]{"dat_prog"});
                 alb_pedido_agenda.setTipos(new String[]{TIMESTAMP});
                 alb_pedido_agenda.setWhere("cod_empresa = '01' and trim(num_pedido) = trim(?)");
                 alb_pedido_agenda.setParam(paramGrava);*/
                //if(alb_pedido_agenda.Buscar()){
                //String descricao = alb_pedido_agenda.getString("den_motivo");
                // if("PROGRAMACAO AUTOMATICA".equals(descricao)){
                //     descricao = "";
                //  }

                //}
                alb_ped_agenda.setDEBUG(true);
                alb_ped_agenda.setAutoCommit(true);
                alb_ped_agenda.Update();

                //  }
            } else {

                Tabela alb_pedido_agenda = new Tabela();
                alb_pedido_agenda.setTabelas("logix.alb_pedido_agenda");
                alb_pedido_agenda.setCampos(new String[]{"cod_empresa, num_pedido, dat_prog, den_motivo"});
                alb_pedido_agenda.setTipos(new String[]{TIMESTAMP});
                alb_pedido_agenda.setWhere("cod_empresa = ? and trim(num_pedido) = trim(?)");

                paramGrava1.clear();
                paramGrava1.add(codEmpresa);
                paramGrava1.add(num_pedido);
                paramGrava1.add((new Data()).getDate2Timestamp((new Data()).getDateSQL(data_dd_mm_yyyy, "dd/MM/yyyy")));
                paramGrava1.add(" ");
                alb_pedido_agenda.setParam(paramGrava1);
                alb_pedido_agenda.setAutoCommit(false);

                //alb_pedido_agenda.setDEBUG(true);

                if (alb_pedido_agenda.Insert() != 1) {
                    alb_pedido_agenda.rollback();
                    alb_pedido_agenda.setAutoCommit(true);
                    JOptionPane.showMessageDialog(null, "Erro ao inserir a data programanda na tabela.", "ERRO!", JOptionPane.ERROR_MESSAGE);
                } else {
                    alb_pedido_agenda.commit();
                    alb_pedido_agenda.setAutoCommit(true);
                }

                JOptionPane.showMessageDialog(null, "Foi inserido um programa para este num pedido !", "INFORMAÇÃO!", JOptionPane.INFORMATION_MESSAGE);
            }
        } else {
            JOptionPane.showMessageDialog(null, "Seu Usuario não tem permissão para alterar \n"
                    + " a data programada do pedido!", "ERRO!", JOptionPane.ERROR_MESSAGE);
        }
    }

    // Método retorna pedidos em aberto distintos por móveis e estofados (exclusivo para expedição)
    public void setFiltrarAbertosExpedicao(Data datInicial, Data datFinal, String codEmpresa, boolean fo) {

        //setTabelas("logix.pedidos p, logix.representante r, logix.clientes c, logix.ped_itens pi, logix.item i, logix.alb_comis_controle cc, logix.alb_fvlecom_item_estoque a");
        setTabelas("logix.pedidos p, logix.representante r, logix.clientes c, logix.ped_itens pi, logix.item i, logix.alb_comis_controle cc, ALB_FAMILIA_RELAC a");

        setCampos(new String[]{
                    "p.cod_empresa",
                    "p.num_pedido",
                    "p.ies_sit_pedido",
                    "p.num_pedido_repres",
                    "c.nom_cliente",
                    "pi.prz_entrega",
                    "r.cod_repres",
                    "r.raz_social",
                    "p.cod_nat_oper",
                    "Decode(a.COD_FAMILIA_RES, 2, 'E', 'M') as tipo_item"
                });

        setTipos(new String[]{
                    STRING,
                    INTEGER,
                    STRING,
                    STRING,
                    STRING,
                    TIMESTAMP,
                    STRING,
                    STRING,
                    INTEGER,
                    STRING
                });

        String where = "          p.num_pedido = pi.num_pedido "
                + " and      pi.cod_item = i.cod_item "
                + " AND      PI.COD_EMPRESA = I.COD_EMPRESA "
                + " and      p.cod_cliente = c.cod_cliente "
                + " and      p.cod_repres = r.cod_repres "
                + " and      p.cod_empresa = cc.cod_empresa(+) "
                + " and      p.num_pedido = cc.num_pedido(+) "
                + " and      (cc.versao_atual = 'S' or cc.versao_atual is null) "
                + " and      (cc.aprova_exped = 'N' or cc.aprova_exped is null) "
                + " and      pi.qtd_pecas_solic - pi.qtd_pecas_cancel > pi.qtd_pecas_atend "
                + " AND      i.cod_item not in ('500010.00', '500020.00') "
                + " and      i.cod_empresa = a.cod_empresa(+)"
                + " and      i.cod_familia = a.cod_familia(+)";
        if (fo) {
            where += " and  p.cod_nat_oper in (SELECT COD_NAT_OPER FROM ALB_NATUREZA_FO) ";
            /*where += " and  pi.cod_empresa = a.cod_empresa  "
             + " and pi.cod_item = a.cod_item";*/
        } 
        /* Retirado else - #47576 - Foi tirado bloqueio referente a nat. operacao 222 - 27/11/2018 - icorrea 
         * else {
            where += " AND      p.cod_nat_oper <> 222 ";
            /*where += " and  pi.cod_empresa = a.cod_empresa(+)  "
             + " and pi.cod_item = a.cod_item(+)";*//*
        }*/
        
        where += " and      pi.prz_entrega between ? and ? "
                + " and      p.cod_empresa = ? ";

        setWhereFix(where);

        setGroupby("p.cod_empresa, p.num_pedido, p.ies_sit_pedido, p.num_pedido_repres, c.nom_cliente, pi.prz_entrega, r.cod_repres, r.raz_social, p.cod_nat_oper, Decode(a.COD_FAMILIA_RES, 2, 'E', 'M')");
        setOrder("pi.prz_entrega, num_pedido");

        List param = new ArrayList();
        param.add(datInicial.getDia() + "/" + (datInicial.getMes() + 1) + "/" + datInicial.getAno());
        param.add(datFinal.getDia() + "/" + (datFinal.getMes() + 1) + "/" + datFinal.getAno());
        param.add(codEmpresa);
        setParam(param);

    }

    // Método retorna pedidos em aberto distintos por móveis e estofados (exclusivo para expedição)
    public void setFiltrarLiberadosExpedicao(String codEmpresa) {

        setTabelas("logix.pedidos p, logix.representante r, logix.clientes c, logix.ped_itens pi, logix.item i, logix.alb_comis_controle cc");

        setCampos(new String[]{
                    "p.num_pedido",
                    "p.ies_sit_pedido",
                    "c.nom_cliente",
                    "pi.prz_entrega",
                    "r.cod_repres",
                    "r.raz_social",
                    "p.cod_nat_oper",
                    "Decode(i.cod_familia, '049', 'E', '050', 'E', '051', 'E', '052', 'E', '053', 'E', '054', 'E', '055', 'E', '056', 'E', 'M') as tipo_item"
                });

        setTipos(new String[]{
                    INTEGER,
                    STRING,
                    STRING,
                    TIMESTAMP,
                    STRING,
                    STRING,
                    INTEGER,
                    STRING
                });

        setWhereFix(
                "          p.num_pedido = pi.num_pedido "
                + " and      pi.cod_item = i.cod_item "
                + " and      p.cod_cliente = c.cod_cliente "
                + " and      p.cod_repres = r.cod_repres "
                + " and      p.cod_empresa = cc.cod_empresa(+) "
                + " and      p.num_pedido = cc.num_pedido(+) "
                + " and      (cc.versao_atual = 'S' or cc.versao_atual is null) "
                + " and      (cc.aprova_exped = 'S') "
                + " and      pi.qtd_pecas_solic - pi.qtd_pecas_cancel > pi.qtd_pecas_atend "
                + " AND      i.cod_item not in ('500010.00', '500020.00') "
                + " AND      p.cod_nat_oper <> 222 "
                + " and      p.cod_empresa = ? ");

        setGroupby("p.num_pedido, p.ies_sit_pedido, c.nom_cliente, pi.prz_entrega, r.cod_repres, r.raz_social, p.cod_nat_oper, Decode(i.cod_familia, '049', 'E', '050', 'E', '051', 'E', '052', 'E', '053', 'E', '054', 'E', '055', 'E', '056', 'E', 'M')");
        setOrder("pi.prz_entrega, num_pedido");

        List param = new ArrayList();
        param.add(codEmpresa);
        setParam(param);
    }

    // Método retorna pedidos em aberto distintos por móveis e estofados
    // Opções de filtro: T (todos), M (móveis) ou E (estofados).
    public void setFiltrarMontagemME(String filtro, int ordem, String codEmpresa) {

        setTabelas("logix.pedidos p, logix.clientes c, logix.ped_itens pi, logix.item i");

        setCampos(new String[]{
                    "p.num_pedido",
                    "p.ies_sit_pedido",
                    "c.nom_cliente",
                    "pi.prz_entrega",
                    "Decode(i.cod_familia, '049', 'E', '050', 'E', '051', 'E', '052', 'E', '053', 'E', '054', 'E', '055', 'E', '056', 'E', 'M') as tipo_item"
                });

        setTipos(new String[]{
                    INTEGER,
                    STRING,
                    STRING,
                    TIMESTAMP,
                    STRING
                });

        if (filtro.equals("T")) {
            setWhereFix(
                    "          p.num_pedido = pi.num_pedido "
                    + " and      pi.cod_item = i.cod_item "
                    + " and      p.cod_cliente = c.cod_cliente "
                    + " AND      i.cod_item not in ('500010.00', '500020.00') "
                    + " AND      p.cod_nat_oper not in (222, 1001) "
                    + " and      pi.qtd_pecas_solic - pi.qtd_pecas_cancel > pi.qtd_pecas_atend "
                    + " and      p.num_pedido || Decode(i.cod_familia, '049', 'E', '050', 'E', '051', 'E', '052', 'E', '053', 'E', '054', 'E', '055', 'E', '056', 'E', 'M') not in (select num_pedido || ies_tipo from logix.alb_pedido_montagem)"
                    + " AND      p.cod_nat_oper < 1000"
                    + " and      p.cod_empresa = ?");
        }

        if (filtro.equals("M")) {
            setWhereFix(
                    "          p.num_pedido = pi.num_pedido "
                    + " and      pi.cod_item = i.cod_item "
                    + " and      p.cod_cliente = c.cod_cliente "
                    + " AND      i.cod_item not in ('500010.00', '500020.00') "
                    + " AND      p.cod_nat_oper not in (222, 1001) "
                    + " and      pi.qtd_pecas_solic - pi.qtd_pecas_cancel > pi.qtd_pecas_atend "
                    + " and      p.num_pedido || Decode(i.cod_familia, '049', 'E', '050', 'E', '051', 'E', '052', 'E', '053', 'E', '054', 'E', '055', 'E', '056', 'E', 'M') not in (select num_pedido || ies_tipo from logix.alb_pedido_montagem) "
                    + " and      Decode(i.cod_familia, '049', 'E', '050', 'E', '051', 'E', '052', 'E', '053', 'E', '054', 'E', '055', 'E', '056', 'E', 'M') = 'M' "
                    + " AND      p.cod_nat_oper < 1000"
                    + " and      p.cod_empresa = ?");
        }

        if (filtro.equals("E")) {
            setWhereFix(
                    "          p.num_pedido = pi.num_pedido "
                    + " and      pi.cod_item = i.cod_item "
                    + " and      p.cod_cliente = c.cod_cliente "
                    + " AND      i.cod_item not in ('500010.00', '500020.00') "
                    + " AND      p.cod_nat_oper not in (222, 1001) "
                    + " and      pi.qtd_pecas_solic - pi.qtd_pecas_cancel > pi.qtd_pecas_atend "
                    + " and      p.num_pedido || Decode(i.cod_familia, '049', 'E', '050', 'E', '051', 'E', '052', 'E', '053', 'E', '054', 'E', '055', 'E', '056', 'E', 'M') not in (select num_pedido || ies_tipo from logix.alb_pedido_montagem) "
                    + " and      Decode(i.cod_familia, '049', 'E', '050', 'E', '051', 'E', '052', 'E', '053', 'E', '054', 'E', '055', 'E', '056', 'E', 'M') = 'E' "
                    + " AND      p.cod_nat_oper < 1000"
                    + " and      p.cod_empresa = ?");
        }

        setGroupby("p.num_pedido, p.ies_sit_pedido, c.nom_cliente, pi.prz_entrega, Decode(i.cod_familia, '049', 'E', '050', 'E', '051', 'E', '052', 'E', '053', 'E', '054', 'E', '055', 'E', '056', 'E', 'M')");
        if (ordem == 0) {
            setOrder("pi.prz_entrega");
        } else {
            setOrder("p.num_pedido");
        }

        List param = new ArrayList();
        param.add(codEmpresa);
        setParam(param);
    }

    // Método retorna pedidos em aberto distintos por móveis e estofados, ordenados por prioridade
    // Considera tabela de agenda e de prioridade
    // Opções de filtro: T (todos), M (móveis) ou E (estofados).
    public void setFiltrarMontagemPrioridade(String filtro, String codEmpresa) {

        setTabelas("pedidos p, clientes c, ped_itens pi, item i, alb_pedido_agenda pa, alb_pedido_prior pp");

        setCampos(new String[]{
                    "p.num_pedido",
                    "p.ies_sit_pedido",
                    "c.nom_cliente",
                    "Decode(to_char(Decode(pa.dat_prog, NULL, pi.prz_entrega, pa.dat_prog), 'D'), 1, Decode(pa.dat_prog, NULL, pi.prz_entrega, pa.dat_prog) - 2, 7, Decode(pa.dat_prog, NULL, pi.prz_entrega, pa.dat_prog) -1, Decode(pa.dat_prog, NULL, pi.prz_entrega, pa.dat_prog)) as prz_entrega",
                    "Decode(i.cod_familia, '049', 'E', '050', 'E', '051', 'E', '052', 'E', '053', 'E', '054', 'E', '055', 'E', '056', 'E', 'M') as tipo_item",
                    "Decode(pp.num_pedido, NULL, 'N', 'S') as prioridade"
                });

        setTipos(new String[]{
                    INTEGER,
                    STRING,
                    STRING,
                    TIMESTAMP,
                    STRING,
                    STRING
                });

        String where = "          pi.cod_item = i.cod_item "
                + " AND      pi.cod_empresa = pa.cod_empresa(+) "
                + " AND      pi.num_pedido = pa.num_pedido(+) "
                + " AND      pi.cod_empresa = pp.cod_empresa(+) "
                + " AND      pi.num_pedido = pp.num_pedido(+) "
                + " AND      pi.cod_empresa = p.cod_empresa "
                + " AND      pi.num_pedido = p.num_pedido "
                + " AND      p.cod_cliente = c.cod_cliente "
                + " AND      i.cod_item not in ('500010.00', '500020.00') "
                + " AND      p.cod_nat_oper not in (222, 1001) "
                + " AND      pi.qtd_pecas_solic - pi.qtd_pecas_cancel > pi.qtd_pecas_atend "
                + " AND      p.num_pedido || Decode(i.cod_familia, '049', 'E', '050', 'E', '051', 'E', '052', 'E', '053', 'E', '054', 'E', '055', 'E', '056', 'E', 'M') not in (select num_pedido || ies_tipo from logix.alb_pedido_montagem) "
                + " AND      p.cod_nat_oper < 1000"
                + " and      p.cod_empresa = ? ";

        if (filtro.equals("M")) {
            where = where + " and Decode(i.cod_familia, '049', 'E', '050', 'E', '051', 'E', '052', 'E', '053', 'E', '054', 'E', '055', 'E', '056', 'E', 'M') = 'M' ";
        }

        if (filtro.equals("E")) {
            where = where + " and Decode(i.cod_familia, '049', 'E', '050', 'E', '051', 'E', '052', 'E', '053', 'E', '054', 'E', '055', 'E', '056', 'E', 'M') = 'E' ";
        }

        setWhereFix(where);

        setGroupby("p.num_pedido, p.ies_sit_pedido, c.nom_cliente, Decode(pa.dat_prog, NULL, pi.prz_entrega, pa.dat_prog), Decode(i.cod_familia, '049', 'E', '050', 'E', '051', 'E', '052', 'E', '053', 'E', '054', 'E', '055', 'E', '056', 'E', 'M'), Decode(pp.num_pedido, NULL, 'N', 'S')");
        setOrder("prz_entrega, prioridade desc, p.num_pedido");

        List param = new ArrayList();
        param.add(codEmpresa);
        setParam(param);
    }

    public void setFiltrarMontagemPrioridade(String filtro, String rapido, boolean liberado, String codEmpresa) {

        setTabelas("pedidos p, clientes c, ped_itens pi, item i, alb_pedido_agenda pa, alb_pedido_prior pp");

        setCampos(new String[]{
                    "p.num_pedido",
                    "p.ies_sit_pedido",
                    "c.nom_cliente",
                    // verificava Sábado e Domingo e Antecipava
                    //"Decode(to_char(Decode(pa.dat_prog, NULL, pi.prz_entrega, pa.dat_prog), 'D'), 1, Decode(pa.dat_prog, NULL, pi.prz_entrega, pa.dat_prog) - 2, 7, Decode(pa.dat_prog, NULL, pi.prz_entrega, pa.dat_prog) -1, Decode(pa.dat_prog, NULL, pi.prz_entrega, pa.dat_prog)) as prz_entrega",
                    "Decode(pa.dat_prog, NULL, pi.prz_entrega, pa.dat_prog) as prz_entrega",
                    "Decode(i.cod_familia, '049', 'E', '050', 'E', '051', 'E', '052', 'E', '053', 'E', '054', 'E', '055', 'E', '056', 'E', 'M') as tipo_item",
                    "Decode(pp.num_pedido, NULL, 'N', 'S') as prioridade"
                });

        setTipos(new String[]{
                    INTEGER,
                    STRING,
                    STRING,
                    TIMESTAMP,
                    STRING,
                    STRING
                });

        String where = "          pi.cod_item = i.cod_item "
                + " AND      pi.cod_empresa = pa.cod_empresa(+) "
                + " AND      pi.num_pedido = pa.num_pedido(+) "
                + " AND      pi.cod_empresa = pp.cod_empresa(+) "
                + " AND      pi.num_pedido = pp.num_pedido(+) "
                + " AND      pi.cod_empresa = p.cod_empresa "
                + " AND      pi.num_pedido = p.num_pedido "
                + " AND      p.cod_cliente = c.cod_cliente "
                + " AND      i.cod_item not in ('500010.00', '500020.00') "
                + " AND      p.cod_nat_oper not in (222, 1001) "
                + " AND      pi.qtd_pecas_solic - pi.qtd_pecas_cancel > pi.qtd_pecas_atend "
                + " AND      p.num_pedido || Decode(i.cod_familia, '049', 'E', '050', 'E', '051', 'E', '052', 'E', '053', 'E', '054', 'E', '055', 'E', '056', 'E', 'E', 'M') not in (select num_pedido || ies_tipo from logix.alb_pedido_montagem) "
                + " AND      p.cod_nat_oper < 1000"
                + " and      p.cod_empresa = ? ";

        if (filtro.equals("M")) {
            where = where + " and Decode(i.cod_familia, '049', 'E', '050', 'E', '051', 'E', '052', 'E', '053', 'E', '054', 'E', '055', 'E', '056', 'E', 'M') = 'M' ";
        }

        if (filtro.equals("E")) {
            where = where + " and Decode(i.cod_familia, '049', 'E', '050', 'E', '051', 'E', '052', 'E', '053', 'E', '054', 'E', '055', 'E', '056', 'E', 'M') = 'E' ";
        }

        if (rapido.equals("S")) {
            where += " and Decode(pa.dat_prog, NULL,  pi.prz_entrega , pa.dat_prog) < SYSDATE + 3";

        }
        if (liberado) {
            where += " and not p.num_pedido in (SELECT num_pedido FROM logix.alb_pedido_bloq WHERE dat_unlock IS NULL )";
        }

        setWhereFix(where);

        setGroupby("p.num_pedido, p.ies_sit_pedido, c.nom_cliente, Decode(pa.dat_prog, NULL, pi.prz_entrega, pa.dat_prog), Decode(i.cod_familia, '049', 'E', '050', 'E', '051', 'E', '052', 'E', '053', 'E', '054', 'E', '055', 'E', '056', 'E', 'M'), Decode(pp.num_pedido, NULL, 'N', 'S')");
        setOrder("prz_entrega, prioridade desc, p.num_pedido");

        List param = new ArrayList();
        param.add(codEmpresa);
        setParam(param);

    }

    // Método insere dados em alb_pedido_montagem
    public void inserirEmbalado(int num_pedido, String pedidoTipo, String usuario, String codEmpresa) {

        List param = new ArrayList();
        param.add(codEmpresa);
        param.add(num_pedido);
        param.add(pedidoTipo);
        param.add(usuario);

        Tabela tblMontagem = new Tabela();
        tblMontagem.setTabelas("logix.alb_pedido_montagem");
        tblMontagem.setCampos(new String[]{"cod_empresa", "num_pedido", "ies_tipo", "usuario_mont"});
        tblMontagem.setTipos(new String[]{STRING, INTEGER, STRING, STRING});
        tblMontagem.setParam(param);
        tblMontagem.setAutoCommit(true);
        tblMontagem.Insert();
    }

    public BigDecimal getValorMontado(Data datI, Data datF, String codEmpresa) {

        BigDecimal valEst = new BigDecimal(0);
        BigDecimal valMov = new BigDecimal(0);
        BigDecimal val = new BigDecimal(0);
        Tabela t = new Tabela();
        List param = new ArrayList();

        param.add(datI.getDia() + "/" + (datI.getMes() + 1) + "/" + datI.getAno());
        param.add(datF.getDia() + "/" + (datF.getMes() + 1) + "/" + datF.getAno());
        param.add(codEmpresa);

        t.setTabelas("logix.pedidos p, logix.ped_itens pi, logix.item i");
        t.setCampos(new String[]{"Sum((pi.qtd_pecas_solic - pi.qtd_pecas_atend - pi.qtd_pecas_cancel) * (pi.pre_unit - ((pi.pre_unit * pi.pct_desc_adic) / 100) + (pi.pre_unit * i.pct_ipi / 100))) as val"});
        t.setTipos(new String[]{BIGDECIMAL});
        t.setParam(param);

        // recupera valor dos estofados                
        t.setWhereFix(
                "          p.cod_empresa = pi.cod_empresa "
                + " AND      p.num_pedido = pi.num_pedido "
                + " AND      pi.cod_empresa = i.cod_empresa "
                + " AND      pi.cod_item = i.cod_item "
                + " AND      i.cod_familia IN ('049', '050', '051', '052', '053', '054','055','056') "
                + " AND      pi.num_pedido IN ( "
                + "                         SELECT   num_pedido "
                + "                         FROM     alb_pedido_montagem "
                + "                         WHERE    ies_tipo = 'E' "
                + "                      ) "
                + " AND      i.cod_item not in ('500010.00', '500020.00') "
                + " AND      p.cod_nat_oper not in (222, 1001, 39) "
                + " and      pi.prz_entrega between ? and ? "
                + " and      p.cod_empresa = ? ");
        t.Buscar();
        if (t.getRows() > 0) {
            valEst = t.getBigDecimal("val");
        }


        // recupera valor dos móveis
        t.setWhereFix(
                "          p.cod_empresa = pi.cod_empresa "
                + " AND      p.num_pedido = pi.num_pedido "
                + " AND      pi.cod_empresa = i.cod_empresa "
                + " AND      pi.cod_item = i.cod_item "
                + " AND      i.cod_familia NOT IN ('049', '050', '051', '052', '053', '054','055','056') "
                + " AND      pi.num_pedido IN ( "
                + "                         SELECT   num_pedido "
                + "                         FROM     alb_pedido_montagem "
                + "                         WHERE    ies_tipo = 'M' "
                + "                      ) "
                + " AND      i.cod_item not in ('500010.00', '500020.00') "
                + " AND      p.cod_nat_oper not in (222, 1001, 39) "
                + " and      pi.prz_entrega between ? and ? "
                + " and      p.cod_empresa = ? ");
        t.Buscar();
        if (t.getRows() > 0) {
            valMov = t.getBigDecimal("val");
        }

        // Soma
        val = valEst.add(valMov);

        return val;
    }

    public boolean isEspecial(String codempresa, int pedido) {
        boolean res = false;

        return res;
    }
}
