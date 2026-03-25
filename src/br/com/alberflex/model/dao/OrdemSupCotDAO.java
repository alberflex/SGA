/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package br.com.alberflex.model.dao;

import br.com.alberflex.dba.DataBase;
import br.com.alberflex.model.dto.OrdemSupCot;
import java.math.BigDecimal;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.LinkedList;
import java.util.List;

/**
 *
 * @author fveloso
 */
public class OrdemSupCotDAO {

    public List<OrdemSupCot> getCotacoes(String codEmpresa, String codItem, int numOrdemCompra, int numVersaoOC) {

        List<OrdemSupCot> lista = new LinkedList<OrdemSupCot>();

        try {
            String sql = "SELECT * FROM ordem_sup_cot o, cotacao_preco c, cond_pgto_cap cp "
                    + "WHERE o.cod_empresa = c.cod_empresa "
                    + "AND o.cod_fornecedor = c.cod_fornecedor "
                    + "AND o.num_cotacao = c.num_cotacao "
                    + "AND o.num_versao_cot = c.num_versao "
                    + "AND c.cnd_pgto = cp.cnd_pgto "
                    + "AND o.cod_empresa = ? "
                    + "AND o.num_oc = ? "
                    + "AND c.cod_item = rpad(?,15) "
                    + "and o.num_versao_oc = ? ";

            PreparedStatement pmst = DataBase.getOraclePreparedStatement(sql);

            pmst.setString(1, codEmpresa);
            pmst.setInt(2, numOrdemCompra);
            pmst.setString(3, codItem);
            pmst.setInt(4, numVersaoOC);

            ResultSet rs = pmst.executeQuery();

            OrdemSupCot osc;

            while (rs.next()) {
                osc = new OrdemSupCot();
                osc = popular(rs, osc);
                lista.add(osc);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return lista;
    }

    private OrdemSupCot popular(ResultSet rs, OrdemSupCot osc) throws SQLException {
        osc.setCodEmpresa(rs.getString("cod_empresa"));
        osc.setCodFornecedor(rs.getString("cod_fornecedor"));
        osc.setCodItem(rs.getString("cod_item"));
        osc.setCodUnidMed(rs.getString("cod_unid_med"));
        osc.setCodUsuario(rs.getString("login"));
        osc.setDatCadastro(rs.getDate("data_cadastro"));
        osc.setDatCotacao(rs.getDate("dat_cotacao"));
        osc.setDatValidadeFim(rs.getDate("DAT_FIM_VALIDADE"));
        osc.setDatValidadeIni(rs.getDate("DAT_INIC_VALIDADE"));
        osc.setHorCadastro(rs.getString("hora_cadastro"));
        osc.setNomFornecedor(rs.getString("nom_fornecedor"));
        osc.setNumCotacao(rs.getInt("num_cotacao"));
        osc.setNumOC(rs.getInt("num_oc"));
        osc.setNumVersao(rs.getInt("num_versao_oc"));
        osc.setPctIPI(rs.getBigDecimal("pct_ipi"));
        osc.setPreUnitBase(rs.getBigDecimal("pre_unit_base"));
        osc.setValICMS(rs.getBigDecimal("val_icms"));
        osc.setVersaoAtual(rs.getString("ies_versao_atual").equals("S"));
        osc.setPreUnitLiquido(rs.getBigDecimal("pre_unit_liquido"));
        osc.setCodCndPgto(rs.getInt("cnd_pgto"));
        osc.setDesCndPgto(rs.getString("des_cnd_pgto"));
        osc.setCodModEmbar(rs.getInt("cod_mod_embar"));

        return osc;
    }
}
