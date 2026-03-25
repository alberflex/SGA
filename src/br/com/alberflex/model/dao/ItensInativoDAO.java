/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package br.com.alberflex.model.dao;

import br.com.alberflex.dba.DataBase;
import br.com.alberflex.model.dto.ItensInativo;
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
public class ItensInativoDAO extends DataBase {

    private List xCampos;
    private List xResult;
    private int Registro;

    //Classe construtora inicial.
    public ItensInativoDAO() throws SQLException {
        xResult = new ArrayList();
        xCampos = new ArrayList();
    }

    /**
     * Recupera os dados da tabelas alb_tickets atraves dos paramentros passados.
     * @author Tiago Sutilo
     * @since 21/05/2009
     * @version 1
     * @return Retorna e retorna os dados da tabelas.
     * @param cod_item
     * @param grade1
     * @param grade2
     * @param grade3
     * @param grade4
     * @param grade5
     * @throws SQLException
     * */
    public List<ItensInativo> getRecuperar(String codEmpresa, String codItem) throws SQLException, ClassNotFoundException, IOException {
        List<ItensInativo> lista = new ArrayList<ItensInativo>();
        String sql = " SELECT   COD_EMPRESA,"
                + "          COD_ITEM, "
                + "          COD_GRADE_1, "
                + "          COD_GRADE_2, "
                + "          COD_GRADE_3, "
                + "          COD_GRADE_4, "
                + "          COD_GRADE_5, "
                + "          DAT_INATIVO "
                + " FROM     ALB_ITENS_INATIVO "
                + " where    cod_empresa = ? ";
            if (!codItem.equals("")) {
                sql+= " and cod_item = RPAD(?,15)";
            }
                sql+= " ORDER BY COD_ITEM ";
        PreparedStatement ps = getOraclePreparedStatement(sql);
        ps.setString(1, codEmpresa);
        if (!codItem.equals("")) {
                ps.setString(2, codItem);
            }
        ResultSet rs = ps.executeQuery();
        while (rs.next()) {
            ItensInativo dto = new ItensInativo();
            dto.setCod_empresa(rs.getString("cod_empresa"));
            dto.setCod_item(rs.getString("cod_item"));
            dto.setCod_grade_1(rs.getString("cod_grade_1"));
            dto.setCod_grade_2(rs.getString("cod_grade_2"));
            dto.setCod_grade_3(rs.getString("cod_grade_3"));
            dto.setCod_grade_4(rs.getString("cod_grade_4"));
            dto.setCod_grade_5(rs.getString("cod_grade_5"));
            dto.setDat_inativo(rs.getDate("dat_inativo"));
            lista.add(dto);
        }
        rs.close();
        return lista;
    }
    
    public List<ItensInativo> getRecuperar(String codEmpresa) throws SQLException, ClassNotFoundException, IOException {
        List<ItensInativo> lista = new ArrayList<ItensInativo>();
        String sql = " SELECT   COD_EMPRESA,"
                + "          COD_ITEM, "
                + "          COD_GRADE_1, "
                + "          COD_GRADE_2, "
                + "          COD_GRADE_3, "
                + "          COD_GRADE_4, "
                + "          COD_GRADE_5, "
                + "          DAT_INATIVO "
                + " FROM     ALB_ITENS_INATIVO "
                + " where    cod_empresa = ? "
                + " ORDER BY COD_ITEM ";
        PreparedStatement ps = getOraclePreparedStatement(sql);
        ps.setString(1, codEmpresa);
        ResultSet rs = ps.executeQuery();
        while (rs.next()) {
            ItensInativo dto = new ItensInativo();
            dto.setCod_empresa(rs.getString("cod_empresa"));
            dto.setCod_item(rs.getString("cod_item"));
            dto.setCod_grade_1(rs.getString("cod_grade_1"));
            dto.setCod_grade_2(rs.getString("cod_grade_2"));
            dto.setCod_grade_3(rs.getString("cod_grade_3"));
            dto.setCod_grade_4(rs.getString("cod_grade_4"));
            dto.setCod_grade_5(rs.getString("cod_grade_5"));
            dto.setDat_inativo(rs.getDate("dat_inativo"));
            lista.add(dto);
        }
        rs.close();
        return lista;
    }

