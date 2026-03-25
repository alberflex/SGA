/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package br.com.alberflex.model.dao;

import API.sysVariaveis;
import br.com.alberflex.dba.DataBase;
import br.com.alberflex.model.dto.AlbTabelaPreco;
import br.com.alberflex.util.StrMethods;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.HashMap;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author fveloso
 */
public class AlbTabelaPrecoDAO {

    public int getCodMoeda(String codItem, String grade1, String grade2, String grade3, String grade4, String grade5, int tabela) {
        int codMoeda = 0;

        String sql = " SELECT cod_moeda FROM alb_tabela_preco"
                + " WHERE  COD_ITEM = rpad(?,15) "
                + " AND    cod_grade_1 = rpad(?,15) "
                + " AND    cod_grade_2 = rpad(?,15) "
                + " AND    cod_grade_3 = rpad(?,15) "
                + " AND    cod_grade_4 = rpad(?,15) "
                + " AND    cod_grade_5 = rpad(?,15) "
                + " AND    TABELA = ? ";

        try {

            PreparedStatement stmt = DataBase.getOraclePreparedStatement(sql);
            stmt.setString(1, codItem.toUpperCase());
            stmt.setString(2, grade1.equals("") ? " " : grade1);
            stmt.setString(3, grade2.equals("") ? " " : grade2);
            stmt.setString(4, grade3.equals("") ? " " : grade3);
            stmt.setString(5, grade4.equals("") ? " " : grade4);
            stmt.setString(6, grade5.equals("") ? " " : grade5);
            stmt.setInt(7, tabela);

            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                codMoeda = rs.getInt("cod_moeda");
            }

            rs.close();
            stmt.close();

        } catch (ClassNotFoundException ex) {
            Logger.getLogger(MoedaDAO.class.getName()).log(Level.SEVERE, null, ex);
        } catch (FileNotFoundException ex) {
            Logger.getLogger(MoedaDAO.class.getName()).log(Level.SEVERE, null, ex);
        } catch (IOException ex) {
            Logger.getLogger(MoedaDAO.class.getName()).log(Level.SEVERE, null, ex);
        } catch (SQLException ex) {
            Logger.getLogger(MoedaDAO.class.getName()).log(Level.SEVERE, null, ex);
        }

