package br.com.alberflex.model.dao;

import static br.com.alberflex.dba.DataBase.getOraclePreparedStatement;
import br.com.alberflex.model.dto.AlbVeiculoDTO;
import java.io.IOException;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.LinkedList;

/* @author gustavo.maia */
public class AlbVeiculoDAO {

    public boolean atualizarKilometragem(int id, Double kmAtual) throws SQLException, IOException, ClassNotFoundException {
        boolean veiculoAlterado = false;

        try {
            String comandoSQL = "UPDATE ALB_VEICULO "
                    + "SET km_atual = ? "
                    + "WHERE id = ?";
            PreparedStatement stmt = getOraclePreparedStatement(comandoSQL);
            stmt.setDouble(1, kmAtual);
            stmt.setInt(2, id);

            int linhaAlterada = stmt.executeUpdate();
            if (linhaAlterada > 0) {
                veiculoAlterado = true;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return veiculoAlterado;
    }

    public boolean editarVeiculo(int id, String placa, String caminhoFoto, Double kmAtual, String modelo) throws SQLException, IOException, ClassNotFoundException {
        boolean veiculoAlterado = false;

        try {
            String comandoSQL = "UPDATE ALB_VEICULO "
                    + "SET placa = ?, "
                    + "caminho_imagem_veiculo = ?, "
                    + "km_atual = ?, "
                    + "modelo = ? "
                    + "WHERE id = ?";
            PreparedStatement stmt = getOraclePreparedStatement(comandoSQL);
            stmt.setString(1, placa.isEmpty() ? null : placa.toUpperCase());
            stmt.setString(2, caminhoFoto);
            stmt.setDouble(3, kmAtual);
            stmt.setString(4, modelo.isEmpty() ? null : modelo.toUpperCase());
            stmt.setInt(5, id);

            int linhaAlterada = stmt.executeUpdate();
            if (linhaAlterada > 0) {
                veiculoAlterado = true;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return veiculoAlterado;
    }

    public boolean cadastrarVeiculo(String placa, String caminhoFoto, Double kmAtual, String modelo) throws SQLException, IOException, ClassNotFoundException {
        boolean veiculoCadastrado = false;

        try {
            String comandoSQL = "INSERT INTO ALB_VEICULO (placa, caminho_imagem_veiculo, km_atual, modelo) "
                    + "VALUES (?, ?, ?, ?)";
            PreparedStatement stmt = getOraclePreparedStatement(comandoSQL);
            stmt.setString(1, placa.isEmpty() ? null : placa.toUpperCase());
            stmt.setString(2, caminhoFoto);
            stmt.setDouble(3, kmAtual);
            stmt.setString(4, modelo.isEmpty() ? null : placa.toUpperCase());

            int linhaInserida = stmt.executeUpdate();
            if (linhaInserida > 0) {
                veiculoCadastrado = true;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return veiculoCadastrado;
    }

    public boolean deletarVeiculo(int identificadorVeiculo) throws SQLException, IOException, ClassNotFoundException {
        boolean veiculoDeletado = false;

        try {
            String comandoSQL = "DELETE FROM ALB_VEICULO WHERE id = ?";

            PreparedStatement stmt = getOraclePreparedStatement(comandoSQL);
            stmt.setInt(1, identificadorVeiculo);

            int linhaDeletada = stmt.executeUpdate();
            if (linhaDeletada > 0) {
                veiculoDeletado = true;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return veiculoDeletado;
    }

    public LinkedList<AlbVeiculoDTO> listarTodosVeiculos() throws SQLException, IOException, ClassNotFoundException {
        LinkedList<AlbVeiculoDTO> listaVeiculos = new LinkedList<>();

        String comandoSQL = "SELECT * FROM ALB_VEICULO";

        try {
            PreparedStatement stmt = getOraclePreparedStatement(comandoSQL);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                AlbVeiculoDTO objRetornoVeiculos = new AlbVeiculoDTO(
                        rs.getInt("id"),
                        rs.getString("placa"),
                        rs.getString("caminho_imagem_veiculo"),
                        rs.getDouble("km_atual"),
                        rs.getString("modelo")
                );
                listaVeiculos.add(objRetornoVeiculos);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return listaVeiculos;
    }

    public AlbVeiculoDTO filtrarVeiculoPelaPlaca(String placaVeiculo)
            throws SQLException, IOException, ClassNotFoundException {
        AlbVeiculoDTO objVeiculo = null;
        String comandoSQL = "SELECT * FROM ALB_VEICULO WHERE PLACA = ?";

        try (PreparedStatement stmt = getOraclePreparedStatement(comandoSQL)) {
            stmt.setString(1, placaVeiculo);

            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    objVeiculo = new AlbVeiculoDTO(
                            rs.getInt("id"),
                            rs.getString("placa"),
                            rs.getString("caminho_imagem_veiculo"),
                            rs.getDouble("km_atual"),
                            rs.getString("modelo")
                    );
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return objVeiculo;
    }

    public AlbVeiculoDTO filtrarVeiculoPeloID(int identificador)
            throws SQLException, IOException, ClassNotFoundException {
        AlbVeiculoDTO objVeiculo = null;
        String comandoSQL = "SELECT * FROM ALB_VEICULO WHERE id = ?";

        try (PreparedStatement stmt = getOraclePreparedStatement(comandoSQL)) {
            stmt.setInt(1, identificador);

            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    objVeiculo = new AlbVeiculoDTO(
                            rs.getInt("id"),
                            rs.getString("placa"),
                            rs.getString("caminho_imagem_veiculo"),
                            rs.getDouble("km_atual"),
                            rs.getString("modelo")
                    );
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return objVeiculo;
    }

    public LinkedList<String> listarPlacasVeiculos()
            throws SQLException, IOException, ClassNotFoundException {
        LinkedList<String> listaPlacas = new LinkedList<>();
        String comandoSQL = "SELECT placa FROM ALB_VEICULO";

        try (PreparedStatement stmt = getOraclePreparedStatement(comandoSQL)) {

            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    listaPlacas.add(rs.getString("placa"));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return listaPlacas;
    }

}
