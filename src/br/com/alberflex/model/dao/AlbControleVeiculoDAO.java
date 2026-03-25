package br.com.alberflex.model.dao;

import static br.com.alberflex.dba.DataBase.getOraclePreparedStatement;
import br.com.alberflex.model.dto.AlbControleVeiculosDTO;
import java.io.IOException;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

/* @author gustavo.maia */
public class AlbControleVeiculoDAO {

    public boolean editarRegistroVeiculo(
            int id,
            String placa,
            String horario_saida,
            String data_solicitacao,
            String data_chegada,
            String horario_chegada,
            Double kmInicial,
            Double kmFinal,
            String nomeResponsavelLiberacao,
            String nomeResponsavelVeiculo,
            String localizacao,
            String destino, String nomeResponsavelAutorizacao, String nomeResponsavelRecebimento)
            throws SQLException, IOException, ClassNotFoundException {

        boolean veiculoAlterado = false;

        try {
            String comandoSQL = "UPDATE ALB_CONTROLE_VEICULO "
                    + "SET placa = ?, "
                    + "horario_saida = ?, "
                    + "data_solicitacao = ?, "
                    + "data_chegada = ?, "
                    + "horario_chegada = ?, "
                    + "km_inicial_veiculo = ?, "
                    + "km_final_veiculo = ?, "
                    + "nome_responsavel_liberacao = ?, "
                    + "nome_responsavel_veiculo = ?, "
                    + "localizacao = ?, "
                    + "destino = ?, "
                    + "nome_responsavel_autorizacao = ?,"
                    + "nome_responsavel_recebimento = ?"
                    + "WHERE id = ?";

            PreparedStatement stmt = getOraclePreparedStatement(comandoSQL);
            stmt.setString(1, placa);
            stmt.setString(2, horario_saida);
            stmt.setString(3, data_solicitacao);
            stmt.setString(4, data_chegada);
            stmt.setString(5, horario_chegada);
            stmt.setDouble(6, kmInicial);
            stmt.setDouble(7, kmFinal);
            stmt.setString(8, nomeResponsavelLiberacao.isEmpty() ? null : nomeResponsavelLiberacao.toUpperCase());
            stmt.setString(9, nomeResponsavelVeiculo.isEmpty() ? null : nomeResponsavelVeiculo.toUpperCase());
            stmt.setString(10, localizacao.isEmpty() ? null : localizacao.toUpperCase());
            stmt.setString(11, destino.isEmpty() ? null : destino.toUpperCase());
            stmt.setString(12, nomeResponsavelAutorizacao.isEmpty() ? null : nomeResponsavelAutorizacao.toUpperCase());
            stmt.setString(13, nomeResponsavelRecebimento.isEmpty() ? null : nomeResponsavelRecebimento.toUpperCase());
            stmt.setInt(14, id);

            int linhaAlterada = stmt.executeUpdate();
            if (linhaAlterada > 0) {
                veiculoAlterado = true;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return veiculoAlterado;
    }

    public boolean cadastrarRegistroVeiculo(
            String placa,
            String data_solicitacao,
            String horario_saida,
            Double km_inicial_veiculo,
            String nomeResposavelVeiculo,
            String nomeResposavelLiberacao,
            String localizacao, String responsavelVeiculo,
            String destino
    ) throws SQLException, IOException, ClassNotFoundException {
        boolean veiculoCadastrado = false;

        try {
            String comandoSQL = "INSERT INTO ALB_CONTROLE_VEICULO ("
                    + "placa, "
                    + "data_solicitacao, "
                    + "horario_saida, "
                    + "km_inicial_veiculo,"
                    + "nome_responsavel_veiculo,"
                    + "nome_responsavel_liberacao,"
                    + "localizacao, destino, nome_responsavel_autorizacao) "
                    + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
            PreparedStatement stmt = getOraclePreparedStatement(comandoSQL);
            stmt.setString(1, placa.isEmpty() ? null : placa.toUpperCase());
            stmt.setString(2, data_solicitacao);
            stmt.setString(3, horario_saida);
            stmt.setDouble(4, km_inicial_veiculo);
            stmt.setString(5, nomeResposavelVeiculo.isEmpty() ? null : nomeResposavelVeiculo.toUpperCase());
            stmt.setString(6, nomeResposavelLiberacao.isEmpty() ? null : nomeResposavelLiberacao.toUpperCase());
            stmt.setString(7, localizacao.isEmpty() ? null : localizacao.toUpperCase());
            stmt.setString(8, destino.isEmpty() ? null : destino.toUpperCase());
            stmt.setString(9, responsavelVeiculo.isEmpty() ? null : responsavelVeiculo.toUpperCase());

            int linhaInserida = stmt.executeUpdate();
            if (linhaInserida > 0) {
                veiculoCadastrado = true;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return veiculoCadastrado;
    }

    public LinkedList<AlbControleVeiculosDTO> filtraRegistroVeiculos(String placaVeiculo, String dataEntrada, boolean veiculosReservados) throws ClassNotFoundException, IOException {
        LinkedList<AlbControleVeiculosDTO> listaDeRecebimento = new LinkedList<>();
        AlbControleVeiculosDTO objRetornoVeiculos = null;
        StringBuilder comandoSQL = new StringBuilder("SELECT * FROM ALB_CONTROLE_VEICULO");
        List<String> filtros = new ArrayList<>();

        if (veiculosReservados) {
            filtros.add("data_chegada IS NULL");
        } else {
            if (placaVeiculo != null && !placaVeiculo.trim().isEmpty()) {
                filtros.add("PLACA = ?");
            }
            if (dataEntrada != null && !dataEntrada.trim().isEmpty() && !dataEntrada.equals("__/__/____")) {
                filtros.add("data_chegada = ?");
            }
        }

        if (!filtros.isEmpty()) {
            comandoSQL.append(" WHERE ").append(String.join(" AND ", filtros));
        }

        try (PreparedStatement stmt = getOraclePreparedStatement(comandoSQL.toString())) {
            int paramIndex = 1;

            if (!veiculosReservados) {
                if (placaVeiculo != null && !placaVeiculo.trim().isEmpty()) {
                    stmt.setString(paramIndex++, placaVeiculo);
                }
                if (dataEntrada != null && !dataEntrada.trim().isEmpty() && !dataEntrada.equals("__/__/____")) {
                    stmt.setString(paramIndex++, dataEntrada);
                }
            }
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    objRetornoVeiculos = new AlbControleVeiculosDTO(
                            rs.getInt("id"),
                            rs.getString("placa"),
                            rs.getString("destino"),
                            rs.getString("data_solicitacao"),
                            rs.getString("horario_saida"),
                            rs.getDouble("km_inicial_veiculo"),
                            rs.getString("data_chegada"),
                            rs.getString("horario_chegada"),
                            rs.getDouble("km_final_veiculo"),
                            rs.getString("nome_responsavel_liberacao"),
                            rs.getString("nome_responsavel_veiculo"),
                            rs.getString("localizacao"),
                            rs.getString("nome_responsavel_autorizacao"),
                            rs.getString("nome_responsavel_recebimento")
                    );
                    listaDeRecebimento.add(objRetornoVeiculos);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return listaDeRecebimento;
    }

    public boolean deletarControleVeiculo(int identificadorVeiculo) throws SQLException, IOException, ClassNotFoundException {
        boolean recebimentoDeletado = false;

        try {
            String comandoSQL = "DELETE FROM ALB_CONTROLE_VEICULO WHERE id = ?";

            PreparedStatement stmt = getOraclePreparedStatement(comandoSQL);
            stmt.setInt(1, identificadorVeiculo);

            int linhaDeletada = stmt.executeUpdate();
            if (linhaDeletada > 0) {
                recebimentoDeletado = true;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return recebimentoDeletado;
    }

    public LinkedList<AlbControleVeiculosDTO> listarTodosRegistrosVeiculos() throws SQLException, IOException, ClassNotFoundException {
        LinkedList<AlbControleVeiculosDTO> listaDeRecebimento = new LinkedList<>();
        AlbControleVeiculosDTO objRetornoVeiculos = null;

        try {
            String comandoSQL = "SELECT * FROM ALB_CONTROLE_VEICULO ORDER BY data_chegada, horario_chegada DESC";

            PreparedStatement stmt = getOraclePreparedStatement(comandoSQL);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                objRetornoVeiculos = new AlbControleVeiculosDTO(
                        rs.getInt("id"),
                        rs.getString("placa"),
                        rs.getString("destino"),
                        rs.getString("data_solicitacao"),
                        rs.getString("horario_saida"),
                        rs.getDouble("km_inicial_veiculo"),
                        rs.getString("data_chegada"),
                        rs.getString("horario_chegada"),
                        rs.getDouble("km_final_veiculo"),
                        rs.getString("nome_responsavel_liberacao"),
                        rs.getString("nome_responsavel_veiculo"),
                        rs.getString("localizacao"),
                        rs.getString("nome_responsavel_autorizacao"),
                        rs.getString("nome_responsavel_recebimento")
                );

                listaDeRecebimento.add(objRetornoVeiculos);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return listaDeRecebimento;
    }

    public AlbControleVeiculosDTO filtrarVeiculoPeloID(int identificador)
            throws SQLException, IOException, ClassNotFoundException {
        AlbControleVeiculosDTO objRetornoVeiculos = null;
        String comandoSQL = "SELECT \n"
                + "  cv.id, \n"
                + "  cv.placa, \n"
                + "  cv.destino, \n"
                + "  cv.data_solicitacao, \n"
                + "  cv.horario_saida, \n"
                + "  cv.km_inicial_veiculo, \n"
                + "  cv.data_chegada, \n"
                + "  cv.horario_chegada, \n"
                + "  cv.km_final_veiculo, \n"
                + "  cv.nome_responsavel_liberacao, \n"
                + "  cv.nome_responsavel_veiculo, \n"
                + "  cv.localizacao,\n"
                + "  cv.nome_responsavel_autorizacao, \n"
                + "  cv.nome_responsavel_recebimento, \n"
                + "  vc.caminho_imagem_veiculo \n"
                + "  FROM alb_controle_veiculo cv\n"
                + "  INNER JOIN alb_veiculo vc ON cv.placa = vc.placa WHERE cv.id = ?";

        try (PreparedStatement stmt = getOraclePreparedStatement(comandoSQL)) {
            stmt.setInt(1, identificador);

            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    objRetornoVeiculos = new AlbControleVeiculosDTO(
                            rs.getInt("id"),
                            rs.getString("placa"),
                            rs.getString("destino"),
                            rs.getString("data_solicitacao"),
                            rs.getString("horario_saida"),
                            rs.getDouble("km_inicial_veiculo"),
                            rs.getString("data_chegada"),
                            rs.getString("horario_chegada"),
                            rs.getDouble("km_final_veiculo"),
                            rs.getString("nome_responsavel_liberacao"),
                            rs.getString("nome_responsavel_veiculo"),
                            rs.getString("localizacao"),
                            rs.getString("nome_responsavel_autorizacao"),
                            rs.getString("nome_responsavel_recebimento")
                    );
                    objRetornoVeiculos.setCaminhoImagem(rs.getString("caminho_imagem_veiculo"));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return objRetornoVeiculos;
    }

}
