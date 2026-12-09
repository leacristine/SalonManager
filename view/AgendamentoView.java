package br.com.salonmanager.view;

import javax.swing.*;
import java.awt.*;

public class AgendamentoView extends JFrame {

    public AgendamentoView() {

        setTitle("Agendamentos");
        setSize(600, 300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        setLayout(new GridLayout(5, 2, 10, 10));

        add(new JLabel("ID Cliente:"));
        add(new JTextField());

        add(new JLabel("ID Profissional:"));
        add(new JTextField());

        add(new JLabel("Data:"));
        add(new JTextField("02/12/2026"));

        add(new JLabel("Horário:"));
        add(new JTextField("14:00"));

        JButton btnSalvar = new JButton("Agendar");
        add(btnSalvar);

        setVisible(true);
    }
}