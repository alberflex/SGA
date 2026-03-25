/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package br.com.alberflex.model.dao;

import API.sysVariaveis;
import br.com.alberflex.dba.DataBase;
import br.com.alberflex.model.dto.Empresa;
import br.com.alberflex.model.dto.EstrutGrade;
import br.com.alberflex.model.dto.Item;
import br.com.alberflex.model.dto.TravaProcessamento;
import java.io.IOException;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.LinkedList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author tsutilo
 * @version 2.0
 * @update 24/01/2020 - icorrea
 */
public class EstrutGradeDAO extends DataBase {

    private static final long serialVersionUID = 1L;

    /**
     * Construtor padrão
     *
     * @author tsutilo
     * @version 1.0
     */
    public EstrutGradeDAO() {
    }

    public List<EstrutGrade> getBuscarItem(String codEmpresa, String codItem) throws ClassNotFoundException, IOException, SQLException {
        List<EstrutGrade> toReturn = new LinkedList<EstrutGrade>();
        PreparedStatement ps = getOraclePreparedStatement(" SELECT  * "
                + " FROM    ESTRUT_GRADE "
                + " WHERE   COD_EMPRESA = '" + codEmpresa + "'"
                + " AND     COD_ITEM_COMPON = '" + codItem + "'");
        //ps.setString(1, codEmpresa);
        //ps.setString(2, codItem);
        ResultSet rs = ps.executeQuery();
        while (rs.next()) {
            EstrutGrade eg = new EstrutGrade();
            populateEstrutGrade(eg, rs);
            toReturn.add(eg);
        }
        ps.close();
        rs.close();
        return toReturn;
    }

    public TravaProcessamento SelectProcessamento(String modulo) {
        TravaProcessamento toReturn = new TravaProcessamento();
        String sql = " SELECT PROCESSO, USUARIO, DATA "
                + " FROM ALB_TRAVA_PROCESSO "
                + " WHERE COD_EMPRESA = ? "
                + "AND MODULO = RPAD(?,7)";
        try {
            PreparedStatement pstmt = getOraclePreparedStatement(sql);
            pstmt.setString(1, sysVariaveis.getCodEmpresa());
            pstmt.setString(2, modulo);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                toReturn.setProcesso(rs.getString("PROCESSO"));
                toReturn.setData(rs.getTimestamp("DATA"));
                toReturn.setUsuario(rs.getString("USUARIO"));
            }
            pstmt.close();
        } catch (Exception ex) {
            Logger.getLogger(EstrutGradeDAO.class.getName()).log(Level.SEVERE, null, ex);
        }

