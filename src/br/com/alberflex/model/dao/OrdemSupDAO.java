/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package br.com.alberflex.model.dao;

import API.sysVariaveis;
import br.com.alberflex.dba.DataBase;
import br.com.alberflex.model.dto.Item;
import br.com.alberflex.model.dto.ItemFornec;
import br.com.alberflex.model.dto.ItemSup;
import br.com.alberflex.model.dto.OrdemSup;
import br.com.alberflex.model.dto.PedidoSup;
import br.com.alberflex.model.dto.ProgOrdemSup;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Date;
import java.util.LinkedList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import util.Data;
import util.FormatarNumero;

/**
 *
 * @author fveloso
 */
public class OrdemSupDAO {

    private FormatarNumero fmtNumero = new FormatarNumero();
    String apagar = "";
    private OrdemSup popular(OrdemSup ordemSup, ResultSet rs, PedidoSup ped, Date dataIni, Date dataFim, BigDecimal tol) throws SQLException, ClassNotFoundException, FileNotFoundException, IOException, Exception {
        ordemSup.setCodItem(rs.getString("cod_item"));
        ordemSup.setNumOrdem(rs.getInt("num_oc"));
        ordemSup.setQtdSolic(rs.getBigDecimal("qtd_solic"));
        ordemSup.setQtdRecebida(rs.getBigDecimal("QTD_RECEBIDA"));
        ordemSup.setPreUnitOc(rs.getBigDecimal("pre_unit_oc"));
        //ordemSup.setTotalItemOC(rs.getBigDecimal("qtd_solic").multiply(rs.getBigDecimal("pre_unit_oc")));
        ordemSup.setObservacoes(getObservacoes(rs.getInt("num_oc")));
        ordemSup.setDataEmissao(rs.getDate("dat_emis"));
        ordemSup.setCodTipDespesa(rs.getInt("cod_tip_despesa"));
        ordemSup.setNumVersao(rs.getInt("num_versao"));
        ordemSup.setIesVersaoAtualOC(rs.getString("ies_versao_atual"));
        ordemSup.setDataEntrega(rs.getDate("DAT_ENTREGA_PREV"));
        ordemSup.setProblemas(analisarCotacao(ordemSup, ped, dataIni, dataFim, tol));
        ordemSup.setNumPedido(rs.getInt("num_pedido"));
        ordemSup.setCodUnidMedida(rs.getString("cod_unid_med"));
        ordemSup.setFatConverUnid(rs.getBigDecimal("fat_conver_unid"));
        ordemSup.setIesTipEntrega(rs.getString("ies_tip_entrega"));
        ordemSup.setVersaoAtual(rs.getString("ies_versao_atual").equals("S"));
        ordemSup.setCodFornecedor(rs.getString("cod_fornecedor").trim());
        Item item = new Item();
        item.setCodUnidMed(rs.getString("unid_med_item").trim());
        ordemSup.setItem(item);
        ItemFornec itemFornec = new ItemFornec();
        itemFornec.setCodUnidMedForn(rs.getString("cod_unid_med_forn"));
        itemFornec.setFatConverFornec(rs.getBigDecimal("fat_conver_fornec"));
        ordemSup.setItemFornec(itemFornec);
        
        return ordemSup;
        
    }

    private OrdemSup popular(OrdemSup ordemSup, ResultSet rs) throws SQLException, ClassNotFoundException, FileNotFoundException, IOException {
        ordemSup.setCodItem(rs.getString("cod_item"));
        ordemSup.setNumOrdem(rs.getInt("num_oc"));
        ordemSup.setNumVersao(rs.getInt("num_versao"));
        ordemSup.setQtdSolic(rs.getBigDecimal("qtd_solic"));
        ordemSup.setQtdRecebida(rs.getBigDecimal("QTD_RECEBIDA"));
        ordemSup.setPreUnitOc(rs.getBigDecimal("pre_unit_oc"));
        ordemSup.setTotalItemOC(rs.getBigDecimal("qtd_solic").multiply(rs.getBigDecimal("pre_unit_oc")));
        ordemSup.setObservacoes(getObservacoes(rs.getInt("num_oc")));
        ordemSup.setDataEmissao(rs.getDate("dat_emis"));
        ordemSup.setCodTipDespesa(rs.getInt("cod_tip_despesa"));
        ordemSup.setDataEntrega(rs.getDate("DAT_ENTREGA_PREV"));
        ordemSup.setNumPedido(rs.getInt("num_pedido"));
        ordemSup.setCodUnidMedida(rs.getString("cod_unid_med"));
        ordemSup.setIesTipEntrega(rs.getString("ies_tip_entrega"));
        ordemSup.setVersaoAtual(rs.getString("ies_versao_atual").equals("S"));

        return ordemSup;
    }

