/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package br.com.alberflex.model.dao;

import br.com.alberflex.dba.DataBase;
import br.com.alberflex.model.dto.ItensAutorizado;
import java.io.IOException;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import javax.swing.JOptionPane;

/**
 *
 * @author tsutilo
 */
public class ItensAutorizadoDAO extends DataBase {

    private List xCampos;
    private List xResult;
    private int Registro;

    public ItensAutorizadoDAO() throws SQLException {
        xResult = new ArrayList();
        xCampos = new ArrayList();
    }

    /**
     * Recupera os dados da tabelas alb_itens_autorizado para exibir no painel.
     * @author Tiago Sutilo
     * @since 21/05/2009
     * @version 1
     * @return Retorna e retorna os dados da tabelas.
     * @throws SQLException
     * */
    public List<ItensAutorizado> getRecuperar(String codEmpresa) throws SQLException, ClassNotFoundException, IOException {
        List<ItensAutorizado> lista = new ArrayList<ItensAutorizado>();
        String sql = " SELECT   AIA.COD_EMPRESA, " +
                     "          AIA.COD_ITEM, " +
                     "          AIA.COD_GRADE_1, " +
                     "          AIA.COD_GRADE_2, " +
                     "          AIA.COD_GRADE_3, " +
                     "          AIA.COD_GRADE_4, " +
                     "          AIA.COD_GRADE_5, " +
                     "          AIA.QTD_AUTORIZADA, " +
                     "          AIA.QTD_UTILIZADA, " +
                     "          AIA.DAT_VALIDADE, " +
                     "          AIA.COD_CLIENTE, " +
                     "          CLI.NOM_CLIENTE " +
                     " FROM     ALB_ITENS_AUTORIZADO AIA, " +
                     "          CLIENTES CLI " +
                     " WHERE    AIA.COD_CLIENTE = CLI.COD_CLIENTE " +
                     " and      aia.cod_empresa = ? ";
        PreparedStatement ps = getOraclePreparedStatement(sql);
        ps.setString(1, codEmpresa);
        ResultSet rs = ps.executeQuery();
        while (rs.next()) {
            ItensAutorizado dto= new ItensAutorizado();
            dto.setCod_empresa(rs.getString("cod_empresa"));
            dto.setCod_item(rs.getString("cod_item"));
            dto.setCod_grade_1(rs.getString("cod_grade_1"));
            dto.setCod_grade_2(rs.getString("cod_grade_2"));
            dto.setCod_grade_3(rs.getString("cod_grade_3"));
            dto.setCod_grade_4(rs.getString("cod_grade_4"));
            dto.setCod_grade_5(rs.getString("cod_grade_5"));
            dto.setQtd_autorizada(rs.getInt("qtd_autorizada"));
            dto.setQtd_utilizada(rs.getInt("qtd_utilizada"));
            dto.setDat_validade(rs.getDate("dat_validade"));
            dto.setCod_cliente(rs.getString("cod_cliente"));
            dto.setNom_cliente(rs.getString("nom_cliente"));
            lista.add(dto);
        }
        rs.close();
        return lista;
    }

    /**
     * Recupera o dado do codigo do cliente para preencher o comboBox.
     * @author Tiago Sutilo
     * @since 21/05/2009
     * @version 1
     * @return Retorna e retorna o cod_cliente da tabela.
     * @throws SQLException
     * */
    public List<ItensAutorizado> getRecuperarCodCliente(String nome) throws SQLException, ClassNotFoundException, IOException {
        List<ItensAutorizado> lista = new ArrayList<ItensAutorizado>();
        String sql = " SELECT   NOM_CLIENTE, "
                   + "          COD_CLIENTE "
                   + " FROM     CLIENTES "
                   + " WHERE    COD_CLASS IN  ('A', 'B', 'C', 'D', 'E', 'F', 'G', 'J', 'M', 'N', 'P', 'Q','S', 'T', 'X', 'Y', 'Z', '0', '1') "
                   + " AND      NOM_CLIENTE LIKE ? "
                + "  ORDER BY NOM_CLIENTE " ;
        PreparedStatement pstmt = getOraclePreparedStatement(sql);
        pstmt.setString(1, nome);
        ResultSet rs = pstmt.executeQuery();
        while (rs.next()) {
            ItensAutorizado dto= new ItensAutorizado();
            dto.setCod_cliente(rs.getString("cod_cliente"));
            dto.setNom_cliente(rs.getString("nom_cliente"));
            lista.add(dto);
        }
        pstmt.close();
        rs.close();
        return lista;
    }


