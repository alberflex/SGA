/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package br.com.alberflex.model.dao;

import API.sysVariaveis;
import br.com.alberflex.dba.DataBase;
import br.com.alberflex.model.dto.Empresa;
import br.com.alberflex.model.dto.Estoque;
import br.com.alberflex.model.dto.Item;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import util.Data;

/**
 *
 * @author tsutilo
 * @version 2.0
 * @update 27/01/2020 - icorrea
 */
public class EstoqueDAO extends DataBase {

    /**
     *
     * @author tsutilo
     * @Version 2.0
     */
    public EstoqueDAO() throws SQLException {
    }

    /**
     * Insere os dados na tabela Alb_Estoque_Fabrica dos chamado que estão sendo
     * abertos.
     *
     * @author Tiago Sutilo
     * @since 13/01/2010
     * @version 1
     * @param dto
     * @return
     * @throws SQLException
     *
     */
    public boolean inserirRegitro(Estoque dto) throws SQLException, ClassNotFoundException, IOException {
        boolean ok = false;
        String sql = " INSERT INTO ALB_ESTOQUE_FABRICA ( COD_EMPRESA, COD_ITEM, "
                + " COD_GRADE_1, COD_GRADE_2, COD_GRADE_3, COD_GRADE_4, COD_GRADE_5, "
                + " QTD_TOTAL, QTD_RETIRA) VALUES(?, ?, ?, ?, ?, ?, ?, ?, '0')";

        PreparedStatement pstmt = getOraclePreparedStatement(sql);
        pstmt.setString(1, dto.getEmpresa().getCodEmpresa());
        pstmt.setString(2, dto.getItem().getCodItem());
        pstmt.setString(3, dto.getCodGrade1());
        pstmt.setString(4, dto.getCodGrade2());
        pstmt.setString(5, dto.getCodGrade3());
        pstmt.setString(6, dto.getCodGrade4());
        pstmt.setString(7, dto.getCodGrade5());
        pstmt.setInt(8, dto.getQtdTotal());
        ResultSet rs = pstmt.executeQuery();
        while (rs.next()) {
            ok = true;
        }
        rs.close();
        pstmt.close();
        return ok;
    }

    /**
     * Recupera os dados da tabelas alb_estoque_Fabrica atraves dos paramentros
     * passados.
     *
     * @author Tiago Sutilo
     * @since 13/01/2010
     * @version 1
     * @return Retorna e retorna os dados da tabelas.
     * @throws SQLException
     *
     */
    public List<Estoque> listadeRegistros(String codEmpresa) throws SQLException, ClassNotFoundException, IOException {
        List<Estoque> lista = new ArrayList<Estoque>();
        String sql = " SELECT   COD_ITEM, "
                + "          COD_GRADE_1, "
                + "          COD_GRADE_2, "
                + "          COD_GRADE_3, "
                + "          COD_GRADE_4, "
                + "          COD_GRADE_5, "
                + "          QTD_TOTAL, "
                + "          QTD_RETIRA "
                + " FROM     ALB_ESTOQUE_FABRICA "
                + " where    cod_empresa = ? ";
        PreparedStatement ps = getOraclePreparedStatement(sql);
        ps.setString(1, codEmpresa);
        ResultSet rs = ps.executeQuery();
        while (rs.next()) {
            Estoque dto = new Estoque();
            dto.setItem(new Item(new Empresa(codEmpresa), rs.getString("cod_item")));
            dto.setCodGrade1(rs.getString("cod_grade_1"));
            dto.setCodGrade2(rs.getString("cod_grade_2"));
            dto.setCodGrade3(rs.getString("cod_grade_3"));
            dto.setCodGrade4(rs.getString("cod_grade_4"));
            dto.setCodGrade5(rs.getString("cod_grade_5"));
            dto.setQtdTotal(rs.getInt("qtd_total"));
            dto.setQtdRetira(rs.getInt("qtd_retira"));
            lista.add(dto);
        }
        rs.close();
        return lista;

    }