    public List<OrdemSup> getOrdensCompra(PedidoSup ped, Date dataIni, Date dataFim, BigDecimal tol) throws ClassNotFoundException, FileNotFoundException, IOException, SQLException, Exception {
        List<OrdemSup> retAprovPedItem = new LinkedList<OrdemSup>();

        // Alterado em 25/08/2017 - icorrea #45508
        /*String sql = "SELECT * FROM ordem_sup o, item i, item_man m WHERE o.cod_empresa = ? "
                + " AND o.num_pedido = ? "
                + " AND not o.ies_situa_oc in ('C','L') "
                + " AND o.cod_empresa = i.cod_empresa "
                + " AND o.cod_item = i.cod_item "
                + " AND i.cod_empresa = m.cod_empresa "
                + " AND i.cod_item = m.cod_item "
                + "order by o.cod_item asc, o.num_oc asc, o.num_versao desc ";*/
        
        //// Adicionado tabela ITEM_FORNEC - icorrea - 08/10/2019 - #49524
        
        String sql = " SELECT o.cod_item, "
                   + "        o.num_oc, "
                   + "        o.qtd_solic, "
                   + "        o.qtd_recebida, "
                   + "        o.pre_unit_oc, "
                   + "        o.dat_emis, "
                   + "        o.cod_tip_despesa, "
                   + "        o.num_versao, "
                   + "        o.dat_entrega_prev, "
                   + "        o.num_pedido, "
                   + "        o.cod_unid_med, "
                   + "        o.fat_conver_unid, "
                   + "        o.ies_tip_entrega, "
                   + "        o.ies_versao_atual, "
                   + "        o.cod_fornecedor, "
                   + "        i.cod_unid_med AS unid_med_item, "
                   + "        if.cod_unid_med_forn, "
                   + "        if.fat_conver_unid AS fat_conver_fornec "
                   + "   FROM ordem_sup o, item i, item_man m, item_fornec if "
                   + "  WHERE o.cod_empresa = ? "
                   + "    AND o.num_pedido = ? "
                   + "    AND not o.ies_situa_oc in ('C','L') "
                   + "    AND o.cod_empresa = i.cod_empresa "
                   + "    AND o.cod_item = i.cod_item "
                   + "    AND i.cod_empresa = m.cod_empresa "
                   + "    AND i.cod_item = m.cod_item "
                   + "    AND o.cod_empresa = if.cod_empresa(+) "
                   + "    AND o.cod_item = if.cod_item(+) "
                   + "    AND o.cod_fornecedor = if.cod_fornecedor(+) "
                   + "  order by o.cod_item asc, o.num_oc asc, o.num_versao desc ";

        PreparedStatement stmt = DataBase.getOraclePreparedStatement(sql);
        stmt.setString(1, sysVariaveis.getCodEmpresa());
        stmt.setInt(2, ped.getNumPedido());
        ResultSet rs = stmt.executeQuery();
        ped.setProblema(false);

        while (rs.next()) {
            OrdemSup itens = new OrdemSup();
            itens = popular(itens, rs, ped, dataIni, dataFim, tol);
            retAprovPedItem.add(itens);
        }
        rs.close();
        stmt.close();

        return retAprovPedItem;
    }