    /**
     *	Verifica se exite este item na tabela ped_itens_grade para se inativado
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
            String grade3, String grade4, String grade5, String codEmpresa) throws SQLException, ClassNotFoundException, IOException {
        boolean ok = false;
        String sql = "  SELECT  COD_ITEM, "
                + "          COD_GRADE_1, "
                + "          COD_GRADE_2, "
                + "          COD_GRADE_3, "
                + "          COD_GRADE_4, "
                + "          COD_GRADE_5 "
                + "  FROM    ALB_ITENS_INATIVO "
                + "  WHERE   COD_ITEM = RPAD (?, 15) "
                + "  AND     COD_GRADE_1 = RPAD (?, 15) "
                + "  AND     COD_GRADE_2 = RPAD (?, 15) "
                + "  AND     COD_GRADE_3 = RPAD (?, 15) "
                + "  AND     COD_GRADE_4 = RPAD (?, 15) "
                + "  AND     COD_GRADE_5 = RPAD (?, 15) "
                + "  AND     COD_EMPRESA = ? ";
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
            ok = true;
        }
        rs.close();
        stmt.close();
        return ok;
    }

    /**
     *	Método insere data de inativação de um item da regra do Item Inativo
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
            Date dat_inativo, String codEmpresa) throws SQLException, ClassNotFoundException, IOException {
        boolean ok = false;
        String sql = "";
        sql = " INSERT INTO ALB_ITENS_INATIVO(COD_EMPRESA, "
                + "                               COD_ITEM, "
                + "                               COD_GRADE_1 ,  "
                + "                               COD_GRADE_2,  "
                + "                               COD_GRADE_3, "
                + "                               COD_GRADE_4, "
                + "                               COD_GRADE_5, "
                + "                               DAT_INATIVO) "
                + "                     VALUES(?, ?, ?, ?, ?, ?, ?, ?)";
        PreparedStatement stmt = getOraclePreparedStatement(sql);
        stmt.setString(1, codEmpresa);
        stmt.setString(2, codItem);
        stmt.setString(3, grade1);
        stmt.setString(4, grade2);
        stmt.setString(5, grade3);
        stmt.setString(6, grade4);
        stmt.setString(7, grade5);
        stmt.setDate(8, (java.sql.Date) dat_inativo);

        int ins = stmt.executeUpdate();
        if (ins > 0) {
            ok = true;
        }
        JOptionPane.showMessageDialog(null, "Item Inativo inserido com sucesso");
        stmt.close();
        return ok;
    }

    /**
     *	Método atualiza data de inativação de um item da regra do Item Inativo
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
            Date dat_inativo, String codEmpresa) throws SQLException, ClassNotFoundException, IOException {
        boolean ok = false;
        String sql = "";
        sql = " UPDATE  ALB_ITENS_INATIVO"
                + " SET     DAT_INATIVO = ? "
                + " WHERE   COD_EMPRESA = ? "
                + " AND     COD_ITEM = ? "
                + " AND     COD_GRADE_1 = ? "
                + " AND     COD_GRADE_2 = ? "
                + " AND     COD_GRADE_3 = ? "
                + " AND     COD_GRADE_4 = ? "
                + " AND     COD_GRADE_5 = ? ";
        PreparedStatement stmt = getOraclePreparedStatement(sql);
        stmt.setDate(1, (java.sql.Date) dat_inativo);
        stmt.setString(2, codEmpresa);
        stmt.setString(3, codItem);
        stmt.setString(4, grade1);
        stmt.setString(5, grade2);
        stmt.setString(6, grade3);
        stmt.setString(7, grade4);
        stmt.setString(8, grade5);
        if (stmt.execute()) {
            ok = true;
        }
        JOptionPane.showMessageDialog(null, "Item Inativo atualizado com sucesso");
        stmt.close();
        return ok;
    }

    /**
     *	Método exclui um item da regra do Item Inativo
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
            String grade3, String grade4, String grade5, String codEmpresa) throws SQLException, ClassNotFoundException, IOException {
        boolean ok = false;
        String sql = "";
        sql = " DELETE  FROM ALB_ITENS_INATIVO "
                + " WHERE   COD_EMPRESA = ? "
                + " AND     COD_ITEM = ? "
                + " AND     COD_GRADE_1 = ? "
                + " AND     COD_GRADE_2 = ? "
                + " AND     COD_GRADE_3 = ? "
                + " AND     COD_GRADE_4 = ? "
                + " AND     COD_GRADE_5 = ? ";
        PreparedStatement stmt = getOraclePreparedStatement(sql);
        stmt.setString(1, codEmpresa);
        stmt.setString(2, codItem);
        stmt.setString(3, grade1);
        stmt.setString(4, grade2);
        stmt.setString(5, grade3);
        stmt.setString(6, grade4);
        stmt.setString(7, grade5);
        if (stmt.execute()) {
            ok = true;
        }
        JOptionPane.showMessageDialog(null, "Item Inativo excluido com sucesso");
        stmt.close();
        return ok;
    }
}
