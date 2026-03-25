package br.com.alberflex.model.dao;

import API.sysVariaveis;
import br.com.alberflex.dba.DataBase;
import br.com.alberflex.model.dto.AlbComisControle;
import br.com.alberflex.model.dto.Cliente;
import br.com.alberflex.model.dto.Item;
import br.com.alberflex.model.dto.PedItensGrade;
import br.com.alberflex.model.dto.Pedido;
import br.com.alberflex.model.dto.PedidoAta;
import br.com.alberflex.model.dto.Representante;
import br.com.alberflex.model.enumeracao.TiposVenda;
import br.com.alberflex.util.Data;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.LinkedList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author cmestre
 */
public class PedidoDAO extends DataBase {

    public static final int TODOS = 0;
    public static final int FATURADOS = 1;
    public static final int NAO_FATURADOS = 2;

    public PedidoDAO() throws SQLException {
    }

    /**
     * Recupera prazo de entrega dos pedidos.
     *
     * @author Vinicius Serpa
     * @since 25/02/2009
     * @version 1
     * @param ped Pedido que será verificado.
     * @return Retorna o prazo de entrega de um pedido.
     */
    public String getPrzEntrega(Pedido ped) throws SQLException, ClassNotFoundException, IOException {
        String przEntrega = "";
        String sql
                = " SELECT   To_Char(prz_entrega, 'DD/MM/YYYY') prz_entrega "
                + " FROM     ped_itens pi "
                + " WHERE    num_pedido = ? "
                + " and      cod_empresa = ?"
                + " UNION "
                + " SELECT   To_Char(prz_entrega, 'DD/MM/YYYY') prz_entrega "
                + " FROM     ped_itens_hist pi "
                + " WHERE    num_pedido = ? "
                + " and      cod_empresa = ?";
        PreparedStatement stmt = getOraclePreparedStatement(sql);
        stmt.setString(1, ped.getNumPedido());
        stmt.setString(2, ped.getCodEmpresa());
        stmt.setString(3, ped.getNumPedido());
        stmt.setString(4, ped.getCodEmpresa());
        ResultSet rs = stmt.executeQuery();
        if (rs.next()) {
            przEntrega = rs.getString("prz_entrega");
        }
        rs.close();
        stmt.close();
        return przEntrega;
    }

    /**
     * Usar o método com 2 parâmetros. Verifica o Pedido em busca de itens de
     * estofados. Os itens 500010.00 e 500020.00 não são móveis ou estofados,
     * portanto, não são considerados. A natureza de operação 222 do pedido
     * indica brinde e também não poderá aparecer.
     *
     * @author Tiago sutilo
     * @since 18/05/2010
     * @version 3
     * @param numPedido Pedido que será verificado.
     * @return Retorna a quantidade de itens de estofados encontrados em um
     * Pedido.
     */
    public int getQtdEstofados(String numPedido, String codEmpresa) throws SQLException, ClassNotFoundException, IOException {
        int qtdEstofados = 0;
        String sql
                = " SELECT   sum(pi.qtd_pecas_solic - pi.qtd_pecas_cancel - pi.qtd_pecas_atend) as qtd "
                + " FROM     pedidos p, "
                + "          ped_itens pi, "
                + "          item i "
                + " WHERE    p.num_pedido = pi.num_pedido "
                + " AND      p.cod_empresa = pi.cod_empresa "
                + " AND      pi.cod_empresa = i.cod_empresa "
                + " AND      pi.cod_item = i.cod_item "
                + " AND      i.cod_familia in ('049', '050', '051', '052', '053', '054','055','056') "
                + " AND      i.cod_item not in ('500010.00', '500020.00') "
                + " AND      p.cod_nat_oper <> 222 "
                + " AND      p.num_pedido = ? "
                + " and      p.cod_empresa = ? ";
        PreparedStatement stmt = getOraclePreparedStatement(sql);
        stmt.setString(1, numPedido);
        stmt.setString(2, codEmpresa);
        ResultSet rs = stmt.executeQuery();
        if (rs.next()) {
            qtdEstofados = rs.getInt("qtd");
        }
        rs.close();
        stmt.close();
        return qtdEstofados;
    }

    /**
     * (*** OBSOLETO ***) Usar o método com 2 parâmetros. Verifica o Pedido em
     * busca de itens de estofados. Os itens 500010.00 e 500020.00 não são
     * móveis ou estofados, portanto, não são considerados. A natureza de
     * operação 222 do pedido indica brinde e também não poderá aparecer.
     *
     * @author Vinicius Serpa
     * @since 23/10/2008
     * @version 3
     * @param ped Pedido que será verificado.
     * @return Retorna a quantidade de itens de estofados encontrados em um
     * Pedido.
     */
    public int getQtdEstofados(Pedido ped) throws SQLException, ClassNotFoundException, IOException {
        int qtdEstofados = 0;
        String sql
                = " SELECT   sum(pi.qtd_pecas_solic - pi.qtd_pecas_cancel - pi.qtd_pecas_atend) as qtd "
                + " FROM     pedidos p, "
                + "          ped_itens pi, "
                + "          item i "
                + " WHERE    p.num_pedido = pi.num_pedido "
                + " AND      p.cod_empresa = pi.cod_empresa "
                + " AND      pi.cod_empresa = i.cod_empresa "
                + " AND      pi.cod_item = i.cod_item "
                + " AND      i.cod_familia in ('049', '050', '051', '052', '053', '054','055','056') "
                + " AND      i.cod_item not in ('500010.00', '500020.00') "
                + " AND      p.cod_nat_oper <> 222 "
                + " AND      p.num_pedido = ? "
                + " and      p.cod_empresa = ? ";
        PreparedStatement stmt = getOraclePreparedStatement(sql);
        stmt.setString(1, ped.getNumPedido());
        stmt.setString(2, ped.getCodEmpresa());
        ResultSet rs = stmt.executeQuery();
        if (rs.next()) {
            qtdEstofados = rs.getInt("qtd");
        }
        rs.close();
        stmt.close();
        return qtdEstofados;
    }

    /**
     * Verifica o Pedido em busca de itens de estofados. Os itens 500010.00 e
     * 500020.00 não são móveis ou estofados, portanto, não são considerados. A
     * natureza de operação 222 do pedido indica brinde e também não poderá
     * aparecer.
     *
     * @author Vinicius Serpa
     * @since 23/10/2008
     * @version 3
     * @param ped Pedido que será verificado.
     * @param tipo [T]otal [S]aldo
     * @return Retorna a quantidade de itens de estofados encontrados em um
     * Pedido.
     */
    public int getQtdEstofados(Pedido ped, String tipo) throws SQLException, ClassNotFoundException, IOException {
        int qtdEstofados = 0;
        String sql;
        if (tipo.equals("T")) {
            sql
                    = " SELECT   sum(pi.qtd_pecas_solic - pi.qtd_pecas_cancel) as qtd "
                    + " FROM     pedidos p, "
                    + "          ped_itens pi, "
                    + "          item i "
                    + " WHERE    p.num_pedido = pi.num_pedido "
                    + " AND      p.cod_empresa = pi.cod_empresa "
                    + " AND      pi.cod_empresa = i.cod_empresa "
                    + " AND      pi.cod_item = i.cod_item "
                    + " AND      i.cod_familia in ('049', '050', '051', '052', '053', '054','055,'056') "
                    + " AND      i.cod_item not in ('500010.00', '500020.00') "
                    + " AND      p.cod_nat_oper <> 222 "
                    + " AND      p.num_pedido = ? "
                    + " and      p.cod_empresa = ? ";
        } else {
            sql
                    = " SELECT   sum(pi.qtd_pecas_solic - pi.qtd_pecas_cancel - pi.qtd_pecas_atend) as qtd "
                    + " FROM     pedidos p, "
                    + "          ped_itens pi, "
                    + "          item i "
                    + " WHERE    p.num_pedido = pi.num_pedido "
                    + " AND      p.cod_empresa = pi.cod_empresa "
                    + " AND      pi.cod_empresa = i.cod_empresa "
                    + " AND      pi.cod_item = i.cod_item "
                    + " AND      i.cod_familia in ('049', '050', '051', '052', '053', '054','055','056') "
                    + " AND      i.cod_item not in ('500010.00', '500020.00') "
                    + " AND      p.cod_nat_oper <> 222 "
                    + " AND      p.num_pedido = ? "
                    + " and      p.cod_empresa = ? ";
        }
        PreparedStatement stmt = getOraclePreparedStatement(sql);
        stmt.setString(1, ped.getNumPedido());
        stmt.setString(2, ped.getCodEmpresa());
        ResultSet rs = stmt.executeQuery();
        if (rs.next()) {
            qtdEstofados = rs.getInt("qtd");
        }
        rs.close();
        stmt.close();
        return qtdEstofados;
    }

    /**
     * Verifica o Pedido em busca de itens de estofados. Os itens 500010.00 e
     * 500020.00 não são móveis ou estofados, portanto, não são considerados. A
     * natureza de operação 222 do pedido indica brinde e também não poderá
     * aparecer.
     *
     * @author Vinicius Serpa
     * @since 23/10/2008
     * @version 3
     * @param ped Pedido que será verificado.
     * @param codigo Código do Apontamento
     * @return Retorna a quantidade de itens de estofados Apontado pela
     * Montagem.
     */
    public int getQtdEstofadosApontados(Pedido ped, String codigo) throws SQLException, ClassNotFoundException, IOException {
        int qtdproduzida = 0;
        String sql
                = " SELECT   sum(pp.qtde_apon) as qtd "
                + " FROM     alb_pedido_producao pp "
                + " WHERE    cod_operacao = ?"
                + " AND      pp.num_pedido = ? "
                + " and      pp.cod_empresa = ?";
        PreparedStatement stmt = getOraclePreparedStatement(sql);
        stmt.setString(1, codigo);
        stmt.setString(2, ped.getNumPedido());
        stmt.setString(3, ped.getCodEmpresa());
        ResultSet rs = stmt.executeQuery();
        while (rs.next()) {
            qtdproduzida = rs.getInt("qtd");
        }
        rs.close();
        stmt.close();
        return qtdproduzida;
    }

    /**
     * Verifica o Pedido em busca de itens de estofados. Os itens 500010.00 e
     * 500020.00 não são móveis ou estofados, portanto, não são considerados. A
     * natureza de operação 222 do pedido indica brinde e também não poderá
     * aparecer.
     *
     * @author Vinicius Serpa
     * @since 23/10/2008
     * @version 3
     * @param datInicial Data inicial do período consultado.
     * @param datFinal Data final do período consultado.
     * @return Retorna a quantidade de itens de estofados encontrados em um
     * período.
     */
    public int getQtdEstofados(Data datInicial, Data datFinal, String codEmpresa) throws SQLException, ClassNotFoundException, IOException {
        int qtdEstofados = 0;
        String sql
                = " SELECT   sum(pi.qtd_pecas_solic - pi.qtd_pecas_cancel - pi.qtd_pecas_atend) as qtd "
                + " FROM     pedidos p, "
                + "          ped_itens pi, "
                + "          item i "
                + " WHERE    p.num_pedido = pi.num_pedido "
                + " AND      p.cod_empresa = pi.cod_empresa "
                + " AND      pi.cod_empresa = i.cod_empresa "
                + " AND      pi.cod_item = i.cod_item "
                + " AND      i.cod_familia in ('049', '050', '051', '052', '053', '054','055','056') "
                + " AND      i.cod_item not in ('500010.00', '500020.00') "
                + " AND      p.cod_nat_oper <> 222 "
                + " AND      pi.prz_entrega between ? and ? "
                + " and      p.cod_empresa = ?";
        PreparedStatement stmt = getOraclePreparedStatement(sql);
        stmt.setString(1, datInicial.getDia() + "/" + (datInicial.getMes() + 1) + "/" + datInicial.getAno());
        stmt.setString(2, datFinal.getDia() + "/" + (datFinal.getMes() + 1) + "/" + datFinal.getAno());
        stmt.setString(3, codEmpresa);
        ResultSet rs = stmt.executeQuery();
        while (rs.next()) {
            qtdEstofados = rs.getInt("qtd");
        }
        rs.close();
        stmt.close();
        return qtdEstofados;
    }

    /**
     * Verifica se um Pedido está bloqueado pelo Comercial.
     *
     * @author Vinicius Serpa
     * @since 23/10/2008
     * @version 1
     * @param ped Pedido que será verificado.
     * @return Retorna true se o Pedido estiver bloqueado, false se não estiver.
     */
    public boolean isBloqueado(Pedido ped) throws SQLException, ClassNotFoundException, IOException {
        boolean bloqueado = false;
        String sql
                = " SELECT   num_pedido "
                + " FROM     logix.alb_pedido_bloq "
                + " WHERE    cod_empresa = ? "
                + " AND      num_pedido = ? "
                + " AND      dat_unlock IS NULL ";
        PreparedStatement stmt = getOraclePreparedStatement(sql);
        stmt.setString(1, ped.getCodEmpresa());
        stmt.setString(2, ped.getNumPedido());
        ResultSet rs = stmt.executeQuery();
        if (rs.next()) {
            bloqueado = true;
        }
        rs.close();
        stmt.close();
        return bloqueado;

    }

    /**
     * Verifica se um Pedido é prioridade no sistema.
     *
     * @author Vinicius Serpa
     * @since 26/11/2008
     * @version 1
     * @param ped Pedido que será verificado.
     * @return Retorna true se o Pedido for prioridade, false se não for.
     */
    public boolean isPrioritario(Pedido ped) throws SQLException, ClassNotFoundException, IOException {
        boolean prioritario = false;
        String sql
                = " SELECT   num_pedido "
                + " FROM     logix.alb_pedido_prior "
                + " WHERE    cod_empresa = ? "
                + " AND      num_pedido = ? ";
        PreparedStatement stmt = getOraclePreparedStatement(sql);
        stmt.setString(1, ped.getCodEmpresa());
        stmt.setString(2, ped.getNumPedido());
        ResultSet rs = stmt.executeQuery();
        if (rs.next()) {
            prioritario = true;
        }
        rs.close();
        stmt.close();
        return prioritario;
    }

    /**
     * Verifica se um Pedido é prioridade no sistema.
     *
     * @author Vinicius Serpa
     * @since 26/11/2008
     * @version 1
     * @param ped Pedido que será verificado.
     * @return Retorna true se o Pedido for prioridade, false se não for.
     */
    public boolean isPrioritario(String codEmpresa, String numPedido) throws SQLException, ClassNotFoundException, IOException {
        boolean prioritario = false;
        String sql
                = " SELECT   num_pedido "
                + " FROM     logix.alb_pedido_prior "
                + " WHERE    cod_empresa = ? "
                + " AND      num_pedido = ? ";
        PreparedStatement stmt = getOraclePreparedStatement(sql);
        stmt.setString(1, codEmpresa);
        stmt.setString(2, numPedido);
        ResultSet rs = stmt.executeQuery();
        if (rs.next()) {
            prioritario = true;
        }
        rs.close();
        stmt.close();
        return prioritario;
    }

    /**
     * Determina se um Pedido é prioridade no sistema ou não.
     *
     * @author Vinicius Serpa
     * @since 03/12/2008
     * @version 1
     * @param ped Pedido que será verificado.
     * @param prioritario Booleano que determina se o pedido é prioritário.
     * @return Não há valor de retorno.
     */
    public void setPrioritario(Pedido ped, boolean prioritario) throws SQLException, ClassNotFoundException, IOException {
        String sql = "";
        if (prioritario) {
            sql
                    = " INSERT   INTO logix.alb_pedido_prior (cod_empresa, num_pedido) "
                    + " VALUES   (?, ?) ";
        } else {
            sql
                    = " DELETE  FROM logix.alb_pedido_prior "
                    + " WHERE   cod_empresa = ? and num_pedido = ? ";
        }
        PreparedStatement stmt = getOraclePreparedStatement(sql);
        stmt.setString(1, ped.getCodEmpresa());
        stmt.setString(2, ped.getNumPedido());
        stmt.executeQuery();
        stmt.close();
    }

    /**
     * Verifica se um Pedido está aprovado pelo Comercial.
     *
     * @author Vinicius Serpa
     * @since 23/10/2008
     * @version 1
     * @param ped Pedido que será verificado.
     * @return Retorna true se o Pedido estiver aprovado, false se não estiver.
     */
    public boolean isAprovadoComercial(Pedido ped) throws SQLException, ClassNotFoundException, IOException {
        boolean aprovado = false;
        String sql
                = " SELECT   num_pedido "
                + " FROM     logix.alb_comis_controle "
                + " WHERE    (versao_atual = 'S' OR versao_atual IS NULL) "
                + " AND      aprovado = 'S' "
                + " and      cod_empresa = ? "
                + " AND      num_pedido = ? ";
        PreparedStatement stmt = getOraclePreparedStatement(sql);
        stmt.setString(1, ped.getCodEmpresa());
        stmt.setString(2, ped.getNumPedido());
        ResultSet rs = stmt.executeQuery();
        if (rs.next()) {
            aprovado = true;
        }
        rs.close();
        stmt.close();
        return aprovado;

    }

    /**
     * Verifica se um Pedido está aprovado pelo Financeiro.
     *
     * @author Vinicius Serpa
     * @since 23/10/2008
     * @version 1
     * @param ped Pedido que será verificado.
     * @return Retorna true se o Pedido estiver aprovado, false se não estiver.
     */
    public boolean isAprovadoFinanceiro(Pedido ped) throws SQLException, ClassNotFoundException, IOException {
        boolean aprovado = false;
        String sql
                = " SELECT   num_pedido "
                + " FROM     logix.alb_comis_controle "
                + " WHERE    (versao_atual = 'S' OR versao_atual IS NULL) "
                + " AND      aprova_financ = 'S' "
                + " and      cod_empresa = ? "
                + " AND      num_pedido = ? ";
        PreparedStatement stmt = getOraclePreparedStatement(sql);
        stmt.setString(1, ped.getCodEmpresa());
        stmt.setString(2, ped.getNumPedido());
        ResultSet rs = stmt.executeQuery();
        if (rs.next()) {
            aprovado = true;
        }
        rs.close();
        stmt.close();
        return aprovado;
    }

    /**
     * Verifica se um Pedido está liberado para carregamento / faturamento.
     *
     * @author Vinicius Serpa
     * @since 11/02/2009
     * @version 1
     * @param ped Pedido que será verificado.
     * @return Retorna true se o Pedido estiver liberado, false se não estiver.
     */
    public boolean isLiberadoCarregamento(Pedido ped) throws SQLException, ClassNotFoundException, IOException {
        boolean aprovado = false;
        String sql
                = " SELECT     num_pedido "
                + " FROM     logix.alb_comis_controle "
                + " WHERE    (versao_atual = 'S' OR versao_atual IS NULL) "
                + " AND      aprova_exped = 'S' "
                + " AND      cod_empresa = ? "
                + " AND      num_pedido = ? ";
        PreparedStatement stmt = getOraclePreparedStatement(sql);
        stmt.setString(1, ped.getCodEmpresa());
        stmt.setString(2, ped.getNumPedido());
        ResultSet rs = stmt.executeQuery();
        if (rs.next()) {
            aprovado = true;
        }
        rs.close();
        stmt.close();
        return aprovado;
    }

    public boolean isFaturadoParcial(Pedido ped) throws SQLException, ClassNotFoundException, IOException {
        boolean aprovado = false;
        String sql = " SELECT * FROM ped_itens WHERE cod_empresa = ? AND num_pedido = ? AND qtd_pecas_atend - qtd_pecas_cancel > 0 ";
        PreparedStatement stmt = getOraclePreparedStatement(sql);
        stmt.setString(1, ped.getCodEmpresa());
        stmt.setString(2, ped.getNumPedido());
        ResultSet rs = stmt.executeQuery();
        if (rs.next()) {
            aprovado = true;
        }
        rs.close();
        stmt.close();
        return aprovado;
    }

    /**
     * Verifica se um Pedido está embalado pela Montagem.
     *
     * @author Vinicius Serpa
     * @since 23/10/2008
     * @version 2
     * @param ped Pedido que será verificado.
     * @return Retorna true se o Pedido estiver totalmente embalado, false se
     * não estiver.
     */
    public boolean isEmbaladoMontagem(Pedido ped) throws SQLException, IOException, ClassNotFoundException {
        boolean pedidoEmbalado = true;
        if (pedidoEmbalado && this.isEstofado(ped)) {
            if (!this.isEmbaladoMontagem(ped, "E")) {
                pedidoEmbalado = false;
            }
        }
        if (pedidoEmbalado && this.isMovel(ped)) {
            if (!this.isEmbaladoMontagem(ped, "M")) {
                pedidoEmbalado = false;
            }
        }
        return pedidoEmbalado;
    }

    /**
     * Verifica se um Pedido está embalado pela Montagem. Leva em consideração
     * apenas móveis ou estofados.
     *
     * @author Vinicius Serpa
     * @since 23/10/2008
     * @version 1
     * @param ped Pedido que será verificado.
     * @param tipoItem "M" verifica móveis, "E" verifica estofados.
     * @return Retorna true se o Pedido estiver embalado, false se não estiver.
     */
    public boolean isEmbaladoMontagem(Pedido ped, String tipoItem) throws SQLException, ClassNotFoundException, IOException {
        boolean embalado = false;
        String sql
                = " SELECT   * "
                + " FROM     logix.alb_pedido_montagem "
                + " WHERE    cod_empresa = ? "
                + " AND      ies_tipo = ? "
                + " AND      num_pedido = ? ";
        PreparedStatement stmt = getOraclePreparedStatement(sql);
        stmt.setString(1, ped.getCodEmpresa());
        stmt.setString(2, tipoItem);
        stmt.setString(3, ped.getNumPedido());
        ResultSet rs = stmt.executeQuery();
        if (rs.next()) {
            embalado = true;
        }
        rs.close();
        stmt.close();
        return embalado;
    }

    /**
     * Verifica se todos os itens de um Pedido estão Faturados.
     *
     * @author Vinicius Serpa
     * @since 23/10/2008
     * @version 2
     * @param ped Pedido que será verificado.
     * @return Retorna true se o Pedido estiver totalmente Faturado, false se
     * não tiver.
     */
    public boolean isFaturadoTotalmente(Pedido ped) throws SQLException, ClassNotFoundException, IOException {
        boolean faturado = false;
        String sql
                = " SELECT   pi.num_pedido, "
                + "          Sum(qtd_pecas_atend) qtd_pecas_atend, "
                + "          Sum(qtd_pecas_solic) qtd_pecas_solic, "
                + "          Sum(qtd_pecas_cancel) qtd_pecas_cancel "
                + " FROM     logix.ped_itens pi "
                + " WHERE    qtd_pecas_atend > 0 "
                + " AND      num_pedido = ? "
                + " and      cod_empresa = ? "
                + " GROUP    BY pi.num_pedido "
                + " UNION ALL "
                + " SELECT   pi.num_pedido, "
                + "          Sum(qtd_pecas_atend) qtd_pecas_atend, "
                + "          Sum(qtd_pecas_solic) qtd_pecas_solic, "
                + "          Sum(qtd_pecas_cancel) qtd_pecas_cancel "
                + " FROM     logix.ped_itens_hist pi "
                + " WHERE    qtd_pecas_atend > 0 "
                + " AND      num_pedido = ? "
                + " and      cod_empresa = ? "
                + " GROUP    BY pi.num_pedido ";
        PreparedStatement stmt = getOraclePreparedStatement(sql);
        stmt.setString(1, ped.getNumPedido());
        stmt.setString(2, ped.getCodEmpresa());
        stmt.setString(3, ped.getNumPedido());
        stmt.setString(4, ped.getCodEmpresa());
        ResultSet rs = stmt.executeQuery();
        if (rs.next()) {
            faturado = true;
        }
        rs.close();
        stmt.close();
        return faturado;
    }

    /**
     * Verifica se um Pedido possui algum item Faturado.
     *
     * @author Vinicius Serpa
     * @since 23/10/2008
     * @version 2
     * @param ped Pedido que será verificado.
     * @return Retorna true se o Pedido tiver itens Faturados, false se não
     * tiver.
     */
    public boolean isFaturado(Pedido ped) throws SQLException, ClassNotFoundException, IOException {
        boolean faturado = false;
        String sql
                = " SELECT   num_pedido "
                + " FROM     logix.ped_itens pi "
                + " WHERE    qtd_pecas_atend > 0 "
                + " AND      qtd_pecas_atend = qtd_pecas_solic - qtd_pecas_cancel "
                + " AND      num_pedido = ? "
                + " and      cod_empresa = ? "
                + " GROUP    BY num_pedido "
                + " UNION ALL "
                + " SELECT   num_pedido "
                + " FROM     logix.ped_itens_hist pi "
                + " WHERE    qtd_pecas_atend > 0 "
                + " AND      qtd_pecas_atend = qtd_pecas_solic - qtd_pecas_cancel "
                + " AND      num_pedido = ? "
                + " and      cod_empresa = ? "
                + " GROUP    BY num_pedido ";
        PreparedStatement stmt = getOraclePreparedStatement(sql);
        stmt.setString(1, ped.getNumPedido());
        stmt.setString(2, ped.getCodEmpresa());
        stmt.setString(3, ped.getNumPedido());
        stmt.setString(4, ped.getCodEmpresa());
        ResultSet rs = stmt.executeQuery();
        if (rs.next()) {
            faturado = true;
        }
        rs.close();
        stmt.close();
        return faturado;
    }

    /**
     * Verifica se um Pedido possui itens de estofados. Os itens 500010.00 e
     * 500020.00 não são móveis ou estofados, portanto, não são considerados. A
     * natureza de operação 222 do pedido indica brinde e também não poderá
     * aparecer.
     *
     * @author Vinicius Serpa
     * @since 23/10/2008
     * @version 3
     * @param ped Pedido que será verificado.
     * @return Retorna true se o Pedido tiver itens de estofados, false se não
     * tiver.
     */
    public boolean isEstofado(Pedido ped) throws SQLException, ClassNotFoundException, IOException {
        boolean estofado = false;
        String sql
                = " SELECT   p.num_pedido "
                + " FROM     logix.pedidos p, "
                + "          logix.ped_itens pi, "
                + "          logix.item i, "
                + "          ALB_FAMILIA_RELAC a "
                + " WHERE    p.cod_empresa = pi.cod_empresa "
                + " AND      p.num_pedido = pi.num_pedido "
                + " AND      pi.cod_empresa = i.cod_empresa "
                + " AND      pi.cod_item = i.cod_item "
                + " AND      i.cod_familia =a.cod_familia "
                + " AND      a.cod_familia_res = 2 "
                + " AND      i.cod_item not in ('500010.00', '500020.00') "
                + " AND      p.cod_nat_oper <> 222 "
                + " AND      pi.qtd_pecas_solic - pi.qtd_pecas_atend - pi.qtd_pecas_cancel > 0 "
                + " AND      p.num_pedido = ? "
                + " and      p.cod_empresa = ? "
                + " UNION ALL "
                + " SELECT   p.num_pedido "
                + " FROM     logix.pedidos_hist p, "
                + "          logix.ped_itens_hist pi, "
                + "          logix.item i, "
                + "          ALB_FAMILIA_RELAC a "
                + " WHERE    p.cod_empresa = pi.cod_empresa "
                + " AND      p.num_pedido = pi.num_pedido "
                + " AND      pi.cod_empresa = i.cod_empresa "
                + " AND      pi.cod_item = i.cod_item "
                + " AND      i.cod_familia =a.cod_familia "
                + " AND      a.cod_familia_res = 2 "
                + " AND      i.cod_item not in ('500010.00', '500020.00') "
                + " AND      p.cod_nat_oper <> 222 "
                + " AND      pi.qtd_pecas_solic - pi.qtd_pecas_atend - pi.qtd_pecas_cancel > 0 "
                + " AND      p.num_pedido = ? "
                + " and      p.cod_empresa = ? ";
        PreparedStatement stmt = getOraclePreparedStatement(sql);
        stmt.setString(1, ped.getNumPedido());
        stmt.setString(2, ped.getCodEmpresa());
        stmt.setString(3, ped.getNumPedido());
        stmt.setString(4, ped.getCodEmpresa());
        ResultSet rs = stmt.executeQuery();
        if (rs.next()) {
            estofado = true;
        }
        rs.close();
        stmt.close();
        return estofado;
    }