    private List<String[]> analisarCotacao(OrdemSup itens, PedidoSup ped, Date dataIni, Date dataFim, BigDecimal tol) throws SQLException, ClassNotFoundException, FileNotFoundException, IOException, Exception {
        List<String[]> lista = new LinkedList<String[]>();
        String tipo = "A";

        //Valor da última compra
        BigDecimal ultCompra = getPrecoUltCompra(itens.getCodItem());
        if (ultCompra.compareTo(itens.getPreUnitOc()) < 0 && ultCompra.compareTo(BigDecimal.ZERO) != 0) {
            itens.setProblema(true);
            ped.setProblema(true);
            tipo = "E";
            BigDecimal aumento = ((itens.getPreUnitOc().multiply(new BigDecimal(100))).divide(ultCompra, 6, RoundingMode.HALF_UP)).subtract(new BigDecimal(100));
            lista.add(new String[]{tipo, "Valor " + fmtNumero.getValor(aumento, "#,##0.00") + "% maior que última compra."});
        }
        lista.add(new String[]{tipo, "Ult. Compra: " + fmtNumero.getValor(ultCompra, "###,##0.0000") + " - " + (new Data()).getData(getDataUltCompra(itens.getCodItem()).getTime(), "dd/MM/yyyy")});
        lista.add(new String[]{"A", "------------------------------------"});

        tipo = "A";
        //Analisa Necessidade
        if ((new ItemDAO()).isCtrlEstoque(sysVariaveis.getCodEmpresa(), itens.getCodItem())) {
            ItemSup itemSup = (new ItemSupDAO()).getPlanejamentoCompras(sysVariaveis.getCodEmpresa(), itens.getCodItem());
            ItemFornec itemFornec = (new ItemFornecDAO()).getItem(sysVariaveis.getCodEmpresa(), itens.getCodItem(), ped.getCodFornecedorPedido());
            BigDecimal qtdEst = (new EstoqueDAO()).getQtdEstoque(sysVariaveis.getCodEmpresa(), itens.getCodItem());
            BigDecimal qtdPed = (new PedidoSUPDAO()).getQtdSaldo(sysVariaveis.getCodEmpresa(), itens.getCodItem());
            BigDecimal qtdNec = (new NecessidadeDAO()).getSaldoTotal(sysVariaveis.getCodEmpresa(), itens.getCodItem());
            BigDecimal qtdSeg = (new ItemDAO()).getEstSegSupr(sysVariaveis.getCodEmpresa(), itens.getCodItem());
            BigDecimal qtdLoteMin = new BigDecimal(0);
            BigDecimal qtdLoteMult = new BigDecimal(0);
            if(itemFornec.getQtdLoteMinimo() != null){
            qtdLoteMin = itemFornec.getQtdLoteMinimo();  
            }else{
                qtdLoteMin = new BigDecimal(0);
            }
            
            if(itemFornec.getQtdLoteMultiplo() != null){
            qtdLoteMult = itemFornec.getQtdLoteMultiplo();  
            }else{
                qtdLoteMult = new BigDecimal(0); 
            }
 
            BigDecimal qtdMedCompra = (new PedidoSUPDAO()).getMediaCompraMensal(sysVariaveis.getCodEmpresa(),
                    itens.getCodItem(),
                    dataIni,
                    dataFim);

            BigDecimal qtdMedConsumo = (new EstoqueDAO()).getConsumoMedio(sysVariaveis.getCodEmpresa(),
                    itens.getCodItem(),
                    dataIni,
                    dataFim);

            BigDecimal qtdTol = qtdMedCompra.multiply(tol).divide(new BigDecimal(100), 4, RoundingMode.HALF_UP);

            if (itens.getQtdSolic().add(qtdEst).add(qtdPed).subtract(qtdNec).compareTo(qtdMedCompra.add(qtdTol)) > 0) {
                itens.setProblema(true);
                ped.setProblema(true);
                tipo = "E";
                lista.add(new String[]{tipo, "Quantidade maior que necessidade."});
            }
            lista.add(new String[]{tipo, "Estoque: " + fmtNumero.getValor(qtdEst, "###,##0.0000")});
            lista.add(new String[]{tipo, "Pedidos: " + fmtNumero.getValor(qtdPed, "###,##0.0000")});
            lista.add(new String[]{tipo, "Necessidade: " + fmtNumero.getValor(qtdNec, "###,##0.0000")});
            lista.add(new String[]{tipo, "Saldo: " + fmtNumero.getValor(qtdEst.add(qtdPed).subtract(qtdNec), "###,##0.0000")});
            lista.add(new String[]{tipo, "----"});
            lista.add(new String[]{tipo, "Est. Segurança: " + fmtNumero.getValor(qtdSeg, "###,##0.0000")});
            lista.add(new String[]{tipo, "Lote Mínimo: " + fmtNumero.getValor(qtdLoteMin, "###,##0.0000")});
            lista.add(new String[]{tipo, "Lote Múltiplo: " + fmtNumero.getValor(qtdLoteMult, "###,##0.0000")});
            lista.add(new String[]{tipo, "Média Mensal - Compra : " + fmtNumero.getValor(qtdMedCompra, "###,##0.0000")});
            lista.add(new String[]{tipo, "Tolerância: " + fmtNumero.getValor(qtdTol, "###,##0.0000")});
            lista.add(new String[]{tipo, "----"});
            lista.add(new String[]{tipo, "Pré-Aprovação: " + fmtNumero.getValor(qtdMedCompra.add(qtdTol), "###,##0.0000")});
            lista.add(new String[]{tipo, "Programação: " + fmtNumero.getValor(itens.getQtdSolic().add(qtdEst).add(qtdPed).subtract(qtdNec), "###,##0.0000")});
            lista.add(new String[]{"A", "------------------------------------"});
            lista.add(new String[]{tipo, "Média Mensal - Consumo: " + fmtNumero.getValor(qtdMedConsumo, "###,##0.0000")});
        }
        return lista;
    }

