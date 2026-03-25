/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package br.com.alberflex.model.dao;

import br.com.alberflex.dba.DataBase;
import java.io.IOException;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.SQLException;

/**
 *
 * @author tsutilo
 */
public class AlbEstrutGradeLogDAO extends DataBase {

    private static final long serialVersionUID = 1L;

    /**
     * Construtor padrão
     *
     * @author tsutilo
     * @version 1.0
     */

   public AlbEstrutGradeLogDAO(){

   }

   public void insereLogEstrutGrade(String codItem, String codNovo, String codItemPai, 
                                    String codGrade1,String codGrade2, String codGrade3,
                                    String codGrade4, String codGrade5, Date datIniAntiga,
                                    Date datIniNovo, Date datFimAntigo, Date datFimNovo,
                                    String usuario, String codEmpresa, Connection con)
            throws ClassNotFoundException, IOException, SQLException{
        String sql = "";
        PreparedStatement ps;
               if(datIniNovo == null){
                sql = " INSERT INTO ALB_ESTRUT_GRADE_LOG "
                    + "             (COD_EMPRESA, COD_ITEM_PAI, "
                    + "              COD_GRADE_1, COD_GRADE_2, "
                    + "              COD_GRADE_3, COD_GRADE_4,"
                    + "              COD_GRADE_5, "
                    + "              COD_ITEM_COMPON_ANTIGO, "
                    + "              COD_ITEM_COMPON_NOVO, "
                    + "              DAT_VALIDADE_INI_ANTIGO, "
                    + "              DAT_VALIDADE_INI_NOVO, "
                    + "              DAT_VALIDADE_FIM_ANTIGO, "
                    + "              DAT_VALIDADE_FIM_NOVO, "
                    + "              USUARIO, "
                    + "              DAT_ATUALIZACAO) "
                    + "      VALUES  (?, ?, ?, ?, ?, ?, ?, "
                    + "               ?, ?, ?, SYSDATE, ?, ?, ?, "
                    + "               SYSDATE)" ;
                //ps = getOraclePreparedStatement(sql);
                ps = con.prepareStatement(sql);
                ps.setString(1, codEmpresa);
                ps.setString(2, codItemPai);
                ps.setString(3, codGrade1);
                ps.setString(4, codGrade2);
                ps.setString(5, codGrade3);
                ps.setString(6, codGrade4);
                ps.setString(7, codGrade5);
                ps.setString(8, codItem);
                ps.setString(9, codNovo);
                ps.setDate(10, datIniAntiga);
                ps.setDate(11, datFimAntigo);
                ps.setDate(12, datFimNovo);
                ps.setString(13, usuario);
                ps.execute();
                ps.close();
               } else {
                sql = " INSERT INTO ALB_ESTRUT_GRADE_LOG "
                    + "             (COD_EMPRESA, COD_ITEM_PAI, "
                    + "              COD_GRADE_1, COD_GRADE_2, "
                    + "              COD_GRADE_3, COD_GRADE_4,"
                    + "              COD_GRADE_5, "
                    + "              COD_ITEM_COMPON_ANTIGO, "
                    + "              COD_ITEM_COMPON_NOVO, "
                    + "              DAT_VALIDADE_INI_ANTIGO, "
                    + "              DAT_VALIDADE_INI_NOVO, "
                    + "              DAT_VALIDADE_FIM_ANTIGO, "
                    + "              DAT_VALIDADE_FIM_NOVO, "
                    + "              USUARIO, "
                    + "              DAT_ATUALIZACAO) "
                    + "      VALUES  (?, ?, ?, ?, ?, ?, ?, "
                    + "               ?, ?, ?, ?, ?, ?, ?, "
                    + "               SYSDATE)" ;
                //ps = getOraclePreparedStatement(sql);
                ps = con.prepareStatement(sql);
                ps.setString(1, codEmpresa);
                ps.setString(2, codItemPai);
                ps.setString(3, codGrade1);
                ps.setString(4, codGrade2);
                ps.setString(5, codGrade3);
                ps.setString(6, codGrade4);
                ps.setString(7, codGrade5);
                ps.setString(8, codItem);
                ps.setString(9, codNovo);
                ps.setDate(10, (java.sql.Date) datIniAntiga);
                ps.setDate(11, (java.sql.Date) datIniNovo);
                ps.setDate(12, (java.sql.Date) datFimAntigo);
                ps.setDate(13, (java.sql.Date) datFimNovo);
                ps.setString(14, usuario);
                ps.execute();
                ps.close();
               }

   }
}