    /**
     * Verifica se um Pedido possui itens de móveis Os itens 500010.00 e
     * 500020.00 não são móveis ou estofados, portanto, não são considerados. A
     * natureza de operação 222 do pedido indica brinde e também não poderá
     * aparecer.
     *
     * @author Vinicius Serpa
     * @since 23/10/2008
     * @version 3
     * @param ped Pedido que será verificado
     * @return Retorna true se o Pedido tiver itens de móveis, false se não
     * tiver.
     */
    public boolean isMovel(Pedido ped) throws SQLException, ClassNotFoundException, IOException {
        boolean movel = false;
        String sql
                = " SELECT   p.num_pedido "
                + " FROM     logix.pedidos p, "
                + "          logix.ped_itens pi, "
                + "          logix.item i, "
                + "          ALB_FAMILIA_RELAC a "
                + " WHERE    p.cod_empresa = pi.cod_empresa "
                + " AND      p.num_pedido = pi.num_pedido "
                + " AND      pi.cod_empresa = i.cod_empresa "
                + " AND      pi.cod_item = i.cod_item "
                + " AND      i.cod_familia =a.cod_familia"
                + " AND      i.cod_empresa = a.cod_empresa"
                + " AND      a.cod_familia_res = 1"
                + " AND      i.cod_item not in ('500010.00', '500020.00') "
                + " AND      p.cod_nat_oper <> 222 "
                + " AND      pi.qtd_pecas_solic - pi.qtd_pecas_atend - pi.qtd_pecas_cancel > 0 "
                + " AND      p.num_pedido = ? "
                + " and      p.cod_empresa = ? "
                + " UNION ALL "
                + " SELECT   p.num_pedido "
                + " FROM     logix.pedidos_hist p, "
                + "          logix.ped_itens_hist pi, "
                + "          logix.item i, "
                + "          ALB_FAMILIA_RELAC a "
                + " WHERE    p.cod_empresa = pi.cod_empresa "
                + " AND      p.num_pedido = pi.num_pedido "
                + " AND      pi.cod_empresa = i.cod_empresa "
                + " AND      pi.cod_item = i.cod_item "
                + " AND      i.cod_familia = a.cod_familia "
                + " AND      i.cod_empresa = a.cod_empresa"
                + " AND      a.cod_familia_res = 1"
                + " AND      i.cod_item not in ('500010.00', '500020.00') "
                + " AND      p.cod_nat_oper <> 222 "
                + " AND      pi.qtd_pecas_solic - pi.qtd_pecas_atend - pi.qtd_pecas_cancel > 0 "
                + " AND      p.num_pedido = ? "
                + " and      p.cod_empresa = ? ";
        PreparedStatement stmt = getOraclePreparedStatement(sql);
        stmt.setString(1, ped.getNumPedido());
        stmt.setString(2, ped.getCodEmpresa());
        stmt.setString(3, ped.getNumPedido());
        stmt.setString(4, ped.getCodEmpresa());
        ResultSet rs = stmt.executeQuery();
        if (rs.next()) {
            movel = true;
        }
        rs.close();
        stmt.close();
        return movel;
    }

    /**
     * Verifica se o pedido contém item especial
     *
     * @author Vinicius Serpa
     * @since 24/07/2009
     * @version 1
     * @param ped Pedido que será verificado.
     * @return Retorna true se o Pedido tiver item especial, ou false se não
     * tiver.
     */
    public boolean isEspecial(Pedido ped) throws SQLException, ClassNotFoundException, IOException {
        boolean especial = false;
        String sql
                = " SELECT   p.num_pedido "
                + " from     pedidos p "
                + " where    cod_empresa = ? "
                + " and     p.num_pedido = ?  "
                + " AND      ( "
                + "             p.num_pedido in ( "
                + "                               SELECT   distinct num_pedido "
                + "                               from     ped_itens "
                + "                               where    substr(cod_item,1,2) in ('PE','FL','82') "
                + "                             ) "
                + "           or p.num_pedido in ( "
                + "                                  select   distinct num_pedido "
                + "                                  from     ped_itens_grade "
                + "                                  where    cod_grade_1 = '97' "
                + "                                  or       cod_grade_2 = '97' "
                + "                                  or       cod_grade_3 = '97' "
                + "                                  or       cod_grade_4 = '97' "
                + "                                  or       cod_grade_5 = '97' "
                + "                             ) "
                + "       ) ";
        PreparedStatement stmt = getOraclePreparedStatement(sql);
        stmt.setString(1, ped.getCodEmpresa());
        stmt.setString(2, ped.getNumPedido());
        ResultSet rs = stmt.executeQuery();
        if (rs.next()) {
            especial = true;
        }
        rs.close();
        stmt.close();
        return especial;
    }

    /**
     * O método retorna os itens do pedido.
     *
     * @author Vinicius Serpa
     * @since 18/03/2009
     * @version 2
     * @return Retorna um List de Itens
     */
    public List<Item> getItens(Pedido ped) throws SQLException, ClassNotFoundException, IOException {
        List<Item> itens = new ArrayList<Item>();
        String sql
                = " SELECT   QTD_PECAS_SOLIC, "
                + "          QTD_PECAS_CANCEL, "
                + "          NUM_SEQUENCIA, "
                + "          COD_ITEM, "
                + "          COD_GRADE_1, "
                + "          COD_GRADE_2, "
                + "          COD_GRADE_3, "
                + "          COD_GRADE_4, "
                + "          COD_GRADE_5, "
                + "          DEN_ITEM_REDUZ "
                + " FROM     ( "
                + " SELECT   PI.QTD_PECAS_SOLIC, "
                + "          PI.QTD_PECAS_CANCEL, "
                + "          PI.NUM_SEQUENCIA, "
                + "          trim(PI.COD_ITEM) COD_ITEM, "
                + "          NVL(PIG.COD_GRADE_1, ' ') COD_GRADE_1, "
                + "          NVL(PIG.COD_GRADE_2, ' ') COD_GRADE_2, "
                + "          NVL(PIG.COD_GRADE_3, ' ') COD_GRADE_3, "
                + "          NVL(PIG.COD_GRADE_4, ' ') COD_GRADE_4, "
                + "          NVL(PIG.COD_GRADE_5, ' ') COD_GRADE_5, "
                + "          I.DEN_ITEM_REDUZ "
                + " FROM     LOGIX.PED_ITENS PI, "
                + "          LOGIX.PED_ITENS_GRADE PIG, "
                + "          LOGIX.ITEM I "
                + " WHERE    PI.COD_EMPRESA = I.COD_EMPRESA "
                + " AND      PI.COD_ITEM = I.COD_ITEM "
                + " AND      PI.COD_EMPRESA = PIG.COD_EMPRESA(+) "
                + " AND      PI.NUM_PEDIDO = PIG.NUM_PEDIDO(+) "
                + " AND      PI.COD_ITEM = PIG.COD_ITEM(+) "
                + " AND      PI.NUM_SEQUENCIA = PIG.NUM_SEQUENCIA(+) "
                + " AND      PI.NUM_PEDIDO = ? "
                + " and      pi.cod_empresa = ? "
                + " UNION ALL "
                + " SELECT   PI.QTD_PECAS_SOLIC, "
                + "          PI.QTD_PECAS_CANCEL, "
                + "          PI.NUM_SEQUENCIA, "
                + "          trim(PI.COD_ITEM) COD_ITEM, "
                + "          NVL(PIG.COD_GRADE_1, ' ') COD_GRADE_1, "
                + "          NVL(PIG.COD_GRADE_2, ' ') COD_GRADE_2, "
                + "          NVL(PIG.COD_GRADE_3, ' ') COD_GRADE_3, "
                + "          NVL(PIG.COD_GRADE_4, ' ') COD_GRADE_4, "
                + "          NVL(PIG.COD_GRADE_5, ' ') COD_GRADE_5, "
                + "          I.DEN_ITEM_REDUZ "
                + " FROM     LOGIX.PED_ITENS_HIST PI, "
                + "          LOGIX.PED_ITENS_GRADE PIG, "
                + "          LOGIX.ITEM I "
                + " WHERE    PI.COD_EMPRESA = I.COD_EMPRESA "
                + " AND      PI.COD_ITEM = I.COD_ITEM "
                + " AND      PI.COD_EMPRESA = PIG.COD_EMPRESA(+) "
                + " AND      PI.NUM_PEDIDO = PIG.NUM_PEDIDO(+) "
                + " AND      PI.COD_ITEM = PIG.COD_ITEM(+) "
                + " AND      PI.NUM_SEQUENCIA = PIG.NUM_SEQUENCIA(+) "
                + " AND      PI.NUM_PEDIDO = ? "
                + " and      pi.cod_empresa = ? "
                + " ) "
                + " ORDER    BY NUM_SEQUENCIA ";
        PreparedStatement stmt = getOraclePreparedStatement(sql);
        stmt.setString(1, ped.getNumPedido());
        stmt.setString(2, ped.getCodEmpresa());
        stmt.setString(3, ped.getNumPedido());
        stmt.setString(4, ped.getCodEmpresa());
        ResultSet rs = stmt.executeQuery();
        while (rs.next()) {
            Item i = new Item();
            i.setQtdPecasSolic(rs.getInt("QTD_PECAS_SOLIC"));
            i.setQtdPecasCancel(rs.getInt("QTD_PECAS_CANCEL"));
            i.setNumSequencia(rs.getInt("NUM_SEQUENCIA"));
            i.setCodItem(rs.getString("COD_ITEM").trim());
            if (rs.getString("COD_GRADE_1").length() > 1) {
                i.setCodGrade1(rs.getString("COD_GRADE_1").trim());
            } else {
                i.setCodGrade1("");
            }
            if (rs.getString("COD_GRADE_2").length() > 1) {
                i.setCodGrade2(rs.getString("COD_GRADE_2").trim());
            } else {
                i.setCodGrade2("");
            }
            if (rs.getString("COD_GRADE_3").length() > 1) {
                i.setCodGrade3(rs.getString("COD_GRADE_3").trim());
            } else {
                i.setCodGrade3("");
            }
            if (rs.getString("COD_GRADE_4").length() > 1) {
                i.setCodGrade4(rs.getString("COD_GRADE_4").trim());
            } else {
                i.setCodGrade4("");
            }
            if (rs.getString("COD_GRADE_5").length() > 1) {
                i.setCodGrade5(rs.getString("COD_GRADE_5").trim());
            } else {
                i.setCodGrade5("");
            }
            i.setDenItemReduz(rs.getString("DEN_ITEM_REDUZ").trim());
            itens.add(i);
        }
        rs.close();
        stmt.close();
        return itens;
    }

    /**
     * O método retorna a listagem de todos os Pedidos.
     *
     * @author Vinicius Serpa
     * @since 23/10/2008
     * @version 1
     * @return Retorna um List de Pedidos
     */
    public List<Pedido> getLista(String codEmpresa) throws SQLException, ClassNotFoundException, IOException {
        List<Pedido> pedidos = new ArrayList<Pedido>();
        String sql
                = " SELECT   cod_empresa, "
                + "          num_pedido, "
                + "          cod_cliente, "
                + "          pct_comissao, "
                + "          num_pedido_repres, "
                + "          dat_emis_repres, "
                + "          cod_nat_oper, "
                + "          cod_transpor, "
                + "          cod_consig, "
                + "          ies_finalidade, "
                + "          ies_frete, "
                + "          ies_preco, "
                + "          cod_cnd_pgto, "
                + "          pct_desc_financ, "
                + "          ies_embal_padrao, "
                + "          ies_tip_entrega, "
                + "          ies_aceite, "
                + "          ies_sit_pedido, "
                + "          dat_pedido, "
                + "          num_pedido_cli, "
                + "          pct_desc_adic, "
                + "          num_list_preco, "
                + "          cod_repres, "
                + "          cod_repres_adic, "
                + "          dat_alt_sit, "
                + "          dat_cancel, "
                + "          cod_tip_venda, "
                + "          cod_motivo_can, "
                + "          dat_ult_fatur, "
                + "          cod_moeda, "
                + "          ies_comissao, "
                + "          pct_frete, "
                + "          cod_tip_carteira, "
                + "          num_versao_lista, "
                + "          cod_local_estoq "
                + " FROM     logix.pedidos "
                + " where    cod_empresa = ? "
                + " UNION ALL "
                + " SELECT   cod_empresa, "
                + "          num_pedido, "
                + "          cod_cliente, "
                + "          pct_comissao, "
                + "          num_pedido_repres, "
                + "          dat_emis_repres, "
                + "          cod_nat_oper, "
                + "          cod_transpor, "
                + "          cod_consig, "
                + "          ies_finalidade, "
                + "          ies_frete, "
                + "          ies_preco, "
                + "          cod_cnd_pgto, "
                + "          pct_desc_financ, "
                + "          ies_embal_padrao, "
                + "          ies_tip_entrega, "
                + "          ies_aceite, "
                + "          ies_sit_pedido, "
                + "          dat_pedido, "
                + "          num_pedido_cli, "
                + "          pct_desc_adic, "
                + "          num_list_preco, "
                + "          cod_repres, "
                + "          cod_repres_adic, "
                + "          dat_alt_sit, "
                + "          dat_cancel, "
                + "          cod_tip_venda, "
                + "          cod_motivo_can, "
                + "          dat_ult_fatur, "
                + "          cod_moeda, "
                + "          ies_comissao, "
                + "          pct_frete, "
                + "          cod_tip_carteira, "
                + "          num_versao_lista, "
                + "          cod_local_estoq "
                + " FROM     logix.pedidos_hist "
                + " where    cod_empresa = ? ";
        PreparedStatement ps = getOraclePreparedStatement(sql);
        ps.setString(1, codEmpresa);
        ps.setString(2, codEmpresa);
        ResultSet rs = ps.executeQuery();
        while (rs.next()) {
            Pedido p = new Pedido();
            p.setCodEmpresa(rs.getString("cod_empresa"));
            p.setNumPedido(rs.getString("num_pedido"));
            p.setCliente(new Cliente(rs.getString("cod_cliente")));
            p.setPctComissao(rs.getBigDecimal("pct_comissao"));
            p.setNumPedidoRepres(rs.getString("num_pedido_repres"));
            p.setDatEmisRepres(rs.getString("dat_emis_repres"));
            p.setCodNatOper(rs.getString("cod_nat_oper"));
            p.setCodTranspor(rs.getString("cod_transpor"));
            p.setCodConsig(rs.getString("cod_consig"));
            p.setIesFinalidade(rs.getString("ies_finalidade"));
            p.setIesFrete(rs.getString("ies_frete"));
            p.setIesPreco(rs.getString("ies_preco"));
            p.setCodCndPgto(rs.getString("cod_cnd_pgto"));
            p.setPctDescFinanc(rs.getBigDecimal("pct_desc_financ"));
            p.setIesEmbalPadrao(rs.getString("ies_embal_padrao"));
            p.setIesTipEntrega(rs.getString("ies_tip_entrega"));
            p.setIesAceite(rs.getString("ies_aceite"));
            p.setIesSitPedido(rs.getString("ies_sit_pedido"));
            p.setDatPedido(rs.getString("dat_pedido"));
            p.setNumPedidoCli(rs.getString("num_pedido_cli"));
            p.setPctDescAdic(rs.getBigDecimal("pct_desc_adic"));
            p.setNumListPreco(rs.getInt("num_list_preco"));
            p.setRepresentante(new Representante(rs.getInt("cod_repres")));
            p.setRepresAdicional(new Representante(rs.getInt("cod_repres_adic")));
            p.setDatAltSit(rs.getString("dat_alt_sit"));
            p.setDatCancel(rs.getString("dat_cancel"));
            p.setCodTipVenda(rs.getString("cod_tip_venda"));
            p.setCodMotivoCan(rs.getString("cod_motivo_can"));
            p.setDatUltFatur(rs.getString("dat_ult_fatur"));
            p.setCodMoeda(rs.getString("cod_moeda"));
            p.setIesComissao(rs.getString("ies_comissao"));
            p.setPctFrete(rs.getBigDecimal("pct_frete"));
            p.setCodTipCarteira(rs.getString("cod_tip_carteira"));
            p.setNumVersaoLista(rs.getInt("num_versao_lista"));
            p.setCodLocalEstoq(rs.getString("cod_local_estoq"));
            pedidos.add(p);
        }
        rs.close();
        return pedidos;
    }

    /**
     * O método retorna um Pedido especificado pelo número do pedido passado
     * como parâmetro.
     *
     * @author Vinicius Serpa
     * @since 23/10/2008
     * @version 2
     * @param numPedido Número do Pedido que será criado.
     * @return Retorna um Pedido especifico.
     */
    public Pedido getPedido(String numPedido, String codEmpresa) throws SQLException, ClassNotFoundException, IOException {
        Pedido p = new Pedido();
        String sql
                = " SELECT   cod_empresa, "
                + "          num_pedido, "
                + "          cod_cliente, "
                + "          pct_comissao, "
                + "          num_pedido_repres, "
                + "          dat_emis_repres, "
                + "          cod_nat_oper, "
                + "          cod_transpor, "
                + "          cod_consig, "
                + "          ies_finalidade, "
                + "          ies_frete, "
                + "          ies_preco, "
                + "          cod_cnd_pgto, "
                + "          pct_desc_financ, "
                + "          ies_embal_padrao, "
                + "          ies_tip_entrega, "
                + "          ies_aceite, "
                + "          ies_sit_pedido, "
                + "          dat_pedido, "
                + "          num_pedido_cli, "
                + "          pct_desc_adic, "
                + "          num_list_preco, "
                + "          cod_repres, "
                + "          cod_repres_adic, "
                + "          dat_alt_sit, "
                + "          dat_cancel, "
                + "          cod_tip_venda, "
                + "          cod_motivo_can, "
                + "          dat_ult_fatur, "
                + "          cod_moeda, "
                + "          ies_comissao, "
                + "          pct_frete, "
                + "          cod_tip_carteira, "
                + "          num_versao_lista, "
                + "          cod_local_estoq "
                + " FROM     logix.pedidos "
                + " WHERE    num_pedido = ? "
                + " and      cod_empresa = ? "
                + " UNION "
                + " SELECT   cod_empresa, "
                + "          num_pedido, "
                + "          cod_cliente, "
                + "          pct_comissao, "
                + "          num_pedido_repres, "
                + "          dat_emis_repres, "
                + "          cod_nat_oper, "
                + "          cod_transpor, "
                + "          cod_consig, "
                + "          ies_finalidade, "
                + "          ies_frete, "
                + "          ies_preco, "
                + "          cod_cnd_pgto, "
                + "          pct_desc_financ, "
                + "          ies_embal_padrao, "
                + "          ies_tip_entrega, "
                + "          ies_aceite, "
                + "          ies_sit_pedido, "
                + "          dat_pedido, "
                + "          num_pedido_cli, "
                + "          pct_desc_adic, "
                + "          num_list_preco, "
                + "          cod_repres, "
                + "          cod_repres_adic, "
                + "          dat_alt_sit, "
                + "          dat_cancel, "
                + "          cod_tip_venda, "
                + "          cod_motivo_can, "
                + "          dat_ult_fatur, "
                + "          cod_moeda, "
                + "          ies_comissao, "
                + "          pct_frete, "
                + "          cod_tip_carteira, "
                + "          num_versao_lista, "
                + "          cod_local_estoq "
                + " FROM     logix.pedidos_hist "
                + " WHERE    num_pedido = ? "
                + " and      cod_empresa = ? ";
        PreparedStatement stmt = getOraclePreparedStatement(sql);
        stmt.setString(1, numPedido);
        stmt.setString(2, codEmpresa);
        stmt.setString(3, numPedido);
        stmt.setString(4, codEmpresa);
        ResultSet rs = stmt.executeQuery();
        while (rs.next()) {
            p.setCodEmpresa(rs.getString("cod_empresa"));
            p.setNumPedido(rs.getString("num_pedido"));
            p.setCliente(new Cliente(rs.getString("cod_cliente")));
            p.setPctComissao(rs.getBigDecimal("pct_comissao"));
            p.setNumPedidoRepres(rs.getString("num_pedido_repres"));
            p.setDatEmisRepres(rs.getString("dat_emis_repres"));
            p.setCodNatOper(rs.getString("cod_nat_oper"));
            p.setCodTranspor(rs.getString("cod_transpor"));
            p.setCodConsig(rs.getString("cod_consig"));
            p.setIesFinalidade(rs.getString("ies_finalidade"));
            p.setIesFrete(rs.getString("ies_frete"));
            p.setIesPreco(rs.getString("ies_preco"));
            p.setCodCndPgto(rs.getString("cod_cnd_pgto"));
            p.setPctDescFinanc(rs.getBigDecimal("pct_desc_financ"));
            p.setIesEmbalPadrao(rs.getString("ies_embal_padrao"));
            p.setIesTipEntrega(rs.getString("ies_tip_entrega"));
            p.setIesAceite(rs.getString("ies_aceite"));
            p.setIesSitPedido(rs.getString("ies_sit_pedido"));
            p.setDatPedido(rs.getString("dat_pedido"));
            p.setNumPedidoCli(rs.getString("num_pedido_cli"));
            p.setPctDescAdic(rs.getBigDecimal("pct_desc_adic"));
            p.setNumListPreco(rs.getInt("num_list_preco"));
            p.setRepresentante(new Representante(rs.getInt("cod_repres")));
            p.setRepresAdicional(new Representante(rs.getInt("cod_repres_adic")));
            p.setDatAltSit(rs.getString("dat_alt_sit"));
            p.setDatCancel(rs.getString("dat_cancel"));
            p.setCodTipVenda(rs.getString("cod_tip_venda"));
            p.setCodMotivoCan(rs.getString("cod_motivo_can"));
            p.setDatUltFatur(rs.getString("dat_ult_fatur"));
            p.setCodMoeda(rs.getString("cod_moeda"));
            p.setIesComissao(rs.getString("ies_comissao"));
            p.setPctFrete(rs.getBigDecimal("pct_frete"));
            p.setCodTipCarteira(rs.getString("cod_tip_carteira"));
            p.setNumVersaoLista(rs.getInt("num_versao_lista"));
            p.setCodLocalEstoq(rs.getString("cod_local_estoq"));
        }
        rs.close();
        stmt.close();
        return p;

    }

    /**
     * O método retorna o valor de um Pedido especificado pelo número do pedido
     * passado como parâmetro. O valor leva em consideração o Desconto e o IPI
     *
     * @author Vinicius Serpa
     * @since 23/10/2008
     * @version 2
     * @param ped Pedido que será verificado.
     * @return Retorna o valor de um Pedido especifico.
     */
    public BigDecimal getValor(Pedido ped) throws SQLException, ClassNotFoundException, IOException {
        BigDecimal valor = new BigDecimal(0);
        String sql
                = " SELECT   num_pedido, "
                + "          Sum(total_c_ipi - desconto) valor "
                + " FROM     ( "
                + "             SELECT   cr.num_pedido,  "
                + "                      gr.pre_unit + (gr.pre_unit * Decode(fp.ies_incid_ipi, 1, i.pct_ipi, 0) / 100) - (gr.pre_unit * gr.pct_desc_adic / 100) vr_unitario_c_ipi, "
                + "                      gr.qtd_pecas_solic - gr.qtd_pecas_cancel - gr.qtd_pecas_reserv qtd, "
                + "                      (gr.pre_unit + (gr.pre_unit * Decode(fp.ies_incid_ipi, 1, i.pct_ipi, 0) / 100) - (gr.pre_unit * gr.pct_desc_adic / 100)) * (gr.qtd_pecas_solic - gr.qtd_pecas_cancel - gr.qtd_pecas_reserv) total_c_ipi, "
                + "                      (gr.pre_unit + (gr.pre_unit * Decode(fp.ies_incid_ipi, 1, i.pct_ipi, 0) / 100) - (gr.pre_unit * gr.pct_desc_adic / 100)) * (gr.qtd_pecas_solic - gr.qtd_pecas_cancel - gr.qtd_pecas_reserv) * gr.pct_desc_adic desconto "
                + "             FROM     logix.alb_vs_ped_cli_relat cr, "
                + "                      logix.alb_vs_ped_grade_relat gr, "
                + "                      logix.fiscal_par fp, "
                + "                      logix.item i   "
                + "             WHERE    cr.cod_empresa = gr.cod_empresa "
                + "             AND      cr.num_pedido = gr.num_pedido "
                + "             AND      cr.cod_empresa = i.cod_empresa "
                + "             AND      gr.cod_item = i.cod_item "
                + "             AND      cr.cod_empresa = fp.cod_empresa "
                + "             AND      cr.cod_nat_oper = fp.cod_nat_oper "
                + "             AND      cr.cod_uni_feder = fp.cod_uni_feder   "
                + "             AND      cr.num_pedido = ?  "
                + "             and      cr.cod_empresa = ? "
                + "          ) "
                + " group    by num_pedido "
                + " UNION "
                + " SELECT   num_pedido, "
                + "          Sum(total_c_ipi - desconto) valor "
                + " FROM     ( "
                + "             SELECT   cr.num_pedido,  "
                + "                      gr.pre_unit + (gr.pre_unit * Decode(fp.ies_incid_ipi, 1, i.pct_ipi, 0) / 100) - (gr.pre_unit * gr.pct_desc_adic / 100) vr_unitario_c_ipi, "
                + "                      gr.qtd_pecas_solic - gr.qtd_pecas_cancel - gr.qtd_pecas_reserv qtd, "
                + "                      (gr.pre_unit + (gr.pre_unit * Decode(fp.ies_incid_ipi, 1, i.pct_ipi, 0) / 100) - (gr.pre_unit * gr.pct_desc_adic / 100)) * (gr.qtd_pecas_solic - gr.qtd_pecas_cancel - gr.qtd_pecas_reserv) total_c_ipi, "
                + "                      (gr.pre_unit + (gr.pre_unit * Decode(fp.ies_incid_ipi, 1, i.pct_ipi, 0) / 100) - (gr.pre_unit * gr.pct_desc_adic / 100)) * (gr.qtd_pecas_solic - gr.qtd_pecas_cancel - gr.qtd_pecas_reserv) * gr.pct_desc_adic desconto "
                + "             FROM     logix.alb_vs_ped_cli_relat_hist cr, "
                + "                      logix.alb_vs_ped_grade_relat_hist gr, "
                + "                      logix.fiscal_par fp, "
                + "                      logix.item i   "
                + "             WHERE    cr.cod_empresa = gr.cod_empresa "
                + "             AND      cr.num_pedido = gr.num_pedido "
                + "             AND      cr.cod_empresa = i.cod_empresa "
                + "             AND      gr.cod_item = i.cod_item "
                + "             AND      cr.cod_empresa = fp.cod_empresa "
                + "             AND      cr.cod_nat_oper = fp.cod_nat_oper "
                + "             AND      cr.cod_uni_feder = fp.cod_uni_feder   "
                + "             AND      cr.num_pedido = ?  "
                + "             and      cr.cod_empresa = ? "
                + "          ) "
                + " group    by num_pedido";
        PreparedStatement stmt = getOraclePreparedStatement(sql);
        stmt.setString(1, ped.getNumPedido());
        stmt.setString(2, ped.getCodEmpresa());
        stmt.setString(3, ped.getNumPedido());
        stmt.setString(4, ped.getCodEmpresa());
        ResultSet rs = stmt.executeQuery();
        if (rs.next()) {
            valor = rs.getBigDecimal("valor");
        }
        rs.close();
        stmt.close();
        return valor;
    }