    public BigDecimal getPrecoUltCompra(String codItem) throws ClassNotFoundException, FileNotFoundException, IOException, SQLException {
        PedidoSup ordem_sup = new PedidoSup();
        BigDecimal preUnitOc = BigDecimal.ZERO;
        String sqlUltPreco = " SELECT pre_unit_oc FROM ordem_sup "
                + " WHERE num_oc = (SELECT max(num_oc) FROM ordem_sup WHERE cod_empresa = ? and IES_SITUA_OC IN ('L','R') AND IES_VERSAO_ATUAL = 'S' "
                + " AND cod_item = ? ) "
                + " AND cod_empresa = ? "
                + " AND IES_SITUA_OC IN ('L','R') "
                + " AND IES_VERSAO_ATUAL = 'S' ";

        PreparedStatement stmt1 = DataBase.getOraclePreparedStatement(sqlUltPreco);
        stmt1.setString(1, sysVariaveis.getCodEmpresa());
        stmt1.setString(2, codItem);
        stmt1.setString(3, sysVariaveis.getCodEmpresa());

        ResultSet rs1 = stmt1.executeQuery();
        if (rs1.next()) {
            preUnitOc = rs1.getBigDecimal("pre_unit_oc");

        }
        rs1.close();
        stmt1.close();
        return preUnitOc;
    }

    public Date getDataUltCompra(String codItem) throws ClassNotFoundException, FileNotFoundException, IOException, SQLException {

        Date dataUlt = new Date();

        String sqlUltPreco = " SELECT dat_emis FROM ordem_sup "
                + " WHERE num_oc = (SELECT max(num_oc) FROM ordem_sup WHERE cod_empresa = ? and IES_SITUA_OC IN ('L','R') AND IES_VERSAO_ATUAL = 'S' "
                + " AND cod_item = ? ) "
                + " and cod_empresa = ? "
                + " AND IES_SITUA_OC IN ('L','R') "
                + " AND IES_VERSAO_ATUAL = 'S' ";

        PreparedStatement stmt1 = DataBase.getOraclePreparedStatement(sqlUltPreco);
        stmt1.setString(1, sysVariaveis.getCodEmpresa());
        stmt1.setString(2, codItem);
        stmt1.setString(3, sysVariaveis.getCodEmpresa());

        ResultSet rs1 = stmt1.executeQuery();
        if (rs1.next()) {
            dataUlt = rs1.getDate("dat_emis");
        }
        rs1.close();
        stmt1.close();

        return dataUlt;
    }

