/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package br.com.alberflex.model.dao;

import API.sysVariaveis;
import br.com.alberflex.dba.DataBase;
import br.com.alberflex.model.dto.Cliente;
import br.com.alberflex.model.dto.PedItensGrade;
import br.com.alberflex.model.dto.Pedido;
import br.com.alberflex.model.dto.PedidoMontLayout;
import br.com.alberflex.model.dto.Representante;
import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;
import br.com.alberflex.util.Data;
import java.sql.ResultSet;
import java.text.SimpleDateFormat;
import java.util.LinkedList;
import java.util.List;

/**
 *
 * @author icorrea Criada em 13/02/2019
 *
 */
public class AlbMontagemPedidosDAO extends DataBase {

    private Pedido popularPedMestre(ResultSet rs) throws SQLException {
        Pedido dtoSet = new Pedido();
        dtoSet.setCodEmpresa(rs.getString("cod_empresa"));
        dtoSet.setNumPedido(rs.getString("num_pedido"));
        dtoSet.setCliente(new Cliente(rs.getString("cod_cliente")));
        dtoSet.setRepresentante(new Representante(rs.getInt("cod_repres")));
        dtoSet.setObservacao(rs.getString("observacao"));
        dtoSet.setNumVersao(rs.getInt("num_versao"));
        return dtoSet;
    }

    private PedItensGrade popularPedItens(ResultSet rs) throws SQLException {
        PedItensGrade dtoSet = new PedItensGrade();
        dtoSet.setCodEmpresa(rs.getString("cod_empresa"));
        dtoSet.setNumPedido(rs.getString("num_pedido"));
        dtoSet.setNumSequencia(rs.getInt("num_sequencia"));
        dtoSet.setPrzEntregaProd(new SimpleDateFormat("dd/MM/yyyy").format(rs.getDate("prz_producao")));
        dtoSet.setPrzEntrega(new SimpleDateFormat("dd/MM/yyyy").format(rs.getDate("prz_entrega")));
        //dtoSet.setCodItem(rs.getString("cod_item_completo")); -> #48158 - Alterado p/ setCodItemGrade
        dtoSet.setCodItemGrade(rs.getString("cod_item_completo"));
        dtoSet.setDescItemGrade(rs.getString("desc_item_completa"));
        dtoSet.setQtdTotal(rs.getBigDecimal("qtd_itens"));
        dtoSet.setValTabela(rs.getBigDecimal("val_tabela"));
        dtoSet.setValMontagem(rs.getBigDecimal("val_montagem"));
        dtoSet.setPreUnit(rs.getBigDecimal("pre_unit")); // -> #48158
        return dtoSet;
    }

    public Pedido getAlbMontPedidosMestre(String codEmpresa, int numPedido) {
        Pedido toReturn = null;
        String sql = " SELECT cod_empresa, num_pedido, cod_cliente, cod_repres, observacao, num_versao "
                + "   FROM alb_mont_pedidos_mestre "
                + "  WHERE cod_empresa = ? "
                + "    AND num_pedido = ? ";

        try {
            PreparedStatement pstmt = getOraclePreparedStatement(sql);
            pstmt.setString(1, codEmpresa);
            pstmt.setInt(2, numPedido);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                toReturn = this.popularPedMestre(rs);
            }
            rs.close();
            pstmt.close();

        } catch (ClassNotFoundException ex) {
            toReturn = null;
            Logger.getLogger(AlbMontagemPedidosDAO.class.getName()).log(Level.SEVERE, null, ex);
        } catch (IOException ex) {
            toReturn = null;
            Logger.getLogger(AlbMontagemPedidosDAO.class.getName()).log(Level.SEVERE, null, ex);
        } catch (SQLException ex) {
            toReturn = null;
            Logger.getLogger(AlbMontagemPedidosDAO.class.getName()).log(Level.SEVERE, null, ex);
        }