    /**
     * O método retorna o valor do Saldo de um Pedido especificado pelo número
     * do pedido passado como parâmetro. O saldo é obtido através da subtração
     * dos itens atendidos. O valor leva em consideração o Desconto e o IPI
     *
     * @author Tiago Sutilo
     * @since 14/01/2008
     * @version 2
     * @param ped Pedido que será verificado.
     * @return Retorna o valor de um Pedido especifico.
     */
    public BigDecimal getValorSaldo(Pedido ped) throws SQLException, ClassNotFoundException, IOException {
        BigDecimal valor = new BigDecimal(0);
        String sql
                = " SELECT   num_pedido, "
                + "          Sum(total_c_ipi - desconto) valor "
                + " FROM     ( "
                + "             SELECT   cr.num_pedido,  "
                + "                      gr.pre_unit + (gr.pre_unit * Decode(fp.ies_incid_ipi, 1, i.pct_ipi, 0) / 100) - (gr.pre_unit * gr.pct_desc_adic / 100) vr_unitario_c_ipi, "
                + "                      gr.qtd_pecas_solic - gr.qtd_pecas_cancel - gr.qtd_pecas_reserv qtd, "
                + "                      (gr.pre_unit + (gr.pre_unit * Decode(fp.ies_incid_ipi, 1, i.pct_ipi, 0) / 100) - (gr.pre_unit * gr.pct_desc_adic / 100)) * (gr.qtd_pecas_solic - gr.qtd_pecas_cancel - gr.qtd_pecas_reserv - gr.qtd_pecas_atend) total_c_ipi, "
                + "                      (gr.pre_unit + (gr.pre_unit * Decode(fp.ies_incid_ipi, 1, i.pct_ipi, 0) / 100) - (gr.pre_unit * gr.pct_desc_adic / 100)) * (gr.qtd_pecas_solic - gr.qtd_pecas_cancel - gr.qtd_pecas_reserv - gr.qtd_pecas_atend) * gr.pct_desc_adic desconto "
                + "             FROM     logix.alb_vs_ped_cli_relat cr, "
                + "                      logix.alb_vs_ped_grade_relat gr, "
                + "                      logix.fiscal_par fp, "
                + "                      logix.item i   "
                + "             WHERE    cr.cod_empresa = gr.cod_empresa "
                + "             AND      cr.num_pedido = gr.num_pedido "
                + "             AND      cr.cod_empresa = i.cod_empresa "
                + "             AND      gr.cod_item = i.cod_item "
                + "             AND      cr.cod_empresa = fp.cod_empresa "
                + "             AND      cr.cod_nat_oper = fp.cod_nat_oper "
                + "             AND      cr.cod_uni_feder = fp.cod_uni_feder   "
                + "             AND      cr.num_pedido = ?  "
                + "             and      cr.cod_empresa = ? "
                + "          ) "
                + " group    by num_pedido "
                + " UNION "
                + " SELECT   num_pedido, "
                + "          Sum(total_c_ipi - desconto) valor "
                + " FROM     ( "
                + "             SELECT   cr.num_pedido,  "
                + "                      gr.pre_unit + (gr.pre_unit * Decode(fp.ies_incid_ipi, 1, i.pct_ipi, 0) / 100) - (gr.pre_unit * gr.pct_desc_adic / 100) vr_unitario_c_ipi, "
                + "                      gr.qtd_pecas_solic - gr.qtd_pecas_cancel - gr.qtd_pecas_reserv qtd, "
                + "                      (gr.pre_unit + (gr.pre_unit * Decode(fp.ies_incid_ipi, 1, i.pct_ipi, 0) / 100) - (gr.pre_unit * gr.pct_desc_adic / 100)) * (gr.qtd_pecas_solic - gr.qtd_pecas_cancel - gr.qtd_pecas_reserv - gr.qtd_pecas_atend) total_c_ipi, "
                + "                      (gr.pre_unit + (gr.pre_unit * Decode(fp.ies_incid_ipi, 1, i.pct_ipi, 0) / 100) - (gr.pre_unit * gr.pct_desc_adic / 100)) * (gr.qtd_pecas_solic - gr.qtd_pecas_cancel - gr.qtd_pecas_reserv - gr.qtd_pecas_atend) * gr.pct_desc_adic desconto "
                + "             FROM     logix.alb_vs_ped_cli_relat_hist cr, "
                + "                      logix.alb_vs_ped_grade_relat_hist gr, "
                + "                      logix.fiscal_par fp, "
                + "                      logix.item i   "
                + "             WHERE    cr.cod_empresa = gr.cod_empresa "
                + "             AND      cr.num_pedido = gr.num_pedido "
                + "             AND      cr.cod_empresa = i.cod_empresa "
                + "             AND      gr.cod_item = i.cod_item "
                + "             AND      cr.cod_empresa = fp.cod_empresa "
                + "             AND      cr.cod_nat_oper = fp.cod_nat_oper "
                + "             AND      cr.cod_uni_feder = fp.cod_uni_feder   "
                + "             AND      cr.num_pedido = ?  "
                + "             and      cr.cod_empresa = ? "
                + "          ) "
                + " group    by num_pedido";
        PreparedStatement stmt = getOraclePreparedStatement(sql);
        stmt.setString(1, ped.getNumPedido());
        stmt.setString(2, ped.getCodEmpresa());
        stmt.setString(3, ped.getNumPedido());
        stmt.setString(4, ped.getCodEmpresa());
        ResultSet rs = stmt.executeQuery();
        if (rs.next()) {
            valor = rs.getBigDecimal("valor");
        }
        rs.close();
        stmt.close();
        return valor;
    }

    /**
     * Soma o valor de todos os pedidos em carteira. Pedido em carteira tem
     * natureza de operação diferente de 39 (garantia) e 1001 O valor leva em
     * consideração o Desconto e o IPI Os itens 500010.00 e 500020.00 não são
     * móveis ou estofados, portanto, não são considerados. A natureza de
     * operação 222 do pedido indica brinde e também não poderá aparecer.
     *
     * @author Vinicius Serpa
     * @since 23/10/2008
     * @version 4
     * @param tipo "T" = todos, "B" = boqueados ou "N" = normais
     * @return Retorna a soma do valor de todos os Pedidos
     */
    public BigDecimal getValorCarteira(String tipo, String codEmpresa) throws SQLException, ClassNotFoundException, IOException {
        BigDecimal valor = new BigDecimal(0);
        String sql = "";
        if (tipo.equals("T")) {
            sql
                    = " SELECT   Sum(valor) valor "
                    + " FROM     ( "
                    + " "
                    + "             SELECT   num_pedido, "
                    + "                      Sum(total_c_ipi - desconto) valor "
                    + "             FROM     ( "
                    + "                         SELECT   cr.num_pedido, "
                    + "                                  gr.pre_unit + (gr.pre_unit * Decode(fp.ies_incid_ipi, 1, i.pct_ipi, 0) / 100) - (gr.pre_unit * gr.pct_desc_adic / 100) vr_unitario_c_ipi, "
                    + "                                  gr.qtd_pecas_solic - gr.qtd_pecas_cancel - gr.qtd_pecas_reserv qtd, "
                    + "                                  (gr.pre_unit + (gr.pre_unit * Decode(fp.ies_incid_ipi, 1, i.pct_ipi, 0) / 100) - (gr.pre_unit * gr.pct_desc_adic / 100)) * (gr.qtd_pecas_solic - gr.qtd_pecas_cancel - gr.qtd_pecas_reserv) total_c_ipi, "
                    + "                                  (gr.pre_unit + (gr.pre_unit * Decode(fp.ies_incid_ipi, 1, i.pct_ipi, 0) / 100) - (gr.pre_unit * gr.pct_desc_adic / 100)) * (gr.qtd_pecas_solic - gr.qtd_pecas_cancel - gr.qtd_pecas_reserv) * gr.pct_desc_adic desconto "
                    + "                         FROM     logix.alb_vs_ped_cli_relat cr, "
                    + "                                  logix.alb_vs_ped_grade_relat gr, "
                    + "                                  logix.fiscal_par fp, "
                    + "                                  logix.item i "
                    + "                         WHERE    cr.cod_empresa = gr.cod_empresa "
                    + "                         AND      cr.num_pedido = gr.num_pedido "
                    + "                         AND      cr.cod_empresa = i.cod_empresa "
                    + "                         AND      gr.cod_item = i.cod_item "
                    + "                         AND      cr.cod_empresa = fp.cod_empresa "
                    + "                         AND      cr.cod_nat_oper = fp.cod_nat_oper "
                    + "                         AND      cr.cod_uni_feder = fp.cod_uni_feder "
                    + "                         AND      gr.qtd_pecas_solic - gr.qtd_pecas_cancel > gr.qtd_pecas_atend "
                    + "                         AND      NOT cr.cod_nat_oper IN (39, 222, 1001) "
                    + "                         AND      NOT i.cod_item IN ('500010.00', '500020.00') "
                    + "                         and      cr.cod_empresa = ? "
                    + "                      ) "
                    + "             group    by num_pedido "
                    + " "
                    + "             UNION ALL "
                    + " "
                    + "             SELECT   num_pedido, "
                    + "                      Sum(total_c_ipi - desconto) valor "
                    + "             FROM     ( "
                    + "                         SELECT   cr.num_pedido, "
                    + "                                  gr.pre_unit + (gr.pre_unit * Decode(fp.ies_incid_ipi, 1, i.pct_ipi, 0) / 100) - (gr.pre_unit * gr.pct_desc_adic / 100) vr_unitario_c_ipi, "
                    + "                                  gr.qtd_pecas_solic - gr.qtd_pecas_cancel - gr.qtd_pecas_reserv qtd, "
                    + "                                  (gr.pre_unit + (gr.pre_unit * Decode(fp.ies_incid_ipi, 1, i.pct_ipi, 0) / 100) - (gr.pre_unit * gr.pct_desc_adic / 100)) * (gr.qtd_pecas_solic - gr.qtd_pecas_cancel - gr.qtd_pecas_reserv) total_c_ipi, "
                    + "                                  (gr.pre_unit + (gr.pre_unit * Decode(fp.ies_incid_ipi, 1, i.pct_ipi, 0) / 100) - (gr.pre_unit * gr.pct_desc_adic / 100)) * (gr.qtd_pecas_solic - gr.qtd_pecas_cancel - gr.qtd_pecas_reserv) * gr.pct_desc_adic desconto "
                    + "                         FROM     logix.alb_vs_ped_cli_relat_hist cr, "
                    + "                                  logix.alb_vs_ped_grade_relat_hist gr, "
                    + "                                  logix.fiscal_par fp, "
                    + "                                  logix.item i "
                    + "                         WHERE    cr.cod_empresa = gr.cod_empresa "
                    + "                         AND      cr.num_pedido = gr.num_pedido "
                    + "                         AND      cr.cod_empresa = i.cod_empresa "
                    + "                         AND      gr.cod_item = i.cod_item "
                    + "                         AND      cr.cod_empresa = fp.cod_empresa "
                    + "                         AND      cr.cod_nat_oper = fp.cod_nat_oper "
                    + "                         AND      cr.cod_uni_feder = fp.cod_uni_feder "
                    + "                         AND      gr.qtd_pecas_solic - gr.qtd_pecas_cancel > gr.qtd_pecas_atend "
                    + "                         AND      NOT cr.cod_nat_oper IN (39, 222, 1001) "
                    + "                         AND      NOT i.cod_item IN ('500010.00', '500020.00') "
                    + "                         and      cr.cod_empresa = ? "
                    + "                      ) "
                    + "             group    by num_pedido "
                    + " "
                    + "          ) ";
        } else if (tipo.equals("B")) {
            sql
                    = " SELECT   Sum(valor) valor "
                    + " FROM     ( "
                    + "  "
                    + "             SELECT   num_pedido, "
                    + "                      Sum(total_c_ipi - desconto) valor "
                    + "             FROM     ( "
                    + "                         SELECT   cr.num_pedido, "
                    + "                                  gr.pre_unit + (gr.pre_unit * Decode(fp.ies_incid_ipi, 1, i.pct_ipi, 0) / 100) - (gr.pre_unit * gr.pct_desc_adic / 100) vr_unitario_c_ipi, "
                    + "                                  gr.qtd_pecas_solic - gr.qtd_pecas_cancel - gr.qtd_pecas_reserv qtd, "
                    + "                                  (gr.pre_unit + (gr.pre_unit * Decode(fp.ies_incid_ipi, 1, i.pct_ipi, 0) / 100) - (gr.pre_unit * gr.pct_desc_adic / 100)) * (gr.qtd_pecas_solic - gr.qtd_pecas_cancel - gr.qtd_pecas_reserv) total_c_ipi, "
                    + "                                  (gr.pre_unit + (gr.pre_unit * Decode(fp.ies_incid_ipi, 1, i.pct_ipi, 0) / 100) - (gr.pre_unit * gr.pct_desc_adic / 100)) * (gr.qtd_pecas_solic - gr.qtd_pecas_cancel - gr.qtd_pecas_reserv) * gr.pct_desc_adic desconto "
                    + "                         FROM     logix.alb_vs_ped_cli_relat cr, "
                    + "                                  logix.alb_vs_ped_grade_relat gr, "
                    + "                                  logix.fiscal_par fp, "
                    + "                                  logix.item i, "
                    + "                                  logix.alb_pedido_bloq pb "
                    + "                         WHERE    cr.cod_empresa = gr.cod_empresa "
                    + "                         AND      cr.num_pedido = gr.num_pedido "
                    + "                         AND      cr.cod_empresa = i.cod_empresa "
                    + "                         AND      gr.cod_item = i.cod_item "
                    + "                         AND      cr.cod_empresa = fp.cod_empresa "
                    + "                         AND      cr.cod_nat_oper = fp.cod_nat_oper "
                    + "                         AND      cr.cod_uni_feder = fp.cod_uni_feder "
                    + "                         AND      gr.qtd_pecas_solic - gr.qtd_pecas_cancel > gr.qtd_pecas_atend "
                    + "                         AND      NOT cr.cod_nat_oper IN (39, 222, 1001) "
                    + "                         AND      NOT i.cod_item IN ('500010.00', '500020.00') "
                    + "                         AND      cr.cod_empresa = pb.cod_empresa "
                    + "                         AND      cr.num_pedido = pb.num_pedido "
                    + "                         AND      pb.dat_unlock is null "
                    + "                         and      cr.cod_empresa = ?"
                    + "                      ) "
                    + "             group    by num_pedido "
                    + "  "
                    + "             UNION ALL "
                    + "  "
                    + "             SELECT   num_pedido, "
                    + "                      Sum(total_c_ipi - desconto) valor "
                    + "             FROM     ( "
                    + "                         SELECT   cr.num_pedido, "
                    + "                                  gr.pre_unit + (gr.pre_unit * Decode(fp.ies_incid_ipi, 1, i.pct_ipi, 0) / 100) - (gr.pre_unit * gr.pct_desc_adic / 100) vr_unitario_c_ipi, "
                    + "                                  gr.qtd_pecas_solic - gr.qtd_pecas_cancel - gr.qtd_pecas_reserv qtd, "
                    + "                                  (gr.pre_unit + (gr.pre_unit * Decode(fp.ies_incid_ipi, 1, i.pct_ipi, 0) / 100) - (gr.pre_unit * gr.pct_desc_adic / 100)) * (gr.qtd_pecas_solic - gr.qtd_pecas_cancel - gr.qtd_pecas_reserv) total_c_ipi, "
                    + "                                  (gr.pre_unit + (gr.pre_unit * Decode(fp.ies_incid_ipi, 1, i.pct_ipi, 0) / 100) - (gr.pre_unit * gr.pct_desc_adic / 100)) * (gr.qtd_pecas_solic - gr.qtd_pecas_cancel - gr.qtd_pecas_reserv) * gr.pct_desc_adic desconto "
                    + "                         FROM     logix.alb_vs_ped_cli_relat_hist cr, "
                    + "                                  logix.alb_vs_ped_grade_relat_hist gr, "
                    + "                                  logix.fiscal_par fp, "
                    + "                                  logix.item i, "
                    + "                                  logix.alb_pedido_bloq pb "
                    + "                         WHERE    cr.cod_empresa = gr.cod_empresa "
                    + "                         AND      cr.num_pedido = gr.num_pedido "
                    + "                         AND      cr.cod_empresa = i.cod_empresa "
                    + "                         AND      gr.cod_item = i.cod_item "
                    + "                         AND      cr.cod_empresa = fp.cod_empresa "
                    + "                         AND      cr.cod_nat_oper = fp.cod_nat_oper "
                    + "                         AND      cr.cod_uni_feder = fp.cod_uni_feder "
                    + "                         AND      gr.qtd_pecas_solic - gr.qtd_pecas_cancel > gr.qtd_pecas_atend "
                    + "                         AND      NOT cr.cod_nat_oper IN (39, 222, 1001) "
                    + "                         AND      NOT i.cod_item IN ('500010.00', '500020.00') "
                    + "                         AND      cr.cod_empresa = pb.cod_empresa "
                    + "                         AND      cr.num_pedido = pb.num_pedido "
                    + "                         AND      pb.dat_unlock is null "
                    + "                         and      cr.cod_empresa = ?"
                    + "                      ) "
                    + "             group    by num_pedido "
                    + " "
                    + "          ) ";
        } else if (tipo.equals("N")) {
            sql
                    = " SELECT   Sum(valor) valor "
                    + " FROM     ( "
                    + "  "
                    + "             SELECT   num_pedido, "
                    + "                      Sum(total_c_ipi - desconto) valor "
                    + "             FROM     ( "
                    + "                         SELECT   cr.num_pedido, "
                    + "                                  gr.pre_unit + (gr.pre_unit * Decode(fp.ies_incid_ipi, 1, i.pct_ipi, 0) / 100) - (gr.pre_unit * gr.pct_desc_adic / 100) vr_unitario_c_ipi, "
                    + "                                  gr.qtd_pecas_solic - gr.qtd_pecas_cancel - gr.qtd_pecas_reserv qtd, "
                    + "                                  (gr.pre_unit + (gr.pre_unit * Decode(fp.ies_incid_ipi, 1, i.pct_ipi, 0) / 100) - (gr.pre_unit * gr.pct_desc_adic / 100)) * (gr.qtd_pecas_solic - gr.qtd_pecas_cancel - gr.qtd_pecas_reserv) total_c_ipi, "
                    + "                                  (gr.pre_unit + (gr.pre_unit * Decode(fp.ies_incid_ipi, 1, i.pct_ipi, 0) / 100) - (gr.pre_unit * gr.pct_desc_adic / 100)) * (gr.qtd_pecas_solic - gr.qtd_pecas_cancel - gr.qtd_pecas_reserv) * gr.pct_desc_adic desconto "
                    + "                         FROM     logix.alb_vs_ped_cli_relat cr, "
                    + "                                  logix.alb_vs_ped_grade_relat gr, "
                    + "                                  logix.fiscal_par fp, "
                    + "                                  logix.item i "
                    + "                         WHERE    cr.cod_empresa = gr.cod_empresa "
                    + "                         AND      cr.num_pedido = gr.num_pedido "
                    + "                         AND      cr.cod_empresa = i.cod_empresa "
                    + "                         AND      gr.cod_item = i.cod_item "
                    + "                         AND      cr.cod_empresa = fp.cod_empresa "
                    + "                         AND      cr.cod_nat_oper = fp.cod_nat_oper "
                    + "                         AND      cr.cod_uni_feder = fp.cod_uni_feder "
                    + "                         AND      gr.qtd_pecas_solic - gr.qtd_pecas_cancel > gr.qtd_pecas_atend "
                    + "                         AND      NOT cr.cod_nat_oper IN (39, 222, 1001) "
                    + "                         AND      NOT i.cod_item IN ('500010.00', '500020.00') "
                    + "                         and      cr.cod_empresa = ?"
                    + "                         AND      cr.num_pedido NOT IN ( "
                    + "                                                          SELECT   pb.num_pedido "
                    + "                                                          FROM     logix.alb_pedido_bloq pb "
                    + "                                                          WHERE    pb.dat_unlock IS NULL "
                    + "                                                       ) "
                    + "                      ) "
                    + "             group    by num_pedido "
                    + "  "
                    + "             UNION ALL "
                    + "  "
                    + "             SELECT   num_pedido, "
                    + "                      Sum(total_c_ipi - desconto) valor "
                    + "             FROM     ( "
                    + "                         SELECT   cr.num_pedido, "
                    + "                                  gr.pre_unit + (gr.pre_unit * Decode(fp.ies_incid_ipi, 1, i.pct_ipi, 0) / 100) - (gr.pre_unit * gr.pct_desc_adic / 100) vr_unitario_c_ipi, "
                    + "                                  gr.qtd_pecas_solic - gr.qtd_pecas_cancel - gr.qtd_pecas_reserv qtd, "
                    + "                                  (gr.pre_unit + (gr.pre_unit * Decode(fp.ies_incid_ipi, 1, i.pct_ipi, 0) / 100) - (gr.pre_unit * gr.pct_desc_adic / 100)) * (gr.qtd_pecas_solic - gr.qtd_pecas_cancel - gr.qtd_pecas_reserv) total_c_ipi, "
                    + "                                  (gr.pre_unit + (gr.pre_unit * Decode(fp.ies_incid_ipi, 1, i.pct_ipi, 0) / 100) - (gr.pre_unit * gr.pct_desc_adic / 100)) * (gr.qtd_pecas_solic - gr.qtd_pecas_cancel - gr.qtd_pecas_reserv) * gr.pct_desc_adic desconto "
                    + "                         FROM     logix.alb_vs_ped_cli_relat_hist cr, "
                    + "                                  logix.alb_vs_ped_grade_relat_hist gr, "
                    + "                                  logix.fiscal_par fp, "
                    + "                                  logix.item i "
                    + "                         WHERE    cr.cod_empresa = gr.cod_empresa "
                    + "                         AND      cr.num_pedido = gr.num_pedido "
                    + "                         AND      cr.cod_empresa = i.cod_empresa "
                    + "                         AND      gr.cod_item = i.cod_item "
                    + "                         AND      cr.cod_empresa = fp.cod_empresa "
                    + "                         AND      cr.cod_nat_oper = fp.cod_nat_oper "
                    + "                         AND      cr.cod_uni_feder = fp.cod_uni_feder "
                    + "                         AND      gr.qtd_pecas_solic - gr.qtd_pecas_cancel > gr.qtd_pecas_atend "
                    + "                         AND      NOT cr.cod_nat_oper IN (39, 222, 1001) "
                    + "                         AND      NOT i.cod_item IN ('500010.00', '500020.00') "
                    + "                         and      cr.cod_empresa = ?"
                    + "                         AND      cr.num_pedido NOT IN ( "
                    + "                                                          SELECT   pb.num_pedido "
                    + "                                                          FROM     logix.alb_pedido_bloq pb "
                    + "                                                          WHERE    pb.dat_unlock IS NULL "
                    + "                                                       ) "
                    + "                      ) "
                    + "             group    by num_pedido "
                    + " "
                    + "          ) ";

        }
        PreparedStatement stmt = getOraclePreparedStatement(sql);
        stmt.setString(1, codEmpresa);
        stmt.setString(2, codEmpresa);
        ResultSet rs = stmt.executeQuery();
        if (rs.next()) {
            valor = rs.getBigDecimal("valor");
        }
        rs.close();
        return valor;
    }