    public List<String> getObservacoes(int numOrdem) throws ClassNotFoundException, FileNotFoundException, IOException, SQLException {
        List<String> lista = new LinkedList<String>();
        String sql = "SELECT TEX_OBSERV_OC "
                + "FROM ordem_sup_txt "
                + "WHERE cod_empresa = ? "
                + "AND NUM_OC = ? "
                + "AND IES_TIP_TEXTO <> 'K' "
                + "AND TEX_OBSERV_OC <> ' ' "
                + "order by IES_TIP_TEXTO, NUM_SEQ";

        PreparedStatement pmst = DataBase.getOraclePreparedStatement(sql);
        pmst.setString(1, sysVariaveis.getCodEmpresa());
        pmst.setInt(2, numOrdem);
        ResultSet rs = pmst.executeQuery();

        while (rs.next()) {
            lista.add(rs.getString("TEX_OBSERV_OC"));
        }

        rs.close();
        pmst.close();

        return lista;
    }

    public List<OrdemSup> getUltimasCompras(String codItem, String dataIni, String dataFim) throws ClassNotFoundException, FileNotFoundException, IOException, SQLException {
        List<OrdemSup> lista = new LinkedList<OrdemSup>();
        String sql = "SELECT * "
                + "FROM ordem_sup o, pedido_sup p "
                + "WHERE o.cod_empresa = p.cod_empresa "
                + "AND o.num_pedido = p.num_pedido "
                + "AND o.NUM_VERSAO_PEDIDO = p.NUM_VERSAO "
                + "AND o.IES_VERSAO_ATUAL = 'S' "
                + "AND p.IES_VERSAO_ATUAL = 'S' "
                + "AND o.cod_empresa = ? "
                + "AND o.COD_ITEM = rpad(?,15) "
                + "AND (o.DAT_EMIS BETWEEN ? and ? ) "
                + "AND o.IES_SITUA_OC IN ('L','R') "
                + "ORDER BY o.DAT_EMIS desc ";
        
        PreparedStatement pmst = DataBase.getOraclePreparedStatement(sql);
        pmst.setString(1, sysVariaveis.getCodEmpresa());
        pmst.setString(2, codItem);
        pmst.setDate(3, (new Data()).getDateSQL(dataIni, "dd/MM/yyyy"));
        pmst.setDate(4, (new Data()).getDateSQL(dataFim, "dd/MM/yyyy"));
        

        ResultSet rs = pmst.executeQuery();
        int cont = 0;

        while (rs.next() && cont < 20) {
            OrdemSup os = new OrdemSup();
            os = popular(os, rs);
            lista.add(os);
            cont++;
        }
        rs.close();
        pmst.close();
        return lista;
    }

    public List<String[]> getUltimasComprasAcum(String codItem, String dataIni, String dataFim, String codFornec) throws ClassNotFoundException, FileNotFoundException, IOException, SQLException {
        List<String[]> lista = new LinkedList<String[]>();
        String sql = "SELECT to_char(o.dat_emis, 'MM/yyyy') as DATA, "
                + "Min(PRE_UNIT_OC ) as MENOR, "
                + "Max(PRE_UNIT_OC ) as MAIOR, "
                + "Sum(QTD_SOLIC) as QTD "
                + "FROM ordem_sup o, pedido_sup p "
                + "WHERE o.cod_empresa = p.cod_empresa "
                + "AND o.num_pedido = p.num_pedido "
                + "AND o.NUM_VERSAO_PEDIDO = p.NUM_VERSAO "
                + "AND o.IES_VERSAO_ATUAL = 'S' "
                + "AND p.IES_VERSAO_ATUAL = 'S' "
                + "AND o.cod_empresa = ? "
                + "AND o.COD_ITEM = rpad(?,15) "
                + "AND (o.DAT_EMIS BETWEEN ? and ? ) "
                + "AND o.IES_SITUA_OC IN ('L','R') ";
                if(!" ".equals(codFornec)){
                sql+= " AND o.cod_fornecedor = ? ";
                }
                sql += "GROUP BY to_char(o.dat_emis, 'yyyy/MM'), to_char(o.dat_emis, 'MM/yyyy')  "
                + "ORDER BY to_char(o.dat_emis, 'yyyy/MM') desc, to_char(o.dat_emis, 'MM/yyyy')";

        PreparedStatement pmst = DataBase.getOraclePreparedStatement(sql);
        pmst.setString(1, sysVariaveis.getCodEmpresa());
        pmst.setString(2, codItem);
        pmst.setDate(3, (new Data()).getDateSQL(dataIni, "dd/MM/yyyy"));
        pmst.setDate(4, (new Data()).getDateSQL(dataFim, "dd/MM/yyyy"));
        if(!" ".equals(codFornec)){
                pmst.setString(5, codFornec);
        }
        
        ResultSet rs = pmst.executeQuery();
        int cont = 0;

        while (rs.next() && cont < 20) {
            lista.add(new String[]{
                        fmtNumero.getValor(rs.getBigDecimal("QTD"), "#,###,##0.0000"),
                        fmtNumero.getValor(rs.getBigDecimal("MENOR"), "#,###,##0.0000"),
                        fmtNumero.getValor(rs.getBigDecimal("MAIOR"), "#,###,##0.0000"),
                        rs.getString("DATA")
                    });
            cont++;
        }
        rs.close();
        pmst.close();
        return lista;
    }

