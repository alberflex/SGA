/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package br.com.alberflex.model.dao;

import br.com.alberflex.dba.DataBase;
import br.com.alberflex.model.dto.TabelaPrecoGeral;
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
public class TabelaPrecoGeralDAO extends DataBase {

    public TabelaPrecoGeralDAO() {
    }

    public List<TabelaPrecoGeral> buscar(String referencia,
            String codItem,
            String cod_grade_1,
            String cod_grade_2,
            String cod_grade_3,
            String cod_grade_4,
            String cod_grade_5,
            String codEmpresa) throws SQLException, IOException, ClassNotFoundException {
        List<TabelaPrecoGeral> lista = new LinkedList<TabelaPrecoGeral>();
        int x = 1;
        String sql = " SELECT REFERENCIA,"
                + "        COD_ITEM, "
                + "        COD_GRADE_1, "
                + "        COD_GRADE_2, "
                + "        COD_GRADE_3, "
                + "        COD_GRADE_4, "
                + "        COD_GRADE_5 "
                + " FROM   ALB_TABELA_PRECO_GERAL  "
                + " WHERE  COD_EMPRESA = ? ";

        if (!(referencia.isEmpty())) {
            sql += " AND    REFERENCIA = ? ";
        }

        if (!(codItem.isEmpty())) {
            sql += " AND    COD_ITEM = Rpad(?,15) ";
        }

        if (!(cod_grade_1.equals(" "))) {
            sql += " AND    cod_grade_1 = Rpad(?,15) ";
        }

        if (!(cod_grade_2.equals(" "))) {
            sql += " AND    cod_grade_2 = Rpad(?,15) ";
        }

        if (!(cod_grade_3.equals(" "))) {
            sql += " AND    cod_grade_3 = Rpad(?,15) ";
        }

        if (!(cod_grade_4.equals(" "))) {
            sql += " AND    cod_grade_4 = Rpad(?,15) ";
        }

        if (!(cod_grade_5.equals(" "))) {
            sql += " AND    cod_grade_5 = Rpad(?,15) ";
        }

        PreparedStatement pstmt = getOraclePreparedStatement(sql);
        pstmt.setString(x++, codEmpresa);

        if (!(referencia.isEmpty())) {
            pstmt.setString(x++, referencia);
        }
        if (!(codItem.isEmpty())) {
            pstmt.setString(x++, formataCampo(codItem, 15));
        }

        if (!(cod_grade_1.equals(" "))) {
            pstmt.setString(x++, formataCampo(cod_grade_1, 15));
        }

        if (!(cod_grade_2.equals(" "))) {
            pstmt.setString(x++, formataCampo(cod_grade_2, 15));
        }

        if (!(cod_grade_3.equals(" "))) {
            pstmt.setString(x++, formataCampo(cod_grade_3, 15));
        }

        if (!(cod_grade_4.equals(" "))) {
            pstmt.setString(x++, formataCampo(cod_grade_4, 15));
        }

        if (!(cod_grade_5.equals(" "))) {
            pstmt.setString(x++, formataCampo(cod_grade_5, 15));
        }

        ResultSet rs = pstmt.executeQuery();
        while (rs.next()) {
            TabelaPrecoGeral dto = new TabelaPrecoGeral();
            dto.setReferencia(rs.getString("referencia"));
            dto.setCod_item(rs.getString("cod_item"));
            dto.setCod_grade_1(rs.getString("cod_grade_1"));
            dto.setCod_grade_2(rs.getString("cod_grade_2"));
            dto.setCod_grade_3(rs.getString("cod_grade_3"));
            dto.setCod_grade_4(rs.getString("cod_grade_4"));
            dto.setCod_grade_5(rs.getString("cod_grade_5"));
            lista.add(dto);
        }
        rs.close();
        pstmt.close();
        return lista;
    }

    public boolean verificarReferencia(String referencia, String codEmpresa) throws SQLException, IOException, ClassNotFoundException {
        boolean toReturn = false;

        String sql = " SELECT * "
                + " FROM   ALB_TABELA_PRECO_GERAL  "
                + " WHERE  COD_EMPRESA = ?"
                + " AND    REFERENCIA = ? ";
        PreparedStatement pstmt = getOraclePreparedStatement(sql);
        pstmt.setString(1, codEmpresa);
        pstmt.setString(2, referencia);
        if (pstmt.executeUpdate() == 1) {
            toReturn = true;
        }

        pstmt.close();

        return toReturn;
    }

