package br.com.salonmanager.model;

import java.math.BigDecimal;

public class ItemAgendamento {

    private Servico servico;
    private Integer quantidade;

    public ItemAgendamento() {
    }

    public ItemAgendamento(Servico servico, Integer quantidade) {
        this.servico = servico;
        this.quantidade = quantidade;
    }

    public Servico getServico() {
        return servico;
    }

    public void setServico(Servico servico) {
        this.servico = servico;
    }

    public Integer getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(Integer quantidade) {

        if (quantidade <= 0) {
            throw new IllegalArgumentException(
                    "Quantidade deve ser maior que zero."
            );
        }

        this.quantidade = quantidade;
    }

    public BigDecimal calcularSubtotal() {

        return servico.getValor()
                .multiply(BigDecimal.valueOf(quantidade));
    }

    @Override
    public String toString() {
        return "ItemAgendamento{" +
                "servico=" + servico +
                ", quantidade=" + quantidade +
                '}';
    }
}