    /**
     * Soma o valor de todos os pedidos em carteira por período. Pedido em
     * carteira tem natureza de operação diferente de 39 (garantia) e 1001 O
     * valor leva em consideração o Desconto e o IPI Os itens 500010.00 e
     * 500020.00 não são móveis ou estofados, portanto, não são considerados. A
     * natureza de operação 222 do pedido indica brinde e também não poderá
     * aparecer.
     *
     * @author Vinicius Serpa
     * @since 23/10/2008
     * @version 4
     * @param tipo "T" = todos, "B" = boqueados ou "N" = normais
     * @param datInicial Data inicial da consulta
     * @param datFinal Data final da consulta
     * @return Retorna a soma do valor de todos os Pedidos
     */
    public BigDecimal getValorCarteira(String tipo, Data datInicial, Data datFinal, String codEmpresa) throws SQLException, ClassNotFoundException, IOException {
        BigDecimal valor = new BigDecimal(0);
        String sql = "";
        if (tipo.equals("T")) {
            sql
                    = " SELECT   Sum(valor) valor "
                    + " FROM     ( "
                    + "  "
                    + "             SELECT   num_pedido, "
                    + "                      Sum(total_c_ipi - desconto) valor "
                    + "             FROM     ( "
                    + "                         SELECT   cr.num_pedido, "
                    + "                                  gr.pre_unit + (gr.pre_unit * Decode(fp.ies_incid_ipi, 1, i.pct_ipi, 0) / 100) - (gr.pre_unit * gr.pct_desc_adic / 100) vr_unitario_c_ipi, "
                    + "                                  gr.qtd_pecas_solic - gr.qtd_pecas_cancel - gr.qtd_pecas_reserv qtd, "
                    + "                                  (gr.pre_unit + (gr.pre_unit * Decode(fp.ies_incid_ipi, 1, i.pct_ipi, 0) / 100) - (gr.pre_unit * gr.pct_desc_adic / 100)) * (gr.qtd_pecas_solic - gr.qtd_pecas_cancel - gr.qtd_pecas_reserv) total_c_ipi, "
                    + "                                  (gr.pre_unit + (gr.pre_unit * Decode(fp.ies_incid_ipi, 1, i.pct_ipi, 0) / 100) - (gr.pre_unit * gr.pct_desc_adic / 100)) * (gr.qtd_pecas_solic - gr.qtd_pecas_cancel - gr.qtd_pecas_reserv) * gr.pct_desc_adic desconto "
                    + "                         FROM     logix.alb_vs_ped_cli_relat cr, "
                    + "                                  logix.alb_vs_ped_grade_relat gr, "
                    + "                                  logix.fiscal_par fp, "
                    + "                                  logix.item i "
                    + "                         WHERE    cr.cod_empresa = gr.cod_empresa "
                    + "                         AND      cr.num_pedido = gr.num_pedido "
                    + "                         AND      cr.cod_empresa = i.cod_empresa "
                    + "                         AND      gr.cod_item = i.cod_item "
                    + "                         AND      cr.cod_empresa = fp.cod_empresa "
                    + "                         AND      cr.cod_nat_oper = fp.cod_nat_oper "
                    + "                         AND      cr.cod_uni_feder = fp.cod_uni_feder "
                    + "                         AND      gr.qtd_pecas_solic - gr.qtd_pecas_cancel > gr.qtd_pecas_atend "
                    + "                         AND      NOT cr.cod_nat_oper IN (39, 222, 1001) "
                    + "                         AND      NOT i.cod_item IN ('500010.00', '500020.00') "
                    + "                         AND      gr.prz_entrega between ? and ? "
                    + "                         and      cr.cod_empresa = ? "
                    + "                      ) "
                    + "             group    by num_pedido "
                    + "  "
                    + "             UNION ALL "
                    + "  "
                    + "             SELECT   num_pedido, "
                    + "                      Sum(total_c_ipi - desconto) valor "
                    + "             FROM     ( "
                    + "                         SELECT   cr.num_pedido, "
                    + "                                  gr.pre_unit + (gr.pre_unit * Decode(fp.ies_incid_ipi, 1, i.pct_ipi, 0) / 100) - (gr.pre_unit * gr.pct_desc_adic / 100) vr_unitario_c_ipi, "
                    + "                                  gr.qtd_pecas_solic - gr.qtd_pecas_cancel - gr.qtd_pecas_reserv qtd, "
                    + "                                  (gr.pre_unit + (gr.pre_unit * Decode(fp.ies_incid_ipi, 1, i.pct_ipi, 0) / 100) - (gr.pre_unit * gr.pct_desc_adic / 100)) * (gr.qtd_pecas_solic - gr.qtd_pecas_cancel - gr.qtd_pecas_reserv) total_c_ipi, "
                    + "                                  (gr.pre_unit + (gr.pre_unit * Decode(fp.ies_incid_ipi, 1, i.pct_ipi, 0) / 100) - (gr.pre_unit * gr.pct_desc_adic / 100)) * (gr.qtd_pecas_solic - gr.qtd_pecas_cancel - gr.qtd_pecas_reserv) * gr.pct_desc_adic desconto "
                    + "                         FROM     logix.alb_vs_ped_cli_relat_hist cr, "
                    + "                                  logix.alb_vs_ped_grade_relat_hist gr, "
                    + "                                  logix.fiscal_par fp, "
                    + "                                  logix.item i "
                    + "                         WHERE    cr.cod_empresa = gr.cod_empresa "
                    + "                         AND      cr.num_pedido = gr.num_pedido "
                    + "                         AND      cr.cod_empresa = i.cod_empresa "
                    + "                         AND      gr.cod_item = i.cod_item "
                    + "                         AND      cr.cod_empresa = fp.cod_empresa "
                    + "                         AND      cr.cod_nat_oper = fp.cod_nat_oper "
                    + "                         AND      cr.cod_uni_feder = fp.cod_uni_feder "
                    + "                         AND      gr.qtd_pecas_solic - gr.qtd_pecas_cancel > gr.qtd_pecas_atend "
                    + "                         AND      NOT cr.cod_nat_oper IN (39, 222, 1001) "
                    + "                         AND      NOT i.cod_item IN ('500010.00', '500020.00') "
                    + "                         AND      gr.prz_entrega between ? and ? "
                    + "                         and      cr.cod_empresa = ? "
                    + "                      ) "
                    + "             group    by num_pedido "
                    + " "
                    + "          ) ";
        } else if (tipo.equals("B")) {
            sql
                    = " SELECT   Sum(valor) valor "
                    + " FROM     ( "
                    + "  "
                    + "             SELECT   num_pedido, "
                    + "                      Sum(total_c_ipi - desconto) valor "
                    + "             FROM     ( "
                    + "                         SELECT   cr.num_pedido, "
                    + "                                  gr.pre_unit + (gr.pre_unit * Decode(fp.ies_incid_ipi, 1, i.pct_ipi, 0) / 100) - (gr.pre_unit * gr.pct_desc_adic / 100) vr_unitario_c_ipi, "
                    + "                                  gr.qtd_pecas_solic - gr.qtd_pecas_cancel - gr.qtd_pecas_reserv qtd, "
                    + "                                  (gr.pre_unit + (gr.pre_unit * Decode(fp.ies_incid_ipi, 1, i.pct_ipi, 0) / 100) - (gr.pre_unit * gr.pct_desc_adic / 100)) * (gr.qtd_pecas_solic - gr.qtd_pecas_cancel - gr.qtd_pecas_reserv) total_c_ipi, "
                    + "                                  (gr.pre_unit + (gr.pre_unit * Decode(fp.ies_incid_ipi, 1, i.pct_ipi, 0) / 100) - (gr.pre_unit * gr.pct_desc_adic / 100)) * (gr.qtd_pecas_solic - gr.qtd_pecas_cancel - gr.qtd_pecas_reserv) * gr.pct_desc_adic desconto "
                    + "                         FROM     logix.alb_vs_ped_cli_relat cr, "
                    + "                                  logix.alb_vs_ped_grade_relat gr, "
                    + "                                  logix.fiscal_par fp, "
                    + "                                  logix.item i, "
                    + "                                  logix.alb_pedido_bloq pb "
                    + "                         WHERE    cr.cod_empresa = gr.cod_empresa "
                    + "                         AND      cr.num_pedido = gr.num_pedido "
                    + "                         AND      cr.cod_empresa = i.cod_empresa "
                    + "                         AND      gr.cod_item = i.cod_item "
                    + "                         AND      cr.cod_empresa = fp.cod_empresa "
                    + "                         AND      cr.cod_nat_oper = fp.cod_nat_oper "
                    + "                         AND      cr.cod_uni_feder = fp.cod_uni_feder "
                    + "                         AND      gr.qtd_pecas_solic - gr.qtd_pecas_cancel > gr.qtd_pecas_atend "
                    + "                         AND      NOT cr.cod_nat_oper IN (39, 222, 1001) "
                    + "                         AND      NOT i.cod_item IN ('500010.00', '500020.00') "
                    + "                         AND      cr.cod_empresa = pb.cod_empresa "
                    + "                         AND      cr.num_pedido = pb.num_pedido "
                    + "                         AND      pb.dat_unlock is NULL "
                    + "                         AND      gr.prz_entrega between ? and ? "
                    + "                         and      cr.cod_empresa = ? "
                    + "                      ) "
                    + "             group    by num_pedido "
                    + "  "
                    + "             UNION ALL "
                    + "  "
                    + "             SELECT   num_pedido, "
                    + "                      Sum(total_c_ipi - desconto) valor "
                    + "             FROM     ( "
                    + "                         SELECT   cr.num_pedido, "
                    + "                                  gr.pre_unit + (gr.pre_unit * Decode(fp.ies_incid_ipi, 1, i.pct_ipi, 0) / 100) - (gr.pre_unit * gr.pct_desc_adic / 100) vr_unitario_c_ipi, "
                    + "                                  gr.qtd_pecas_solic - gr.qtd_pecas_cancel - gr.qtd_pecas_reserv qtd, "
                    + "                                  (gr.pre_unit + (gr.pre_unit * Decode(fp.ies_incid_ipi, 1, i.pct_ipi, 0) / 100) - (gr.pre_unit * gr.pct_desc_adic / 100)) * (gr.qtd_pecas_solic - gr.qtd_pecas_cancel - gr.qtd_pecas_reserv) total_c_ipi, "
                    + "                                  (gr.pre_unit + (gr.pre_unit * Decode(fp.ies_incid_ipi, 1, i.pct_ipi, 0) / 100) - (gr.pre_unit * gr.pct_desc_adic / 100)) * (gr.qtd_pecas_solic - gr.qtd_pecas_cancel - gr.qtd_pecas_reserv) * gr.pct_desc_adic desconto "
                    + "                         FROM     logix.alb_vs_ped_cli_relat_hist cr, "
                    + "                                  logix.alb_vs_ped_grade_relat_hist gr, "
                    + "                                  logix.fiscal_par fp, "
                    + "                                  logix.item i, "
                    + "                                  logix.alb_pedido_bloq pb "
                    + "                         WHERE    cr.cod_empresa = gr.cod_empresa "
                    + "                         AND      cr.num_pedido = gr.num_pedido "
                    + "                         AND      cr.cod_empresa = i.cod_empresa "
                    + "                         AND      gr.cod_item = i.cod_item "
                    + "                         AND      cr.cod_empresa = fp.cod_empresa "
                    + "                         AND      cr.cod_nat_oper = fp.cod_nat_oper "
                    + "                         AND      cr.cod_uni_feder = fp.cod_uni_feder "
                    + "                         AND      gr.qtd_pecas_solic - gr.qtd_pecas_cancel > gr.qtd_pecas_atend "
                    + "                         AND      NOT cr.cod_nat_oper IN (39, 222, 1001) "
                    + "                         AND      NOT i.cod_item IN ('500010.00', '500020.00') "
                    + "                         AND      cr.cod_empresa = pb.cod_empresa "
                    + "                         AND      cr.num_pedido = pb.num_pedido "
                    + "                         AND      pb.dat_unlock is NULL "
                    + "                         AND      gr.prz_entrega between ? and ? "
                    + "                         and      cr.cod_empresa = ? "
                    + "                      ) "
                    + "             group    by num_pedido "
                    + " "
                    + "          ) ";
        } else if (tipo.equals("N")) {
            sql
                    = " SELECT   Sum(valor) valor "
                    + " FROM     ( "
                    + "  "
                    + "             SELECT   num_pedido, "
                    + "                      Sum(total_c_ipi - desconto) valor "
                    + "             FROM     ( "
                    + "                         SELECT   cr.num_pedido, "
                    + "                                  gr.pre_unit + (gr.pre_unit * Decode(fp.ies_incid_ipi, 1, i.pct_ipi, 0) / 100) - (gr.pre_unit * gr.pct_desc_adic / 100) vr_unitario_c_ipi, "
                    + "                                  gr.qtd_pecas_solic - gr.qtd_pecas_cancel - gr.qtd_pecas_reserv qtd, "
                    + "                                  (gr.pre_unit + (gr.pre_unit * Decode(fp.ies_incid_ipi, 1, i.pct_ipi, 0) / 100) - (gr.pre_unit * gr.pct_desc_adic / 100)) * (gr.qtd_pecas_solic - gr.qtd_pecas_cancel - gr.qtd_pecas_reserv) total_c_ipi, "
                    + "                                  (gr.pre_unit + (gr.pre_unit * Decode(fp.ies_incid_ipi, 1, i.pct_ipi, 0) / 100) - (gr.pre_unit * gr.pct_desc_adic / 100)) * (gr.qtd_pecas_solic - gr.qtd_pecas_cancel - gr.qtd_pecas_reserv) * gr.pct_desc_adic desconto "
                    + "                         FROM     logix.alb_vs_ped_cli_relat cr, "
                    + "                                  logix.alb_vs_ped_grade_relat gr, "
                    + "                                  logix.fiscal_par fp, "
                    + "                                  logix.item i "
                    + "                         WHERE    cr.cod_empresa = gr.cod_empresa "
                    + "                         AND      cr.num_pedido = gr.num_pedido "
                    + "                         AND      cr.cod_empresa = i.cod_empresa "
                    + "                         AND      gr.cod_item = i.cod_item "
                    + "                         AND      cr.cod_empresa = fp.cod_empresa "
                    + "                         AND      cr.cod_nat_oper = fp.cod_nat_oper "
                    + "                         AND      cr.cod_uni_feder = fp.cod_uni_feder "
                    + "                         AND      gr.qtd_pecas_solic - gr.qtd_pecas_cancel > gr.qtd_pecas_atend "
                    + "                         AND      NOT cr.cod_nat_oper IN (39, 222, 1001) "
                    + "                         AND      NOT i.cod_item IN ('500010.00', '500020.00') "
                    + "                         AND      gr.prz_entrega between ? and ? "
                    + "                         and      cr.cod_empresa = ? "
                    + "                         AND      cr.num_pedido NOT IN ( "
                    + "                                                          SELECT   pb.num_pedido "
                    + "                                                          FROM     logix.alb_pedido_bloq pb "
                    + "                                                          WHERE    pb.dat_unlock IS NULL "
                    + "                                                       ) "
                    + "                      ) "
                    + "             group    by num_pedido "
                    + "  "
                    + "             UNION ALL "
                    + "  "
                    + "             SELECT   num_pedido, "
                    + "                      Sum(total_c_ipi - desconto) valor "
                    + "             FROM     ( "
                    + "                         SELECT   cr.num_pedido, "
                    + "                                  gr.pre_unit + (gr.pre_unit * Decode(fp.ies_incid_ipi, 1, i.pct_ipi, 0) / 100) - (gr.pre_unit * gr.pct_desc_adic / 100) vr_unitario_c_ipi, "
                    + "                                  gr.qtd_pecas_solic - gr.qtd_pecas_cancel - gr.qtd_pecas_reserv qtd, "
                    + "                                  (gr.pre_unit + (gr.pre_unit * Decode(fp.ies_incid_ipi, 1, i.pct_ipi, 0) / 100) - (gr.pre_unit * gr.pct_desc_adic / 100)) * (gr.qtd_pecas_solic - gr.qtd_pecas_cancel - gr.qtd_pecas_reserv) total_c_ipi, "
                    + "                                  (gr.pre_unit + (gr.pre_unit * Decode(fp.ies_incid_ipi, 1, i.pct_ipi, 0) / 100) - (gr.pre_unit * gr.pct_desc_adic / 100)) * (gr.qtd_pecas_solic - gr.qtd_pecas_cancel - gr.qtd_pecas_reserv) * gr.pct_desc_adic desconto "
                    + "                         FROM     logix.alb_vs_ped_cli_relat_hist cr, "
                    + "                                  logix.alb_vs_ped_grade_relat_hist gr, "
                    + "                                  logix.fiscal_par fp, "
                    + "                                  logix.item i "
                    + "                         WHERE    cr.cod_empresa = gr.cod_empresa "
                    + "                         AND      cr.num_pedido = gr.num_pedido "
                    + "                         AND      cr.cod_empresa = i.cod_empresa "
                    + "                         AND      gr.cod_item = i.cod_item "
                    + "                         AND      cr.cod_empresa = fp.cod_empresa "
                    + "                         AND      cr.cod_nat_oper = fp.cod_nat_oper "
                    + "                         AND      cr.cod_uni_feder = fp.cod_uni_feder "
                    + "                         AND      gr.qtd_pecas_solic - gr.qtd_pecas_cancel > gr.qtd_pecas_atend "
                    + "                         AND      NOT cr.cod_nat_oper IN (39, 222, 1001) "
                    + "                         AND      NOT i.cod_item IN ('500010.00', '500020.00') "
                    + "                         AND      gr.prz_entrega between ? and ? "
                    + "                         and      cr.cod_empresa = ? "
                    + "                         AND      cr.num_pedido NOT IN ( "
                    + "                                                          SELECT   pb.num_pedido "
                    + "                                                          FROM     logix.alb_pedido_bloq pb "
                    + "                                                          WHERE    pb.dat_unlock IS NULL "
                    + "                                                       ) "
                    + "                      ) "
                    + "             group    by num_pedido "
                    + " "
                    + "          ) ";
        }
        int mesInicial = datInicial.getMes() + 1;
        int mesFinal = datFinal.getMes() + 1;
        int anoInicial = Integer.parseInt(datInicial.getAno());
        int anoFinal = Integer.parseInt(datFinal.getAno());
        if (mesInicial > 12) {
            mesInicial = mesInicial - 12;
            anoInicial = anoInicial + 1;
        }
        if (mesFinal > 12) {
            mesFinal = mesFinal - 12;
            anoFinal = anoFinal + 1;
        }
        PreparedStatement stmt = getOraclePreparedStatement(sql);
        stmt.setString(1, datInicial.getDia() + "/" + mesInicial + "/" + anoInicial);
        stmt.setString(2, datFinal.getDia() + "/" + mesFinal + "/" + anoFinal);
        stmt.setString(3, codEmpresa);
        stmt.setString(4, datInicial.getDia() + "/" + mesInicial + "/" + anoInicial);
        stmt.setString(5, datFinal.getDia() + "/" + mesFinal + "/" + anoFinal);
        stmt.setString(6, codEmpresa);
        ResultSet rs = stmt.executeQuery();
        if (rs.next()) {
            valor = rs.getBigDecimal("valor");
        }
        rs.close();
        stmt.close();
        return valor;
    }

    /**
     * Soma o valor de todos os pedidos em carteira por mês. Pedido em carteira
     * tem natureza de operação diferente de 39 (garantia) e 1001 O valor leva
     * em consideração o Desconto e o IPI Os itens 500010.00 e 500020.00 não são
     * móveis ou estofados, portanto, não são considerados. A natureza de
     * operação 222 do pedido indica brinde e também não poderá aparecer.
     *
     * @author Vinicius Serpa
     * @since 23/10/2008
     * @version 4
     * @param tipo "T" = todos, "B" = boqueados ou "N" = normais
     * @param mes Mês de consulta
     * @return Retorna a soma do valor de todos os Pedidos
     */
    public BigDecimal getValorCarteira(String tipo, int mes, String codEmpresa) throws SQLException, ClassNotFoundException, IOException {
        BigDecimal valor = new BigDecimal(0);
        Data datAtual = new Data();
        String sql = "";
        if (tipo.equals("T")) {
            sql
                    = " SELECT   Sum(valor) valor "
                    + " FROM     ( "
                    + "  "
                    + "             SELECT   num_pedido, "
                    + "                      Sum(total_c_ipi - desconto) valor "
                    + "             FROM     ( "
                    + "                         SELECT   cr.num_pedido, "
                    + "                                  gr.pre_unit + (gr.pre_unit * Decode(fp.ies_incid_ipi, 1, i.pct_ipi, 0) / 100) - (gr.pre_unit * gr.pct_desc_adic / 100) vr_unitario_c_ipi, "
                    + "                                  gr.qtd_pecas_solic - gr.qtd_pecas_cancel - gr.qtd_pecas_reserv qtd, "
                    + "                                  (gr.pre_unit + (gr.pre_unit * Decode(fp.ies_incid_ipi, 1, i.pct_ipi, 0) / 100) - (gr.pre_unit * gr.pct_desc_adic / 100)) * (gr.qtd_pecas_solic - gr.qtd_pecas_cancel - gr.qtd_pecas_reserv) total_c_ipi, "
                    + "                                  (gr.pre_unit + (gr.pre_unit * Decode(fp.ies_incid_ipi, 1, i.pct_ipi, 0) / 100) - (gr.pre_unit * gr.pct_desc_adic / 100)) * (gr.qtd_pecas_solic - gr.qtd_pecas_cancel - gr.qtd_pecas_reserv) * gr.pct_desc_adic desconto "
                    + "                         FROM     logix.alb_vs_ped_cli_relat cr, "
                    + "                                  logix.alb_vs_ped_grade_relat gr, "
                    + "                                  logix.fiscal_par fp, "
                    + "                                  logix.item i "
                    + "                         WHERE    cr.cod_empresa = gr.cod_empresa "
                    + "                         AND      cr.num_pedido = gr.num_pedido "
                    + "                         AND      cr.cod_empresa = i.cod_empresa "
                    + "                         AND      gr.cod_item = i.cod_item "
                    + "                         AND      cr.cod_empresa = fp.cod_empresa "
                    + "                         AND      cr.cod_nat_oper = fp.cod_nat_oper "
                    + "                         AND      cr.cod_uni_feder = fp.cod_uni_feder "
                    + "                         AND      gr.qtd_pecas_solic - gr.qtd_pecas_cancel > gr.qtd_pecas_atend "
                    + "                         AND      NOT cr.cod_nat_oper IN (39, 222, 1001) "
                    + "                         AND      NOT i.cod_item IN ('500010.00', '500020.00') "
                    + "                         AND      gr.prz_entrega  between ? and last_day(?) "
                    + "                         and      cr.cod_empresa = ? "
                    + "                      ) "
                    + "             group    by num_pedido "
                    + "  "
                    + "             UNION ALL "
                    + "  "
                    + "             SELECT   num_pedido, "
                    + "                      Sum(total_c_ipi - desconto) valor "
                    + "             FROM     ( "
                    + "                         SELECT   cr.num_pedido, "
                    + "                                  gr.pre_unit + (gr.pre_unit * Decode(fp.ies_incid_ipi, 1, i.pct_ipi, 0) / 100) - (gr.pre_unit * gr.pct_desc_adic / 100) vr_unitario_c_ipi, "
                    + "                                  gr.qtd_pecas_solic - gr.qtd_pecas_cancel - gr.qtd_pecas_reserv qtd, "
                    + "                                  (gr.pre_unit + (gr.pre_unit * Decode(fp.ies_incid_ipi, 1, i.pct_ipi, 0) / 100) - (gr.pre_unit * gr.pct_desc_adic / 100)) * (gr.qtd_pecas_solic - gr.qtd_pecas_cancel - gr.qtd_pecas_reserv) total_c_ipi, "
                    + "                                  (gr.pre_unit + (gr.pre_unit * Decode(fp.ies_incid_ipi, 1, i.pct_ipi, 0) / 100) - (gr.pre_unit * gr.pct_desc_adic / 100)) * (gr.qtd_pecas_solic - gr.qtd_pecas_cancel - gr.qtd_pecas_reserv) * gr.pct_desc_adic desconto "
                    + "                         FROM     logix.alb_vs_ped_cli_relat_hist cr, "
                    + "                                  logix.alb_vs_ped_grade_relat_hist gr, "
                    + "                                  logix.fiscal_par fp, "
                    + "                                  logix.item i "
                    + "                         WHERE    cr.cod_empresa = gr.cod_empresa "
                    + "                         AND      cr.num_pedido = gr.num_pedido "
                    + "                         AND      cr.cod_empresa = i.cod_empresa "
                    + "                         AND      gr.cod_item = i.cod_item "
                    + "                         AND      cr.cod_empresa = fp.cod_empresa "
                    + "                         AND      cr.cod_nat_oper = fp.cod_nat_oper "
                    + "                         AND      cr.cod_uni_feder = fp.cod_uni_feder "
                    + "                         AND      gr.qtd_pecas_solic - gr.qtd_pecas_cancel > gr.qtd_pecas_atend "
                    + "                         AND      NOT cr.cod_nat_oper IN (39, 222, 1001) "
                    + "                         AND      NOT i.cod_item IN ('500010.00', '500020.00') "
                    + "                         AND      gr.prz_entrega  between ? and last_day(?) "
                    + "                         and      cr.cod_empresa = ? "
                    + "                      ) "
                    + "             group    by num_pedido "
                    + " "
                    + "          ) ";
        } else if (tipo.equals("B")) {
            sql
                    = " SELECT   Sum(valor) valor "
                    + " FROM     ( "
                    + "  "
                    + "             SELECT   num_pedido, "
                    + "                      Sum(total_c_ipi - desconto) valor "
                    + "             FROM     ( "
                    + "                         SELECT   cr.num_pedido, "
                    + "                                  gr.pre_unit + (gr.pre_unit * Decode(fp.ies_incid_ipi, 1, i.pct_ipi, 0) / 100) - (gr.pre_unit * gr.pct_desc_adic / 100) vr_unitario_c_ipi, "
                    + "                                  gr.qtd_pecas_solic - gr.qtd_pecas_cancel - gr.qtd_pecas_reserv qtd, "
                    + "                                  (gr.pre_unit + (gr.pre_unit * Decode(fp.ies_incid_ipi, 1, i.pct_ipi, 0) / 100) - (gr.pre_unit * gr.pct_desc_adic / 100)) * (gr.qtd_pecas_solic - gr.qtd_pecas_cancel - gr.qtd_pecas_reserv) total_c_ipi, "
                    + "                                  (gr.pre_unit + (gr.pre_unit * Decode(fp.ies_incid_ipi, 1, i.pct_ipi, 0) / 100) - (gr.pre_unit * gr.pct_desc_adic / 100)) * (gr.qtd_pecas_solic - gr.qtd_pecas_cancel - gr.qtd_pecas_reserv) * gr.pct_desc_adic desconto "
                    + "                         FROM     logix.alb_vs_ped_cli_relat cr, "
                    + "                                  logix.alb_vs_ped_grade_relat gr, "
                    + "                                  logix.fiscal_par fp, "
                    + "                                  logix.item i, "
                    + "                                  logix.alb_pedido_bloq pb "
                    + "                         WHERE    cr.cod_empresa = gr.cod_empresa "
                    + "                         AND      cr.num_pedido = gr.num_pedido "
                    + "                         AND      cr.cod_empresa = i.cod_empresa "
                    + "                         AND      gr.cod_item = i.cod_item "
                    + "                         AND      cr.cod_empresa = fp.cod_empresa "
                    + "                         AND      cr.cod_nat_oper = fp.cod_nat_oper "
                    + "                         AND      cr.cod_uni_feder = fp.cod_uni_feder "
                    + "                         AND      gr.qtd_pecas_solic - gr.qtd_pecas_cancel > gr.qtd_pecas_atend "
                    + "                         AND      NOT cr.cod_nat_oper IN (39, 222, 1001) "
                    + "                         AND      NOT i.cod_item IN ('500010.00', '500020.00') "
                    + "                         AND      cr.cod_empresa = pb.cod_empresa "
                    + "                         AND      cr.num_pedido = pb.num_pedido "
                    + "                         AND      pb.dat_unlock is NULL "
                    + "                         AND      gr.prz_entrega  between ? and last_day(?) "
                    + "                         and      cr.cod_empresa = ? "
                    + "                      ) "
                    + "             group    by num_pedido "
                    + "  "
                    + "             UNION ALL "
                    + "  "
                    + "             SELECT   num_pedido, "
                    + "                      Sum(total_c_ipi - desconto) valor "
                    + "             FROM     ( "
                    + "                         SELECT   cr.num_pedido, "
                    + "                                  gr.pre_unit + (gr.pre_unit * Decode(fp.ies_incid_ipi, 1, i.pct_ipi, 0) / 100) - (gr.pre_unit * gr.pct_desc_adic / 100) vr_unitario_c_ipi, "
                    + "                                  gr.qtd_pecas_solic - gr.qtd_pecas_cancel - gr.qtd_pecas_reserv qtd, "
                    + "                                  (gr.pre_unit + (gr.pre_unit * Decode(fp.ies_incid_ipi, 1, i.pct_ipi, 0) / 100) - (gr.pre_unit * gr.pct_desc_adic / 100)) * (gr.qtd_pecas_solic - gr.qtd_pecas_cancel - gr.qtd_pecas_reserv) total_c_ipi, "
                    + "                                  (gr.pre_unit + (gr.pre_unit * Decode(fp.ies_incid_ipi, 1, i.pct_ipi, 0) / 100) - (gr.pre_unit * gr.pct_desc_adic / 100)) * (gr.qtd_pecas_solic - gr.qtd_pecas_cancel - gr.qtd_pecas_reserv) * gr.pct_desc_adic desconto "
                    + "                         FROM     logix.alb_vs_ped_cli_relat_hist cr, "
                    + "                                  logix.alb_vs_ped_grade_relat_hist gr, "
                    + "                                  logix.fiscal_par fp, "
                    + "                                  logix.item i, "
                    + "                                  logix.alb_pedido_bloq pb "
                    + "                         WHERE    cr.cod_empresa = gr.cod_empresa "
                    + "                         AND      cr.num_pedido = gr.num_pedido "
                    + "                         AND      cr.cod_empresa = i.cod_empresa "
                    + "                         AND      gr.cod_item = i.cod_item "
                    + "                         AND      cr.cod_empresa = fp.cod_empresa "
                    + "                         AND      cr.cod_nat_oper = fp.cod_nat_oper "
                    + "                         AND      cr.cod_uni_feder = fp.cod_uni_feder "
                    + "                         AND      gr.qtd_pecas_solic - gr.qtd_pecas_cancel > gr.qtd_pecas_atend "
                    + "                         AND      NOT cr.cod_nat_oper IN (39, 222, 1001) "
                    + "                         AND      NOT i.cod_item IN ('500010.00', '500020.00') "
                    + "                         AND      cr.cod_empresa = pb.cod_empresa "
                    + "                         AND      cr.num_pedido = pb.num_pedido "
                    + "                         AND      pb.dat_unlock is NULL "
                    + "                         AND      gr.prz_entrega  between ? and last_day(?) "
                    + "                         and      cr.cod_empresa = ? "
                    + "                      ) "
                    + "             group    by num_pedido "
                    + " "
                    + "          ) ";
        } else if (tipo.equals("N")) {
            sql
                    = " SELECT   Sum(valor) valor "
                    + " FROM     ( "
                    + "  "
                    + "             SELECT   num_pedido, "
                    + "                      Sum(total_c_ipi - desconto) valor "
                    + "             FROM     ( "
                    + "                         SELECT   cr.num_pedido, "
                    + "                                  gr.pre_unit + (gr.pre_unit * Decode(fp.ies_incid_ipi, 1, i.pct_ipi, 0) / 100) - (gr.pre_unit * gr.pct_desc_adic / 100) vr_unitario_c_ipi, "
                    + "                                  gr.qtd_pecas_solic - gr.qtd_pecas_cancel - gr.qtd_pecas_reserv qtd, "
                    + "                                  (gr.pre_unit + (gr.pre_unit * Decode(fp.ies_incid_ipi, 1, i.pct_ipi, 0) / 100) - (gr.pre_unit * gr.pct_desc_adic / 100)) * (gr.qtd_pecas_solic - gr.qtd_pecas_cancel - gr.qtd_pecas_reserv) total_c_ipi, "
                    + "                                  (gr.pre_unit + (gr.pre_unit * Decode(fp.ies_incid_ipi, 1, i.pct_ipi, 0) / 100) - (gr.pre_unit * gr.pct_desc_adic / 100)) * (gr.qtd_pecas_solic - gr.qtd_pecas_cancel - gr.qtd_pecas_reserv) * gr.pct_desc_adic desconto "
                    + "                         FROM     logix.alb_vs_ped_cli_relat cr, "
                    + "                                  logix.alb_vs_ped_grade_relat gr, "
                    + "                                  logix.fiscal_par fp, "
                    + "                                  logix.item i "
                    + "                         WHERE    cr.cod_empresa = gr.cod_empresa "
                    + "                         AND      cr.num_pedido = gr.num_pedido "
                    + "                         AND      cr.cod_empresa = i.cod_empresa "
                    + "                         AND      gr.cod_item = i.cod_item "
                    + "                         AND      cr.cod_empresa = fp.cod_empresa "
                    + "                         AND      cr.cod_nat_oper = fp.cod_nat_oper "
                    + "                         AND      cr.cod_uni_feder = fp.cod_uni_feder "
                    + "                         AND      gr.qtd_pecas_solic - gr.qtd_pecas_cancel > gr.qtd_pecas_atend "
                    + "                         AND      NOT cr.cod_nat_oper IN (39, 222, 1001) "
                    + "                         AND      NOT i.cod_item IN ('500010.00', '500020.00') "
                    + "                         AND      gr.prz_entrega  between ? and last_day(?) "
                    + "                         and      cr.cod_empresa = ? "
                    + "                         AND      cr.num_pedido NOT IN ( "
                    + "                                                          SELECT   pb.num_pedido "
                    + "                                                          FROM     logix.alb_pedido_bloq pb "
                    + "                                                          WHERE    pb.dat_unlock IS NULL "
                    + "                                                       ) "
                    + "                      ) "
                    + "             group    by num_pedido "
                    + "  "
                    + "             UNION ALL "
                    + "  "
                    + "             SELECT   num_pedido, "
                    + "                      Sum(total_c_ipi - desconto) valor "
                    + "             FROM     ( "
                    + "                         SELECT   cr.num_pedido, "
                    + "                                  gr.pre_unit + (gr.pre_unit * Decode(fp.ies_incid_ipi, 1, i.pct_ipi, 0) / 100) - (gr.pre_unit * gr.pct_desc_adic / 100) vr_unitario_c_ipi, "
                    + "                                  gr.qtd_pecas_solic - gr.qtd_pecas_cancel - gr.qtd_pecas_reserv qtd, "
                    + "                                  (gr.pre_unit + (gr.pre_unit * Decode(fp.ies_incid_ipi, 1, i.pct_ipi, 0) / 100) - (gr.pre_unit * gr.pct_desc_adic / 100)) * (gr.qtd_pecas_solic - gr.qtd_pecas_cancel - gr.qtd_pecas_reserv) total_c_ipi, "
                    + "                                  (gr.pre_unit + (gr.pre_unit * Decode(fp.ies_incid_ipi, 1, i.pct_ipi, 0) / 100) - (gr.pre_unit * gr.pct_desc_adic / 100)) * (gr.qtd_pecas_solic - gr.qtd_pecas_cancel - gr.qtd_pecas_reserv) * gr.pct_desc_adic desconto "
                    + "                         FROM     logix.alb_vs_ped_cli_relat_hist cr, "
                    + "                                  logix.alb_vs_ped_grade_relat_hist gr, "
                    + "                                  logix.fiscal_par fp, "
                    + "                                  logix.item i "
                    + "                         WHERE    cr.cod_empresa = gr.cod_empresa "
                    + "                         AND      cr.num_pedido = gr.num_pedido "
                    + "                         AND      cr.cod_empresa = i.cod_empresa "
                    + "                         AND      gr.cod_item = i.cod_item "
                    + "                         AND      cr.cod_empresa = fp.cod_empresa "
                    + "                         AND      cr.cod_nat_oper = fp.cod_nat_oper "
                    + "                         AND      cr.cod_uni_feder = fp.cod_uni_feder "
                    + "                         AND      gr.qtd_pecas_solic - gr.qtd_pecas_cancel > gr.qtd_pecas_atend "
                    + "                         AND      NOT cr.cod_nat_oper IN (39, 222, 1001) "
                    + "                         AND      NOT i.cod_item IN ('500010.00', '500020.00') "
                    + "                         AND      gr.prz_entrega  between ? and last_day(?) "
                    + "                         and      cr.cod_empresa = ? "
                    + "                         AND      cr.num_pedido NOT IN ( "
                    + "                                                          SELECT   pb.num_pedido "
                    + "                                                          FROM     logix.alb_pedido_bloq pb "
                    + "                                                          WHERE    pb.dat_unlock IS NULL "
                    + "                                                       ) "
                    + "                      ) "
                    + "             group    by num_pedido "
                    + " "
                    + "          ) ";
        }
        PreparedStatement stmt = getOraclePreparedStatement(sql);
        int ano = Integer.parseInt(datAtual.getAno());
        if (mes > 12) {
            mes = mes - 12;
            ano = ano + 1;
        }
        stmt.setString(1, "01/" + mes + "/" + ano);
        stmt.setString(2, "01/" + mes + "/" + ano);
        stmt.setString(3, codEmpresa);
        stmt.setString(4, "01/" + mes + "/" + ano);
        stmt.setString(5, "01/" + mes + "/" + ano);
        stmt.setString(6, codEmpresa);
        ResultSet rs = stmt.executeQuery();
        if (rs.next()) {
            valor = rs.getBigDecimal("valor");
        }
        rs.close();
        stmt.close();
        return valor;
    }