    /**
     * Recupera os dados da tabelas alb_estoque_Fabrica atraves dos paramentros
     * passados.
     *
     * @author Tiago Sutilo
     * @since 13/01/2010
     * @version 1
     * @return Retorna e retorna os dados da tabelas.
     * @throws SQLException
     *
     */
    public List<Estoque> registroUnico(String codItem, String grade1,
            String grade2, String grade3,
            String grade4, String grade5, String codEmpresa) throws SQLException, ClassNotFoundException, IOException {
        List<Estoque> lista = new ArrayList<Estoque>();
        String sql = " SELECT   COD_ITEM, "
                + "          COD_GRADE_1, "
                + "          COD_GRADE_2, "
                + "          COD_GRADE_3, "
                + "          COD_GRADE_4, "
                + "          COD_GRADE_5, "
                + "          QTD_TOTAL, "
                + "          QTD_RETIRA "
                + " FROM     ALB_ESTOQUE_FABRICA "
                + " WHERE    COD_ITEM = ? "
                + " AND      COD_GRADE_1 = ? "
                + " AND      COD_GRADE_2 = ? "
                + " AND      COD_GRADE_3 = ? "
                + " AND      COD_GRADE_4 = ? "
                + " AND      COD_GRADE_5 = ? "
                + " and      cod_empresa = ?";
        PreparedStatement pstmt = getOraclePreparedStatement(sql);
        pstmt.setString(1, codItem);
        pstmt.setString(2, grade1);
        pstmt.setString(3, grade2);
        pstmt.setString(4, grade3);
        pstmt.setString(5, grade4);
        pstmt.setString(6, grade5);
        pstmt.setString(7, codEmpresa);
        ResultSet rs = pstmt.executeQuery();
        while (rs.next()) {
            Estoque dto = new Estoque();
            dto.setItem(new Item(new Empresa(codEmpresa), rs.getString("cod_item")));
            dto.setCodGrade1(rs.getString("cod_grade_1"));
            dto.setCodGrade2(rs.getString("cod_grade_2"));
            dto.setCodGrade3(rs.getString("cod_grade_3"));
            dto.setCodGrade4(rs.getString("cod_grade_4"));
            dto.setCodGrade5(rs.getString("cod_grade_5"));
            dto.setQtdTotal(rs.getInt("qtd_total"));
            dto.setQtdRetira(rs.getInt("qtd_retira"));
            lista.add(dto);
        }
        rs.close();
        pstmt.close();
        return lista;

    }

    /**
     * Atualiza os dados da tabelas alb_estoque_fabrica atraves dos paramentros
     * passados.
     *
     * @author Tiago Sutilo
     * @since 21/05/2009
     * @version 1
     * @param codItem
     * @param grade1
     * @param grade2
     * @param grade3
     * @param grade4
     * @param grade5
     * @throws SQLException
     *
     */
    public boolean alterarRegistro(int total, String codItem, String grade1,
            String grade2, String grade3, String grade4,
            String grade5, String codEmpresa) throws SQLException, ClassNotFoundException, IOException {
        boolean ok = false;
        String sql = " UPDATE   ALB_ESTOQUE_FABRICA "
                + " SET      QTD_TOTAL = ?, QTD_RETIRA = '0' "
                + " WHERE    COD_ITEM = ? "
                + " AND      COD_GRADE_1 = ? "
                + " AND      COD_GRADE_2 = ? "
                + " AND      COD_GRADE_3 = ? "
                + " AND      COD_GRADE_4 = ? "
                + " AND      COD_GRADE_5 = ? "
                + " and      cod_empresa = ? ";
        PreparedStatement pstmt = getOraclePreparedStatement(sql);
        pstmt.setInt(1, total);
        pstmt.setString(2, codItem);
        pstmt.setString(3, grade1);
        pstmt.setString(4, grade2);
        pstmt.setString(5, grade3);
        pstmt.setString(6, grade4);
        pstmt.setString(7, grade5);
        pstmt.setString(8, codEmpresa);
        ResultSet rs = pstmt.executeQuery();
        while (rs.next()) {
            ok = true;
        }
        rs.close();
        pstmt.close();
        return ok;
    }

    /**
     * Excluir os dados da tabelas alb_estoque_fabrica atraves dos paramentros
     * passados.
     *
     * @author Tiago Sutilo
     * @since 13/01/2010
     * @version 1
     * @param codItem
     * @param grade1
     * @param grade2
     * @param grade3
     * @param grade4
     * @param grade5
     * @throws SQLException
     *
     */
    public boolean excluirRegistro(String codItem, String grade1, String grade2,
            String grade3, String grade4, String grade5,
            String codEmpresa) throws SQLException, ClassNotFoundException, IOException {
        boolean ok = false;
        String sql = " DELETE   ALB_ESTOQUE_FABRICA "
                + " WHERE    COD_ITEM = ? "
                + " AND      COD_GRADE_1 = ? "
                + " AND      COD_GRADE_2 = ? "
                + " AND      COD_GRADE_3 = ? "
                + " AND      COD_GRADE_4 = ? "
                + " AND      COD_GRADE_5 = ? "
                + " and      cod_empresa = ? ";
        PreparedStatement pstmt = getOraclePreparedStatement(sql);
        pstmt.setString(1, codItem);
        pstmt.setString(2, grade1);
        pstmt.setString(3, grade2);
        pstmt.setString(4, grade3);
        pstmt.setString(5, grade4);
        pstmt.setString(6, grade5);
        pstmt.setString(7, codEmpresa);
        ResultSet rs = pstmt.executeQuery();
        while (rs.next()) {
            ok = true;
        }
        rs.close();
        pstmt.close();
        return ok;
    }

