package br.com.salonmanager;

import br.com.salonmanager.dao.ProfissionalDao;
import br.com.salonmanager.dao.ProfissionalDaoImpl;
import br.com.salonmanager.model.Profissional;

public class TesteProfissionalDao {

    public static void main(String[] args) {

        Profissional profissional = new Profissional();

        profissional.setNome("Ana Paula");
        profissional.setTelefone("(32)98888-8888");
        profissional.setEmail("ana@email.com");
        profissional.setEspecialidade("Cabeleireira");

        ProfissionalDao dao = new ProfissionalDaoImpl();

        dao.inserir(profissional);

        System.out.println("Profissional cadastrado.");
    }
}