    /**
     * Soma o valor de todos os itens embalados considerando os pedidos em
     * carteira. Pedido em carteira tem natureza de operação diferente de 39
     * (garantia) e 1001 Os itens 500010.00 e 500020.00 não são móveis ou
     * estofados, portanto, não são considerados. A natureza de operação 222 do
     * pedido indica brinde e também não poderá aparecer.
     *
     * @author Vinicius Serpa
     * @since 23/10/2008
     * @version 4
     * @param tipo "M" ou "E". Tipo do móvel que será retornado o valor
     * @return Retorna a soma do valor de todos os itens embalados de pedidos em
     * carteira
     */
    public BigDecimal getValorEmbalados(String tipo, String codEmpresa) throws SQLException, ClassNotFoundException, IOException {
        BigDecimal valor = new BigDecimal(0);
        String sql = "";
        if (tipo.equals("E")) {
            sql
                    = " SELECT   Sum(valor) valor "
                    + " FROM     ( "
                    + "  "
                    + "             SELECT   num_pedido, "
                    + "                      Sum(total_c_ipi - desconto) valor "
                    + "             FROM     ( "
                    + "                         SELECT   cr.num_pedido, "
                    + "                                  gr.pre_unit + (gr.pre_unit * Decode(fp.ies_incid_ipi, 1, i.pct_ipi, 0) / 100) - (gr.pre_unit * gr.pct_desc_adic / 100) vr_unitario_c_ipi, "
                    + "                                  gr.qtd_pecas_solic - gr.qtd_pecas_cancel - gr.qtd_pecas_reserv qtd, "
                    + "                                  (gr.pre_unit + (gr.pre_unit * Decode(fp.ies_incid_ipi, 1, i.pct_ipi, 0) / 100) - (gr.pre_unit * gr.pct_desc_adic / 100)) * (gr.qtd_pecas_solic - gr.qtd_pecas_cancel - gr.qtd_pecas_reserv) total_c_ipi, "
                    + "                                  (gr.pre_unit + (gr.pre_unit * Decode(fp.ies_incid_ipi, 1, i.pct_ipi, 0) / 100) - (gr.pre_unit * gr.pct_desc_adic / 100)) * (gr.qtd_pecas_solic - gr.qtd_pecas_cancel - gr.qtd_pecas_reserv) * gr.pct_desc_adic desconto "
                    + "                         FROM     logix.alb_vs_ped_cli_relat cr, "
                    + "                                  logix.alb_vs_ped_grade_relat gr, "
                    + "                                  logix.fiscal_par fp, "
                    + "                                  logix.item i "
                    + "                         WHERE    cr.cod_empresa = gr.cod_empresa "
                    + "                         AND      cr.num_pedido = gr.num_pedido "
                    + "                         AND      cr.cod_empresa = i.cod_empresa "
                    + "                         AND      gr.cod_item = i.cod_item "
                    + "                         AND      cr.cod_empresa = fp.cod_empresa "
                    + "                         AND      cr.cod_nat_oper = fp.cod_nat_oper "
                    + "                         AND      cr.cod_uni_feder = fp.cod_uni_feder "
                    + "                         AND      gr.qtd_pecas_solic - gr.qtd_pecas_cancel > gr.qtd_pecas_atend "
                    + "                         AND      NOT cr.cod_nat_oper IN (39, 222, 1001) "
                    + "                         AND      NOT i.cod_item IN ('500010.00', '500020.00') "
                    + "                         and      cr.cod_empresa = ? "
                    + "                         AND      cr.num_pedido IN ( "
                    + "                                                       SELECT   num_pedido "
                    + "                                                       FROM     logix.alb_pedido_montagem "
                    + "                                                       WHERE    ies_tipo = 'E' "
                    + "                                                   ) "
                    + "                      ) "
                    + "             group    by num_pedido "
                    + "  "
                    + "             UNION ALL "
                    + "  "
                    + "             SELECT   num_pedido, "
                    + "                      Sum(total_c_ipi - desconto) valor "
                    + "             FROM     ( "
                    + "                         SELECT   cr.num_pedido, "
                    + "                                  gr.pre_unit + (gr.pre_unit * Decode(fp.ies_incid_ipi, 1, i.pct_ipi, 0) / 100) - (gr.pre_unit * gr.pct_desc_adic / 100) vr_unitario_c_ipi, "
                    + "                                  gr.qtd_pecas_solic - gr.qtd_pecas_cancel - gr.qtd_pecas_reserv qtd, "
                    + "                                  (gr.pre_unit + (gr.pre_unit * Decode(fp.ies_incid_ipi, 1, i.pct_ipi, 0) / 100) - (gr.pre_unit * gr.pct_desc_adic / 100)) * (gr.qtd_pecas_solic - gr.qtd_pecas_cancel - gr.qtd_pecas_reserv) total_c_ipi, "
                    + "                                  (gr.pre_unit + (gr.pre_unit * Decode(fp.ies_incid_ipi, 1, i.pct_ipi, 0) / 100) - (gr.pre_unit * gr.pct_desc_adic / 100)) * (gr.qtd_pecas_solic - gr.qtd_pecas_cancel - gr.qtd_pecas_reserv) * gr.pct_desc_adic desconto "
                    + "                         FROM     logix.alb_vs_ped_cli_relat_hist cr, "
                    + "                                  logix.alb_vs_ped_grade_relat_hist gr, "
                    + "                                  logix.fiscal_par fp, "
                    + "                                  logix.item i "
                    + "                         WHERE    cr.cod_empresa = gr.cod_empresa "
                    + "                         AND      cr.num_pedido = gr.num_pedido "
                    + "                         AND      cr.cod_empresa = i.cod_empresa "
                    + "                         AND      gr.cod_item = i.cod_item "
                    + "                         AND      cr.cod_empresa = fp.cod_empresa "
                    + "                         AND      cr.cod_nat_oper = fp.cod_nat_oper "
                    + "                         AND      cr.cod_uni_feder = fp.cod_uni_feder "
                    + "                         AND      gr.qtd_pecas_solic - gr.qtd_pecas_cancel > gr.qtd_pecas_atend "
                    + "                         AND      NOT cr.cod_nat_oper IN (39, 222, 1001) "
                    + "                         AND      NOT i.cod_item IN ('500010.00', '500020.00') "
                    + "                         and      cr.cod_empresa = ? "
                    + "                         AND      cr.num_pedido IN ( "
                    + "                                                       SELECT   num_pedido "
                    + "                                                       FROM     logix.alb_pedido_montagem "
                    + "                                                       WHERE    ies_tipo = 'E' "
                    + "                                                   ) "
                    + "                      ) "
                    + "             group    by num_pedido "
                    + "          ) ";
        } else if (tipo.equals("M")) {
            sql
                    = " SELECT   Sum(valor) valor "
                    + " FROM     ( "
                    + "  "
                    + "             SELECT   num_pedido, "
                    + "                      Sum(total_c_ipi - desconto) valor "
                    + "             FROM     ( "
                    + "                         SELECT   cr.num_pedido, "
                    + "                                  gr.pre_unit + (gr.pre_unit * Decode(fp.ies_incid_ipi, 1, i.pct_ipi, 0) / 100) - (gr.pre_unit * gr.pct_desc_adic / 100) vr_unitario_c_ipi, "
                    + "                                  gr.qtd_pecas_solic - gr.qtd_pecas_cancel - gr.qtd_pecas_reserv qtd, "
                    + "                                  (gr.pre_unit + (gr.pre_unit * Decode(fp.ies_incid_ipi, 1, i.pct_ipi, 0) / 100) - (gr.pre_unit * gr.pct_desc_adic / 100)) * (gr.qtd_pecas_solic - gr.qtd_pecas_cancel - gr.qtd_pecas_reserv) total_c_ipi, "
                    + "                                  (gr.pre_unit + (gr.pre_unit * Decode(fp.ies_incid_ipi, 1, i.pct_ipi, 0) / 100) - (gr.pre_unit * gr.pct_desc_adic / 100)) * (gr.qtd_pecas_solic - gr.qtd_pecas_cancel - gr.qtd_pecas_reserv) * gr.pct_desc_adic desconto "
                    + "                         FROM     logix.alb_vs_ped_cli_relat cr, "
                    + "                                  logix.alb_vs_ped_grade_relat gr, "
                    + "                                  logix.fiscal_par fp, "
                    + "                                  logix.item i "
                    + "                         WHERE    cr.cod_empresa = gr.cod_empresa "
                    + "                         AND      cr.num_pedido = gr.num_pedido "
                    + "                         AND      cr.cod_empresa = i.cod_empresa "
                    + "                         AND      gr.cod_item = i.cod_item "
                    + "                         AND      cr.cod_empresa = fp.cod_empresa "
                    + "                         AND      cr.cod_nat_oper = fp.cod_nat_oper "
                    + "                         AND      cr.cod_uni_feder = fp.cod_uni_feder "
                    + "                         AND      gr.qtd_pecas_solic - gr.qtd_pecas_cancel > gr.qtd_pecas_atend "
                    + "                         AND      NOT cr.cod_nat_oper IN (39, 222, 1001) "
                    + "                         AND      NOT i.cod_item IN ('500010.00', '500020.00') "
                    + "                         and      cr.cod_empresa = ? "
                    + "                         AND      cr.num_pedido IN ( "
                    + "                                                       SELECT   num_pedido "
                    + "                                                       FROM     logix.alb_pedido_montagem "
                    + "                                                       WHERE    ies_tipo = 'M' "
                    + "                                                   ) "
                    + "                      ) "
                    + "             group    by num_pedido "
                    + "  "
                    + "             UNION ALL "
                    + "  "
                    + "             SELECT   num_pedido, "
                    + "                      Sum(total_c_ipi - desconto) valor "
                    + "             FROM     ( "
                    + "                         SELECT   cr.num_pedido, "
                    + "                                  gr.pre_unit + (gr.pre_unit * Decode(fp.ies_incid_ipi, 1, i.pct_ipi, 0) / 100) - (gr.pre_unit * gr.pct_desc_adic / 100) vr_unitario_c_ipi, "
                    + "                                  gr.qtd_pecas_solic - gr.qtd_pecas_cancel - gr.qtd_pecas_reserv qtd, "
                    + "                                  (gr.pre_unit + (gr.pre_unit * Decode(fp.ies_incid_ipi, 1, i.pct_ipi, 0) / 100) - (gr.pre_unit * gr.pct_desc_adic / 100)) * (gr.qtd_pecas_solic - gr.qtd_pecas_cancel - gr.qtd_pecas_reserv) total_c_ipi, "
                    + "                                  (gr.pre_unit + (gr.pre_unit * Decode(fp.ies_incid_ipi, 1, i.pct_ipi, 0) / 100) - (gr.pre_unit * gr.pct_desc_adic / 100)) * (gr.qtd_pecas_solic - gr.qtd_pecas_cancel - gr.qtd_pecas_reserv) * gr.pct_desc_adic desconto "
                    + "                         FROM     logix.alb_vs_ped_cli_relat_hist cr, "
                    + "                                  logix.alb_vs_ped_grade_relat_hist gr, "
                    + "                                  logix.fiscal_par fp, "
                    + "                                  logix.item i "
                    + "                         WHERE    cr.cod_empresa = gr.cod_empresa "
                    + "                         AND      cr.num_pedido = gr.num_pedido "
                    + "                         AND      cr.cod_empresa = i.cod_empresa "
                    + "                         AND      gr.cod_item = i.cod_item "
                    + "                         AND      cr.cod_empresa = fp.cod_empresa "
                    + "                         AND      cr.cod_nat_oper = fp.cod_nat_oper "
                    + "                         AND      cr.cod_uni_feder = fp.cod_uni_feder "
                    + "                         AND      gr.qtd_pecas_solic - gr.qtd_pecas_cancel > gr.qtd_pecas_atend "
                    + "                         AND      NOT cr.cod_nat_oper IN (39, 222, 1001) "
                    + "                         AND      NOT i.cod_item IN ('500010.00', '500020.00') "
                    + "                         and      cr.cod_empresa = ? "
                    + "                         AND      cr.num_pedido IN ( "
                    + "                                                       SELECT   num_pedido "
                    + "                                                       FROM     logix.alb_pedido_montagem "
                    + "                                                       WHERE    ies_tipo = 'M' "
                    + "                                                   ) "
                    + "                      ) "
                    + "             group    by num_pedido "
                    + "          ) ";
        }
        PreparedStatement stmt = getOraclePreparedStatement(sql);
        stmt.setString(1, codEmpresa);
        stmt.setString(2, codEmpresa);
        ResultSet rs = stmt.executeQuery();
        if (rs.next()) {
            valor = rs.getBigDecimal("valor");
        }
        rs.close();
        return valor;
    }

