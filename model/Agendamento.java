package br.com.salonmanager.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Agendamento {

    private Integer id;
    private Cliente cliente;
    private Profissional profissional;
    private LocalDateTime dataHora;
    private StatusAgendamento status;
    private List<ItemAgendamento> itens;

    public Agendamento() {
        this.itens = new ArrayList<>();
        this.status = StatusAgendamento.ABERTO;
    }

    public Agendamento(Integer id,
                       Cliente cliente,
                       Profissional profissional,
                       LocalDateTime dataHora) {

        this.id = id;
        this.cliente = cliente;
        this.profissional = profissional;
        this.dataHora = dataHora;
        this.status = StatusAgendamento.ABERTO;
        this.itens = new ArrayList<>();
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public Profissional getProfissional() {
        return profissional;
    }

    public void setProfissional(Profissional profissional) {
        this.profissional = profissional;
    }

    public LocalDateTime getDataHora() {
        return dataHora;
    }

    public void setDataHora(LocalDateTime dataHora) {
        this.dataHora = dataHora;
    }

    public StatusAgendamento getStatus() {
        return status;
    }

    public void setStatus(StatusAgendamento status) {
        this.status = status;
    }

    public List<ItemAgendamento> getItens() {
        return itens;
    }

    public void adicionarItem(ItemAgendamento item) {

        if (status == StatusAgendamento.FINALIZADO) {
            throw new IllegalStateException(
                    "Agendamento finalizado não pode receber novos serviços."
            );
        }

        itens.add(item);
    }

    public BigDecimal calcularTotal() {

        BigDecimal total = BigDecimal.ZERO;

        for (ItemAgendamento item : itens) {
            total = total.add(item.calcularSubtotal());
        }

        return total;
    }

    @Override
    public String toString() {
        return "Agendamento{" +
                "id=" + id +
                ", cliente=" + cliente +
                ", profissional=" + profissional +
                ", dataHora=" + dataHora +
                ", status=" + status +
                ", total=" + calcularTotal() +
                '}';
    }
}