package br.com.alberflex.model.dao;

import br.com.alberflex.dba.DataBase;
import br.com.alberflex.model.dto.ParametrosSga;
import java.io.IOException;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 *
 * @author cmestre
 */
public class ParametrosSgaDAO extends DataBase {

    public ParametrosSgaDAO() throws SQLException {
    }

    /**
     * O método retorna os parâmetros do sistema.
     *
     * @author Vinicius Serpa
     * @since 13/11/2008
     * @update 06/09/2019
     * @version 3
     * @return Retorna um objeto ParâmetroSga
     */
    public ParametrosSga getParametros(String codEmpresa) throws SQLException, ClassNotFoundException, IOException, Exception {
        String sql =
                " SELECT   dat_pcp_fechado, "
                + "          dat_carreg_program, "
                + "          to_char(dat_limite_montagem, 'dd/mm/yyyy') dat_limite_montagem, "
                + "          prz_entrega_minimo, "
                + "          prz_entrega_minimo_especial, "
                + "          qtd_lim_estof_semana, "
                + "          vr_lim_carreg_diario, "
                + "          qtd_ped_lim_carreg_diario, "
                + "          variacao_entrega, "
                + "          manutencao,"
                + "          perc_dif_tolera_receb "
                + " FROM     logix.alb_sga_parametros "
                + " where   cod_empresa = ? ";

        PreparedStatement stmt = null;
        ResultSet rs = null;
        ParametrosSga param;
        try {

            stmt = getOraclePreparedStatement(sql);
            stmt.setString(1, codEmpresa);
            rs = stmt.executeQuery();
            param = new ParametrosSga();
            while (rs.next()) {
                param.setDatPcpFechado(rs.getString("dat_pcp_fechado"));
                param.setDatCarregProgram(rs.getString("dat_carreg_program"));
                param.setDatLimiteMontagem(rs.getString("dat_limite_montagem"));
                param.setPrzEntregaMinimo(rs.getInt("prz_entrega_minimo"));
                param.setPrzEntregaMinimoEsp(rs.getInt("prz_entrega_minimo_especial"));
                param.setQtdLimEstofSemana(rs.getInt("qtd_lim_estof_semana"));
                param.setVrLimCarregDiario(rs.getBigDecimal("vr_lim_carreg_diario"));
                param.setQtdPrLimCarregDiario(rs.getInt("qtd_ped_lim_carreg_diario"));
                param.setVariacaoEntrega(rs.getInt("variacao_entrega"));
                param.setManutencao(rs.getString("manutencao"));
                param.setPercDifToleraReceb(rs.getBigDecimal("perc_dif_tolera_receb"));
            }

            rs.close();
            stmt.close();
        } catch (Exception e) {
            rs.close();
            stmt.close();
            throw new Exception(e.toString());
        }

        return param;
    }
}