    /**
     * Soma o valor de todos os itens embalados considerando os pedidos em
     * carteira. Este método considera a adição de uma regra para filtrar os
     * itens embalados. Pedido em carteira tem natureza de operação diferente de
     * 39 (garantia) Os itens 500010.00 e 500020.00 não são móveis ou estofados,
     * portanto, não são considerados. A natureza de operação 222 do pedido
     * indica brinde e também não poderá aparecer.
     *
     * @author Vinicius Serpa
     * @since 24/10/2008
     * @version 3
     * @param tipo "M" ou "E". Tipo do móvel que será retornado o valor
     * @param regra "B" = bloqueados, "N" = normais, "C" = em conferência (ainda
     * não aprovados).
     * @return Retorna a soma do valor de todos os itens embalados de pedidos em
     * carteira
     */
    public BigDecimal getValorEmbaladosRegra(String tipo, String regra, String codEmpresa) throws SQLException, ClassNotFoundException, IOException {
        BigDecimal valor = new BigDecimal(0);
        String sql = "";
        if (tipo.equals("E")) {
            if (regra.equals("B")) {
                sql
                        = " SELECT   Sum(valor) valor "
                        + " FROM     ( "
                        + "  "
                        + "             SELECT   num_pedido, "
                        + "                      Sum(total_c_ipi - desconto) valor "
                        + "             FROM     ( "
                        + "                         SELECT   cr.num_pedido, "
                        + "                                  gr.pre_unit + (gr.pre_unit * Decode(fp.ies_incid_ipi, 1, i.pct_ipi, 0) / 100) - (gr.pre_unit * gr.pct_desc_adic / 100) vr_unitario_c_ipi, "
                        + "                                  gr.qtd_pecas_solic - gr.qtd_pecas_cancel - gr.qtd_pecas_reserv qtd, "
                        + "                                  (gr.pre_unit + (gr.pre_unit * Decode(fp.ies_incid_ipi, 1, i.pct_ipi, 0) / 100) - (gr.pre_unit * gr.pct_desc_adic / 100)) * (gr.qtd_pecas_solic - gr.qtd_pecas_cancel - gr.qtd_pecas_reserv) total_c_ipi, "
                        + "                                  (gr.pre_unit + (gr.pre_unit * Decode(fp.ies_incid_ipi, 1, i.pct_ipi, 0) / 100) - (gr.pre_unit * gr.pct_desc_adic / 100)) * (gr.qtd_pecas_solic - gr.qtd_pecas_cancel - gr.qtd_pecas_reserv) * gr.pct_desc_adic desconto "
                        + "                         FROM     logix.alb_vs_ped_cli_relat cr, "
                        + "                                  logix.alb_vs_ped_grade_relat gr, "
                        + "                                  logix.fiscal_par fp, "
                        + "                                  logix.item i "
                        + "                         WHERE    cr.cod_empresa = gr.cod_empresa "
                        + "                         AND      cr.num_pedido = gr.num_pedido "
                        + "                         AND      cr.cod_empresa = i.cod_empresa "
                        + "                         AND      gr.cod_item = i.cod_item "
                        + "                         AND      cr.cod_empresa = fp.cod_empresa "
                        + "                         AND      cr.cod_nat_oper = fp.cod_nat_oper "
                        + "                         AND      cr.cod_uni_feder = fp.cod_uni_feder "
                        + "                         AND      gr.qtd_pecas_solic - gr.qtd_pecas_cancel > gr.qtd_pecas_atend "
                        + "                         AND      NOT cr.cod_nat_oper IN (39, 222, 1001) "
                        + "                         AND      NOT i.cod_item IN ('500010.00', '500020.00') "
                        + "                         and      cr.cod_empresa = ? "
                        + "                         AND      cr.num_pedido IN ( "
                        + "                                                       SELECT   num_pedido "
                        + "                                                       FROM     logix.alb_pedido_montagem "
                        + "                                                       WHERE    ies_tipo = 'E' "
                        + "                                                   ) "
                        + "                         AND      cr.num_pedido IN  ( "
                        + "                                                       SELECT   num_pedido "
                        + "                                                       FROM     logix.alb_pedido_bloq "
                        + "                                                       WHERE    dat_unlock IS NULL "
                        + "                                                    ) "
                        + "                      ) "
                        + "             group    by num_pedido "
                        + "  "
                        + "             UNION ALL "
                        + "  "
                        + "             SELECT   num_pedido, "
                        + "                      Sum(total_c_ipi - desconto) valor "
                        + "             FROM     ( "
                        + "                         SELECT   cr.num_pedido, "
                        + "                                  gr.pre_unit + (gr.pre_unit * Decode(fp.ies_incid_ipi, 1, i.pct_ipi, 0) / 100) - (gr.pre_unit * gr.pct_desc_adic / 100) vr_unitario_c_ipi, "
                        + "                                  gr.qtd_pecas_solic - gr.qtd_pecas_cancel - gr.qtd_pecas_reserv qtd, "
                        + "                                  (gr.pre_unit + (gr.pre_unit * Decode(fp.ies_incid_ipi, 1, i.pct_ipi, 0) / 100) - (gr.pre_unit * gr.pct_desc_adic / 100)) * (gr.qtd_pecas_solic - gr.qtd_pecas_cancel - gr.qtd_pecas_reserv) total_c_ipi, "
                        + "                                  (gr.pre_unit + (gr.pre_unit * Decode(fp.ies_incid_ipi, 1, i.pct_ipi, 0) / 100) - (gr.pre_unit * gr.pct_desc_adic / 100)) * (gr.qtd_pecas_solic - gr.qtd_pecas_cancel - gr.qtd_pecas_reserv) * gr.pct_desc_adic desconto "
                        + "                         FROM     logix.alb_vs_ped_cli_relat_hist cr, "
                        + "                                  logix.alb_vs_ped_grade_relat_hist gr, "
                        + "                                  logix.fiscal_par fp, "
                        + "                                  logix.item i "
                        + "                         WHERE    cr.cod_empresa = gr.cod_empresa "
                        + "                         AND      cr.num_pedido = gr.num_pedido "
                        + "                         AND      cr.cod_empresa = i.cod_empresa "
                        + "                         AND      gr.cod_item = i.cod_item "
                        + "                         AND      cr.cod_empresa = fp.cod_empresa "
                        + "                         AND      cr.cod_nat_oper = fp.cod_nat_oper "
                        + "                         AND      cr.cod_uni_feder = fp.cod_uni_feder "
                        + "                         AND      gr.qtd_pecas_solic - gr.qtd_pecas_cancel > gr.qtd_pecas_atend "
                        + "                         AND      NOT cr.cod_nat_oper IN (39, 222, 1001) "
                        + "                         AND      NOT i.cod_item IN ('500010.00', '500020.00') "
                        + "                         and      cr.cod_empresa = ? "
                        + "                         AND      cr.num_pedido IN ( "
                        + "                                                       SELECT   num_pedido "
                        + "                                                       FROM     logix.alb_pedido_montagem "
                        + "                                                       WHERE    ies_tipo = 'E' "
                        + "                                                   ) "
                        + "                         AND      cr.num_pedido IN  ( "
                        + "                                                       SELECT   num_pedido "
                        + "                                                       FROM     logix.alb_pedido_bloq "
                        + "                                                       WHERE    dat_unlock IS NULL "
                        + "                                                    ) "
                        + "                      ) "
                        + "             group    by num_pedido "
                        + "          ) ";

            } else if (regra.equals("N")) {
                sql
                        = " SELECT   Sum(valor) valor "
                        + " FROM     ( "
                        + "  "
                        + "             SELECT   num_pedido, "
                        + "                      Sum(total_c_ipi - desconto) valor "
                        + "             FROM     ( "
                        + "                         SELECT   cr.num_pedido, "
                        + "                                  gr.pre_unit + (gr.pre_unit * Decode(fp.ies_incid_ipi, 1, i.pct_ipi, 0) / 100) - (gr.pre_unit * gr.pct_desc_adic / 100) vr_unitario_c_ipi, "
                        + "                                  gr.qtd_pecas_solic - gr.qtd_pecas_cancel - gr.qtd_pecas_reserv qtd, "
                        + "                                  (gr.pre_unit + (gr.pre_unit * Decode(fp.ies_incid_ipi, 1, i.pct_ipi, 0) / 100) - (gr.pre_unit * gr.pct_desc_adic / 100)) * (gr.qtd_pecas_solic - gr.qtd_pecas_cancel - gr.qtd_pecas_reserv) total_c_ipi, "
                        + "                                  (gr.pre_unit + (gr.pre_unit * Decode(fp.ies_incid_ipi, 1, i.pct_ipi, 0) / 100) - (gr.pre_unit * gr.pct_desc_adic / 100)) * (gr.qtd_pecas_solic - gr.qtd_pecas_cancel - gr.qtd_pecas_reserv) * gr.pct_desc_adic desconto "
                        + "                         FROM     logix.alb_vs_ped_cli_relat cr, "
                        + "                                  logix.alb_vs_ped_grade_relat gr, "
                        + "                                  logix.fiscal_par fp, "
                        + "                                  logix.item i "
                        + "                         WHERE    cr.cod_empresa = gr.cod_empresa "
                        + "                         AND      cr.num_pedido = gr.num_pedido "
                        + "                         AND      cr.cod_empresa = i.cod_empresa "
                        + "                         AND      gr.cod_item = i.cod_item "
                        + "                         AND      cr.cod_empresa = fp.cod_empresa "
                        + "                         AND      cr.cod_nat_oper = fp.cod_nat_oper "
                        + "                         AND      cr.cod_uni_feder = fp.cod_uni_feder "
                        + "                         AND      gr.qtd_pecas_solic - gr.qtd_pecas_cancel > gr.qtd_pecas_atend "
                        + "                         AND      NOT cr.cod_nat_oper IN (39, 222, 1001) "
                        + "                         AND      NOT i.cod_item IN ('500010.00', '500020.00') "
                        + "                         and      cr.cod_empresa = ? "
                        + "                         AND      cr.num_pedido IN ( "
                        + "                                                       SELECT   num_pedido "
                        + "                                                       FROM     logix.alb_pedido_montagem "
                        + "                                                       WHERE    ies_tipo = 'E' "
                        + "                                                   ) "
                        + "                         AND      NOT cr.num_pedido IN  ( "
                        + "                                                       SELECT   num_pedido "
                        + "                                                       FROM     logix.alb_pedido_bloq "
                        + "                                                       WHERE    dat_unlock IS NULL "
                        + "                                                    ) "
                        + "                      ) "
                        + "             group    by num_pedido "
                        + "  "
                        + "             UNION ALL "
                        + "  "
                        + "             SELECT   num_pedido, "
                        + "                      Sum(total_c_ipi - desconto) valor "
                        + "             FROM     ( "
                        + "                         SELECT   cr.num_pedido, "
                        + "                                  gr.pre_unit + (gr.pre_unit * Decode(fp.ies_incid_ipi, 1, i.pct_ipi, 0) / 100) - (gr.pre_unit * gr.pct_desc_adic / 100) vr_unitario_c_ipi, "
                        + "                                  gr.qtd_pecas_solic - gr.qtd_pecas_cancel - gr.qtd_pecas_reserv qtd, "
                        + "                                  (gr.pre_unit + (gr.pre_unit * Decode(fp.ies_incid_ipi, 1, i.pct_ipi, 0) / 100) - (gr.pre_unit * gr.pct_desc_adic / 100)) * (gr.qtd_pecas_solic - gr.qtd_pecas_cancel - gr.qtd_pecas_reserv) total_c_ipi, "
                        + "                                  (gr.pre_unit + (gr.pre_unit * Decode(fp.ies_incid_ipi, 1, i.pct_ipi, 0) / 100) - (gr.pre_unit * gr.pct_desc_adic / 100)) * (gr.qtd_pecas_solic - gr.qtd_pecas_cancel - gr.qtd_pecas_reserv) * gr.pct_desc_adic desconto "
                        + "                         FROM     logix.alb_vs_ped_cli_relat_hist cr, "
                        + "                                  logix.alb_vs_ped_grade_relat_hist gr, "
                        + "                                  logix.fiscal_par fp, "
                        + "                                  logix.item i "
                        + "                         WHERE    cr.cod_empresa = gr.cod_empresa "
                        + "                         AND      cr.num_pedido = gr.num_pedido "
                        + "                         AND      cr.cod_empresa = i.cod_empresa "
                        + "                         AND      gr.cod_item = i.cod_item "
                        + "                         AND      cr.cod_empresa = fp.cod_empresa "
                        + "                         AND      cr.cod_nat_oper = fp.cod_nat_oper "
                        + "                         AND      cr.cod_uni_feder = fp.cod_uni_feder "
                        + "                         AND      gr.qtd_pecas_solic - gr.qtd_pecas_cancel > gr.qtd_pecas_atend "
                        + "                         AND      NOT cr.cod_nat_oper IN (39, 222, 1001) "
                        + "                         AND      NOT i.cod_item IN ('500010.00', '500020.00') "
                        + "                         and      cr.cod_empresa = ? "
                        + "                         AND      cr.num_pedido IN ( "
                        + "                                                       SELECT   num_pedido "
                        + "                                                       FROM     logix.alb_pedido_montagem "
                        + "                                                       WHERE    ies_tipo = 'E' "
                        + "                                                   ) "
                        + "                         AND      NOT cr.num_pedido IN  ( "
                        + "                                                       SELECT   num_pedido "
                        + "                                                       FROM     logix.alb_pedido_bloq "
                        + "                                                       WHERE    dat_unlock IS NULL "
                        + "                                                    ) "
                        + "                      ) "
                        + "             group    by num_pedido "
                        + "          ) ";
            } else if (regra.equals("C")) {
                sql
                        = " SELECT   Sum(valor) valor "
                        + " FROM     ( "
                        + "  "
                        + "             SELECT   num_pedido, "
                        + "                      Sum(total_c_ipi - desconto) valor "
                        + "             FROM     ( "
                        + "                         SELECT   cr.num_pedido, "
                        + "                                  gr.pre_unit + (gr.pre_unit * Decode(fp.ies_incid_ipi, 1, i.pct_ipi, 0) / 100) - (gr.pre_unit * gr.pct_desc_adic / 100) vr_unitario_c_ipi, "
                        + "                                  gr.qtd_pecas_solic - gr.qtd_pecas_cancel - gr.qtd_pecas_reserv qtd, "
                        + "                                  (gr.pre_unit + (gr.pre_unit * Decode(fp.ies_incid_ipi, 1, i.pct_ipi, 0) / 100) - (gr.pre_unit * gr.pct_desc_adic / 100)) * (gr.qtd_pecas_solic - gr.qtd_pecas_cancel - gr.qtd_pecas_reserv) total_c_ipi, "
                        + "                                  (gr.pre_unit + (gr.pre_unit * Decode(fp.ies_incid_ipi, 1, i.pct_ipi, 0) / 100) - (gr.pre_unit * gr.pct_desc_adic / 100)) * (gr.qtd_pecas_solic - gr.qtd_pecas_cancel - gr.qtd_pecas_reserv) * gr.pct_desc_adic desconto "
                        + "                         FROM     logix.alb_vs_ped_cli_relat cr, "
                        + "                                  logix.alb_vs_ped_grade_relat gr, "
                        + "                                  logix.fiscal_par fp, "
                        + "                                  logix.item i "
                        + "                         WHERE    cr.cod_empresa = gr.cod_empresa "
                        + "                         AND      cr.num_pedido = gr.num_pedido "
                        + "                         AND      cr.cod_empresa = i.cod_empresa "
                        + "                         AND      gr.cod_item = i.cod_item "
                        + "                         AND      cr.cod_empresa = fp.cod_empresa "
                        + "                         AND      cr.cod_nat_oper = fp.cod_nat_oper "
                        + "                         AND      cr.cod_uni_feder = fp.cod_uni_feder "
                        + "                         AND      gr.qtd_pecas_solic - gr.qtd_pecas_cancel > gr.qtd_pecas_atend "
                        + "                         AND      NOT cr.cod_nat_oper IN (39, 222, 1001) "
                        + "                         AND      NOT i.cod_item IN ('500010.00', '500020.00') "
                        + "                         and      cr.cod_empresa = ? "
                        + "                         AND      cr.num_pedido IN ( "
                        + "                                                       SELECT   num_pedido "
                        + "                                                       FROM     logix.alb_pedido_montagem "
                        + "                                                       WHERE    ies_tipo = 'E' "
                        + "                                                   ) "
                        + "                         AND      cr.num_pedido NOT IN ( "
                        + "                                                       SELECT   num_pedido "
                        + "                                                       FROM     logix.alb_comis_controle "
                        + "                                                       WHERE    aprovado = 'S' "
                        + "                                                       AND      aprova_financ = 'S' "
                        + "                                                       )  "
                        + "                      ) "
                        + "             group    by num_pedido "
                        + "  "
                        + "             UNION ALL "
                        + "  "
                        + "             SELECT   num_pedido, "
                        + "                      Sum(total_c_ipi - desconto) valor "
                        + "             FROM     ( "
                        + "                         SELECT   cr.num_pedido, "
                        + "                                  gr.pre_unit + (gr.pre_unit * Decode(fp.ies_incid_ipi, 1, i.pct_ipi, 0) / 100) - (gr.pre_unit * gr.pct_desc_adic / 100) vr_unitario_c_ipi, "
                        + "                                  gr.qtd_pecas_solic - gr.qtd_pecas_cancel - gr.qtd_pecas_reserv qtd, "
                        + "                                  (gr.pre_unit + (gr.pre_unit * Decode(fp.ies_incid_ipi, 1, i.pct_ipi, 0) / 100) - (gr.pre_unit * gr.pct_desc_adic / 100)) * (gr.qtd_pecas_solic - gr.qtd_pecas_cancel - gr.qtd_pecas_reserv) total_c_ipi, "
                        + "                                  (gr.pre_unit + (gr.pre_unit * Decode(fp.ies_incid_ipi, 1, i.pct_ipi, 0) / 100) - (gr.pre_unit * gr.pct_desc_adic / 100)) * (gr.qtd_pecas_solic - gr.qtd_pecas_cancel - gr.qtd_pecas_reserv) * gr.pct_desc_adic desconto "
                        + "                         FROM     logix.alb_vs_ped_cli_relat_hist cr, "
                        + "                                  logix.alb_vs_ped_grade_relat_hist gr, "
                        + "                                  logix.fiscal_par fp, "
                        + "                                  logix.item i "
                        + "                         WHERE    cr.cod_empresa = gr.cod_empresa "
                        + "                         AND      cr.num_pedido = gr.num_pedido "
                        + "                         AND      cr.cod_empresa = i.cod_empresa "
                        + "                         AND      gr.cod_item = i.cod_item "
                        + "                         AND      cr.cod_empresa = fp.cod_empresa "
                        + "                         AND      cr.cod_nat_oper = fp.cod_nat_oper "
                        + "                         AND      cr.cod_uni_feder = fp.cod_uni_feder "
                        + "                         AND      gr.qtd_pecas_solic - gr.qtd_pecas_cancel > gr.qtd_pecas_atend "
                        + "                         AND      NOT cr.cod_nat_oper IN (39, 222, 1001) "
                        + "                         AND      NOT i.cod_item IN ('500010.00', '500020.00') "
                        + "                         and      cr.cod_empresa = ? "
                        + "                         AND      cr.num_pedido IN ( "
                        + "                                                       SELECT   num_pedido "
                        + "                                                       FROM     logix.alb_pedido_montagem "
                        + "                                                       WHERE    ies_tipo = 'E' "
                        + "                                                   ) "
                        + "                         AND      cr.num_pedido NOT IN ( "
                        + "                                                       SELECT   num_pedido "
                        + "                                                       FROM     logix.alb_comis_controle "
                        + "                                                       WHERE    aprovado = 'S' "
                        + "                                                       AND      aprova_financ = 'S' "
                        + "                                                       )  "
                        + "                      ) "
                        + "             group    by num_pedido "
                        + "          ) ";
            }
        } else if (tipo.equals("M")) {
            if (regra.equals("B")) {
                sql
                        = " SELECT   Sum(valor) valor "
                        + " FROM     ( "
                        + "  "
                        + "             SELECT   num_pedido, "
                        + "                      Sum(total_c_ipi - desconto) valor "
                        + "             FROM     ( "
                        + "                         SELECT   cr.num_pedido, "
                        + "                                  gr.pre_unit + (gr.pre_unit * Decode(fp.ies_incid_ipi, 1, i.pct_ipi, 0) / 100) - (gr.pre_unit * gr.pct_desc_adic / 100) vr_unitario_c_ipi, "
                        + "                                  gr.qtd_pecas_solic - gr.qtd_pecas_cancel - gr.qtd_pecas_reserv qtd, "
                        + "                                  (gr.pre_unit + (gr.pre_unit * Decode(fp.ies_incid_ipi, 1, i.pct_ipi, 0) / 100) - (gr.pre_unit * gr.pct_desc_adic / 100)) * (gr.qtd_pecas_solic - gr.qtd_pecas_cancel - gr.qtd_pecas_reserv) total_c_ipi, "
                        + "                                  (gr.pre_unit + (gr.pre_unit * Decode(fp.ies_incid_ipi, 1, i.pct_ipi, 0) / 100) - (gr.pre_unit * gr.pct_desc_adic / 100)) * (gr.qtd_pecas_solic - gr.qtd_pecas_cancel - gr.qtd_pecas_reserv) * gr.pct_desc_adic desconto "
                        + "                         FROM     logix.alb_vs_ped_cli_relat cr, "
                        + "                                  logix.alb_vs_ped_grade_relat gr, "
                        + "                                  logix.fiscal_par fp, "
                        + "                                  logix.item i "
                        + "                         WHERE    cr.cod_empresa = gr.cod_empresa "
                        + "                         AND      cr.num_pedido = gr.num_pedido "
                        + "                         AND      cr.cod_empresa = i.cod_empresa "
                        + "                         AND      gr.cod_item = i.cod_item "
                        + "                         AND      cr.cod_empresa = fp.cod_empresa "
                        + "                         AND      cr.cod_nat_oper = fp.cod_nat_oper "
                        + "                         AND      cr.cod_uni_feder = fp.cod_uni_feder "
                        + "                         AND      gr.qtd_pecas_solic - gr.qtd_pecas_cancel > gr.qtd_pecas_atend "
                        + "                         AND      NOT cr.cod_nat_oper IN (39, 222, 1001) "
                        + "                         AND      NOT i.cod_item IN ('500010.00', '500020.00') "
                        + "                         and      cr.cod_empresa = ? "
                        + "                         AND      cr.num_pedido IN ( "
                        + "                                                       SELECT   num_pedido "
                        + "                                                       FROM     logix.alb_pedido_montagem "
                        + "                                                       WHERE    ies_tipo = 'M' "
                        + "                                                   ) "
                        + "                         AND      cr.num_pedido IN  ( "
                        + "                                                       SELECT   num_pedido "
                        + "                                                       FROM     logix.alb_pedido_bloq "
                        + "                                                       WHERE    dat_unlock IS NULL "
                        + "                                                    ) "
                        + "                      ) "
                        + "             group    by num_pedido "
                        + "  "
                        + "             UNION ALL "
                        + "  "
                        + "             SELECT   num_pedido, "
                        + "                      Sum(total_c_ipi - desconto) valor "
                        + "             FROM     ( "
                        + "                         SELECT   cr.num_pedido, "
                        + "                                  gr.pre_unit + (gr.pre_unit * Decode(fp.ies_incid_ipi, 1, i.pct_ipi, 0) / 100) - (gr.pre_unit * gr.pct_desc_adic / 100) vr_unitario_c_ipi, "
                        + "                                  gr.qtd_pecas_solic - gr.qtd_pecas_cancel - gr.qtd_pecas_reserv qtd, "
                        + "                                  (gr.pre_unit + (gr.pre_unit * Decode(fp.ies_incid_ipi, 1, i.pct_ipi, 0) / 100) - (gr.pre_unit * gr.pct_desc_adic / 100)) * (gr.qtd_pecas_solic - gr.qtd_pecas_cancel - gr.qtd_pecas_reserv) total_c_ipi, "
                        + "                                  (gr.pre_unit + (gr.pre_unit * Decode(fp.ies_incid_ipi, 1, i.pct_ipi, 0) / 100) - (gr.pre_unit * gr.pct_desc_adic / 100)) * (gr.qtd_pecas_solic - gr.qtd_pecas_cancel - gr.qtd_pecas_reserv) * gr.pct_desc_adic desconto "
                        + "                         FROM     logix.alb_vs_ped_cli_relat_hist cr, "
                        + "                                  logix.alb_vs_ped_grade_relat_hist gr, "
                        + "                                  logix.fiscal_par fp, "
                        + "                                  logix.item i "
                        + "                         WHERE    cr.cod_empresa = gr.cod_empresa "
                        + "                         AND      cr.num_pedido = gr.num_pedido "
                        + "                         AND      cr.cod_empresa = i.cod_empresa "
                        + "                         AND      gr.cod_item = i.cod_item "
                        + "                         AND      cr.cod_empresa = fp.cod_empresa "
                        + "                         AND      cr.cod_nat_oper = fp.cod_nat_oper "
                        + "                         AND      cr.cod_uni_feder = fp.cod_uni_feder "
                        + "                         AND      gr.qtd_pecas_solic - gr.qtd_pecas_cancel > gr.qtd_pecas_atend "
                        + "                         AND      NOT cr.cod_nat_oper IN (39, 222, 1001) "
                        + "                         AND      NOT i.cod_item IN ('500010.00', '500020.00') "
                        + "                         and      cr.cod_empresa = ? "
                        + "                         AND      cr.num_pedido IN ( "
                        + "                                                       SELECT   num_pedido "
                        + "                                                       FROM     logix.alb_pedido_montagem "
                        + "                                                       WHERE    ies_tipo = 'M' "
                        + "                                                   ) "
                        + "                         AND      cr.num_pedido IN  ( "
                        + "                                                       SELECT   num_pedido "
                        + "                                                       FROM     logix.alb_pedido_bloq "
                        + "                                                       WHERE    dat_unlock IS NULL "
                        + "                                                    ) "
                        + "                      ) "
                        + "             group    by num_pedido "
                        + "          ) ";
            } else if (regra.equals("N")) {
                sql
                        = " SELECT   Sum(valor) valor "
                        + " FROM     ( "
                        + "  "
                        + "             SELECT   num_pedido, "
                        + "                      Sum(total_c_ipi - desconto) valor "
                        + "             FROM     ( "
                        + "                         SELECT   cr.num_pedido, "
                        + "                                  gr.pre_unit + (gr.pre_unit * Decode(fp.ies_incid_ipi, 1, i.pct_ipi, 0) / 100) - (gr.pre_unit * gr.pct_desc_adic / 100) vr_unitario_c_ipi, "
                        + "                                  gr.qtd_pecas_solic - gr.qtd_pecas_cancel - gr.qtd_pecas_reserv qtd, "
                        + "                                  (gr.pre_unit + (gr.pre_unit * Decode(fp.ies_incid_ipi, 1, i.pct_ipi, 0) / 100) - (gr.pre_unit * gr.pct_desc_adic / 100)) * (gr.qtd_pecas_solic - gr.qtd_pecas_cancel - gr.qtd_pecas_reserv) total_c_ipi, "
                        + "                                  (gr.pre_unit + (gr.pre_unit * Decode(fp.ies_incid_ipi, 1, i.pct_ipi, 0) / 100) - (gr.pre_unit * gr.pct_desc_adic / 100)) * (gr.qtd_pecas_solic - gr.qtd_pecas_cancel - gr.qtd_pecas_reserv) * gr.pct_desc_adic desconto "
                        + "                         FROM     logix.alb_vs_ped_cli_relat cr, "
                        + "                                  logix.alb_vs_ped_grade_relat gr, "
                        + "                                  logix.fiscal_par fp, "
                        + "                                  logix.item i "
                        + "                         WHERE    cr.cod_empresa = gr.cod_empresa "
                        + "                         AND      cr.num_pedido = gr.num_pedido "
                        + "                         AND      cr.cod_empresa = i.cod_empresa "
                        + "                         AND      gr.cod_item = i.cod_item "
                        + "                         AND      cr.cod_empresa = fp.cod_empresa "
                        + "                         AND      cr.cod_nat_oper = fp.cod_nat_oper "
                        + "                         AND      cr.cod_uni_feder = fp.cod_uni_feder "
                        + "                         AND      gr.qtd_pecas_solic - gr.qtd_pecas_cancel > gr.qtd_pecas_atend "
                        + "                         AND      NOT cr.cod_nat_oper IN (39, 222, 1001) "
                        + "                         AND      NOT i.cod_item IN ('500010.00', '500020.00') "
                        + "                         and      cr.cod_empresa = ? "
                        + "                         AND      cr.num_pedido IN ( "
                        + "                                                       SELECT   num_pedido "
                        + "                                                       FROM     logix.alb_pedido_montagem "
                        + "                                                       WHERE    ies_tipo = 'M' "
                        + "                                                   ) "
                        + "                         AND      cr.num_pedido IN  ( "
                        + "                                                       SELECT   num_pedido "
                        + "                                                       FROM     logix.alb_pedido_bloq "
                        + "                                                       WHERE    dat_unlock IS NULL "
                        + "                                                    ) "
                        + "                      ) "
                        + "             group    by num_pedido "
                        + "  "
                        + "             UNION ALL "
                        + "  "
                        + "             SELECT   num_pedido, "
                        + "                      Sum(total_c_ipi - desconto) valor "
                        + "             FROM     ( "
                        + "                         SELECT   cr.num_pedido, "
                        + "                                  gr.pre_unit + (gr.pre_unit * Decode(fp.ies_incid_ipi, 1, i.pct_ipi, 0) / 100) - (gr.pre_unit * gr.pct_desc_adic / 100) vr_unitario_c_ipi, "
                        + "                                  gr.qtd_pecas_solic - gr.qtd_pecas_cancel - gr.qtd_pecas_reserv qtd, "
                        + "                                  (gr.pre_unit + (gr.pre_unit * Decode(fp.ies_incid_ipi, 1, i.pct_ipi, 0) / 100) - (gr.pre_unit * gr.pct_desc_adic / 100)) * (gr.qtd_pecas_solic - gr.qtd_pecas_cancel - gr.qtd_pecas_reserv) total_c_ipi, "
                        + "                                  (gr.pre_unit + (gr.pre_unit * Decode(fp.ies_incid_ipi, 1, i.pct_ipi, 0) / 100) - (gr.pre_unit * gr.pct_desc_adic / 100)) * (gr.qtd_pecas_solic - gr.qtd_pecas_cancel - gr.qtd_pecas_reserv) * gr.pct_desc_adic desconto "
                        + "                         FROM     logix.alb_vs_ped_cli_relat_hist cr, "
                        + "                                  logix.alb_vs_ped_grade_relat_hist gr, "
                        + "                                  logix.fiscal_par fp, "
                        + "                                  logix.item i "
                        + "                         WHERE    cr.cod_empresa = gr.cod_empresa "
                        + "                         AND      cr.num_pedido = gr.num_pedido "
                        + "                         AND      cr.cod_empresa = i.cod_empresa "
                        + "                         AND      gr.cod_item = i.cod_item "
                        + "                         AND      cr.cod_empresa = fp.cod_empresa "
                        + "                         AND      cr.cod_nat_oper = fp.cod_nat_oper "
                        + "                         AND      cr.cod_uni_feder = fp.cod_uni_feder "
                        + "                         AND      gr.qtd_pecas_solic - gr.qtd_pecas_cancel > gr.qtd_pecas_atend "
                        + "                         AND      NOT cr.cod_nat_oper IN (39, 222, 1001) "
                        + "                         AND      NOT i.cod_item IN ('500010.00', '500020.00') "
                        + "                         and      cr.cod_empresa = ? "
                        + "                         AND      cr.num_pedido IN ( "
                        + "                                                       SELECT   num_pedido "
                        + "                                                       FROM     logix.alb_pedido_montagem "
                        + "                                                       WHERE    ies_tipo = 'M' "
                        + "                                                   ) "
                        + "                         AND      cr.num_pedido IN  ( "
                        + "                                                       SELECT   num_pedido "
                        + "                                                       FROM     logix.alb_pedido_bloq "
                        + "                                                       WHERE    dat_unlock IS NULL "
                        + "                                                    ) "
                        + "                      ) "
                        + "             group    by num_pedido "
                        + "          ) ";
            } else if (regra.equals("C")) {
                sql
                        = " SELECT   Sum(valor) valor "
                        + " FROM     ( "
                        + "  "
                        + "             SELECT   num_pedido, "
                        + "                      Sum(total_c_ipi - desconto) valor "
                        + "             FROM     ( "
                        + "                         SELECT   cr.num_pedido, "
                        + "                                  gr.pre_unit + (gr.pre_unit * Decode(fp.ies_incid_ipi, 1, i.pct_ipi, 0) / 100) - (gr.pre_unit * gr.pct_desc_adic / 100) vr_unitario_c_ipi, "
                        + "                                  gr.qtd_pecas_solic - gr.qtd_pecas_cancel - gr.qtd_pecas_reserv qtd, "
                        + "                                  (gr.pre_unit + (gr.pre_unit * Decode(fp.ies_incid_ipi, 1, i.pct_ipi, 0) / 100) - (gr.pre_unit * gr.pct_desc_adic / 100)) * (gr.qtd_pecas_solic - gr.qtd_pecas_cancel - gr.qtd_pecas_reserv) total_c_ipi, "
                        + "                                  (gr.pre_unit + (gr.pre_unit * Decode(fp.ies_incid_ipi, 1, i.pct_ipi, 0) / 100) - (gr.pre_unit * gr.pct_desc_adic / 100)) * (gr.qtd_pecas_solic - gr.qtd_pecas_cancel - gr.qtd_pecas_reserv) * gr.pct_desc_adic desconto "
                        + "                         FROM     logix.alb_vs_ped_cli_relat cr, "
                        + "                                  logix.alb_vs_ped_grade_relat gr, "
                        + "                                  logix.fiscal_par fp, "
                        + "                                  logix.item i "
                        + "                         WHERE    cr.cod_empresa = gr.cod_empresa "
                        + "                         AND      cr.num_pedido = gr.num_pedido "
                        + "                         AND      cr.cod_empresa = i.cod_empresa "
                        + "                         AND      gr.cod_item = i.cod_item "
                        + "                         AND      cr.cod_empresa = fp.cod_empresa "
                        + "                         AND      cr.cod_nat_oper = fp.cod_nat_oper "
                        + "                         AND      cr.cod_uni_feder = fp.cod_uni_feder "
                        + "                         AND      gr.qtd_pecas_solic - gr.qtd_pecas_cancel > gr.qtd_pecas_atend "
                        + "                         AND      NOT cr.cod_nat_oper IN (39, 222, 1001) "
                        + "                         AND      NOT i.cod_item IN ('500010.00', '500020.00') "
                        + "                         and      cr.cod_empresa = ? "
                        + "                         AND      cr.num_pedido IN ( "
                        + "                                                       SELECT   num_pedido "
                        + "                                                       FROM     logix.alb_pedido_montagem "
                        + "                                                       WHERE    ies_tipo = 'M' "
                        + "                                                   ) "
                        + "                         AND      cr.num_pedido NOT IN ( "
                        + "                                                       SELECT   num_pedido "
                        + "                                                       FROM     logix.alb_comis_controle "
                        + "                                                       WHERE    aprovado = 'S' "
                        + "                                                       AND      aprova_financ = 'S' "
                        + "                                                       )  "
                        + "                      ) "
                        + "             group    by num_pedido "
                        + "  "
                        + "             UNION ALL "
                        + "  "
                        + "             SELECT   num_pedido, "
                        + "                      Sum(total_c_ipi - desconto) valor "
                        + "             FROM     ( "
                        + "                         SELECT   cr.num_pedido, "
                        + "                                  gr.pre_unit + (gr.pre_unit * Decode(fp.ies_incid_ipi, 1, i.pct_ipi, 0) / 100) - (gr.pre_unit * gr.pct_desc_adic / 100) vr_unitario_c_ipi, "
                        + "                                  gr.qtd_pecas_solic - gr.qtd_pecas_cancel - gr.qtd_pecas_reserv qtd, "
                        + "                                  (gr.pre_unit + (gr.pre_unit * Decode(fp.ies_incid_ipi, 1, i.pct_ipi, 0) / 100) - (gr.pre_unit * gr.pct_desc_adic / 100)) * (gr.qtd_pecas_solic - gr.qtd_pecas_cancel - gr.qtd_pecas_reserv) total_c_ipi, "
                        + "                                  (gr.pre_unit + (gr.pre_unit * Decode(fp.ies_incid_ipi, 1, i.pct_ipi, 0) / 100) - (gr.pre_unit * gr.pct_desc_adic / 100)) * (gr.qtd_pecas_solic - gr.qtd_pecas_cancel - gr.qtd_pecas_reserv) * gr.pct_desc_adic desconto "
                        + "                         FROM     logix.alb_vs_ped_cli_relat_hist cr, "
                        + "                                  logix.alb_vs_ped_grade_relat_hist gr, "
                        + "                                  logix.fiscal_par fp, "
                        + "                                  logix.item i "
                        + "                         WHERE    cr.cod_empresa = gr.cod_empresa "
                        + "                         AND      cr.num_pedido = gr.num_pedido "
                        + "                         AND      cr.cod_empresa = i.cod_empresa "
                        + "                         AND      gr.cod_item = i.cod_item "
                        + "                         AND      cr.cod_empresa = fp.cod_empresa "
                        + "                         AND      cr.cod_nat_oper = fp.cod_nat_oper "
                        + "                         AND      cr.cod_uni_feder = fp.cod_uni_feder "
                        + "                         AND      gr.qtd_pecas_solic - gr.qtd_pecas_cancel > gr.qtd_pecas_atend "
                        + "                         AND      NOT cr.cod_nat_oper IN (39, 222, 1001) "
                        + "                         AND      NOT i.cod_item IN ('500010.00', '500020.00') "
                        + "                         and      cr.cod_empresa = ? "
                        + "                         AND      cr.num_pedido IN ( "
                        + "                                                       SELECT   num_pedido "
                        + "                                                       FROM     logix.alb_pedido_montagem "
                        + "                                                       WHERE    ies_tipo = 'M' "
                        + "                                                   ) "
                        + "                         AND      cr.num_pedido NOT IN ( "
                        + "                                                       SELECT   num_pedido "
                        + "                                                       FROM     logix.alb_comis_controle "
                        + "                                                       WHERE    aprovado = 'S' "
                        + "                                                       AND      aprova_financ = 'S' "
                        + "                                                       )  "
                        + "                      ) "
                        + "             group    by num_pedido "
                        + "          ) ";
            }
        }
        PreparedStatement pstmt = getOraclePreparedStatement(sql);
        pstmt.setString(1, codEmpresa);
        pstmt.setString(2, codEmpresa);
        ResultSet rs = pstmt.executeQuery();
        if (rs.next()) {
            valor = rs.getBigDecimal("valor");
        }
        rs.close();
        return valor;
    }

