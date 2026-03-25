package br.com.alberflex.model.dao;

import br.com.alberflex.dba.DataBase;
import br.com.alberflex.model.dto.AlbOrdensAmostra;
import java.io.IOException;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class AlbOrdensAmostraDAO extends DataBase {

    private int Rows;

    public AlbOrdensAmostraDAO() throws SQLException {

    }

    /**
     * Insere um registro na ALB_ORDENS_AMOSTRA
     * @author Vinicius Serpa
     * @since 29/04/2009
     * @version 2
     * @param codEmpresa
     * @param numOrdem
     * @param codItem
     * @param codItemPai
     * @param datEntrega
     * @param qtdPlanej
     * @param numPedido
     * @return Retorna se o insert foi executado corretamente
     * @throws SQLException
     * */
    public boolean inserir(String codEmpresa, int numOrdem, String codItem, String codItemPai, String datEntrega, String qtdPlanej, String numPedido) throws SQLException, ClassNotFoundException, IOException {
        boolean ok = false;
        String sql =
                " INSERT   INTO ALB_ORDENS_AMOSTRA(COD_EMPRESA, NUM_ORDEM, COD_ITEM, COD_ITEM_PAI, DAT_ENTREGA, QTD_PLANEJ, NUM_PEDIDO) " +
                " VALUES   (?, ?, ?, ?, ?, ?, ?) ";
        PreparedStatement stmt = getOraclePreparedStatement(sql);
        double dblQtdPlanej = 0;
        try {
            dblQtdPlanej = Double.parseDouble(qtdPlanej);
        } catch (Exception e) {
            dblQtdPlanej = 0;
        }
        stmt.setString(1, codEmpresa);
        stmt.setInt(2, numOrdem);
        stmt.setString(3, codItem);
        stmt.setString(4, codItemPai);
        stmt.setString(5, datEntrega);
        stmt.setDouble(6, dblQtdPlanej);
        stmt.setString(7, numPedido);
        if (stmt.execute()){
            ok = true;
        }
        stmt.close();
        return ok;
    }

    /**
     * Recupera o maior número de ordem cadastrado na tabela alb_ordens_amostra e incrementa em 1
     * @author Vinicius Serpa
     * @since 12/05/2009
     * @version 1
     * @return Retorna o próximo número de ordem a ser cadastrado na tabela de ordens de amostra
     * @throws SQLException
    * */
    public int getNextNumOrdem(String codEmpresa) throws SQLException, ClassNotFoundException, IOException {
        int nextNumOrdem = 0;
        String sql = "select nvl(max(num_ordem), 0) num_ordem from alb_ordens_amostra where cod_empresa = ? ";
        PreparedStatement stmt = getOraclePreparedStatement(sql);
        stmt.setString(1, codEmpresa);
        ResultSet rs = stmt.executeQuery();
        while (rs.next()) {
            nextNumOrdem = rs.getInt("num_ordem") + 1;
        }
        rs.close();
        stmt.close();
        return nextNumOrdem;
    }
    
    /**
     * Insere um registro na ALB_ORDENS_AMOSTRA
     * @author Israel Murat Corrêa
     * @since 04/10/2019
     * @version 2
     * @param codEmpresa
     * @param numOrdem
     * @param codItem
     * @param codItemPai
     * @param datEntrega
     * @param qtdPlanej
     * @param numPedido
     * @return Retorna se o insert foi executado corretamente
     * @throws SQLException
     * */
    public boolean inserirAmostraFV(String codEmpresa, int numOrdem, String codItem, String codItemPai, String datEntrega, String qtdPlanej, String numPedido) throws SQLException, ClassNotFoundException, IOException {
        boolean ok = false;
        String sql =
                " INSERT   INTO ALB_ORDENS_AMOSTRA_FV(COD_EMPRESA, NUM_ORDEM, COD_ITEM, COD_ITEM_PAI, DAT_ENTREGA, QTD_PLANEJ, NUM_PEDIDO) " +
                " VALUES   (?, ?, ?, ?, ?, ?, ?) ";
        PreparedStatement stmt = getOraclePreparedStatement(sql);
        double dblQtdPlanej = 0;
        try {
            dblQtdPlanej = Double.parseDouble(qtdPlanej);
        } catch (Exception e) {
            dblQtdPlanej = 0;
        }
        stmt.setString(1, codEmpresa);
        stmt.setInt(2, numOrdem);
        stmt.setString(3, codItem);
        stmt.setString(4, codItemPai);
        stmt.setString(5, datEntrega);
        stmt.setDouble(6, dblQtdPlanej);
        stmt.setString(7, numPedido);
        if (stmt.execute()){
            ok = true;
        }
        stmt.close();
        return ok;
    }

    /**
     * Recupera o maior número de ordem cadastrado na tabela alb_ordens_amostra_fv e incrementa em 1
     * @author Israel Murat Corrêa
     * @since 04/10/2019
     * @version 1
     * @return Retorna o próximo número de ordem a ser cadastrado na tabela de ordens de amostra
     * @throws SQLException
    * */
    public int getNextNumOrdemFV(String codEmpresa) throws SQLException, ClassNotFoundException, IOException {
        int nextNumOrdem = 0;
        String sql = "select nvl(max(num_ordem), 0) num_ordem from alb_ordens_amostra_fv where cod_empresa = ? ";
        PreparedStatement stmt = getOraclePreparedStatement(sql);
        stmt.setString(1, codEmpresa);
        ResultSet rs = stmt.executeQuery();
        while (rs.next()) {
            nextNumOrdem = rs.getInt("num_ordem") + 1;
        }
        rs.close();
        stmt.close();
        return nextNumOrdem;
    }
 
     /**
     * Recupera os dados da tabelas alb_tickets atraves dos paramentros passados.
     * @author Tiago Sutilo
     * @since 21/09/2009
     * @version 1
     * @return Retorna e retorna os dados da tabelas.
     * @throws SQLException
     * */
    public List<AlbOrdensAmostra> getRecuperaFamilia(String codEmpresa) throws SQLException, ClassNotFoundException, IOException {
        List<AlbOrdensAmostra> lista = new ArrayList<AlbOrdensAmostra>();
        String sql = " SELECT * FROM familia " +
                     " WHERE  cod_empresa =  " ;
        PreparedStatement stmt = getOraclePreparedStatement(sql);
        stmt.setString(1, codEmpresa);
        ResultSet rs = stmt.executeQuery();
        while (rs.next()) {
            AlbOrdensAmostra dto = new AlbOrdensAmostra();
            dto.setCod_familia(rs.getString("cod_familia"));
            dto.setDen_familia(rs.getString("den_familia"));
            lista.add(dto);
        }
        rs.close();
        return lista;
    }

            /**
     * Buscar um intevalo de pedidos para gerar ordem de produção.
     * @author Tiago Sutilo
     * @since 13/04/2010
     * @version 1
     * @param num_pedido
     * @param num_pedido1
     * @throws SQLException
     * */
    public int recuperaPedido(int num_pedido, String codEmpresa) throws SQLException, ClassNotFoundException, IOException{
       int pedido = 0;
        String sql = "  SELECT DISTINCT   p.num_pedido "
                   + "  FROM              pedidos p, "
                   + "                    ped_itens pi, "
                   + "                    ped_itens_grade pg, "
                   + "                    item_man im, "
                   + "                    item i "
                   + "  WHERE             p.cod_empresa = pi.cod_empresa "
                   + "  AND               p.num_pedido = pi.num_pedido "
                   + "  AND               pi.cod_empresa = pg.cod_empresa(+) "
                   + "  AND               pi.num_sequencia = pg.num_sequencia(+) "
                   + "  AND               pi.cod_item = pg.cod_item(+) "
                   + "  AND               pi.cod_empresa = im.cod_empresa "
                   + "  AND               pi.cod_item = im.cod_item "
                   + "  AND               pi.cod_empresa = i.cod_empresa "
                   + "  AND               pi.cod_item = i.cod_item "
                   + "  AND NOT           p.cod_nat_oper IN (34, 1001, 1101, 2009, 2102, 2109, 2129) "
                   + "  AND               p.ies_sit_pedido <> '9' "
                   + "  AND               pi.qtd_pecas_solic - pi.qtd_pecas_cancel - pi.qtd_pecas_atend > 0 "
                   + "  AND               p.num_pedido = ? "
                   + "  AND               i.ies_situacao = 'A' "
                   + "  and               p.cod_empresa = ? "
                   + "  ORDER BY          p.num_pedido " ;
        PreparedStatement stmt = getOraclePreparedStatement(sql);
        stmt.setInt(1, num_pedido);
        stmt.setString(2, codEmpresa);
        ResultSet rs = stmt.executeQuery();
        while(rs.next()){
            pedido = Integer.parseInt(rs.getString("num_pedido"));
        }
        rs.close();
        stmt.close();
        return pedido;
   }

     /**
     * Execulta a procedure por intevalos de pedidos para gerar as Ordens de Produção.
     * @author Tiago Sutilo
     * @since 23/09/2009
     * @version 1
     * @param numPedInicial
     * @param numPedFinal
     * @throws SQLException
     * */
    public void isProcedIntervalosPedido(int numPedInicial, int numPedFinal, String codEmpresa) throws SQLException, ClassNotFoundException, IOException {
        String sql = "{call LOGIX.ALB_GERA_ORDENS_PED(?, ?, ?)}" ;
        PreparedStatement stmt = getOraclePreparedCall(sql);
        stmt.setInt(1, numPedInicial);
        stmt.setInt(2, numPedFinal);
        stmt.setString(3, codEmpresa);
        stmt.execute();
        stmt.close();
    }

    /**
     * Execulta a procedure por intevalos de pedidos com as familias para gerar as Ordens de Produção.
     * @author Tiago Sutilo
     * @since 23/09/2009
     * @version 1
     * @param numPedidoInicial
     * @param numPedidoFinal
     * @param familia
     * @throws SQLException
     * */
    public void isProcedIntevalosPedidoFamilia(int numPedidoInicial, int numPedidoFinal, String familia, String codEmpresa) throws SQLException, ClassNotFoundException, IOException{
        String sql = "{call LOGIX.ALB_GERA_ORDENS_PED_FAM(?, ?, ?, ?)}";
        PreparedStatement stmt =getOraclePreparedStatement(sql);
        stmt.setInt(1, numPedidoInicial);
        stmt.setInt(2, numPedidoFinal);
        stmt.setString(3, familia);
        stmt.setString(4, codEmpresa);
        stmt.execute();
        stmt.close();
    }

        /**
     * Buscar um intevalo de datas para gerar ordem de produção.
     * @author Tiago Sutilo
     * @since 13/04/2010
     * @version 1
     * @param data
     * @param data1
     * @throws SQLException
     * */
    public List<AlbOrdensAmostra> recuperaPedidosPorIntervaloDeData(Date data, Date data1, String codEmpresa) throws SQLException, ClassNotFoundException, IOException{
        List<AlbOrdensAmostra> pedidos = new ArrayList<AlbOrdensAmostra>();
        String sql = "  SELECT  DISTINCT p.num_pedido "
                   + "  FROM             pedidos p, " 
                   + "                   ped_itens pi,  "
                   + "                   ped_itens_grade pg, "
                   + "                   item_man im, "
                   + "                   item i "
                   + "  WHERE            p.cod_empresa = pi.cod_empresa "
                   + "  AND              p.num_pedido = pi.num_pedido "
                   + "  AND NOT          p.cod_nat_oper IN (34, 1001, 1101, 2009, 2102, 2109, 2129) "
                   + "  AND              p.ies_sit_pedido <> '9' "
                   + "  AND              pi.cod_empresa = pg.cod_empresa(+) "
                   + "  AND              pi.num_pedido = pg.num_pedido(+) "
                   + "  AND              pi.num_sequencia = pg.num_sequencia(+) "
                   + "  AND              pi.cod_item = pg.cod_item(+) "
                   + "  AND              pi.qtd_pecas_solic - pi.qtd_pecas_cancel - pi.qtd_pecas_atend > 0 "
                   + "  AND              (Trunc(pi.prz_entrega) between ? AND ?) "
                   + "  AND              pi.cod_empresa = im.cod_empresa "
                   + "  AND              pi.cod_item = im.cod_item "
                   + "  AND              pi.cod_empresa = i.cod_empresa "
                   + "  AND              pi.cod_item = i.cod_item "
                   + "  AND              ies_situacao = 'A' "
                   + "  and             p.cod_empresa = ? " ;
        PreparedStatement stmt = getOraclePreparedStatement(sql);
        stmt.setDate(1, (java.sql.Date) data);
        stmt.setDate(2, (java.sql.Date) data1);
        stmt.setString(3, codEmpresa);
        ResultSet rs = stmt.executeQuery();
        while(rs.next()){
            AlbOrdensAmostra dto = new AlbOrdensAmostra();
            dto.setNumPedido(rs.getString("num_pedido"));
            pedidos.add(dto);
        }
        rs.close();
        stmt.close();
        return pedidos;
   }

    /**
     * Execulta a procedure por intevalos de datas para gerar as Ordens de Produção.
     * @author Tiago Sutilo
     * @since 23/09/2009
     * @version 1
     * @param datInicial
     * @param datFinal
     * @throws SQLException
     * */
    public void isProcedIntervalosData(Date datInicial, Date datFinal, String codEmpresa)throws SQLException, ClassNotFoundException, IOException{
        String sql = "{call LOGIX.ALB_GERA_ORDENS_DATA(?, ?, ?)}";
        PreparedStatement stmt = getOraclePreparedCall(sql);
        stmt.setDate(1, (java.sql.Date) datInicial);
        stmt.setDate(2,(java.sql.Date) datFinal);
        stmt.setString(3, codEmpresa);
        stmt.execute();
        stmt.close();
    }

    /**
     * Execulta a procedure por intevalos de datas com as familias para gerar as Ordens de Produção.
     * @author Tiago Sutilo
     * @since 23/09/2009
     * @version 1
     * @param dataInicial
     * @param dataFinal
     * @param familia
     * @throws SQLException
     * */
    public void isProcedIntervalosDataFamilia(Date dataInicial, Date dataFinal, String familia, String codEmpresa) throws SQLException, ClassNotFoundException, IOException{
        String sql = "{call LOGIX.ALB_GERA_ORDENS_DATA_FAM(?, ?, ?, ?)}";
        PreparedStatement stmt =  getOraclePreparedCall(sql);
        stmt.setDate(1,(java.sql.Date) dataInicial);
        stmt.setDate(2,(java.sql.Date) dataFinal);
        stmt.setString(3, familia);
        stmt.setString(4, codEmpresa);
        stmt.execute();
        stmt.close();
    }
    
    /**
     * Execulta a procedure por codigo do produto para gerar as Ordens de Produção.
     * @author Tiago Sutilo
     * @since 23/09/2009
     * @version 1
     * @param codempresa
     * @param codproduto
     * @param grade1
     * @param grade2
     * @param grade3
     * @param grade4
     * @param grade5
     * @param qtde
     * @param data
     * @throws SQLException
     * */
    public void isProcedItens(String codempresa, String codItem, String grade1, String grade2, String grade3, String grade4, String grade5, int qtde, Date data, String numPedido)throws SQLException, ClassNotFoundException, IOException{
        String sql = "{call LOGIX.ALB_GERA_ORDENS_ITEM(?, ?, ?, ?, ?, ?, ?, ?, ?, ?)} ";
        PreparedStatement stmt = getOraclePreparedCall(sql);
        stmt.setString(1, codempresa);
        stmt.setString(2, codItem);
        stmt.setString(3, grade1);
        stmt.setString(4, grade2);
        stmt.setString(5, grade3);
        stmt.setString(6, grade4);
        stmt.setString(7, grade5);
        stmt.setInt(8, qtde);
        stmt.setDate(9,(java.sql.Date) data);
        stmt.setString(10, numPedido);
        stmt.execute();
        stmt.close();
    }

     /**
     * Verifica se exite ordem de produção para o numero de pedido passado.
     * @author Tiago Sutilo
     * @since 13/04/2010
     * @version 1
     * @param num_pedido
     * @throws SQLException
     * @return Retorna true se exitir o numero do pedido na tabela alb_ordens_controle
     * */
   public boolean verificaPedido(int num_pedido, String codEmpresa) throws SQLException, ClassNotFoundException, IOException{
        boolean toReturn = false;
        String sql = "  SELECT  * "
                   + "  FROM    ALB_ORDEM_CONTROLE "
                   + "  WHERE   NUM_PEDIDO = ? "
                   + "  and     cod_empresa = ? ";
        PreparedStatement stmt = getOraclePreparedStatement(sql);
        stmt.setInt(1, num_pedido);
        stmt.setString(2, codEmpresa);
        ResultSet rs = stmt.executeQuery();
        while(rs.next()){
            toReturn = true;
        }
        rs.close();
        stmt.close();
        return toReturn;
    }

       /**
     * Execulta a procedure por intevalos de datas para agrupar as ordem de produção Ordens de Produção.
     * @author Tiago Sutilo
     * @since 25/05/2010
     * @version 1
     * @param datInicial
     * @param datFinal
     * @throws SQLException
     * */
    public void isProcedIntervalosDataAgrupaOrdem(Date datInicial, Date datFinal, String codEmpresa)throws SQLException, ClassNotFoundException, IOException{
        String sql = "{call LOGIX.ALB_AGRUPA_ORDENS(?, ?, ?)}";
        PreparedStatement stmt = getOraclePreparedCall(sql);
        stmt.setDate(1, (java.sql.Date) datInicial);
        stmt.setDate(2,(java.sql.Date) datFinal);
        stmt.setString(3, codEmpresa);
        stmt.execute();
        stmt.close();
    }

}