    /**
     * recuperar os dados da tabelas alb_estoque_fabrica atraves dos paramentros
     * passados.
     *
     * @author Tiago Sutilo
     * @since 21/05/2009
     * @version 1
     * @param codItem
     * @param grade1
     * @param grade2
     * @param grade3
     * @param grade4
     * @param grade5
     * @throws SQLException
     *
     */
    public boolean consultarRegistro(String codItem, String grade1, String grade2,
            String grade3, String grade4, String grade5,
            String codEmpresa) throws SQLException, ClassNotFoundException, IOException {
        boolean ok = false;
        String sql = " SELECT   * "
                + " FROM     ALB_ESTOQUE_FABRICA"
                + " WHERE    COD_ITEM = ? "
                + " AND      COD_GRADE_1 = ? "
                + " AND      COD_GRADE_2 = ? "
                + " AND      COD_GRADE_3 = ? "
                + " AND      COD_GRADE_4 = ? "
                + " AND      COD_GRADE_5 = ? "
                + " and      cod_empresa = ? ";

        PreparedStatement pstmt = getOraclePreparedStatement(sql);
        pstmt.setString(1, codItem);
        pstmt.setString(2, grade1);
        pstmt.setString(3, grade2);
        pstmt.setString(4, grade3);
        pstmt.setString(5, grade4);
        pstmt.setString(6, grade5);
        pstmt.setString(7, codEmpresa);
        ResultSet rs = pstmt.executeQuery();
        while (rs.next()) {
            ok = true;
        }
        rs.close();
        pstmt.close();
        return ok;
    }

    public BigDecimal getQtdEstoque(String cod_empresa, String cod_item) {

        BigDecimal qtd = BigDecimal.ZERO;
        try {
            String sql = "SELECT decode(Sum(qtd_saldo),null,0,Sum(qtd_saldo)) AS QTD FROM estoque_lote "
                    + "WHERE COD_EMPRESA = ? "
                    + "AND COD_ITEM = rpad(?,15) "
                    + "AND IES_SITUA_QTD = 'L'";

            PreparedStatement pmst = DataBase.getOraclePreparedStatement(sql);
            pmst.setString(1, sysVariaveis.getCodEmpresa());
            pmst.setString(2, cod_item);

            ResultSet rs = pmst.executeQuery();

            while (rs.next()) {
                qtd = qtd.add(rs.getBigDecimal("qtd"));
            }

            rs.close();
            pmst.close();

        } catch (Exception e) {
            e.printStackTrace();;
        }

        return qtd;

    }

    public BigDecimal getConsumoMedio(String codEmpresa, String codItem, Date dataIni, Date dataFim) {

        BigDecimal media = BigDecimal.ZERO;

        try {
            String sql = "SELECT e.IES_TIP_MOVTO, o.ies_tipo, e.QTD_MOVTO as qtd "
                    + "from estoque_trans e, ESTOQUE_OPERAC o "
                    + "where e.cod_empresa = o.cod_empresa "
                    + "and e.cod_operacao = o.cod_operacao "
                    + "and e.cod_operacao <> 'AR' "
                    + "and e.cod_operacao <> 'INSP' "
                    + "and e.cod_empresa = ? "
                    + "and e.cod_item = ? "
                    + "and dat_movto >= ? "
                    + "and dat_movto <= ? ";

            PreparedStatement pmst = DataBase.getOraclePreparedStatement(sql);
            pmst.setString(1, codEmpresa);
            pmst.setString(2, codItem);
            pmst.setDate(3, (new Data()).getDate2SQLDate(dataIni));
            pmst.setDate(4, (new Data()).getDate2SQLDate(dataFim));

            ResultSet rs = pmst.executeQuery();

            while (rs.next()) {

                if (rs.getString("ies_tipo").equals("S")) {
                    if (rs.getString("IES_TIP_MOVTO").equals("N")) {
                        media = media.add(rs.getBigDecimal("qtd"));
                    } else {
                        media = media.subtract(rs.getBigDecimal("qtd"));
                    }
                }

                if (rs.getString("ies_tipo").equals("E")) {
                    if (rs.getString("IES_TIP_MOVTO").equals("N")) {
                        media = media.subtract(rs.getBigDecimal("qtd"));
                    } else {
                        media = media.add(rs.getBigDecimal("qtd"));
                    }
                }
            }

            rs.close();
            pmst.close();

            if (media.compareTo(BigDecimal.ZERO) > 0) {
                BigDecimal dif = new BigDecimal((dataFim.getTime() - dataIni.getTime()) / (24 * 60 * 60 * 1000));

                media = media.multiply(new BigDecimal(30)).divide(dif, 6, RoundingMode.HALF_UP);
            }


        } catch (Exception e) {
            e.printStackTrace();;
        }

        return media;

    }
    
