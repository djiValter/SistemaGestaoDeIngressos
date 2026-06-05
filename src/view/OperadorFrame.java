package view;

import model.Usuario;
import view.panels.ConsultaProdutoPanel;
import view.panels.VendaPanel;

import javax.swing.*;
import java.awt.*;

public class OperadorFrame extends JFrame {

    private JPanel painelCentral;

    public OperadorFrame(Usuario usuario) {

        setTitle("Operador - " + usuario.getNome());
        setSize(1200, 700);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        setLayout(new BorderLayout());

        // SIDEBAR
        JPanel sidebar = new JPanel();
        sidebar.setLayout(new GridLayout(10, 1));
        sidebar.setPreferredSize(new Dimension(220, 0));

        JButton btnConsultar = new JButton("Consultar Produtos");
        JButton btnVendas = new JButton("Vendas");
        JButton btnSair = new JButton("Sair");

        sidebar.add(btnConsultar);
        sidebar.add(btnVendas);
        sidebar.add(btnSair);

        add(sidebar, BorderLayout.WEST);

        // PAINEL CENTRAL
        painelCentral = new JPanel(new BorderLayout());
        add(painelCentral, BorderLayout.CENTER);

        // Dashboard inicial
        mostrar(new JLabel("Bem-vindo Operador", SwingConstants.CENTER));

        btnConsultar.addActionListener(e ->
                mostrar(new ConsultaProdutoPanel()));

        btnVendas.addActionListener(e ->
                mostrar(new VendaPanel()));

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