        return codMoeda;
    }

    public int getNumGrade(String codItem, int num) {
        int toReturn = 0;

        String sql = " SELECT num_grade_" + num + " "
                + " FROM item_ctr_grade "
                + " WHERE cod_item = rpad(?,15) "
                + " AND cod_empresa = ? ";

        try {

            PreparedStatement stmt = DataBase.getOraclePreparedStatement(sql);
            stmt.setString(1, codItem.toUpperCase().trim());
            stmt.setString(2, sysVariaveis.getCodEmpresa());

            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                toReturn = rs.getInt(1);
            }

            rs.close();
            stmt.close();

        } catch (ClassNotFoundException ex) {
            Logger.getLogger(MoedaDAO.class.getName()).log(Level.SEVERE, null, ex);
        } catch (FileNotFoundException ex) {
            Logger.getLogger(MoedaDAO.class.getName()).log(Level.SEVERE, null, ex);
        } catch (IOException ex) {
            Logger.getLogger(MoedaDAO.class.getName()).log(Level.SEVERE, null, ex);
        } catch (SQLException ex) {
            Logger.getLogger(MoedaDAO.class.getName()).log(Level.SEVERE, null, ex);
        }

        return toReturn;
    }

    public String getGradePadrao(int numGrade, String codGrade) {
        String toReturn = "";

        String sql = " select * from alb_grade_" + numGrade + " "
                + " where trim(tip_grade) = ? "
                + " AND cod_empresa = ? ";

        try {

            PreparedStatement stmt = DataBase.getOraclePreparedStatement(sql);
            stmt.setString(1, codGrade.toUpperCase().trim());
            stmt.setString(2, sysVariaveis.getCodEmpresa());

            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                if (!rs.getString("par_grade").trim().equals("X")) {

                    String sql1 = " select * "
                            + " from alb_grade_" + numGrade + " "
                            + " where trim(par_grade)||trim(cor_grd_duplicador) = ? "
                            + " AND cod_empresa = ? ";

                    PreparedStatement stmt1 = DataBase.getOraclePreparedStatement(sql1);
                    stmt1.setString(1, rs.getString("PAR_GRADE").trim() + rs.getString("COD_PRECO_BASE").trim());
                    stmt1.setString(2, sysVariaveis.getCodEmpresa());
                    ResultSet rs1 = stmt1.executeQuery();

                    if (rs1.next()) {
                        toReturn = rs1.getString("TIP_GRADE").trim();
                    }
                } else {
                    toReturn = codGrade;
                }
            }

            rs.close();
            stmt.close();

        } catch (ClassNotFoundException ex) {
            Logger.getLogger(MoedaDAO.class.getName()).log(Level.SEVERE, null, ex);
        } catch (FileNotFoundException ex) {
            Logger.getLogger(MoedaDAO.class.getName()).log(Level.SEVERE, null, ex);
        } catch (IOException ex) {
            Logger.getLogger(MoedaDAO.class.getName()).log(Level.SEVERE, null, ex);
        } catch (SQLException ex) {
            Logger.getLogger(MoedaDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
        return toReturn;
    }
    
    public boolean inserirTabelaPrecoProc(AlbTabelaPreco tabPrecoProcessa) throws Exception {
        
        boolean inseriu = false;
        String sql = " INSERT INTO ALB_TABELA_PRECO_PROC "
                + "           (COD_ITEM, COD_GRADE_1, COD_GRADE_2, COD_GRADE_3, COD_GRADE_4, COD_GRADE_5, "
                + "            COD_MOEDA, VALOR, TABELA, DATA, COD_USUARIO) "
                + "    VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?) ";

        PreparedStatement pStmt = null;
        try {
            
            pStmt = DataBase.getOraclePreparedStatement(sql);
            int i = 1;
            pStmt.setString(i++, tabPrecoProcessa.getCodItem());
            pStmt.setString(i++, StrMethods.rpad(tabPrecoProcessa.getGrade1(), " ", 15) );
            pStmt.setString(i++, StrMethods.rpad(tabPrecoProcessa.getGrade2(), " ", 15) );
            pStmt.setString(i++, StrMethods.rpad(tabPrecoProcessa.getGrade3(), " ", 15) );
            pStmt.setString(i++, StrMethods.rpad(tabPrecoProcessa.getGrade4(), " ", 15) );
            pStmt.setString(i++, StrMethods.rpad(tabPrecoProcessa.getGrade5(), " ", 15) );
            pStmt.setInt(i++, tabPrecoProcessa.getCodMoeda());
            pStmt.setBigDecimal(i++, tabPrecoProcessa.getValor());
            pStmt.setInt(i++, tabPrecoProcessa.getTabela());
            pStmt.setTimestamp(i++, new Timestamp(tabPrecoProcessa.getData().getTime()));
            pStmt.setString(i++, tabPrecoProcessa.getUsuario());
            inseriu = (pStmt.executeUpdate() == 1);
            
        } catch (ClassNotFoundException | IOException | SQLException ex) {
            
            Logger.getLogger(AlbTabelaPrecoDAO.class.getName()).log(Level.SEVERE, null, ex);
            throw new Exception("Erro ao inserir item - " + tabPrecoProcessa.getCodItem() 
                    + "_" + tabPrecoProcessa.getGrade1() + "_" + tabPrecoProcessa.getGrade2()
                    + "_" + tabPrecoProcessa.getGrade3() + "_" + tabPrecoProcessa.getGrade4() 
                    + "_" + tabPrecoProcessa.getGrade5() + ": " + ex.getMessage() + "\n");
            
        } finally {
            if (pStmt != null) pStmt.close();
        }
        
        return inseriu;
        
    }
    
    public Map<String, AlbTabelaPreco> listarAlbTabelaPrecoProc(String codItem, 
            int numTabPreco, boolean processado) throws Exception {
        
        Map<String, AlbTabelaPreco> listaTabPreco = new HashMap<>();
        String sql = " SELECT COD_ITEM, COD_GRADE_1, COD_GRADE_2, COD_GRADE_3, COD_GRADE_4, "
                + "           COD_GRADE_5, COD_MOEDA, VALOR, TABELA, DATA, COD_USUARIO, PROCESSADO " 
                + "           FROM   ALB_TABELA_PRECO_PROC "
                + "    WHERE  COD_ITEM = RPAD(?, 15) "
                + "    AND    TABELA = ? "
                + "    AND  " + (processado ? " PROCESSADO IS NOT NULL " : " PROCESSADO IS NULL ");
        
        PreparedStatement pStmt = null;
        ResultSet rs = null;
        
        try {
            
            pStmt = DataBase.getOraclePreparedStatement(sql);
            pStmt.setString(1, codItem);
            pStmt.setInt(2, numTabPreco);
            rs = pStmt.executeQuery();
            
            while (rs.next()) {
                AlbTabelaPreco tabPreco = new AlbTabelaPreco();
                tabPreco.setCodItem(rs.getString("COD_ITEM").trim());
                tabPreco.setGrade1(rs.getString("COD_GRADE_1").trim());
                tabPreco.setGrade2(rs.getString("COD_GRADE_2").trim());
                tabPreco.setGrade3(rs.getString("COD_GRADE_3").trim());
                tabPreco.setGrade4(rs.getString("COD_GRADE_4").trim());
                tabPreco.setGrade5(rs.getString("COD_GRADE_5").trim());
                tabPreco.setCodMoeda(rs.getInt("COD_MOEDA"));
                tabPreco.setValor(rs.getBigDecimal("VALOR"));
                tabPreco.setTabela(rs.getInt("TABELA"));
                tabPreco.setData(rs.getTimestamp("DATA"));
                tabPreco.setUsuario(rs.getString("COD_USUARIO"));
                tabPreco.setDataProcessamento(rs.getTimestamp("PROCESSADO"));
                String key = tabPreco.getCodItem() + "_" + tabPreco.getGrade1() + "_" 
                        + tabPreco.getGrade2() + "_" + tabPreco.getGrade3() + "_" 
                        + tabPreco.getGrade4() + "_" + tabPreco.getGrade5() + "_" 
                        + tabPreco.getTabela();
                listaTabPreco.put(key, tabPreco);
            }
            
        } catch (ClassNotFoundException | IOException | SQLException ex) {
            Logger.getLogger(AlbTabelaPrecoDAO.class.getName()).log(Level.SEVERE, null, ex);
            throw new Exception("Erro ao buscar dados: " + ex + "\n");
        } finally {
            if (rs != null) rs.close();
            if (pStmt != null) pStmt.close();
        }
        
        return listaTabPreco;
        
    }
    
}
