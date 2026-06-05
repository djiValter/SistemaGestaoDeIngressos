package view.panels;

import dao.ProdutoDAO;
import dao.VendaDAO;
import dao.AbateDAO;
import model.Produto;
import model.Venda;
import model.Abate;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class RelatorioPanel extends JPanel {

    private JTabbedPane tabs;

    private ProdutoDAO produtoDAO = new ProdutoDAO();
    private VendaDAO vendaDAO = new VendaDAO();
    private AbateDAO abateDAO = new AbateDAO();

    public RelatorioPanel() {

        setLayout(new BorderLayout());

        tabs = new JTabbedPane();

        tabs.add("Stock", criarStockPanel());
        tabs.add("Vendas", criarVendasPanel());
        tabs.add("Abates", criarAbatesPanel());

        add(tabs, BorderLayout.CENTER);
    }

    // ================= STOCK =================
    private JPanel criarStockPanel() {

        JPanel panel = new JPanel(new BorderLayout());

        String[] colunas = {"ID", "Nome", "Categoria", "Qtd", "Validade", "Preço"};
        DefaultTableModel model = new DefaultTableModel(colunas, 0);

        for (Produto p : produtoDAO.listar()) {
            model.addRow(new Object[]{
                    p.getId(),
                    p.getNome(),
                    p.getCategoria(),
                    p.getQuantidade(),
                    p.getDataValidade(),
                    p.getPreco()
            });
        }

        JTable table = new JTable(model);

        panel.add(new JScrollPane(table), BorderLayout.CENTER);

        return panel;
    }

    // ================= VENDAS =================
    private JPanel criarVendasPanel() {

        JPanel panel = new JPanel(new BorderLayout());

        String[] colunas = {"ID", "Produto", "Qtd", "Preço Unit.", "Total"};
        DefaultTableModel model = new DefaultTableModel(colunas, 0);

        for (Venda v : vendaDAO.listar()) {
            model.addRow(new Object[]{
                    v.getId(),
                    v.getNomeProduto(),
                    v.getQuantidade(),
                    v.getPrecoUnitario(),
                    v.getTotal()
            });
        }

        JTable table = new JTable(model);

        panel.add(new JScrollPane(table), BorderLayout.CENTER);

        return panel;
    }

    // ================= ABATES =================
    private JPanel criarAbatesPanel() {

        JPanel panel = new JPanel(new BorderLayout());

        String[] colunas = {"ID", "Produto", "Qtd", "Motivo", "Perda"};
        DefaultTableModel model = new DefaultTableModel(colunas, 0);

        for (Abate a : abateDAO.listar()) {
            model.addRow(new Object[]{
                    a.getId(),
                    a.getNomeProduto(),
                    a.getQuantidade(),
                    a.getMotivo(),
                    a.getValorPerda()
            });
        }

        JTable table = new JTable(model);

        panel.add(new JScrollPane(table), BorderLayout.CENTER);

        return panel;
    }
}