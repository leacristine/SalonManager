package br.com.salonmanager.view;

import br.com.salonmanager.dao.ServicoDao;
import br.com.salonmanager.dao.ServicoDaoImpl;
import br.com.salonmanager.model.Servico;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.math.BigDecimal;
import java.util.List;

public class ServicoView extends JFrame {

    private JTextField txtDescricao;
    private JTextField txtValor;

    private JTable tabela;
    private DefaultTableModel modelo;

    public ServicoView() {

        setTitle("Cadastro de Serviços");
        setSize(800, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        setLayout(new BorderLayout());

        JPanel painelCampos = new JPanel();

        painelCampos.setLayout(
                new GridLayout(2, 2, 10, 10)
        );

        painelCampos.add(new JLabel("Descrição:"));

        txtDescricao = new JTextField();

        painelCampos.add(txtDescricao);

        painelCampos.add(new JLabel("Valor:"));

        txtValor = new JTextField();

        painelCampos.add(txtValor);

        add(painelCampos, BorderLayout.NORTH);

        JButton btnSalvar =
                new JButton("Salvar");

        JButton btnEditar =
                new JButton("Editar");

        JButton btnExcluir =
                new JButton("Excluir");

        JPanel painelBotoes = new JPanel();

        painelBotoes.add(btnSalvar);
        painelBotoes.add(btnEditar);
        painelBotoes.add(btnExcluir);

        add(painelBotoes, BorderLayout.SOUTH);

        modelo = new DefaultTableModel();

        modelo.addColumn("ID");
        modelo.addColumn("Descrição");
        modelo.addColumn("Valor");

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

        carregarServicos();

        setVisible(true);
    }

    private void salvar() {

        try {

            Servico servico =
                    new Servico();

            servico.setDescricao(
                    txtDescricao.getText()
            );

            servico.setValor(
                    new BigDecimal(
                            txtValor.getText()
                    )
            );

            ServicoDao dao =
                    new ServicoDaoImpl();

            dao.inserir(servico);

            JOptionPane.showMessageDialog(
                    this,
                    "Serviço cadastrado!"
            );

            limparCampos();

            carregarServicos();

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
                            "Informe o ID do serviço:"
                    );

            if (idTexto == null) {
                return;
            }

            Servico servico =
                    new Servico();

            servico.setId(
                    Integer.parseInt(idTexto)
            );

            servico.setDescricao(
                    txtDescricao.getText()
            );

            servico.setValor(
                    new BigDecimal(
                            txtValor.getText()
                    )
            );

            ServicoDao dao =
                    new ServicoDaoImpl();

            dao.atualizar(servico);

            JOptionPane.showMessageDialog(
                    this,
                    "Serviço atualizado!"
            );

            carregarServicos();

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
                            "Informe o ID do serviço:"
                    );

            if (idTexto == null) {
                return;
            }

            ServicoDao dao =
                    new ServicoDaoImpl();

            dao.excluir(
                    Integer.parseInt(idTexto)
            );

            JOptionPane.showMessageDialog(
                    this,
                    "Serviço excluído!"
            );

            carregarServicos();

        } catch (Exception ex) {

            JOptionPane.showMessageDialog(
                    this,
                    ex.getMessage()
            );
        }
    }

    private void carregarServicos() {

        modelo.setRowCount(0);

        ServicoDao dao =
                new ServicoDaoImpl();

        List<Servico> servicos =
                dao.listar();

        for (Servico servico : servicos) {

            modelo.addRow(
                    new Object[]{
                            servico.getId(),
                            servico.getDescricao(),
                            servico.getValor()
                    }
            );
        }
    }

    private void limparCampos() {

        txtDescricao.setText("");
        txtValor.setText("");
    }
}