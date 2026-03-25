/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package br.com.alberflex.model.dao;

import API.sysVariaveis;
import br.com.alberflex.dba.DataBase;
import br.com.alberflex.model.dto.AlbTabelaPrecoAprov;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.LinkedList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;
import util.Data;

/**
 *
 * @author ddalalibera
 */
public class AlbTabelaPrecoAprovDAO extends DataBase {

    private Data data = new Data();

    public List<AlbTabelaPrecoAprov> tabelaPreco() {
        List<AlbTabelaPrecoAprov> tabelaAprov = new LinkedList<AlbTabelaPrecoAprov>();
        /*String sql = "SELECT A.*,I.DEN_ITEM_REDUZ, alb_desc_item(i.COD_ITEM, cod_grade_1, cod_grade_2, cod_grade_3, cod_grade_4, cod_grade_5, ?) as den_item "
         + " FROM ALB_TABELA_PRECO_APROV A, ITEM I "
         + " WHERE DATA_APROV IS NULL "
         + " AND A.COD_ITEM = I.COD_ITEM "
         + " AND I.COD_EMPRESA = ? "
         + " ORDER BY i.COD_ITEM, cod_grade_1, cod_grade_2, cod_grade_3, cod_grade_4, cod_grade_5 ";*/
        String sql = "SELECT A.COD_ITEM, A.COD_GRADE_1, A.COD_GRADE_2, A.COD_GRADE_3, A.COD_GRADE_4, A.COD_GRADE_5, A.MOEDA, A.MOEDA_NOVO, A.VALOR,A.VALOR_NOVO, Round(A.VALOR_NOVO * (1+(i.pct_ipi/100)),2) AS VALOR_NOVO_IPI, A.TABELA, "
                + " A.DATA, A.COD_USUARIO, A.DATA_APROV, A.USUARIO_APROV, I.DEN_ITEM_REDUZ,  "
                + " alb_desc_item(i.COD_ITEM, cod_grade_1, cod_grade_2, cod_grade_3, cod_grade_4, cod_grade_5, ?) as den_item   "
                + " FROM ALB_TABELA_PRECO_APROV A, ITEM I "
                + " WHERE DATA_APROV IS NULL  "
                + " AND A.COD_ITEM = I.COD_ITEM "
                + " AND I.COD_EMPRESA = ?  "
                + " ORDER BY i.COD_ITEM, cod_grade_1, cod_grade_2, cod_grade_3, cod_grade_4, cod_grade_5";
        try {
            PreparedStatement pstmt = getOraclePreparedStatement(sql);
            pstmt.setString(1, sysVariaveis.getCodEmpresa());
            pstmt.setString(2, sysVariaveis.getCodEmpresa());

            ResultSet rs = pstmt.executeQuery();

            while (rs.next()) {
                AlbTabelaPrecoAprov set = new AlbTabelaPrecoAprov();
                set.setItem(rs.getString("cod_item").trim());
                if (rs.getString("cod_item").trim().substring(0, 2).equals("PE")) {
                    String[] grades = new String[0];
                    if (rs.getString("DEN_ITEM_REDUZ").contains(".")) {
                        grades = rs.getString("DEN_ITEM_REDUZ").split("\\.");
                    }

                    if (grades.length > 0) {
                        if (grades[0].contains("(")) {
                            set.addEspeciais("1");
                        }
                    }
                    if (grades.length > 1) {
                        if (grades[1].contains("(")) {
                            set.addEspeciais("2");
                        }
                    }
                    if (grades.length > 2) {
                        if (grades[2].contains("(")) {
                            set.addEspeciais("3");
                        }
                    }
                    if (grades.length > 3) {
                        if (grades[3].contains("(")) {
                            set.addEspeciais("4");
                        }
                    }
                    if (grades.length > 4) {
                        if (grades[4].contains("(")) {
                            set.addEspeciais("5");
                        }
                    }
                    set.setGradeEsp1(grades.length > 0 ? grades[0].replace("(", "").replace(")", "") : " ");
                    set.setGradeEsp2(grades.length > 1 ? grades[1].replace("(", "").replace(")", "") : " ");
                    set.setGradeEsp3(grades.length > 2 ? grades[2].replace("(", "").replace(")", "") : " ");
                    set.setGradeEsp4(grades.length > 3 ? grades[3].replace("(", "").replace(")", "") : " ");
                    set.setGradeEsp5(grades.length > 4 ? grades[4].replace("(", "").replace(")", "") : " ");
                    set.setDescricao(itemEsp(sysVariaveis.getCodEmpresa(), rs.getString("cod_item").trim()));

                    set.setGrade1(" ");
                    set.setGrade2(" ");
                    set.setGrade3(" ");
                    set.setGrade4(" ");
                    set.setGrade5(" ");
                } else {
                    set.setGrade1(rs.getString("cod_grade_1") == (null) ? " " : rs.getString("cod_grade_1").trim());
                    set.setGrade2(rs.getString("cod_grade_2") == (null) ? " " : rs.getString("cod_grade_2").trim());
                    set.setGrade3(rs.getString("cod_grade_3") == (null) ? " " : rs.getString("cod_grade_3").trim());
                    set.setGrade4(rs.getString("cod_grade_4") == (null) ? " " : rs.getString("cod_grade_4").trim());
                    set.setGrade5(rs.getString("cod_grade_5") == (null) ? " " : rs.getString("cod_grade_5").trim());
                    set.setDescricao(rs.getString("den_item"));
                }
                set.setValAnt(rs.getBigDecimal("valor"));
                set.setValNovo(rs.getBigDecimal("valor_novo"));
                set.setValNovoIpi(rs.getBigDecimal("valor_novo_ipi"));
                set.setData(rs.getDate("data"));
                set.setTabela(rs.getInt("tabela"));
                set.setUsuario(rs.getString("cod_usuario").trim());
                set.setMoeda(rs.getInt("moeda"));
                set.setMoedaNovo(rs.getInt("moeda_novo"));
                //set.setSisGerador(rs.getString("sis_gerador").equals("E") ? "Engenharia" : "Manual");
                set.setSisGerador("Manual");
                tabelaAprov.add(set);
            }

            rs.close();
            pstmt.close();
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(AlbTabelaPrecoAprovDAO.class.getName()).log(Level.SEVERE, null, ex);
        } catch (FileNotFoundException ex) {
            Logger.getLogger(AlbTabelaPrecoAprovDAO.class.getName()).log(Level.SEVERE, null, ex);
        } catch (IOException ex) {
            Logger.getLogger(AlbTabelaPrecoAprovDAO.class.getName()).log(Level.SEVERE, null, ex);
        } catch (SQLException ex) {
            Logger.getLogger(AlbTabelaPrecoAprovDAO.class.getName()).log(Level.SEVERE, null, ex);
        }

        return tabelaAprov;
    }

