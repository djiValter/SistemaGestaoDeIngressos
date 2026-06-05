package view.panels;

import dao.AbateDAO;
import model.Abate;
import model.Produto;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class AbatePanel extends JPanel {

    private JTable tabela;
    private DefaultTableModel model;
    private AbateDAO dao = new AbateDAO();

    public AbatePanel() {

        setLayout(new BorderLayout());

        model = new DefaultTableModel();

        model.addColumn("ID");
        model.addColumn("Produto");
        model.addColumn("Qtd");
        model.addColumn("Motivo");
        model.addColumn("Perda");

        tabela = new JTable(model);

        JButton btnAtualizar = new JButton("Atualizar");

        btnAtualizar.addActionListener(e -> carregarDados());

        add(new JScrollPane(tabela), BorderLayout.CENTER);
        add(btnAtualizar, BorderLayout.SOUTH);

        carregarDados();
    }

    private void carregarDados() {

        model.setRowCount(0);

        for (Abate a : dao.listar()) {

            model.addRow(new Object[]{
                    a.getId(),
                    a.getNomeProduto(),
                    a.getQuantidade(),
                    a.getMotivo(),
                    a.getValorPerda()
            });
        }
    }

}