    public boolean aprovaOrdemSup(Connection con, int numPedido, int numVersao) throws SQLException, ClassNotFoundException, FileNotFoundException, IOException {
        boolean ok = true;
        //boolean erro = false;
        List<OrdemSup> listaOrdens = (new OrdemSupDAO()).getOrdens(sysVariaveis.getCodEmpresa(), numPedido);
        PedidoSup dtoPed = (new PedidoSUPDAO()).getPedido(sysVariaveis.getCodEmpresa(), numPedido, numVersao);
        for (int i = 0; i < listaOrdens.size(); i++) {
            ItemSup dtoItemSup = (new ItemSupDAO()).getPlanejamentoCompras(con, sysVariaveis.getCodEmpresa(), listaOrdens.get(i).getCodItem());
            boolean itemFornec = new ItemFornecDAO().setItemFornecedor(con, dtoPed.getCodEmpresa(), dtoPed.getCodFornecedorPedido(), listaOrdens.get(i), dtoPed, dtoItemSup);

            if (!itemFornec) {
                ok = false;
                //erro = false;
            }
        }

        if (ok) {
            if (new PedidoCompraParametroDAO().setPedidoCompraParametro(con, sysVariaveis.getCodEmpresa(), numPedido, numVersao, dtoPed.getTotalPedido())) {
                String sql = " UPDATE ordem_sup SET IES_SITUA_OC = 'R' "
                        + " WHERE cod_empresa = ? "
                        + " AND num_pedido = ? "
                        + " AND ies_situa_oc = 'A' "
                        + " AND ies_versao_atual = 'S' ";

                PreparedStatement stmt = con.prepareStatement(sql);

                stmt.setString(1, sysVariaveis.getCodEmpresa());
                stmt.setInt(2, numPedido);
                int regAlterados = stmt.executeUpdate();
                stmt.close();
                
                if ( regAlterados == 0 ) {
                    int regAbertas = getOrdensAbertas(sysVariaveis.getCodEmpresa(),numPedido);
                    if(regAbertas==0){
                       ok = true;  
                    }else{
                       ok = false;
                    }
                }
                
            } else {
                ok = false;
                //erro = false;
            }
        }

        return ok;
        //return !erro;
    }

