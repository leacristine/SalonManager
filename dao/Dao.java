package br.com.salonmanager.dao;

import java.util.List;

public interface Dao<T> {

    void inserir(T obj);

    void atualizar(T obj);

    void excluir(Integer id);

    T buscarPorId(Integer id);

    List<T> listar();
}