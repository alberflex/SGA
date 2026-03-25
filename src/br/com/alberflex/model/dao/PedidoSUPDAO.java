/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package br.com.alberflex.model.dao;

import API.sysVariaveis;
import br.com.alberflex.dba.DataBase;
import br.com.alberflex.model.dto.AlbContReceb;
import br.com.alberflex.model.dto.Item;
import br.com.alberflex.model.dto.ItemMan;
import br.com.alberflex.model.dto.Moeda;
import br.com.alberflex.model.dto.OrdemSup;
import br.com.alberflex.model.dto.PedidoSup;
import br.com.alberflex.model.dto.SupParOC;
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
import java.util.Observable;
import java.util.Observer;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;
import util.Data;

/**
 *
 * @author azullo
 */
public class PedidoSUPDAO extends Observable implements Runnable {

    OrdemSupDAO ordemSupDAO = new OrdemSupDAO();
    Date dataIni;
    Date dataFim;
    BigDecimal tol;
    /*boolean  pedManutencao;*/
    boolean pedOutros;
    int tipoDespesa;
    boolean selManInd;
    boolean selManFro;
    boolean selRefeit;
    boolean selMontagem;
    boolean selDemais;
    boolean selBenef;

    public PedidoSUPDAO() {
    }

    public PedidoSUPDAO(Observer obs,
            Date dataIni,
            Date dataFim,
            BigDecimal tol,
            boolean selManInd,
            boolean selManFro,
            boolean selRefeit,
            boolean selMontagem,
            boolean selDemais,
            boolean selBenef) {

        addObserver(obs);
        this.dataIni = dataIni;
        this.dataFim = dataFim;
        this.tol = tol;
        this.selManInd = selManInd;
        this.selManFro = selManFro;
        this.selRefeit = selRefeit;
        this.selMontagem = selMontagem;
        this.selDemais = selDemais;
        this.selBenef = selBenef;

    }

    @Override
    public void run() {
        notifyObservers(getPedidosParaAprovar());
        setChanged();
    }

    private List<PedidoSup> getPedidosParaAprovar() {
        List<PedidoSup> retAprovPedSup = new LinkedList<PedidoSup>();
        List<PedidoSup> lstTemp = new LinkedList<PedidoSup>();
        notifyObservers(0);
        setChanged();
        notifyObservers(1);
        setChanged();
        int qtdTotal = this.getQtdPedidosAprov("usuario_nivel_aut");
        int qtdTemp = qtdTotal;
        qtdTotal += this.getQtdPedidosAprov("alb_usuario_nivel_aut");

        if (qtdTemp > 0) {
            retAprovPedSup = this.listarPedidosAprov("usuario_nivel_aut", 0, qtdTotal, false);
        }
        lstTemp = this.listarPedidosAprov("alb_usuario_nivel_aut", qtdTemp, qtdTotal, true);

        if (retAprovPedSup.isEmpty() && lstTemp.size() > 0) {
            retAprovPedSup = lstTemp;
        } else {
            for (int i = 0; i < lstTemp.size(); i++) {
                PedidoSup dtoA = lstTemp.get(i);
                boolean encontrado = false;
                for (int j = 0; j < retAprovPedSup.size() && !encontrado; j++) {
                    PedidoSup dtoB = retAprovPedSup.get(j);
                    if (dtoA.getCodEmpresa().equals(dtoB.getCodEmpresa()) && dtoA.getNumPedido() == dtoB.getNumPedido()) {
                        encontrado = true;
                    }
                }
                if (!encontrado) {
                    retAprovPedSup.add(lstTemp.get(i));
                }
            }
        }

        return retAprovPedSup;
    }

    public List<PedidoSup> getVersoesPedido(int pedido, Date dataIni, Date dataFim, BigDecimal tol) {
        List<PedidoSup> retAprovPedSup = new LinkedList<PedidoSup>();

        String sql = "SELECT * FROM aprov_ped_sup a, pedido_sup p, comprador c, fornecedor f, cond_pgto_cap cp "
                + " WHERE a.cod_empresa = p.cod_empresa "
                + " AND  a.num_pedido = p.num_pedido "
                + " AND  a.num_versao_pedido = p.num_versao "
                + " and p.cod_empresa = ? "
                + " and p.num_pedido = ? "
                + " AND p.cod_empresa = c.cod_empresa"
                + " AND p.cod_comprador = c.cod_comprador"
                + " AND p.cod_fornecedor = f.cod_fornecedor"
                + " AND p.cnd_pgto = cp.cnd_pgto"
                + " AND p.ies_situa_ped NOT IN ('C', 'L') "
                + " ORDER BY a.num_versao_pedido desc";
        try {
            PreparedStatement stmt = DataBase.getOraclePreparedStatement(sql);
            stmt.setString(1, sysVariaveis.getCodEmpresa());
            stmt.setInt(2, pedido);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                PedidoSup ped = new PedidoSup();
                ped.setCodEmpresa(rs.getString("cod_empresa"));
                ped.setNumPedido(rs.getInt("num_pedido"));
                ped.setNumVersaoPedido(rs.getInt("num_versao_pedido"));
                ped.setCondPgtoPedido(rs.getInt("cnd_pgto"));
                ped.setCodFornecedorPedido(rs.getString("cod_fornecedor"));
                ped.setCodCompPedido(rs.getInt("cod_comprador"));
                ped.setDescCompPedido(rs.getString("nom_comprador"));
                ped.setDataEmisPedido(rs.getDate("dat_emis"));
                ped.setCodModEmbarque(rs.getInt("cod_mod_embar"));
                ped.setCodFornecedorPedido(rs.getString("cod_fornecedor"));
                ped.setRazaoSocialFornec(rs.getString("raz_social"));
                ped.setDescPgtoPedido(rs.getString("des_cnd_pgto"));
                ped.setTotalPedido(rs.getBigDecimal("val_tot_ped"));
                ped.setNomAprovador(rs.getString("nom_usuario_aprov"));
                ped.setDatAprovacao(rs.getDate("dat_aprovacao"));
                ped.setCodMoeda(rs.getInt("cod_moeda"));

                ped.setCodNivelAutorid(rs.getString("cod_nivel_autorid"));
                ped.setNumVersaoGrade(rs.getInt("num_versao_grade"));

                ped.setItens(ordemSupDAO.getOrdensCompra(ped, dataIni, dataFim, tol));
                retAprovPedSup.add(ped);
            }
            rs.close();
            stmt.close();
        } catch (Exception ex) {
            ex.printStackTrace();
        }

