package br.com.salonmanager.view;

import br.com.salonmanager.dao.ClienteDao;
import br.com.salonmanager.dao.ClienteDaoImpl;
import br.com.salonmanager.model.Cliente;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class ClienteView extends JFrame {

    private JTextField txtNome;
    private JTextField txtTelefone;
    private JTextField txtEmail;
    private JTextField txtObservacao;

    private JTable tabela;
    private DefaultTableModel modelo;

    public ClienteView() {

        setTitle("Cadastro de Clientes");
        setSize(800, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        setLayout(new BorderLayout());

        JPanel painelCampos = new JPanel();

        painelCampos.setLayout(
                new GridLayout(4, 2, 10, 10)
        );

        painelCampos.add(new JLabel("Nome:"));
        txtNome = new JTextField();
        painelCampos.add(txtNome);

        painelCampos.add(new JLabel("Telefone:"));
        txtTelefone = new JTextField();
        painelCampos.add(txtTelefone);

        painelCampos.add(new JLabel("Email:"));
        txtEmail = new JTextField();
        painelCampos.add(txtEmail);

        painelCampos.add(new JLabel("Observação:"));
        txtObservacao = new JTextField();
        painelCampos.add(txtObservacao);

        add(painelCampos, BorderLayout.NORTH);

        JButton btnSalvar = new JButton("Salvar");
        JButton btnEditar = new JButton("Editar");
        JButton btnExcluir = new JButton("Excluir");

        JPanel painelBotoes = new JPanel();

        painelBotoes.add(btnSalvar);
        painelBotoes.add(btnEditar);
        painelBotoes.add(btnExcluir);

        add(painelBotoes, BorderLayout.SOUTH);

        modelo = new DefaultTableModel();

        modelo.addColumn("ID");
        modelo.addColumn("Nome");
        modelo.addColumn("Telefone");
        modelo.addColumn("Email");

        tabela = new JTable(modelo);

        tabela.setRowHeight(25);

        tabela.getTableHeader()
                .setReorderingAllowed(false);

        add(
                new JScrollPane(tabela),
                BorderLayout.CENTER
        );

        btnSalvar.addActionListener(
                e -> salvar()
        );

        btnEditar.addActionListener(
                e -> editar()
        );

        btnExcluir.addActionListener(
                e -> excluir()
        );

        carregarClientes();

        setVisible(true);
    }

    private void salvar() {

        try {

            Cliente cliente = new Cliente();

            cliente.setNome(txtNome.getText());
            cliente.setTelefone(txtTelefone.getText());
            cliente.setEmail(txtEmail.getText());
            cliente.setObservacao(txtObservacao.getText());

            ClienteDao dao = new ClienteDaoImpl();

            dao.inserir(cliente);

            JOptionPane.showMessageDialog(
                    this,
                    "Cliente cadastrado com sucesso!"
            );

            limparCampos();
            carregarClientes();

        } catch (Exception ex) {

            JOptionPane.showMessageDialog(
                    this,
                    ex.getMessage()
            );
        }
    }

    private void editar() {

        try {

            String idTexto = JOptionPane.showInputDialog(
                    this,
                    "Informe o ID do cliente:"
            );

            if (idTexto == null) {
                return;
            }

            Integer id = Integer.parseInt(idTexto);

            Cliente cliente = new Cliente();

            cliente.setId(id);
            cliente.setNome(txtNome.getText());
            cliente.setTelefone(txtTelefone.getText());
            cliente.setEmail(txtEmail.getText());
            cliente.setObservacao(txtObservacao.getText());

            ClienteDao dao = new ClienteDaoImpl();

            dao.atualizar(cliente);

            JOptionPane.showMessageDialog(
                    this,
                    "Cliente atualizado com sucesso!"
            );

            limparCampos();
            carregarClientes();

        } catch (Exception ex) {

            JOptionPane.showMessageDialog(
                    this,
                    ex.getMessage()
            );
        }
    }

    private void excluir() {

        try {

            String idTexto = JOptionPane.showInputDialog(
                    this,
                    "Informe o ID do cliente:"
            );

            if (idTexto == null) {
                return;
            }

            Integer id = Integer.parseInt(idTexto);

            ClienteDao dao = new ClienteDaoImpl();

            dao.excluir(id);

            JOptionPane.showMessageDialog(
                    this,
                    "Cliente excluído com sucesso!"
            );

            carregarClientes();

        } catch (Exception ex) {

            JOptionPane.showMessageDialog(
                    this,
                    ex.getMessage()
            );
        }
    }

    private void carregarClientes() {

        modelo.setRowCount(0);

        ClienteDao dao = new ClienteDaoImpl();

        List<Cliente> clientes = dao.listar();

        for (Cliente cliente : clientes) {

            modelo.addRow(
                    new Object[]{
                            cliente.getId(),
                            cliente.getNome(),
                            cliente.getTelefone(),
                            cliente.getEmail()
                    }
            );
        }
    }

    private void limparCampos() {

        txtNome.setText("");
        txtTelefone.setText("");
        txtEmail.setText("");
        txtObservacao.setText("");
    }
}