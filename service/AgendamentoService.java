package br.com.salonmanager.service;

import br.com.salonmanager.model.Agendamento;
import br.com.salonmanager.model.StatusAgendamento;

public class AgendamentoService {

    public void finalizar(
            Agendamento agendamento) {

        if (agendamento.getItens().isEmpty()) {

            throw new IllegalStateException(
                    "Não é possível finalizar um agendamento sem serviços."
            );
        }

        agendamento.setStatus(
                StatusAgendamento.FINALIZADO
        );
    }
}