    public List<OrdemSup> getOrdensPendentes(String codEmpresa, String codItem) throws ClassNotFoundException, FileNotFoundException, IOException, SQLException {
        List<OrdemSup> lista = new LinkedList<OrdemSup>();

        String sql = " SELECT * "
                + " FROM PEDIDO_SUP P, ORDEM_SUP O "
                + " WHERE P.COD_EMPRESA=O.COD_EMPRESA "
                + " AND P.NUM_PEDIDO=O.NUM_PEDIDO "
                + " AND P.NUM_VERSAO=O.NUM_VERSAO_PEDIDO "
                + " AND O.IES_SITUA_OC='R' "
                + " AND O.IES_VERSAO_ATUAL='S' "
                + " AND P.IES_SITUA_PED='R' "
                + " AND P.IES_VERSAO_ATUAL='S' "
                + " AND O.COD_EMPRESA= ? "
                + " AND O.COD_ITEM= ? "
                + " ORDER BY O.DAT_ENTREGA_PREV";

        PreparedStatement pmst = DataBase.getOraclePreparedStatement(sql);
        pmst.setString(1, codEmpresa);
        pmst.setString(2, codItem);

        ResultSet rs = pmst.executeQuery();

        OrdemSup ord;

        while (rs.next()) {
            ord = new OrdemSup();
            ord = popular(ord, rs);
            lista.add(ord);
        }

        rs.close();
        pmst.close();

        return lista;
    }

    public List<OrdemSup> getOrdens(String codEmpresa, int numPedido) throws SQLException, ClassNotFoundException, FileNotFoundException, IOException {
        List<OrdemSup> lista = new LinkedList<OrdemSup>();

        String sql = " select * from ordem_sup "
                + " WHERE cod_empresa = ? "
                + " AND num_pedido = ? "
                + " AND ies_situa_oc = 'A' "
                + " AND ies_versao_atual = 'S' ";

        PreparedStatement pmst = DataBase.getOraclePreparedStatement(sql);
        pmst.setString(1, codEmpresa);
        pmst.setInt(2, numPedido);

        ResultSet rs = pmst.executeQuery();

        OrdemSup ordem;
        while (rs.next()) {
            ordem = new OrdemSup();
            ordem = popularOrdensPedido(ordem, rs);
            lista.add(ordem);
        }
        rs.close();
        pmst.close();

        return lista;

    }
    
    public int getOrdensAbertas(String codEmpresa, int numPedido) throws ClassNotFoundException, FileNotFoundException, IOException, SQLException {

        int countOrdens = 0;

        String sql = " select count(*) as cont from ordem_sup "
                + " WHERE cod_empresa = ? "
                + " AND num_pedido = ? "
                + " AND ies_situa_oc = 'A' "
                + " AND ies_versao_atual = 'S' ";

        PreparedStatement stmt1 = DataBase.getOraclePreparedStatement(sql);
        stmt1.setString(1, sysVariaveis.getCodEmpresa());
        stmt1.setInt(2, numPedido);


        ResultSet rs1 = stmt1.executeQuery();
        if (rs1.next()) {
            countOrdens = rs1.getInt("cont");
        }
        rs1.close();
        stmt1.close();

        return countOrdens;
    }

    private OrdemSup popularOrdensPedido(OrdemSup ordemSup, ResultSet rs) throws SQLException {
        ordemSup.setCodItem(rs.getString("cod_item"));
        ordemSup.setNumOrdem(rs.getInt("num_oc"));
        ordemSup.setQtdSolic(rs.getBigDecimal("qtd_solic"));
        ordemSup.setQtdRecebida(rs.getBigDecimal("QTD_RECEBIDA"));
        ordemSup.setPreUnitOc(rs.getBigDecimal("pre_unit_oc"));
        ordemSup.setTotalItemOC(rs.getBigDecimal("qtd_solic").multiply(rs.getBigDecimal("pre_unit_oc")));
        ordemSup.setDataEmissao(rs.getDate("dat_emis"));
        ordemSup.setCodTipDespesa(rs.getInt("cod_tip_despesa"));
        ordemSup.setNumVersao(rs.getInt("num_versao"));
        ordemSup.setDataEntrega(rs.getDate("DAT_ENTREGA_PREV"));
        ordemSup.setNumPedido(rs.getInt("num_pedido"));
        ordemSup.setCodUnidMedida(rs.getString("cod_unid_med"));
        ordemSup.setFatConverUnid(rs.getBigDecimal("fat_conver_unid"));
        ordemSup.setIesTipEntrega(rs.getString("ies_tip_entrega"));
        ordemSup.setVersaoAtual(rs.getString("ies_versao_atual").equals("S"));
        return ordemSup;
    }
    
