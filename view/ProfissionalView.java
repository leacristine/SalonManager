package br.com.salonmanager.view;

import br.com.salonmanager.dao.ProfissionalDaoImpl;
import br.com.salonmanager.model.Profissional;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class ProfissionalView extends JFrame {

    private JTextField txtNome;
    private JTextField txtTelefone;
    private JTextField txtEmail;
    private JTextField txtEspecialidade;

    private JTable tabela;
    private DefaultTableModel modelo;

    public ProfissionalView() {

        setTitle("Cadastro de Profissionais");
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

        painelCampos.add(new JLabel("Especialidade:"));
        txtEspecialidade = new JTextField();
        painelCampos.add(txtEspecialidade);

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
        modelo.addColumn("Especialidade");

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

        carregarProfissionais();

        setVisible(true);
    }

    private void salvar() {

        try {

            Profissional profissional =
                    new Profissional();

            profissional.setNome(
                    txtNome.getText());

            profissional.setTelefone(
                    txtTelefone.getText());

            profissional.setEmail(
                    txtEmail.getText());

            profissional.setEspecialidade(
                    txtEspecialidade.getText()
            );

            new ProfissionalDaoImpl()
                    .inserir(profissional);

            JOptionPane.showMessageDialog(
                    this,
                    "Profissional cadastrado com sucesso!"
            );

            limparCampos();

            carregarProfissionais();

        } catch (Exception ex) {

            JOptionPane.showMessageDialog(
                    this,
                    ex.getMessage()
            );
        }
    }

    private void editar() {

        try {

            String idTexto =
                    JOptionPane.showInputDialog(
                            this,
                            "Informe o ID do profissional:"
                    );

            if (idTexto == null) {
                return;
            }

            Profissional profissional =
                    new Profissional();

            profissional.setId(
                    Integer.parseInt(idTexto)
            );

            profissional.setNome(
                    txtNome.getText());

            profissional.setTelefone(
                    txtTelefone.getText());

            profissional.setEmail(
                    txtEmail.getText());

            profissional.setEspecialidade(
                    txtEspecialidade.getText()
            );

            new ProfissionalDaoImpl()
                    .atualizar(profissional);

            JOptionPane.showMessageDialog(
                    this,
                    "Profissional atualizado!"
            );

            carregarProfissionais();

        } catch (Exception ex) {

            JOptionPane.showMessageDialog(
                    this,
                    ex.getMessage()
            );
        }
    }

    private void excluir() {

        try {

            String idTexto =
                    JOptionPane.showInputDialog(
                            this,
                            "Informe o ID do profissional:"
                    );

            if (idTexto == null) {
                return;
            }

            new ProfissionalDaoImpl()
                    .excluir(
                            Integer.parseInt(idTexto)
                    );

            JOptionPane.showMessageDialog(
                    this,
                    "Profissional excluído!"
            );

            carregarProfissionais();

        } catch (Exception ex) {

            JOptionPane.showMessageDialog(
                    this,
                    ex.getMessage()
            );
        }
    }

    private void carregarProfissionais() {

        modelo.setRowCount(0);

        List<Profissional> profissionais =
                new ProfissionalDaoImpl()
                        .listar();

        for (Profissional profissional :
                profissionais) {

            modelo.addRow(
                    new Object[]{
                            profissional.getId(),
                            profissional.getNome(),
                            profissional.getTelefone(),
                            profissional.getEspecialidade()
                    }
            );
        }
    }

    private void limparCampos() {

        txtNome.setText("");
        txtTelefone.setText("");
        txtEmail.setText("");
        txtEspecialidade.setText("");
    }
}