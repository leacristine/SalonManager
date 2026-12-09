package br.com.salonmanager.model;

public abstract class Pessoa {

    private Integer id;
    private String nome;
    private String telefone;
    private String email;

    public Pessoa() {
    }

    public Pessoa(Integer id, String nome, String telefone, String email) {
        this.id = id;
        setNome(nome);
        setTelefone(telefone);
        setEmail(email);
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {

        if (id != null && id <= 0) {
            throw new IllegalArgumentException(
                    "ID inválido."
            );
        }

        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {

        if (nome == null || nome.trim().isEmpty()) {

            throw new IllegalArgumentException(
                    "Nome é obrigatório."
            );
        }

        this.nome = nome;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {

        if (telefone == null || telefone.trim().isEmpty()) {

            throw new IllegalArgumentException(
                    "Telefone é obrigatório."
            );
        }

        this.telefone = telefone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {

        if (email == null || email.trim().isEmpty()) {

            throw new IllegalArgumentException(
                    "E-mail é obrigatório."
            );
        }

        this.email = email;
    }
}