        return retAprovPedSup;
    }

    /**
     *
     */
    public BigDecimal mediaCompraFornecedor(String codFornecedor, String dataIni, String dataFim) {
        BigDecimal media = BigDecimal.ZERO;
        String sql = "SELECT Sum(qtd_recebida * pre_unit_oc) as soma"
                + " FROM   ORDEM_SUP O "
                + " WHERE O.COD_EMPRESA = ? "
                + " AND O.COD_FORNECEDOR = ? "
                + " AND O.IES_VERSAO_ATUAL= 'S' "
                + " AND O.DAT_EMIS BETWEEN ? AND ? "
                + " AND O.IES_SITUA_OC IN ('L','R') ";

        try {
            PreparedStatement stmt = DataBase.getOraclePreparedStatement(sql);

            stmt.setString(1, sysVariaveis.getCodEmpresa());
            stmt.setString(2, codFornecedor);
            stmt.setString(3, dataIni);
            stmt.setString(4, dataFim);

            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                PedidoSup media_fornec = new PedidoSup();

                String[] auxIni = dataIni.split("/");
                int diaIni = Integer.parseInt(auxIni[0]);
                int mesIni = Integer.parseInt(auxIni[1]);
                int anoIni = Integer.parseInt(auxIni[2]);

                String[] auxFim = dataFim.split("/");
                int diaFim = Integer.parseInt(auxFim[0]);
                int mesFim = Integer.parseInt(auxFim[1]);
                int anoFim = Integer.parseInt(auxFim[2]);

                Date data1 = new Date(anoIni, mesIni, diaIni);
                Date data2 = new Date(anoFim, mesFim, diaFim);

                long dif = (data2.getTime() - data1.getTime()) / (24 * 60 * 60 * 1000);
                /*       
                 if(rs.getBigDecimal("soma").compareTo(BigDecimal.ZERO) != 0){
                 media = rs.getBigDecimal("soma").divide(new BigDecimal(dif),6, RoundingMode.HALF_UP).multiply(new BigDecimal(30));  
                 media_fornec.setMediaFornecedor(media);
                 }
                 else{
                 media = BigDecimal.ZERO;
                 }
                 */

            }
            rs.close();
            stmt.close();
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(PedidoSUPDAO.class.getName()).log(Level.SEVERE, null, ex);
        } catch (FileNotFoundException ex) {
            Logger.getLogger(PedidoSUPDAO.class.getName()).log(Level.SEVERE, null, ex);
        } catch (IOException ex) {
            Logger.getLogger(PedidoSUPDAO.class.getName()).log(Level.SEVERE, null, ex);
        } catch (SQLException ex) {
            Logger.getLogger(PedidoSUPDAO.class.getName()).log(Level.SEVERE, null, ex);
        }

        return media;
    }

    public BigDecimal getMediaCompraMensal(String codEmpresa, String codItem, Date dataIni, Date dataFim) {
        BigDecimal media = BigDecimal.ZERO;

        String sql = "SELECT decode(Sum(qtd_solic),null,0,Sum(qtd_solic)) as qtd "
                + "FROM   ORDEM_SUP O, PEDIDO_SUP P "
                + "WHERE O.COD_EMPRESA = ? "
                + "AND  O.COD_ITEM = RPAD(?,15) "
                + "AND O.IES_VERSAO_ATUAL='S' "
                + "AND O.COD_EMPRESA=P.COD_EMPRESA "
                + "AND O.NUM_PEDIDO=P.NUM_PEDIDO "
                + "AND P.DAT_EMIS >= ? "
                + "AND P.DAT_EMIS <= ? "
                + "AND O.IES_SITUA_OC in ('L','R')"
                + "AND P.IES_SITUA_PED in ('L','R') "
                + "AND P.IES_VERSAO_ATUAL='S'";

        try {
            PreparedStatement stmt = DataBase.getOraclePreparedStatement(sql);

            stmt.setString(1, codEmpresa);
            stmt.setString(2, codItem);
            stmt.setDate(3, (new Data()).getDate2SQLDate(dataIni));
            stmt.setDate(4, (new Data()).getDate2SQLDate(dataFim));

            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                long dif = (dataFim.getTime() - dataIni.getTime()) / (24 * 60 * 60 * 1000);

                if (rs.getBigDecimal("qtd").compareTo(BigDecimal.ZERO) > 0) {
                    media = (rs.getBigDecimal("qtd").multiply(new BigDecimal(30))).divide(new BigDecimal(dif), 6, RoundingMode.HALF_UP);
                }
            }
            rs.close();
            stmt.close();
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(PedidoSUPDAO.class.getName()).log(Level.SEVERE, null, ex);
        } catch (FileNotFoundException ex) {
            Logger.getLogger(PedidoSUPDAO.class.getName()).log(Level.SEVERE, null, ex);
        } catch (IOException ex) {
            Logger.getLogger(PedidoSUPDAO.class.getName()).log(Level.SEVERE, null, ex);
        } catch (SQLException ex) {
            Logger.getLogger(PedidoSUPDAO.class.getName()).log(Level.SEVERE, null, ex);
        }

        return media;
    }

    public List<PedidoSup> getListaEstoques(String codItem) {
        List<PedidoSup> retSaldo = new LinkedList<PedidoSup>();
        BigDecimal vrTotal = BigDecimal.ZERO;
        String sql = " SELECT cod_local, qtd_saldo FROM estoque_lote "
                + " WHERE cod_empresa = ? "
                + " AND cod_item = ? ";
        try {
            PreparedStatement stmt = DataBase.getOraclePreparedStatement(sql);
            stmt.setString(1, sysVariaveis.getCodEmpresa());
            stmt.setString(2, codItem);

            ResultSet rs = stmt.executeQuery();
            PedidoSup saldo_estoque;
            while (rs.next()) {

                saldo_estoque = new PedidoSup();

                saldo_estoque.setCodLocalEstoque(rs.getString("cod_local"));
                saldo_estoque.setSaldoEstoque(rs.getBigDecimal("qtd_saldo"));
                vrTotal = vrTotal.add(rs.getBigDecimal("qtd_saldo"));

                retSaldo.add(saldo_estoque);
            }

            rs.close();
            stmt.close();

            saldo_estoque = new PedidoSup();
            saldo_estoque.setCodLocalEstoque("TOTAL");
            saldo_estoque.setSaldoEstoque(vrTotal);
            retSaldo.add(saldo_estoque);

        } catch (Exception ex) {
            ex.printStackTrace();
        }

        return retSaldo;
    }

    public List<PedidoSup> getNecessidades(String codItem) {
        List<PedidoSup> retNecessidades = new LinkedList<PedidoSup>();
        String sql = " SELECT Sum(qtd_necessaria - qtd_saida) AS qtd, month(dat_neces) AS mes, Year(dat_neces)  AS ano"
                + " FROM   necessidades "
                + " WHERE  COD_EMPRESA = ? "
                + " AND (IES_SITUA='0' OR IES_SITUA='1' OR IES_SITUA='2' OR IES_SITUA='3' OR IES_SITUA='4') "
                + " AND cod_item_pai != 'CONSOLIDACAO' "
                + " AND cod_item_pai != 'SEGURANCA' "
                + " AND COD_ITEM = ? "
                + " and (qtd_necessaria - qtd_saida)  > 0"
                + " GROUP BY MONTH(dat_neces), Year(dat_neces) "
                + " order by Year(dat_neces), MONTH(dat_neces) ";
        try {
            PreparedStatement stmt = DataBase.getOraclePreparedStatement(sql);
            stmt.setString(1, sysVariaveis.getCodEmpresa());
            stmt.setString(2, codItem);

            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {

                PedidoSup necessidade = new PedidoSup();

                necessidade.setQtdNecessaria(rs.getBigDecimal("qtd"));
                necessidade.setMesNecessidade(rs.getInt("mes"));
                necessidade.setAnoNecessidade(rs.getInt("ano"));

                retNecessidades.add(necessidade);
            }
            rs.close();
            stmt.close();
        } catch (Exception ex) {
            ex.printStackTrace();
        }

        return retNecessidades;
    }

    public void aprovaPedido(int numPedido,
            int numVersao,
            boolean selManInd,
            boolean selManFro,
            boolean selMontagem,
            boolean selRefeit,
            boolean selDemais,
            boolean selBenef) throws SQLException, ClassNotFoundException, FileNotFoundException, IOException {

        this.selManInd = selManInd;
        this.selManFro = selManFro;
        this.selRefeit = selRefeit;
        this.selMontagem = selMontagem;
        this.selDemais = selDemais;
        this.selBenef = selBenef;

        List<PedidoSup> NivelAutoridPed = new LinkedList<PedidoSup>();
        PedidoSup ped = new PedidoSup();

        String sql;
        int ctrl;
        boolean ok = false;
        String erro = "";
        PreparedStatement stmt;
        Connection con = DataBase.getOracleConnection(sysVariaveis.getSID());
        con.setAutoCommit(false);

        try {
            sql = " UPDATE pedido_sup SET IES_SITUA_PED = 'R' "
                    + " WHERE cod_empresa = ? "
                    + " AND num_pedido = ? "
                    + " AND num_versao = ? "
                    + " AND ies_versao_atual = 'S' ";

            stmt = con.prepareStatement(sql);

            stmt.setString(1, sysVariaveis.getCodEmpresa());
            stmt.setInt(2, numPedido);
            stmt.setInt(3, numVersao);
            ctrl = stmt.executeUpdate();
            stmt.close();

            // carrega o cód. nível de autoridade do pedido
            NivelAutoridPed.clear();
            NivelAutoridPed = getNivelAutoridade(numPedido);

            String PedDemais = "01";
            String PedManutFro = "02";
            String PedManutInd = "03";
            String PedMont = "04";
            String PedRef = "05";
            String PedBenef = "06";

            //verifica se o usuário tem permissão para aprovar o pedido
            for (int i = 0; i < NivelAutoridPed.size(); i++) {
                if (sysVariaveis.getUserGrant("APROVDEMAISPED", "I")) {
                    if (PedDemais.equals(NivelAutoridPed.get(i).getAprovCodNivelAutorid())
                            && NivelAutoridPed.get(i).getAprovPermissao().equals("S")) {
                        ok = true;
                    }
                }
                if (sysVariaveis.getUserGrant("APROVPEDFROTA", "I")) {
                    if (PedManutFro.equals(NivelAutoridPed.get(i).getAprovCodNivelAutorid())
                            && NivelAutoridPed.get(i).getAprovPermissao().equals("S")) {
                        ok = true;
                    }
                }
                if (sysVariaveis.getUserGrant("APROVPEDIND", "I")) {
                    if (PedManutInd.equals(NivelAutoridPed.get(i).getAprovCodNivelAutorid())
                            && NivelAutoridPed.get(i).getAprovPermissao().equals("S")) {
                        ok = true;
                    }
                }
                if (sysVariaveis.getUserGrant("APROVPEDMONT", "I")) {
                    if (PedMont.equals(NivelAutoridPed.get(i).getAprovCodNivelAutorid())
                            && NivelAutoridPed.get(i).getAprovPermissao().equals("S")) {
                        ok = true;
                    }
                }
                if (sysVariaveis.getUserGrant("APROVPEDREFE", "I")) {
                    if (PedRef.equals(NivelAutoridPed.get(i).getAprovCodNivelAutorid())
                            && NivelAutoridPed.get(i).getAprovPermissao().equals("S")) {
                        ok = true;
                    }
                }
                if (sysVariaveis.getUserGrant("APROVPEDBENEF", "I")) {
                    if (PedBenef.equals(NivelAutoridPed.get(i).getAprovCodNivelAutorid())
                            && NivelAutoridPed.get(i).getAprovPermissao().equals("S")) {
                        ok = true;
                    }
                }
                if (NivelAutoridPed.get(i).getAprovPermissao().equals("N")) {
                    erro += NivelAutoridPed.get(i).getAprovCodNivelAutorid() + " - " + getDesNivAutorid(NivelAutoridPed.get(i).getAprovCodNivelAutorid()) + "\n";
                    ok = false;
                }
            }

            if (!erro.isEmpty()) {
                ok = false;
            }

            if (ok) {
                if (ctrl == 1) {
                    ctrl = 0;
                    sql = " UPDATE aprov_ped_sup "
                            + "SET nom_usuario_aprov = ?, "
                            + "dat_aprovacao = sysdate, "
                            + "hor_aprovacao = TO_CHAR(SYSDATE, 'HH24:MI') "
                            + " WHERE cod_empresa = ? "
                            //  + " --AND cod_nivel_autorid = ? "
                            + " AND num_pedido = ? "
                            + " AND num_versao_pedido = ? ";

                    stmt = con.prepareStatement(sql);
                    stmt.setString(1, sysVariaveis.getUser());
                    stmt.setString(2, sysVariaveis.getCodEmpresa());
                    //      stmt.setString(3, CodNivAutorid);
                    stmt.setInt(3, numPedido);
                    stmt.setInt(4, numVersao);
                    ctrl = stmt.executeUpdate();
                    stmt.close();

                    OrdemSupDAO os = new OrdemSupDAO();

                    //////// Alterado em 27/05/2019 - icorrea/azullo
                    //// Alterado a lógica em 23/08/2017 - icorrea
                    //if (ctrl <= 0 || !os.aprovaOrdemSup(con, numPedido, numVersao)){
                    //    JOptionPane.showMessageDialog(null, "Erro ao tentar aprovar pedido " + numPedido + ".");
                    //    con.rollback();
                    //    ok = false;
                    //}
                    if (ctrl <= 0) {
                        JOptionPane.showMessageDialog(null, "Erro ao tentar aprovar pedido " + numPedido + ".");
                        con.rollback();
                        ok = false;
                    } else {
                        if (!os.aprovaOrdemSup(con, numPedido, numVersao)) {
                            JOptionPane.showMessageDialog(null, "Erro ao alterar status da ordem.");
                            con.rollback();
                            ok = false;
                        }
                    }
                    /*if (ctrl > 0 && os.aprovaOrdemSup(con, numPedido, numVersao)) {
                        con.commit();
                    } else {
                        JOptionPane.showMessageDialog(null, "Erro ao tentar aprovar pedido " + numPedido + ".");
                        con.rollback();
                    }*/

                } else {
                    JOptionPane.showMessageDialog(null, "Erro ao tentar aprovar pedido " + numPedido + ".");
                    con.rollback();
                    ok = false;
                }
            } else {
                JOptionPane.showMessageDialog(null, "Para aprovar o pedido " + numPedido + ", o usuário precisa de permissão no(s) seguinte(s) grupo(s): \n" + erro);
                con.rollback();
                ok = false;
            }

            if (ok) {
                con.commit();
                con.setAutoCommit(true);
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Erro ao tentar aprovar pedido " + numPedido + ".");
            con.rollback();
            e.printStackTrace();
        }
    }

    private List<PedidoSup> getNivelAutoridade(int numPedido) {
        List<PedidoSup> NivelAutoridPed = new LinkedList<PedidoSup>();

        // lista o cod_nivel_autorid de acordo com o pedido selecionado
        String sql = " SELECT DISTINCT a.num_pedido, "
                + "                 a.cod_nivel_autorid "
                + "            FROM aprov_ped_sup a, "
                + "                 pedido_sup p "
                + "           WHERE a.cod_empresa = ? "
                + "             AND a.cod_empresa = p.cod_empresa "
                + "             AND a.num_pedido = p.num_pedido "
                + "             AND p.ies_versao_atual = 'S' "
                + "             AND a.num_versao_pedido = p.num_versao "
                + "             AND a.nom_usuario_aprov IS NULL "
                + "             AND a.num_pedido = ? ";

        try {
            PreparedStatement stmt = DataBase.getOraclePreparedStatement(sql);
            stmt.setString(1, sysVariaveis.getCodEmpresa());
            stmt.setInt(2, numPedido);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                PedidoSup ped = new PedidoSup();
                ped.setAprovNumPedido(rs.getInt("num_pedido"));
                ped.setAprovCodNivelAutorid(rs.getString("cod_nivel_autorid"));
                ped.setAprovPermissao(getUsuNivelAut(rs.getString("cod_nivel_autorid")));
                NivelAutoridPed.add(ped);
            }

            rs.close();
            stmt.close();

        } catch (Exception ex) {
            ex.printStackTrace();
        }

        return NivelAutoridPed;

    }

    private String getUsuNivelAut(String codNivAutorid) {

        // verifica se o usuário tem no LOGIX permissão para aprovar o pedido de acordo com o nível de autoridade
        String toReturn = "";
        boolean okReg = false;
        String sql = " SELECT cod_nivel_autorid FROM usuario_nivel_aut "
                + "   WHERE cod_empresa = ? "
                + "   AND ies_versao_atual = rpad('S',10) "
                + "   AND nom_usuario = rpad(?,8) "
                + "   AND cod_nivel_autorid = ? ";

        try {
            PreparedStatement stmt = DataBase.getOraclePreparedStatement(sql);
            stmt.setString(1, sysVariaveis.getCodEmpresa());
            stmt.setString(2, sysVariaveis.getUser());
            stmt.setString(3, codNivAutorid);

            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                toReturn = "S";
                okReg = true;
            }
            if (!okReg) {
                toReturn = "N";
            }

            rs.close();
            stmt.close();

        } catch (Exception ex) {
            ex.printStackTrace();
        }

        return toReturn;
    }

    public boolean getGradeAprovacao(int numVersaoGrade) {
        boolean toReturn = false;

        String sql = " SELECT * FROM grade_aprov_pc WHERE cod_empresa = ? "
                + " AND num_versao = ? "
                + " AND ies_situa_grade = 'L' "
                + " AND cod_tip_desp_ini <= ? "
                + " AND cod_tip_desp_fim >= ? "
                + " AND val_lim_inferior <= ? "
                + " AND val_lim_superior >= ? ";

        try {
            OrdemSup os = new OrdemSup();
            PedidoSup ped = new PedidoSup();
            PreparedStatement stmt = DataBase.getOraclePreparedStatement(sql);
            stmt.setString(1, sysVariaveis.getCodEmpresa());
            stmt.setInt(2, numVersaoGrade);
            stmt.setInt(3, os.getCodTipDespesa());
            stmt.setInt(4, os.getCodTipDespesa());
            stmt.setBigDecimal(3, os.getPreUnitOc());
            stmt.setBigDecimal(4, os.getPreUnitOc());

            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                toReturn = true;
            }

            rs.close();
            stmt.close();

        } catch (Exception ex) {
            ex.printStackTrace();
        }

        return toReturn;
    }

    public BigDecimal getQtdSaldo(String codEmpresa, String codItem) {
        BigDecimal qtd = BigDecimal.ZERO;

        try {
            String sql = "SELECT Decode(Sum(O.QTD_SOLIC - O.QTD_RECEBIDA), NULL, 0, Sum(O.QTD_SOLIC - O.QTD_RECEBIDA)) AS QTD "
                    + "FROM PEDIDO_SUP P, ORDEM_SUP O "
                    + "WHERE O.COD_EMPRESA = O.COD_EMPRESA "
                    + "AND P.NUM_PEDIDO=O.NUM_PEDIDO "
                    + "AND P.NUM_VERSAO=O.NUM_VERSAO_PEDIDO "
                    + "AND O.IES_SITUA_OC='R' "
                    + "AND O.IES_VERSAO_ATUAL='S' "
                    + "AND P.IES_SITUA_PED='R' "
                    + "AND P.IES_VERSAO_ATUAL='S' "
                    + "AND O.COD_EMPRESA = ? "
                    + "AND O.COD_ITEM = rpad(?,15) ";

            PreparedStatement pmst = DataBase.getOraclePreparedStatement(sql);
            pmst.setString(1, codEmpresa);
            pmst.setString(2, codItem);

            ResultSet rs = pmst.executeQuery();

            if (rs.next()) {
                qtd = rs.getBigDecimal("qtd");
            }

            rs.close();
            pmst.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return qtd;
    }

    public List<String> getObservacoes(String codEmpresa, int numPedido) {
        List<String> lista = new LinkedList<String>();
        try {

            String sql = "SELECT TEX_OBSERV_PEDIDO "
                    + "FROM PEDIDO_SUP_TXT "
                    + "WHERE cod_empresa = ? "
                    + "and num_pedido = ? "
                    + "order by IES_TIP_TEXTO, num_seq ";

            PreparedStatement pmst = DataBase.getOraclePreparedStatement(sql);
            pmst.setString(1, codEmpresa);
            pmst.setInt(2, numPedido);

            ResultSet rs = pmst.executeQuery();

            while (rs.next()) {
                lista.add(rs.getString("TEX_OBSERV_PEDIDO"));
            }

            rs.close();
            pmst.close();
        } catch (Exception e) {
            e.printStackTrace();
        }

        return lista;
    }

    public PedidoSup getPedido(String codEmpresa, int numPedido, int numVersao) throws ClassNotFoundException, FileNotFoundException, SQLException, IOException {
        PedidoSup ped = new PedidoSup();

        String sql = " select * from pedido_sup "
                + " where cod_empresa = ? "
                + " and num_pedido = ? "
                + " and num_versao = ? "
                + " and ies_versao_atual = 'S'";

        PreparedStatement pmst = DataBase.getOraclePreparedStatement(sql);
        pmst.setString(1, codEmpresa);
        pmst.setInt(2, numPedido);
        pmst.setInt(3, numVersao);

        ResultSet rs = pmst.executeQuery();

        if (rs.next()) {
            ped = popular(ped, rs);
        }
        rs.close();
        pmst.close();

        return ped;

    }

    private PedidoSup popular(PedidoSup pedidoSup, ResultSet rs) throws SQLException {
        pedidoSup.setCodEmpresa(rs.getString("cod_empresa"));
        pedidoSup.setNumPedido(rs.getInt("num_pedido"));
        pedidoSup.setNumVersaoPedido(rs.getInt("num_versao"));
        pedidoSup.setCondPgtoPedido(rs.getInt("cnd_pgto"));
        pedidoSup.setCodFornecedorPedido(rs.getString("cod_fornecedor"));
        pedidoSup.setCodCompPedido(rs.getInt("cod_comprador"));
        pedidoSup.setDataEmisPedido(rs.getDate("dat_emis"));
        pedidoSup.setCodModEmbarque(rs.getInt("cod_mod_embar"));
        pedidoSup.setCodFornecedorPedido(rs.getString("cod_fornecedor"));
        pedidoSup.setTotalPedido(rs.getBigDecimal("val_tot_ped"));
        pedidoSup.setCodMoeda(rs.getInt("cod_moeda"));
        return pedidoSup;
    }

    public List<PedidoSup> getCHKUsuario() {
        List<PedidoSup> retCHKUsuario = new LinkedList<PedidoSup>();

        try {
            String sql = " SELECT * FROM ALB_SGA_CHK_USUARIO_MAN005 "
                    + "     WHERE cod_empresa = ? "
                    + "     AND USUARIO = RPAD(?,8) ";

            PreparedStatement pmst = DataBase.getOraclePreparedStatement(sql);
            pmst.setString(1, sysVariaveis.getCodEmpresa());
            pmst.setString(2, sysVariaveis.getUser());

            ResultSet rs = pmst.executeQuery();

            if (rs.next()) {
                PedidoSup ped = new PedidoSup();
                ped.setManutFrota(rs.getInt("manut_frota"));
                ped.setManutInd(rs.getInt("manut_ind"));
                ped.setMontagem(rs.getInt("montagem"));
                ped.setRefeitorio(rs.getInt("refeitorio"));
                ped.setDemaisPed(rs.getInt("demais_ped"));
                ped.setBeneficiados(rs.getInt("beneficiados"));
                retCHKUsuario.add(ped);
            }

            rs.close();
            pmst.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return retCHKUsuario;
    }

    public String getDesNivAutorid(String codNivAutorid) {
        String retDescricao = "";

        try {
            String sql = " SELECT den_nivel_autorid FROM nivel_autoridade "
                    + "     WHERE cod_empresa = ? "
                    + "     AND cod_nivel_autorid = ? ";

            PreparedStatement pmst = DataBase.getOraclePreparedStatement(sql);
            pmst.setString(1, sysVariaveis.getCodEmpresa());
            pmst.setString(2, codNivAutorid);

            ResultSet rs = pmst.executeQuery();

            if (rs.next()) {
                retDescricao = rs.getString("den_nivel_autorid");
            }

            rs.close();
            pmst.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return retDescricao;
    }

    private int getQtdPedidosAprov(String tabela) {
        /* 19/07/2018 - icorrea/azullo - #46910 */

        int toReturn = 0;

        String sql = " SELECT Count(*) as qtd FROM "
                + "          ( SELECT DISTINCT p.cod_empresa, "
                + "                            p.num_pedido, "
                + "                            p.num_versao, "
                + "                            p.cnd_pgto, "
                + "                            p.cod_fornecedor, "
                + "                            p.cod_comprador, "
                + "                            c.nom_comprador, "
                + "                            p.dat_emis, "
                + "                            p.cod_mod_embar, "
                + "                            f.raz_social, "
                + "                            cp.des_cnd_pgto, "
                + "                            p.val_tot_ped "
                + "                  FROM      pedido_sup p, "
                + "                            comprador c, "
                + "                            fornecedor f, "
                + "                            cond_pgto_cap cp, "
                + "                            ordem_sup o, "
                + "                            aprov_ordem_sup ao, "
                + "                            grade_aprov_pc ga, "
                + "                        " + tabela + " un "
                + "                  WHERE     p.cod_empresa = o.cod_empresa "
                + "                    AND     p.num_pedido = o.num_pedido "
                + "                    AND     o.ies_versao_atual = 'S' "
                + "                    AND     o.ies_situa_oc not in ('C','L') "
                + "                    AND     o.cod_empresa = ao.cod_empresa(+) "
                + "                    AND     o.num_oc = ao.num_oc(+) "
                + "                    AND     o.num_versao = ao.num_versao_oc(+) "
                + "                    AND     (ao.cod_empresa is null or not ao.nom_usuario_aprov is null ) "
                + "                    AND     p.ies_versao_atual = 'S' "
                + "                    AND     p.cod_empresa = c.cod_empresa "
                + "                    AND     p.cod_comprador = c.cod_comprador "
                + "                    AND     p.cod_fornecedor = f.cod_fornecedor "
                + "                    AND     p.cnd_pgto = cp.cnd_pgto "
                + "                    AND     p.ies_situa_ped NOT IN ('C', 'L') "
                + "                    AND     p.cod_empresa = ? "
                + "                    AND     p.cod_empresa = ga.cod_empresa(+) "
                + "                    AND     ga.ies_versao_atual = 'S' "
                + "                    AND     un.ies_versao_atual = 'S' "
                + "                    AND     un.nom_usuario = RPAD(?,8) "
                + "                    AND     ( ( un.cod_nivel_autorid IN ('01','02','03','04','05','06') AND "
                + "                                ( (ga.cod_niv_autorid_1 = ? and ga.cod_niv_autorid_1 <> '00' and un.cod_nivel_autorid = '01') or "
                + "                                  (ga.cod_niv_autorid_1 = ? and ga.cod_niv_autorid_1 <> '00' and un.cod_nivel_autorid = '02') or "
                + "                                  (ga.cod_niv_autorid_1 = ? and ga.cod_niv_autorid_1 <> '00' and un.cod_nivel_autorid = '03') or "
                + "                                  (ga.cod_niv_autorid_1 = ? and ga.cod_niv_autorid_1 <> '00' and un.cod_nivel_autorid = '04') or "
                + "                                  (ga.cod_niv_autorid_1 = ? and ga.cod_niv_autorid_1 <> '00' and un.cod_nivel_autorid = '05') or "
                + "                                  (ga.cod_niv_autorid_1 = ? and ga.cod_niv_autorid_1 <> '00' and un.cod_nivel_autorid = '06') ) "
                + "                                AND o.cod_tip_despesa BETWEEN ga.cod_tip_desp_ini AND ga.cod_tip_desp_fim "
                + "                              ) "
                + "                              OR ( ( un.cod_nivel_autorid = '01') AND "
                + "                                   ( ga.cod_niv_autorid_1 = ? and ga.cod_niv_autorid_1 <> '00' and un.cod_nivel_autorid = '01' ) AND "
                + "                                   o.cod_tip_despesa IN "
                + "                                     ( SELECT DISTINCT o.cod_tip_despesa "
                + "                                         FROM ordem_sup o, grade_aprov_pc ga "
                + "                                        WHERE o.cod_empresa = ga.cod_empresa(+) "
                + "                                          AND ga.ies_versao_atual = 'S' "
                + "                                       MINUS "
                + "                                       SELECT DISTINCT o.cod_tip_despesa "
                + "                                         FROM ordem_sup o, grade_aprov_pc ga "
                + "                                        WHERE o.cod_empresa = ga.cod_empresa(+) "
                + "                                          AND ga.ies_versao_atual = 'S' "
                + "                                          AND o.cod_tip_despesa BETWEEN ga.cod_tip_desp_ini AND ga.cod_tip_desp_fim "
                + "                                     ) "
                + "                                 ) "
                + "                            ) "
                + "                    AND     (p.cod_empresa, p.num_pedido, p.num_versao) IN (SELECT DISTINCT cod_empresa, num_pedido, num_versao_pedido "
                + "                                                                              FROM aprov_ped_sup "
                + "                                                                             WHERE dat_aprovacao is null "
                + "                                                                               AND nom_usuario_aprov is null "
                + "                                                                           ) "
                + " ) ";

        try {
            PreparedStatement stmt = DataBase.getOraclePreparedStatement(sql);
            stmt.setString(1, sysVariaveis.getCodEmpresa());
            stmt.setString(2, sysVariaveis.getUser());
            stmt.setInt(3, this.selDemais ? 1 : 0);
            stmt.setInt(4, this.selManFro ? 2 : 0);
            stmt.setInt(5, this.selManInd ? 3 : 0);
            stmt.setInt(6, this.selMontagem ? 4 : 0);
            stmt.setInt(7, this.selRefeit ? 5 : 0);
            stmt.setInt(8, this.selBenef ? 6 : 0);
            stmt.setInt(9, this.selDemais ? 1 : 0);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                toReturn = rs.getInt("qtd");
            }
            rs.close();
            stmt.close();

        } catch (ClassNotFoundException ex) {
            Logger.getLogger(PedidoSUPDAO.class.getName()).log(Level.SEVERE, null, ex);
        } catch (FileNotFoundException ex) {
            Logger.getLogger(PedidoSUPDAO.class.getName()).log(Level.SEVERE, null, ex);
        } catch (IOException ex) {
            Logger.getLogger(PedidoSUPDAO.class.getName()).log(Level.SEVERE, null, ex);
        } catch (SQLException ex) {
            Logger.getLogger(PedidoSUPDAO.class.getName()).log(Level.SEVERE, null, ex);
        }

        return toReturn;

    }

    private List<PedidoSup> listarPedidosAprov(String tabela, int cont, int qtdTotal, boolean ultimoProcesso) {
        /* 19/07/2018 - icorrea/azullo - #46910 */
        //// Adicionado tabela MOEDA - icorrea - 09/10/2019

        List<PedidoSup> lstReturn = new LinkedList<PedidoSup>();

        //lista os pedidos pendentes para exibir na tela
        String sql = " SELECT DISTINCT p.cod_empresa, "
                + "                 p.num_pedido, "
                + "                 p.num_versao, "
                + "                 p.cnd_pgto, "
                + "                 p.cod_fornecedor, "
                + "                 p.cod_comprador, "
                + "                 c.nom_comprador, "
                + "                 p.dat_emis, "
                + "                 p.cod_mod_embar, "
                + "                 f.raz_social, "
                + "                 cp.des_cnd_pgto, "
                + "                 p.val_tot_ped, "
                + "                 moe.den_moeda_abrev "
                + "       FROM      pedido_sup p, "
                + "                 comprador c, "
                + "                 fornecedor f, "
                + "                 cond_pgto_cap cp, "
                + "                 ordem_sup o, "
                + "                 aprov_ordem_sup ao, "
                + "                 grade_aprov_pc ga, "
                + "             " + tabela + " un, "
                + "                 moeda moe "
                + "       WHERE     p.cod_empresa = o.cod_empresa "
                + "         AND     p.num_pedido = o.num_pedido "
                + "         AND     o.ies_versao_atual = 'S' "
                + "         AND     o.ies_situa_oc not in ('C','L') "
                + "         AND     o.cod_empresa = ao.cod_empresa(+) "
                + "         AND     o.num_oc = ao.num_oc(+) "
                + "         AND     o.num_versao = ao.num_versao_oc(+) "
                + "         AND     (ao.cod_empresa is null or not ao.nom_usuario_aprov is null ) "
                + "         AND     p.ies_versao_atual = 'S' "
                + "         AND     p.cod_empresa = c.cod_empresa "
                + "         AND     p.cod_comprador = c.cod_comprador "
                + "         AND     p.cod_fornecedor = f.cod_fornecedor "
                + "         AND     p.cnd_pgto = cp.cnd_pgto "
                + "         AND     p.ies_situa_ped NOT IN ('C', 'L') "
                + "         AND     p.cod_moeda = moe.cod_moeda "
                + "         AND     p.cod_empresa = ? "
                + "         AND     p.cod_empresa = ga.cod_empresa(+) "
                + "         AND     ga.ies_versao_atual = 'S' "
                + "         AND     un.ies_versao_atual = 'S' "
                + "         AND     un.nom_usuario = RPAD(?,8) "
                + "         AND     ( ( un.cod_nivel_autorid IN ('01','02','03','04','05','06') AND "
                + "                     ( (ga.cod_niv_autorid_1 = ? and ga.cod_niv_autorid_1 <> '00' and un.cod_nivel_autorid = '01') or "
                + "                       (ga.cod_niv_autorid_1 = ? and ga.cod_niv_autorid_1 <> '00' and un.cod_nivel_autorid = '02') or "
                + "                       (ga.cod_niv_autorid_1 = ? and ga.cod_niv_autorid_1 <> '00' and un.cod_nivel_autorid = '03') or "
                + "                       (ga.cod_niv_autorid_1 = ? and ga.cod_niv_autorid_1 <> '00' and un.cod_nivel_autorid = '04') or "
                + "                       (ga.cod_niv_autorid_1 = ? and ga.cod_niv_autorid_1 <> '00' and un.cod_nivel_autorid = '05') or "
                + "                       (ga.cod_niv_autorid_1 = ? and ga.cod_niv_autorid_1 <> '00' and un.cod_nivel_autorid = '06') ) "
                + "                     AND o.cod_tip_despesa BETWEEN ga.cod_tip_desp_ini AND ga.cod_tip_desp_fim "
                + "                   ) "
                + "                   OR ( ( un.cod_nivel_autorid = '01') AND "
                + "                        ( ga.cod_niv_autorid_1 = ? and ga.cod_niv_autorid_1 <> '00' and un.cod_nivel_autorid = '01' ) AND "
                + "                        o.cod_tip_despesa IN "
                + "                          ( SELECT DISTINCT o.cod_tip_despesa "
                + "                              FROM ordem_sup o, grade_aprov_pc ga "
                + "                             WHERE o.cod_empresa = ga.cod_empresa(+) "
                + "                               AND ga.ies_versao_atual = 'S' "
                + "                            MINUS "
                + "                            SELECT DISTINCT o.cod_tip_despesa "
                + "                              FROM ordem_sup o, grade_aprov_pc ga "
                + "                             WHERE o.cod_empresa = ga.cod_empresa(+) "
                + "                               AND ga.ies_versao_atual = 'S' "
                + "                               AND o.cod_tip_despesa BETWEEN ga.cod_tip_desp_ini AND ga.cod_tip_desp_fim "
                + "                          ) "
                + "                      ) "
                + "                 ) "
                + "                 AND     (p.cod_empresa, p.num_pedido, p.num_versao) IN (SELECT DISTINCT cod_empresa, num_pedido, num_versao_pedido "
                + "                                                                           FROM aprov_ped_sup "
                + "                                                                          WHERE dat_aprovacao is null "
                + "                                                                            AND nom_usuario_aprov is null "
                + "                                                                        ) ";
        sql += " ORDER BY p.num_pedido ";

        try {
            PreparedStatement stmt = DataBase.getOraclePreparedStatement(sql);
            stmt.setString(1, sysVariaveis.getCodEmpresa());
            stmt.setString(2, sysVariaveis.getUser());
            stmt.setInt(3, this.selDemais ? 1 : 0);
            stmt.setInt(4, this.selManFro ? 2 : 0);
            stmt.setInt(5, this.selManInd ? 3 : 0);
            stmt.setInt(6, this.selMontagem ? 4 : 0);
            stmt.setInt(7, this.selRefeit ? 5 : 0);
            stmt.setInt(8, this.selBenef ? 6 : 0);
            stmt.setInt(9, this.selDemais ? 1 : 0);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                cont++;
                if (cont * 100 / qtdTotal > 1) {
                    notifyObservers(cont * 100 / qtdTotal);
                    setChanged();
                }
                PedidoSup ped = new PedidoSup();
                ped.setCodEmpresa(rs.getString("cod_empresa"));
                ped.setNumPedido(rs.getInt("num_pedido"));
                ped.setNumVersaoPedido(rs.getInt("num_versao"));
                ped.setCondPgtoPedido(rs.getInt("cnd_pgto"));
                ped.setCodFornecedorPedido(rs.getString("cod_fornecedor"));
                ped.setCodCompPedido(rs.getInt("cod_comprador"));
                ped.setDescCompPedido(rs.getString("nom_comprador"));
                ped.setDataEmisPedido(rs.getDate("dat_emis"));
                //ped.setCodFornecedorPedido(rs.getString("cod_fornecedor"));
                ped.setCodModEmbarque(rs.getInt("cod_mod_embar"));
                ped.setRazaoSocialFornec(rs.getString("raz_social"));
                ped.setDescPgtoPedido(rs.getString("des_cnd_pgto"));
                ped.setTotalPedido(rs.getBigDecimal("val_tot_ped"));
                /*    ped.setNomAprovador(rs.getString("nom_usuario_aprov"));
                ped.setDatAprovacao(rs.getDate("dat_aprovacao"));
                ped.setNumVersaoGrade(rs.getInt("num_versao_grade")); */
                ped.setItens(ordemSupDAO.getOrdensCompra(ped, dataIni, dataFim, tol));
                Moeda moeda = new Moeda();
                moeda.setDenMoedaAbrev(rs.getString("den_moeda_abrev").trim());
                ped.setMoeda(moeda);
                lstReturn.add(ped);
            }
            rs.close();
            stmt.close();
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(PedidoSUPDAO.class.getName()).log(Level.SEVERE, null, ex);
        } catch (FileNotFoundException ex) {
            Logger.getLogger(PedidoSUPDAO.class.getName()).log(Level.SEVERE, null, ex);
        } catch (IOException | SQLException ex) {
            Logger.getLogger(PedidoSUPDAO.class.getName()).log(Level.SEVERE, null, ex);
        } catch (Exception ex) {
            Logger.getLogger(PedidoSUPDAO.class.getName()).log(Level.SEVERE, null, ex);
        }

        if (ultimoProcesso) {
            notifyObservers(100);
            setChanged();
        }

        return lstReturn;

    }

    public List<AlbContReceb> listarContReceb(AlbContReceb contReceb) {

        //// #49642 - icorrea - 30/10/2019
        //adicionado tabelas item_man e ordem_sup
        //inserido campos alb_contagem_recebimento.medida_item, ordem_sup.qtd_solic e fat_conver_unid, item.cod_unid_med
        //// Alterado campos QTD_ITEM_ALB e UN_MED_ITEM_ALB para QTD_CONT e UN_MED_CONT, respectivamente - icorrea - 06/03/2020
        List<AlbContReceb> toReturn = new LinkedList<>();
        String sql = " SELECT cr.cod_empresa, f.cod_fornecedor, f.raz_social, cr.num_pedido, "
                + "        cr.num_oc, cr.cod_item, i.den_item, cr.cod_comprador, "
                + "        cr.tipo_entrega, cr.nota_fiscal, cr.qtd_fornec, cr.un_med_fornec, "
                + "        cr.qtd_cont, cr.un_med_cont, cr.data_receb, "
                + "        cr.usuario, cr.observacao, cr.ies_versao_atual, cr.val_unit_fornec, "
                + "        cr.dif_percentual, cr.fat_conversao, cr.val_unit_oc, cr.novo_val_unit, "
                + "        cr.situacao, cr.aprov_dif_tolera, cr.usu_aprov, cr.dat_hor_aprov, "
                + "        cr.num_seq_lanc, cr.medida_item, oc.qtd_solic, oc.qtd_recebida, oc.fat_conver_unid, "
                + "        i.cod_unid_med, im.qtd_prog_multipla "
                + "   FROM alb_contagem_recebimento cr, fornecedor f, item i, item_man im, ordem_sup oc "
                + " , pedido_sup  ps " //adicionado para tirar ordem cancelada (daniel pereira 17-01-2022 #53597)
                + "  WHERE cr.cod_fornecedor = f.cod_fornecedor "
                + "    AND cr.cod_empresa = i.cod_empresa "
                + "    AND cr.cod_item = i.cod_item "
                + "    AND i.cod_empresa = im.cod_empresa(+)"
                + "    AND i.cod_item = im.cod_item(+) "
                + "    AND cr.cod_empresa = oc.cod_empresa "
                + "    AND cr.num_oc = oc.num_oc "
                + "    AND cr.cod_empresa = ? "
                + "    AND cr.ies_versao_atual = ? "
                + "    AND cr.situacao = ? "
                + "    AND oc.ies_versao_atual = 'S' "
                + "   AND cr.num_pedido = ps.num_pedido " //adicionado para tirar ordem cancelada (daniel pereira 17-01-2022 #53597)
                + "   AND ps.ies_versao_atual ='S' " //adicionado para tirar ordem cancelada (daniel pereira 17-01-2022 #53597)
                + "   AND ps.ies_situa_ped <> 'C' " //adicionado para tirar ordem cancelada (daniel pereira 17-01-2022 #53597)           
                + "  ORDER BY cr.cod_empresa, f.cod_fornecedor, cr.num_pedido, cr.num_oc, cr.num_seq_lanc ";

        try {
            PreparedStatement pstmt = DataBase.getOraclePreparedStatement(sql);
            int contParam = 1;
            pstmt.setString(contParam++, contReceb.getCodEmpresa());
            pstmt.setString(contParam++, contReceb.getIesVersaoAtual());
            pstmt.setString(contParam++, contReceb.getSituacao());
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                AlbContReceb dtoSet = new AlbContReceb();
                dtoSet.setCodEmpresa(rs.getString("cod_empresa"));
                dtoSet.setCodFornecedorPedido(rs.getString("cod_fornecedor").trim());
                dtoSet.setRazaoSocialFornec(rs.getString("raz_social").trim());
                dtoSet.setNumPedido(rs.getInt("num_pedido"));
                dtoSet.setNumOC(rs.getInt("num_oc"));
                dtoSet.setCodItem(rs.getString("cod_item").trim());
                dtoSet.setDenItem(rs.getString("den_item").trim());
                dtoSet.setCodCompPedido(rs.getInt("cod_comprador"));
                dtoSet.setTipoEntrega(rs.getString("tipo_entrega"));
                dtoSet.setNotaFiscal(rs.getInt("nota_fiscal"));
                dtoSet.setQtdFornec(rs.getBigDecimal("qtd_fornec"));
                dtoSet.setUniMedFornec(rs.getString("un_med_fornec").trim());
                dtoSet.setQtdCont(rs.getBigDecimal("qtd_cont"));
                dtoSet.setUniMedCont(rs.getString("un_med_cont").trim());
                dtoSet.setDataReceb(rs.getTimestamp("data_receb"));
                dtoSet.setUsuario(rs.getString("usuario").trim());
                dtoSet.setObservacao(rs.getString("observacao"));
                dtoSet.setIesVersaoAtual(rs.getString("ies_versao_atual"));
                dtoSet.setPreUnitOC(rs.getBigDecimal("val_unit_oc"));
                dtoSet.setValUnitFornec(rs.getBigDecimal("val_unit_fornec"));
                dtoSet.setDifPercentual(rs.getBigDecimal("dif_percentual"));
                dtoSet.setFatConversao(rs.getBigDecimal("fat_conversao"));
                dtoSet.setNovoValUnit(rs.getBigDecimal("novo_val_unit"));
                dtoSet.setSituacao(rs.getString("situacao"));
                dtoSet.setAprovDifTolera(rs.getString("aprov_dif_tolera"));
                dtoSet.setUsuAprov(rs.getString("usu_aprov"));
                dtoSet.setDatHorAprov(rs.getTimestamp("dat_hor_aprov"));
                dtoSet.setNumSeqLanc(rs.getInt("num_seq_lanc"));
                dtoSet.setMedidaItem(rs.getBigDecimal("medida_item"));
                OrdemSup ordem = new OrdemSup();
                Item item = new Item();
                ItemMan itemMan = new ItemMan();
                ordem.setQtdSolic(rs.getBigDecimal("qtd_solic"));
                ordem.setQtdRecebida(rs.getBigDecimal("qtd_recebida"));
                ordem.setFatConverUnid(rs.getBigDecimal("fat_conver_unid"));
                item.setCodUnidMed(rs.getString("cod_unid_med").trim());
                itemMan.setQtdProgMultipla(rs.getBigDecimal("qtd_prog_multipla"));
                item.setItemMan(itemMan);
                ordem.setItem(item);
                dtoSet.setOrdemSup(ordem);
                toReturn.add(dtoSet);
            }
            rs.close();
            pstmt.close();
        } catch (ClassNotFoundException ex) {
            toReturn.clear();
            Logger.getLogger(PedidoSUPDAO.class.getName()).log(Level.SEVERE, null, ex);
        } catch (IOException ex) {
            toReturn.clear();
            Logger.getLogger(PedidoSUPDAO.class.getName()).log(Level.SEVERE, null, ex);
        } catch (SQLException ex) {
            toReturn.clear();
            Logger.getLogger(PedidoSUPDAO.class.getName()).log(Level.SEVERE, null, ex);
        }

        return toReturn;

    }

    public List<AlbContReceb> SELECT_listarSegundaContagem(AlbContReceb contReceb) {

        //// #49642 - icorrea - 30/10/2019
        //adicionado tabelas item_man e ordem_sup
        //inserido campos alb_contagem_recebimento.medida_item, ordem_sup.qtd_solic e fat_conver_unid, item.cod_unid_med
        //// Alterado campos QTD_ITEM_ALB e UN_MED_ITEM_ALB para QTD_CONT e UN_MED_CONT, respectivamente - icorrea - 06/03/2020
        List<AlbContReceb> toReturn = new LinkedList<>();
        String sql = " SELECT cr.cod_empresa, f.cod_fornecedor, f.raz_social, cr.num_pedido, "
                + " cr.num_oc, cr.cod_item, i.den_item, cr.cod_comprador, "
                + " cr.tipo_entrega, cr.nota_fiscal, cr.qtd_fornec, cr.un_med_fornec, "
                + " cr.qtd_cont, cr.un_med_cont, cr.data_receb, "
                + " cr.usuario, cr.observacao, cr.ies_versao_atual, cr.val_unit_fornec, "
                + " cr.dif_percentual, cr.fat_conversao, cr.val_unit_oc, cr.novo_val_unit, "
                + " cr.situacao, cr.aprov_dif_tolera, cr.usu_aprov, cr.dat_hor_aprov, "
                + " cr.num_seq_lanc, cr.medida_item, oc.qtd_solic, oc.qtd_recebida, oc.fat_conver_unid, "
                + " i.cod_unid_med, im.qtd_prog_multipla "
                + " FROM alb_contagem_recebimento cr, fornecedor f, item i, item_man im, ordem_sup oc , pedido_sup  ps "
                + " WHERE cr.cod_fornecedor = f.cod_fornecedor "
                + " AND cr.cod_empresa = i.cod_empresa "
                + " AND i.cod_empresa = im.cod_empresa(+) "
                + " AND cr.cod_empresa = oc.cod_empresa "
                + " AND cr.cod_item = i.cod_item "
                + " AND i.cod_item = im.cod_item(+) "
                + " AND cr.num_oc = oc.num_oc "
                + " AND cr.cod_empresa = ? "
                + " AND cr.ies_versao_atual = ? "
                + " AND cr.situacao = ? "
                + " AND cr.num_seq_lanc > 1 "
                + " AND cr.num_oc IN (SELECT cr.num_oc FROM alb_contagem_recebimento cr , ALB_SEGUNDA_CONTAGEM AA where cr.num_seq_lanc > 1 AND cr.cod_empresa = AA.cod_empresa(+) AND (cr.num_oc, cr.num_seq_lanc) NOT IN (SELECT num_oc,num_seq_lanc FROM ALB_SEGUNDA_CONTAGEM)GROUP by  cr.num_oc) "
                + " AND oc.ies_versao_atual = 'S' "
                + " AND cr.num_pedido = ps.num_pedido "
                + " AND ps.ies_versao_atual ='S' "
                + " AND ps.ies_situa_ped <> 'C' "
                + " ORDER BY cr.cod_empresa, f.cod_fornecedor, cr.num_pedido, cr.num_oc, cr.num_seq_lanc ";

        try {
            PreparedStatement pstmt = DataBase.getOraclePreparedStatement(sql);
            int contParam = 1;
            pstmt.setString(contParam++, contReceb.getCodEmpresa());
            pstmt.setString(contParam++, contReceb.getIesVersaoAtual());
            pstmt.setString(contParam++, contReceb.getSituacao());
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                AlbContReceb dtoSet = new AlbContReceb();
                dtoSet.setCodEmpresa(rs.getString("cod_empresa"));
                dtoSet.setCodFornecedorPedido(rs.getString("cod_fornecedor").trim());
                dtoSet.setRazaoSocialFornec(rs.getString("raz_social").trim());
                dtoSet.setNumPedido(rs.getInt("num_pedido"));
                dtoSet.setNumOC(rs.getInt("num_oc"));
                dtoSet.setCodItem(rs.getString("cod_item").trim());
                dtoSet.setDenItem(rs.getString("den_item").trim());
                dtoSet.setCodCompPedido(rs.getInt("cod_comprador"));
                dtoSet.setTipoEntrega(rs.getString("tipo_entrega"));
                dtoSet.setNotaFiscal(rs.getInt("nota_fiscal"));
                dtoSet.setQtdFornec(rs.getBigDecimal("qtd_fornec"));
                dtoSet.setUniMedFornec(rs.getString("un_med_fornec").trim());
                dtoSet.setQtdCont(rs.getBigDecimal("qtd_cont"));
                dtoSet.setUniMedCont(rs.getString("un_med_cont").trim());
                dtoSet.setDataReceb(rs.getTimestamp("data_receb"));
                dtoSet.setUsuario(rs.getString("usuario").trim());
                dtoSet.setObservacao(rs.getString("observacao"));
                dtoSet.setIesVersaoAtual(rs.getString("ies_versao_atual"));
                dtoSet.setPreUnitOC(rs.getBigDecimal("val_unit_oc"));
                dtoSet.setValUnitFornec(rs.getBigDecimal("val_unit_fornec"));
                dtoSet.setDifPercentual(rs.getBigDecimal("dif_percentual"));
                dtoSet.setFatConversao(rs.getBigDecimal("fat_conversao"));
                dtoSet.setNovoValUnit(rs.getBigDecimal("novo_val_unit"));
                dtoSet.setSituacao(rs.getString("situacao"));
                dtoSet.setAprovDifTolera(rs.getString("aprov_dif_tolera"));
                dtoSet.setUsuAprov(rs.getString("usu_aprov"));
                dtoSet.setDatHorAprov(rs.getTimestamp("dat_hor_aprov"));
                dtoSet.setNumSeqLanc(rs.getInt("num_seq_lanc"));
                dtoSet.setMedidaItem(rs.getBigDecimal("medida_item"));
                OrdemSup ordem = new OrdemSup();
                Item item = new Item();
                ItemMan itemMan = new ItemMan();
                ordem.setQtdSolic(rs.getBigDecimal("qtd_solic"));
                ordem.setQtdRecebida(rs.getBigDecimal("qtd_recebida"));
                ordem.setFatConverUnid(rs.getBigDecimal("fat_conver_unid"));
                item.setCodUnidMed(rs.getString("cod_unid_med").trim());
                itemMan.setQtdProgMultipla(rs.getBigDecimal("qtd_prog_multipla"));
                item.setItemMan(itemMan);
                ordem.setItem(item);
                dtoSet.setOrdemSup(ordem);
                toReturn.add(dtoSet);
            }
            rs.close();
            pstmt.close();
        } catch (ClassNotFoundException ex) {
            toReturn.clear();
            Logger.getLogger(PedidoSUPDAO.class.getName()).log(Level.SEVERE, null, ex);
        } catch (IOException ex) {
            toReturn.clear();
            Logger.getLogger(PedidoSUPDAO.class.getName()).log(Level.SEVERE, null, ex);
        } catch (SQLException ex) {
            toReturn.clear();
            Logger.getLogger(PedidoSUPDAO.class.getName()).log(Level.SEVERE, null, ex);
        }

        return toReturn;

    }

    public int getMaxSeqParamOC(Connection con, SupParOC supParOC) {

        int toReturn = 0;

        /**
         * *** SELECT FOR UPDATE, CRIADO ESPECÍFICO PARA AS TELA MAN038 e
         * SGER009 - CUIDADO AO REUTILIZAR ****
         */
        String sql = " SELECT seq_parametro AS max_seq_parametro "
                + "     FROM sup_par_oc "
                + "     WHERE empresa = ? "
                + "     AND ordem_compra = ? "
                + "     AND parametro = RPad(?, 20) "
                + "     AND seq_parametro = (SELECT Max(seq_parametro) FROM SUP_PAR_OC "
                + "                           WHERE empresa = ? AND ordem_compra = ? AND parametro = RPad(?, 20)) "
                + "     FOR UPDATE ";

        try {
            PreparedStatement pstmt = con.prepareStatement(sql);
            pstmt.setString(1, supParOC.getCodEmpresa());
            pstmt.setInt(2, supParOC.getNumOC());
            pstmt.setString(3, supParOC.getParametro());
            pstmt.setString(4, supParOC.getCodEmpresa());
            pstmt.setInt(5, supParOC.getNumOC());
            pstmt.setString(6, supParOC.getParametro());
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                toReturn = rs.getInt("max_seq_parametro");
            }
            rs.close();
            pstmt.close();
        } catch (SQLException ex) {
            toReturn = -1;
            Logger.getLogger(PedidoSUPDAO.class.getName()).log(Level.SEVERE, null, ex);
        }

        return toReturn;

    }

    public boolean atualizaOrdemSup(Connection con, OrdemSup ordSup) {

        boolean toReturn = false;
        String update = " UPDATE ordem_sup "
                + "    SET fat_conver_unid = ?, pre_unit_oc = ? "
                + "  WHERE cod_empresa = ? "
                + "    AND num_oc = ? "
                + "    AND ies_versao_atual = ? "
                + "    AND ies_situa_oc <> 'L' ";

        try {

            PreparedStatement pstmt = con.prepareStatement(update);
            int contParam = 1;
            pstmt.setBigDecimal(contParam++, ordSup.getFatConverUnid());
            pstmt.setBigDecimal(contParam++, ordSup.getPreUnitOc());
            pstmt.setString(contParam++, ordSup.getCodEmpresa());
            pstmt.setInt(contParam++, ordSup.getNumOrdem());
            pstmt.setString(contParam++, ordSup.getIesVersaoAtualOC());
            toReturn = (pstmt.executeUpdate() == 1);
            pstmt.close();

        } catch (SQLException ex) {
            toReturn = false;
            Logger.getLogger(PedidoSUPDAO.class.getName()).log(Level.SEVERE, null, ex);
        }

        return toReturn;

    }

    public boolean InsertALB_SEGUNDA_CONTAGEM(Connection con, OrdemSup ordSup, int Num_seq) {
        boolean toReturn = false;
        String update = "INSERT INTO ALB_SEGUNDA_CONTAGEM VALUES(?,?,?)";
        try {

            PreparedStatement pstmt = con.prepareStatement(update);
            int contParam = 1;
            pstmt.setString(contParam++, ordSup.getCodEmpresa());
            pstmt.setInt(contParam++, Num_seq);
            pstmt.setInt(contParam++, ordSup.getNumOrdem());
            toReturn = (pstmt.executeUpdate() == 1);
            pstmt.close();

        } catch (SQLException ex) {
            toReturn = false;
            Logger.getLogger(PedidoSUPDAO.class.getName()).log(Level.SEVERE, null, ex);
        }

        return toReturn;

    }

    public boolean insertSupParOc(Connection con, SupParOC dtoParSup) {

        boolean toReturn = false;
        String insert = " INSERT INTO sup_par_oc "
                + "        (empresa, ordem_compra, parametro, seq_parametro, des_parametro, "
                + "         parametro_ind, parametro_texto, parametro_num, parametro_dat) "
                + " VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?) ";

        try {

            PreparedStatement pstmt = con.prepareStatement(insert);
            int contParam = 1;
            pstmt.setString(contParam++, dtoParSup.getCodEmpresa());
            pstmt.setInt(contParam++, dtoParSup.getNumOC());
            pstmt.setString(contParam++, dtoParSup.getParametro());
            pstmt.setInt(contParam++, dtoParSup.getSeqParametro());
            pstmt.setString(contParam++, dtoParSup.getDesParametro());
            pstmt.setString(contParam++, dtoParSup.getParametroInd());
            pstmt.setString(contParam++, dtoParSup.getParametroTexto());
            pstmt.setBigDecimal(contParam++, dtoParSup.getParametroNum());
            pstmt.setDate(contParam++, new java.sql.Date(dtoParSup.getParametroDat().getTime()));
            toReturn = (pstmt.executeUpdate() == 1);
            pstmt.close();

        } catch (SQLException ex) {
            toReturn = false;
            Logger.getLogger(PedidoSUPDAO.class.getName()).log(Level.SEVERE, null, ex);
        }

        return toReturn;

    }

    public boolean atualizarContRecebimento(Connection con, AlbContReceb contReceb) {

        //// #49468 - 18/10/2019 - icorrea - incluído filtro campo num_seq_lanc
        boolean toReturn = false;
        String update = " UPDATE alb_contagem_recebimento "
                + "    SET situacao = ?, aprov_dif_tolera = ?, usu_aprov = ?, dat_hor_aprov = ? "
                + "  WHERE cod_empresa = ? "
                + "    AND num_pedido = ? "
                + "    AND num_oc = ? "
                + "    AND ies_versao_atual = ? "
                + "    AND num_seq_lanc = ? ";

        try {

            PreparedStatement pstmt = con.prepareStatement(update);
            int contParam = 1;
            pstmt.setString(contParam++, contReceb.getSituacao());
            pstmt.setString(contParam++, contReceb.getAprovDifTolera());
            pstmt.setString(contParam++, contReceb.getUsuAprov());
            pstmt.setTimestamp(contParam++, contReceb.getDatHorAprov());
            pstmt.setString(contParam++, contReceb.getCodEmpresa());
            pstmt.setInt(contParam++, contReceb.getNumPedido());
            pstmt.setInt(contParam++, contReceb.getNumOC());
            pstmt.setString(contParam++, contReceb.getIesVersaoAtual());
            pstmt.setInt(contParam++, contReceb.getNumSeqLanc());
            toReturn = (pstmt.executeUpdate() == 1);
            pstmt.close();

        } catch (SQLException ex) {
            toReturn = false;
            Logger.getLogger(PedidoSUPDAO.class.getName()).log(Level.SEVERE, null, ex);
        }

        return toReturn;

    }

    public BigDecimal getPreUnitOriginalOC(AlbContReceb contReceb) {

        BigDecimal toReturn = new BigDecimal("-1");
        String sql = " SELECT val_unit_oc "
                + "   FROM alb_contagem_recebimento cr "
                + "  WHERE cr.cod_empresa = ? "
                + "    AND cr.num_pedido = ? "
                + "    AND cr.num_oc = ? "
                + "    AND cr.data_receb = (SELECT Min(data_receb) "
                + "                           FROM alb_contagem_recebimento "
                + "                          WHERE cod_empresa = cr.cod_empresa "
                + "                            AND num_pedido = cr.num_pedido "
                + "                            AND num_oc = cr.num_oc) ";

        try {

            PreparedStatement pstmt = DataBase.getOraclePreparedStatement(sql);
            pstmt.setString(1, contReceb.getCodEmpresa());
            pstmt.setInt(2, contReceb.getNumPedido());
            pstmt.setInt(3, contReceb.getNumOC());
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                toReturn = rs.getBigDecimal("val_unit_oc");
            }
            rs.close();
            pstmt.close();

        } catch (ClassNotFoundException | IOException | SQLException ex) {
            toReturn = new BigDecimal("-1");
            Logger.getLogger(PedidoSUPDAO.class.getName()).log(Level.SEVERE, null, ex);
        }

        return toReturn;

    }

}
