/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package br.com.alberflex.model.dao;

import br.com.alberflex.dba.DataBase;
import br.com.alberflex.model.dto.AlbTabelaConfere;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.LinkedList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author azullo
 */
public class AlbTabelaConfereDAO {

    //// #50772 - icorrea - 13-19/05/2020
    // Criado novos métodos listarTabelaConfere() e deleteTabelaConfere(), 
    // para que ao executar o método getTabelaConfere(), 
    // as funções de consulta e exclusão estejam em métodos separados.
    public List<AlbTabelaConfere> getTabelaConfere(String codItem, int tabelaPreco) {
        
        List<AlbTabelaConfere> retTabela = new LinkedList<AlbTabelaConfere>();
        try {
            retTabela = this.listarTabelaConfere(codItem, tabelaPreco);
            this.deleteTabelaConfere(codItem, tabelaPreco);
            
        } catch (ClassNotFoundException | IOException | SQLException ex) {
            Logger.getLogger(AlbTabelaConfereDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
        
        return retTabela;
    }

    private String rpad(String item, int leng, char c) {

        for (int i = item.length(); i < leng; i++) {
            item += c;
        }
        return item;
    }

    private AlbTabelaConfere popular(AlbTabelaConfere tabela, ResultSet rs) throws SQLException, ClassNotFoundException, FileNotFoundException, IOException {
        tabela.setCodItem(rs.getString("item").trim());
        tabela.setValor(rs.getBigDecimal("valor"));
        tabela.setTabela(rs.getInt("tabela"));
        tabela.setDescricao(rs.getString("descricao").trim());
        tabela.setData(rs.getDate("data"));
        tabela.setCodMoeda(rs.getInt("cod_moeda"));
        tabela.setGrade1(rs.getString("cod_grade_1") == (null) ? " " : rs.getString("cod_grade_1").trim());
        tabela.setGrade2(rs.getString("cod_grade_2") == (null) ? " " : rs.getString("cod_grade_2").trim());
        tabela.setGrade3(rs.getString("cod_grade_3") == (null) ? " " : rs.getString("cod_grade_3").trim());
        tabela.setGrade4(rs.getString("cod_grade_4") == (null) ? " " : rs.getString("cod_grade_4").trim());
        tabela.setGrade5(rs.getString("cod_grade_5") == (null) ? " " : rs.getString("cod_grade_5").trim());
        return tabela;
    }
    
    //// #50772 - icorrea - 13/05/2020
    public List<AlbTabelaConfere> listarTabelaConfere(String codItem, int tabelaPreco) 
            throws ClassNotFoundException, IOException, FileNotFoundException, SQLException {
        
        List<AlbTabelaConfere> retTabela = new LinkedList<AlbTabelaConfere>();
        String sql = " SELECT * FROM ALB_TABELA_CONFERE "
                + " WHERE ITEM LIKE ? "
                + " AND TABELA = ? "
                + " ORDER BY ITEM,COD_GRADE_1,COD_GRADE_2,COD_GRADE_3,COD_GRADE_4,COD_GRADE_5 ";
        PreparedStatement stmt = DataBase.getOraclePreparedStatement(sql);
        codItem = codItem.contains("*") ? codItem.replace("*", "%") : rpad(codItem.trim(), 15, ' ');
        stmt.setString(1, codItem);
        stmt.setInt(2, tabelaPreco);

        ResultSet rs = stmt.executeQuery();

        while (rs.next()) {
            AlbTabelaConfere tabela = new AlbTabelaConfere();
            tabela = popular(tabela, rs);
            retTabela.add(tabela);
        }

        rs.close();
        stmt.close();
        return retTabela;
        
    }
    
    // #50772 - icorrea - 19/05/2020 
    public AlbTabelaConfere getAlbTabelaConfereSemIpi(String codEmpresa, String codItem, String codGrade1, 
            String codGrade2, String codGrade3, String codGrade4, String codGrade5, int tabelaPreco) 
            throws ClassNotFoundException, IOException, FileNotFoundException, SQLException {
        
        AlbTabelaConfere retTabela = null;
        String sql = " SELECT ITEM, COD_GRADE_1, COD_GRADE_2, COD_GRADE_3, COD_GRADE_4, COD_GRADE_5, "
                + "           Round(T.VALOR / (1+(i.pct_ipi/100)),2) AS VALOR, "
                + "           TABELA, DESCRICAO, DATA, COD_MOEDA "
                + "    FROM   ALB_TABELA_CONFERE T, ITEM I "
                + "    WHERE  T.ITEM = I.COD_ITEM "
                + "    AND    I.COD_EMPRESA = ? "
                + "    AND    ITEM = RPAD(?,15) "
                + "    AND    COD_GRADE_1 = RPAD(NVL(?,' '),15) "
                + "    AND    COD_GRADE_2 = RPAD(NVL(?,' '),15) "
                + "    AND    COD_GRADE_3 = RPAD(NVL(?,' '),15) "
                + "    AND    COD_GRADE_4 = RPAD(NVL(?,' '),15) "
                + "    AND    COD_GRADE_5 = RPAD(NVL(?,' '),15) "
                + "    AND    TABELA = ? ";
        PreparedStatement stmt = DataBase.getOraclePreparedStatement(sql);
        stmt.setString(1, codEmpresa);
        stmt.setString(2, codItem);
        stmt.setString(3, codGrade1);
        stmt.setString(4, codGrade2);
        stmt.setString(5, codGrade3);
        stmt.setString(6, codGrade4);
        stmt.setString(7, codGrade5);
        stmt.setInt(8, tabelaPreco);

        ResultSet rs = stmt.executeQuery();

        if (rs.next()) {
            retTabela = new AlbTabelaConfere();
            retTabela = popular(retTabela, rs);
        }

        rs.close();
        stmt.close();
        return retTabela;
        
    }
    
    //// #50772 - icorrea - 19/05/2020
    public boolean deleteTabelaConfere(String codItem, int tabelaPreco) 
            throws ClassNotFoundException, IOException, FileNotFoundException, SQLException {
        
        String sql = "delete FROM alb_tabela_confere "
                    + " WHERE trim(item) = trim(?) "
                    + " AND tabela = ? ";

        PreparedStatement stmt = DataBase.getOraclePreparedStatement(sql);
        stmt.setString(1, codItem);
        stmt.setInt(2, tabelaPreco);
        stmt.executeUpdate();
        stmt.close();
        
        // Força true pois a intenção é de apenas limpar caso haja registros,
        // caso não tenha registros o processo continua normalmente.
        return true;
        
    }
    
}
