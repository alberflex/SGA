package br.com.alberflex.model.dao;

import br.com.alberflex.dba.DataBase;
import br.com.alberflex.model.dto.MotNovVerPed;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class MotNovVerPedDAO {

    public MotNovVerPed getMotivo(String codEmpresa, int numPedido, int numVersao) {

        MotNovVerPed motivo = new MotNovVerPed();

        try {

            String sql = "select a.*, m.des_motivo "
                    + "from mot_nov_ver_ped a, mot_alter_pedido m "
                    + "where a.cod_empresa = m.cod_empresa "
                    + "and a.cod_motivo = m.cod_motivo "
                    + "and a.cod_empresa = ? "
                    + "and a.num_pedido = ? "
                    + "and a.num_versao = ? ";

            PreparedStatement pmst = DataBase.getOraclePreparedStatement(sql);
            pmst.setString(1, codEmpresa);
            pmst.setInt(2, numPedido);
            pmst.setInt(3, numVersao);
            
            ResultSet rs = pmst.executeQuery();
            
            if ( rs.next() ) {
                motivo.setCodEmpresa(rs.getString("cod_empresa"));
                motivo.setCodMotivo(rs.getString("cod_motivo"));
                motivo.setDenMotivo(rs.getString("des_motivo"));
                motivo.setNumPedido(rs.getInt("num_pedido"));
                motivo.setNumVersao(rs.getInt("num_versao"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }


        return motivo;
    }
}
