/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package br.com.alberflex.model.dao;

import API.sysVariaveis;
//import static Screen.Expedicao.SEXP001scrConfPedidosExped2.moveisCX2;
//import static Screen.Expedicao.SEXP001scrConfPedidosExped2.estofadosCX2;
//import static Screen.Expedicao.SEXP001scrConfPedidosExped2.steelcaseCX2;
import static Screen.Expedicao.SEXP001scrConfPedidosExped2.entregaRealizadaCX;
import static Screen.Expedicao.SEXP001scrConfPedidosExped2.entregaNaoRealizadaCX;
import static Screen.Expedicao.SEXP001scrConfPedidosExped2.naoFaturadoCX;
import static Screen.Expedicao.SEXP001scrConfPedidosExped2.FaturadoCX;
import static Screen.Expedicao.SEXP001scrConfPedidosExped2.orderDataCX;
import static Screen.Expedicao.SEXP001scrConfPedidosExped2.orderRepreCX;
import static Screen.Expedicao.SEXP001scrConfPedidosExped2.carros;
import static Screen.Vendas.SVEN013scrLiberacaoCarregamento2.agruparRepreCX;
import static Screen.Vendas.SVEN013scrLiberacaoCarregamento2.agruparClienteCX;
import static Screen.Vendas.SVEN013scrLiberacaoCarregamento2.agruparPedidoCX;
import static Screen.Vendas.SVEN013scrLiberacaoCarregamento2.aguardandofinaceiroCX;
import static Screen.Vendas.SVEN013scrLiberacaoCarregamento2.aguardandovendasCX;
import static Screen.Vendas.SVEN013scrLiberacaoCarregamento2.bloqueadoCX;
import static Screen.Vendas.SVEN013scrLiberacaoCarregamento2.estofadosCX;
import static Screen.Vendas.SVEN013scrLiberacaoCarregamento2.montadosCX;
import static Screen.Vendas.SVEN013scrLiberacaoCarregamento2.liberadoCX;
import static Screen.Vendas.SVEN013scrLiberacaoCarregamento2.moveisCX;
import static Screen.Vendas.SVEN013scrLiberacaoCarregamento2.naomontadosCX;
import static Screen.Vendas.SVEN013scrLiberacaoCarregamento2.suspensosCX;
import static Screen.Vendas.SVEN013scrLiberacaoCarregamento2.aprovarExpedCX;
import static Screen.Vendas.SVEN013scrLiberacaoCarregamento2.steelcaseCX;
import static br.com.alberflex.dba.DataBase.getOraclePreparedStatement;
import br.com.alberflex.model.dto.AlbLiberacaoCarregamentoDTO;
import java.io.IOException;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.LinkedList;
import java.util.List;
import util.Data;

/**
 *
 * @author ppereira
 */
public class AlbLiberacaoCarregamentoDAO {

    public String V_moveis = "";
    public String V_estofados = "";
    public String V_suspensos = "";
    public String V_aguardandovendas = "";
    public String V_liberado = "";
    public String V_bloqueado = "";
    public String V_montados = "";
    public String V_naomontados = "";
    public String V_aguardandofinanceiro = "";
    public String V_agrupar = "";
    public String V_aprovaExped = "";
    public String V_steelcase = "";
    public String V_pedido = "";
    public String V_repre = "";
    public String data_montagem = "";

    public String V_naoFaturados = "";
    public String V_Faturados = "";
    public String V_orderRepre = "";
    public String V_orderData = "";
    public String V_entregaRealizada = "";
    public String V_entregaNaoRealizada = "";
    public String V_pedidoEXP = "";
    public String V_repreEXP = "";
    public String V_PedidoString = "";

    public String DataProducao(int pedido) {
        String Return = "";
        String sql = " SELECT nvl(To_Char(prz_entrega,'dd/mm/yyyy'),' ') AS prz_entrega FROM ALB_MRP_DEM_GRADE WHERE num_docum = ? ";
        try {
            PreparedStatement stmt = getOraclePreparedStatement(sql);
            stmt.setInt(1, pedido);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                Return = rs.getString("prz_entrega");
            }
            rs.close();
            stmt.close();
        } catch (Exception e) {
        }
        return Return;
    }