    /**
    *	Verifica se exite este item na tabela alb_itens_autorizado.
    *	@author            Tiago Sutilo
    *	@since 26/10/2009
    *	@version 1
    *	@param codItem         Item que será verificado.
    *   @param grade1          Grade1 que será verificado.
    *   @param grade2          Grade2 que será verificado.
    *   @param grade3          Grade3 que será verificado.
    *   @param grade4          Grade4 que será verificado.
    *   @param grade5          Grade5 que será verificado.
    *	@return                Retorna true se o item existir, false caso contrário.
    */
    public boolean isVerificarItem(String codItem, String grade1, String grade2,
                                   String grade3, String grade4, String grade5,
                                   String cod_cliente, String codEmpresa) throws SQLException, ClassNotFoundException, IOException{
    boolean ok = false;
    String sql = "  SELECT  COD_ITEM, " +
                 "          COD_GRADE_1, " +
                 "          COD_GRADE_2, " +
                 "          COD_GRADE_3, " +
                 "          COD_GRADE_4, " +
                 "          COD_GRADE_5, " +
                 "          COD_CLIENTE " +
                 "  FROM    ALB_ITENS_AUTORIZADO " +
                 "  WHERE   COD_ITEM = ? " +
                 "  AND     COD_GRADE_1 = ? " +
                 "  AND     COD_GRADE_2 = ? " +
                 "  AND     COD_GRADE_3 = ? " +
                 "  AND     COD_GRADE_4 = ? " +
                 "  AND     COD_GRADE_5 = ? " +
                 "  AND     COD_CLIENTE = ? " +
                 "  AND     COD_empresa = ? " ;
    PreparedStatement stmt = getOraclePreparedStatement(sql);
    stmt.setString(1, codItem);
    stmt.setString(2, grade1);
    stmt.setString(3, grade2);
    stmt.setString(4, grade3);
    stmt.setString(5, grade4);
    stmt.setString(6, grade5);
    stmt.setString(7, cod_cliente);
    stmt.setString(8, codEmpresa);
    ResultSet rs = stmt.executeQuery();
    while(rs.next()){ok = true;}
    rs.close();
    stmt.close();
    return ok;
    }

    /**
    *	Método atualiza data de validade e quantidade autorizada de um item.
    *	@author             Tiago Sutilo
    *	@since 26/10/2009
    *	@version 1
    *	@param codItem         Item que será inserido.
    *   @param grade1          Grade1 que será verificado.
    *   @param grade2          Grade2 que será verificado.
    *   @param grade3          Grade3 que será verificado.
    *   @param grade4          Grade4 que será verificado.
    *   @param grade5          Grade5 que será verificado.
    *	@param dat_inativo     Data do inativo sera inserido.
    *	@return                Retorna uma variavel ok com um valor boolean.
    */
    public boolean setAtualizaItem(String codItem, String grade1, String grade2, 
                                   String grade3, String grade4, String grade5,
                                   Date dat_validade, int qtd_autorizada, int qtd_utilizada,
                                   String cod_cliente, String codEmpresa) throws SQLException, ClassNotFoundException, IOException {
        boolean ok = false;
        String sql = "";
            sql = " UPDATE  ALB_ITENS_AUTORIZADO" +
                  " SET     DAT_VALIDADE = ?, QTD_AUTORIZADA = ? " +
                  " WHERE   COD_EMPRESA = ? " +
                  " AND     COD_ITEM = ? " +
                  " AND     COD_GRADE_1 = ? " +
                  " AND     COD_GRADE_2 = ? " +
                  " AND     COD_GRADE_3 = ? " +
                  " AND     COD_GRADE_4 = ? " +
                  " AND     COD_GRADE_5 = ? " +
                  " AND     QTD_UTILIZADA = ? " +
                  " AND     COD_CLIENTE = ? ";
            PreparedStatement stmt = getOraclePreparedStatement(sql);
            stmt.setDate(1,(java.sql.Date) dat_validade);
            stmt.setInt(2, qtd_autorizada);
            stmt.setString(3, codEmpresa);
            stmt.setString(4, codItem);
            stmt.setString(5, grade1);
            stmt.setString(6, grade2);
            stmt.setString(7, grade3);
            stmt.setString(8, grade4);
            stmt.setString(9, grade5);
            stmt.setInt(10, qtd_utilizada);
            stmt.setString(11, cod_cliente);
            if(stmt.execute()){
                ok = true;
            }
            JOptionPane.showMessageDialog(null, "Item Autorizado atualizado com sucesso");
            stmt.close();
        return ok;
    }