    public List<AlbTabelaPrecoAprov> tabelaSimilares(String codItem, int Tabela, List<String> gradesPadrao, String especiais) {
        List<AlbTabelaPrecoAprov> tabelaAprov = new LinkedList<AlbTabelaPrecoAprov>();
        String sql = "SELECT cod_item, cod_grade_1, cod_grade_2, cod_grade_3, cod_grade_4, cod_grade_5, tabela, valor,cod_moeda,"
                + " alb_desc_item(COD_ITEM, cod_grade_1, cod_grade_2, cod_grade_3, cod_grade_4, cod_grade_5, ?) as den_item    "
                + " FROM alb_tabela_preco  "
                + " WHERE cod_item = rpad(?,15)  "
                + " AND tabela = ? ";
        for (int i = 0; i < gradesPadrao.size(); i++) {
            if (!especiais.contains("" + (i + 1))) {
                sql += " AND COD_GRADE_" + (i + 1) + " = rpad(?,15) ";
            }
        }

        try {
            PreparedStatement pstmt = getOraclePreparedStatement(sql);
            int p = 1;
            pstmt.setString(p++, sysVariaveis.getCodEmpresa());
            pstmt.setString(p++, codItem);
            pstmt.setInt(p++, Tabela);
            for (int i = 0; i < gradesPadrao.size(); i++) {
                if (!especiais.contains("" + (i + 1))) {
                    pstmt.setString(p++, gradesPadrao.get(i));
                }
            }

            ResultSet rs = pstmt.executeQuery();

            while (rs.next()) {
                AlbTabelaPrecoAprov set = new AlbTabelaPrecoAprov();
                set.setItem(rs.getString("cod_item").trim());
                set.setGrade1(rs.getString("cod_grade_1") == (null) ? " " : rs.getString("cod_grade_1").trim());
                set.setGrade2(rs.getString("cod_grade_2") == (null) ? " " : rs.getString("cod_grade_2").trim());
                set.setGrade3(rs.getString("cod_grade_3") == (null) ? " " : rs.getString("cod_grade_3").trim());
                set.setGrade4(rs.getString("cod_grade_4") == (null) ? " " : rs.getString("cod_grade_4").trim());
                set.setGrade5(rs.getString("cod_grade_5") == (null) ? " " : rs.getString("cod_grade_5").trim());
                set.setDescricao(rs.getString("den_item"));
                set.setValNovo(rs.getBigDecimal("valor"));
                set.setTabela(rs.getInt("tabela"));
                set.setMoedaNovo(rs.getInt("cod_moeda"));
                set.setSisGerador("Manual");
                tabelaAprov.add(set);
            }

            rs.close();
            pstmt.close();
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(AlbTabelaPrecoAprovDAO.class.getName()).log(Level.SEVERE, null, ex);
        } catch (FileNotFoundException ex) {
            Logger.getLogger(AlbTabelaPrecoAprovDAO.class.getName()).log(Level.SEVERE, null, ex);
        } catch (IOException ex) {
            Logger.getLogger(AlbTabelaPrecoAprovDAO.class.getName()).log(Level.SEVERE, null, ex);
        } catch (SQLException ex) {
            Logger.getLogger(AlbTabelaPrecoAprovDAO.class.getName()).log(Level.SEVERE, null, ex);
        }

        return tabelaAprov;
    }

    public List<Integer> numGrades(String codItem) {
        List<Integer> toReturn = new LinkedList<Integer>();
        String sql = " SELECT num_grade_1,num_grade_2,num_grade_3,num_grade_4,num_grade_5 "
                + " FROM ITEM_CTR_GRADE "
                + " WHERE COD_EMPRESA = ? "
                + " AND COD_ITEM = rpad(?,15) ";
        try {
            PreparedStatement pstmt = getOraclePreparedStatement(sql);
            pstmt.setString(1, sysVariaveis.getCodEmpresa());
            pstmt.setString(2, codItem);


            ResultSet rs = pstmt.executeQuery();

            while (rs.next()) {
                for (int i = 1; i <= 5; i++) {
                    if (rs.getString(i) != null) {
                        toReturn.add(rs.getInt(i));
                    }
                }
            }

            rs.close();
            pstmt.close();
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(AlbTabelaPrecoAprovDAO.class.getName()).log(Level.SEVERE, null, ex);
        } catch (FileNotFoundException ex) {
            Logger.getLogger(AlbTabelaPrecoAprovDAO.class.getName()).log(Level.SEVERE, null, ex);
        } catch (IOException ex) {
            Logger.getLogger(AlbTabelaPrecoAprovDAO.class.getName()).log(Level.SEVERE, null, ex);
        } catch (SQLException ex) {
            Logger.getLogger(AlbTabelaPrecoAprovDAO.class.getName()).log(Level.SEVERE, null, ex);
        }

        return toReturn;
    }

