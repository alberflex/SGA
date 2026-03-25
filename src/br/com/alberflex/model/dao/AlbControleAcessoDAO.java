package br.com.alberflex.model.dao;

import static br.com.alberflex.dba.DataBase.getOraclePreparedStatement;
import br.com.alberflex.model.dto.AlbPessoalDTO;
import br.com.alberflex.model.dto.AlbControleAcessoDTO;
import java.io.IOException;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

/* @author gustavo.maia */
public class AlbControleAcessoDAO {

    public boolean registrarEntrada(
            String dataEntrada, String horaEntrada, String nomeVisitante,
            String CPF, String empresa,
            String placa, String destino, String nomeResponsavel,
            String caminhoDaFoto, String tipoPlaca, String numeroCartao, String nomePorteiro, String nomePorteiroSaida
    )
            throws SQLException, IOException, ClassNotFoundException {
        boolean recebimentoInserido = false;

        try {
            String comandoSQL = "INSERT INTO ALB_CONTROLE_ACESSO "
                    + "(data_entrada, hora_entrada, nome, "
                    + "cpf, empresa, "
                    + "placa, destino, nome_responsavel, "
                    + "caminho_foto_visitante, tipo_placa, numero_cartao, nome_porteiro_entrada, nome_porteiro_saida) "
                    + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

            PreparedStatement stmt = getOraclePreparedStatement(comandoSQL);
            stmt.setString(1, dataEntrada);
            stmt.setString(2, horaEntrada);
            stmt.setString(3, nomeVisitante.isEmpty() ? null : nomeVisitante.toUpperCase());
            stmt.setString(4, CPF);
            stmt.setString(5, empresa.isEmpty() ? null : empresa.toUpperCase());
            stmt.setString(6, placa.isEmpty() ? null : placa.toUpperCase());
            stmt.setString(7, destino.isEmpty() ? null : destino.toUpperCase());
            stmt.setString(8, nomeResponsavel);
            stmt.setString(9, caminhoDaFoto);
            stmt.setString(10, tipoPlaca);
            stmt.setString(11, numeroCartao);
            stmt.setString(12, nomePorteiro);
            stmt.setString(13, nomePorteiroSaida);

            int linhaInserida = stmt.executeUpdate();
            if (linhaInserida > 0) {
                recebimentoInserido = true;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return recebimentoInserido;
    }

    public boolean deletarAcesso(int identificadorRecebimento) throws SQLException, IOException, ClassNotFoundException {
        boolean recebimentoDeletado = false;

        try {
            String comandoSQL = "DELETE FROM ALB_CONTROLE_ACESSO WHERE id = ?";

            PreparedStatement stmt = getOraclePreparedStatement(comandoSQL);
            stmt.setInt(1, identificadorRecebimento);

            int linhaDeletada = stmt.executeUpdate();
            if (linhaDeletada > 0) {
                recebimentoDeletado = true;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return recebimentoDeletado;
    }

    public LinkedList<AlbControleAcessoDTO> filtrarAcesso(String nomeVisitante, String dataEntrada, boolean visitantesPresentes)
            throws SQLException, IOException, ClassNotFoundException {
        LinkedList<AlbControleAcessoDTO> listaDeRecebimentoFiltrado = new LinkedList<>();
        List<String> filtros = new ArrayList<>();
        StringBuilder comandoSQL = new StringBuilder("SELECT * FROM ALB_CONTROLE_ACESSO");
        
        if (visitantesPresentes) {
            filtros.add("data_saida IS NULL");
        } else {
            if (nomeVisitante != null && !nomeVisitante.trim().isEmpty()) {
                filtros.add("UPPER(nome) LIKE ?");
            }
            if (dataEntrada != null && !dataEntrada.trim().isEmpty() && !dataEntrada.equals("__/__/____")) {
                filtros.add("data_entrada = ?");
            }
        }

        if (!filtros.isEmpty()) {
            comandoSQL.append(" WHERE ").append(String.join(" AND ", filtros));
        }

        try (PreparedStatement stmt = getOraclePreparedStatement(comandoSQL.toString())) {
            int paramIndex = 1;
            if (!visitantesPresentes) {
                if (nomeVisitante != null && !nomeVisitante.trim().isEmpty()) {
                    stmt.setString(paramIndex++, "%" + nomeVisitante.toUpperCase() + "%");
                }
                if (dataEntrada != null && !dataEntrada.trim().isEmpty() && !dataEntrada.equals("__/__/____")) {
                    stmt.setString(paramIndex++, dataEntrada);
                }
            }
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    AlbControleAcessoDTO obj = new AlbControleAcessoDTO(
                            rs.getInt("id"),
                            rs.getString("data_entrada"),
                            rs.getString("hora_entrada"),
                            rs.getString("data_saida"),
                            rs.getString("hora_saida"),
                            rs.getString("nome"),
                            rs.getString("cpf"),
                            rs.getString("empresa"),
                            rs.getString("placa"),
                            rs.getString("destino"),
                            rs.getString("nome_responsavel"),
                            rs.getString("caminho_foto_visitante"),
                            rs.getString("tipo_placa"),
                            rs.getString("numero_cartao"),
                            rs.getString("rg"),
                            rs.getString("nome_porteiro_entrada"),
                            rs.getString("nome_porteiro_saida")
                    );
                    listaDeRecebimentoFiltrado.add(obj);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return listaDeRecebimentoFiltrado;
    }

    public LinkedList<AlbControleAcessoDTO> listarTodosAcessos() throws SQLException, IOException, ClassNotFoundException {
        LinkedList<AlbControleAcessoDTO> listaDeRecebimento = new LinkedList<>();
        AlbControleAcessoDTO objRetornoRecebimento = null;

        try {
            String comandoSQL = "SELECT * FROM ALB_CONTROLE_ACESSO ORDER BY data_entrada, hora_entrada DESC";

            PreparedStatement stmt = getOraclePreparedStatement(comandoSQL);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                objRetornoRecebimento = new AlbControleAcessoDTO(
                        rs.getInt("id"),
                        rs.getString("data_entrada"),
                        rs.getString("hora_entrada"),
                        rs.getString("data_saida"),
                        rs.getString("hora_saida"),
                        rs.getString("nome"),
                        rs.getString("cpf"),
                        rs.getString("empresa"),
                        rs.getString("placa"),
                        rs.getString("destino"),
                        rs.getString("nome_responsavel"),
                        rs.getString("caminho_foto_visitante"),
                        rs.getString("tipo_placa"),
                        rs.getString("numero_cartao"),
                        rs.getString("rg"),
                        rs.getString("nome_porteiro_entrada"),
                        rs.getString("nome_porteiro_saida")
                );

                listaDeRecebimento.add(objRetornoRecebimento);

            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return listaDeRecebimento;
    }

    public boolean alterarAcesso(int identificador,
            String dataEntrada, String horaEntrada,
            String dataSaida, String horaSaida,
            String nomeVisitante, String CPF, String empresa,
            String placa, String destino, String nomeResponsavel,
            String caminhoDaFoto, String tipoPlaca, String numeroCartao, String porteiroSaida)
            throws SQLException, IOException, ClassNotFoundException {

        boolean recebimentoAlterado = false;
        try {
            String comandoSQL = "UPDATE ALB_CONTROLE_ACESSO SET "
                    + "data_entrada = ?, "
                    + "hora_entrada = ?, "
                    + "data_saida = ?, "
                    + "hora_saida = ?, "
                    + "nome = ?, "
                    + "cpf = ?, "
                    + "empresa = ?, "
                    + "placa = ?, "
                    + "destino = ?, "
                    + "nome_responsavel = ?, "
                    + "caminho_foto_visitante = ?, "
                    + "tipo_placa = ?, "
                    + "numero_cartao = ?, "
                    + "nome_porteiro_saida = ? "
                    + "WHERE id = ?";

            PreparedStatement stmt = getOraclePreparedStatement(comandoSQL);

            stmt.setString(1, dataEntrada);
            stmt.setString(2, horaEntrada);
            stmt.setString(3, dataSaida);
            stmt.setString(4, horaSaida);
            stmt.setString(5, nomeVisitante.isEmpty() ? null : nomeVisitante.toUpperCase());
            stmt.setString(6, CPF);
            stmt.setString(7, empresa.isEmpty() ? null : empresa.toUpperCase());
            stmt.setString(8, placa.isEmpty() ? null : placa.toUpperCase());
            stmt.setString(9, destino.isEmpty() ? null : destino.toUpperCase());
            stmt.setString(10, nomeResponsavel);
            stmt.setString(11, caminhoDaFoto);
            stmt.setString(12, tipoPlaca);
            stmt.setString(13, numeroCartao);
            stmt.setString(14, porteiroSaida);
            stmt.setInt(15, identificador);

            int linhasAlteradas = stmt.executeUpdate();
            if (linhasAlteradas > 0) {
                recebimentoAlterado = true;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return recebimentoAlterado;
    }

    public LinkedList<AlbPessoalDTO> listarFuncionarioPeloNome(String nomeFuncionario) throws IOException, ClassNotFoundException {
        LinkedList<AlbPessoalDTO> listaDeFuncionarios = new LinkedList<>();

        String comandoSQL = "SELECT * FROM ALB_PESSOAL WHERE UPPER(NOME) LIKE ?";

        try (PreparedStatement stmt = getOraclePreparedStatement(comandoSQL)) {

            stmt.setString(1, "%" + nomeFuncionario.toUpperCase() + "%");
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    AlbPessoalDTO objRetornoNoPessoal = new AlbPessoalDTO(
                            rs.getInt("chapa"),
                            rs.getString("nome")
                    );

                    listaDeFuncionarios.add(objRetornoNoPessoal);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
            throw new IOException("Erro ao acessar o banco de dados", e);
        }

        return listaDeFuncionarios;
    }

    public AlbControleAcessoDTO filtarAcessoPeloID(int identificador) throws IOException, ClassNotFoundException {
        AlbControleAcessoDTO controleAcesso = null;

        try {
            String comandoSQL = "SELECT * FROM ALB_CONTROLE_ACESSO WHERE id = ?";

            PreparedStatement stmt = getOraclePreparedStatement(comandoSQL);
            stmt.setInt(1, identificador);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                controleAcesso = new AlbControleAcessoDTO(
                        rs.getInt("id"),
                        rs.getString("data_entrada"),
                        rs.getString("hora_entrada"),
                        rs.getString("data_saida"),
                        rs.getString("hora_saida"),
                        rs.getString("nome"),
                        rs.getString("cpf"),
                        rs.getString("empresa"),
                        rs.getString("placa"),
                        rs.getString("destino"),
                        rs.getString("nome_responsavel"),
                        rs.getString("caminho_foto_visitante"),
                        rs.getString("tipo_placa"),
                        rs.getString("numero_cartao"),
                        rs.getString("rg"),
                        rs.getString("nome_porteiro_entrada"),
                        rs.getString("nome_porteiro_saida")
                );
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return controleAcesso;
    }

    public LinkedList<AlbPessoalDTO> listarPessoal() throws IOException, ClassNotFoundException {
        LinkedList<AlbPessoalDTO> listaDeFuncionarios = new LinkedList<>();

        String comandoSQL = "SELECT * FROM ALB_PESSOAL";

        try (PreparedStatement stmt = getOraclePreparedStatement(comandoSQL)) {
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    AlbPessoalDTO objRetornoNoPessoal = new AlbPessoalDTO(
                            rs.getInt("chapa"),
                            rs.getString("nome")
                    );
                    listaDeFuncionarios.add(objRetornoNoPessoal);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
            throw new IOException("Erro ao acessar o banco de dados", e);
        }

        return listaDeFuncionarios;
    }

    public AlbControleAcessoDTO filtrarAcessoPorCPF(String CPF)
            throws SQLException, IOException, ClassNotFoundException {
        AlbControleAcessoDTO objControleAcesso = null;

        String comandoSQL = "SELECT * FROM ALB_CONTROLE_ACESSO WHERE CPF = ?";

        try {
            PreparedStatement stmt = getOraclePreparedStatement(comandoSQL);
            stmt.setString(1, CPF);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                objControleAcesso = new AlbControleAcessoDTO(
                        rs.getInt("id"),
                        rs.getString("data_entrada"),
                        rs.getString("hora_entrada"),
                        rs.getString("data_saida"),
                        rs.getString("hora_saida"),
                        rs.getString("nome"),
                        rs.getString("cpf"),
                        rs.getString("empresa"),
                        rs.getString("placa"),
                        rs.getString("destino"),
                        rs.getString("nome_responsavel"),
                        rs.getString("caminho_foto_visitante"),
                        rs.getString("tipo_placa"),
                        rs.getString("numero_cartao"),
                        rs.getString("rg"),
                        rs.getString("nome_porteiro_entrada"),
                        rs.getString("nome_porteiro_saida")
                );

            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return objControleAcesso;
    }

    public AlbControleAcessoDTO filtrarAcessoPorCartao(int numeroCartao)
            throws SQLException, IOException, ClassNotFoundException {
        AlbControleAcessoDTO objControleAcesso = null;

        String comandoSQL = "SELECT * FROM ALB_CONTROLE_ACESSO WHERE numero_cartao = ? AND hora_saida IS NULL AND data_saida IS NULL";

        try {
            PreparedStatement stmt = getOraclePreparedStatement(comandoSQL);
            stmt.setInt(1, numeroCartao);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                objControleAcesso = new AlbControleAcessoDTO(
                        rs.getInt("id"),
                        rs.getString("data_entrada"),
                        rs.getString("hora_entrada"),
                        rs.getString("data_saida"),
                        rs.getString("hora_saida"),
                        rs.getString("nome"),
                        rs.getString("cpf"),
                        rs.getString("empresa"),
                        rs.getString("placa"),
                        rs.getString("destino"),
                        rs.getString("nome_responsavel"),
                        rs.getString("caminho_foto_visitante"),
                        rs.getString("tipo_placa"),
                        rs.getString("numero_cartao"),
                        rs.getString("rg"),
                        rs.getString("nome_porteiro_entrada"),
                        rs.getString("nome_porteiro_saida")
                );

            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return objControleAcesso;
    }
}
