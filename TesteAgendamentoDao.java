package br.com.salonmanager;

import br.com.salonmanager.dao.AgendamentoDao;
import br.com.salonmanager.dao.AgendamentoDaoImpl;
import br.com.salonmanager.model.*;

import java.time.LocalDateTime;

public class TesteAgendamentoDao {

    public static void main(String[] args) {

        Cliente cliente = new Cliente();
        cliente.setId(1);

        Profissional profissional = new Profissional();
        profissional.setId(1);

        Agendamento agendamento = new Agendamento();

        agendamento.setCliente(cliente);
        agendamento.setProfissional(profissional);
        agendamento.setDataHora(LocalDateTime.now());
        agendamento.setStatus(StatusAgendamento.ABERTO);

        AgendamentoDao dao =
                new AgendamentoDaoImpl();

        dao.inserir(agendamento);

        System.out.println(
                "Agendamento cadastrado com sucesso."
        );
    }
}