package br.com.salonmanager;

import br.com.salonmanager.dao.ServicoDao;
import br.com.salonmanager.dao.ServicoDaoImpl;
import br.com.salonmanager.model.Servico;

import java.math.BigDecimal;

public class TesteServicoDao {

    public static void main(String[] args) {

        Servico servico = new Servico();

        servico.setDescricao("Corte Feminino");
        servico.setValor(new BigDecimal("80.00"));

        ServicoDao dao = new ServicoDaoImpl();

        dao.inserir(servico);

        System.out.println("Serviço cadastrado.");
    }
}