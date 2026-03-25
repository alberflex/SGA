package br.com.alberflex.model.dao;

import API.sysVariaveis;
import br.com.alberflex.dba.DataBase;
import br.com.alberflex.model.dto.Empresa;
import br.com.alberflex.model.dto.Item;
import br.com.alberflex.model.dto.ItemMan;
import java.io.FileNotFoundException;;
import java.io.IOException;
import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;

/**
 * @author cmestre
 * Classe de persistência, referente à classe ...model.dto.Item
 */
// Possíveis métodos
// isEstofado(Item i);
// isMovel(Item i);
// getValorLista(Item i);
// getValorLista(Item i, int lista);
// getItem(String codItem);
// getLista();
public class ItemDAO extends DataBase {

    public ItemDAO() {
    }

    /**
     * Retorna descrição especial do item contida em ITEM_ESP.
     *
     * @author Vinicius Serpa
     * @since 29/10/2008
     * @version 2
     * @param codEmpresa - Cód. Empresa
     * @param codItem - Item que será verificado.
     * @return Retorna a descrição especial do pedido.
     * @update 24/01/2020
     */
    public boolean isAtivo(String codEmpresa, String codItem) {
        String situacao = "N";

        String sql = "select ies_situacao "
                + "from item "
                + "where cod_empresa = ? "
                + "and cod_item = ? ";
        try {
            PreparedStatement stmt = getOraclePreparedStatement(sql);
            stmt.setString(1, codEmpresa);
            stmt.setString(2, codItem);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                situacao = rs.getString("ies_situacao");
            }
            rs.close();
            stmt.close();
        } catch (Exception ex) {
            ex.printStackTrace();
        }

