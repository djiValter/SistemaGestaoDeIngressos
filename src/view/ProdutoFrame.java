package view;

import controller.ProdutoController;

import model.Usuario;
import model.Produto;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class ProdutoFrame extends Frame {
    private JTable tabela;
    private DefaultTableModel modelo;
    private ProdutoController controller = new ProdutoController();

    public ProdutoFrame(Usuario usuario){
        setTitle("Gestão de Produtos");
        setSize(700, 400);
        setLocationRelativeTo(null);

        // ================= TABELA =================
        modelo = new DefaultTableModel();

        modelo.addColumn("ID");
        modelo.addColumn("Nome");
        modelo.addColumn("Categoria");
        modelo.addColumn("Qtd");
        modelo.addColumn("Preço");
        modelo.addColumn("Validade");

        tabela = new JTable(modelo);

        carregarDados();

        JButton btnAdicionar = new JButton("Adicionar");
        JButton btnEditar = new JButton("Editar");
        JButton btnRemover = new JButton("Remover");
        JButton btnRecarregar = new JButton("Recarregar");


        // ================= AÇÕES =================
        btnAdicionar.addActionListener(e -> adicionarProduto());

        btnEditar.addActionListener(e -> editarProduto());

        btnRemover.addActionListener(e -> removerProduto());

        btnRecarregar.addActionListener(e -> carregarDados());


        // ================= PAINEL BOTÕES =================
        JPanel painel = new JPanel();

        painel.add(btnAdicionar);
        painel.add(btnEditar);
        painel.add(btnRemover);
        painel.add(btnRecarregar);

        // ================= LAYOUT =================
        add(new JScrollPane(tabela), BorderLayout.CENTER);
        add(painel, BorderLayout.SOUTH);

        setVisible(true);
    }


    private void carregarDados() {

        modelo.setRowCount(0);

        for (Produto p : controller.listar()) {

            modelo.addRow(new Object[]{
                    p.getId(),
                    p.getNome(),
                    p.getCategoria(),
                    p.getQuantidade(),
                    p.getPreco(),
                    p.getDataValidade(),
                    p.getCodigoFornecedor()
            });
        }
    }


    private void adicionarProduto() {

        JTextField nome = new JTextField();
        JTextField categoria = new JTextField();
        JTextField quantidade = new JTextField();
        JTextField preco = new JTextField();
        JTextField validade = new JTextField();
        JTextField codigoFornecedor = new JTextField();
        JTextField fornecedor = new JTextField();

        Object[] campos = {
                "Nome:", nome,
                "Categoria:", categoria,
                "Quantidade:", quantidade,
                "Preço:", preco,
                "Validade (YYYY-MM-DD):", validade
        };

        int opcao = JOptionPane.showConfirmDialog(
                this,
                campos,
                "Adicionar Produto",
                JOptionPane.OK_CANCEL_OPTION
        );

        if (opcao == JOptionPane.OK_OPTION) {

            try {
                controller.cadastrarProduto(
                        nome.getText(),
                        categoria.getText(),
                        Integer.parseInt(quantidade.getText()),
                        Double.parseDouble(preco.getText()),
                        validade.getText(),
                        codigoFornecedor.getText()
                );

                carregarDados();

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Erro ao adicionar produto!");
            }
        }
    }


    private void editarProduto() {

        int row = tabela.getSelectedRow();

        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Selecione um produto!");
            return;
        }

        int id = (int) tabela.getValueAt(row, 0);

        Produto p = controller.buscar(id);

        if (p == null) {
            JOptionPane.showMessageDialog(this, "Produto não encontrado!");
            return;
        }

        JTextField nome = new JTextField(p.getNome());
        JTextField categoria = new JTextField(p.getCategoria());
        JTextField quantidade = new JTextField(String.valueOf(p.getQuantidade()));
        JTextField preco = new JTextField(String.valueOf(p.getPreco()));
        JTextField validade = new JTextField(p.getDataValidade());
        JTextField codigoFornecedor = new JTextField(p.getCodigoFornecedor());


        Object[] campos = {
                "Nome:", nome,
                "Categoria:", categoria,
                "Quantidade:", quantidade,
                "Preço:", preco,
                "Validade:", validade,
                "codigoFornecedor:", codigoFornecedor
        };

        int opcao = JOptionPane.showConfirmDialog(
                this,
                campos,
                "Editar Produto",
                JOptionPane.OK_CANCEL_OPTION
        );

        if (opcao == JOptionPane.OK_OPTION) {

            try {
                Produto atualizado = new Produto(
                        id,
                        nome.getText(),
                        categoria.getText(),
                        Integer.parseInt(quantidade.getText()),
                        Double.parseDouble(preco.getText()),
                        validade.getText(),
                        codigoFornecedor.getText()
                );

                controller.atualizar(atualizado);

                carregarDados();

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Erro ao editar produto!");
            }
        }
    }


    private void removerProduto() {

        int row = tabela.getSelectedRow();

        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Selecione um produto!");
            return;
        }

        int id = (int) tabela.getValueAt(row, 0);

        int confirm = JOptionPane.showConfirmDialog(
                this,
                "Tem certeza que deseja remover este produto?",
                "Confirmação",
                JOptionPane.YES_NO_OPTION
        );

        if (confirm == JOptionPane.YES_OPTION) {

            controller.remover(id);

            carregarDados();
        }
    }
}
