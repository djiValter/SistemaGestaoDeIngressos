package view.panels;

import dao.ProdutoDAO;
import dao.VendaDAO;
import dao.AbateDAO;
import model.Produto;
import model.Venda;
import model.Abate;

import javax.swing.*;
import java.awt.*;

public class DashboardPanel extends JPanel {

    private ProdutoDAO produtoDAO = new ProdutoDAO();
    private VendaDAO vendaDAO = new VendaDAO();
    private AbateDAO abateDAO = new AbateDAO();

    public DashboardPanel() {

        setLayout(new GridLayout(6, 1, 10, 10));

        // ================= DADOS =================
        int totalProdutos = produtoDAO.listar().size();

        double totalVendas = 0;
        int qtdVendas = 0;

        for (Venda v : vendaDAO.listar()) {
            totalVendas += v.getTotal();
            qtdVendas += v.getQuantidade();
        }

        double totalPerdas = 0;

        for (Abate a : abateDAO.listar()) {
            totalPerdas += a.getValorPerda();
        }

        int stockBaixo = 0;
        double valorTotalStock = 0;

        for (Produto p : produtoDAO.listar()) {

            if (p.getQuantidade() <= 5) {
                stockBaixo++;
            }

            valorTotalStock += p.getPreco() * p.getQuantidade();
        }

        // ================= UI =================
        add(criarCard("Total de Produtos em Stock", String.valueOf(totalProdutos)));
        add(criarCard("Total de Vendas (Qtd)", String.valueOf(qtdVendas)));
        add(criarCard("Faturação Total", "MZN " + totalVendas));
        add(criarCard("Stock Baixo", String.valueOf(stockBaixo)));
        add(criarCard("Perdas (Abates)", "MZN " + totalPerdas));
        add(criarCard("Valor Total do Stock", "MZN " + valorTotalStock));
    }

    // ================= CARD UI =================
    private JPanel criarCard(String titulo, String valor) {

        JPanel card = new JPanel();
        card.setLayout(new BorderLayout());
        card.setBorder(BorderFactory.createLineBorder(Color.GRAY));

        JLabel lblTitulo = new JLabel(titulo);
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 16));

        JLabel lblValor = new JLabel(valor);
        lblValor.setFont(new Font("Arial", Font.BOLD, 20));
        lblValor.setHorizontalAlignment(SwingConstants.CENTER);

        card.add(lblTitulo, BorderLayout.NORTH);
        card.add(lblValor, BorderLayout.CENTER);

        return card;
    }
}