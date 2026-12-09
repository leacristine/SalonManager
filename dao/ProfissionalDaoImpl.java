package br.com.salonmanager.dao;

import br.com.salonmanager.connection.ConnectionFactory;
import br.com.salonmanager.model.Profissional;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ProfissionalDaoImpl implements ProfissionalDao {

    @Override
    public void inserir(Profissional profissional) {

        String sql = """
                INSERT INTO profissional
                (nome, telefone, email, especialidade)
                VALUES (?, ?, ?, ?)
                """;

        try (
                Connection conn = ConnectionFactory.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)
        ) {

            stmt.setString(1, profissional.getNome());
            stmt.setString(2, profissional.getTelefone());
            stmt.setString(3, profissional.getEmail());
            stmt.setString(4, profissional.getEspecialidade());

            stmt.executeUpdate();

            System.out.println("Profissional cadastrado com sucesso.");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void atualizar(Profissional profissional) {

        String sql = """
                UPDATE profissional
                   SET nome = ?,
                       telefone = ?,
                       email = ?,
                       especialidade = ?
                 WHERE id = ?
                """;

        try (
                Connection conn = ConnectionFactory.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)
        ) {

            stmt.setString(1, profissional.getNome());
            stmt.setString(2, profissional.getTelefone());
            stmt.setString(3, profissional.getEmail());
            stmt.setString(4, profissional.getEspecialidade());
            stmt.setInt(5, profissional.getId());

            stmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void excluir(Integer id) {

        String sql = "DELETE FROM profissional WHERE id = ?";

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
    public Profissional buscarPorId(Integer id) {

        String sql = "SELECT * FROM profissional WHERE id = ?";

        try (
                Connection conn = ConnectionFactory.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)
        ) {

            stmt.setInt(1, id);

            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {

                return new Profissional(
                        rs.getInt("id"),
                        rs.getString("nome"),
                        rs.getString("telefone"),
                        rs.getString("email"),
                        rs.getString("especialidade")
                );
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }

    @Override
    public List<Profissional> listar() {

        List<Profissional> profissionais = new ArrayList<>();

        String sql = "SELECT * FROM profissional";

        try (
                Connection conn = ConnectionFactory.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql);
                ResultSet rs = stmt.executeQuery()
        ) {

            while (rs.next()) {

                profissionais.add(
                        new Profissional(
                                rs.getInt("id"),
                                rs.getString("nome"),
                                rs.getString("telefone"),
                                rs.getString("email"),
                                rs.getString("especialidade")
                        )
                );
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return profissionais;
    }
}