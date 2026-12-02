package br.com.salonmanager;

import br.com.salonmanager.dao.ClienteDao;
import br.com.salonmanager.dao.ClienteDaoImpl;
import br.com.salonmanager.model.Cliente;

public class TesteClienteDao {

    public static void main(String[] args) {

        Cliente cliente = new Cliente();

        cliente.setNome("Léa Pereira");
        cliente.setTelefone("(32)99999-9999");
        cliente.setEmail("lea@email.com");
        cliente.setObservacao("Cliente VIP");

        ClienteDao dao = new ClienteDaoImpl();

        dao.inserir(cliente);

        System.out.println("Teste executado com sucesso!");
    }
}
