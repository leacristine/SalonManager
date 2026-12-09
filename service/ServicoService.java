package br.com.salonmanager.service;

import br.com.salonmanager.model.Servico;

public class ServicoService {

    public void validarServico(Servico servico) {

        if (servico == null) {
            throw new IllegalArgumentException(
                    "Serviço não informado."
            );
        }

        if (servico.getValor() == null) {
            throw new IllegalArgumentException(
                    "Valor obrigatório."
            );
        }
    }
}