    /**
    *	Método exclui um item da regra do Item Autorizado
    *	@author             Tiago Sutilo
    *	@since 26/10/2009
    *	@version 1
    *	@param codItem         Item que será inserido.
    *   @param grade1          Grade1 que será verificado.
    *   @param grade2          Grade2 que será verificado.
    *   @param grade3          Grade3 que será verificado.
    *   @param grade4          Grade4 que será verificado.
    *   @param grade5          Grade5 que será verificado.
    *	@return                Retorna uma variavel ok com um valor boolean.
    */
    public boolean setExcluirItem(String codItem, String grade1, String grade2, 
                                  String grade3, String grade4, String grade5,
                                  int qtd_autorizada, int qtd_utilizada,
                                  String cod_cliente, String codEmpresa) throws SQLException, ClassNotFoundException, IOException {
        boolean ok = false;
        String sql = "";
            sql = " DELETE  ALB_ITENS_AUTORIZADO " +
                  " WHERE   COD_EMPRESA = ? " +
                  " AND     COD_ITEM = ? " +
                  " AND     COD_GRADE_1 = ? " +
                  " AND     COD_GRADE_2 = ? " +
                  " AND     COD_GRADE_3 = ? " +
                  " AND     COD_GRADE_4 = ? " +
                  " AND     COD_GRADE_5 = ? " +
                  " AND     QTD_AUTORIZADA = ? " +
                  " AND     QTD_UTILIZADA = ? " +
                  " AND     COD_CLIENTE = ? ";
            PreparedStatement stmt = getOraclePreparedStatement(sql);
            stmt.setString(1, codEmpresa);
            stmt.setString(2, codItem);
            stmt.setString(3, grade1);
            stmt.setString(4, grade2);
            stmt.setString(5, grade3);
            stmt.setString(6, grade4);
            stmt.setString(7, grade5);
            stmt.setInt(8, qtd_autorizada);
            stmt.setInt(9, qtd_utilizada);
            stmt.setString(10, cod_cliente);
            if(stmt.execute()){
                ok = true;
            }
            JOptionPane.showMessageDialog(null, "Item Autorizado excluido com sucesso");
            stmt.close();
        return ok;
    }

    /**
    *	Método insere um autorização para venda do item.
    *	@author             Tiago Sutilo
    *	@since 26/10/2009
    *	@version 1
    *	@param codItem         Item que será inserido.
    *   @param grade1          Grade1 que será verificado.
    *   @param grade2          Grade2 que será verificado.
    *   @param grade3          Grade3 que será verificado.
    *   @param grade4          Grade4 que será verificado.
    *   @param grade5          Grade5 que será verificado.
    *	@param dat_inativo     Data do inativo sera inserido.
    *	@return                Retorna uma variavel ok com um valor boolean.
    */
    public boolean setInserirItem(String codItem, String grade1, String grade2, 
                                  String grade3, String grade4, String grade5,
                                  int qtd_autorizada, String cod_cliente,
                                  Date dat_inativo, String codEmpresa) throws SQLException, ClassNotFoundException, IOException {
        boolean ok = false;
        String sql = "";
            sql = " INSERT INTO ALB_ITENS_AUTORIZADO( COD_EMPRESA, " +
                  "                                   COD_ITEM, " +
                  "                                   COD_GRADE_1 ,  " +
                  "                                   COD_GRADE_2,  " +
                  "                                   COD_GRADE_3, " +
                  "                                   COD_GRADE_4, " +
                  "                                   COD_GRADE_5, " +
                  "                                   QTD_AUTORIZADA, " +
                  "                                   QTD_UTILIZADA, " +
                  "                                   COD_CLIENTE, " +
                  "                                   DAT_VALIDADE) " +
                  "                     VALUES(?, ?, ?, ?, ?, ?, ?, ?, '0', ?, ?)" ;
            PreparedStatement stmt = getOraclePreparedStatement(sql);
            stmt.setString(1, codEmpresa);
            stmt.setString(2, codItem);
            stmt.setString(3, grade1);
            stmt.setString(4, grade2);
            stmt.setString(5, grade3);
            stmt.setString(6, grade4);
            stmt.setString(7, grade5);
            stmt.setInt(8, qtd_autorizada);
            stmt.setString(9, cod_cliente);
            stmt.setDate(10,(java.sql.Date) dat_inativo);
            if(stmt.execute()){
                ok = true;
            }
            JOptionPane.showMessageDialog(null, "Item Autorizado inserido com sucesso");
            stmt.close();
        return ok;
    }

}