    private ProgOrdemSup popularProgOrdemSup(ResultSet rs) throws SQLException {
        ProgOrdemSup dtoSet = new ProgOrdemSup();
        dtoSet.setCodEmpresa(rs.getString("cod_empresa"));
        dtoSet.setNumOrdem(rs.getInt("num_oc"));
        dtoSet.setNumVersao(rs.getInt("num_versao"));
        dtoSet.setNumProgEntrega(rs.getInt("num_prog_entrega"));
        dtoSet.setIesSituaProg(rs.getString("ies_situa_prog"));
        dtoSet.setDataEntrega(rs.getDate("dat_entrega_prev"));
        dtoSet.setQtdSolic(rs.getBigDecimal("qtd_solic"));
        dtoSet.setQtdRecebida(rs.getBigDecimal("qtd_recebida"));
        dtoSet.setNumPedidoFornec(rs.getString("num_pedido_fornec"));
        dtoSet.setQtdTransito(rs.getBigDecimal("qtd_em_transito"));
        dtoSet.setDatPalpite(rs.getDate("dat_palpite"));
        dtoSet.setTexObservacao(rs.getString("tex_observacao"));
        dtoSet.setDatOrigem(rs.getDate("dat_origem"));
        return dtoSet;
    }
    
    /**
     * Retorna registros da tabela 
     * @param numOrdemCompra Núm. ordem de compra, 0 para todas.
     * @param numProgEntrega Núm. programação entrega, 0 para todas.
     * @param versaoAtual    true = exibe versão atual da ordem de compra. false = exibe todas.
     * @return Object.
     */
    public Object getProgOrdemSup(int numOrdemCompra, int numProgEntrega, boolean versaoAtual) {
        
        Object toReturn = null;
        
        String sql = " SELECT po.cod_empresa, po.num_oc, po.num_versao, po.num_prog_entrega, po.ies_situa_prog, po.dat_entrega_prev, po.qtd_solic, "
                   + "        po.qtd_recebida, po.num_pedido_fornec, po.qtd_em_transito, po.dat_palpite, po.tex_observacao, po.dat_origem "
                   + "   FROM ordem_sup o, prog_ordem_sup po "
                   + "  WHERE o.cod_empresa = po.cod_empresa "
                   + "    AND o.num_oc = po.num_oc "
                   + "    AND o.num_versao = po.num_versao "
                   + "    AND o.cod_empresa = ? "
                   + (numOrdemCompra > 0 ? " AND o.num_oc = ? " : "")
                   + (numProgEntrega > 0 ? " AND po.num_prog_entrega = ? " : "")
                   + (versaoAtual ? " AND o.ies_versao_atual = 'S' " : "")
                   + " ORDER BY po.cod_empresa, po.num_oc, po.num_versao, po.num_prog_entrega ";
        
        try {
            PreparedStatement pstmt = DataBase.getOraclePreparedStatement(sql);
            int contParam = 1;
            pstmt.setString(contParam++, sysVariaveis.getCodEmpresa());
            if (numOrdemCompra > 0) pstmt.setInt(contParam++, numOrdemCompra);
            if (numProgEntrega > 0) pstmt.setInt(contParam++, numProgEntrega);
            ResultSet rs = pstmt.executeQuery();
            
            List<ProgOrdemSup> lstGet = new LinkedList<ProgOrdemSup>();
            while (rs.next()) {
                ProgOrdemSup dtoGet = this.popularProgOrdemSup(rs);
                lstGet.add(dtoGet);
            }
            
            if (lstGet.size() > 0) {
                toReturn = lstGet;
            }
            
            rs.close();
            pstmt.close();
            
        } catch (ClassNotFoundException ex) {
            toReturn = null;
            Logger.getLogger(OrdemSupDAO.class.getName()).log(Level.SEVERE, null, ex);
        } catch (IOException ex) {
            toReturn = null;
            Logger.getLogger(OrdemSupDAO.class.getName()).log(Level.SEVERE, null, ex);
        } catch (SQLException ex) {
            toReturn = null;
            Logger.getLogger(OrdemSupDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
        
        return toReturn;
        
    }
    
}