    //// #50230 - icorrea - 27/01/2020
    public boolean inserirEstoque(Connection con, Estoque estoque) throws SQLException, Throwable {
        // QTD_LIBERADA, QTD_IMPEDIDA, QTD_REJEITADA, QTD_LIB_EXCEP, QTD_DISP_VENDA, QTD_RESERVADA = 0
        // DAT_ULT_INVENT, DAT_ULT_ENTRADA, DAT_ULT_SAIDA = null
        String insert = " INSERT INTO ESTOQUE "
                + "              (COD_EMPRESA, COD_ITEM, QTD_LIBERADA, QTD_IMPEDIDA, "
                + "               QTD_REJEITADA, QTD_LIB_EXCEP, QTD_DISP_VENDA, QTD_RESERVADA, "
                + "               DAT_ULT_INVENT, DAT_ULT_ENTRADA, DAT_ULT_SAIDA) "
                + "       VALUES (?, ?, 0, 0, 0, 0, 0, 0, NULL, NULL, NULL) ";
        PreparedStatement pstmt = con.prepareStatement(insert);
        int contParam = 1;
        pstmt.setString(contParam++, estoque.getEmpresa().getCodEmpresa());
        pstmt.setString(contParam++, estoque.getItem().getCodItem());
        boolean toReturn = (pstmt.executeUpdate() == 1);
        pstmt.close();
        return toReturn;
    }
    
    //// #50230 - icorrea - 30/01/2020
    public Estoque buscarEstoque(Estoque estoque) 
            throws ClassNotFoundException, IOException, FileNotFoundException, SQLException {
        
        Estoque toReturn = null;
        String sql = " SELECT COD_EMPRESA, COD_ITEM, QTD_LIBERADA, QTD_IMPEDIDA, QTD_REJEITADA, QTD_LIB_EXCEP, "
                + "           QTD_DISP_VENDA, QTD_RESERVADA, DAT_ULT_INVENT, DAT_ULT_ENTRADA, DAT_ULT_SAIDA "
                + "    FROM   LOGIX.ESTOQUE "
                + "    WHERE  COD_EMPRESA = ? "
                + "    AND    COD_ITEM = RPAD(?,15) ";
        PreparedStatement pstmt = DataBase.getOraclePreparedStatement(sql);
        pstmt.setString(1, estoque.getEmpresa().getCodEmpresa());
        pstmt.setString(2, estoque.getItem().getCodItem());
        ResultSet rs = pstmt.executeQuery();
        if (rs.next()) {
            toReturn = new Estoque();
            Empresa empresa = new Empresa(rs.getString("COD_EMPRESA"));
            toReturn.setEmpresa(empresa);
            toReturn.setItem(new Item(empresa, rs.getString("COD_ITEM")));
            toReturn.setQtdLiberada(rs.getBigDecimal("QTD_LIBERADA"));
            toReturn.setQtdImpedida(rs.getBigDecimal("QTD_IMPEDIDA"));
            toReturn.setQtdRejeitada(rs.getBigDecimal("QTD_REJEITADA"));
            toReturn.setQtdLibExcep(rs.getBigDecimal("QTD_LIB_EXCEP"));
            toReturn.setQtdDispVenda(rs.getBigDecimal("QTD_DISP_VENDA"));
            toReturn.setQtdReservada(rs.getBigDecimal("QTD_RESERVADA"));
            toReturn.setDatUltInvent(rs.getDate("DAT_ULT_INVENT"));
            toReturn.setDatUltEntrada(rs.getDate("DAT_ULT_ENTRADA"));
            toReturn.setDatUltSaida(rs.getDate("DAT_ULT_SAIDA"));
        }
        rs.close();
        pstmt.close();
        return toReturn;
        
    }
    
}
