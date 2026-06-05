package view.panels;

import dao.ProdutoDAO;
import model.Produto;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class ConsultaProdutoPanel extends JPanel {

    public ConsultaProdutoPanel() {

        setLayout(new BorderLayout());

        String[] colunas = {
                "ID",
                "Nome",
                "Categoria",
                "Quantidade",
                "Preço",
                "Validade"
        };

        DefaultTableModel model =
                new DefaultTableModel(colunas, 0);

        ProdutoDAO dao = new ProdutoDAO();

        for (Produto p : dao.listar()) {

            model.addRow(new Object[]{
                    p.getId(),
                    p.getNome(),
                    p.getCategoria(),
                    p.getQuantidade(),
                    p.getPreco(),
                    p.getDataValidade()
            });
        }

        JTable tabela = new JTable(model);

        add(new JScrollPane(tabela), BorderLayout.CENTER);
    }
}