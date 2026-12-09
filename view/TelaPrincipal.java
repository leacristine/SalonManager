package br.com.salonmanager.view;

import javax.swing.*;
import java.awt.*;

public class TelaPrincipal extends JFrame {

    public TelaPrincipal() {

        setTitle("Salon Manager");
        setSize(600, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel painel = new JPanel();

        painel.setLayout(
                new GridLayout(4, 1, 10, 10)
        );

        JButton btnCliente =
                new JButton("Clientes");

        JButton btnProfissional =
                new JButton("Profissionais");

        JButton btnServico =
                new JButton("Serviços");

        JButton btnAgendamento =
                new JButton("Agendamentos");

        painel.add(btnCliente);
        painel.add(btnProfissional);
        painel.add(btnServico);
        painel.add(btnAgendamento);

        btnCliente.addActionListener(
        e -> new ClienteView()
);

btnProfissional.addActionListener(
        e -> new ProfissionalView()
);

btnServico.addActionListener(
        e -> new ServicoView()
);

btnAgendamento.addActionListener(
        e -> new AgendamentoView()
);

        add(painel);

        setVisible(true);
    }
}