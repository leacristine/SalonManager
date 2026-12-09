package br.com.salonmanager.dao;

import br.com.salonmanager.connection.ConnectionFactory;
import br.com.salonmanager.model.Agendamento;
import br.com.salonmanager.model.StatusAgendamento;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AgendamentoDaoImpl implements AgendamentoDao {

    @Override
    public void inserir(Agendamento agendamento) {

        String sql =
                "INSERT INTO agendamento " +
                "(cliente_id, profissional_id, data_hora, status) " +
                "VALUES (?, ?, ?, ?)";

        try (
                Connection conn = ConnectionFactory.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)
        ) {

            stmt.setInt(1, agendamento.getCliente().getId());
            stmt.setInt(2, agendamento.getProfissional().getId());
            stmt.setTimestamp(3,
                    Timestamp.valueOf(agendamento.getDataHora()));
            stmt.setString(4,
                    agendamento.getStatus().name());

            stmt.executeUpdate();

            System.out.println("Agendamento cadastrado com sucesso.");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void atualizar(Agendamento agendamento) {
        // Implementar depois
    }

    @Override
    public void excluir(Integer id) {
        // Implementar depois
    }

    @Override
    public Agendamento buscarPorId(Integer id) {
        return null;
    }

    @Override
    public List<Agendamento> listar() {
        return new ArrayList<>();
    }
}