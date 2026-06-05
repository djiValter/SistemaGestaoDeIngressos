package view.panels;

import dao.ProdutoDAO;
import model.Produto;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class StockPanel extends JPanel {

    public StockPanel() {

        setLayout(new BorderLayout());

        String[] colunas = {
                "ID",
                "Produto",
                "Quantidade",
                "Estado"
        };

        DefaultTableModel model =
                new DefaultTableModel(colunas, 0);

        ProdutoDAO dao = new ProdutoDAO();

        for (Produto p : dao.listar()) {

            String estado;

            if (p.getQuantidade() == 0) {
                estado = "ESGOTADO";
            } else if (p.getQuantidade() <= 5) {
                estado = "STOCK BAIXO";
            } else {
                estado = "NORMAL";
            }

            model.addRow(new Object[]{
                    p.getId(),
                    p.getNome(),
                    p.getQuantidade(),
                    estado
            });
        }

        JTable tabela = new JTable(model);

        add(new JScrollPane(tabela), BorderLayout.CENTER);
    }
}