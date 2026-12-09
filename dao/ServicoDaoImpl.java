package br.com.salonmanager.dao;

import br.com.salonmanager.connection.ConnectionFactory;
import br.com.salonmanager.model.Servico;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ServicoDaoImpl implements ServicoDao {

    @Override
    public void inserir(Servico servico) {

        String sql =
                "INSERT INTO servico " +
                "(descricao, valor) " +
                "VALUES (?, ?)";

        try (
                Connection conn = ConnectionFactory.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)
        ) {

            stmt.setString(1, servico.getDescricao());
            stmt.setBigDecimal(2, servico.getValor());

            stmt.executeUpdate();

            System.out.println("Serviço cadastrado com sucesso.");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void atualizar(Servico servico) {

        String sql =
                "UPDATE servico " +
                "SET descricao = ?, valor = ? " +
                "WHERE id = ?";

        try (
                Connection conn = ConnectionFactory.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)
        ) {

            stmt.setString(1, servico.getDescricao());
            stmt.setBigDecimal(2, servico.getValor());
            stmt.setInt(3, servico.getId());

            stmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void excluir(Integer id) {

        String sql =
                "DELETE FROM servico WHERE id = ?";

        try (
                Connection conn = ConnectionFactory.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)
        ) {

            stmt.setInt(1, id);

            stmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public Servico buscarPorId(Integer id) {

        String sql =
                "SELECT * FROM servico WHERE id = ?";

        try (
                Connection conn = ConnectionFactory.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)
        ) {

            stmt.setInt(1, id);

            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {

                return new Servico(
                        rs.getInt("id"),
                        rs.getString("descricao"),
                        rs.getBigDecimal("valor")
                );
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }

    @Override
    public List<Servico> listar() {

        List<Servico> servicos = new ArrayList<>();

        String sql = "SELECT * FROM servico";

        try (
                Connection conn = ConnectionFactory.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql);
                ResultSet rs = stmt.executeQuery()
        ) {

            while (rs.next()) {

                servicos.add(
                        new Servico(
                                rs.getInt("id"),
                                rs.getString("descricao"),
                                rs.getBigDecimal("valor")
                        )
                );
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return servicos;
    }
}