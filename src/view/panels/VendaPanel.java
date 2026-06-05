package view.panels;

import controller.ProdutoController;
import model.Produto;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class VendaPanel extends JPanel {

    private JTable tabela;
    private DefaultTableModel model;

    private ProdutoController controller = new ProdutoController();

    public VendaPanel() {

        setLayout(new BorderLayout());

        // ================= TABELA =================
        model = new DefaultTableModel();

        model.addColumn("ID");
        model.addColumn("Nome");
        model.addColumn("Categoria");
        model.addColumn("Stock");
        model.addColumn("Preço");

        tabela = new JTable(model);

        carregarProdutos();

        // ================= FORMULÁRIO =================
        JPanel painelVenda = new JPanel(new GridLayout(2, 3, 10, 10));

        JTextField txtQuantidade = new JTextField();
        JButton btnVender = new JButton("Vender");
        JButton btnDesconto = new JButton("Desconto 20%");

        painelVenda.add(new JLabel("Quantidade:"));
        painelVenda.add(txtQuantidade);
        painelVenda.add(btnVender);
        painelVenda.add(btnDesconto);

        // ================= EVENTOS =================
        btnVender.addActionListener(e -> {

            int row = tabela.getSelectedRow();

            if (row == -1) {
                JOptionPane.showMessageDialog(this, "Selecione um produto!");
                return;
            }

            try {

                int id = (int) tabela.getValueAt(row, 0);
                int qtd = Integer.parseInt(txtQuantidade.getText());

                boolean ok = controller.vender(id, qtd);

                if (ok) {
                    JOptionPane.showMessageDialog(this, "Venda realizada com sucesso!");
                    carregarProdutos();
                } else {
                    JOptionPane.showMessageDialog(this, "Stock insuficiente!");
                }

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Erro na venda!");
            }
        });

        btnDesconto.addActionListener(e -> {

            int row = tabela.getSelectedRow();

            if (row == -1) {
                JOptionPane.showMessageDialog(this, "Selecione um produto!");
                return;
            }

            try {
                int id = (int) tabela.getValueAt(row, 0);

                Produto p = controller.buscar(id);

                if (p == null) {
                    JOptionPane.showMessageDialog(this, "Produto não encontrado!");
                    return;
                }

                // aplica 20% desconto
                double novoPreco = p.getPreco() * 0.8;
                p.setPreco(novoPreco);

                controller.atualizar(p);

                JOptionPane.showMessageDialog(this,
                        "Desconto aplicado! Novo preço: " + novoPreco);

                carregarProdutos();

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Erro ao aplicar desconto!");
            }
        });

        add(new JScrollPane(tabela), BorderLayout.CENTER);
        add(painelVenda, BorderLayout.SOUTH);
    }

    // ================= CARREGAR PRODUTOS =================
    private void carregarProdutos() {

        model.setRowCount(0);

        for (Produto p : controller.listar()) {

            model.addRow(new Object[]{
                    p.getId(),
                    p.getNome(),
                    p.getCategoria(),
                    p.getQuantidade(),
                    p.getPreco()
            });
        }
    }
}