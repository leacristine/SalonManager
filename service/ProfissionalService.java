package br.com.salonmanager.service;

import br.com.salonmanager.model.Profissional;

public class ProfissionalService {

    public void validarProfissional(
            Profissional profissional) {

        if (profissional == null) {
            throw new IllegalArgumentException(
                    "Profissional não informado."
            );
        }

        if (profissional.getEspecialidade() == null ||
                profissional.getEspecialidade().trim().isEmpty()) {

            throw new IllegalArgumentException(
                    "Especialidade obrigatória."
            );
        }
    }
}