    /**
     * Retorna usuário que bloqueou um pedido - apenas se o pedido estiver
     * bloqueado.
     *
     * @author Vinicius Serpa
     * @since 13/02/2008
     * @version 1
     * @param ped Pedido que será verificado.
     * @return Retorna usuário que bloqueou o pedido ou em branco caso o pedido
     * não tenha sido bloqueado.
     */
    public String getUsuarioBloqueio(Pedido ped) throws SQLException, ClassNotFoundException, IOException {
        String usuario = "";
        String sql
                = " SELECT   cod_usuario_lock "
                + " FROM     logix.alb_pedido_bloq "
                + " WHERE    dat_unlock IS NULL "
                + " AND      cod_empresa = ?  "
                + " AND      num_pedido = ? ";
        PreparedStatement stmt = getOraclePreparedStatement(sql);
        stmt.setString(1, ped.getCodEmpresa());
        stmt.setString(2, ped.getNumPedido());
        ResultSet rs = stmt.executeQuery();
        if (rs.next()) {
            usuario = rs.getString("cod_usuario_lock");
        }
        rs.close();
        stmt.close();
        return usuario;
    }

    /**
     * Retorna motivo do bloqueio de um pedido - apenas se o pedido estiver
     * bloqueado.
     *
     * @author Vinicius Serpa
     * @since 13/02/2008
     * @version 1
     * @param ped Pedido que será verificado.
     * @return Retorna motivo do bloqueio de um pedido ou em branco caso o
     * pedido não tenha sido bloqueado.
     */
    public String getMotivoBloqueio(Pedido ped) throws SQLException, ClassNotFoundException, IOException {
        String motivo = "";
        String sql
                = " SELECT   motivo_lock "
                + " FROM     logix.alb_pedido_bloq "
                + " WHERE    dat_unlock IS NULL "
                + " AND      cod_empresa = ? "
                + " AND      num_pedido = ? ";
        PreparedStatement stmt = getOraclePreparedStatement(sql);
        stmt.setString(1, ped.getCodEmpresa());
        stmt.setString(2, ped.getNumPedido());
        ResultSet rs = stmt.executeQuery();
        if (rs.next()) {
            motivo = rs.getString("motivo_lock");
        }
        rs.close();
        stmt.close();
        return motivo;
    }

    public String getCliente(int num_pedido, String codEmpresa) throws SQLException, ClassNotFoundException, IOException {
        String cliente = "";
        String sql
                = " SELECT   nom_cliente "
                + " FROM     pedidos p, clientes c"
                + " WHERE    p.cod_cliente = c.cod_cliente "
                + " AND      num_pedido = ? "
                + " and      cod_empresa = ? ";
        PreparedStatement stmt = getOraclePreparedStatement(sql);
        stmt.setString(1, codEmpresa);
        stmt.setInt(2, num_pedido);
        ResultSet rs = stmt.executeQuery();
        if (rs.next()) {
            cliente = rs.getString("nom_cliente");
        }
        rs.close();
        stmt.close();
        return cliente;
    }

    public List<Pedido> getPedidosRma(String codEmpresa) throws SQLException, ClassNotFoundException, IOException {
        List<Pedido> lista = new ArrayList<Pedido>();
        String sql = "";
        sql = "   SELECT    p.num_pedido,"
                + "         p.dat_pedido, "
                + "         p.ies_sit_pedido, "
                + "         c.cod_cliente, "
                + "         c.nom_cliente, "
                + "         pi.prz_entrega as prz_entrega, "
                + "         Decode(i.cod_familia, '049', 'E', '050', 'E', '051', 'E', '052', 'E', '053', 'E', '054', 'E','055','E','056','E', 'M') as tipo_item, "
                + "         ra.num_rma "
                + " FROM    pedidos p, "
                + "         clientes c, "
                + "         ped_itens pi, "
                + "         item i, "
                + "         alb_pedido_prior pp, "
                + "         alb_rma ra "
                + " WHERE   pi.cod_item = i.cod_item "
                + " AND      pi.cod_empresa = pp.cod_empresa(+) "
                + " AND      pi.num_pedido = pp.num_pedido(+) "
                + " AND      pi.cod_empresa = p.cod_empresa "
                + " AND      ra.cod_empresa = p.cod_empresa  "
                + " AND      p.num_pedido_repres LIKE ('%AT'||Trim(To_Char(num_rma,'99999999'))||'/%') "
                + " AND      pi.num_pedido = p.num_pedido "
                + " AND      p.cod_cliente = c.cod_cliente "
                + " AND      i.cod_item not in ('500010.00', '500020.00') "
                + " AND      p.cod_nat_oper IN (39,42,61,139) "
                + " AND      pi.qtd_pecas_solic - pi.qtd_pecas_cancel > pi.qtd_pecas_atend "
                + " AND      p.num_pedido || Decode(i.cod_familia, '049', 'E', '050', 'E', '051', 'E', '052', 'E', '053', 'E', '054', 'E','055', 'E','056', 'E', 'M') not in (select num_pedido || ies_tipo from logix.alb_pedido_montagem) "
                + " and      p.cod_empresa = ? "
                + " GROUP BY p.num_pedido, p.ies_sit_pedido, c.cod_cliente, c.nom_cliente, pi.prz_entrega, Decode(i.cod_familia, '049', 'E', '050', 'E', '051', 'E', '052', 'E', '053', 'E', '054', 'E','055', 'E','056', 'E', 'M'), ra.num_rma, p.dat_pedido "
                + " ORDER BY ra.num_rma DESC ";
        PreparedStatement stmt = getOraclePreparedStatement(sql);
        stmt.setString(1, codEmpresa);
        ResultSet rs = stmt.executeQuery();
        while (rs.next()) {
            Pedido set = new Pedido();
            set.setNumPedido(rs.getString("num_pedido"));
            set.setDatPedido(rs.getString("dat_pedido"));
            set.setIesSitPedido(rs.getString("ies_sit_pedido"));
            set.setCliente(new Cliente(rs.getString("cod_cliente"), rs.getString("nom_cliente")));
            set.setPrzEntrega(rs.getString("prz_entrega"));
            set.setTipItem(rs.getString("tipo_item"));
            set.setRma(rs.getString("num_rma"));
            lista.add(set);
        }
        rs.close();
        stmt.close();
        return lista;
    }

    public String[] getDetalhePedidos(String pedido, String tipoRepres, String tipo, String codEmpresa) throws ClassNotFoundException, SQLException, IOException {
        String[] toReturn = new String[]{"", ""};
        String pedCli = "";
        String pedRepre = "";

        String sql = " SELECT num_pedido_cli FROM pedidos WHERE num_pedido = ? and cod_empresa = ? ";
        PreparedStatement pstmt = getOraclePreparedStatement(sql);
        pstmt.setString(1, pedido);
        pstmt.setString(2, codEmpresa);
        ResultSet rs = pstmt.executeQuery();
        if (rs.next()) {
            pedCli = rs.getString("num_pedido_cli");
        }
        pstmt.close();
        rs.close();

        // |--> Adicionado NVL - #47977 - icorrea - 27/02/2019
        String sql1 = " SELECT Nvl(num_pedido_repres, ' ') AS num_pedido_repres FROM pedidos WHERE num_pedido = ? and cod_empresa = ? ";
        PreparedStatement pstmt1 = getOraclePreparedStatement(sql1);
        pstmt1.setString(1, pedido);
        pstmt1.setString(2, codEmpresa);
        ResultSet rs1 = pstmt1.executeQuery();
        if (rs1.next()) {
            if (rs1.getString("num_pedido_repres").length() < 4) {
                pedRepre = rs1.getString("num_pedido_repres");
            } else {
                pedRepre = rs1.getString("num_pedido_repres").substring(0, 4);
            }
        }
        pstmt1.close();
        rs1.close();

        if (pedRepre.equals(tipoRepres)) {
            String sql3 = " SELECT   ('Pedido para Faturamento: ' || num_pedido) as pedFat, num_pedido "
                    + " FROM     pedidos "
                    + " WHERE    cod_nat_oper > 1000 "
                    + " AND      num_pedido_repres LIKE ( ? || '%') "
                    /*Chamado acamargo #32287
                     * retirar filtro por tipo do tipo de pedido (M-moveis, E-Estofados)
                     * pois o força de vendas não separa mais os pedidos.
                     + " AND      num_pedido_repres LIKE ('%'|| ? || '%') "*/
                    + " AND      trim (num_pedido_cli)  = trim (?) "
                    + " and      cod_empresa = ? "
                    + " and num_pedido <> ? ";

            PreparedStatement stmt1 = getOraclePreparedStatement(sql3);
            stmt1.setString(1, tipoRepres);
            //Chamado acamargo #32287
            //stmt1.setString(2, tipo);
            stmt1.setString(2, pedCli);
            stmt1.setString(3, codEmpresa);
            stmt1.setString(4, pedido);
            ResultSet rs3 = stmt1.executeQuery();
            if (rs3.next()) {
                toReturn[0] = rs3.getString("pedFat");
                toReturn[1] = String.valueOf(rs3.getInt("num_pedido"));
            }
            rs3.close();
            stmt1.close();
            return toReturn;

        } else {

            String sql4 = " SELECT   ('Pedido para Faturamento: ' || num_pedido) as pedFat, num_pedido "
                    + " FROM     pedidos "
                    + " WHERE    cod_nat_oper > 1000 "
                    + " AND      num_pedido_repres LIKE ('%'|| ? || '%') "
                    + " AND      trim (num_pedido_cli)  = trim (?) "
                    + " and      cod_empresa = ? "
                    + " and      num_pedido <> ? ";

            PreparedStatement stmt2 = getOraclePreparedStatement(sql4);
            stmt2.setString(1, tipo);
            stmt2.setString(2, pedCli);
            stmt2.setString(3, codEmpresa);
            stmt2.setString(4, pedido);
            ResultSet rs4 = stmt2.executeQuery();
            if (rs4.next()) {
                toReturn[0] = rs4.getString("pedFat");
                toReturn[1] = String.valueOf(rs4.getInt("num_pedido"));
            }
            rs4.close();
            stmt2.close();
            return toReturn;
        }

    }

    public boolean verificaSaldo(String pedido, String codEmpresa) throws ClassNotFoundException, SQLException, IOException {
        boolean toReturn = false;

        String sql = "SELECT * FROM PED_ITENS WHERE QTD_PECAS_SOLIC - QTD_PECAS_ATEND = 0 AND NUM_PEDIDO = ? and cod_empresa = ? ";
        PreparedStatement pstmt = getOraclePreparedStatement(sql);
        pstmt.setString(1, pedido);
        pstmt.setString(2, codEmpresa);
        if (pstmt.executeUpdate() > 0) {
            toReturn = true;
        }
        pstmt.close();
        return toReturn;
    }

    public int getIesTipEntrega(Pedido ped) throws SQLException, ClassNotFoundException, IOException {
        int iesTipEntrega = 0;
        String sql
                = " SELECT   IES_TIP_ENTREGA "
                + " FROM     pedidos p "
                + " WHERE    p.num_pedido = ? "
                + " and      p.cod_empresa = ? ";
        PreparedStatement stmt = getOraclePreparedStatement(sql);
        stmt.setString(1, ped.getNumPedido());
        stmt.setString(2, ped.getCodEmpresa());
        ResultSet rs = stmt.executeQuery();
        if (rs.next()) {
            iesTipEntrega = rs.getInt("IES_TIP_ENTREGA");
        }
        rs.close();
        stmt.close();
        return iesTipEntrega;
    }

    public int getQtdRomaneio(String codEmpresa, int ped) throws SQLException, ClassNotFoundException, IOException {
        int toReturn = 0;
        String sql = " SELECT Sum(QTD_PECAS_ROMANEIO)  "
                + " FROM PED_ITENS "
                + " WHERE num_pedido = ? "
                + " and cod_empresa = ?  ";
        PreparedStatement stmt = getOraclePreparedStatement(sql);
        stmt.setInt(1, ped);
        stmt.setString(2, codEmpresa);
        ResultSet rs = stmt.executeQuery();
        if (rs.next()) {
            toReturn = rs.getInt(1);
        }
        rs.close();
        stmt.close();
        return toReturn;
    }

    public String getDescPendencia(String codEmpresa, int pedido) throws ClassNotFoundException, FileNotFoundException, IOException {

        String toReturn = "";

        String sql = " SELECT descricao "
                + "   FROM alb_pedidos_pendencia "
                + "  WHERE cod_empresa = ? "
                + "    AND num_pedido = ? "
                + "    AND data_fechto IS NULL ";

        try {
            PreparedStatement stmt = getOraclePreparedStatement(sql);
            stmt.setString(1, codEmpresa);
            stmt.setInt(2, pedido);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                toReturn = rs.getString("descricao").trim();
            }
            rs.close();
            stmt.close();
        } catch (SQLException ex) {
            ex.printStackTrace();
        }