        return toReturn;
    }

    public boolean validarItem(String codItem) {
        boolean toReturn = false;
        String sql = " SELECT count(*)  "
                + " FROM ITEM  "
                + " WHERE COD_EMPRESA = ?  "
                + " AND COD_ITEM = RPAD(?,15) ";
        try {
            PreparedStatement pstmt = getOraclePreparedStatement(sql);
            pstmt.setString(1, sysVariaveis.getCodEmpresa());
            pstmt.setString(2, codItem);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                toReturn = rs.getInt(1) > 0;
            }
            pstmt.close();
        } catch (Exception ex) {
            Logger.getLogger(EstrutGradeDAO.class.getName()).log(Level.SEVERE, null, ex);
        }

        return toReturn;
    }

    public void insertProcessamento(String modulo) {
        String sql = " INSERT INTO ALB_TRAVA_PROCESSO VALUES(?,?,'alterar',?,sysdate) ";
        try {
            PreparedStatement pstmt = getOraclePreparedStatement(sql);
            pstmt.setString(1, sysVariaveis.getCodEmpresa());
            pstmt.setString(2, modulo);
            pstmt.setString(3, sysVariaveis.getUser());
            pstmt.execute();

            pstmt.close();
        } catch (Exception ex) {
            Logger.getLogger(EstrutGradeDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    public void deleteProcessamento(String modulo) {
        String sql = " DELETE FROM ALB_TRAVA_PROCESSO WHERE COD_EMPRESA = ? AND MODULO = ? ";
        try {
            PreparedStatement pstmt = getOraclePreparedStatement(sql);
            pstmt.setString(1, sysVariaveis.getCodEmpresa());
            pstmt.setString(2, modulo);
            pstmt.execute();

            pstmt.close();
        } catch (Exception ex) {
            Logger.getLogger(EstrutGradeDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    public List<EstrutGrade> getItem(String codItem, String codEmpresa) throws ClassNotFoundException, IOException, SQLException {
        List<EstrutGrade> toReturn = new LinkedList<EstrutGrade>();

        String sql = " SELECT   EG.COD_EMPRESA, "
                + "          EG.COD_ITEM_PAI, "
                + "          EG.COD_GRADE_1,  "
                + "          EG.COD_GRADE_2, "
                + "          EG.COD_GRADE_3, "
                + "          EG.COD_GRADE_4, "
                + "          EG.COD_GRADE_5, "
                + "          I.DEN_ITEM, "
                + "          EG.COD_ITEM_COMPON, "
                + "          EG.COD_GRADE_COMP_1, "
                + "          EG.COD_GRADE_COMP_2, "
                + "          EG.COD_GRADE_COMP_3, "
                + "          EG.COD_GRADE_COMP_4, "
                + "          EG.COD_GRADE_COMP_5, "
                + "          EG.QTD_NECESSARIA, "
                + "          EG.PCT_REFUG, "
                + "          EG.DAT_VALIDADE_INI, "
                + "          EG.DAT_VALIDADE_FIM, "
                + "          EG.TMP_RESSUP_SOBR, "
                + "          EG.COD_CENT_CUST, "
                + "          EG.COD_COMP_CUSTO, "
                + "          EG.NUM_SEQUENCIA, "
                + "          EG.PARAMETROS, "
                + "          EG.COD_POSICAO, "
                + "          EG.TEXTO "
                + " FROM     ESTRUT_GRADE  EG, "
                + "          ITEM I "
                + " WHERE    EG.COD_EMPRESA = I.COD_EMPRESA "
                + " AND      EG.COD_ITEM_PAI = I.COD_ITEM "
                + " AND      EG.COD_ITEM_COMPON = '" + codItem + "' "
                + " and      eg.cod_empresa = '" + codEmpresa + "' "
                + " AND      (EG.DAT_VALIDADE_FIM >SYSDATE "
                + " OR       trim(eg.dat_validade_fim) ='' "
                + " OR       eg.dat_validade_fim is null) "
                + " ORDER BY EG.COD_ITEM_PAI ";
        PreparedStatement ps = getOraclePreparedStatement(sql);
        //ps.setString(1, codItem);
        //ps.setString(2, codEmpresa);
        ResultSet rs = ps.executeQuery();
        while (rs.next()) {
            EstrutGrade eg = new EstrutGrade();
            populateEstrutGradeDesc(eg, rs);
            toReturn.add(eg);
        }
        ps.close();
        rs.close();
        return toReturn;
    }

    public List<EstrutGrade> getItem(String codItem, String codItemFinal, String codEmpresa) throws ClassNotFoundException, IOException, SQLException {
        List<EstrutGrade> toReturn = new LinkedList<EstrutGrade>();
        String sql = " SELECT   EG.COD_EMPRESA, "
                + "          EG.COD_ITEM_PAI, "
                + "          EG.COD_GRADE_1,  "
                + "          EG.COD_GRADE_2, "
                + "          EG.COD_GRADE_3, "
                + "          EG.COD_GRADE_4, "
                + "          EG.COD_GRADE_5, "
                + "          I.DEN_ITEM, "
                + "          EG.COD_ITEM_COMPON, "
                + "          EG.COD_GRADE_COMP_1, "
                + "          EG.COD_GRADE_COMP_2, "
                + "          EG.COD_GRADE_COMP_3, "
                + "          EG.COD_GRADE_COMP_4, "
                + "          EG.COD_GRADE_COMP_5, "
                + "          EG.QTD_NECESSARIA, "
                + "          EG.PCT_REFUG, "
                + "          EG.DAT_VALIDADE_INI, "
                + "          EG.DAT_VALIDADE_FIM, "
                + "          EG.TMP_RESSUP_SOBR, "
                + "          EG.COD_CENT_CUST, "
                + "          EG.COD_COMP_CUSTO, "
                + "          EG.NUM_SEQUENCIA, "
                + "          EG.PARAMETROS, "
                + "          EG.COD_POSICAO, "
                + "          EG.TEXTO "
                + " FROM     ESTRUT_GRADE  EG, "
                + "          ITEM I "
                + " WHERE    EG.COD_EMPRESA = I.COD_EMPRESA "
                + " AND      EG.COD_ITEM_PAI = I.COD_ITEM "
                + " AND      EG.COD_ITEM_COMPON = ? "
                + " AND      EG.COD_ITEM_PAI LIKE ? "
                + " and      eg.cod_empresa = ? "
                + " AND      (EG.DAT_VALIDADE_FIM >SYSDATE "
                + " OR       trim(eg.dat_validade_fim) ='' "
                + " OR       eg.dat_validade_fim is null) "
                + " ORDER BY EG.COD_ITEM_PAI ";
        PreparedStatement ps = getOraclePreparedStatement(sql);
        ps = getOraclePreparedStatement(sql);
        ps.setString(1, codItem);
        ps.setString(2, codItemFinal);
        ps.setString(3, codEmpresa);
        ResultSet rs = ps.executeQuery();
        while (rs.next()) {
            EstrutGrade eg = new EstrutGrade();
            populateEstrutGradeDesc(eg, rs);
            toReturn.add(eg);
        }
        ps.close();
        rs.close();
        return toReturn;
    }

    public List<EstrutGrade> getItem(String codItem, String codItemPai, String codGrade1,
            String codGrade2, String codGrade3, String codGrade4,
            String codGrade5, String codEmpresa)
            throws ClassNotFoundException, IOException, SQLException {
        List<EstrutGrade> toReturn = new LinkedList<EstrutGrade>();
        String sql = " SELECT   EG.COD_EMPRESA, "
                + "          EG.COD_ITEM_PAI, "
                + "          EG.COD_GRADE_1,  "
                + "          EG.COD_GRADE_2, "
                + "          EG.COD_GRADE_3, "
                + "          EG.COD_GRADE_4, "
                + "          EG.COD_GRADE_5, "
                + "          I.DEN_ITEM, "
                + "          EG.COD_ITEM_COMPON, "
                + "          EG.COD_GRADE_COMP_1, "
                + "          EG.COD_GRADE_COMP_2, "
                + "          EG.COD_GRADE_COMP_3, "
                + "          EG.COD_GRADE_COMP_4, "
                + "          EG.COD_GRADE_COMP_5, "
                + "          EG.QTD_NECESSARIA, "
                + "          EG.PCT_REFUG, "
                + "          EG.DAT_VALIDADE_INI, "
                + "          EG.DAT_VALIDADE_FIM, "
                + "          EG.TMP_RESSUP_SOBR, "
                + "          EG.COD_CENT_CUST, "
                + "          EG.COD_COMP_CUSTO, "
                + "          EG.NUM_SEQUENCIA, "
                + "          EG.PARAMETROS, "
                + "          EG.COD_POSICAO, "
                + "          EG.TEXTO "
                + " FROM     ESTRUT_GRADE  EG, "
                + "          ITEM I"
                + " WHERE    EG.COD_EMPRESA = I.COD_EMPRESA"
                + " AND      EG.COD_ITEM_PAI = I.COD_ITEM"
                + " AND    EG.COD_ITEM_COMPON = ? "
                + " AND    EG.COD_ITEM_PAI LIKE ? "
                + " AND    EG.COD_GRADE_1 LIKE ? "
                + " AND    EG.COD_GRADE_2 LIKE ? "
                + " AND    EG.COD_GRADE_3 LIKE ? "
                + " AND    EG.COD_GRADE_4 LIKE ? "
                + " AND    EG.COD_GRADE_5 LIKE ? "
                + " and    eg.cod_empresa = ? "
                + " AND    (EG.DAT_VALIDADE_FIM >SYSDATE "
                + " OR     trim(eg.dat_validade_fim) ='' "
                + " OR     eg.dat_validade_fim is null)"
                + " ORDER BY EG.COD_ITEM_PAI ";
        PreparedStatement ps = getOraclePreparedStatement(sql);
        ps.setString(1, codItem);
        ps.setString(2, codItemPai);
        ps.setString(3, codGrade1);
        ps.setString(4, codGrade2);
        ps.setString(5, codGrade3);
        ps.setString(6, codGrade4);
        ps.setString(7, codGrade5);
        ps.setString(8, codEmpresa);
        ResultSet rs = ps.executeQuery();
        while (rs.next()) {
            EstrutGrade eg = new EstrutGrade();
            populateEstrutGradeDesc(eg, rs);
            toReturn.add(eg);
        }
        ps.close();
        rs.close();
        return toReturn;
    }

    public boolean bloquearItemAntigo(String CodEmpresa, String codItemPai, String codGrade1,
            String codGrade2, String codGrade3, String codGrade4,
            String codGrade5, String codItemCompon, Date dataValidade, Connection con) {
        boolean toReturn = false;
        String sql = "";
        PreparedStatement ps;
        
        sql = " UPDATE   ESTRUT_GRADE "
                + " SET      DAT_VALIDADE_FIM =  ? "
                + " WHERE    COD_EMPRESA = rpad(?,2) "
                + " AND      COD_ITEM_PAI = rpad(?,15) "
                + " AND      COD_GRADE_1 = rpad(?,15) "
                + " AND      COD_GRADE_2 = rpad(?,15) "
                + " AND      COD_GRADE_3 = rpad(?,15) "
                + " AND      COD_GRADE_4= rpad(?,15) "
                + " AND      COD_GRADE_5 = rpad(?,15) "
                + " AND      COD_ITEM_COMPON = rpad(?,15) ";

        try {
            
            //ps = getOraclePreparedStatement(sql);
            ps = con.prepareStatement(sql);
            ps.setDate(1, dataValidade);
            ps.setString(2, CodEmpresa);
            ps.setString(3, codItemPai);
            ps.setString(4, codGrade1);
            ps.setString(5, codGrade2);
            ps.setString(6, codGrade3);
            ps.setString(7, codGrade4);
            ps.setString(8, codGrade5);
            ps.setString(9, codItemCompon);
            ps.execute();
            toReturn = true;
            ps.close();
            
        } catch (SQLException ex) {
            toReturn = false;
            Logger.getLogger(EstrutGradeDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
            
        /*PreparedStatement ps = getOraclePreparedStatement(" UPDATE   ESTRUT_GRADE "
                + " SET      DAT_VALIDADE_FIM =  '" + dataValidade + "'"
                + " WHERE    COD_EMPRESA = '" + CodEmpresa + "'"
                + " AND      COD_ITEM_PAI = '" + codItemPai + "'"
                + " AND      COD_GRADE_1 = '" + codGrade1 + "'"
                + " AND      COD_GRADE_2 = '" + codGrade2 + "'"
                + " AND      COD_GRADE_3 = '" + codGrade3 + "'"
                + " AND      COD_GRADE_4= '" + codGrade4 + "'"
                + " AND      COD_GRADE_5 = '" + codGrade5 + "'"
                + " AND      COD_ITEM_COMPON = '" + codItemCompon + "'");
        //ps.setString(1, CodEmpresa);
        //ps.setString(2, codItemPai);
        //ps.setString(3, codGrade1);
        //ps.setString(4, codGrade2);
        //ps.setString(5, codGrade3);
        //ps.setString(6, codGrade4);
        //ps.setString(7, codGrade5);
        //ps.setString(8, codItemCompon);
        ps.execute();
        toReturn = true;
        ps.close();*/
        return toReturn;
    }

    public boolean validarExisteItemNovoEstrutura(String CodEmpresa, String codItemPai, String codGrade1,
            String codGrade2, String codGrade3, String codGrade4,
            String codGrade5, String codItemCompon)
            throws ClassNotFoundException, IOException, SQLException {
        boolean toReturn = false;

        String sql = " select * from estrut_grade "
                + " WHERE    COD_EMPRESA = ? "
                + " AND      COD_ITEM_PAI = rpad(?,15) "
                + " AND      COD_GRADE_1 = rpad(?,15) "
                + " AND      COD_GRADE_2 = rpad(?,15) "
                + " AND      COD_GRADE_3 = rpad(?,15) "
                + " AND      COD_GRADE_4= rpad(?,15) "
                + " AND      COD_GRADE_5 = rpad(?,15) "
                + " AND      COD_ITEM_COMPON = rpad(?,15) "
                + " AND (DAT_VALIDADE_INI < SYSDATE OR DAT_VALIDADE_INI IS NULL) "
                + " AND (DAT_VALIDADE_FIM > SYSDATE OR DAT_VALIDADE_FIM IS NULL) ";

        PreparedStatement ps = getOraclePreparedStatement(sql);
        ps.setString(1, CodEmpresa);
        ps.setString(2, codItemPai);
        ps.setString(3, codGrade1);
        ps.setString(4, codGrade2);
        ps.setString(5, codGrade3);
        ps.setString(6, codGrade4);
        ps.setString(7, codGrade5);
        ps.setString(8, codItemCompon);
        ResultSet rs = ps.executeQuery();
        
        if (rs.next()) {
            toReturn = true;
        }
        
        ps.close();
        return toReturn;
    }

    //// #48607 - icorrea - 04/06/2019
    // Retirado parâmetro codPosicao.
    public boolean atualizaItem(String codEmpresa, String codItemPai, String codGrade1,
            String codGrade2, String codGrade3, String codGrade4, String codGrade5,
            String codItemCompon, String codGradeComp1, String codGradeComp2,
            String codGradeComp3, String codGradeComp4, String codGradeComp5,
            Double qtdNecessaria, Double pctRefug, Date datValidadeIni, Date datValidadeFim,
            int tmpRessupSobr, int codCentCust, String CodCompCusto, int numSequencia,
            String parametro, /*int codPosicao,*/ String texto, Connection con)
            throws ClassNotFoundException, IOException, SQLException {
        boolean toReturn = false;
        String sql = "";
        PreparedStatement ps;
        
        //// #48607 - icorrea - 04/06/2019
        // Verifica última posição do item pai na ESTRUT_GRADE.
        int codPosicao = this.getCodPosicao(codEmpresa, codItemPai) + 1;
        
        if (datValidadeIni == null) {
            sql = " INSERT INTO  ESTRUT_GRADE (COD_EMPRESA, "
                    + "                            COD_ITEM_PAI, "
                    + "                            COD_GRADE_1, "
                    + "                            COD_GRADE_2, "
                    + "                            COD_GRADE_3, "
                    + "                            COD_GRADE_4, "
                    + "                            COD_GRADE_5, "
                    + "                            COD_ITEM_COMPON, "
                    + "                            COD_GRADE_COMP_1, "
                    + "                            COD_GRADE_COMP_2, "
                    + "                            COD_GRADE_COMP_3, "
                    + "                            COD_GRADE_COMP_4, "
                    + "                            COD_GRADE_COMP_5, "
                    + "                            QTD_NECESSARIA, "
                    + "                            PCT_REFUG, "
                    + "                            DAT_VALIDADE_INI, "
                    + "                            DAT_VALIDADE_FIM, "
                    + "                            TMP_RESSUP_SOBR, "
                    + "                            COD_CENT_CUST, "
                    + "                            COD_COMP_CUSTO, "
                    + "                            NUM_SEQUENCIA, "
                    + "                            PARAMETROS, "
                    + "                            COD_POSICAO, "
                    + "                            TEXTO) "
                    + "                            VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, "
                    + "                                    ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
                    //+ "                                    ?, ?, SYSDATE, (SYSDATE -1), ?, ?, ?, ?, ?, ?, ?)";
            //ps = getOraclePreparedStatement(sql);
            ps = con.prepareStatement(sql);
            ps.setString(1, codEmpresa);
            ps.setString(2, codItemPai);
            ps.setString(3, codGrade1);
            ps.setString(4, codGrade2);
            ps.setString(5, codGrade3);
            ps.setString(6, codGrade4);
            ps.setString(7, codGrade5);
            ps.setString(8, codItemCompon);
            ps.setString(9, codGradeComp1);
            ps.setString(10, codGradeComp2);
            ps.setString(11, codGradeComp3);
            ps.setString(12, codGradeComp4);
            ps.setString(13, codGradeComp5);
            ps.setDouble(14, qtdNecessaria);
            ps.setDouble(15, pctRefug);
            //ps.setDate(16, datValidadeIni);
            //ps.setDate(16, datValidadeFim);
            ps.setInt(16, tmpRessupSobr);
            ps.setInt(17, codCentCust);
            ps.setString(18, CodCompCusto);
            ps.setInt(19, numSequencia);
            ps.setString(20, parametro);
            ps.setInt(21, codPosicao);
            ps.setString(22, texto);
            ps.execute();
            toReturn = true;
            ps.close();

        } else {

            sql = " INSERT INTO  ESTRUT_GRADE( COD_EMPRESA, "
                    + "                            COD_ITEM_PAI, "
                    + "                            COD_GRADE_1, "
                    + "                            COD_GRADE_2, "
                    + "                            COD_GRADE_3, "
                    + "                            COD_GRADE_4, "
                    + "                            COD_GRADE_5, "
                    + "                            COD_ITEM_COMPON, "
                    + "                            COD_GRADE_COMP_1, "
                    + "                            COD_GRADE_COMP_2, "
                    + "                            COD_GRADE_COMP_3, "
                    + "                            COD_GRADE_COMP_4, "
                    + "                            COD_GRADE_COMP_5, "
                    + "                            QTD_NECESSARIA, "
                    + "                            PCT_REFUG, "
                    + "                            DAT_VALIDADE_INI, "
                    + "                            DAT_VALIDADE_FIM, "
                    + "                            TMP_RESSUP_SOBR, "
                    + "                            COD_CENT_CUST, "
                    + "                            COD_COMP_CUSTO, "
                    + "                            NUM_SEQUENCIA, "
                    + "                            PARAMETROS, "
                    + "                            COD_POSICAO, "
                    + "                            TEXTO ) "
                    + "                            VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, "
                    + "                                    ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

            //ps = getOraclePreparedStatement(sql);
            ps = con.prepareStatement(sql);
            ps.setString(1, codEmpresa);
            ps.setString(2, codItemPai);
            ps.setString(3, codGrade1);
            ps.setString(4, codGrade2);
            ps.setString(5, codGrade3);
            ps.setString(6, codGrade4);
            ps.setString(7, codGrade5);
            ps.setString(8, codItemCompon);
            ps.setString(9, codGradeComp1);
            ps.setString(10, codGradeComp2);
            ps.setString(11, codGradeComp3);
            ps.setString(12, codGradeComp4);
            ps.setString(13, codGradeComp5);
            ps.setDouble(14, qtdNecessaria);
            ps.setDouble(15, pctRefug);
            datValidadeIni.setDate(datValidadeIni.getDate()+1);
            ps.setDate(16, datValidadeIni);
            ps.setDate(17, datValidadeFim);
            ps.setInt(18, tmpRessupSobr);
            ps.setInt(19, codCentCust);
            ps.setString(20, CodCompCusto);
            ps.setInt(21, numSequencia);
            ps.setString(22, parametro);
            ps.setInt(23, codPosicao);
            ps.setString(24, texto);
            ps.execute();
            toReturn = true;
            ps.close();
        }

        return toReturn;
    }

    private void populateEstrutGradeDesc(EstrutGrade eg, ResultSet rs) throws SQLException {
        Empresa empresa = new Empresa(rs.getString("cod_empresa").trim());
        eg.setEmpresa(empresa);
        eg.setItemPai(new Item(empresa, rs.getString("cod_item_pai").trim()));
        eg.setCodGrade1(rs.getString("cod_grade_1").trim());
        eg.setCodGrade2(rs.getString("cod_grade_2").trim());
        eg.setCodGrade3(rs.getString("cod_grade_3").trim());
        eg.setCodGrade4(rs.getString("cod_grade_4").trim());
        eg.setCodGrade5(rs.getString("cod_grade_5").trim());
        eg.setDenItem(rs.getString("den_item").trim());
        eg.setItemCompon(new Item(empresa, rs.getString("cod_item_compon").trim()));
        eg.setCodGradeComp1(rs.getString("cod_grade_comp_1").trim());
        eg.setCodGradeComp2(rs.getString("cod_grade_comp_2").trim());
        eg.setCodGradeComp3(rs.getString("cod_grade_comp_3").trim());
        eg.setCodGradeComp4(rs.getString("cod_grade_comp_4").trim());
        eg.setCodGradeComp5(rs.getString("cod_grade_comp_5").trim());
        eg.setQtdNecessaria(rs.getBigDecimal("qtd_necessaria"));
        eg.setPctRefug(rs.getBigDecimal("pct_refug"));
        eg.setDatValidadeIni(rs.getDate("dat_validade_ini"));
        eg.setDatValidadeFim(rs.getDate("dat_validade_fim"));
        eg.setTmpRessupSobr(rs.getInt("tmp_ressup_sobr"));
        eg.setCodCentCusto(rs.getInt("cod_cent_cust"));
        eg.setCodCompCusto(rs.getString("cod_comp_custo"));
        eg.setNumSequencia(rs.getLong("num_sequencia"));
        eg.setParametros(rs.getString("parametros"));
        eg.setCodPosicao(rs.getInt("cod_posicao"));
        eg.setTexto(rs.getString("texto"));
    }

    private void populateEstrutGrade(EstrutGrade eg, ResultSet rs) throws SQLException {
        Empresa empresa = new Empresa(rs.getString("cod_empresa").trim());
        eg.setEmpresa(empresa);
        eg.setItemPai(new Item(empresa, rs.getString("cod_item_pai").trim()));
        eg.setCodGrade1(rs.getString("cod_grade_1").trim());
        eg.setCodGrade2(rs.getString("cod_grade_2").trim());
        eg.setCodGrade3(rs.getString("cod_grade_3").trim());
        eg.setCodGrade4(rs.getString("cod_grade_4").trim());
        eg.setCodGrade5(rs.getString("cod_grade_5").trim());
        eg.setItemCompon(new Item(empresa, rs.getString("cod_item_compon").trim()));
        eg.setCodGradeComp1(rs.getString("cod_grade_comp_1").trim());
        eg.setCodGradeComp2(rs.getString("cod_grade_comp_2").trim());
        eg.setCodGradeComp3(rs.getString("cod_grade_comp_3").trim());
        eg.setCodGradeComp4(rs.getString("cod_grade_comp_4").trim());
        eg.setCodGradeComp5(rs.getString("cod_grade_comp_5").trim());
        eg.setQtdNecessaria(rs.getBigDecimal("qtd_necessaria"));
        eg.setPctRefug(rs.getBigDecimal("pct_refug"));
        eg.setDatValidadeIni(rs.getDate("dat_validade_ini"));
        eg.setDatValidadeFim(rs.getDate("dat_validade_fim"));
        eg.setTmpRessupSobr(rs.getInt("tmp_ressup_sobr"));
        eg.setCodCentCusto(rs.getInt("cod_cent_cust"));
        eg.setCodCompCusto(rs.getString("cod_comp_custo"));
        eg.setNumSequencia(rs.getLong("num_sequencia"));
        eg.setParametros(rs.getString("parametros"));
        eg.setCodPosicao(rs.getInt("cod_posicao"));
        eg.setTexto(rs.getString("texto"));
    }

    public void limpaTabTempEstrutGrade(String codEmpresa) throws ClassNotFoundException, SQLException, IOException {
        String sql = "DELETE FROM TMP_ESTRUT_GRADE where cod_empresa = ? ";
        PreparedStatement pstmt = getOraclePreparedStatement(sql);
        pstmt.setString(1, codEmpresa);
        pstmt.execute();
        pstmt.close();
    }

    public boolean insereTabTempEstrutGrade(String codItem, String grade1, String grade2,
            String grade3, String grade4, String grade5,
            String codEmpresa) throws IOException, SQLException, ClassNotFoundException {
        boolean toReturn = false;
        String sql = " INSERT INTO TMP_ESTR_GRADE "
                + "                            SELECT   * "
                + "                            FROM     ESTRUT_GRADE ES1 "
                + "                            CONNECT BY PRIOR "
                + "                                        ES1.COD_ITEM_COMPON = ES1.COD_ITEM_PAI "
                + "                            AND         ES1.COD_EMPRESA = ? "
                + "                            START WITH  "
                + "                                        ES1.COD_ITEM_PAI = RPad (?, 15) "
                + "                            AND         ES1.COD_EMPRESA = ? "
                + "                            AND NOT   ((ES1.COD_GRADE_1 = RPad (?, 15) OR ES1.COD_GRADE_1 = '') "
                + "                            AND        (ES1.COD_GRADE_2 = RPad (?, 15) OR ES1.COD_GRADE_2 = '') "
                + "                            AND        (ES1.COD_GRADE_3 = RPad (?, 15) OR ES1.COD_GRADE_3 = '') "
                + "                            AND        (ES1.COD_GRADE_4 = RPad (?, 15) OR ES1.COD_GRADE_4 = '') "
                + "                            AND        (ES1.COD_GRADE_5 = RPad (?, 15) OR ES1.COD_GRADE_5 = '') "
                + "                                      )";

        PreparedStatement pstmt = getOraclePreparedStatement(sql);
        pstmt.setString(1, codEmpresa);
        pstmt.setString(2, codItem);
        pstmt.setString(3, codEmpresa);
        pstmt.setString(4, grade1);
        pstmt.setString(5, grade2);
        pstmt.setString(6, grade3);
        pstmt.setString(7, grade4);
        pstmt.setString(8, grade5);
        toReturn = pstmt.execute();
        pstmt.close();
        return toReturn;
    }

    public List<EstrutGrade> getEstruturaCompleta(String codItem, String grade1, String grade2,
            String grade3, String grade4, String grade5,
            String codEmpresa) throws IOException, SQLException, ClassNotFoundException {

        EstrutGrade estrutGrade = new EstrutGrade();
        List<EstrutGrade> listEstrut = new LinkedList<EstrutGrade>();

//// Alterado sql - icorrea - 11/11/2020 - #51635        
//        String sql = "  SELECT * "
//                + "FROM estrut_grade ES1 "
//                + "CONNECT BY PRIOR "
//                + "ES1.COD_ITEM_COMPON = ES1.COD_ITEM_PAI "
//                + "AND     ES1.COD_EMPRESA = ? "
//                + "AND     ( "
//                + " (ES1.dat_validade_ini IS NULL AND ES1.dat_validade_fim IS NULL) "
//                + "  OR (ES1.dat_validade_ini IS NULL AND ES1.dat_validade_fim >= SYSDATE) "
//                + "  OR (ES1.dat_validade_fim IS NULL AND ES1.dat_validade_ini <= SYSDATE) "
//                + "  OR (SYSDATE BETWEEN ES1.dat_validade_ini AND ES1.dat_validade_fim)) "
//                + "START with "
//                + "ES1.COD_ITEM_PAI = rpad(?,15) "
//                + "AND     ES1.COD_EMPRESA = ? "
//                + "AND     (ES1.COD_GRADE_1 = rpad(?,15) OR ES1.COD_GRADE_1 = ' ') "
//                + "AND     (ES1.COD_GRADE_2 = rpad(?,15) OR ES1.COD_GRADE_2 = ' ') "
//                + "AND     (ES1.COD_GRADE_3 = rpad(?,15) OR ES1.COD_GRADE_3 = ' ') "
//                + "AND     (ES1.COD_GRADE_4 = rpad(?,15) OR ES1.COD_GRADE_4 = ' ') "
//                + "AND     (ES1.COD_GRADE_5 = rpad(?,15) OR ES1.COD_GRADE_5 = ' ') "
//                + "AND     ( "
//                + "    (ES1.dat_validade_ini IS NULL AND ES1.dat_validade_fim IS NULL) "
//                + "    OR (ES1.dat_validade_ini IS NULL AND ES1.dat_validade_fim >= SYSDATE) "
//                + "    OR (ES1.dat_validade_fim IS NULL AND ES1.dat_validade_ini <= SYSDATE) "
//                + "    OR (SYSDATE BETWEEN ES1.dat_validade_ini AND ES1.dat_validade_fim) "
//                + " )";
        String sql = " SELECT LEVEL AS NIVEL, COD_EMPRESA, COD_ITEM_PAI, COD_GRADE_1, COD_GRADE_2, COD_GRADE_3, "
                + "           COD_GRADE_4, COD_GRADE_5, COD_ITEM_COMPON, COD_GRADE_COMP_1, COD_GRADE_COMP_2, "
                + "           COD_GRADE_COMP_3, COD_GRADE_COMP_4, COD_GRADE_COMP_5, QTD_NECESSARIA, PCT_REFUG, "
                + "           DAT_VALIDADE_INI, DAT_VALIDADE_FIM, TMP_RESSUP_SOBR, COD_CENT_CUST, COD_COMP_CUSTO, "
                + "           NUM_SEQUENCIA, PARAMETROS, COD_POSICAO, TEXTO "
                + "    FROM   ESTRUT_GRADE ES1 "
                + "    START WITH ES1.COD_EMPRESA = ? "
                + "    AND    ES1.COD_ITEM_PAI = RPAD(?, 15) "
                + "    AND    (ES1.COD_GRADE_1 = RPAD(?, 15) OR ES1.COD_GRADE_1 = ' ') "
                + "    AND    (ES1.COD_GRADE_2 = RPAD(?, 15) OR ES1.COD_GRADE_2 = ' ') "
                + "    AND    (ES1.COD_GRADE_3 = RPAD(?, 15) OR ES1.COD_GRADE_3 = ' ') "
                + "    AND    (ES1.COD_GRADE_4 = RPAD(?, 15) OR ES1.COD_GRADE_4 = ' ') "
                + "    AND    (ES1.COD_GRADE_5 = RPAD(?, 15) OR ES1.COD_GRADE_5 = ' ') "
                + "    AND    ( "
                + "             (ES1.DAT_VALIDADE_INI IS NULL AND ES1.DAT_VALIDADE_FIM IS NULL) "
                + "             OR (ES1.DAT_VALIDADE_INI IS NULL AND ES1.DAT_VALIDADE_FIM >= SYSDATE) "
                + "             OR (ES1.DAT_VALIDADE_FIM IS NULL AND ES1.DAT_VALIDADE_INI <= SYSDATE) "
                + "             OR (SYSDATE BETWEEN ES1.DAT_VALIDADE_INI AND ES1.DAT_VALIDADE_FIM) "
                + "           ) "
                + "    CONNECT BY PRIOR ES1.COD_ITEM_COMPON = ES1.COD_ITEM_PAI "
                + "    AND    ES1.COD_EMPRESA = ? "
                + "    AND    ( "
                + "             (ES1.DAT_VALIDADE_INI IS NULL AND ES1.DAT_VALIDADE_FIM IS NULL) "
                + "             OR (ES1.DAT_VALIDADE_INI IS NULL AND ES1.DAT_VALIDADE_FIM >= SYSDATE) "
                + "             OR (ES1.DAT_VALIDADE_FIM IS NULL AND ES1.DAT_VALIDADE_INI <= SYSDATE) "
                + "             OR (SYSDATE BETWEEN ES1.DAT_VALIDADE_INI AND ES1.DAT_VALIDADE_FIM)"
                + "           ) ";

        PreparedStatement pstmt = getOraclePreparedStatement(sql);
        pstmt.setString(1, codEmpresa);
        pstmt.setString(2, codItem);
//// Alterado sql - icorrea - 11/11/2020 - #51635
//        pstmt.setString(3, codEmpresa);
//        pstmt.setString(4, grade1);
//        pstmt.setString(5, grade2);
//        pstmt.setString(6, grade3);
//        pstmt.setString(7, grade4);
//        pstmt.setString(8, grade5);
        pstmt.setString(3, grade1);
        pstmt.setString(4, grade2);
        pstmt.setString(5, grade3);
        pstmt.setString(6, grade4);
        pstmt.setString(7, grade5);
        pstmt.setString(8, codEmpresa);

        ResultSet rs = pstmt.executeQuery();

        while (rs.next()) {
            estrutGrade = new EstrutGrade();
            populateEstrutGrade(estrutGrade, rs);
            estrutGrade.setNivelEstrutura(rs.getInt("NIVEL"));
            listEstrut.add(estrutGrade);
        }

        rs.close();
        pstmt.close();
        return listEstrut;
    }
    
    public void deletaTabTempEstrutGrade(String codItem, String grade1, String grade2,
            String grade3, String grade4, String grade5, String codEmpresa) throws SQLException, ClassNotFoundException, IOException {
        String sql = " DELETE FROM  TMP_ESTR_GRADE "
                + " WHERE   (COD_ITEM_PAI, COD_GRADE_1, COD_GRADE_2, COD_GRADE_3, "
                + "          COD_GRADE_4, COD_GRADE_5, COD_ITEM_COMPON) IN ( "
                + "                                                        SELECT    COD_ITEM_PAI, "
                + "                                                                  COD_GRADE_1, "
                + "                                                                  COD_GRADE_2, "
                + "                                                                  COD_GRADE_3, "
                + "                                                                  COD_GRADE_4, "
                + "                                                                  COD_GRADE_5, "
                + "                                                                  COD_ITEM_COMPON "
                + "                                                        FROM      ESTRUT_GRADE ES1 "
                + "                                                        CONNECT BY PRIOR "
                + "                                                                  ES1.COD_ITEM_COMPON = ES1.COD_ITEM_PAI "
                + "                                                        AND       ES1.COD_EMPRESA = ? "
                + "                                                        START WITH "
                + "                                                                  ES1.COD_ITEM_PAI = RPAD (?, 15) "
                + "                                                        AND       ES1.COD_EMPRESA = ? "
                + "                                                        AND      (ES1.COD_GRADE_1 = RPAD (?, 15) OR ES1.COD_GRADE_1 = '') "
                + "                                                        AND      (ES1.COD_GRADE_2 = RPAD (?, 15) OR ES1.COD_GRADE_2 = '') "
                + "                                                        AND      (ES1.COD_GRADE_3 = RPAD (?, 15) OR ES1.COD_GRADE_3 = '') "
                + "                                                        AND      (ES1.COD_GRADE_4 = RPAD (?, 15) OR ES1.COD_GRADE_4 = '') "
                + "                                                        AND      (ES1.COD_GRADE_5 = RPAD (?, 15) OR ES1.COD_GRADE_5 = '') "
                + "                                                       ) ";

        PreparedStatement pstmt = getOraclePreparedStatement(sql);
        pstmt.setString(1, codEmpresa);
        pstmt.setString(2, codItem);
        pstmt.setString(3, codEmpresa);
        pstmt.setString(4, grade1);
        pstmt.setString(5, grade2);
        pstmt.setString(6, grade3);
        pstmt.setString(7, grade4);
        pstmt.setString(8, grade5);
        pstmt.execute();
        pstmt.close();
    }

    public void deletaTabEstrutGrade(String codEmpresa) throws SQLException, IOException, ClassNotFoundException {
        String sql = " DELETE FROM  ESTRUT_GRADE "
                + " WHERE        (COD_ITEM_PAI, COD_GRADE_1, COD_GRADE_2, "
                + "               COD_GRADE_3, COD_GRADE_4, COD_GRADE_5, COD_ITEM_COMPON) IN ( "
                + "                                                                           SELECT  COD_ITEM_PAI, "
                + "                                                                                   COD_GRADE_1, "
                + "                                                                                   COD_GRADE_2, "
                + "                                                                                   COD_GRADE_3, "
                + "                                                                                   COD_GRADE_4, "
                + "                                                                                   COD_GRADE_5, "
                + "                                                                                   COD_ITEM_COMPON "
                + "                                                                           FROM    TMP_ESTR_GRADE "
                + "                                                                          where   cod_empresa = ? "
                + "                                                                         )";

        PreparedStatement pstmt = getOraclePreparedStatement(sql);
        pstmt.setString(1, codEmpresa);
        pstmt.execute();
        pstmt.close();
    }

    public List<EstrutGrade> getComponPrimeiroNivel(String codEmpresa, String[] item) {

        List<EstrutGrade> toReturn = new LinkedList<EstrutGrade>();
        try {
            String sql = " SELECT   EG.COD_EMPRESA, "
                    + "          EG.COD_ITEM_PAI, "
                    + "          EG.COD_GRADE_1,  "
                    + "          EG.COD_GRADE_2, "
                    + "          EG.COD_GRADE_3, "
                    + "          EG.COD_GRADE_4, "
                    + "          EG.COD_GRADE_5, "
                    + "          I.DEN_ITEM, "
                    + "          EG.COD_ITEM_COMPON, "
                    + "          EG.COD_GRADE_COMP_1, "
                    + "          EG.COD_GRADE_COMP_2, "
                    + "          EG.COD_GRADE_COMP_3, "
                    + "          EG.COD_GRADE_COMP_4, "
                    + "          EG.COD_GRADE_COMP_5, "
                    + "          EG.QTD_NECESSARIA, "
                    + "          EG.PCT_REFUG, "
                    + "          EG.DAT_VALIDADE_INI, "
                    + "          EG.DAT_VALIDADE_FIM, "
                    + "          EG.TMP_RESSUP_SOBR, "
                    + "          EG.COD_CENT_CUST, "
                    + "          EG.COD_COMP_CUSTO, "
                    + "          EG.NUM_SEQUENCIA, "
                    + "          EG.PARAMETROS, "
                    + "          EG.COD_POSICAO, "
                    + "          EG.TEXTO "
                    + " FROM     ESTRUT_GRADE  EG, "
                    + "          ITEM I"
                    + " WHERE    EG.COD_EMPRESA = I.COD_EMPRESA"
                    + " AND      EG.COD_ITEM_PAI = I.COD_ITEM"
                    + "    AND EG.COD_ITEM_PAI = rpad(?,15) "
                    + "    AND     EG.COD_EMPRESA = ? "
                    + "    AND     (EG.COD_GRADE_1 = rpad(?,15) OR EG.COD_GRADE_1 = ' ') "
                    + "    AND     (EG.COD_GRADE_2 = rpad(?,15) OR EG.COD_GRADE_2 = ' ')"
                    + "    AND     (EG.COD_GRADE_3 = rpad(?,15) OR EG.COD_GRADE_3 = ' ') "
                    + "    AND     (EG.COD_GRADE_4 = rpad(?,15) OR EG.COD_GRADE_4 = ' ') "
                    + "    AND     (EG.COD_GRADE_5 = rpad(?,15) OR EG.COD_GRADE_5 = ' ') "
                    + "    AND     ( "
                    + "    (EG.dat_validade_ini IS NULL AND EG.dat_validade_fim IS NULL) "
                    + "    OR (EG.dat_validade_ini IS NULL AND EG.dat_validade_fim >= SYSDATE) "
                    + "    OR (EG.dat_validade_fim IS NULL AND EG.dat_validade_ini <= SYSDATE) "
                    + "    OR (SYSDATE BETWEEN EG.dat_validade_ini AND EG.dat_validade_fim) )"
                    + "   order by EG.COD_ITEM_COMPON";

            PreparedStatement ps = getOraclePreparedStatement(sql);
            ps.setString(1, item[0]);
            ps.setString(2, codEmpresa);
            ps.setString(3, item[1]);
            ps.setString(4, item[2]);
            ps.setString(5, item[3]);
            ps.setString(6, item[4]);
            ps.setString(7, item[5]);

            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                EstrutGrade eg = new EstrutGrade();
                populateEstrutGradeDesc(eg, rs);
                toReturn.add(eg);
            }
            ps.close();
            rs.close();
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return toReturn;
    }
    
    public int getCodPosicao(String codEmpresa, String codItem) {
        int toReturn = 0;
        
        try{

            String sql = " SELECT Max(cod_posicao) AS cod_posicao "
                       + "  FROM  estrut_grade "
                       + "  WHERE cod_empresa = ? "
                       + "  AND   cod_item_pai = RPad(?,15) ";

            PreparedStatement pstmt = getOraclePreparedStatement(sql);
            pstmt.setString(1, codEmpresa);
            pstmt.setString(2, codItem);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()){
                toReturn = rs.getInt("cod_posicao");
            }

            pstmt.close();
        
        } catch (Exception ex){
            ex.printStackTrace();
        }
        
        return toReturn;

    }
    
    //// #50230 - icorrea - 24/01/2020
    public boolean inserirEstrutGrade(Connection con, EstrutGrade estrutGrade) throws SQLException, Throwable {
        // SEQ_PROTOTIPO = 0
        String insert = " INSERT INTO ESTRUT_GRADE "
                + "              (COD_EMPRESA, COD_ITEM_PAI, COD_GRADE_1, COD_GRADE_2, COD_GRADE_3, COD_GRADE_4, "
                + "               COD_GRADE_5, COD_ITEM_COMPON, COD_GRADE_COMP_1, COD_GRADE_COMP_2, COD_GRADE_COMP_3, "
                + "               COD_GRADE_COMP_4, COD_GRADE_COMP_5, QTD_NECESSARIA, PCT_REFUG, DAT_VALIDADE_INI, "
                + "               DAT_VALIDADE_FIM, TMP_RESSUP_SOBR, COD_CENT_CUST, COD_COMP_CUSTO, NUM_SEQUENCIA, "
                + "               PARAMETROS, COD_POSICAO, TEXTO, SEQ_PROTOTIPO) "
                + "       VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?) ";
        PreparedStatement pstmt = con.prepareStatement(insert);
        int contParam = 1;
        pstmt.setString(contParam++, estrutGrade.getEmpresa().getCodEmpresa());
        pstmt.setString(contParam++, estrutGrade.getItemPai().getCodItem());
        pstmt.setString(contParam++, estrutGrade.getCodGrade1());
        pstmt.setString(contParam++, estrutGrade.getCodGrade2());
        pstmt.setString(contParam++, estrutGrade.getCodGrade3());
        pstmt.setString(contParam++, estrutGrade.getCodGrade4());
        pstmt.setString(contParam++, estrutGrade.getCodGrade5());
        pstmt.setString(contParam++, estrutGrade.getItemCompon().getCodItem());
        pstmt.setString(contParam++, estrutGrade.getCodGradeComp1());
        pstmt.setString(contParam++, estrutGrade.getCodGradeComp2());
        pstmt.setString(contParam++, estrutGrade.getCodGradeComp3());
        pstmt.setString(contParam++, estrutGrade.getCodGradeComp4());
        pstmt.setString(contParam++, estrutGrade.getCodGradeComp5());
        pstmt.setBigDecimal(contParam++, estrutGrade.getQtdNecessaria());
        pstmt.setBigDecimal(contParam++, estrutGrade.getPctRefug());
        pstmt.setDate(contParam++, estrutGrade.getDatValidadeIni());
        pstmt.setDate(contParam++, estrutGrade.getDatValidadeFim());
        pstmt.setInt(contParam++, estrutGrade.getTmpRessupSobr());
        pstmt.setInt(contParam++, estrutGrade.getCodCentCusto());
        pstmt.setString(contParam++, estrutGrade.getCodCompCusto());
        pstmt.setLong(contParam++, estrutGrade.getNumSequencia());
        pstmt.setString(contParam++, estrutGrade.getParametros());
        pstmt.setInt(contParam++, estrutGrade.getCodPosicao());
        pstmt.setString(contParam++, estrutGrade.getTexto());
        pstmt.setLong(contParam++, estrutGrade.getSeqPrototipo());
        boolean toReturn = (pstmt.executeUpdate() == 1);
        pstmt.close();
        return toReturn;
    }
    
}