    public boolean inserir(String referencia,
            String codItem,
            String cod_grade_1,
            String cod_grade_2,
            String cod_grade_3,
            String cod_grade_4,
            String cod_grade_5,
            String codEmpresa) throws SQLException, IOException, ClassNotFoundException {
        boolean toReturn = false;

        String sql = " INSERT INTO ALB_TABELA_PRECO_GERAL (COD_EMPRESA, "
                + "                                        REFERENCIA, "
                + "                                        COD_ITEM, "
                + "                                        COD_GRADE_1,"
                + "                                        COD_GRADE_2,"
                + "                                        COD_GRADE_3,"
                + "                                        COD_GRADE_4,"
                + "                                        COD_GRADE_5"
                + ") "
                + " VALUES(?, ?, ?, ?, ?, ?, ?, ?) ";
        PreparedStatement pstmt = getOraclePreparedStatement(sql);
        int x = 1;
        pstmt.setString(x++, codEmpresa);
        pstmt.setString(x++, referencia);
        pstmt.setString(x++, codItem);
        pstmt.setString(x++, cod_grade_1);
        pstmt.setString(x++, cod_grade_2);
        pstmt.setString(x++, cod_grade_3);
        pstmt.setString(x++, cod_grade_4);
        pstmt.setString(x++, cod_grade_5);

        if (pstmt.executeUpdate() == 1) {
            toReturn = true;
        }

        pstmt.close();

        return toReturn;
    }

    public boolean deletar(String referencia,
            String codItem,
            String cod_grade_1,
            String cod_grade_2,
            String cod_grade_3,
            String cod_grade_4,
            String cod_grade_5,
            String codEmpresa) throws SQLException, IOException, ClassNotFoundException {

        boolean toReturn = false;

        String sql = " DELETE FROM ALB_TABELA_PRECO_GERAL "
                + " WHERE COD_EMPRESA = ? "
                + " AND REFERENCIA = ? " /*+ " AND COD_ITEM = rpad(?,15) "
                 + " AND COD_GRADE_1 = rpad(?,15) "
                 + " AND COD_GRADE_2 = rpad(?,15) "
                 + " AND COD_GRADE_3 = rpad(?,15) "
                 + " AND COD_GRADE_4 = rpad(?,15) "
                 + " AND COD_GRADE_5 = rpad(?,15) "*/;

        PreparedStatement pstmt = getOraclePreparedStatement(sql);
        int x = 1;
        pstmt.setString(x++, codEmpresa);
        pstmt.setString(x++, referencia);
        /*pstmt.setString(x++, codItem);
         pstmt.setString(x++, cod_grade_1);
         pstmt.setString(x++, cod_grade_2);
         pstmt.setString(x++, cod_grade_3);
         pstmt.setString(x++, cod_grade_4);
         pstmt.setString(x++, cod_grade_5)*/;

        if (pstmt.executeUpdate() == 1) {
            toReturn = true;
        }

        pstmt.close();

        return toReturn;
    }

    public boolean atualizar(String referencia,
            String codItem,
            String cod_grade_1,
            String cod_grade_2,
            String cod_grade_3,
            String cod_grade_4,
            String cod_grade_5,
            String codEmpresa) throws SQLException, IOException, ClassNotFoundException {
        boolean toReturn = false;

        String sql = " UPDATE ALB_TABELA_PRECO_GERAL "
                + " SET COD_ITEM = ?, "
                + "     COD_GRADE_1 =  ?, "
                + "     COD_GRADE_2 =  ?, "
                + "     COD_GRADE_3 =  ?, "
                + "     COD_GRADE_4 =  ?, "
                + "     COD_GRADE_5 =  ? "
                + " WHERE COD_EMPRESA = ?  "
                + " AND  REFERENCIA = ? ";
        PreparedStatement pstmt = getOraclePreparedStatement(sql);

        int x = 1;
        pstmt.setString(x++, codItem);
        pstmt.setString(x++, cod_grade_1);
        pstmt.setString(x++, cod_grade_2);
        pstmt.setString(x++, cod_grade_3);
        pstmt.setString(x++, cod_grade_4);
        pstmt.setString(x++, cod_grade_5);
        pstmt.setString(x++, codEmpresa);
        pstmt.setString(x++, referencia);

        if (pstmt.executeUpdate() == 1) {
            toReturn = true;
        }

        pstmt.close();

        return toReturn;
    }