        return toReturn;
    }

    public PedItensGrade getAlbMontPedidosItens(String codEmpresa, int numPedido, int numSequencia) {
        PedItensGrade toReturn = null;
        String sql = this.getQueryAlbMontPedidosItens(numSequencia);

        try {
            PreparedStatement pstmt = getOraclePreparedStatement(sql);
            pstmt.setString(1, codEmpresa);
            pstmt.setInt(2, numPedido);
            pstmt.setInt(3, numSequencia);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                toReturn = this.popularPedItens(rs);
            }
            rs.close();
            pstmt.close();

        } catch (ClassNotFoundException ex) {
            toReturn = null;
            Logger.getLogger(AlbMontagemPedidosDAO.class.getName()).log(Level.SEVERE, null, ex);
        } catch (IOException ex) {
            toReturn = null;
            Logger.getLogger(AlbMontagemPedidosDAO.class.getName()).log(Level.SEVERE, null, ex);
        } catch (SQLException ex) {
            toReturn = null;
            Logger.getLogger(AlbMontagemPedidosDAO.class.getName()).log(Level.SEVERE, null, ex);
        }

        return toReturn;
    }

    public List<PedItensGrade> listarAlbMontPedidosItens(String codEmpresa, int numPedido) {
        List<PedItensGrade> toReturn = new LinkedList<PedItensGrade>();

        String sql = this.getQueryAlbMontPedidosItens(0);

        try {
            PreparedStatement pstmt = getOraclePreparedStatement(sql);
            pstmt.setString(1, codEmpresa);
            pstmt.setInt(2, numPedido);
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                PedItensGrade dtoGet = this.popularPedItens(rs);
                toReturn.add(dtoGet);
            }

            rs.close();
            pstmt.close();

        } catch (ClassNotFoundException ex) {
            toReturn = new LinkedList<PedItensGrade>();
            Logger.getLogger(AlbMontagemPedidosDAO.class.getName()).log(Level.SEVERE, null, ex);
        } catch (IOException ex) {
            toReturn = new LinkedList<PedItensGrade>();
            Logger.getLogger(AlbMontagemPedidosDAO.class.getName()).log(Level.SEVERE, null, ex);
        } catch (SQLException ex) {
            toReturn = new LinkedList<PedItensGrade>();
            Logger.getLogger(AlbMontagemPedidosDAO.class.getName()).log(Level.SEVERE, null, ex);
        }

        return toReturn;

    }

    private String getQueryAlbMontPedidosItens(int numSequencia) {
        // |--> #48158 - icorrea - 04/04/2019
        // | -- Adicionado campo PRE_UNIT

        String toReturn = " SELECT cod_empresa, num_pedido, num_sequencia, prz_producao, prz_entrega, cod_item_completo, "
                + "        desc_item_completa, qtd_itens, val_tabela, val_montagem, pre_unit "
                + "   FROM alb_mont_pedidos_itens pi "
                + "  WHERE cod_empresa = ? "
                + "    AND num_pedido = ? "
                + (numSequencia > 0 ? " AND num_sequencia = ? " : "");

        return toReturn;

    }

    public boolean insertAlbMontPedidosMestre(Pedido dtoPedido, List<PedItensGrade> lstInsert) {
        boolean toReturn = false;

        try {
            Connection con = DataBase.getOracleConnection(sysVariaveis.getSID());
            con.setAutoCommit(false);

            //delete alb_mont_pedidos_mestre
            String insert = " INSERT INTO alb_mont_pedidos_mestre "
                    + "        (cod_empresa, num_pedido, cod_cliente, cod_repres, observacao, num_versao) "
                    + " VALUES (?, ?, ?, ?, ?, 1) ";

            try {
                PreparedStatement pstmt = con.prepareStatement(insert);
                pstmt.setString(1, dtoPedido.getCodEmpresa());
                pstmt.setInt(2, Integer.parseInt(dtoPedido.getNumPedido()));
                pstmt.setString(3, dtoPedido.getCliente().getCodCliente());
                pstmt.setInt(4, dtoPedido.getRepresentante().getCodRepres());
                pstmt.setString(5, dtoPedido.getObservacao());
                toReturn = (pstmt.executeUpdate() == 1);

                if (!lstInsert.isEmpty()) {
                    if (toReturn) {

                        toReturn = this.insertAlbMontPedidosItens(con, lstInsert);
                    }
                }

                if (toReturn) {
                    con.commit();
                } else {
                    con.rollback();
                }

                pstmt.close();
                con.setAutoCommit(true);

            } catch (SQLException ex) {
                con.rollback();
                toReturn = false;
                Logger.getLogger(AlbMontagemPedidosDAO.class.getName()).log(Level.SEVERE, null, ex);
            }

        } catch (SQLException ex) {
            toReturn = false;
            Logger.getLogger(AlbMontagemPedidosDAO.class.getName()).log(Level.SEVERE, null, ex);
        } catch (ClassNotFoundException ex) {
            toReturn = false;
            Logger.getLogger(AlbMontagemPedidosDAO.class.getName()).log(Level.SEVERE, null, ex);
        } catch (IOException ex) {
            toReturn = false;
            Logger.getLogger(AlbMontagemPedidosDAO.class.getName()).log(Level.SEVERE, null, ex);
        }

        return toReturn;

    }

    private boolean insertAlbMontPedidosItens(Connection con, List<PedItensGrade> lstInsert) {
        // |--> #48158 - icorrea - 04/04/2019
        // | -- Adicionado campo PRE_UNIT

        boolean toReturn = false;

        String insert = " INSERT INTO alb_mont_pedidos_itens "
                + "        (cod_empresa, num_pedido, num_sequencia, prz_producao, prz_entrega, "
                + "         cod_item_completo, desc_item_completa, qtd_itens, val_tabela, val_montagem, pre_unit) "
                + " VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?) ";

        boolean erro = false;
        for (int i = 0; i < lstInsert.size() && !erro; i++) {
            PedItensGrade dtoPedGrade = lstInsert.get(i);

            try {
                PreparedStatement pstmt = con.prepareStatement(insert);
                int contParam = 1;
                pstmt.setString(contParam++, dtoPedGrade.getCodEmpresa());
                pstmt.setInt(contParam++, Integer.parseInt(dtoPedGrade.getNumPedido()));
                pstmt.setInt(contParam++, dtoPedGrade.getNumSequencia());
                pstmt.setDate(contParam++, new Data().toSQLDate(dtoPedGrade.getPrzEntregaProd(), "dd/MM/yyyy"));
                pstmt.setDate(contParam++, new Data().toSQLDate(dtoPedGrade.getPrzEntrega(), "dd/MM/yyyy"));
                //pstmt.setString(contParam++, dtoPedGrade.getCodItem()); -> #48158 - Alterado p/ getCodItemGrade()
                pstmt.setString(contParam++, dtoPedGrade.getCodItemGrade());
                pstmt.setString(contParam++, dtoPedGrade.getDescItemGrade());
                pstmt.setBigDecimal(contParam++, dtoPedGrade.getQtdTotal());
                pstmt.setBigDecimal(contParam++, dtoPedGrade.getValTabela());
                pstmt.setBigDecimal(contParam++, dtoPedGrade.getValMontagem());
                pstmt.setBigDecimal(contParam++, dtoPedGrade.getPreUnit()); // -> #48158

                toReturn = (pstmt.executeUpdate() == 1);
                if (!toReturn) {
                    erro = true;
                }

                pstmt.close();

            } catch (SQLException ex) {
                erro = true;
                toReturn = false;
                Logger.getLogger(AlbMontagemPedidosDAO.class.getName()).log(Level.SEVERE, null, ex);
            }

        }

        return toReturn;
    }

    public boolean updateAlbMontPedidosMestre(Pedido dtoPedido, List<PedItensGrade> lstInserts, List<PedItensGrade> lstUpdates) {
        boolean toReturn = false;
        int numVersao = dtoPedido.getNumVersao();

        if (lstInserts.size() > 0 || lstUpdates.size() > 0) {
            numVersao++;
        }

        try {
            Connection con = DataBase.getOracleConnection(sysVariaveis.getSID());
            con.setAutoCommit(false);

            String update = " UPDATE alb_mont_pedidos_mestre "
                    + "    SET observacao = ? "
                    + (numVersao > dtoPedido.getNumVersao() ? ", num_versao = ? " : "")
                    + "  WHERE cod_empresa = ? "
                    + "    AND num_pedido = ? ";

            int contParam = 1;
            PreparedStatement pstmt = con.prepareStatement(update);
            pstmt.setString(contParam++, dtoPedido.getObservacao());
            if (numVersao > dtoPedido.getNumVersao()) {
                pstmt.setInt(contParam++, numVersao);
            }
            pstmt.setString(contParam++, dtoPedido.getCodEmpresa());
            pstmt.setInt(contParam++, Integer.parseInt(dtoPedido.getNumPedido()));
            toReturn = (pstmt.executeUpdate() == 1);

            if (lstInserts.size() > 0 || lstUpdates.size() > 0) {

                if (toReturn) {
                    if (lstInserts.size() > 0) {
                        toReturn = this.insertAlbMontPedidosItens(con, lstInserts);
                    }
                    if (toReturn) {
                        if (lstUpdates.size() > 0) {
//                            toReturn = this.updateAlbMontPedidosItens(con, lstUpdates);
                            toReturn = this.deleteAlbMontPedidosItens(con, lstUpdates);
                            toReturn = this.insertAlbMontPedidosItens(con, lstInserts);
                        }
                    }
                }

            }

            if (toReturn) {
                con.commit();
            } else {
                con.rollback();
            }

            pstmt.close();
            con.setAutoCommit(true);

        } catch (SQLException ex) {
            Logger.getLogger(AlbMontagemPedidosDAO.class.getName()).log(Level.SEVERE, null, ex);
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(AlbMontagemPedidosDAO.class.getName()).log(Level.SEVERE, null, ex);
        } catch (IOException ex) {
            Logger.getLogger(AlbMontagemPedidosDAO.class.getName()).log(Level.SEVERE, null, ex);
        }

        return toReturn;
    }

    private boolean updateAlbMontPedidosItens(Connection con, List<PedItensGrade> lstUpdates) {
        // |--> #48158 - icorrea - 04/04/2019
        // | -- Adicionado campo PRE_UNIT

        boolean toReturn = false;
        boolean erro = false;

        for (int i = 0; i < lstUpdates.size() && !erro; i++) {
            PedItensGrade dtoGet = lstUpdates.get(i);

            String update = " UPDATE alb_mont_pedidos_itens "
                    + "    SET prz_producao = ?, "
                    + "        prz_entrega = ?, "
                    + "        cod_item_completo = ?, "
                    + "        desc_item_completa = ?, "
                    + "        qtd_itens = ?, "
                    + "        val_tabela = ?, "
                    + "        val_montagem = ?, "
                    + "        pre_unit = ? "
                    + "  WHERE cod_empresa = ? "
                    + "    AND num_pedido = ? "
                    + "    AND num_sequencia = ? ";

            try {
                PreparedStatement pstmt = con.prepareStatement(update);
                int contParam = 1;
                pstmt.setDate(contParam++, new Data().toSQLDate(dtoGet.getPrzEntregaProd(), "dd/MM/yyyy"));
                pstmt.setDate(contParam++, new Data().toSQLDate(dtoGet.getPrzEntrega(), "dd/MM/yyyy"));
                //pstmt.setString(contParam++, dtoGet.getCodItem()); -> #48158 - Alterado p/ getCodItemGrade()
                pstmt.setString(contParam++, dtoGet.getCodItemGrade());
                pstmt.setString(contParam++, dtoGet.getDescItemGrade());
                pstmt.setBigDecimal(contParam++, dtoGet.getQtdTotal());
                pstmt.setBigDecimal(contParam++, dtoGet.getValTabela());
                pstmt.setBigDecimal(contParam++, dtoGet.getValMontagem());
                pstmt.setBigDecimal(contParam++, dtoGet.getPreUnit());
                pstmt.setString(contParam++, dtoGet.getCodEmpresa());
                pstmt.setInt(contParam++, Integer.parseInt(dtoGet.getNumPedido()));
                pstmt.setInt(contParam++, dtoGet.getNumSequencia());
                toReturn = (pstmt.executeUpdate() == 1);
                if (!toReturn) {
                    erro = true;
                }

                pstmt.close();

            } catch (SQLException ex) {
                erro = true;
                toReturn = false;
                Logger.getLogger(AlbMontagemPedidosDAO.class.getName()).log(Level.SEVERE, null, ex);
            }

        }

        return toReturn;
    }
    
    private boolean deleteAlbMontPedidosItens(Connection con, List<PedItensGrade> lstUpdates) {
        // |--> #48158 - icorrea - 04/04/2019
        // | -- Adicionado campo PRE_UNIT
        boolean toReturn = false;
        boolean erro = false;
            PedItensGrade dtoGet = lstUpdates.get(0);
            String update = " DELETE FROM alb_mont_pedidos_itens "
                    + "  WHERE cod_empresa = ? "
                    + "  AND num_pedido = ? ";
            try {
                PreparedStatement pstmt = con.prepareStatement(update);
                int contParam = 1;
                pstmt.setString(contParam++, dtoGet.getCodEmpresa());
                pstmt.setInt(contParam++, Integer.parseInt(dtoGet.getNumPedido()));
                toReturn = (pstmt.executeUpdate() == 1);
                if (!toReturn) {
                    erro = true;
                }
                pstmt.close();
            } catch (SQLException ex) {
                erro = true;
                toReturn = false;
                Logger.getLogger(AlbMontagemPedidosDAO.class.getName()).log(Level.SEVERE, null, ex);
            }
        return toReturn;
    }

    private boolean updateNumVersaoOrdemMontagem(Connection con, String codEmpresa, int numPedido, int numVersao) {

        boolean toReturn = false;
        String update = " UPDATE alb_mont_pedidos_mestre "
                + "    SET num_versao = ? "
                + "  WHERE cod_empresa = ? "
                + "    AND num_pedido = ? ";

        try {

            PreparedStatement pstmt = con.prepareStatement(update);
            pstmt.setInt(1, numVersao);
            pstmt.setString(2, codEmpresa);
            pstmt.setInt(3, numPedido);
            toReturn = (pstmt.executeUpdate() == 1);
            pstmt.close();

        } catch (SQLException ex) {
            toReturn = false;
            Logger.getLogger(AlbMontagemPedidosDAO.class.getName()).log(Level.SEVERE, null, ex);
        }

        return toReturn;

    }

    public boolean deleteAlbMontPedidosMestre(Pedido dtoPedido, boolean deleteItens) {
        boolean toReturn = false;
        boolean ok = true;

        try {

            Connection con = DataBase.getOracleConnection(sysVariaveis.getSID());
            con.setAutoCommit(false);

            if (deleteItens) {
                ok = this.deleteAlbMontPedidosItens(con, dtoPedido.getCodEmpresa(), Integer.parseInt(dtoPedido.getNumPedido()), 0);
            }

            if (ok) {

                String delete = " DELETE FROM alb_mont_pedidos_mestre "
                        + "  WHERE cod_empresa = ? "
                        + "    AND num_pedido = ? ";

                PreparedStatement pstmt = con.prepareStatement(delete);
                pstmt.setString(1, dtoPedido.getCodEmpresa());
                pstmt.setInt(2, Integer.parseInt(dtoPedido.getNumPedido()));
                toReturn = (pstmt.executeUpdate() == 1);

                if (toReturn) {
                    con.commit();
                } else {
                    con.rollback();
                }

                pstmt.close();
                con.setAutoCommit(true);

            }

        } catch (SQLException ex) {
            toReturn = false;
            Logger.getLogger(AlbMontagemPedidosDAO.class.getName()).log(Level.SEVERE, null, ex);
        } catch (ClassNotFoundException ex) {
            toReturn = false;
            Logger.getLogger(AlbMontagemPedidosDAO.class.getName()).log(Level.SEVERE, null, ex);
        } catch (IOException ex) {
            toReturn = false;
            Logger.getLogger(AlbMontagemPedidosDAO.class.getName()).log(Level.SEVERE, null, ex);
        }

        return toReturn;

    }

    public boolean deleteListAlbMontPedidosItens(List<PedItensGrade> lstDelete) {
        boolean toReturn = false;

        if (lstDelete.size() > 0) {

            String codEmpresa = lstDelete.get(0).getCodEmpresa();
            int numPedido = Integer.parseInt(lstDelete.get(0).getNumPedido());
            int numVersao = 0;

            try {

                Connection con = DataBase.getOracleConnection(sysVariaveis.getSID());
                con.setAutoCommit(false);

                boolean erro = false;
                for (int i = 0; i < lstDelete.size() && !erro; i++) {

                    PedItensGrade dtoPedItens = lstDelete.get(i);
                    toReturn = this.deleteAlbMontPedidosItens(con, dtoPedItens.getCodEmpresa(),
                            Integer.parseInt(dtoPedItens.getNumPedido()), dtoPedItens.getNumSequencia());
                    if (!toReturn) {
                        erro = true;
                    }

                }

                if (toReturn) {

                    toReturn = false;
                    Pedido dtoGet = new AlbMontagemPedidosDAO().getAlbMontPedidosMestre(codEmpresa, numPedido);
                    if (dtoGet != null) {
                        numVersao = dtoGet.getNumVersao() + 1;
                    }

                    // Atualiza versão do pedido caso tenha itens excluídos.
                    toReturn = this.updateNumVersaoOrdemMontagem(con, codEmpresa, numPedido, numVersao);

                }

                if (toReturn) {
                    con.commit();
                } else {
                    con.rollback();
                }

                con.setAutoCommit(true);

            } catch (SQLException ex) {
                Logger.getLogger(AlbMontagemPedidosDAO.class.getName()).log(Level.SEVERE, null, ex);
            } catch (ClassNotFoundException ex) {
                Logger.getLogger(AlbMontagemPedidosDAO.class.getName()).log(Level.SEVERE, null, ex);
            } catch (IOException ex) {
                Logger.getLogger(AlbMontagemPedidosDAO.class.getName()).log(Level.SEVERE, null, ex);
            }

        }

        return toReturn;
    }

    private boolean deleteAlbMontPedidosItens(Connection con, String codEmpresa, int numPedido, int numSequencia) {
        boolean toReturn = false;

        String delete = " DELETE FROM alb_mont_pedidos_itens "
                + "  WHERE cod_empresa = ? "
                + "    AND num_pedido = ? "
                + (numSequencia > 0 ? " AND num_sequencia = ? " : " ");

        try {

            PreparedStatement pstmt = con.prepareStatement(delete);
            int contParam = 1;
            pstmt.setString(contParam++, codEmpresa);
            pstmt.setInt(contParam++, numPedido);
            if (numSequencia > 0) {
                pstmt.setInt(contParam++, numSequencia);
            }
            toReturn = (pstmt.executeUpdate() >= 1);

            pstmt.close();

        } catch (SQLException ex) {
            toReturn = false;
            Logger.getLogger(AlbMontagemPedidosDAO.class.getName()).log(Level.SEVERE, null, ex);
        }

        return toReturn;
    }

    public List<PedidoMontLayout> listarPedLayout(PedidoMontLayout montLayout) {

        List<PedidoMontLayout> toReturn = new LinkedList<PedidoMontLayout>();
        String sql = " SELECT cod_empresa, cod_layout, num_pedido, nome_completo, dat_hor_cad, dat_hor_atu "
                + "   FROM alb_mont_pedidos_layout "
                + "  WHERE cod_empresa = ? "
                + (montLayout.getCodLayout() != null ? " AND cod_layout = ? " : "")
                + (montLayout.getNumPedido() != null ? " AND num_pedido = ? " : "")
                + "  ORDER BY cod_empresa, num_pedido, cod_layout ";

        try {
            PreparedStatement pstmt = DataBase.getOraclePreparedStatement(sql);
            int contParam = 1;
            pstmt.setString(contParam++, montLayout.getCodEmpresa());
            if (montLayout.getCodLayout() != null) {
                pstmt.setString(contParam++, montLayout.getCodLayout());
            }
            if (montLayout.getNumPedido() != null) {
                pstmt.setInt(contParam++, Integer.parseInt(montLayout.getNumPedido()));
            }
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                PedidoMontLayout setLayout = new PedidoMontLayout();
                setLayout.setCodEmpresa(rs.getString("cod_empresa"));
                setLayout.setCodLayout(rs.getString("cod_layout"));
                setLayout.setNumPedido(rs.getString("num_pedido"));
                setLayout.setNomeCompleto(rs.getString("nome_completo"));
                setLayout.setDatHorCad(rs.getTimestamp("dat_hor_cad"));
                setLayout.setDatHorAtu(rs.getTimestamp("dat_hor_atu"));
                toReturn.add(setLayout);
            }
            rs.close();
            pstmt.close();
        } catch (ClassNotFoundException ex) {
            toReturn.clear();
            Logger.getLogger(AlbMontagemPedidosDAO.class.getName()).log(Level.SEVERE, null, ex);
        } catch (IOException ex) {
            toReturn.clear();
            Logger.getLogger(AlbMontagemPedidosDAO.class.getName()).log(Level.SEVERE, null, ex);
        } catch (SQLException ex) {
            toReturn.clear();
            Logger.getLogger(AlbMontagemPedidosDAO.class.getName()).log(Level.SEVERE, null, ex);
        }

        return toReturn;

    }

    public boolean insertAlbMontPedidosLayout(Connection con, PedidoMontLayout montLayout) {

        boolean toReturn = false;
        String insert = " INSERT INTO alb_mont_pedidos_layout "
                + "        (cod_empresa, cod_layout, num_pedido, nome_completo, dat_hor_cad) "
                + " VALUES (?, ?, ?, ?, ?) ";

        try {
            PreparedStatement pstmt = con.prepareStatement(insert);
            int contParam = 1;
            pstmt.setString(contParam++, montLayout.getCodEmpresa());
            pstmt.setString(contParam++, montLayout.getCodLayout());
            pstmt.setString(contParam++, montLayout.getNumPedido());
            pstmt.setString(contParam++, montLayout.getNomeCompleto());
            pstmt.setTimestamp(contParam++, montLayout.getDatHorCad());
            toReturn = (pstmt.executeUpdate() == 1);
            pstmt.close();
        } catch (SQLException ex) {
            toReturn = false;
            Logger.getLogger(AlbMontagemPedidosDAO.class.getName()).log(Level.SEVERE, null, ex);
        }

        return toReturn;

    }

    public boolean alterarLayout(Connection con, PedidoMontLayout montLayoutAtu, PedidoMontLayout montLayoutNovo) {

        boolean toReturn = false;
        String update = " UPDATE alb_mont_pedidos_layout "
                + "    SET cod_layout = ?, nome_completo = ?, dat_hor_atu = ? "
                + "  WHERE cod_empresa = ? "
                + "    AND cod_layout = ? ";

        try {
            PreparedStatement pstmt = con.prepareStatement(update);
            int contParam = 1;
            pstmt.setString(contParam++, montLayoutNovo.getCodLayout());
            pstmt.setString(contParam++, montLayoutNovo.getNomeCompleto());
            pstmt.setTimestamp(contParam++, montLayoutNovo.getDatHorAtu());
            pstmt.setString(contParam++, montLayoutAtu.getCodEmpresa());
            pstmt.setString(contParam++, montLayoutAtu.getCodLayout());
            toReturn = (pstmt.executeUpdate() == 1);
            pstmt.close();
        } catch (SQLException ex) {
            toReturn = false;
            Logger.getLogger(AlbMontagemPedidosDAO.class.getName()).log(Level.SEVERE, null, ex);
        }

        return toReturn;

    }

    public boolean excluirLayout(Connection con, PedidoMontLayout montLayout) {

        boolean toReturn;
        String delete = " DELETE FROM alb_mont_pedidos_layout "
                + "  WHERE cod_empresa = ? "
                + (montLayout.getCodLayout() != null ? " AND cod_layout = ? " : "")
                + (montLayout.getNumPedido() != null ? " AND num_pedido = ? " : "");

        try {
            PreparedStatement pstmt = con.prepareStatement(delete);
            int contParam = 1;
            pstmt.setString(contParam++, montLayout.getCodEmpresa());
            if (montLayout.getCodLayout() != null) {
                pstmt.setString(contParam++, montLayout.getCodLayout());
            }
            if (montLayout.getNumPedido() != null) {
                pstmt.setInt(contParam++, Integer.parseInt(montLayout.getNumPedido()));
            }
            toReturn = (pstmt.executeUpdate() > 0);
            pstmt.close();
        } catch (SQLException ex) {
            toReturn = false;
            Logger.getLogger(AlbMontagemPedidosDAO.class.getName()).log(Level.SEVERE, null, ex);
        }

        return toReturn;

    }

}
