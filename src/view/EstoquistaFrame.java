package view;

import model.Usuario;
import view.panels.AbatePanel;
import view.panels.ProdutoPanel;
import view.panels.StockPanel;

import javax.swing.*;
import java.awt.*;

public class EstoquistaFrame extends JFrame {

    private JPanel painelCentral;

    public EstoquistaFrame(Usuario usuario) {

        setTitle("Estoquista - " + usuario.getNome());

        setSize(1200, 700);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        setLayout(new BorderLayout());

        // Sidebar
        JPanel sidebar = new JPanel();
        sidebar.setPreferredSize(new Dimension(220, 0));
        sidebar.setLayout(new GridLayout(10, 1));

        JButton btnProdutos = new JButton("Produtos");
        JButton btnAbates = new JButton("Abates");
        JButton btnStock = new JButton("Stock");
        JButton btnSair = new JButton("Sair");

        sidebar.add(btnProdutos);
        sidebar.add(btnAbates);
        sidebar.add(btnStock);
        sidebar.add(btnSair);

        add(sidebar, BorderLayout.WEST);

        // Painel central
        painelCentral = new JPanel(new BorderLayout());

        add(painelCentral, BorderLayout.CENTER);

        mostrar(new JLabel(
                "Bem-vindo ao Painel do Estoquista",
                SwingConstants.CENTER
        ));

        btnProdutos.addActionListener(e ->
                mostrar(new ProdutoPanel(usuario)));

        btnAbates.addActionListener(e ->
                mostrar(new AbatePanel()));

        btnStock.addActionListener(e ->
                mostrar(new StockPanel()));

        btnSair.addActionListener(e -> {
            dispose();
            new LoginFrame();
        });

        setVisible(true);
    }

    private void mostrar(Component componente) {

        painelCentral.removeAll();

        painelCentral.add(componente, BorderLayout.CENTER);

        painelCentral.revalidate();
        painelCentral.repaint();
    }
}