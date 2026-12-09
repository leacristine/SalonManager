package br.com.salonmanager.service;

import br.com.salonmanager.model.Cliente;

public class ClienteService {

    public void validarCliente(Cliente cliente) {

        if (cliente == null) {
            throw new IllegalArgumentException(
                    "Cliente não informado."
            );
        }

        if (cliente.getNome() == null ||
                cliente.getNome().trim().isEmpty()) {

            throw new IllegalArgumentException(
                    "Nome do cliente é obrigatório."
            );
        }
    }
}