    //Formata os campos char!!
    private String formataCampo(String c, int t) {
        String r;
        r = c;

        for (int i = c.length(); i < t; i++) {
            r += " ";
        }
        return r;
    }

    public boolean verificarTabPreco(String codItem,
            String cod_grade_1,
            String cod_grade_2,
            String cod_grade_3,
            String cod_grade_4,
            String cod_grade_5) throws SQLException, IOException, ClassNotFoundException {
        boolean toReturn = false;

        String sql = " SELECT * "
                + " FROM   ALB_TABELA_PRECO  "
                + " WHERE  COD_ITEM = rpad(?,15) "
                + " AND    cod_GRADE_1 = rpad(?,15) "
                + " AND    cod_GRADE_2 = rpad(?,15) "
                + " AND    cod_GRADE_3 = rpad(?,15) "
                + " AND    cod_GRADE_4 = rpad(?,15) "
                + " AND    cod_GRADE_5 = rpad(?,15) ";

        PreparedStatement pstmt = getOraclePreparedStatement(sql);
        pstmt.setString(1, codItem.trim());
        pstmt.setString(2, cod_grade_1);
        pstmt.setString(3, cod_grade_2);
        pstmt.setString(4, cod_grade_3);
        pstmt.setString(5, cod_grade_4);
        pstmt.setString(6, cod_grade_5);

        if (pstmt.executeUpdate() > 0) {
            toReturn = true;
        }

        pstmt.close();

        return toReturn;
    }

    public List<TabelaPrecoGeral> buscar(String codEmpresa) throws SQLException, IOException, ClassNotFoundException {
        List<TabelaPrecoGeral> lista = new LinkedList<TabelaPrecoGeral>();
        String sql = " SELECT REFERENCIA,"
                + "        COD_ITEM, "
                + "        COD_GRADE_1, "
                + "        COD_GRADE_2, "
                + "        COD_GRADE_3, "
                + "        COD_GRADE_4, "
                + "        COD_GRADE_5 "
                + " FROM   ALB_TABELA_PRECO_GERAL  "
                + " WHERE  COD_EMPRESA = ? ";

        PreparedStatement pstmt = getOraclePreparedStatement(sql);
        pstmt.setString(1, codEmpresa);
        ResultSet rs = pstmt.executeQuery();
        while (rs.next()) {
            TabelaPrecoGeral dto = new TabelaPrecoGeral();
            dto.setReferencia(rs.getString("referencia"));
            dto.setCod_item(rs.getString("cod_item"));
            dto.setCod_grade_1(rs.getString("cod_grade_1"));
            dto.setCod_grade_2(rs.getString("cod_grade_2"));
            dto.setCod_grade_3(rs.getString("cod_grade_3"));
            dto.setCod_grade_4(rs.getString("cod_grade_4"));
            dto.setCod_grade_5(rs.getString("cod_grade_5"));
            lista.add(dto);
        }
        rs.close();
        pstmt.close();
        return lista;

    }

    public double getValorItem(String codItem,
            String cod_grade_1,
            String cod_grade_2,
            String cod_grade_3,
            String cod_grade_4,
            String cod_grade_5,
            int tabela) throws SQLException, ClassNotFoundException, IOException {
        double valor = 0.00;
        String sql = " SELECT  VALOR "
                + " FROM    ALB_TABELA_PRECO "
                + " WHERE   Trim (COD_ITEM) =  Trim (?) "
                + " AND     cod_grade_1 = rpad(?,15) "
                + " AND     cod_grade_2 = rpad(?,15) "
                + " AND     cod_grade_3 = rpad(?,15) "
                + " AND     cod_grade_4 = rpad(?,15) "
                + " AND     cod_grade_5 = rpad(?,15) "
                + " AND     TABELA = ? ";

        PreparedStatement pstmt = getOraclePreparedStatement(sql);
        int x = 1;
        pstmt.setString(x++, codItem);
        pstmt.setString(x++, cod_grade_1);
        pstmt.setString(x++, cod_grade_2);
        pstmt.setString(x++, cod_grade_3);
        pstmt.setString(x++, cod_grade_4);
        pstmt.setString(x++, cod_grade_5);
        pstmt.setInt(x++, tabela);

        ResultSet rs = pstmt.executeQuery();

        if (rs.next()) {
            valor = rs.getDouble("valor");
        }

        pstmt.close();
        rs.close();
        return valor;
    }
}
