package br.com.salonmanager.model;

public class Cliente extends Pessoa {

    private String observacao;

    public Cliente() {
    }

    public Cliente(Integer id,
                   String nome,
                   String telefone,
                   String email,
                   String observacao) {

        super(id, nome, telefone, email);
        this.observacao = observacao;
    }

    public String getObservacao() {
        return observacao;
    }

    public void setObservacao(String observacao) {
        this.observacao = observacao;
    }

    @Override
    public String toString() {
        return "Cliente{" +
                "id=" + getId() +
                ", nome='" + getNome() + '\'' +
                ", telefone='" + getTelefone() + '\'' +
                ", email='" + getEmail() + '\'' +
                ", observacao='" + observacao + '\'' +
                '}';
    }
}
