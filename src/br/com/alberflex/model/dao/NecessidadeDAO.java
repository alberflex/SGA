package br.com.alberflex.model.dao;

import API.sysVariaveis;
import java.math.BigDecimal;
import java.sql.PreparedStatement;
import br.com.alberflex.dba.DataBase;
import java.io.IOException;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 * Classe de persistência, referente à classe ...model.dto.Necessidade
 * @author fveloso
 */
public class NecessidadeDAO {
    
    public BigDecimal getSaldoTotal(String codEmpresa, String codItem) throws IOException, ClassNotFoundException, SQLException {

        BigDecimal qtd = BigDecimal.ZERO;
        PreparedStatement pmst = null;
        ResultSet rs = null;
        try {
            String sql = "SELECT decode(Sum(QTD_NECESSARIA - QTD_SAIDA),null,0,Sum(QTD_NECESSARIA - QTD_SAIDA)) AS QTD "
                    + "FROM necessidades "
                    + "WHERE cod_empresa = ? "
                    + "AND cod_item = rpad(?,15) "
                    + "AND QTD_NECESSARIA > QTD_SAIDA "
                    + " AND cod_item_pai != 'CONSOLIDACAO' "
                    + " AND cod_item_pai != 'SEGURANCA' "
                    + "AND NOT ies_situa IN ('5','9') ";

            pmst = DataBase.getOraclePreparedStatement(sql);
            pmst.setString(1, sysVariaveis.getCodEmpresa());
            pmst.setString(2, codItem);

            rs = pmst.executeQuery();

            if (rs.next()) {
                qtd = rs.getBigDecimal("qtd");
            }
            
        } catch (IOException | ClassNotFoundException | SQLException e) {
            e.printStackTrace();
            throw e;
        } finally {
            if (rs != null) rs.close();
            if (pmst != null) pmst.close();
        }

        return qtd;

    }
    
    public BigDecimal getSaldoEmProducao(String codItem) throws IOException, ClassNotFoundException, SQLException {
        BigDecimal qtd = BigDecimal.ZERO;
        PreparedStatement pmst = null;
        ResultSet rs = null;
        try {
            String sql = "SELECT Decode(Sum(qtd_necessaria - qtd_saida), NULL, 0, Sum(qtd_necessaria - qtd_saida)) AS qtd "
                    + "   FROM   necessidades "
                    + "   WHERE  cod_empresa = RPad(?, 2) "
                    + "   AND    cod_item = RPad(?, 15) "
                    + "   AND    qtd_necessaria > qtd_saida "
                    + "   AND    cod_item_pai != 'CONSOLIDACAO' "
                    + "   AND    cod_item_pai != 'SEGURANCA' "
                    + "   AND    ies_situa IN ('3','4') ";

            pmst = DataBase.getOraclePreparedStatement(sql);
            pmst.setString(1, sysVariaveis.getCodEmpresa());
            pmst.setString(2, codItem);
            rs = pmst.executeQuery();
            if (rs.next()) {
                qtd = rs.getBigDecimal("qtd");
            }
        } catch (IOException | ClassNotFoundException | SQLException e) {
            e.printStackTrace();
            throw e;
        } finally {
            if (rs != null) rs.close();
            if (pmst != null) pmst.close();
        }
        return qtd;
    }
    
}