        return situacao.equals("A");
    }

    public boolean isCtrlEstoque(String codEmpresa, String codItem) {
        String situacao = "N";

        String sql = "select IES_CTR_ESTOQUE "
                + "from item "
                + "where cod_empresa = ? "
                + "and cod_item = ? ";
        try {
            PreparedStatement stmt = getOraclePreparedStatement(sql);
            stmt.setString(1, codEmpresa);
            stmt.setString(2, codItem);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                situacao = rs.getString("IES_CTR_ESTOQUE");
            }
            rs.close();
            stmt.close();
        } catch (Exception ex) {
            ex.printStackTrace();
        }

        return situacao.equals("S");
    }
    
    public String getDescricaoEspecial(Item i) throws SQLException, ClassNotFoundException, IOException {
        String descricao = "";
        String sql =
                " SELECT   ie.des_esp_item "
                + " FROM     logix.item_esp ie "
                + " WHERE    ie.cod_empresa = ? "
                + " AND      trim(ie.cod_item) = trim(?) ";
        PreparedStatement stmt = getOraclePreparedStatement(sql);
        stmt.setString(1, i.getEmpresa().getCodEmpresa());
        stmt.setString(2, i.getCodItem());
        ResultSet rs = stmt.executeQuery();
        while (rs.next()) {
            descricao = descricao + " " + rs.getString("des_esp_item");
        }
        rs.close();
        stmt.close();
        return descricao;
    }

    public List<Item> getFO(String codempresa) {
        List<Item> fo = new LinkedList<Item>();
        try {
            String sql = " SELECT  COD_ITEM, "
                    + "         COD_GRADE_1, "
                    + "         COD_GRADE_2, "
                    + "         COD_GRADE_3, "
                    + "         COD_GRADE_4, "
                    + "         COD_GRADE_5  "
                    + " FROM    ALB_ITENS_FO  "
                    + " WHERE   COD_EMPRESA = ? "
                    + " order by cod_item, cod_grade_1, cod_grade_2, cod_grade_3, cod_grade_4, cod_grade_5 ";

            PreparedStatement stmt = (new DataBase()).getOraclePreparedStatement(sql);
            stmt.setString(1, codempresa);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                Item item = new Item();
                item.setCodItem(rs.getString("COD_ITEM"));
                item.setCodGrade1(rs.getString("COD_GRADE_1"));
                item.setCodGrade2(rs.getString("COD_GRADE_2"));
                item.setCodGrade3(rs.getString("COD_GRADE_3"));
                item.setCodGrade4(rs.getString("COD_GRADE_4"));
                item.setCodGrade5(rs.getString("COD_GRADE_5"));
                fo.add(item);
            }
            stmt.close();
            rs.close();

        } catch (ClassNotFoundException ex) {
            Logger.getLogger(ItemDAO.class.getName()).log(Level.SEVERE, null, ex);
        } catch (FileNotFoundException ex) {
            Logger.getLogger(ItemDAO.class.getName()).log(Level.SEVERE, null, ex);
        } catch (IOException ex) {
            Logger.getLogger(ItemDAO.class.getName()).log(Level.SEVERE, null, ex);
        } catch (SQLException ex) {
            Logger.getLogger(ItemDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
        return fo;

    }

    public boolean getItemFO(Item it) {
        boolean fo = false;
        try {
            String sql = " SELECT  COD_ITEM "
                    + " FROM    ITEM "
                    + " WHERE   COD_EMPRESA = '" + it.getEmpresa().getCodEmpresa() + "'"
                    + " AND     COD_ITEM = '" + it.getCodItem() + "'";

            PreparedStatement stmt = (new DataBase()).getOraclePreparedStatement(sql);
            int resutl = stmt.executeUpdate();
            if (resutl > 0) {
                fo = true;
            }

            stmt.close();

        } catch (ClassNotFoundException ex) {
            Logger.getLogger(ItemDAO.class.getName()).log(Level.SEVERE, null, ex);
        } catch (FileNotFoundException ex) {
            Logger.getLogger(ItemDAO.class.getName()).log(Level.SEVERE, null, ex);
        } catch (IOException ex) {
            Logger.getLogger(ItemDAO.class.getName()).log(Level.SEVERE, null, ex);
        } catch (SQLException ex) {
            Logger.getLogger(ItemDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
        return fo;

    }

    public boolean setFO(Item it) {
        boolean toReturn = false;
        try {

            String sql = " INSERT INTO ALB_ITENS_FO (COD_ITEM, COD_GRADE_1, COD_GRADE_2, COD_GRADE_3, COD_GRADE_4, COD_GRADE_5, COD_EMPRESA) "
                    + " VALUES('" + it.getCodItem() + "', '" + it.getCodGrade1() + "', '" + it.getCodGrade2() + "', '" + it.getCodGrade3() + "', '" + it.getCodGrade4() + "', '" + it.getCodGrade5() + "', '" + it.getEmpresa().getCodEmpresa() + "')";

            PreparedStatement stmt = (new DataBase()).getOraclePreparedStatement(sql);
            int ins = stmt.executeUpdate();
            if (ins > 0) {
                toReturn = true;
            }
            stmt.close();
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(ItemDAO.class.getName()).log(Level.SEVERE, null, ex);
        } catch (FileNotFoundException ex) {
            Logger.getLogger(ItemDAO.class.getName()).log(Level.SEVERE, null, ex);
        } catch (IOException ex) {
            Logger.getLogger(ItemDAO.class.getName()).log(Level.SEVERE, null, ex);
        } catch (SQLException ex) {
            Logger.getLogger(ItemDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
        return toReturn;
    }

    public boolean delFO(Item it) {
        boolean toReturn = false;
        try {

            String sql = " DELETE FROM ALB_ITENS_FO "
                    + " WHERE COD_ITEM = ? "
                    + " AND   COD_GRADE_1 = ? "
                    + " AND   COD_GRADE_2 = ? "
                    + " AND   COD_GRADE_3 = ? "
                    + " AND   COD_GRADE_4 = ? "
                    + " AND   COD_GRADE_5 = ? "
                    + " AND   COD_EMPRESA = ? ";

            PreparedStatement stmt = (new DataBase()).getOraclePreparedStatement(sql);
            stmt.setString(1, it.getCodItem());
            stmt.setString(2, it.getCodGrade1());
            stmt.setString(3, it.getCodGrade2());
            stmt.setString(4, it.getCodGrade3());
            stmt.setString(5, it.getCodGrade4());
            stmt.setString(6, it.getCodGrade5());
            stmt.setString(7, it.getEmpresa().getCodEmpresa());
            int del = stmt.executeUpdate();
            if (del > 0) {
                toReturn = true;
            }

        } catch (ClassNotFoundException ex) {
            Logger.getLogger(ItemDAO.class.getName()).log(Level.SEVERE, null, ex);
        } catch (FileNotFoundException ex) {
            Logger.getLogger(ItemDAO.class.getName()).log(Level.SEVERE, null, ex);
        } catch (IOException ex) {
            Logger.getLogger(ItemDAO.class.getName()).log(Level.SEVERE, null, ex);
        } catch (SQLException ex) {
            Logger.getLogger(ItemDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
        return toReturn;
    }

    /**
     * Retorna relação de itens do Fast Office (alb_itens_fo).
     *
     * @author Vinicius Serpa
     * @since 24/03/2009
     * @version 1
     * @return Itens do Fast Office
     */
    public List<Item> getItensEstoqueFastOffice(String codEmpresa) throws SQLException, ClassNotFoundException, IOException {
        List<Item> estoq = new ArrayList<Item>();
        String sql = " SELECT  DISTINCT IFO.COD_ITEM, "
                + "         NVL(IT.DEN_ITEM_REDUZ, 'SEM CADASTRO DE ITEM') DEN_ITEM_REDUZ, "
                + "         NVL(EFO.SALDO, 0) SALDO, "
                + "         NVL(IFO.COD_GRADE_1, ' ') COD_GRADE_1, "
                + "         NVL(IFO.COD_GRADE_2, ' ') COD_GRADE_2, "
                + "         NVL(IFO.COD_GRADE_3, ' ') COD_GRADE_3, "
                + "         NVL(IFO.COD_GRADE_4, ' ') COD_GRADE_4, "
                + "         NVL(IFO.COD_GRADE_5, ' ') COD_GRADE_5 "
                + " FROM    LOGIX.ALB_ITENS_FO IFO,"
                + "         LOGIX.ALB_ESTOQUE_FO EFO,  "
                + "         LOGIX.ITEM IT "
                + " WHERE   IFO.COD_EMPRESA = EFO.COD_EMPRESA "
                + " and     TRIM(IFO.COD_ITEM) = TRIM(EFO.COD_ITEM) "
                + " AND     IFO.COD_GRADE_1 = EFO.COD_GRADE_1 "
                + " AND     IFO.COD_GRADE_2 = EFO.COD_GRADE_2 "
                + " AND     IFO.COD_GRADE_3 = EFO.COD_GRADE_3 "
                + " AND     IFO.COD_GRADE_4 = EFO.COD_GRADE_4 "
                + " AND     IFO.COD_GRADE_5 = EFO.COD_GRADE_5 "
                + " AND     TRIM(EFO.COD_ITEM) = TRIM(IT.COD_ITEM)"
                + " AND     TRIM(IFO.COD_ITEM) = TRIM(IT.COD_ITEM) "
                + " and     IFO.COD_EMPRESA = ? "
                + " ORDER   BY TRIM(IFO.COD_ITEM) ";
        PreparedStatement ps = getOraclePreparedStatement(sql);
        ps.setString(1, codEmpresa);
        ResultSet rs = ps.executeQuery();
        while (rs.next()) {
            Item item = new Item();
            item.setCodItem(rs.getString("COD_ITEM"));
            item.setDenItemReduz(rs.getString("DEN_ITEM_REDUZ"));
            item.setCodGrade1(rs.getString("COD_GRADE_1"));
            item.setCodGrade2(rs.getString("COD_GRADE_2"));
            item.setCodGrade3(rs.getString("COD_GRADE_3"));
            item.setCodGrade4(rs.getString("COD_GRADE_4"));
            item.setCodGrade5(rs.getString("COD_GRADE_5"));
            item.setQtdPecasSolic(rs.getInt("SALDO"));
            estoq.add(item);
        }
        rs.close();
        return estoq;
    }

    /**
     * Retorna qtd de itens requisitados do pedido (qtd_pecas_solic).
     *
     * @author Vinicius Serpa
     * @since 26/02/2009
     * @version 1
     * @param codEmpresa Empresa do item.
     * @param codItem Item que será verificado.
     * @param numSequencia Sequencia do item no Pedido.
     * @param numPedido Pedido que será verificado.
     * @return Retorna a quantidade de pecas solicitadas de um item em um
     * pedido.
     */
    public int getQtdPecasSolic(String codEmpresa, String numPedido, String codItem, int numSequencia) throws SQLException, ClassNotFoundException, IOException {
        int qtdPecasSolic = 0;
        String sql =
                " SELECT   pi.qtd_pecas_solic "
                + " FROM     logix.ped_itens pi "
                + " WHERE    pi.cod_empresa = ? "
                + " AND      pi.num_pedido = ? "
                + " AND      trim(pi.cod_item) = trim(?) "
                + " AND      pi.num_sequencia = ? "
                + " UNION "
                + " SELECT   pi.qtd_pecas_solic "
                + " FROM     logix.ped_itens_hist pi "
                + " WHERE    pi.cod_empresa = ? "
                + " AND      pi.num_pedido = ? "
                + " AND      trim(pi.cod_item) = trim(?) "
                + " AND      pi.num_sequencia = ? ";
        PreparedStatement stmt = getOraclePreparedStatement(sql);
        stmt.setString(1, codEmpresa);
        stmt.setString(2, numPedido);
        stmt.setString(3, codItem);
        stmt.setInt(4, numSequencia);
        stmt.setString(5, codEmpresa);
        stmt.setString(6, numPedido);
        stmt.setString(7, codItem);
        stmt.setInt(8, numSequencia);
        ResultSet rs = stmt.executeQuery();
        while (rs.next()) {
            qtdPecasSolic = rs.getInt("qtd_pecas_solic");
        }
        rs.close();
        stmt.close();
        return qtdPecasSolic;
    }

    /**
     * Retorna qtd de itens calcelados do pedido (qtd_pecas_cancel).
     *
     * @author Vinicius Serpa
     * @since 18/03/2009
     * @version 1
     * @param codEmpresa Empresa do item.
     * @param codItem Item que será verificado.
     * @param numPedido Pedido que será verificado.
     * @return Retorna a quantidade de pecas solicitadas de um item em um
     * pedido.
     */
    public int getQtdPecasCancel(String codEmpresa, String numPedido, String codItem) throws SQLException, ClassNotFoundException, IOException {
        int qtdPecasCancel = 0;
        String sql =
                " SELECT   pi.qtd_pecas_solic "
                + " FROM     logix.ped_itens pi "
                + " WHERE    pi.cod_empresa = ? "
                + " AND      pi.num_pedido = ? "
                + " AND      trim(pi.cod_item) = trim(?) "
                + " UNION "
                + " SELECT   pi.qtd_pecas_solic "
                + " FROM     logix.ped_itens_hist pi "
                + " WHERE    pi.cod_empresa = ? "
                + " AND      pi.num_pedido = ? "
                + " AND      trim(pi.cod_item) = trim(?) ";
        PreparedStatement stmt = getOraclePreparedStatement(sql);
        stmt.setString(1, codEmpresa);
        stmt.setString(2, numPedido);
        stmt.setString(3, codItem);
        stmt.setString(5, codEmpresa);
        stmt.setString(6, numPedido);
        stmt.setString(7, codItem);
        ResultSet rs = stmt.executeQuery();
        while (rs.next()) {
            qtdPecasCancel = rs.getInt("qtd_pecas_cancel");
        }
        rs.close();
        stmt.close();
        return qtdPecasCancel;
    }

    /**
     * Retorna qtd de itens apontados (alb_pedido_producao).
     *
     * @author Vinicius Serpa
     * @since 26/02/2009
     * @version 2
     * @param codEmpresa Empresa do item.
     * @param codItem Item que será verificado.
     * @param numSequencia Sequencia do item no Pedido.
     * @param numPedido Pedido que será verificado.
     * @param codOperacao Operacao que será verificada.
     * @return Retorna a quantidade de pecas apontadas de um item em um pedido.
     */
    public int getQtdPecasApontadas(String codEmpresa, String numPedido, String codItem, int numSequencia, String codOperacao) throws SQLException, ClassNotFoundException, IOException {
        int qtd = 0;
        String sql =
                " SELECT   Sum(qtde_apon) qtd "
                + " FROM     logix.alb_pedido_producao "
                + " WHERE    cod_empresa = ? "
                + " AND      num_pedido = ? "
                + " AND      cod_operacao = ? "
                + " AND      num_sequencia = ? "
                + " AND      trim(cod_item) = trim(?) ";
        PreparedStatement stmt = getOraclePreparedStatement(sql);
        stmt.setString(1, codEmpresa);
        stmt.setString(2, numPedido);
        stmt.setString(3, codOperacao);
        stmt.setInt(4, numSequencia);
        stmt.setString(5, codItem);
        ResultSet rs = stmt.executeQuery();
        while (rs.next()) {
            qtd = rs.getInt("qtd");
        }
        rs.close();
        stmt.close();
        return qtd;
    }

    /**
     * Verifica se um item existe em um pedido.
     *
     * @author Vinicius Serpa
     * @since 26/02/2009
     * @version 1
     * @param codEmpresa Empresa do item.
     * @param codItem Item que será verificado.
     * @param numSequencia Sequencia do item no Pedido.
     * @param numPedido Pedido que será verificado.
     * @return Retorna true se o item existir, false caso contrário.
     */
    public boolean isValidoNoPedido(String codEmpresa, String numPedido, String codItem) throws SQLException, ClassNotFoundException, IOException {
        boolean valido = false;
        String sql = "";
        sql =
                " SELECT   pi.num_pedido "
                + " FROM     logix.ped_itens pi "
                + " WHERE    pi.cod_empresa = ? "
                + " AND      pi.num_pedido = ? "
                + " AND      trim(pi.cod_item) = trim(?) "
                + " UNION "
                + " SELECT   pi.num_pedido "
                + " FROM     logix.ped_itens_hist pi "
                + " WHERE    pi.cod_empresa = ? "
                + " AND      pi.num_pedido = ? "
                + " AND      trim(pi.cod_item) = trim(?) ";
        PreparedStatement stmt = getOraclePreparedStatement(sql);
        stmt.setString(1, codEmpresa);
        stmt.setString(2, numPedido);
        stmt.setString(3, codItem);
        stmt.setString(4, codEmpresa);
        stmt.setString(5, numPedido);
        stmt.setString(6, codItem);
        ResultSet rs = stmt.executeQuery();
        if (rs.next()) {
            valido = true;
        }
        rs.close();
        stmt.close();
        return valido;
    }

    /**
     * Método aponta quantidade de itens
     *
     * @author Vinicius Serpa
     * @since 26/02/2009
     * @version 1
     * @param codEmpresa Empresa do item.
     * @param codItem Item que será verificado.
     * @param numSequencia Sequencia do item no Pedido.
     * @param numPedido Pedido que será verificado.
     * @param codOperacao Operacao que será verificada.
     * @param qtd Quantidade que será apontada.
     * @param usuario Usuário que está apontando.
     * @return Retorna a quantidade de pecas apontadas de um item em um pedido.
     */
    public boolean apontar(String codEmpresa, String numPedido, String codItem, int numSequencia, String codOperacao, int qtd, String usuario) throws SQLException, ClassNotFoundException, IOException {
        boolean ok = true;
        ItemDAO itemDAO = new ItemDAO();
        if (ok) {
            int qtdPecasSolic = itemDAO.getQtdPecasSolic(codEmpresa, numPedido, codItem, numSequencia);
            int qtdPecasApontadas = itemDAO.getQtdPecasApontadas(codEmpresa, numPedido, codItem, numSequencia, codOperacao);
            if (qtdPecasApontadas + qtd > qtdPecasSolic) {
                JOptionPane.showMessageDialog(null, "A quantidade a ser apontada ultrapassou a quantidade de itens não apontados do pedido!");
                ok = false;
            }
        }
        if (ok) {
            String sql =
                    " INSERT   INTO logix.alb_pedido_producao (cod_empresa, num_pedido, cod_item, num_sequencia, cod_operacao, qtde_apon, data, usuario) "
                    + " VALUES   (?, ?, ?, ?, ?, ?, sysdate, ?) ";
            PreparedStatement stmt = getOraclePreparedStatement(sql);
            stmt.setString(1, codEmpresa);
            stmt.setString(2, numPedido);
            stmt.setString(3, codItem);
            stmt.setInt(4, numSequencia);
            stmt.setString(5, codOperacao);
            stmt.setInt(6, qtd);
            stmt.setString(7, usuario);
            stmt.execute();
            ok = true;
            stmt.close();
        }
        return ok;
    }

    /**
     * Método recupera o saldo que o FO ja possui.
     *
     * @author Tsutilo
     * @since 19/10/2009
     * @version 1
     * @param codItem Codigo do item.
     * @param grade1 Grade 1 do item.
     * @param grade2 Grade 2 do item.
     * @param grade3 Grade 3 do item.
     * @param grade4 Grade 4 do item.
     * @param grade5 Grade 5 do item.
     * @return Retorna a quantidade do saldo de um item do FO.
     */
    public int buscarSaldoFO(String codItem, String grade1, String grade2,
            String grade3, String grade4, String grade5, String codEmpresa) throws SQLException, ClassNotFoundException, IOException {
        int saldo = 0;
        String sql = "  SELECT   saldo "
                + "  FROM     alb_estoque_fo  "
                + "  WHERE    cod_item = ? "
                + "  AND      cod_grade_1 = ? "
                + "  AND      cod_grade_2 = ? "
                + "  AND      cod_grade_3 = ? "
                + "  AND      cod_grade_4 = ? "
                + "  AND      cod_grade_5 = ? "
                + "  and      cod_empresa = ? ";
        PreparedStatement stmt = getOraclePreparedStatement(sql);
        stmt.setString(1, codItem);
        stmt.setString(2, grade1);
        stmt.setString(3, grade2);
        stmt.setString(4, grade3);
        stmt.setString(5, grade4);
        stmt.setString(6, grade5);
        stmt.setString(7, codEmpresa);
        ResultSet rs = stmt.executeQuery();
        while (rs.next()) {
            saldo = rs.getInt("saldo");
        }
        rs.close();
        stmt.close();
        return saldo;
    }

    /**
     * Método recupera o saldo que o FO ja possui.
     *
     * @author Tsutilo
     * @since 19/10/2009
     * @version 1
     * @param codItem Codigo do item.
     * @param grade1 Grade 1 do item.
     * @param grade2 Grade 2 do item.
     * @param grade3 Grade 3 do item.
     * @param grade4 Grade 4 do item.
     * @param grade5 Grade 5 do item.
     * @return Retorna a quantidade do saldo de um item do FO.
     */
    public List<Item> verificaFO(String codItem, String grade1, String grade2,
            String grade3, String grade4, String grade5, String codEmpresa) throws SQLException, ClassNotFoundException, IOException {
        List<Item> estoqUnico = new ArrayList<Item>();
        String sql = " SELECT     IFO.COD_ITEM, "
                + "         NVL(IT.DEN_ITEM_REDUZ, 'SEM CADASTRO DE ITEM') DEN_ITEM_REDUZ, "
                + "         NVL(EFO.SALDO, 0) SALDO, "
                + "         NVL(IFO.COD_GRADE_1, ' ') COD_GRADE_1, "
                + "         NVL(IFO.COD_GRADE_2, ' ') COD_GRADE_2, "
                + "         NVL(IFO.COD_GRADE_3, ' ') COD_GRADE_3, "
                + "         NVL(IFO.COD_GRADE_4, ' ') COD_GRADE_4, "
                + "         NVL(IFO.COD_GRADE_5, ' ') COD_GRADE_5 "
                + " FROM    LOGIX.ALB_ITENS_FO IFO,"
                + "         LOGIX.ALB_ESTOQUE_FO EFO,  "
                + "         LOGIX.ITEM IT "
                + " WHERE   ifo.cod_empresa = efo.cod_empresa "
                + " and     TRIM(IFO.COD_ITEM) = TRIM(EFO.COD_ITEM) "
                + " AND     IFO.COD_GRADE_1 = EFO.COD_GRADE_1 "
                + " AND     IFO.COD_GRADE_2 = EFO.COD_GRADE_2 "
                + " AND     IFO.COD_GRADE_3 = EFO.COD_GRADE_3 "
                + " AND     IFO.COD_GRADE_4 = EFO.COD_GRADE_4 "
                + " AND     IFO.COD_GRADE_5 = EFO.COD_GRADE_5 "
                + " AND     TRIM(EFO.COD_ITEM) = TRIM(IT.COD_ITEM)"
                + " AND     TRIM(IFO.COD_ITEM) = TRIM(IT.COD_ITEM) "
                + " AND     EFO.COD_ITEM = ? "
                + " AND     EFO.COD_GRADE_1 = ? "
                + " AND     EFO.COD_GRADE_2 = ? "
                + " AND     EFO.COD_GRADE_3 = ? "
                + " AND     EFO.COD_GRADE_4 = ? "
                + " AND     EFO.COD_GRADE_5 = ? "
                + " and     ifo.cod_empresa = ? "
                + " ORDER   BY TRIM(IFO.COD_ITEM) ";
        PreparedStatement stmt = getOraclePreparedStatement(sql);
        stmt.setString(1, codItem);
        stmt.setString(2, grade1);
        stmt.setString(3, grade2);
        stmt.setString(4, grade3);
        stmt.setString(5, grade4);
        stmt.setString(6, grade5);
        stmt.setString(7, codEmpresa);
        ResultSet rs = stmt.executeQuery();
        while (rs.next()) {
            Item item = new Item();
            item.setCodItem(rs.getString("COD_ITEM"));
            item.setDenItemReduz(rs.getString("DEN_ITEM_REDUZ"));
            item.setCodGrade1(rs.getString("COD_GRADE_1"));
            item.setCodGrade2(rs.getString("COD_GRADE_2"));
            item.setCodGrade3(rs.getString("COD_GRADE_3"));
            item.setCodGrade4(rs.getString("COD_GRADE_4"));
            item.setCodGrade5(rs.getString("COD_GRADE_5"));
            item.setQtdPecasSolic(rs.getInt("SALDO"));
            estoqUnico.add(item);
        }
        rs.close();
        stmt.close();
        return estoqUnico;
    }

    /**
     * Método que atualiza o saldo de item de Fast Office
     *
     * @author Tiago Sutilo
     * @since 18/01/2010
     * @version 1
     * @param codItem Item que será inserido.
     * @param grade1 Grade1 que será verificado.
     * @param grade2 Grade2 que será verificado.
     * @param grade3 Grade3 que será verificado.
     * @param grade4 Grade4 que será verificado.
     * @param grade5 Grade5 que será verificado.
     * @param saldo Insere um daldo para o item do Fast Office.
     * @return Retorna uma variavel ok com um valor boolean.
     */
    public boolean atualizaSaldoFastOffice(String codItem, int saldo, String grade1, String grade2,
            String grade3, String grade4, String grade5, String codEmpresa) throws SQLException, ClassNotFoundException, IOException {
        boolean ok = false;
        String sql = "";
        sql = " UPDATE  ALB_ESTOQUE_FO "
                + " SET     SALDO = ? "
                + " WHERE   COD_ITEM = ? "
                + " AND     COD_GRADE_1 = ? "
                + " AND     COD_GRADE_2 = ? "
                + " AND     COD_GRADE_3 = ? "
                + " AND     COD_GRADE_4 = ? "
                + " AND     COD_GRADE_5 = ? "
                + " and     cod_empresa = ? ";
        PreparedStatement stmt = getOraclePreparedStatement(sql);
        stmt.setInt(1, saldo);
        stmt.setString(2, codItem);
        stmt.setString(3, grade1);
        stmt.setString(4, grade2);
        stmt.setString(5, grade3);
        stmt.setString(6, grade4);
        stmt.setString(7, grade5);
        stmt.setString(8, codEmpresa);
        ResultSet rs = stmt.executeQuery();
        while (rs.next()) {
            ok = true;
        }
        JOptionPane.showMessageDialog(null, "Saldo do item do Fast Office Atualizado");
        rs.close();
        stmt.close();
        return ok;
    }

    /**
     * Método insere saldo de item de Fast Office
     *
     * @author Tiago Sutilo
     * @since 24/10/2009
     * @version 1
     * @param codItem Item que será inserido.
     * @param grade1 Grade1 que será verificado.
     * @param grade2 Grade2 que será verificado.
     * @param grade3 Grade3 que será verificado.
     * @param grade4 Grade4 que será verificado.
     * @param grade5 Grade5 que será verificado.
     * @param saldo Insere um daldo para o item do Fast Office.
     * @return Retorna uma variavel ok com um valor boolean.
     */
    public boolean inserirSaldoFastOffice(String codItem, int saldo, String grade1, String grade2,
            String grade3, String grade4, String grade5, String codEmpresa) throws SQLException, ClassNotFoundException, IOException {
        boolean ok = false;
        String sql = "";
        sql = " INSERT INTO ALB_ESTOQUE_FO(COD_ITEM, "
                + "                            SALDO, "
                + "                            COD_GRADE_1, "
                + "                            COD_GRADE_2, "
                + "                            COD_GRADE_3, "
                + "                            COD_GRADE_4, "
                + "                            COD_GRADE_5, "
                + "                            COD_EMPRESA )"
                + "                     VALUES(?, ?, ?, ?, ?, ?, ?, ?)";
        PreparedStatement stmt = getOraclePreparedStatement(sql);
        stmt.setString(1, codItem);
        stmt.setInt(2, saldo);
        stmt.setString(3, grade1);
        stmt.setString(4, grade2);
        stmt.setString(5, grade3);
        stmt.setString(6, grade4);
        stmt.setString(7, grade5);
        stmt.setString(8, codEmpresa);
        ResultSet rs = stmt.executeQuery();
        while (rs.next()) {
            ok = true;
        }
        JOptionPane.showMessageDialog(null, "Item do Fast Office inserido com sucesso");
        rs.close();
        stmt.close();
        return ok;
    }

    /**
     * Verifica se um item pertence ao Fast Office (alb_itens_fo)
     *
     * @author Vinicius Serpa
     * @since 25/03/2009
     * @version 1
     * @param codItem Item que será verificado.
     * @param grade1 Grade1 que será verificado.
     * @param grade2 Grade2 que será verificado.
     * @param grade3 Grade3 que será verificado.
     * @param grade4 Grade4 que será verificado.
     * @param grade5 Grade5 que será verificado.
     * @return Retorna true se o item existir, false caso contrário.
     */
    public boolean isFastOffice(String codItem, String grade1, String grade2,
            String grade3, String grade4, String grade5, String codEmpresa) throws SQLException, ClassNotFoundException, IOException {
        boolean fastOffice = false;
        String sql = "";
        sql =
                "  SELECT   COD_ITEM, "
                + "           COD_GRADE_1, "
                + "           COD_GRADE_2, "
                + "           COD_GRADE_3, "
                + "           COD_GRADE_4, "
                + "           COD_GRADE_5  "
                + "  FROM     ALB_ITENS_FO  "
                + "  WHERE    COD_ITEM = ? "
                + "  AND      COD_GRADE_1 = ? "
                + "  AND      COD_GRADE_2 = ? "
                + "  AND      COD_GRADE_3 = ? "
                + "  AND      COD_GRADE_4 = ? "
                + "  AND      COD_GRADE_5 = ? "
                + " and       cod_empresa = ? ";

        PreparedStatement stmt = getOraclePreparedStatement(sql);
        stmt.setString(1, codItem);
        stmt.setString(2, grade1);
        stmt.setString(3, grade2);
        stmt.setString(4, grade3);
        stmt.setString(5, grade4);
        stmt.setString(6, grade5);
        stmt.setString(7, codEmpresa);
        ResultSet rs = stmt.executeQuery();
        if (rs.next()) {
            fastOffice = true;
        }
        rs.close();
        stmt.close();
        return fastOffice;
    }

    /**
     * Verifica se um item é estofado
     *
     * @author Vinicius Serpa
     * @since 02/04/2009
     * @version 1
     * @param codItem Item que será verificado.
     * @return Retorna true se o item for estofado, false caso contrário.
     */
    public boolean isEstofado(String codItem, String codEmpresa) throws SQLException, ClassNotFoundException, IOException {
        boolean estofado = false;
        String sql =
                " SELECT   i.cod_item "
                + " FROM     logix.item i "
                + " WHERE    i.cod_familia IN ('049', '050', '051', '052', '053', '054','055','056') "
                + " AND      i.cod_item not in ('500010.00', '500020.00') "
                + " AND      trim(i.cod_item) = trim(?) "
                + " and      i.cod_empresa = ? ";
        PreparedStatement stmt = getOraclePreparedStatement(sql);
        stmt.setString(1, codItem);
        stmt.setString(2, codEmpresa);
        ResultSet rs = stmt.executeQuery();
        if (rs.next()) {
            estofado = true;
        }
        rs.close();
        stmt.close();
        return estofado;
    }

    /**
     * Verifica se um item é móvel
     *
     * @author Vinicius Serpa
     * @since 02/04/2009
     * @version 1
     * @param codItem Item que será verificado.
     * @return Retorna true se o item for móvel, false caso contrário.
     */
    public boolean isMovel(String codItem, String codEmpresa) throws SQLException, ClassNotFoundException, IOException {
        boolean movel = false;
        String sql =
                " SELECT   i.cod_item "
                + " FROM     logix.item i "
                + " WHERE    i.cod_familia NOT IN ('049', '050', '051', '052', '053', '054','055','056') "
                + " AND      i.cod_item not in ('500010.00', '500020.00') "
                + " AND      trim(p.cod_item) = trim(?) "
                + " and      i.cod_empresa = ? ";
        PreparedStatement stmt = getOraclePreparedStatement(sql);
        stmt.setString(1, codItem);
        stmt.setString(2, codEmpresa);
        ResultSet rs = stmt.executeQuery();
        if (rs.next()) {
            movel = true;
        }
        rs.close();
        stmt.close();
        return movel;
    }

    /**
     * X
     */
    public boolean isForaPlanejamento(String codEmpresa, String codItem) throws SQLException, ClassNotFoundException, IOException {
        boolean foraPlanejamento = false;
        String sql = "";
        sql =
                " SELECT  cod_item "
                + " FROM    logix.item_man "
                + " WHERE   ies_planejamento = 9 "
                + " AND     cod_empresa = ? "
                + " AND     trim(cod_item) = trim(?) ";
        PreparedStatement stmt = getOraclePreparedStatement(sql);
        stmt.setString(1, codEmpresa);
        stmt.setString(2, codItem);
        ResultSet rs = stmt.executeQuery();
        if (rs.next()) {
            foraPlanejamento = true;
        }
        rs.close();
        stmt.close();
        return foraPlanejamento;
    }

    // Verifica se o item está ativo
    public Item getItem(String codEmpresa, String codItem) {
        Item itemLocal = new Item();
        try {
            //Tabela Item
            String sql = "  SELECT   i.COD_ITEM, "
                    + "i.den_item, "
                    + "i.ies_situacao, "
                    + "i.ies_tip_item, "
                    + "i.dat_cadastro, "
                    + "i.ies_ctr_estoque,"
                    + "i.cod_local_estoq,"
                    + "decode(r.cod_item, null, 'N', 'S') as REVISADO,"
                    + "substr(im.parametros,6,1) as APONTAUTO,"
                    + "im.ies_sofre_baixa ";

            sql += "from item i, "
                    + "alb_item_revisado r,"
                    + "item_man im ";

            sql += "where i.cod_empresa = rpad(?,2) "
                    + "and i.cod_item = rpad(?,15) "
                    + "and i.cod_empresa = r.cod_empresa(+) "
                    + "and i.cod_item = r.cod_item(+) "
                    + "and i.cod_empresa = im.cod_empresa(+) "
                    + "and i.cod_item = im.cod_item(+) ";

            PreparedStatement stmt = getOraclePreparedStatement(sql);
            stmt.setString(1, codEmpresa);
            stmt.setString(2, codItem);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                itemLocal.setEmpresa(new Empresa(codEmpresa));
                itemLocal.setCodItem(codItem);
                itemLocal.setDenItem(rs.getString("den_item"));
                itemLocal.setIesSituacao(rs.getString("ies_situacao"));
                itemLocal.setIesTipItem(rs.getString("ies_tip_item"));
                //itemLocal.setDatCadastro((new Data()).getData(rs.getDate("dat_cadastro").getTime(), "dd/mm/yyyy"));
                itemLocal.setDatCadastro(rs.getDate("dat_cadastro"));
                itemLocal.setIesCtrEstoque(rs.getString("ies_ctr_estoque"));
                itemLocal.setCodLocalEstoque(rs.getString("cod_local_estoq"));
                itemLocal.setRevisado(rs.getString("revisado").trim().equals("S"));
                try {
                    itemLocal.setApontAutomatico(rs.getString("apontauto").equals("S"));
                } catch (Exception e) {
                    itemLocal.setApontAutomatico(false);
                }
                itemLocal.setIesSofreBaixa(rs.getString("ies_sofre_baixa").trim().equals("S"));
            }
            rs.close();
            stmt.close();
        } catch (Exception se) {
            se.printStackTrace();
        }
        return itemLocal;
    }

    public String[] getNumGrades(String codEmpresa, String codItem) {
        String[] result = new String[]{"0", "0", "0", "0", "0"};
        PreparedStatement stmt;
        ResultSet rs;
        try {
            String sql = "";
            sql =
                    " Select num_grade_1,  num_grade_2,  num_grade_3,  num_grade_4,  num_grade_5  "
                    + " FROM    item_ctr_grade "
                    + " WHERE   cod_empresa = ? "
                    + " AND     cod_item = rpad(?,15) ";

            stmt = getOraclePreparedStatement(sql);
            stmt.setString(1, codEmpresa);
            stmt.setString(2, codItem);

            rs = stmt.executeQuery();
            if (rs.next()) {
                result[0] = String.valueOf(rs.getInt("num_grade_1"));
                result[1] = String.valueOf(rs.getInt("num_grade_2"));
                result[2] = String.valueOf(rs.getInt("num_grade_3"));
                result[3] = String.valueOf(rs.getInt("num_grade_4"));
                result[4] = String.valueOf(rs.getInt("num_grade_5"));
            }
            rs.close();
            stmt.close();
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return result;
    }
    
    public BigDecimal getEstSegSupr(String codEmpresa, String codItem) {
        BigDecimal qtd = BigDecimal.ZERO;
        
        try {
            String sql = "SELECT QTD_ESTOQ_SEG as qtd "
                    + "FROM item_sup "
                    + "WHERE cod_empresa = ? "
                    + "AND cod_item = rpad(?,15) ";
            
            PreparedStatement pmst = DataBase.getOraclePreparedStatement(sql);
            pmst.setString(1, codEmpresa);
            pmst.setString(2, codItem);
            
            ResultSet rs = pmst.executeQuery();
            
            if ( rs.next() ) {
                qtd = rs.getBigDecimal("qtd");
            }
            rs.close();
            pmst.close();
            
        } catch (Exception e) {
            e.printStackTrace();
        }
       
        return qtd;
    }
    
    public BigDecimal getIpiItem(String codItem){
        
        BigDecimal toReturn = BigDecimal.ZERO;
        
        String sql = " SELECT pct_ipi "
                   + "   FROM item "
                   + "  WHERE cod_empresa = ? "
                   + "    AND cod_item = RPad(?, 15) ";
        
        try {
            
            PreparedStatement pstmt = DataBase.getOraclePreparedStatement(sql);
            pstmt.setString(1, sysVariaveis.getCodEmpresa());
            pstmt.setString(2, codItem);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                toReturn = rs.getBigDecimal("pct_ipi");
            }
            
            rs.close();
            pstmt.close();
            
        } catch (ClassNotFoundException ex) {
            toReturn = BigDecimal.ZERO;
            Logger.getLogger(ItemDAO.class.getName()).log(Level.SEVERE, null, ex);
        } catch (IOException ex) {
            toReturn = BigDecimal.ZERO;
            Logger.getLogger(ItemDAO.class.getName()).log(Level.SEVERE, null, ex);
        } catch (SQLException ex) {
            toReturn = BigDecimal.ZERO;
            Logger.getLogger(ItemDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
        
        return toReturn;
        
    }
    
    //// #50230 - icorrea - 24/01/2020
    public boolean inserirItem(Connection con, Item item) throws SQLException, Throwable {
        String insert = " INSERT INTO ITEM "
                      + "        (COD_EMPRESA, COD_ITEM, DEN_ITEM, DEN_ITEM_REDUZ, "
                      + "         COD_UNID_MED, PES_UNIT, IES_TIP_ITEM, DAT_CADASTRO, "
                      + "         IES_CTR_ESTOQUE, COD_LOCAL_ESTOQ, IES_TEM_INSPECAO, "
                      + "         COD_LOCAL_INSP, IES_CTR_LOTE, COD_FAMILIA, GRU_CTR_ESTOQ, "
                      + "         COD_CLA_FISC, PCT_IPI, COD_LIN_PROD, COD_LIN_RECEI, "
                      + "         COD_SEG_MERC, COD_CLA_USO, FAT_CONVER, IES_SITUACAO) "
                      + " VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?) ";
        PreparedStatement pstmt = con.prepareStatement(insert);
        int contParam = 1;
        pstmt.setString(contParam++, item.getEmpresa().getCodEmpresa());
        pstmt.setString(contParam++, item.getCodItem());
        pstmt.setString(contParam++, item.getDenItem());
        pstmt.setString(contParam++, item.getDenItemReduz());
        pstmt.setString(contParam++, item.getCodUnidMed());
        pstmt.setBigDecimal(contParam++, item.getPesUnit());
        pstmt.setString(contParam++, item.getIesTipItem());
        pstmt.setDate(contParam++, new Date(item.getDatCadastro().getTime()));
        pstmt.setString(contParam++, item.getIesCtrEstoque());
        pstmt.setString(contParam++, item.getCodLocalEstoque());
        pstmt.setString(contParam++, item.getIesTemInspecao());
        pstmt.setString(contParam++, item.getCodLocalInsp());
        pstmt.setString(contParam++, item.getIesCtrLote());
        pstmt.setString(contParam++, item.getCodFamilia());
        pstmt.setInt(contParam++, item.getGruCtrEstoq());
        pstmt.setString(contParam++, item.getCodClaFisc());
        pstmt.setBigDecimal(contParam++, item.getPctIpi());
        pstmt.setInt(contParam++, item.getCodLinProd());
        pstmt.setInt(contParam++, item.getCodLinRecei());
        pstmt.setInt(contParam++, item.getCodSegMerc());
        pstmt.setInt(contParam++, item.getCodClaUso());
        pstmt.setBigDecimal(contParam++, item.getFatConver());
        pstmt.setString(contParam++, item.getIesSituacao());
        boolean toReturn = (pstmt.executeUpdate() == 1);
        pstmt.close();
        return toReturn;
    }
    
    //// #50230 - icorrea - 29/01/2020
    public Item buscarItem(Item item, Item.Situacao situacao) throws ClassNotFoundException, IOException, SQLException {
        Item toReturn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        String sql = " SELECT COD_EMPRESA, COD_ITEM, DEN_ITEM, DEN_ITEM_REDUZ, "
                + "           COD_UNID_MED, PES_UNIT, IES_TIP_ITEM, DAT_CADASTRO, "
                + "           IES_CTR_ESTOQUE, COD_LOCAL_ESTOQ, IES_TEM_INSPECAO, "
                + "           COD_LOCAL_INSP, IES_CTR_LOTE, COD_FAMILIA, GRU_CTR_ESTOQ, "
                + "           COD_CLA_FISC, PCT_IPI, COD_LIN_PROD, COD_LIN_RECEI, "
                + "           COD_SEG_MERC, COD_CLA_USO, FAT_CONVER, IES_SITUACAO"
                + "    FROM   ITEM "
                + "    WHERE  COD_EMPRESA = ? "
                + "    AND    COD_ITEM = RPAD(?,15) ";
                
        if (situacao != null) {
            sql += " AND IES_SITUACAO = ? ";
        }
        
        try {
            pstmt = DataBase.getOraclePreparedStatement(sql);
            int i = 1;
            pstmt.setString(i++, item.getEmpresa().getCodEmpresa());
            pstmt.setString(i++, item.getCodItem());
            if (situacao != null) {
                pstmt.setString(i++, situacao.getAbrev());
            }
            rs = pstmt.executeQuery();
            if (rs.next()) {
                toReturn = new Item();
                toReturn.setEmpresa(new Empresa(rs.getString("COD_EMPRESA")));
                toReturn.setCodItem(rs.getString("COD_ITEM"));
                toReturn.setDenItem(rs.getString("DEN_ITEM"));
                toReturn.setDenItemReduz(rs.getString("DEN_ITEM_REDUZ"));
                toReturn.setCodUnidMed(rs.getString("COD_UNID_MED"));
                toReturn.setPesUnit(rs.getBigDecimal("PES_UNIT"));
                toReturn.setIesTipItem(rs.getString("IES_TIP_ITEM"));
                toReturn.setDatCadastro(rs.getDate("DAT_CADASTRO"));
                toReturn.setIesCtrEstoque(rs.getString("IES_CTR_ESTOQUE"));
                toReturn.setCodLocalEstoque(rs.getString("COD_LOCAL_ESTOQ"));
                toReturn.setIesTemInspecao(rs.getString("IES_TEM_INSPECAO"));
                toReturn.setCodLocalInsp(rs.getString("COD_LOCAL_INSP"));
                toReturn.setIesCtrLote(rs.getString("IES_CTR_LOTE"));
                toReturn.setCodFamilia(rs.getString("COD_FAMILIA"));
                toReturn.setGruCtrEstoq(rs.getInt("GRU_CTR_ESTOQ"));
                toReturn.setCodClaFisc(rs.getString("COD_CLA_FISC"));
                toReturn.setPctIpi(rs.getBigDecimal("PCT_IPI"));
                toReturn.setCodLinProd(rs.getInt("COD_LIN_PROD"));
                toReturn.setCodLinRecei(rs.getInt("COD_LIN_RECEI"));
                toReturn.setCodSegMerc(rs.getInt("COD_SEG_MERC"));
                toReturn.setCodClaUso(rs.getInt("COD_CLA_USO"));
                toReturn.setFatConver(rs.getBigDecimal("FAT_CONVER"));
                toReturn.setIesSituacao(rs.getString("IES_SITUACAO"));
            }
        } catch (ClassNotFoundException | IOException | SQLException ex) {
            Logger.getLogger(ItemDAO.class.getName()).log(Level.SEVERE, null, ex);
            throw ex;
        } finally {
            if (pstmt != null) pstmt.close();
            if (rs != null) rs.close();
        }
        
        return toReturn;
    }
    
    public Item buscarDadosItem(Item item) throws ClassNotFoundException, IOException, FileNotFoundException, SQLException {
        Item toReturn = null;
        String sql = " SELECT I.COD_EMPRESA, I.COD_ITEM, I.DEN_ITEM, I.COD_UNID_MED, I.PES_UNIT, "
                + "           I.IES_TIP_ITEM, I.IES_CTR_ESTOQUE, I.COD_LOCAL_ESTOQ, I.COD_FAMILIA, "
                + "           I.GRU_CTR_ESTOQ, NVL(IM.COD_LOCAL_PROD,' ') AS COD_LOCAL_PROD, "
                + "           NVL(IM.IES_SOFRE_BAIXA,' ') AS IES_SOFRE_BAIXA "
                + "    FROM   ITEM I, ITEM_MAN IM "
                + "    WHERE  I.COD_EMPRESA = IM.COD_EMPRESA(+) "
                + "    AND    I.COD_ITEM = IM.COD_ITEM(+) "
                + "    AND    I.COD_EMPRESA = ? "
                + "    AND    I.COD_ITEM = RPAD(?,15) ";
        PreparedStatement pstmt = DataBase.getOraclePreparedStatement(sql);
        pstmt.setString(1, item.getEmpresa().getCodEmpresa());
        pstmt.setString(2, item.getCodItem());
        ResultSet rs = pstmt.executeQuery();
        if (rs.next()) {
            toReturn = new Item();
            toReturn.setEmpresa(new Empresa(rs.getString("COD_EMPRESA")));
            toReturn.setCodItem(rs.getString("COD_ITEM"));
            toReturn.setDenItem(rs.getString("DEN_ITEM"));
            toReturn.setCodUnidMed(rs.getString("COD_UNID_MED"));
            toReturn.setPesUnit(rs.getBigDecimal("PES_UNIT"));
            toReturn.setIesTipItem(rs.getString("IES_TIP_ITEM"));
            toReturn.setIesCtrEstoque(rs.getString("IES_CTR_ESTOQUE"));
            toReturn.setCodLocalEstoque(rs.getString("COD_LOCAL_ESTOQ"));
            toReturn.setCodFamilia(rs.getString("COD_FAMILIA"));
            toReturn.setGruCtrEstoq(rs.getInt("GRU_CTR_ESTOQ"));
            ItemMan itemMan = new ItemMan();
            itemMan.setCodLocalProd(rs.getString("COD_LOCAL_PROD"));
            itemMan.setIesSofreBaixa(rs.getString("IES_SOFRE_BAIXA"));
            toReturn.setItemMan(itemMan);
        }
        return toReturn;
    }
    
}
