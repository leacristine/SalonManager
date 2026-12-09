package br.com.salonmanager.dao;

import br.com.salonmanager.connection.ConnectionFactory;
import br.com.salonmanager.exception.NegocioException;
import br.com.salonmanager.model.Cliente;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ClienteDaoImpl implements ClienteDao {

    @Override
    public void inserir(Cliente cliente) {

        String sql = """
                INSERT INTO cliente
                (nome, telefone, email, observacao)
                VALUES (?, ?, ?, ?)
                """;

        try (
                Connection conn = ConnectionFactory.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)
        ) {

            stmt.setString(1, cliente.getNome());
            stmt.setString(2, cliente.getTelefone());
            stmt.setString(3, cliente.getEmail());
            stmt.setString(4, cliente.getObservacao());

            stmt.executeUpdate();

            System.out.println("Cliente cadastrado com sucesso.");

        } catch (SQLException e) {

            throw new NegocioException(
                    "Erro ao cadastrar cliente."
            );
        }
    }

    @Override
    public void atualizar(Cliente cliente) {

        String sql = """
                UPDATE cliente
                SET nome = ?,
                    telefone = ?,
                    email = ?,
                    observacao = ?
                WHERE id = ?
                """;

        try (
                Connection conn = ConnectionFactory.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)
        ) {

            stmt.setString(1, cliente.getNome());
            stmt.setString(2, cliente.getTelefone());
            stmt.setString(3, cliente.getEmail());
            stmt.setString(4, cliente.getObservacao());
            stmt.setInt(5, cliente.getId());

            stmt.executeUpdate();

        } catch (SQLException e) {

            throw new NegocioException(
                    "Erro ao atualizar cliente."
            );
        }
    }

    @Override
    public void excluir(Integer id) {

        String sql = "DELETE FROM cliente WHERE id = ?";

        try (
                Connection conn = ConnectionFactory.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)
        ) {

            stmt.setInt(1, id);

            stmt.executeUpdate();

        } catch (SQLException e) {

            throw new NegocioException(
                    "Erro ao excluir cliente."
            );
        }
    }

    @Override
    public Cliente buscarPorId(Integer id) {

        String sql = "SELECT * FROM cliente WHERE id = ?";

        try (
                Connection conn = ConnectionFactory.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)
        ) {

            stmt.setInt(1, id);

            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {

                return new Cliente(
                        rs.getInt("id"),
                        rs.getString("nome"),
                        rs.getString("telefone"),
                        rs.getString("email"),
                        rs.getString("observacao")
                );
            }

        } catch (SQLException e) {

            throw new NegocioException(
                    "Erro ao buscar cliente."
            );
        }

        return null;
    }

    @Override
    public List<Cliente> listar() {

        List<Cliente> clientes = new ArrayList<>();

        String sql = "SELECT * FROM cliente";

        try (
                Connection conn = ConnectionFactory.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql);
                ResultSet rs = stmt.executeQuery()
        ) {

            while (rs.next()) {

                clientes.add(
                        new Cliente(
                                rs.getInt("id"),
                                rs.getString("nome"),
                                rs.getString("telefone"),
                                rs.getString("email"),
                                rs.getString("observacao")
                        )
                );
            }

        } catch (SQLException e) {

            throw new NegocioException(
                    "Erro ao listar clientes."
            );
        }

        return clientes;
    }
}
