package br.com.salonmanager.model;

public class Profissional extends Pessoa {

    private String especialidade;

    public Profissional() {
    }

    public Profissional(Integer id,
                        String nome,
                        String telefone,
                        String email,
                        String especialidade) {

        super(id, nome, telefone, email);
        this.especialidade = especialidade;
    }

    public String getEspecialidade() {
        return especialidade;
    }

    public void setEspecialidade(String especialidade) {

        if (especialidade == null || especialidade.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Especialidade não pode ser vazia."
            );
        }

        this.especialidade = especialidade;
    }

    @Override
    public String toString() {
        return "Profissional{" +
                "id=" + getId() +
                ", nome='" + getNome() + '\'' +
                ", telefone='" + getTelefone() + '\'' +
                ", email='" + getEmail() + '\'' +
                ", especialidade='" + especialidade + '\'' +
                '}';
    }
}