package br.com.salonmanager.model;

import java.math.BigDecimal;

public class Servico {

    private Integer id;
    private String descricao;
    private BigDecimal valor;

    public Servico() {
    }

    public Servico(Integer id, String descricao, BigDecimal valor) {
        this.id = id;
        this.descricao = descricao;
        this.valor = valor;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {

        if (descricao == null || descricao.trim().isEmpty()) {

            throw new IllegalArgumentException(
                    "Descrição é obrigatória."
            );
        }

        this.descricao = descricao;
    }

    public BigDecimal getValor() {
        return valor;
    }

    public void setValor(BigDecimal valor) {

        if (valor == null
                || valor.compareTo(BigDecimal.ZERO) <= 0) {

            throw new IllegalArgumentException(
                    "Valor deve ser maior que zero."
            );
        }

        this.valor = valor;
    }

    @Override
    public String toString() {
        return "Servico{" +
                "id=" + id +
                ", descricao='" + descricao + '\'' +
                ", valor=" + valor +
                '}';
    }
}