        return toReturn;
    }

    public int getQtdAponMon(String codEmpresa, int numPedido) throws ClassNotFoundException, FileNotFoundException, IOException {

        int toReturn = 0;

        String sql = " SELECT Count(*) AS qtd FROM( "
                + "   SELECT DISTINCT am.num_pedido "
                + "     FROM alb_carteira_ped ap, alb_pedido_montagem am, "
                + "          (SELECT cod_empresa, num_pedido, Count(num_pedido) as countp "
                + "             FROM alb_ped_count_tipo GROUP BY cod_empresa,num_pedido) ac, "
                + "          (SELECT cod_empresa,num_pedido, Count(num_pedido) countm "
                + "             FROM alb_pedido_montagem WHERE dat_hor_mont IS NOT NULL GROUP BY cod_empresa,num_pedido) apm "
                + "    WHERE ap.num_pedido = am.num_pedido "
                + "      AND ap.ies_tipo_familia = am.ies_tipo "
                + "      AND ap.cod_empresa = ac.cod_empresa "
                + "      AND ap.num_pedido = ac.num_pedido "
                + "      AND ap.cod_empresa = apm.cod_empresa "
                + "      AND ap.num_pedido = apm.num_pedido "
                + "      AND ac.countp = apm.countm "
                + "      AND am.cod_empresa = ? "
                + "      AND am.num_pedido = ? "
                + "      AND am.dat_hor_mont IS NOT NULL "
                + " ) ";

        try {
            PreparedStatement stmt = getOraclePreparedStatement(sql);
            stmt.setString(1, codEmpresa);
            stmt.setInt(2, numPedido);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                toReturn = rs.getInt("qtd");
            }
            rs.close();
            stmt.close();
        } catch (SQLException ex) {
            ex.printStackTrace();
        }

        return toReturn;
    }

    /*public int getQtdPedFechados(String codEmpresa, String pedIni, String pedFim, String datIni, String datFim) throws ClassNotFoundException, FileNotFoundException, IOException {

        int toReturn = 0;

        String sql = " SELECT Count(*) AS QTD FROM ( "
                   + "     SELECT DISTINCT P.NUM_PEDIDO--COUNT(PI.COD_ITEM) "
                   + "      FROM PED_ITENS PI, PED_ITENS_GRADE PIG ,ITEM I, PEDIDOS P "
                   + "      WHERE PI.COD_EMPRESA = PIG.COD_EMPRESA(+) "
                   + "      AND PI.COD_EMPRESA = I.COD_EMPRESA "
                   + "      AND PI.COD_EMPRESA = P.COD_EMPRESA "
                   + "      AND PI.NUM_PEDIDO = P.NUM_PEDIDO "
                   + "      AND PI.COD_ITEM = I.COD_ITEM "
                   + "      AND PI.QTD_PECAS_SOLIC - PI.QTD_PECAS_ATEND - PI.QTD_PECAS_CANCEL = 0 "
                   + "      AND PI.NUM_PEDIDO = PIG.NUM_PEDIDO(+) "
                   + "      AND PI.NUM_SEQUENCIA = PIG.NUM_SEQUENCIA(+) "
                   + "      AND PI.COD_EMPRESA = ? "
                   + "      AND P.COD_NAT_OPER <1000 "
                   + "      AND P.IES_SIT_PEDIDO <>'9' "
                   + "      AND PI.NUM_PEDIDO BETWEEN ? AND ? "
                   + "      AND PI.PRZ_ENTREGA BETWEEN ? AND ? "
                   + "     ) ";
            

        try {
            PreparedStatement stmt = getOraclePreparedStatement(sql);
            stmt.setString(1, codEmpresa);
            stmt.setString(2, pedIni);
            stmt.setString(3, pedFim);
            stmt.setString(4, datIni);
            stmt.setString(5, datFim);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                toReturn = rs.getInt("QTD");
            }
            rs.close();
            stmt.close();
        } catch (SQLException ex) {
            ex.printStackTrace();
        }

        return toReturn;
    }*/
    public int getQtdPedCarteira(String codEmpresa) throws ClassNotFoundException, FileNotFoundException, IOException {

        int toReturn = 0;

        String sql = " SELECT Count(*) AS qtd FROM ( "
                + "   SELECT ap.num_pedido "
                + "     FROM alb_carteira_ped ap,  alb_tabela_preco_var_uf v1, (SELECT * FROM alb_tabela_preco_var_uf WHERE cod_cidade IS null) v2 "
                + "    WHERE ap.cod_cidade = v1.cod_cidade(+) "
                + "      AND ap.cod_uf = v1.cod_uni_feder(+) "
                + "      AND ap.cod_uf = v2.cod_uni_feder "
                + "      AND ap.cod_empresa = ? "
                + "      AND ap.vr_tabela < 999999 "
                + "      AND (ap.cod_nat_oper < 1000 OR ap.cod_nat_oper = 9000) "
                + "      AND NOT ap.cod_nat_oper IN (24,32,33,34,35,39,41,61,139,981,985,991) "
                + "      AND ap.situacao_ped <> 'S' "
                + "    GROUP BY num_pedido "
                + "    ORDER BY AP.NUM_PEDIDO "
                + " ) ";

        try {
            PreparedStatement stmt = getOraclePreparedStatement(sql);
            stmt.setString(1, codEmpresa);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                toReturn = rs.getInt("qtd");
            }
            rs.close();
            stmt.close();
        } catch (SQLException ex) {
            ex.printStackTrace();
        }

        return toReturn;
    }

    public BigDecimal getTotPedCarteira(String codEmpresa) throws ClassNotFoundException, FileNotFoundException, IOException {

        BigDecimal toReturn = new BigDecimal("0");

        String sql = " SELECT Round(sum(valor_tot_item),2) as val_tot_carteira "
                + "   FROM alb_carteira_ped ap,  alb_tabela_preco_var_uf v1, (SELECT * FROM alb_tabela_preco_var_uf WHERE cod_cidade IS null) v2 "
                + "  WHERE ap.cod_cidade = v1.cod_cidade(+) "
                + "    AND ap.cod_uf = v1.cod_uni_feder(+) "
                + "    AND ap.cod_uf = v2.cod_uni_feder "
                + "    AND ap.cod_empresa = ? "
                + "    AND ap.vr_tabela < 999999 "
                + "    AND (ap.cod_nat_oper < 1000 OR ap.cod_nat_oper = 9000) "
                + "    AND NOT ap.cod_nat_oper IN (24,32,33,34,35,39,41,61,139,981,985,991) "
                + "    AND ap.situacao_ped <> 'S' "
                + "  ORDER BY AP.num_pedido ";

        try {
            PreparedStatement stmt = getOraclePreparedStatement(sql);
            stmt.setString(1, codEmpresa);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                toReturn = rs.getBigDecimal("val_tot_carteira").setScale(2, BigDecimal.ROUND_CEILING);
            }
            rs.close();
            stmt.close();
        } catch (SQLException ex) {
            ex.printStackTrace();
        }

        return toReturn;
    }

    public BigDecimal getValPedidoCarteira(String codEmpresa, int numPedido) throws ClassNotFoundException, FileNotFoundException, IOException {

        BigDecimal toReturn = new BigDecimal("0");

        String sql = " SELECT Decode(Sum(valor_tot_item),NULL,0,Sum(valor_tot_item)) AS val_ped_carteira "
                + "   FROM alb_carteira_ped "
                + "  WHERE cod_empresa = ? "
                + "    AND num_pedido = ? ";

        try {
            PreparedStatement stmt = getOraclePreparedStatement(sql);
            stmt.setString(1, codEmpresa);
            stmt.setInt(2, numPedido);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                toReturn = rs.getBigDecimal("val_ped_carteira").setScale(2, BigDecimal.ROUND_CEILING);
            }
            rs.close();
            stmt.close();
        } catch (SQLException ex) {
            ex.printStackTrace();
        }

        return toReturn;
    }

    public List<Pedido> getPedidosInternos(String codEmpresa) {
        List<Pedido> toReturn = new LinkedList<Pedido>();

        // Adicionado - vbignardi 17/09/2020.
        List<String> listRepres = sysVariaveis.getRepresFabrica();
        String represFabrica = String.join(", ", listRepres);

        // |--> #48158 - icorrea - 05/04/2019
        // | -- Adicionado tabela CIDADES e campos: P.COD_NAT_OPER, P.IES_FINALIDADE, CI.COD_UNI_FEDER
        String sql = " SELECT p.cod_empresa, p.num_pedido, c.cod_cliente, c.nom_cliente, p.cod_repres, mrp.prz_entrega AS prz_entrega_prod, "
                + "        pi.prz_entrega, p.cod_nat_oper, p.ies_finalidade, ci.cod_uni_feder "
                + "   FROM pedidos p, ped_itens pi, clientes c, alb_vs_alb_mrp_dem_grade mrp, cidades ci "
                + "  WHERE p.cod_empresa = pi.cod_empresa "
                + "    AND p.num_pedido = pi.num_pedido "
                + "    AND p.cod_cliente = c.cod_cliente "
                + "    AND c.cod_cidade = ci.cod_cidade "
                + "    AND p.cod_empresa = mrp.cod_empresa "
                + "    AND p.num_pedido = mrp.num_docum "
                + "    AND p.cod_empresa = ? "
                + "    AND pi.prz_entrega > SYSDATE - 60 " //Adicionado ppereira 14/09/2023 #55957
                + "    AND p.cod_repres IN (" + represFabrica + ")" // Adicionado - vbignardi 17/06/2020
                //+ "    AND (pi.qtd_pecas_solic - pi.qtd_pecas_atend - pi.qtd_pecas_cancel) > 0 " //modificado ppereira 14/09/2023 #55957
                + "    AND (pi.qtd_pecas_solic - pi.qtd_pecas_cancel) > 0 " //modificado ppereira 07-04-2024 #ZULLO e MAIKOM
                + "  GROUP BY p.cod_empresa, p.num_pedido, c.cod_cliente, c.nom_cliente, p.cod_repres, mrp.prz_entrega, pi.prz_entrega, "
                + "           p.cod_nat_oper, p.ies_finalidade, ci.cod_uni_feder "
                + "  ORDER BY pi.prz_entrega ASC ";

        try {
            PreparedStatement pstmt = getOraclePreparedStatement(sql);
            pstmt.setString(1, codEmpresa);
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                Pedido dtoSet = new Pedido();
                dtoSet.setCodEmpresa(rs.getString("cod_empresa"));
                dtoSet.setNumPedido(rs.getString("num_pedido"));
                dtoSet.setCliente(new Cliente(rs.getString("cod_cliente"), rs.getString("nom_cliente")));
                dtoSet.setRepresentante(new Representante(rs.getInt("cod_repres")));
                dtoSet.setPrzEntregaProd(new SimpleDateFormat("dd/MM/yyyy").format(rs.getDate("prz_entrega_prod")));
                dtoSet.setPrzEntrega(new SimpleDateFormat("dd/MM/yyyy").format(rs.getDate("prz_entrega")));
                dtoSet.setCodNatOper(rs.getString("cod_nat_oper"));
                dtoSet.setIesFinalidade(rs.getString("ies_finalidade"));
                dtoSet.setUnidFederativa(rs.getString("cod_uni_feder"));
                toReturn.add(dtoSet);
            }
            rs.close();
            pstmt.close();

        } catch (ClassNotFoundException ex) {
            toReturn = new LinkedList<Pedido>();
            Logger.getLogger(PedidoDAO.class.getName()).log(Level.SEVERE, null, ex);
        } catch (IOException ex) {
            toReturn = new LinkedList<Pedido>();
            Logger.getLogger(PedidoDAO.class.getName()).log(Level.SEVERE, null, ex);
        } catch (SQLException ex) {
            toReturn = new LinkedList<Pedido>();
            Logger.getLogger(PedidoDAO.class.getName()).log(Level.SEVERE, null, ex);
        }

        return toReturn;

    }

    public List<PedItensGrade> getItensPedInternos(String codEmpresa, int numPedido) {
        List<PedItensGrade> toReturn = new LinkedList<PedItensGrade>();

        // |--> #48158 - icorrea - 04/04/2019
        // | -- Adicionado campo PRE_UNIT
//        String sql = " SELECT cod_empresa, num_pedido, num_sequencia, cod_item, grade_1, grade_2, grade_3, grade_4, grade_5, descricao, "
//                + "        (qtd_pecas_solic - qtd_pecas_atend - qtd_pecas_cancel) AS qtd, (valor * 0.6) AS val_tab_40, prz_entrega, pre_unit "
//                + "   FROM alb_vs_ped_grade_relat "
//                + "  WHERE cod_empresa = ? "
//                + "    AND num_pedido = ? "
//                + "    AND (qtd_pecas_solic - qtd_pecas_atend - qtd_pecas_cancel) > 0 "
//                + "  ORDER BY cod_empresa, num_pedido, num_sequencia ";
        String sql = " SELECT p.cod_empresa, p.num_pedido, pi.num_sequencia, pi.cod_item, "
                + " Nvl(pig.cod_grade_1,' ') AS grade_1, "
                + " Nvl(pig.cod_grade_2,' ') AS grade_2, "
                + " Nvl(pig.cod_grade_3,' ') AS grade_3, "
                + " Nvl(pig.cod_grade_4,' ') AS grade_4, "
                + " Nvl(pig.cod_grade_5,' ') AS grade_5, "
                + "i.den_item AS descricao, (pi.qtd_pecas_solic - pi.qtd_pecas_cancel) AS qtd, \n"
                //+ "i.den_item AS descricao, (pi.qtd_pecas_solic - pi.qtd_pecas_atend - pi.qtd_pecas_cancel) AS qtd, \n"
                //+ " (vr_tabela * 0.6) AS val_tab_40,"
                + " num_list_preco,decode(SubStr(To_Char(p.num_list_preco),0,1),4,vr_tabela * 0.5,vr_tabela * 0.6)  AS val_tab_40,"
                + " prz_entrega, pre_unit  \n"
                + " FROM pedidos p, ped_itens pi, ped_itens_grade pig, alb_comis_controle ac, alb_comis_ctrl_itens aci, item i\n"
                + " WHERE p.cod_empresa = pi.cod_empresa \n"
                + " AND p.num_pedido = pi.num_pedido \n"
                + " AND pi.cod_empresa = pig.cod_empresa(+) \n"
                + " AND pi.num_pedido = pig.num_pedido(+) \n"
                + " AND pi.num_sequencia = pig.num_sequencia(+) \n"
                + " AND pi.cod_empresa = i.cod_empresa \n"
                + " AND pi.cod_item = i.cod_item \n"
                + " AND p.cod_empresa = ac.cod_empresa \n"
                + " AND p.num_pedido = ac.num_pedido \n"
                + " AND ac.versao_atual = 'S'\n"
                + " AND ac.cod_empresa = aci.cod_empresa\n"
                + " AND ac.num_pedido = aci.num_pedido\n"
                + " AND ac.num_versao = aci.num_versao\n"
                + " AND pi.cod_empresa = aci.cod_empresa \n"
                + " AND pi.num_pedido = aci.num_pedido \n"
                + " AND pi.num_sequencia = aci.num_sequencia "
                //+ " AND (pi.qtd_pecas_solic - pi.qtd_pecas_atend - pi.qtd_pecas_cancel) > 0 "
                + " AND p.cod_empresa = ? \n"
                + " AND p.num_pedido = ? ORDER BY cod_empresa, num_pedido, num_sequencia ";

        try {
            System.out.println(sql);
            PreparedStatement pstmt = getOraclePreparedStatement(sql);
            pstmt.setString(1, codEmpresa);
            pstmt.setInt(2, numPedido);
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                PedItensGrade dtoSet = new PedItensGrade();
                dtoSet.setCodEmpresa(rs.getString("cod_empresa"));
                dtoSet.setNumPedido(rs.getString("num_pedido"));
                dtoSet.setNumSequencia(rs.getInt("num_sequencia"));
                dtoSet.setCodItem(rs.getString("cod_item"));
                dtoSet.setCodGrade1(rs.getString("grade_1"));
                dtoSet.setCodGrade2(rs.getString("grade_2"));
                dtoSet.setCodGrade3(rs.getString("grade_3"));
                dtoSet.setCodGrade4(rs.getString("grade_4"));
                dtoSet.setCodGrade5(rs.getString("grade_5"));
                dtoSet.setDescItemGrade(rs.getString("descricao"));
                dtoSet.setQtdTotal(rs.getBigDecimal("qtd"));
                dtoSet.setValTabela(rs.getBigDecimal("val_tab_40"));
                dtoSet.setPrzEntrega(new SimpleDateFormat("dd/MM/yyyy").format(rs.getDate("prz_entrega")));
                dtoSet.setPreUnit(rs.getBigDecimal("pre_unit")); // -> #48158
                toReturn.add(dtoSet);
            }
            rs.close();
            pstmt.close();

        } catch (ClassNotFoundException ex) {
            toReturn = new LinkedList<PedItensGrade>();
            Logger.getLogger(PedidoDAO.class.getName()).log(Level.SEVERE, null, ex);
        } catch (IOException ex) {
            toReturn = new LinkedList<PedItensGrade>();
            Logger.getLogger(PedidoDAO.class.getName()).log(Level.SEVERE, null, ex);
        } catch (SQLException ex) {
            toReturn = new LinkedList<PedItensGrade>();
            Logger.getLogger(PedidoDAO.class.getName()).log(Level.SEVERE, null, ex);
        }

        return toReturn;

    }

    public AlbComisControle getPedidosControleComissao(int numPedido) {

        AlbComisControle toReturn = null;

        String sql = " SELECT p.cod_empresa, p.num_pedido, Nvl(c.cod_repres1,0) AS cod_repres1, "
                + "        Nvl(c.cod_repres2,0) AS cod_repres2, Nvl(c.cod_repres3,0) AS cod_repres3 "
                + "    FROM pedidos p, alb_comis_controle c "
                + "   WHERE p.cod_empresa = c.cod_empresa(+) "
                + "     AND p.num_pedido = c.num_pedido(+) "
                + "     AND (c.versao_atual IS NULL OR c.versao_atual = 'S') "
                + "     AND p.cod_empresa = ? "
                + "     AND p.num_pedido = ? ";

        try {

            PreparedStatement pstmt = DataBase.getOraclePreparedStatement(sql);
            pstmt.setString(1, sysVariaveis.getCodEmpresa());
            pstmt.setInt(2, numPedido);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                toReturn = new AlbComisControle();
                toReturn.setCodEmpresa(rs.getString("cod_empresa"));
                toReturn.setNumPedido(String.valueOf(rs.getInt("num_pedido")));
                toReturn.setRepresentante(new Representante(rs.getInt("cod_repres1")));
                toReturn.setRepresAdicional(new Representante(rs.getInt("cod_repres2")));
                toReturn.setCodRepres3(rs.getInt("cod_repres3"));
            }

            rs.close();
            pstmt.close();

        } catch (ClassNotFoundException ex) {
            toReturn = null;
            Logger.getLogger(PedidoDAO.class.getName()).log(Level.SEVERE, null, ex);
        } catch (IOException ex) {
            toReturn = null;
            Logger.getLogger(PedidoDAO.class.getName()).log(Level.SEVERE, null, ex);
        } catch (SQLException ex) {
            toReturn = null;
            Logger.getLogger(PedidoDAO.class.getName()).log(Level.SEVERE, null, ex);
        }

        return toReturn;

    }

    public PedidoAta getAlbPedidoAta(String numAta) {


        //SPLITA NUMERO DO ENDEREÇO
        String[] partes;
        String parte1 = "";
        String parte2 = "";
        if (numAta.toUpperCase().contains("/")) {
            partes = numAta.toUpperCase().split("/");
            parte1 = partes[0];
            parte2 = partes[1];
        } else {
            parte1 = "xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx";
            parte2 = "xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx";
        }        
        
        PedidoAta dtoPed = null;
        String sql = " SELECT cod_empresa, nro_ata, texto "
                + "   FROM alb_pedido_ata "
                + "  WHERE cod_empresa = ? "
                //  + "    AND nro_ata = ? ";
                + " AND UPPER(nro_ata) like '" + parte1 + "%' "
                + " AND ROWNUM = 1 ";
System.out.println("sql "+sql);
        try {
            PreparedStatement pstmt = DataBase.getOraclePreparedStatement(sql);
            pstmt.setString(1, sysVariaveis.getCodEmpresa());
            //pstmt.setString(2, numAta);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                dtoPed = new PedidoAta();
                dtoPed.setCodEmpresa(rs.getString("cod_empresa"));
                dtoPed.setNumAta(rs.getString("nro_ata"));
                dtoPed.setTexto(rs.getString("texto"));
            }
            rs.close();
            pstmt.close();
        } catch (ClassNotFoundException ex) {
            dtoPed = null;
            Logger.getLogger(PedidoDAO.class.getName()).log(Level.SEVERE, null, ex);
        } catch (IOException ex) {
            dtoPed = null;
            Logger.getLogger(PedidoDAO.class.getName()).log(Level.SEVERE, null, ex);
        } catch (SQLException ex) {
            dtoPed = null;
            Logger.getLogger(PedidoDAO.class.getName()).log(Level.SEVERE, null, ex);
        }

        return dtoPed;

    }

    public boolean inserirAlbPedidoAta(Connection con, String numAta, String Texto) {

        boolean toReturn;
        String insert = " INSERT INTO alb_pedido_ata "
                + "        (cod_empresa, nro_ata, texto) "
                + " VALUES (?, ?, ?) ";

        try {
            PreparedStatement pstmt = con.prepareStatement(insert);
            pstmt.setString(1, sysVariaveis.getCodEmpresa());
            pstmt.setString(2, numAta);
            pstmt.setString(3, Texto);
            toReturn = (pstmt.executeUpdate() == 1);
            pstmt.close();
        } catch (SQLException ex) {
            toReturn = false;
            Logger.getLogger(PedidoDAO.class.getName()).log(Level.SEVERE, null, ex);
        }

        return toReturn;
    }

    public boolean atualizarAlbPedidoAta(Connection con, String numAta, String Texto) {

        boolean toReturn;
        String update = " UPDATE alb_pedido_ata "
                + "    SET texto = ? "
                + "  WHERE cod_empresa = ? "
                + "    AND nro_ata = ? ";

        try {
            PreparedStatement pstmt = con.prepareStatement(update);
            pstmt.setString(1, Texto);
            pstmt.setString(2, sysVariaveis.getCodEmpresa());
            pstmt.setString(3, numAta);
            toReturn = (pstmt.executeUpdate() == 1);
            pstmt.close();
        } catch (SQLException ex) {
            toReturn = false;
            Logger.getLogger(PedidoDAO.class.getName()).log(Level.SEVERE, null, ex);
        }

        return toReturn;
    }

    public boolean excluirAlbPedidoAta(Connection con, String numAta) {

        boolean toReturn;
        String delete = " DELETE FROM alb_pedido_ata "
                + "  WHERE cod_empresa = ? "
                + "    AND nro_ata = ? ";

        try {
            PreparedStatement pstmt = con.prepareStatement(delete);
            pstmt.setString(1, sysVariaveis.getCodEmpresa());
            pstmt.setString(2, numAta);
            toReturn = (pstmt.executeUpdate() == 1);
            pstmt.close();
        } catch (SQLException ex) {
            toReturn = false;
            Logger.getLogger(PedidoDAO.class.getName()).log(Level.SEVERE, null, ex);
        }

        return toReturn;
    }

    public boolean isPedidoRevenda(int numPedido, String codCliente) {
        boolean toReturn = false;

        String sql = " SELECT p.cod_empresa, p.num_pedido, p.cod_cliente, r.desconto "
                + "   FROM pedidos p, alb_revenda_desc r "
                + "  WHERE p.cod_cliente = r.cod_cliente "
                + "    AND p.cod_empresa = ? "
                + "    AND p.num_pedido = ? "
                + "    AND p.ies_finalidade = 1 "
                + "    AND p.cod_cliente = RPad(?, 15) ";

        try {
            PreparedStatement pstmt = DataBase.getOraclePreparedStatement(sql);
            pstmt.setString(1, sysVariaveis.getCodEmpresa());
            pstmt.setInt(2, numPedido);
            pstmt.setString(3, codCliente);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                toReturn = true;
            }
            rs.close();
            pstmt.close();

        } catch (ClassNotFoundException ex) {
            toReturn = false;
            Logger.getLogger(PedidoDAO.class.getName()).log(Level.SEVERE, null, ex);
        } catch (IOException ex) {
            toReturn = false;
            Logger.getLogger(PedidoDAO.class.getName()).log(Level.SEVERE, null, ex);
        } catch (SQLException ex) {
            toReturn = false;
            Logger.getLogger(PedidoDAO.class.getName()).log(Level.SEVERE, null, ex);
        }

        return toReturn;
    }

    public List<PedItensGrade> getPedidosAmostraFV(int numPedIni, int numPedFim, int numPedido) {

        List<PedItensGrade> toReturn = new LinkedList<>();
        String sql = " SELECT FVI.COD_EMPRESA, FVI.NUM_PEDIDO, FVI.COD_ITEM, I.DEN_ITEM, "
                + "        NVL(FVIG.COD_GRADE_1, ' ') AS COD_GRADE_1, "
                + "        NVL(FVIG.COD_GRADE_2, ' ') AS COD_GRADE_2, "
                + "        NVL(FVIG.COD_GRADE_3, ' ') AS COD_GRADE_3, "
                + "        NVL(FVIG.COD_GRADE_4, ' ') AS COD_GRADE_4, "
                + "        NVL(FVIG.COD_GRADE_5, ' ') AS COD_GRADE_5, "
                + "        FVI.QTD_PECAS_SOLIC "
                + "  FROM  FVLECOM.LEC_PED_DIG_ITEM FVI, FVLECOM.LEC_PED_DIG_GRADE FVIG, "
                + "        LOGIX.ITEM I, LOGIX.ITEM_MAN IM "
                + "  WHERE FVI.COD_EMPRESA = I.COD_EMPRESA "
                + "  AND   FVI.COD_ITEM = I.COD_ITEM "
                + "  AND   I.COD_EMPRESA = IM.COD_EMPRESA "
                + "  AND   I.COD_ITEM = IM.COD_ITEM "
                + "  AND   FVI.COD_EMPRESA = FVIG.COD_EMPRESA(+) "
                + "  AND   FVI.NUM_PEDIDO = FVIG.NUM_PEDIDO(+) "
                + "  AND   FVI.NUM_SEQUENCIA = FVIG.NUM_SEQUENCIA(+) "
                + "  AND   IM.IES_PLANEJAMENTO <> 9 "
                + "  AND   FVI.COD_EMPRESA = ? "
                + "  AND   FVI.NUM_PEDIDO BETWEEN ? AND ? "
                + (numPedido > 0
                        ? "  AND   FVI.NUM_PEDIDO = ? " : "");

        try {

            PreparedStatement pstmt = DataBase.getOraclePreparedStatement(sql);
            int contParam = 1;
            pstmt.setString(contParam++, sysVariaveis.getCodEmpresa());
            pstmt.setInt(contParam++, numPedIni);
            pstmt.setInt(contParam++, numPedFim);
            if (numPedido > 0) {
                pstmt.setInt(contParam++, numPedido);
            }
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                PedItensGrade dtoSet = new PedItensGrade();
                dtoSet.setCodEmpresa(rs.getString("COD_EMPRESA"));
                dtoSet.setNumPedido(rs.getString("NUM_PEDIDO"));
                dtoSet.setCodItem(rs.getString("COD_ITEM").trim());
                dtoSet.setDescItem(rs.getString("DEN_ITEM").trim());
                dtoSet.setCodGrade1(rs.getString("COD_GRADE_1").trim());
                dtoSet.setCodGrade2(rs.getString("COD_GRADE_2").trim());
                dtoSet.setCodGrade3(rs.getString("COD_GRADE_3").trim());
                dtoSet.setCodGrade4(rs.getString("COD_GRADE_4").trim());
                dtoSet.setCodGrade5(rs.getString("COD_GRADE_5").trim());
                dtoSet.setQtdPecasSolic(rs.getBigDecimal("QTD_PECAS_SOLIC"));
                toReturn.add(dtoSet);
            }
            rs.close();
            pstmt.close();

        } catch (ClassNotFoundException ex) {
            toReturn.clear();
            Logger.getLogger(PedidoDAO.class.getName()).log(Level.SEVERE, null, ex);
        } catch (IOException ex) {
            toReturn.clear();
            Logger.getLogger(PedidoDAO.class.getName()).log(Level.SEVERE, null, ex);
        } catch (SQLException ex) {
            toReturn.clear();
            Logger.getLogger(PedidoDAO.class.getName()).log(Level.SEVERE, null, ex);
        }

        return toReturn;

    }

    public List<Pedido> listarRevendasPorCliente(Cliente cliente, int tipoFat) throws Exception {

        List<Pedido> pedidos = new LinkedList<>();
        PreparedStatement pStmt = null;
        ResultSet rs = null;
        String sql = " SELECT P.COD_EMPRESA, P.NUM_PEDIDO, COD_CLIENTE, DAT_EMIS_REPRES, COD_NAT_OPER, "
                + "           IES_FINALIDADE, IES_FRETE, COD_CND_PGTO, IES_TIP_ENTREGA, IES_SIT_PEDIDO, DAT_PEDIDO, "
                + "           NUM_LIST_PRECO, COD_REPRES, COD_REPRES_ADIC "
                + "    FROM   LOGIX.PEDIDOS P, LOGIX.PED_ITENS PI "
                + "    WHERE  P.COD_EMPRESA = PI.COD_EMPRESA "
                + "    AND    P.NUM_PEDIDO = PI.NUM_PEDIDO "
                + "    AND    P.COD_EMPRESA = ? "
                + "    AND    P.IES_FINALIDADE = ? "
                + "    AND    P.COD_CLIENTE = RPAD(?, 15) ";

        if (tipoFat == NAO_FATURADOS) {
            sql += " AND (QTD_PECAS_SOLIC - QTD_PECAS_ATEND - QTD_PECAS_CANCEL) > 0 ";
        } else if (tipoFat == FATURADOS) {
            sql += " AND (QTD_PECAS_SOLIC - QTD_PECAS_ATEND - QTD_PECAS_CANCEL) = 0 ";
        }

        sql += " GROUP BY P.COD_EMPRESA, P.NUM_PEDIDO, COD_CLIENTE, DAT_EMIS_REPRES, COD_NAT_OPER, "
                + "               IES_FINALIDADE, IES_FRETE, COD_CND_PGTO, IES_TIP_ENTREGA, IES_SIT_PEDIDO, DAT_PEDIDO, "
                + "               NUM_LIST_PRECO, COD_REPRES, COD_REPRES_ADIC ";

        try {
            pStmt = DataBase.getOraclePreparedStatement(sql);
            pStmt.setString(1, sysVariaveis.getCodEmpresa());
            pStmt.setInt(2, TiposVenda.REVENDA.getFinalidade());
            pStmt.setString(3, cliente.getCodCliente());
            rs = pStmt.executeQuery();
            while (rs.next()) {
                Pedido pedido = new Pedido();
                pedido.setCodEmpresa(rs.getString("COD_EMPRESA"));
                pedido.setNumPedido(rs.getString("NUM_PEDIDO"));
                pedido.setCliente(new Cliente(rs.getString("COD_CLIENTE")));
                pedido.setDatEmisRepres(rs.getString("DAT_EMIS_REPRES"));
                pedido.setCodNatOper(rs.getString("COD_NAT_OPER"));
                pedido.setIesFinalidade(rs.getString("IES_FINALIDADE"));
                pedido.setIesFrete(rs.getString("IES_FRETE"));
                pedido.setCodCndPgto(rs.getString("COD_CND_PGTO"));
                pedido.setIesTipEntrega(rs.getString("IES_TIP_ENTREGA"));
                pedido.setIesSitPedido(rs.getString("IES_SIT_PEDIDO"));
                pedido.setDatPedido(rs.getString("DAT_PEDIDO"));
                pedido.setNumListPreco(rs.getInt("NUM_LIST_PRECO"));
                pedido.setRepresentante(new Representante(rs.getInt("COD_REPRES")));
                pedido.setRepresAdicional(new Representante(rs.getInt("COD_REPRES_ADIC")));
                pedidos.add(pedido);
            }
        } catch (ClassNotFoundException | IOException | SQLException ex) {
            Logger.getLogger(PedidoDAO.class.getName()).log(Level.SEVERE, null, ex);
            throw new Exception("Erro ao buscar dados do pedido!");
        } finally {
            if (pStmt != null) {
                pStmt.close();
            }
            if (rs != null) {
                rs.close();
            }
        }

        return pedidos;

    }

    public Pedido getPedidoBatch(int numPedido) throws ClassNotFoundException, IOException, SQLException {
        Pedido pedidoBatch = new Pedido();
        String sql = " SELECT * FROM LOGIX.PEDIDO_DIG_MEST "
                + "    WHERE  COD_EMPRESA = ?"
                + "    AND    NUM_PEDIDO = ? ";
        PreparedStatement pStmt = null;
        ResultSet rs = null;
        try {
            pStmt = DataBase.getOraclePreparedStatement(sql);
            pStmt.setString(1, sysVariaveis.getCodEmpresa());
            pStmt.setInt(2, numPedido);
            rs = pStmt.executeQuery();
            if (rs.next()) {
                pedidoBatch.setCodEmpresa(rs.getString("cod_empresa"));
                pedidoBatch.setNumPedido(rs.getString("num_pedido"));
            }
        } catch (ClassNotFoundException | IOException | SQLException ex) {
            Logger.getLogger(PedidoDAO.class.getName()).log(Level.SEVERE, null, ex);
            throw ex;
        } finally {
            if (rs != null) {
                rs.close();
            }
            if (pStmt != null) {
                pStmt.close();
            }
        }
        return pedidoBatch;
    }

    public Date getdataFreteDiasUtil(Date data_pedido, int prazo, String operacao) throws ClassNotFoundException, IOException, SQLException {
        Date retorno = null;

        String sql = "select dt from ( \n"
                + "  select dt, to_char(dt,'DY', 'nls_language=''BRAZILIAN PORTUGUESE'''), rownum rn \n"
                + "  from ( \n"
                + "    select trunc(To_Date( ? )) " + operacao + " level dt \n"
                + "    from dual \n"
                + "    connect by level <= 365) x \n"
                + "  where to_char(dt,'DY', 'nls_language=''BRAZILIAN PORTUGUESE''') NOT IN ('SÁB','DOM') \n"
                + "  --and DT NOT IN (SELECT FERI_DATA FROM DA_FERIADO) \n"
                + "  order by dt asc) \n"
                + "where rn = ? ";

        PreparedStatement pStmt = null;
        ResultSet rs = null;
        try {
            pStmt = DataBase.getOraclePreparedStatement(sql);
            pStmt.setDate(1, new java.sql.Date(data_pedido.getTime()));
            pStmt.setInt(2, prazo);
            rs = pStmt.executeQuery();
            if (rs.next()) {
                retorno = rs.getDate("dt");
            }
        } catch (ClassNotFoundException | IOException | SQLException ex) {
            Logger.getLogger(PedidoDAO.class.getName()).log(Level.SEVERE, null, ex);
            throw ex;
        } finally {
            if (rs != null) {
                rs.close();
            }
            if (pStmt != null) {
                pStmt.close();
            }
        }
        return retorno;

    }

    public int getPrazofrete(String numPedido) {
        int valor = 0;
        try {

//            String sql =
//                    " SELECT cod_empresa,uf,cod_cidade,prazo \n" +
//                    "FROM alb_prz_frete_uf \n" +
//                    "WHERE uf = (SELECT SubStr(c.cod_cidade,0,2) AS cod_cidade FROM pedidos p, clientes c WHERE p.num_pedido = ? AND p.cod_cliente = c.cod_cliente) ";
            String sql = "(SELECT Decode(  \n"
                    + "(SELECT Count(*) FROM alb_prz_frete_pedido WHERE num_pedido = ? ),1,  \n"
                    + "(SELECT prazo FROM alb_prz_frete_pedido WHERE num_pedido = ? ),  \n"
                    + "(SELECT prazo FROM alb_prz_frete_uf WHERE uf = (SELECT SubStr(c.cod_cidade,0,2) AS cod_cidade \n"
                    + "FROM pedidos p, clientes c WHERE p.num_pedido = ? AND p.cod_cliente = c.cod_cliente))) AS prazo FROM dual)";

            PreparedStatement stmt = getOraclePreparedStatement(sql);
            stmt.setString(1, numPedido);
            stmt.setString(2, numPedido);
            stmt.setString(3, numPedido);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                valor = rs.getInt("prazo");
            }
            rs.close();
            stmt.close();

        } catch (SQLException ex) {
            Logger.getLogger(PedidoDAO.class.getName()).log(Level.SEVERE, null, ex);
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(PedidoDAO.class.getName()).log(Level.SEVERE, null, ex);
        } catch (IOException ex) {
            Logger.getLogger(PedidoDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
        return valor;
    }

    public String getDataPedido(int numPedido) throws ClassNotFoundException, IOException, FileNotFoundException, SQLException {
        String retorno = "";
        String sql = "SELECT nvl(To_Char(dat_pedido,'dd/mm/yyyy'),' ') AS dat_pedido FROM pedidos WHERE num_pedido = ? ";

        PreparedStatement stmt = getOraclePreparedStatement(sql);
        stmt.setInt(1, numPedido);
        ResultSet rs = stmt.executeQuery();
        if (rs.next()) {
            retorno = rs.getString("dat_pedido");
        }
        rs.close();
        stmt.close();
        return retorno;

    }

}
