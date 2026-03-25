/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package br.com.alberflex.model.dao;

import br.com.alberflex.dba.DataBase;
import br.com.alberflex.model.dto.AlbNecessidade;
import java.io.IOException;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.LinkedList;
import java.util.List;

/**
 *
 * @author tsutilo
 */
public class AlbNecessidadeDAO extends DataBase {

    private static final long serialVersionUID = 1L;

    public AlbNecessidadeDAO() {
    }

    public List<AlbNecessidade> getNecessidade(String numDocum, String codItem,
            String iesSitua, int tipo, String codEmpresa) throws ClassNotFoundException, IOException, SQLException {

        List<AlbNecessidade> toReturn = new LinkedList<AlbNecessidade>();
        String sql = "";
        sql = " SELECT  * "
            + " FROM    ALB_NECESSIDADES "
            + " WHERE   COD_EMPRESA = ? ";
        PreparedStatement ps;
        ResultSet rs;
        AlbNecessidade dto;
        switch (tipo) {
            case 0:
                sql += " AND    TRIM (NUM_DOCUM) = ? ";
                ps = getOraclePreparedStatement(sql);
                ps.setString(1, codEmpresa);
                ps.setString(2, numDocum);
                rs = ps.executeQuery();
                while (rs.next()) {
                    dto = new AlbNecessidade();
                    populateNecessidade(dto, rs);
                    toReturn.add(dto);
                }
                ps.close();
                rs.close();
             break;
            case 1:
                sql += " AND    TRIM (COD_ITEM_PAI) = ? ";
                ps = getOraclePreparedStatement(sql);
                ps.setString(1, codEmpresa);
                ps.setString(2, codItem);
                rs = ps.executeQuery();
                while (rs.next()) {
                    dto = new AlbNecessidade();
                    populateNecessidade(dto, rs);
                    toReturn.add(dto);
                }
                ps.close();
                rs.close();
             break;
            case 2:
                sql += " AND    IES_SITUA = ? ";
                ps = getOraclePreparedStatement(sql);
                ps.setString(1, codEmpresa);
                ps.setString(2, iesSitua);
                rs = ps.executeQuery();
                while (rs.next()) {
                    dto = new AlbNecessidade();
                    populateNecessidade(dto, rs);
                    toReturn.add(dto);
                }
                ps.close();
                rs.close();
             break;
        }

        return toReturn;
    }


    public List<AlbNecessidade> getNecessidades(String numDocum, String codItem,
            String iesSitua, String codEmpresa) throws ClassNotFoundException, IOException, SQLException {
        int docum = 0;
        int pai = 0;
        int sit = 0;
        List<AlbNecessidade> toReturn = new LinkedList<AlbNecessidade>();
        String sql = "";
        sql = " SELECT  * "
            + " FROM    ALB_NECESSIDADES "
            + " WHERE   COD_EMPRESA = ? ";
        PreparedStatement ps;
        ResultSet rs;
        AlbNecessidade dto;

        if(!("".equals(numDocum.trim()))){
            sql += " AND    TRIM (NUM_DOCUM) = ? ";
            docum = 2;
        }

        if(!("".equals(codItem.trim()))){
            sql += " AND    TRIM (COD_ITEM_PAI) = ? ";                        
        }

        if(!("".equals(iesSitua.trim()))){
            sql += " AND    IES_SITUA = ? ";
            sit = pai + docum + 2;
        }

        ps = getOraclePreparedStatement(sql);
        ps.setString(1, codEmpresa);
        if(!("".equals(numDocum.trim()))){ ps.setString(docum, numDocum);pai = docum + 1;}
        if(!("".equals(codItem.trim()))) { ps.setString(pai, codItem);}
        if(!("".equals(iesSitua.trim()))){ ps.setString(sit, iesSitua);}

        rs = ps.executeQuery();
          while (rs.next()) {
            dto = new AlbNecessidade();
            populateNecessidade(dto, rs);
            toReturn.add(dto);
          }
        ps.close();
        rs.close();

        return toReturn;
    }

    public boolean removeAlbNecessidade(String numDocum, String codEmpresa) throws ClassNotFoundException, IOException, SQLException{
        boolean toReturn = false;
        PreparedStatement ps = getOraclePreparedStatement(" DELETE ALB_NECESSIDADES "
                                                        + " WHERE  COD_EMPRESA = ?"
                                                        + " AND    TRIM (IES_SITUA) = 'A'"
                                                        + " AND    TRIM (NUM_DOCUM) = ? ");

        ps.setString(1, codEmpresa);
        ps.setString(2, numDocum);
        toReturn = ps.execute();
        ps.close();
        return toReturn;
    }


    private void populateNecessidade(AlbNecessidade dto, ResultSet rs) throws SQLException {
        dto.setNum_docum(rs.getString("NUM_DOCUM"));
        dto.setCod_item(rs.getString("COD_ITEM"));
        dto.setCod_item_pai(rs.getString("COD_ITEM_PAI"));
        dto.setCod_grade_1(rs.getString("COD_GRADE_1"));
        dto.setCod_grade_2(rs.getString("COD_GRADE_2"));
        dto.setCod_grade_3(rs.getString("COD_GRADE_3"));
        dto.setCod_grade_4(rs.getString("COD_GRADE_4"));
        dto.setCod_grade_5(rs.getString("COD_GRADE_5"));
        dto.setDat_entrega(rs.getDate("DAT_ENTREGA"));
        dto.setQtd_planej(rs.getDouble("QTD_PLANEJ"));
        dto.setIes_situa(rs.getString("IES_SITUA"));
    }

}