    public List<String> grades(List<Integer> numGrades, List<String> grades, String especiais) {
        List<String> toReturn = new LinkedList<String>();
        for (int i = 0; i < numGrades.size(); i++) {
            String sql = " SELECT * FROM alb_grade_" + numGrades.get(i) + " WHERE cod_empresa = ? AND tip_grade = rpad(?,5) ";
            try {
                PreparedStatement pstmt = getOraclePreparedStatement(sql);
                pstmt.setString(1, sysVariaveis.getCodEmpresa());
                pstmt.setString(2, grades.get(i));

                ResultSet rs = pstmt.executeQuery();
                if (!especiais.contains("" + (i + 1))) {
                    while (rs.next()) {
                        
                        // Adicionado verificação de grades com campos nulos (apenas exibe o erro e continua o processo) - icorrea 02/03/2018
                        if (rs.getString("des_tip_grade") == null && rs.getString("des_cor") == null && rs.getString("tip_grd_duplicador") == null
                                && rs.getString("cor_grd_duplicador") == null && rs.getString("cod_preco_base") == null 
                                && rs.getString("par_grade") == null && rs.getString("grade") == null){
                            JOptionPane.showMessageDialog(null, "Necessário excluir registro nulo da grade " + grades.get(i) + 
                                    " na tabela LOGIX.ALB_GRADE_" + numGrades.get(i), "Erro!", JOptionPane.ERROR_MESSAGE);
                        }
                        
                        if (rs.getString("COD_PRECO_BASE").trim().equals("X")) {
                            toReturn.add(rs.getString("tip_grade"));
                        } else {
                            String sql1 = " SELECT tip_grade "
                                    + " FROM alb_grade_" + rs.getString("grade") + " "
                                    + " WHERE cod_empresa = ? "
                                    + " AND par_grade = rpad(?,30) "
                                    + " AND COR_GRD_DUPLICADOR = rpad(?,2) ";
                            PreparedStatement pstmt1 = getOraclePreparedStatement(sql1);
                            pstmt1.setString(1, sysVariaveis.getCodEmpresa());
                            pstmt1.setString(2, rs.getString("par_grade").trim());
                            pstmt1.setString(3, rs.getString("COD_PRECO_BASE").trim());

                            ResultSet rs1 = pstmt1.executeQuery();

                            while (rs1.next()) {
                                toReturn.add(rs1.getString("tip_grade"));
                            }

                            rs1.close();
                            pstmt1.close();
                        }
                    }
                } else {
                    toReturn.add(grades.get(i));
                }

                rs.close();
                pstmt.close();
            } catch (ClassNotFoundException ex) {
                Logger.getLogger(AlbTabelaPrecoAprovDAO.class.getName()).log(Level.SEVERE, null, ex);
            } catch (FileNotFoundException ex) {
                Logger.getLogger(AlbTabelaPrecoAprovDAO.class.getName()).log(Level.SEVERE, null, ex);
            } catch (IOException ex) {
                Logger.getLogger(AlbTabelaPrecoAprovDAO.class.getName()).log(Level.SEVERE, null, ex);
            } catch (SQLException ex) {
                Logger.getLogger(AlbTabelaPrecoAprovDAO.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
        return toReturn;
    }
    /*
     public void updateTabelaPrecoAprov(String codigo, String grade1, String grade2, String grade3, String grade4, String grade5) {

     String sql = " UPDATE  ALB_TABELA_PRECO_APROV "
     + " SET        data_aprov = SYSDATE , usuario_aprov = ? "
     + " WHERE      TRIM(COD_ITEM) = ? "
     + " AND        COD_GRADE_1 = ? "
     + " AND        COD_GRADE_2 = ? "
     + " AND        COD_GRADE_3 = ? "
     + " AND        COD_GRADE_4 = ? "
     + " AND        COD_GRADE_5 = ? "
     + " AND        DATA_APROV IS NULL";


     try {

     PreparedStatement stmt = getOraclePreparedStatement(sql);

     stmt.setString(1, sysVariaveis.getUser());
     stmt.setString(2, codigo);
     stmt.setString(3, grade1.trim().equals("") ? " " : grade1.trim());
     stmt.setString(4, grade2.trim().equals("") ? " " : grade2.trim());
     stmt.setString(5, grade3.trim().equals("") ? " " : grade3.trim());
     stmt.setString(6, grade4.trim().equals("") ? " " : grade4.trim());
     stmt.setString(7, grade5.trim().equals("") ? " " : grade5.trim());
     stmt.execute();

     } catch (SQLException ex) {
     Logger.getLogger(AlbTabelaPrecoAprovDAO.class.getName()).log(Level.SEVERE, null, ex);
     } catch (ClassNotFoundException ex) {
     Logger.getLogger(AlbTabelaPrecoAprovDAO.class.getName()).log(Level.SEVERE, null, ex);
     } catch (FileNotFoundException ex) {
     Logger.getLogger(AlbTabelaPrecoAprovDAO.class.getName()).log(Level.SEVERE, null, ex);
     } catch (IOException ex) {
     Logger.getLogger(AlbTabelaPrecoAprovDAO.class.getName()).log(Level.SEVERE, null, ex);
     }
     }

     public void updateTabelaPreco(String codigo, String grade1, String grade2, String grade3, String grade4, String grade5, int tabela, String usuario, Double valor, String descricao, int codMoeda) {

     String sql = " SELECT COD_ITEM FROM ALB_TABELA_PRECO "
     + " WHERE      COD_ITEM = ? "
     + " AND        Decode(grade_1,NULL,' ',grade_1) = ? "
     + " AND        Decode(grade_2,NULL,' ',grade_2) = ? "
     + " AND        Decode(grade_3,NULL,' ',grade_3) = ? "
     + " AND        Decode(grade_4,NULL,' ',grade_4) = ? "
     + " AND        Decode(grade_5,NULL,' ',grade_5) = ? "
     + " AND        TABELA = ? ";

     try {
     PreparedStatement stmt = getOraclePreparedStatement(sql);
     stmt.setString(1, StrMethods.rpad(codigo, " ", 50));
     stmt.setString(2, grade1.trim().equals("") ? " " : StrMethods.rpad(grade1, " ", 100));
     stmt.setString(3, grade2.trim().equals("") ? " " : StrMethods.rpad(grade2, " ", 100));
     stmt.setString(4, grade3.trim().equals("") ? " " : StrMethods.rpad(grade3, " ", 100));
     stmt.setString(5, grade4.trim().equals("") ? " " : StrMethods.rpad(grade4, " ", 100));
     stmt.setString(6, grade5.trim().equals("") ? " " : StrMethods.rpad(grade5, " ", 100));
     stmt.setInt(7, tabela);
     ResultSet rs = stmt.executeQuery();

     if (rs.next()) {
     String sql1 = " UPDATE  ALB_TABELA_PRECO "
     + " SET        data = SYSDATE , cod_usuario = ?, valor = ? "
     + " WHERE      COD_ITEM = ? "
     + " AND        Decode(grade_1,NULL,' ',grade_1) = ? "
     + " AND        Decode(grade_2,NULL,' ',grade_2) = ? "
     + " AND        Decode(grade_3,NULL,' ',grade_3) = ? "
     + " AND        Decode(grade_4,NULL,' ',grade_4) = ? "
     + " AND        Decode(grade_5,NULL,' ',grade_5) = ? "
     + " AND        TABELA = ?";

     PreparedStatement stm = getOraclePreparedStatement(sql1);

     stm.setString(1, usuario);
     stm.setDouble(2, valor);
     stm.setString(3, StrMethods.rpad(codigo, " ", 50));
     stm.setString(4, grade1.trim().equals("") ? " " : StrMethods.rpad(grade1, " ", 100));
     stm.setString(5, grade2.trim().equals("") ? " " : StrMethods.rpad(grade2, " ", 100));
     stm.setString(6, grade3.trim().equals("") ? " " : StrMethods.rpad(grade3, " ", 100));
     stm.setString(7, grade4.trim().equals("") ? " " : StrMethods.rpad(grade4, " ", 100));
     stm.setString(8, grade5.trim().equals("") ? " " : StrMethods.rpad(grade5, " ", 100));
     stm.setInt(9, tabela);
     stm.execute();
     } else {
     String sql1 = " INSERT INTO ALB_TABELA_PRECO(cod_item, "
     + " valor, "
     + " tabela, "
     + " data, "
     + " cod_usuario, "
     + " cod_moeda, "
     + " data_aprov, "
     + " usuario_aprov, "
     + " cod_grade_1, "
     + " cod_grade_2, "
     + " cod_grade_3, "
     + " cod_grade_4, "
     + " cod_grade_5) "
     + " VALUES(?,?,?,sysdate,?,?,null,null,?,?,?,?,?) ";

     PreparedStatement stm = getOraclePreparedStatement(sql1);

     stm.setString(1, codigo.trim());
     stm.setDouble(2, valor);
     stm.setInt(3, tabela);
     stm.setString(4, usuario.trim());
     stm.setInt(5, codMoeda);
     stm.setString(6, grade1.trim().equals("") ? " " : StrMethods.rpad(grade1, " ", 100));
     stm.setString(7, grade2.trim().equals("") ? " " : StrMethods.rpad(grade2, " ", 100));
     stm.setString(8, grade3.trim().equals("") ? " " : StrMethods.rpad(grade3, " ", 100));
     stm.setString(9, grade4.trim().equals("") ? " " : StrMethods.rpad(grade4, " ", 100));
     stm.setString(10, grade5.trim().equals("") ? " " : StrMethods.rpad(grade5, " ", 100));
     stm.execute();

     }
     } catch (SQLException ex) {
     Logger.getLogger(AlbTabelaPrecoAprovDAO.class.getName()).log(Level.SEVERE, null, ex);
     } catch (ClassNotFoundException ex) {
     Logger.getLogger(AlbTabelaPrecoAprovDAO.class.getName()).log(Level.SEVERE, null, ex);
     } catch (FileNotFoundException ex) {
     Logger.getLogger(AlbTabelaPrecoAprovDAO.class.getName()).log(Level.SEVERE, null, ex);
     } catch (IOException ex) {
     Logger.getLogger(AlbTabelaPrecoAprovDAO.class.getName()).log(Level.SEVERE, null, ex);
     }

     }
     */

    public void AtualizarTabela(AlbTabelaPrecoAprov albAprov) {

        Boolean existeItem = false;
        Boolean erro = false;

        String sql = " SELECT COD_ITEM FROM ALB_TABELA_PRECO "
                + " WHERE      COD_ITEM = rpad(?,15) "
                + " AND        cod_grade_1 = rpad(?,15) "
                + " AND        cod_grade_2 = rpad(?,15) "
                + " AND        cod_grade_3 = rpad(?,15) "
                + " AND        cod_grade_4 = rpad(?,15) "
                + " AND        cod_grade_5 = rpad(?,15) "
                + " AND        TABELA = ? ";

        try {
            Connection con = getOracleConnection(sysVariaveis.getSID());
            con.setAutoCommit(false);
            ResultSet rs;
            PreparedStatement pmst = null;

            // Só commitar após executar todos os procedimentos
            try {
                pmst = con.prepareStatement(sql);
                pmst.setString(1, albAprov.getItem());
                pmst.setString(2, albAprov.getGrade1().equals("") ? " " : albAprov.getGrade1());
                pmst.setString(3, albAprov.getGrade2().equals("") ? " " : albAprov.getGrade2());
                pmst.setString(4, albAprov.getGrade3().equals("") ? " " : albAprov.getGrade3());
                pmst.setString(5, albAprov.getGrade4().equals("") ? " " : albAprov.getGrade4());
                pmst.setString(6, albAprov.getGrade5().equals("") ? " " : albAprov.getGrade5());
                pmst.setInt(7, albAprov.getTabela());

                rs = pmst.executeQuery();
                existeItem = rs.next();
                rs.close();
                pmst.close();

                if (existeItem) {
                    sql = "insert into alb_tabela_preco_h "
                            + "(   cod_item, "
                            + "valor, "
                            + "tabela, "
                            + "data, "
                            + "cod_usuario, "
                            + "cod_moeda, "
                            + "data_aprov, "
                            + "usuario_aprov,"
                            + "cod_grade_1,"
                            + "cod_grade_2,"
                            + "cod_grade_3,"
                            + "cod_grade_4,"
                            + "cod_grade_5,"
                            + "dat_validade )  "
                            + "select "
                            + "cod_item, "
                            + "valor, "
                            + "tabela, "
                            + "data, "
                            + "cod_usuario, "
                            + "cod_moeda, "
                            + "data_aprov, "
                            + "usuario_aprov, "
                            + "cod_grade_1, "
                            + "cod_grade_2, "
                            + "cod_grade_3, "
                            + "cod_grade_4, "
                            + "cod_grade_5, "
                            + "sysdate "
                            + "from alb_tabela_preco "
                            + " WHERE      COD_ITEM = rpad(?,15) "
                            + " AND        cod_grade_1 = rpad(?,15) "
                            + " AND        cod_grade_2 = rpad(?,15) "
                            + " AND        cod_grade_3 = rpad(?,15) "
                            + " AND        cod_grade_4 = rpad(?,15) "
                            + " AND        cod_grade_5 = rpad(?,15) "
                            + " AND        TABELA = ? ";

                    pmst = con.prepareStatement(sql);
                    pmst.setString(1, albAprov.getItem());
                    pmst.setString(2, albAprov.getGrade1().equals("") ? " " : albAprov.getGrade1());
                    pmst.setString(3, albAprov.getGrade2().equals("") ? " " : albAprov.getGrade2());
                    pmst.setString(4, albAprov.getGrade3().equals("") ? " " : albAprov.getGrade3());
                    pmst.setString(5, albAprov.getGrade4().equals("") ? " " : albAprov.getGrade4());
                    pmst.setString(6, albAprov.getGrade5().equals("") ? " " : albAprov.getGrade5());
                    pmst.setInt(7, albAprov.getTabela());

                    if (pmst.executeUpdate() < 1) {
                        erro = true;
                        con.rollback();
                    }

                    pmst.close();

                    if (!erro) {
                        sql = " DELETE FROM ALB_TABELA_PRECO "
                                + " WHERE      COD_ITEM = rpad(?,15) "
                                + " AND        cod_grade_1 = rpad(?,15) "
                                + " AND        cod_grade_2 = rpad(?,15) "
                                + " AND        cod_grade_3 = rpad(?,15) "
                                + " AND        cod_grade_4 = rpad(?,15) "
                                + " AND        cod_grade_5 = rpad(?,15) "
                                + " AND        TABELA = ? ";

                        pmst = con.prepareStatement(sql);
                        pmst.setString(1, albAprov.getItem());
                        pmst.setString(2, albAprov.getGrade1().equals("") ? " " : albAprov.getGrade1());
                        pmst.setString(3, albAprov.getGrade2().equals("") ? " " : albAprov.getGrade2());
                        pmst.setString(4, albAprov.getGrade3().equals("") ? " " : albAprov.getGrade3());
                        pmst.setString(5, albAprov.getGrade4().equals("") ? " " : albAprov.getGrade4());
                        pmst.setString(6, albAprov.getGrade5().equals("") ? " " : albAprov.getGrade5());
                        pmst.setInt(7, albAprov.getTabela());

                        if (pmst.executeUpdate() < 1) {
                            erro = true;
                            con.rollback();
                        }

                        pmst.close();
                    }
                }

                if (!erro) {
                    sql = " INSERT INTO ALB_TABELA_PRECO("
                            + "cod_item, "
                            + " valor, "
                            + " tabela, "
                            + " data, "
                            + " cod_usuario, "
                            + " cod_moeda, "
                            + " data_aprov, "
                            + " usuario_aprov, "
                            + " cod_grade_1, "
                            + " cod_grade_2, "
                            + " cod_grade_3, "
                            + " cod_grade_4, "
                            + " cod_grade_5) "
                            + " VALUES(?,?,?,?,?,?,sysdate,?,?,?,?,?,?) ";

                    pmst = con.prepareStatement(sql);

                    pmst.setString(1, albAprov.getItem());
                    pmst.setBigDecimal(2, albAprov.getValNovo());
                    pmst.setInt(3, albAprov.getTabela());
                    pmst.setDate(4, data.getDate2SQLDate(albAprov.getData()));
                    pmst.setString(5, albAprov.getUsuario());
                    pmst.setInt(6, albAprov.getMoedaNovo());
                    pmst.setString(7, albAprov.getAprovador());
                    pmst.setString(8, albAprov.getGrade1().equals("") ? " " : albAprov.getGrade1());
                    pmst.setString(9, albAprov.getGrade2().equals("") ? " " : albAprov.getGrade2());
                    pmst.setString(10, albAprov.getGrade3().equals("") ? " " : albAprov.getGrade3());
                    pmst.setString(11, albAprov.getGrade4().equals("") ? " " : albAprov.getGrade4());
                    pmst.setString(12, albAprov.getGrade5().equals("") ? " " : albAprov.getGrade5());

                    int qtdUpdate = pmst.executeUpdate();

                    if (qtdUpdate != 1) {
                        erro = true;
                        con.rollback();
                    }
                    pmst.close();
                }

                if (!erro) {
                    sql = " DELETE FROM ALB_TABELA_PRECO_aprov "
                            + " WHERE      COD_ITEM = rpad(?,15) "
                            + " AND        cod_grade_1 = rpad(?,15) "
                            + " AND        cod_grade_2 = rpad(?,15) "
                            + " AND        cod_grade_3 = rpad(?,15) "
                            + " AND        cod_grade_4 = rpad(?,15) "
                            + " AND        cod_grade_5 = rpad(?,15) "
                            + " AND        TABELA = ? ";

                    pmst = con.prepareStatement(sql);
                    pmst.setString(1, albAprov.getItem());
                    pmst.setString(2, albAprov.getGrade1().equals("") ? " " : albAprov.getGrade1());
                    pmst.setString(3, albAprov.getGrade2().equals("") ? " " : albAprov.getGrade2());
                    pmst.setString(4, albAprov.getGrade3().equals("") ? " " : albAprov.getGrade3());
                    pmst.setString(5, albAprov.getGrade4().equals("") ? " " : albAprov.getGrade4());
                    pmst.setString(6, albAprov.getGrade5().equals("") ? " " : albAprov.getGrade5());
                    pmst.setInt(7, albAprov.getTabela());

                    if (pmst.executeUpdate() != 1) {
                        erro = true;
                        con.rollback();
                    }

                    pmst.close();
                }

                con.commit();
                con.setAutoCommit(true);

            } catch (SQLException ex) {
                con.rollback();
                con.setAutoCommit(true);
                ex.printStackTrace();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public List<AlbTabelaPrecoAprov> tblVerificaConfere(String cod_item, int tabela) {
        List<AlbTabelaPrecoAprov> tabelaAprov = new LinkedList<AlbTabelaPrecoAprov>();
        String sql = " SELECT item, cod_grade_1, cod_grade_2, cod_grade_3, cod_grade_4, cod_grade_5, descricao, tabela, valor, data "
                + " FROM  alb_tabela_confere "
                + " WHERE TRIM(item) = ? "
                + " AND TRIM(tabela) = ? "
                + " ORDER BY item,grade ";

        try {
            PreparedStatement stmt = getOraclePreparedStatement(sql);

            stmt.setString(1, cod_item);
            stmt.setInt(2, tabela);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                AlbTabelaPrecoAprov set = new AlbTabelaPrecoAprov();
                set.setItem(rs.getString("item").trim());
                set.setGrade1(rs.getString("cod_grade_1").trim());
                set.setGrade2(rs.getString("cod_grade_2").trim());
                set.setGrade3(rs.getString("cod_grade_3").trim());
                set.setGrade4(rs.getString("cod_grade_4").trim());
                set.setGrade5(rs.getString("cod_grade_5").trim());
                set.setValNovo(rs.getBigDecimal("valor"));
                set.setValAnt(valorPreco(rs.getString("item").trim(), rs.getString("cod_grade_1").trim(),
                        rs.getString("cod_grade_2").trim(),
                        rs.getString("cod_grade_3").trim(),
                        rs.getString("cod_grade_4").trim(),
                        rs.getString("cod_grade_5").trim(), tabela));
                set.setData(rs.getDate("data"));
                set.setTabela(rs.getInt("tabela"));

                tabelaAprov.add(set);
            }

            rs.close();
            stmt.close();


        } catch (ClassNotFoundException ex) {
            Logger.getLogger(AlbTabelaPrecoAprovDAO.class
                    .getName()).log(Level.SEVERE, null, ex);
        } catch (FileNotFoundException ex) {
            Logger.getLogger(AlbTabelaPrecoAprovDAO.class
                    .getName()).log(Level.SEVERE, null, ex);
        } catch (IOException ex) {
            Logger.getLogger(AlbTabelaPrecoAprovDAO.class
                    .getName()).log(Level.SEVERE, null, ex);
        } catch (SQLException ex) {
            Logger.getLogger(AlbTabelaPrecoAprovDAO.class
                    .getName()).log(Level.SEVERE, null, ex);
        }

        return tabelaAprov;
    }

    public BigDecimal valorPreco(String codItem, String grade1, String grade2, String grade3, String grade4, String grade5, int tabela) {
        BigDecimal toReturn = new BigDecimal(0);
        String sql = " SELECT VALOR FROM ALB_TABELA_PRECO "
                + " WHERE      COD_ITEM = RPAD(?, 15) "
                + " AND        COD_GRADE_1 = RPAD(NVL(?, ' '),15) "
                + " AND        COD_GRADE_2 = RPAD(NVL(?, ' '),15) "
                + " AND        COD_GRADE_3 = RPAD(NVL(?, ' '),15) "
                + " AND        COD_GRADE_4 = RPAD(NVL(?, ' '),15) "
                + " AND        COD_GRADE_5 = RPAD(NVL(?, ' '),15) "
                + " AND        TABELA = ? ";


        PreparedStatement stmt;
        try {
            stmt = getOraclePreparedStatement(sql);
            stmt.setString(1, codItem);
            stmt.setString(2, grade1);
            stmt.setString(3, grade2);
            stmt.setString(4, grade3);
            stmt.setString(5, grade4);
            stmt.setString(6, grade5);
            stmt.setInt(7, tabela);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                toReturn = rs.getBigDecimal("VALOR");
            }
            rs.close();
            stmt.close();


        } catch (SQLException ex) {
            Logger.getLogger(AlbTabelaPrecoAprovDAO.class
                    .getName()).log(Level.SEVERE, null, ex);
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(AlbTabelaPrecoAprovDAO.class
                    .getName()).log(Level.SEVERE, null, ex);
        } catch (FileNotFoundException ex) {
            Logger.getLogger(AlbTabelaPrecoAprovDAO.class
                    .getName()).log(Level.SEVERE, null, ex);
        } catch (IOException ex) {
            Logger.getLogger(AlbTabelaPrecoAprovDAO.class
                    .getName()).log(Level.SEVERE, null, ex);
        }
        return toReturn;
    }

    public boolean tblVerificaAprov(String cod_item, String grade1, String grade2, String grade3, String grade4, String grade5, int num_tabela) {
        boolean toReturn = false;
        String sql = " SELECT COD_ITEM "
                + " FROM ALB_TABELA_PRECO_APROV "
                + " WHERE COD_ITEM = rpad(?,15) "
                + " AND COD_GRADE_1 = rpad(?,15) "
                + " AND COD_GRADE_2 = rpad(?,15) "
                + " AND COD_GRADE_3 = rpad(?,15) "
                + " AND COD_GRADE_4 = rpad(?,15) "
                + " AND COD_GRADE_5 = rpad(?,15) "
                + " AND TABELA = ? "
                + " AND data_aprov IS NULL ";
        PreparedStatement stmt;
        try {
            stmt = getOraclePreparedStatement(sql);
            /*if (grade.equals("")) {
             grade = " ";
             }*/

            stmt.setString(1, cod_item);
            stmt.setString(2, grade1.equals("") ? " " : grade1);
            stmt.setString(3, grade2.equals("") ? " " : grade2);
            stmt.setString(4, grade3.equals("") ? " " : grade3);
            stmt.setString(5, grade4.equals("") ? " " : grade4);
            stmt.setString(6, grade5.equals("") ? " " : grade5);
            stmt.setInt(7, num_tabela);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                toReturn = true;
            }
            rs.close();
            stmt.close();


        } catch (ClassNotFoundException ex) {
            Logger.getLogger(AlbTabelaPrecoAprovDAO.class
                    .getName()).log(Level.SEVERE, null, ex);
        } catch (FileNotFoundException ex) {
            Logger.getLogger(AlbTabelaPrecoAprovDAO.class
                    .getName()).log(Level.SEVERE, null, ex);
        } catch (IOException ex) {
            Logger.getLogger(AlbTabelaPrecoAprovDAO.class
                    .getName()).log(Level.SEVERE, null, ex);
        } catch (SQLException ex) {
            Logger.getLogger(AlbTabelaPrecoAprovDAO.class
                    .getName()).log(Level.SEVERE, null, ex);
        }

        return toReturn;
    }

    public void updateValorTabelaAprov(String codigo, String grade1, String grade2, String grade3, String grade4, String grade5, int tabela, BigDecimal valNovo, int moedaNovo) {

        String sql = " UPDATE  ALB_TABELA_PRECO_APROV "
                + " SET        DATA = SYSDATE, "
                + "            COD_USUARIO = ? ,"
                + "            VALOR_NOVO = ?, "
                + "            MOEDA_NOVO = ? "
                + " WHERE      COD_ITEM = rpad(?,15) "
                + " AND        COD_GRADE_1 = rpad(?,15) "
                + " AND        COD_GRADE_2 = rpad(?,15) "
                + " AND        COD_GRADE_3 = rpad(?,15) "
                + " AND        COD_GRADE_4 = rpad(?,15) "
                + " AND        COD_GRADE_5 = rpad(?,15) "
                + " AND        TABELA = ? "
                + " AND        DATA_APROV IS NULL ";
        try {

            PreparedStatement stmt = getOraclePreparedStatement(sql);
            /* if (grade.equals("")) {
             grade = " ";
             }*/

            stmt.setString(1, sysVariaveis.getUser());
            stmt.setBigDecimal(2, valNovo);
            stmt.setInt(3, moedaNovo);
            stmt.setString(4, codigo);
            stmt.setString(5, grade1.equals("") ? " " : grade1);
            stmt.setString(6, grade2.equals("") ? " " : grade2);
            stmt.setString(7, grade3.equals("") ? " " : grade3);
            stmt.setString(8, grade4.equals("") ? " " : grade4);
            stmt.setString(9, grade5.equals("") ? " " : grade5);
            stmt.setInt(10, tabela);
            stmt.execute();
            
            stmt.close();


        } catch (SQLException ex) {
            Logger.getLogger(AlbTabelaPrecoAprovDAO.class
                    .getName()).log(Level.SEVERE, null, ex);
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(AlbTabelaPrecoAprovDAO.class
                    .getName()).log(Level.SEVERE, null, ex);
        } catch (FileNotFoundException ex) {
            Logger.getLogger(AlbTabelaPrecoAprovDAO.class
                    .getName()).log(Level.SEVERE, null, ex);
        } catch (IOException ex) {
            Logger.getLogger(AlbTabelaPrecoAprovDAO.class
                    .getName()).log(Level.SEVERE, null, ex);
        }
    }

    public void insertValorTabelaAprov(String codigo, String grade1, String grade2, String grade3, String grade4, String grade5, BigDecimal valAntigo, BigDecimal valNovo, int tabela, int codMoeda, int codMoedaNova) {

        String sql = " INSERT INTO ALB_TABELA_PRECO_APROV (cod_item, "
                + " valor, "
                + " valor_novo, "
                + " tabela, "
                + " data, "
                + " cod_usuario, "
                + " data_aprov, "
                + " usuario_aprov, "
                + " moeda, "
                + " moeda_novo, "
                + " cod_grade_1, "
                + " cod_grade_2, "
                + " cod_grade_3, "
                + " cod_grade_4, "
                + " cod_grade_5 )"
                + " VALUES (?,?,?,?,SYSDATE,?,null,null,?,?,?,?,?,?,?)";


        try {
            PreparedStatement stmt = getOraclePreparedStatement(sql);
            /*if (grade.equals("")) {
             grade = " ";
             }*/

            stmt.setString(1, codigo);
            stmt.setBigDecimal(2, valAntigo);
            stmt.setBigDecimal(3, valNovo);
            stmt.setInt(4, tabela);
            stmt.setString(5, sysVariaveis.getUser());
            stmt.setInt(6, codMoeda);
            stmt.setInt(7, codMoedaNova);
            stmt.setString(8, grade1.equals("") ? " " : grade1);
            stmt.setString(9, grade2.equals("") ? " " : grade2);
            stmt.setString(10, grade3.equals("") ? " " : grade3);
            stmt.setString(11, grade4.equals("") ? " " : grade4);
            stmt.setString(12, grade5.equals("") ? " " : grade5);
            stmt.execute();
            
            stmt.close();



        } catch (SQLException ex) {
            Logger.getLogger(AlbTabelaPrecoAprovDAO.class
                    .getName()).log(Level.SEVERE, null, ex);
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(AlbTabelaPrecoAprovDAO.class
                    .getName()).log(Level.SEVERE, null, ex);
        } catch (FileNotFoundException ex) {
            Logger.getLogger(AlbTabelaPrecoAprovDAO.class
                    .getName()).log(Level.SEVERE, null, ex);
        } catch (IOException ex) {
            Logger.getLogger(AlbTabelaPrecoAprovDAO.class
                    .getName()).log(Level.SEVERE, null, ex);
        }
    }
    
    public String itemEsp(String codEmpresa, String codItem) {
        String toReturn = "";
        String sql = " SELECT DES_ESP_ITEM "
                + " FROM ITEM_ESP "
                + " WHERE  COD_ITEM = rpad(?,15) "
                + " AND COD_EMPRESA = rpad(?,2)"
                + " ORDER BY NUM_SEQ ";
        PreparedStatement stmt;
        try {
            stmt = getOraclePreparedStatement(sql);
            stmt.setString(1, codItem);
            stmt.setString(2, codEmpresa);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                toReturn += rs.getString(1) + "\n";
            }
            rs.close();
            stmt.close();


        } catch (ClassNotFoundException ex) {
            Logger.getLogger(AlbTabelaPrecoAprovDAO.class
                    .getName()).log(Level.SEVERE, null, ex);
        } catch (FileNotFoundException ex) {
            Logger.getLogger(AlbTabelaPrecoAprovDAO.class
                    .getName()).log(Level.SEVERE, null, ex);
        } catch (IOException ex) {
            Logger.getLogger(AlbTabelaPrecoAprovDAO.class
                    .getName()).log(Level.SEVERE, null, ex);
        } catch (SQLException ex) {
            Logger.getLogger(AlbTabelaPrecoAprovDAO.class
                    .getName()).log(Level.SEVERE, null, ex);
        }

        return toReturn;
    }
    

    // Vinicius Bignardi 03/12/2020 - #51739
    public void deleteValorTabelaAprov(Connection con, AlbTabelaPrecoAprov reprovPreco) throws Exception {

        String sql = " DELETE FROM ALB_TABELA_PRECO_APROV "
                + " WHERE      COD_ITEM = rpad(?,15) "
                + " AND        cod_grade_1 = rpad(?,15) "
                + " AND        cod_grade_2 = rpad(?,15) "
                + " AND        cod_grade_3 = rpad(?,15) "
                + " AND        cod_grade_4 = rpad(?,15) "
                + " AND        cod_grade_5 = rpad(?,15) "
                + " AND        TABELA = ? ";

        try {
            PreparedStatement stmt = con.prepareStatement(sql);
            stmt.setString(1, reprovPreco.getItem());
            stmt.setString(2, reprovPreco.getGrade1().equals("") ? " " : reprovPreco.getGrade1());
            stmt.setString(3, reprovPreco.getGrade2().equals("") ? " " : reprovPreco.getGrade2());
            stmt.setString(4, reprovPreco.getGrade3().equals("") ? " " : reprovPreco.getGrade3());
            stmt.setString(5, reprovPreco.getGrade4().equals("") ? " " : reprovPreco.getGrade4());
            stmt.setString(6, reprovPreco.getGrade5().equals("") ? " " : reprovPreco.getGrade5());
            stmt.setInt(7, reprovPreco.getTabela());
            stmt.executeUpdate();

            stmt.close();

        } catch (SQLException ex) {
            Logger.getLogger(AlbTabelaPrecoAprovDAO.class
                    .getName()).log(Level.SEVERE, null, ex);
            throw new Exception(ex.getMessage());
        }
    }
          
}