//public String DataMenosFrete(int pedido){
//    String  Return = ""; 
//    String sql = " select  nvl(To_Char(dt,'dd/mm/yyyy'),' ') AS dt from (  \n" +
//        "select dt, to_char(dt,'DY', 'nls_language=''BRAZILIAN PORTUGUESE'''), rownum rn \n" +
//        "from ( \n" +
//        "select Trunc((SELECT DISTINCT To_Date(To_Char(prz_entrega,'dd/mm/yyyy'))AS prz_entrega FROM ped_itens WHERE num_pedido = ? )) - level dt \n" +
//        "from dual   \n" +
//        "connect by level <= 365) x \n" +
//        "where to_char(dt,'DY', 'nls_language=''BRAZILIAN PORTUGUESE''') NOT IN ('SÁB','DOM') \n" +
//        "order by dt asc)   \n" +
//        "where rn = (SELECT prazo FROM alb_prz_frete_uf WHERE uf = \n" +
//        "(SELECT SubStr(c.cod_cidade,0,2) AS cod_cidade FROM pedidos p, clientes c WHERE p.num_pedido = ? AND p.cod_cliente = c.cod_cliente))  " ;        
//    try {
//         PreparedStatement stmt = getOraclePreparedStatement(sql);
//        stmt.setInt(1, pedido);
//        stmt.setInt(2, pedido);
//        ResultSet rs = stmt.executeQuery();
//        if (rs.next()) {
//            Return = rs.getString("dt");
//        }
//        rs.close();
//        stmt.close();
//    } catch (Exception e) {}
//    return Return;
//}

    public String DiasFreteUf(int pedido) throws Exception {
        String Return = "";
        boolean zero = false;
        String sql2 = "SELECT prazo FROM alb_prz_frete_pedido WHERE num_pedido = ? ";
        PreparedStatement pStmt2 = getOraclePreparedStatement(sql2);
        pStmt2.setInt(1, pedido);
        ResultSet rs2 = pStmt2.executeQuery();
        if (rs2.next()) {
            if (rs2.getInt("prazo") >= 0) {
                zero = true;
                Return = rs2.getString("prazo");
            };
        }
        rs2.close();
        pStmt2.close();

        if (zero) {
        } else {
            String sql = " SELECT prazo||'  Dias ('||uf||')' AS prazo FROM alb_prz_frete_uf WHERE uf = (SELECT SubStr(c.cod_cidade,0,2) AS cod_cidade FROM pedidos p, clientes c WHERE p.num_pedido = ? AND p.cod_cliente = c.cod_cliente) ";
            try {
                PreparedStatement stmt = getOraclePreparedStatement(sql);
                stmt.setInt(1, pedido);
                ResultSet rs = stmt.executeQuery();
                if (rs.next()) {
                    Return = rs.getString("prazo");
                }
                rs.close();
                stmt.close();
            } catch (Exception e) {
            }
        }
        return Return;
    }

    public List<AlbLiberacaoCarregamentoDTO> SQLBusca(String data_cadastroIni, String data_cadastroFin) {
        System.out.println(data_cadastroIni);
        System.out.println(data_cadastroFin);
        List<AlbLiberacaoCarregamentoDTO> toReturn = new LinkedList<AlbLiberacaoCarregamentoDTO>();

        if (V_pedido.equals("")) {
            V_pedido = " p.num_pedido ";
        }

        if (V_repre.equals("")) {
            V_repre = " r.cod_repres ";
        }

        V_agrupar = " pi.prz_entrega ";
        if (agruparClienteCX) {
            V_agrupar = " nom_cliente, " + V_agrupar;
        }
        if (agruparRepreCX) {
            V_agrupar = " cod_repres, " + V_agrupar;
        }
        if (agruparPedidoCX) {
            V_agrupar = " num_pedido, " + V_agrupar;
        }

        if (aprovarExpedCX) {
            V_aprovaExped = " and  (cc.aprova_exped = 'S') \n";
        } else {
            V_aprovaExped = " and (cc.aprova_exped = 'N' or cc.aprova_exped is null) \n";
        }

        if (moveisCX) {
            V_moveis = "M";
        } else {
            V_moveis = "";
        }

        if (estofadosCX) {
            V_estofados = "E";
        } else {
            V_estofados = "";
        }

        if (steelcaseCX) {
            V_steelcase = "S";
        } else {
            V_steelcase = "";
        }

        if (suspensosCX) {
            V_suspensos = "AND p.ies_sit_pedido in ('S') \n";
        } else {
            V_suspensos = " ";
        }

        if (aguardandovendasCX) {
            V_aguardandovendas = " AND cc.versao_atual = 'S' AND cc.aprovado = 'N' AND p.ies_sit_pedido = 'N' AND (tip_lock is NULL OR dat_unlock IS NOT NULL) \n";
        } else {
            V_aguardandovendas = "";
        }

        if (aguardandofinaceiroCX) {
            V_aguardandofinanceiro = " AND cc.versao_atual = 'S' and cc.aprovado = 'S' AND cc.aprova_financ IS NULL \n";
        } else {
            V_aguardandofinanceiro = "";
        }

        if (liberadoCX) {
            V_liberado = " AND cc.versao_atual = 'S' AND cc.aprovado = 'S' AND cc.aprova_financ = 'S' AND (tip_lock IS NULL OR dat_unlock IS NOT NULL) AND p.ies_sit_pedido = 'N' \n";
        } else {
            V_liberado = " ";
        }

        if (bloqueadoCX) {
            V_bloqueado = " AND tip_lock = 'P' AND dat_unlock IS NULL AND dat_lock = (SELECT Max(dat_lock) FROM alb_pedido_bloq WHERE num_pedido = p.num_pedido) AND p.ies_sit_pedido NOT in ('S') \n";
        } else {
            V_bloqueado = " AND (dat_lock = (SELECT Max(dat_lock) FROM alb_pedido_bloq WHERE num_pedido = p.num_pedido) OR dat_lock IS NULL ) \n";
        }// AND (tip_lock = 'P' OR tip_lock IS NULL and dat_lock = (SELECT Max(dat_lock) FROM alb_pedido_bloq WHERE num_pedido = p.num_pedido)) ";}
        //ped.setWhere("cod_empresa = ? and tip_lock = ? and num_pedido = ? and dat_unlock is null and dat_lock = (SELECT Max(dat_lock) FROM alb_pedido_bloq WHERE num_pedido = ?)");   

//if(montadosCX){V_montados = " AND Decode(a.COD_FAMILIA_RES, 2, 'E', 'M')||p.num_pedido IN (SELECT ies_tipo||num_pedido FROM logix.alb_pedido_montagem WHERE cod_empresa = '01' ) ";}else{V_montados = "";}
//if(naomontadosCX){V_naomontados = " AND Decode(a.COD_FAMILIA_RES, 2, 'E', 'M')||p.num_pedido NOT IN (SELECT ies_tipo||num_pedido FROM logix.alb_pedido_montagem WHERE cod_empresa = '01' ) ";}else{V_naomontados = "";}
        String sql = "SELECT tipo_item, cod_empresa,num_pedido,ies_frete,num_pedido_repres,nom_cliente,prz_entrega,cod_repres,raz_social,cod_nat_oper,den_cidade,cod_uni_feder"
                + ",cod_familia,versao_atual,aprovado,cod_cliente,cod_tip_cli,aprova_financ,ies_sit_pedido,dat_aprova_financ,tip_lock,dat_unlock,rev_fin_user,aprova_exped"
                + ", usu_aprova_exped, dat_aprova_exped, motivo_lock,motivo_unlock,"
                + "TO_CHAR(TO_DATE(previsaoCarregamento, 'DD/MM/YYYY'), 'DD-MM-YYYY') AS previsaoCarregamento ,"
                + "TO_CHAR(TO_DATE(DataProducao, 'DD/MM/YYYY'), 'DD-MM-YYYY') AS DataProducao"
                + " FROM ("
                + ""
                + "SELECT "
                + "p.cod_empresa, "
                + "p.num_pedido, "
                + "Decode (p.ies_frete,1,'1-CIF',2,'2-CIF C.',3,'3-FOB',4,'4-CIF P.') AS ies_frete, "
                + "p.num_pedido_repres, "
                + "c.nom_cliente, "
                + "pi.prz_entrega, "
                + "r.cod_repres, "
                + "r.raz_social, "
                + "p.cod_nat_oper, "
                + "den_cidade, "
                + "cod_uni_feder, "
                + "Decode(a.COD_FAMILIA_RES, 2, 'E', Decode(a.cod_familia, 'STC', 'S', 'M')) as tipo_item, Decode(a.cod_familia, 'STC', 'STC', ' ') as cod_familia , "
                + "cc.versao_atual, "
                + "cc.aprovado, "
                + "p.cod_cliente, "
                + "Nvl(c.cod_tip_cli,'')AS cod_tip_cli , "
                + " nvl(cc.aprova_financ, ' ')AS aprova_financ , "
                + "p.ies_sit_pedido,  nvl(To_Char(cc.dat_aprova_financ,'dd/mm/yyyy'),' ') AS dat_aprova_financ, "
                + " Nvl(bl.tip_lock, ' ') AS tip_lock , nvl(Trunc(bl.dat_unlock), To_char('01.01.9999')) AS dat_unlock , nvl(cc.rev_fin_user,' ') AS rev_fin_user , nvl(cc.aprova_exped ,' ') AS aprova_exped, cc.usu_aprova_exped, cc.dat_aprova_exped, bl.motivo_lock , bl.motivo_unlock "
                + ""
                + ",(select To_Char(dt,'dd/mm/yyyy') AS dt from (   "
                + "select dt, to_char(dt,'DY', 'nls_language=''BRAZILIAN PORTUGUESE'''), rownum rn  "
                + "from (  "
                + "select trunc(To_Date( pi.prz_entrega )) -  level dt  "
                + "from dual  "
                + "connect by level <= 365) x  "
                + "where to_char(dt,'DY', 'nls_language=''BRAZILIAN PORTUGUESE''') NOT IN ('SÁB','DOM')  "
                + "order by dt asc)  "
                + "where rn = (SELECT Decode(  +"
                + "(SELECT Count(*) FROM alb_prz_frete_pedido WHERE num_pedido =  p.num_pedido ),1,  +"
                + "(SELECT prazo FROM alb_prz_frete_pedido WHERE num_pedido =  p.num_pedido ),  +"
                + "(SELECT prazo FROM alb_prz_frete_uf WHERE uf = (SELECT SubStr(c.cod_cidade,0,2) AS cod_cidade "
                + "FROM pedidos pe, clientes c "
                + "WHERE pe.num_pedido = p.num_pedido AND pe.cod_cliente = c.cod_cliente))) AS cc FROM dual)) AS previsaoCarregamento "
                + " "
                + ",(SELECT nvl(To_Char(prz_entrega,'dd/mm/yyyy'),' ') AS prz_entrega FROM ALB_MRP_DEM_GRADE WHERE num_docum =  p.num_pedido) AS DataProducao "
                + " "
                + "FROM "
                + "pedidos p, "
                + "representante r, "
                + "clientes c, "
                + "ped_itens pi, "
                + "item i, "
                + "alb_comis_controle cc, "
                + "ALB_FAMILIA_RELAC a, "
                + "cidades cid, "
                + "alb_pedido_bloq bl "
                + "WHERE p.cod_empresa = pi.cod_empresa "
                + "AND   p.num_pedido = pi.num_pedido "
                + "AND   pi.cod_empresa = i.cod_empresa "
                + "and   pi.cod_item = i.cod_item "
                + "and   p.cod_cliente = c.cod_cliente "
                + "and   p.cod_repres = r.cod_repres "
                + "and   i.cod_empresa = a.cod_empresa(+) "
                + "and   i.cod_familia = a.cod_familia(+) "
                + "and   p.cod_empresa = cc.cod_empresa(+) "
                + "and   p.num_pedido = cc.num_pedido(+) "
                + "AND   p.cod_empresa = bl.cod_empresa(+) "
                + "AND   p.num_pedido = bl.num_pedido(+) "
                + "AND   c.cod_cidade = cid.cod_cidade "
                + "AND   cc.num_pedido is not null "
                + //02-05-2022 apenas aparecer os pedidos que tem na "alb_comis_controle"
                "and  (cc.versao_atual = 'S' or cc.versao_atual is null) "
                + "and   pi.qtd_pecas_solic - pi.qtd_pecas_cancel > pi.qtd_pecas_atend "
                + "AND   i.cod_item not in ('500010.00', '500020.00') "
                + "--and p.cod_nat_oper in (SELECT COD_NAT_OPER FROM ALB_NATUREZA_FO) ---FAST OFFICE (NAO FUNCIONA) "
                //                + "and   pi.prz_entrega between ? and ? \n" + "and   pi.prz_entrega between
                + "and   p.cod_empresa = '01' "
                + "AND Decode(a.COD_FAMILIA_RES, 2, 'E', Decode(a.cod_familia, 'STC', 'S', 'M')) IN( '" + V_moveis + "','" + V_estofados + "','" + V_steelcase + "' )"
                + V_aprovaExped
                + V_suspensos
                + V_liberado
                + V_bloqueado
                + V_aguardandofinanceiro
                + V_aguardandovendas
                + "AND p.num_pedido IN(" + V_pedido + ")"
                + "AND r.cod_repres IN(" + V_repre + ")"
                + "GROUP BY "
                + "p.cod_empresa,"
                + "p.num_pedido, "
                + "p.ies_frete, "
                + "p.num_pedido_repres, "
                + "c.nom_cliente, "
                + "pi.prz_entrega, "
                + "r.cod_repres, "
                + "r.raz_social, "
                + "p.cod_nat_oper,"
                + "den_cidade, "
                + "cod_uni_feder, "
                + "Decode(a.COD_FAMILIA_RES, 2, 'E', Decode(a.cod_familia, 'STC', 'S', 'M')), Decode(a.cod_familia, 'STC', 'STC', ' '), "
                + "cc.versao_atual, "
                + "cc.aprovado, "
                + "p.cod_cliente, "
                + "c.cod_tip_cli, "
                + "cc.aprova_financ, cc.rev_fin_user, "
                + "p.ies_sit_pedido, cc.dat_aprova_financ, "
                + "bl.tip_lock , Trunc(bl.dat_unlock) , cc.rev_fin_user, cc.aprova_exped, cc.usu_aprova_exped, cc.dat_aprova_exped , bl.motivo_lock , bl.motivo_unlock "
                + "ORDER BY" + V_agrupar + ""
                + ") WHERE previsaoCarregamento between To_date('" + data_cadastroIni + "','dd.mm.yyyy') and To_date('" + data_cadastroFin + "','dd.mm.yyyy')";
        System.out.print("\n============ INICIO ==============\n");
        System.out.print(sql);
        System.out.print("\n============ FIM ==============\n");
        try {
            PreparedStatement stmt = getOraclePreparedStatement(sql);
            //stmt.setString(1, data_cadastroIni);
            //stmt.setString(2, data_cadastroFin);

            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                AlbLiberacaoCarregamentoDTO dto = new AlbLiberacaoCarregamentoDTO();
                dto.setCod_empresa(rs.getString("cod_empresa") + "");
                dto.setNum_pedido(rs.getInt("num_pedido"));
                dto.setIes_frete(rs.getString("ies_frete"));
                dto.setIes_sit_pedido(rs.getString("ies_sit_pedido") + "");
                dto.setNum_pedido_repres(rs.getString("num_pedido_repres") + "");
                dto.setNom_cliente(rs.getString("nom_cliente") + "");
                dto.setPrz_entrega(rs.getDate("prz_entrega").toLocalDate());
                dto.setCod_repres(rs.getInt("cod_repres"));
                dto.setRaz_social(rs.getString("raz_social") + "");
                dto.setCod_nat_oper(rs.getInt("cod_nat_oper"));
                dto.setDen_cidade(rs.getString("den_cidade") + "");
                dto.setCod_uni_feder(rs.getString("cod_uni_feder") + "");
                dto.setTipo_item(rs.getString("tipo_item") + "");
                dto.setVersao_atual(rs.getString("versao_atual") + "");
                dto.setAprovado(rs.getString("aprovado") + "");
                dto.setAprova_financ(rs.getString("aprova_financ") + "");
                dto.setTip_lock(rs.getString("tip_lock") + "");
                dto.setRev_fin_user(rs.getString("rev_fin_user") + "");
                dto.setCod_familia(rs.getString("cod_familia") + "");
                dto.setAprova_exped(rs.getString("aprova_exped") + "");
                dto.setDat_unlock(rs.getDate("dat_unlock").toLocalDate());
                dto.setUsu_aprova_exped(rs.getString("usu_aprova_exped") + "");
                dto.setDat_aprova_exped(rs.getString("dat_aprova_exped") + "");
                dto.setMotivo_lock(rs.getString("motivo_lock") + "");
                dto.setMotivo_unlock(rs.getString("motivo_unlock") + "");
                dto.setData(rs.getString("dat_aprova_financ") + "");
                dto.setCod_cliente(rs.getString("cod_cliente").trim());
                dto.setCod_tip_cli(rs.getString("cod_tip_cli").trim());
                dto.setPrevisaoCarregamento(rs.getString("previsaocarregamento"));
                dto.setDataProducao(rs.getString("dataproducao"));
                toReturn.add(dto);
            }
            rs.close();
            stmt.close();
        } catch (Exception e) {
            System.out.print(e);
        }
        return toReturn;
    }

    public List<AlbLiberacaoCarregamentoDTO> SQLBuscaEXP001(String data_cadastroIni, String data_cadastroFin) {
        List<AlbLiberacaoCarregamentoDTO> toReturn = new LinkedList<AlbLiberacaoCarregamentoDTO>();

        if (V_pedidoEXP.equals("")) {
            V_pedidoEXP = " p.num_pedido ";
        }

        if (V_repreEXP.equals("")) {
            V_repreEXP = " r.cod_repres ";
        }

        if (naoFaturadoCX) {
            V_naoFaturados = " AND  pi.qtd_pecas_solic - pi.qtd_pecas_cancel > pi.qtd_pecas_atend  ";
        } else {
            V_naoFaturados = " ";
        }

        if (FaturadoCX) {
            V_Faturados = " AND  pi.qtd_pecas_solic - pi.qtd_pecas_cancel <= pi.qtd_pecas_atend  ";
        } else {
            V_Faturados = " ";
        }

        if (orderRepreCX) {
            V_orderRepre = " cod_repres, ";
        } else {
            V_orderRepre = " ";
        }

        if (orderDataCX) {
            V_orderData = " Trunc(pc.data_prev), ";
        } else {
            V_orderData = " ";
        }

        if (entregaRealizadaCX) {
            V_entregaRealizada = " AND pc.data_entrega IS NOT NULL ";
        } else {
            V_entregaRealizada = " ";
        }

        if (entregaNaoRealizadaCX) {
            V_entregaNaoRealizada = " AND pc.data_entrega IS NULL ";
        } else {
            V_entregaNaoRealizada = " ";
        }

//    if (moveisCX2){V_moveis = "M";}else{V_moveis = "";}
//    
//    if (estofadosCX2){V_estofados = "E";}else{V_estofados = "";}
//    
//    if (steelcaseCX2){V_steelcase = "S";}else{V_steelcase = "";}
        String sql = "SELECT \n"
                + "    p.cod_empresa, \n"
                + "    p.num_pedido, \n"
                + "    p.num_pedido_repres, \n"
                + "    c.nom_cliente, \n"
                + "    pi.prz_entrega, \n"
                + "    r.cod_repres, \n"
                + "    r.raz_social, \n"
                + "    p.cod_nat_oper, \n"
                + "    den_cidade, \n"
                + "    cod_uni_feder, \n"
                + //    "    Decode(a.COD_FAMILIA_RES, 2, 'E', Decode(a.cod_familia, 'STC', 'S', 'M')) as tipo_item, \n" +
                "    Decode(a.cod_familia, 'STC', 'STC', ' ') as cod_familia , \n"
                + "    cc.versao_atual, \n"
                + "    cc.aprovado, \n"
                + "    nvl(cc.aprova_financ, ' ')AS aprova_financ , cc.rev_fin_user, \n"
                + "    p.ies_sit_pedido, \n"
                + "    Nvl(bl.tip_lock, ' ') AS tip_lock , \n"
                + "    nvl(Trunc(bl.dat_unlock), To_char('01.01.9999')) AS dat_unlock , \n"
                + "    nvl(cc.rev_fin_user,' ') AS rev_fin_user , \n"
                + "    nvl(cc.aprova_exped ,' ') AS aprova_exped, \n"
                + "    cc.usu_aprova_exped, \n"
                + "    cc.dat_aprova_exped, \n"
                + "    bl.motivo_lock, \n"
                + "    bl.motivo_unlock,\n"
                + "    nvl(Trunc(pc.data_prev), To_char('01.01.9999')) AS data_prev, \n"
                + "    nvl(pc.obs,' ') AS obs, \n"
                + "    nvl(Trunc(pc.data_entrega), To_char('01.01.9999')) AS data_entrega, nvl(pc.carro,' ') AS carro \n"
                + //    "     pi.qtd_pecas_solic, \n" +
                //    "     pi.qtd_pecas_cancel, \n" +
                //    "     pi.qtd_pecas_atend \n" +
                "FROM \n"
                + "    pedidos p, \n"
                + "    representante r, \n"
                + "    clientes c, \n"
                + "    ped_itens pi, \n"
                + "    item i, \n"
                + "    alb_comis_controle cc, \n"
                + "    ALB_FAMILIA_RELAC a, \n"
                + "    cidades cid, \n"
                + "    alb_pedido_bloq bl,\n"
                + "    alb_previsao_carregamento pc \n"
                + "WHERE p.cod_empresa = pi.cod_empresa \n"
                + "    AND  p.num_pedido = pi.num_pedido \n"
                + "    AND  pi.cod_empresa = i.cod_empresa \n"
                + "    AND  pi.cod_item = i.cod_item \n"
                + "    AND  p.cod_cliente = c.cod_cliente \n"
                + "    AND  p.cod_repres = r.cod_repres \n"
                + "    AND  i.cod_empresa = a.cod_empresa(+) \n"
                + "    AND  i.cod_familia = a.cod_familia(+) \n"
                + "    AND  p.cod_empresa = cc.cod_empresa(+) \n"
                + "    AND  p.num_pedido = cc.num_pedido(+) \n"
                + "    AND  p.cod_empresa = pc.cod_empresa(+) \n"
                + "    AND  p.num_pedido = pc.num_pedido(+) \n"
                + "    AND  p.cod_empresa = bl.cod_empresa(+) \n"
                + "    AND  p.num_pedido = bl.num_pedido(+) \n"
                + "    AND  c.cod_cidade = cid.cod_cidade \n"
                + "    AND (cc.versao_atual = 'S' or cc.versao_atual is null) \n"
                + V_naoFaturados + " \n"
                + V_Faturados + " \n"
                + V_entregaRealizada + " \n"
                + V_entregaNaoRealizada + " \n"
                + "AND p.num_pedido IN(" + V_pedidoEXP + ")"
                + "AND r.cod_repres IN(" + V_repreEXP + ")"
                + carros
                + "    AND  i.cod_item not in ('500010.00', '500020.00') \n"
                + "    --and p.cod_nat_oper in (SELECT COD_NAT_OPER FROM ALB_NATUREZA_FO) ---FAST OFFICE (NAO FUNCIONA) \n"
                + "    AND  pc.data_prev between ? and ? \n"
                + //FILTRAR PELA DATA PREVISAO
                // "    AND  pi.prz_entrega between ? and ? \n" +              
                "    AND  p.cod_empresa = '01' \n"
                + //    "    AND  Decode(a.COD_FAMILIA_RES, 2, 'E', Decode(a.cod_familia, 'STC', 'S', 'M')) IN( '"+V_moveis+"','"+V_estofados+"','"+V_steelcase+"' ) \n"+
                "    AND (cc.aprova_exped = 'S')  \n"
                + "    AND (dat_lock = (SELECT Max(dat_lock) FROM alb_pedido_bloq WHERE num_pedido = p.num_pedido) OR dat_lock IS NULL ) \n"
                + "GROUP BY \n"
                + "    p.cod_empresa, \n"
                + "    p.num_pedido, \n"
                + "    p.num_pedido_repres, \n"
                + "    c.nom_cliente, \n"
                + "    pi.prz_entrega, \n"
                + "    r.cod_repres, \n"
                + "    r.raz_social, \n"
                + "    p.cod_nat_oper, \n"
                + "    den_cidade, \n"
                + "    cod_uni_feder, \n"
                + //  "    Decode(a.COD_FAMILIA_RES, 2, 'E', Decode(a.cod_familia, 'STC', 'S', 'M')), \n" +
                "    Decode(a.cod_familia, 'STC', 'STC', ' '), \n"
                + "    cc.versao_atual, \n"
                + "    cc.aprovado, \n"
                + "    cc.aprova_financ, cc.rev_fin_user, \n"
                + "    p.ies_sit_pedido, \n"
                + "    bl.tip_lock, \n"
                + "    Trunc(bl.dat_unlock), \n"
                + "    cc.rev_fin_user, \n"
                + "    cc.aprova_exped, \n"
                + "    cc.usu_aprova_exped, \n"
                + "    cc.dat_aprova_exped, \n"
                + "    bl.motivo_lock, \n"
                + "    bl.motivo_unlock, \n"
                + "    Trunc(pc.data_prev), \n"
                + "    pc.obs, \n"
                + "    Trunc(pc.data_entrega), pc.carro \n"
                + //    "     pi.qtd_pecas_solic, \n" +
                //    "     pi.qtd_pecas_cancel, \n" +
                //    "     pi.qtd_pecas_atend \n" +
                "ORDER BY  \n"
                + V_orderData
                + V_orderRepre
                + "    pi.prz_entrega, \n"
                + "    num_pedido ";
        System.out.println(sql);

        try {
            PreparedStatement stmt = getOraclePreparedStatement(sql);
            stmt.setString(1, data_cadastroIni);
            stmt.setString(2, data_cadastroFin);

            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                AlbLiberacaoCarregamentoDTO dto = new AlbLiberacaoCarregamentoDTO();
                dto.setCod_empresa(rs.getString("cod_empresa"));
                dto.setNum_pedido(rs.getInt("num_pedido"));
                dto.setIes_sit_pedido(rs.getString("ies_sit_pedido"));
                dto.setNum_pedido_repres(rs.getString("num_pedido_repres"));
                dto.setNom_cliente(rs.getString("nom_cliente"));
                dto.setPrz_entrega(rs.getDate("prz_entrega").toLocalDate());
                dto.setCod_repres(rs.getInt("cod_repres"));
                dto.setRaz_social(rs.getString("raz_social"));
                dto.setCod_nat_oper(rs.getInt("cod_nat_oper"));
                dto.setDen_cidade(rs.getString("den_cidade"));
                dto.setCod_uni_feder(rs.getString("cod_uni_feder"));
                //dto.setTipo_item(rs.getString("tipo_item"));
                dto.setVersao_atual(rs.getString("versao_atual"));
                dto.setAprovado(rs.getString("aprovado"));
                dto.setAprova_financ(rs.getString("aprova_financ"));
                dto.setTip_lock(rs.getString("tip_lock"));
                dto.setRev_fin_user(rs.getString("rev_fin_user"));
                dto.setCod_familia(rs.getString("cod_familia"));
                dto.setAprova_exped(rs.getString("aprova_exped"));
                dto.setDat_unlock(rs.getDate("dat_unlock").toLocalDate());
                dto.setUsu_aprova_exped(rs.getString("usu_aprova_exped"));
                dto.setDat_aprova_exped(rs.getString("dat_aprova_exped"));
                dto.setMotivo_lock(rs.getString("motivo_lock"));
                dto.setMotivo_unlock(rs.getString("motivo_unlock"));
                dto.setData_prev(rs.getDate("data_prev").toLocalDate());
                dto.setObs(rs.getString("obs"));
                dto.setData_entrega(rs.getDate("data_entrega").toLocalDate());
                dto.setCarro(rs.getString("carro") + "");
//                dto.setQtd_pecas_solic(rs.getInt("qtd_pecas_solic"));
//                dto.setQtd_pecas_cancel(rs.getInt("qtd_pecas_cancel"));
//                dto.setQtd_pecas_atend(rs.getInt("qtd_pecas_atend"));

                toReturn.add(dto);
            }
            rs.close();
            stmt.close();
        } catch (Exception e) {
            System.out.println("ERRO SQLBuscaEXP001 = " + e);
        }
        return toReturn;
    }

    public boolean isMontagem(int num_pedido, String tipo_item) {
        boolean valor = false;
        data_montagem = "";

        String sql = "SELECT * FROM alb_pedido_montagem WHERE num_pedido = ? AND (ies_tipo = ? OR ies_tipo = 'G') ";

        try {
            PreparedStatement stmt = getOraclePreparedStatement(sql);
            stmt.setInt(1, num_pedido);
            stmt.setString(2, tipo_item);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                data_montagem = new SimpleDateFormat("dd/MM/yyyy").format(rs.getDate("dat_hor_mont"));
                valor = true;
            }
            rs.close();
            stmt.close();
        } catch (Exception e) {
        }
        return valor;
    }

    public boolean existeMontagemDeCarga(int num_pedido) {
        boolean valor = false;
        String sql = "SELECT Count(*) FROM alb_montagem_carga WHERE num_pedido = ? ";
        try {
            PreparedStatement stmt = getOraclePreparedStatement(sql);
            stmt.setInt(1, num_pedido);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                if (rs.getInt(1) > 0) {
                    valor = true;
                }
            }
            rs.close();
            stmt.close();
        } catch (Exception e) {
        }
        return valor;
    }

    public void UPDATEAprovacaoExped(String num_pedido) throws IOException {
        String sql = " UPDATE alb_comis_controle "
                + " SET aprova_exped = 'S' , usu_aprova_exped = ? , dat_aprova_exped = ? "
                + " WHERE cod_empresa = ? and num_pedido = ? and versao_atual = 'S' and situacao = 'OK' and aprovado = 'S' and aprova_financ = 'S' ";
        try {
            PreparedStatement stmt = getOraclePreparedStatement(sql);
            stmt.setString(1, sysVariaveis.getUser());
            stmt.setTimestamp(2, new Data().getDate2Timestamp(new java.util.Date()));
            stmt.setString(3, sysVariaveis.getCodEmpresa());
            stmt.setString(4, num_pedido);

            stmt.execute();
            stmt.close();
        } catch (SQLException ex) {
            System.out.println("606" + ex);
        } catch (ClassNotFoundException ex) {
            System.out.println("609" + ex);
        }
    }

    public void UPDATEReverterExped(String num_pedido) throws IOException {
        String sql = " UPDATE alb_comis_controle "
                + " SET aprova_exped = '' , usu_aprova_exped = '' , dat_aprova_exped = '' "
                + " WHERE cod_empresa = ? and num_pedido = ? and versao_atual = 'S' and situacao = 'OK' and aprovado = 'S' and aprova_financ = 'S' ";
        try {
            PreparedStatement stmt = getOraclePreparedStatement(sql);
            stmt.setString(1, sysVariaveis.getCodEmpresa());
            stmt.setString(2, num_pedido);

            stmt.execute();
            stmt.close();
        } catch (SQLException ex) {
        } catch (ClassNotFoundException ex) {
        }
    }

    public void UPDATEAprovacaoFince(String num_pedido) throws IOException {
        String sql = " UPDATE alb_comis_controle "
                + " SET aprova_financ = 'S', usu_aprova_financ = 'LOGIX' , dat_aprova_financ = ? "
                + " WHERE cod_empresa = ? and num_pedido = ? and versao_atual = 'S' and situacao = 'OK' ";
        try {
            PreparedStatement stmt = getOraclePreparedStatement(sql);
            stmt.setTimestamp(1, new Data().getDate2Timestamp(new java.util.Date()));
            stmt.setString(2, sysVariaveis.getCodEmpresa());
            stmt.setString(3, num_pedido);

            stmt.execute();
            stmt.close();
        } catch (SQLException ex) {
        } catch (ClassNotFoundException ex) {
        }
    }

    public void INSERTdataCarregamento(String num_pedido, String data, String obs, String carro) throws IOException {
        String sql = " INSERT INTO alb_previsao_carregamento VALUES( ? , ? , ? , ? , ? , ? , null) ";

        try {
            PreparedStatement stmt = getOraclePreparedStatement(sql);
            stmt.setString(1, sysVariaveis.getCodEmpresa());
            stmt.setString(2, num_pedido);
            stmt.setString(3, data);
            stmt.setString(4, sysVariaveis.getUser());
            stmt.setString(5, obs);
            stmt.setString(6, carro);

            stmt.execute();
            stmt.close();
        } catch (SQLException ex) {
        } catch (ClassNotFoundException ex) {
        }
    }

    public void UPDATEdataCarregamento(String num_pedido, String data) throws IOException {
        String sql = " UPDATE alb_previsao_carregamento SET data_entrega = ? WHERE cod_empresa = ? AND num_pedido = ? ";
        System.out.println(sql);
        try {
            PreparedStatement stmt = getOraclePreparedStatement(sql);
            stmt.setString(1, data);
            stmt.setString(2, sysVariaveis.getCodEmpresa());
            stmt.setString(3, num_pedido);

            stmt.execute();
            stmt.close();
        } catch (SQLException ex) {
            System.out.println(ex);
        } catch (ClassNotFoundException ex) {
            System.out.println(ex);
        }
    }

    public void DELETEdataCarregamento(String num_pedido) throws IOException {
        String sql = " DELETE FROM alb_previsao_carregamento WHERE cod_empresa = ? AND num_pedido = ? ";

        try {
            PreparedStatement stmt = getOraclePreparedStatement(sql);
            stmt.setString(1, sysVariaveis.getCodEmpresa());
            stmt.setString(2, num_pedido);

            stmt.execute();
            stmt.close();
        } catch (SQLException ex) {
        } catch (ClassNotFoundException ex) {
        }
    }

    public boolean isFaltaMontagem(int num_pedido) {
        boolean valor = false;

        String sql = " SELECT "
                + " pi.num_pedido, "
                + " Decode(a.COD_FAMILIA_RES, 2, 'E', 'M')  AS TIPO "
                + " FROM pedidos p, ALB_FAMILIA_RELAC a , item i,ped_itens pi "
                + " WHERE p.cod_empresa = pi.cod_empresa "
                + " AND   p.num_pedido = pi.num_pedido "
                + " and  i.cod_empresa = a.cod_empresa(+) "
                + " and   i.cod_familia = a.cod_familia(+) "
                + " AND   pi.cod_empresa = i.cod_empresa "
                + " and   pi.cod_item = i.cod_item "
                + " and   pi.qtd_pecas_solic - pi.qtd_pecas_cancel > pi.qtd_pecas_atend "
                //                + " AND   p.num_pedido||Decode(a.COD_FAMILIA_RES, 2, 'E', 'M') NOT IN (SELECT num_pedido||ies_tipo FROM alb_pedido_montagem WHERE num_pedido IN(?))"
                + " AND   p.num_pedido||Decode(a.COD_FAMILIA_RES, 2, 'E', 'M') NOT IN (SELECT num_pedido||Decode(ies_tipo, 'G', Decode(a.COD_FAMILIA_RES, 2, 'E', 'M'), ies_tipo) FROM alb_pedido_montagem WHERE num_pedido IN(?))"
                + " AND pi.num_pedido IN(?)"
                + " GROUP BY pi.num_pedido,  Decode(a.COD_FAMILIA_RES, 2, 'E', 'M') ";

        //System.out.println(sql);
        try {
            PreparedStatement stmt = getOraclePreparedStatement(sql);
            stmt.setInt(1, num_pedido);
            stmt.setInt(2, num_pedido);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                valor = true;
            }
            rs.close();
            stmt.close();
        } catch (Exception e) {
        }
        return valor;
    }

    public String SELECTValorTotal() throws IOException {

        String Returno = "";

        String sql = " SELECT To_Char(Round(Nvl(Sum(valor),0),0)) as valor \n"
                + "FROM ("
                + "SELECT \n"
                + "Sum(total_c_ipi - desconto) valor \n"
                + "FROM ( \n"
                + "SELECT   cr.num_pedido,  \n"
                + "gr.pre_unit + (gr.pre_unit * Decode(fp.ies_incid_ipi, 1, i.pct_ipi, 0) / 100) - (gr.pre_unit * gr.pct_desc_adic / 100) vr_unitario_c_ipi, \n"
                + "gr.qtd_pecas_solic - gr.qtd_pecas_cancel - gr.qtd_pecas_reserv qtd, \n"
                + "(gr.pre_unit + (gr.pre_unit * Decode(fp.ies_incid_ipi, 1, i.pct_ipi, 0) / 100) - (gr.pre_unit * gr.pct_desc_adic / 100)) * (gr.qtd_pecas_solic - gr.qtd_pecas_cancel - gr.qtd_pecas_reserv) total_c_ipi, \n"
                + "(gr.pre_unit + (gr.pre_unit * Decode(fp.ies_incid_ipi, 1, i.pct_ipi, 0) / 100) - (gr.pre_unit * gr.pct_desc_adic / 100)) * (gr.qtd_pecas_solic - gr.qtd_pecas_cancel - gr.qtd_pecas_reserv) * gr.pct_desc_adic desconto \n"
                + "FROM     logix.alb_vs_ped_cli_relat cr, \n"
                + "logix.alb_vs_ped_grade_relat gr, \n"
                + "logix.fiscal_par fp, \n"
                + "logix.item i \n"
                + "WHERE    cr.cod_empresa = gr.cod_empresa \n"
                + "AND      cr.num_pedido = gr.num_pedido \n"
                + "AND      cr.cod_empresa = i.cod_empresa \n"
                + "AND      gr.cod_item = i.cod_item \n"
                + "AND      cr.cod_empresa = fp.cod_empresa \n"
                + "AND      cr.cod_nat_oper = fp.cod_nat_oper \n"
                + "AND      cr.cod_uni_feder = fp.cod_uni_feder \n"
                + "AND      cr.num_pedido IN ( " + V_PedidoString + " ) \n"
                + "and      cr.cod_empresa = ? ) \n"
                + "group    by num_pedido \n"
                + "UNION \n"
                + "SELECT  \n"
                + "Sum(total_c_ipi - desconto) valor \n"
                + "FROM ( \n"
                + "SELECT   cr.num_pedido,  \n"
                + "gr.pre_unit + (gr.pre_unit * Decode(fp.ies_incid_ipi, 1, i.pct_ipi, 0) / 100) - (gr.pre_unit * gr.pct_desc_adic / 100) vr_unitario_c_ipi, \n"
                + "gr.qtd_pecas_solic - gr.qtd_pecas_cancel - gr.qtd_pecas_reserv qtd, \n"
                + "(gr.pre_unit + (gr.pre_unit * Decode(fp.ies_incid_ipi, 1, i.pct_ipi, 0) / 100) - (gr.pre_unit * gr.pct_desc_adic / 100)) * (gr.qtd_pecas_solic - gr.qtd_pecas_cancel - gr.qtd_pecas_reserv) total_c_ipi, \n"
                + "(gr.pre_unit + (gr.pre_unit * Decode(fp.ies_incid_ipi, 1, i.pct_ipi, 0) / 100) - (gr.pre_unit * gr.pct_desc_adic / 100)) * (gr.qtd_pecas_solic - gr.qtd_pecas_cancel - gr.qtd_pecas_reserv) * gr.pct_desc_adic desconto \n"
                + "FROM   logix.alb_vs_ped_cli_relat_hist cr, \n"
                + "logix.alb_vs_ped_grade_relat_hist gr, \n"
                + "logix.fiscal_par fp, \n"
                + "logix.item i  \n"
                + "WHERE    cr.cod_empresa = gr.cod_empresa \n"
                + "AND      cr.num_pedido = gr.num_pedido \n"
                + "AND      cr.cod_empresa = i.cod_empresa \n"
                + "AND      gr.cod_item = i.cod_item \n"
                + "AND      cr.cod_empresa = fp.cod_empresa \n"
                + "AND      cr.cod_nat_oper = fp.cod_nat_oper \n"
                + "AND      cr.cod_uni_feder = fp.cod_uni_feder   \n"
                + "AND      cr.num_pedido IN ( " + V_PedidoString + " ) \n"
                + "AND      cr.cod_empresa = ? \n"
                + ") \n"
                + "group    by num_pedido ) ";

        System.out.println(sql + " SELECTValorTotal ");
        try {
            PreparedStatement stmt = getOraclePreparedStatement(sql);
            stmt.setString(1, sysVariaveis.getCodEmpresa());
            stmt.setString(2, sysVariaveis.getCodEmpresa());
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                Returno = rs.getString("valor");
            }
            rs.close();
            stmt.close();

        } catch (SQLException ex) {
            System.out.println("800" + ex);
        } catch (ClassNotFoundException ex) {
            System.out.println("802" + ex);
        }
        return Returno;

    }

    public String SELECTValorSaldo() throws IOException {
        String Returno = "";

        String sql = " SELECT  Sum (valor) AS valor \n"
                + "FROM( \n"
                + "SELECT  \n"
                + "Sum(total_c_ipi - desconto) valor \n"
                + "FROM  ( \n"
                + "SELECT   cr.num_pedido, \n"
                + "gr.pre_unit + (gr.pre_unit * Decode(fp.ies_incid_ipi, 1, i.pct_ipi, 0) / 100) - (gr.pre_unit * gr.pct_desc_adic / 100) vr_unitario_c_ipi, \n"
                + "gr.qtd_pecas_solic - gr.qtd_pecas_cancel - gr.qtd_pecas_reserv qtd, \n"
                + "(gr.pre_unit + (gr.pre_unit * Decode(fp.ies_incid_ipi, 1, i.pct_ipi, 0) / 100) - (gr.pre_unit * gr.pct_desc_adic / 100)) * (gr.qtd_pecas_solic - gr.qtd_pecas_cancel - gr.qtd_pecas_reserv - gr.qtd_pecas_atend) total_c_ipi, \n"
                + "(gr.pre_unit + (gr.pre_unit * Decode(fp.ies_incid_ipi, 1, i.pct_ipi, 0) / 100) - (gr.pre_unit * gr.pct_desc_adic / 100)) * (gr.qtd_pecas_solic - gr.qtd_pecas_cancel - gr.qtd_pecas_reserv - gr.qtd_pecas_atend) * gr.pct_desc_adic desconto \n"
                + "FROM     logix.alb_vs_ped_cli_relat cr, \n"
                + "logix.alb_vs_ped_grade_relat gr, \n"
                + "logix.fiscal_par fp, \n"
                + "logix.item i  \n"
                + "WHERE    cr.cod_empresa = gr.cod_empresa \n"
                + "AND      cr.num_pedido = gr.num_pedido \n"
                + "AND      cr.cod_empresa = i.cod_empresa \n"
                + "AND      gr.cod_item = i.cod_item \n"
                + "AND      cr.cod_empresa = fp.cod_empresa \n"
                + "AND      cr.cod_nat_oper = fp.cod_nat_oper \n"
                + "AND      cr.cod_uni_feder = fp.cod_uni_feder \n"
                + "AND      cr.num_pedido IN ( " + V_PedidoString + " ) \n"
                + "and      cr.cod_empresa = ? )\n"
                + "group    by num_pedido \n"
                + "UNION \n"
                + "SELECT \n"
                + "Sum(total_c_ipi - desconto) valor \n"
                + "FROM ( \n"
                + "SELECT   cr.num_pedido, \n"
                + "gr.pre_unit + (gr.pre_unit * Decode(fp.ies_incid_ipi, 1, i.pct_ipi, 0) / 100) - (gr.pre_unit * gr.pct_desc_adic / 100) vr_unitario_c_ipi, \n"
                + "gr.qtd_pecas_solic - gr.qtd_pecas_cancel - gr.qtd_pecas_reserv qtd, \n"
                + "(gr.pre_unit + (gr.pre_unit * Decode(fp.ies_incid_ipi, 1, i.pct_ipi, 0) / 100) - (gr.pre_unit * gr.pct_desc_adic / 100)) * (gr.qtd_pecas_solic - gr.qtd_pecas_cancel - gr.qtd_pecas_reserv - gr.qtd_pecas_atend) total_c_ipi, \n"
                + "(gr.pre_unit + (gr.pre_unit * Decode(fp.ies_incid_ipi, 1, i.pct_ipi, 0) / 100) - (gr.pre_unit * gr.pct_desc_adic / 100)) * (gr.qtd_pecas_solic - gr.qtd_pecas_cancel - gr.qtd_pecas_reserv - gr.qtd_pecas_atend) * gr.pct_desc_adic desconto \n"
                + "FROM   logix.alb_vs_ped_cli_relat_hist cr, \n"
                + "logix.alb_vs_ped_grade_relat_hist gr, \n"
                + "logix.fiscal_par fp, \n"
                + "logix.item i \n"
                + "WHERE    cr.cod_empresa = gr.cod_empresa \n"
                + "AND      cr.num_pedido = gr.num_pedido \n"
                + "AND      cr.cod_empresa = i.cod_empresa \n"
                + "AND      gr.cod_item = i.cod_item \n"
                + "AND      cr.cod_empresa = fp.cod_empresa \n"
                + "AND      cr.cod_nat_oper = fp.cod_nat_oper \n"
                + "AND      cr.cod_uni_feder = fp.cod_uni_feder \n"
                + "AND      cr.num_pedido IN ( " + V_PedidoString + " ) \n"
                + "and      cr.cod_empresa = ? \n"
                + ") \n"
                + "group by num_pedido ) ";

        System.out.print(sql + " SELECTValorSaldo ");
        try {
            PreparedStatement stmt = getOraclePreparedStatement(sql);
            stmt.setString(1, sysVariaveis.getCodEmpresa());
            stmt.setString(2, sysVariaveis.getCodEmpresa());

            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                Returno = rs.getString("valor");
            }
            rs.close();
            stmt.close();

        } catch (SQLException ex) {
            System.out.println("875" + ex);
        } catch (ClassNotFoundException ex) {
            System.out.println("876" + ex);
        }
        return Returno;
    }

    public boolean Faturado(String pedido) throws IOException {
        boolean toReturn = false;
        String sql = "SELECT Count(num_pedido) FROM ped_itens WHERE num_pedido = ? AND  qtd_pecas_solic - qtd_pecas_cancel <= qtd_pecas_atend ";

        try {
            PreparedStatement stmt = getOraclePreparedStatement(sql);
            stmt.setString(1, pedido);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                if (rs.getInt(1) > 0) {
                    toReturn = true;
                }
            }
            rs.close();
            stmt.close();
        } catch (SQLException ex) {
            System.out.println("897" + ex);
        } catch (ClassNotFoundException ex) {
            System.out.println("899" + ex);
        }
        return toReturn;
    }

}
