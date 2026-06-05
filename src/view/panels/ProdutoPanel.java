package view.panels;

import controller.ProdutoController;
import model.Produto;
import model.Usuario;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class ProdutoPanel extends JPanel {

    private JTable tabela;
    private DefaultTableModel model;
    private ProdutoController controller = new ProdutoController();
    private Usuario usuario;
    private JTextField txtPesquisa = new JTextField(15);
    private JComboBox<String> cbCategoria = new JComboBox<>();


    public ProdutoPanel() {
        this(null);
    }

    public ProdutoPanel(Usuario usuario) {
        this.usuario = usuario;
        setLayout(new BorderLayout());

        // ================= TABELA =================
        model = new DefaultTableModel();

        model.addColumn("ID");
        model.addColumn("Nome");
        model.addColumn("Categoria");
        model.addColumn("Qtd");
        model.addColumn("Preço");
        model.addColumn("Validade");
        model.addColumn("CodigoFornecedor");

        tabela = new JTable(model);

        carregarDados();

        // ================= BOTÕES =================
        JButton btnAdd = new JButton("Adicionar");
        JButton btnEdit = new JButton("Editar");
        JButton btnDelete = new JButton("Remover");
        JButton btnReload = new JButton("Atualizar");

        JPanel painelBotoes = new JPanel();

        painelBotoes.add(btnAdd);
        painelBotoes.add(btnEdit);
        painelBotoes.add(btnDelete);
        painelBotoes.add(btnReload);

        add(new JScrollPane(tabela), BorderLayout.CENTER);
        add(painelBotoes, BorderLayout.SOUTH);

        // ================= EVENTOS =================

        btnAdd.addActionListener(e -> adicionar());

        btnEdit.addActionListener(e -> editar());

        btnDelete.addActionListener(e -> remover());

        btnReload.addActionListener(e -> carregarDados());


        JButton btnFiltrar = new JButton("Filtrar");
        JButton btnLimpar = new JButton("Limpar");


        JPanel painelFiltro = new JPanel();

        painelFiltro.add(new JLabel("Pesquisar:"));
        painelFiltro.add(txtPesquisa);

        painelFiltro.add(new JLabel("Categoria:"));
        painelFiltro.add(cbCategoria);

        painelFiltro.add(btnFiltrar);
        painelFiltro.add(btnLimpar);

        btnFiltrar.addActionListener(e -> aplicarFiltro());

        btnLimpar.addActionListener(e -> {
            txtPesquisa.setText("");
            cbCategoria.setSelectedItem("Todas");
            carregarDados();
        });

        add(painelFiltro, BorderLayout.NORTH);

        carregarCategorias();
    }

    // ================= CARREGAR DADOS =================
    private void carregarDados() {

        model.setRowCount(0);

        for (Produto p : controller.listar()) {

            model.addRow(new Object[]{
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

    // ================= ADICIONAR =================
    private void adicionar() {

        JTextField nome = new JTextField();
        JTextField categoria = new JTextField();
        JTextField qtd = new JTextField();
        JTextField preco = new JTextField();
        JTextField validade = new JTextField();
        JTextField codigoFornecedor = new JTextField();

        Object[] campos = {
                "Nome:", nome,
                "Categoria:", categoria,
                "Quantidade:", qtd,
                "Preço:", preco,
                "Validade:", validade,
                "CodigoFornecedor:", codigoFornecedor
        };

        int ok = JOptionPane.showConfirmDialog(
                this,
                campos,
                "Adicionar Produto",
                JOptionPane.OK_CANCEL_OPTION
        );

        if (ok == JOptionPane.OK_OPTION) {

            controller.cadastrarProduto(
                    nome.getText(),
                    categoria.getText(),
                    Integer.parseInt(qtd.getText()),
                    Double.parseDouble(preco.getText()),
                    validade.getText(),
                    codigoFornecedor.getText()
            );

            carregarDados();
            carregarCategorias();
        }
    }

    // ================= EDITAR =================
    private void editar() {

        int row = tabela.getSelectedRow();

        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Selecione um produto!");
            return;
        }

        int id = (int) tabela.getValueAt(row, 0);

        Produto p = controller.buscar(id);

        JTextField nome = new JTextField(p.getNome());
        JTextField categoria = new JTextField(p.getCategoria());
        JTextField qtd = new JTextField(String.valueOf(p.getQuantidade()));
        JTextField preco = new JTextField(String.valueOf(p.getPreco()));
        JTextField validade = new JTextField(p.getDataValidade());
        JTextField codigoFornecedor = new JTextField(p.getCodigoFornecedor());

        Object[] campos = {
                "Nome:", nome,
                "Categoria:", categoria,
                "Quantidade:", qtd,
                "Preço:", preco,
                "Validade:", validade,
                "CodigoFornecedor:", codigoFornecedor
        };

        int ok = JOptionPane.showConfirmDialog(
                this,
                campos,
                "Editar Produto",
                JOptionPane.OK_CANCEL_OPTION
        );

        if (ok == JOptionPane.OK_OPTION) {

            Produto atualizado = new Produto(
                    id,
                    nome.getText(),
                    categoria.getText(),
                    Integer.parseInt(qtd.getText()),
                    Double.parseDouble(preco.getText()),
                    validade.getText(),
                    codigoFornecedor.getText()
            );

            controller.atualizar(atualizado);

            carregarDados();
            carregarCategorias();
        }
    }

    // ================= REMOVER =================
    private void remover() {

        int row = tabela.getSelectedRow();

        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Selecione um produto!");
            return;
        }

        int id = (int) tabela.getValueAt(row, 0);

        int confirm = JOptionPane.showConfirmDialog(
                this,
                "Deseja remover este produto?",
                "Confirmação",
                JOptionPane.YES_NO_OPTION
        );

        if (confirm == JOptionPane.YES_OPTION) {

            controller.remover(id);

            carregarDados();
        }
        carregarCategorias();
    }


    private void carregarCategorias() {

        cbCategoria.removeAllItems();
        cbCategoria.addItem("Todas");

        for (Produto p : controller.listar()) {

            if (((DefaultComboBoxModel<String>) cbCategoria.getModel())
                    .getIndexOf(p.getCategoria()) == -1) {

                cbCategoria.addItem(p.getCategoria());
            }
        }
    }

    private void aplicarFiltro() {

        String texto = txtPesquisa.getText().toLowerCase();
        String categoria = (String) cbCategoria.getSelectedItem();

        model.setRowCount(0);

        for (Produto p : controller.listar()) {

            boolean matchTexto =
                    p.getNome().toLowerCase().contains(texto);

            boolean matchCategoria =
                    categoria.equals("Todas") ||
                            p.getCategoria().equals(categoria);

            if (matchTexto && matchCategoria) {

                model.addRow(new Object[]{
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
    }
}