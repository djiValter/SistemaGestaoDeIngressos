package view;

import model.Usuario;
import view.panels.*;

import javax.swing.*;
import java.awt.*;

public class AdminFrame extends JFrame {
    private Usuario usuario;
    private JPanel contentPanel;


    public AdminFrame(Usuario usuario){
        this.usuario = usuario;

        setTitle("Menu - " + usuario.getNivel());
        setSize(1200, 700);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        setLayout(new BorderLayout());

        criarSidebar();
        criarContentPanel();

        setVisible(true);

    }

    private void criarSidebar() {

        JPanel sidebar = new JPanel();

        sidebar.setPreferredSize(new Dimension(250, 0));
        sidebar.setLayout(new GridLayout(8, 1, 5, 5));

        JButton btnDashboard = new JButton("Dashboard");
        JButton btnProdutos = new JButton("Produtos");
        JButton btnUsuarios = new JButton("Utilizadores");
        JButton btnVendas = new JButton("Vendas");
        JButton btnAbates = new JButton("Abates");
        JButton btnRelatorios = new JButton("Relatórios Variados");
        JButton btnSair = new JButton("Sair");

        sidebar.add(btnDashboard);
        sidebar.add(btnProdutos);
        sidebar.add(btnUsuarios);
        sidebar.add(btnVendas);
        sidebar.add(btnAbates);
        sidebar.add(btnRelatorios);
        sidebar.add(btnSair);

        add(sidebar, BorderLayout.WEST);

        btnDashboard.addActionListener(e -> mostrar(new DashboardPanel()));

        btnProdutos.addActionListener(e -> mostrar(new ProdutoPanel()));

        btnUsuarios.addActionListener(e -> mostrar(new UsuarioPanel()));

        btnVendas.addActionListener(e -> mostrar(new VendaPanel()));

        btnAbates.addActionListener(e -> mostrar(new AbatePanel()));

        btnRelatorios.addActionListener(e -> mostrar(new RelatorioPanel()));

        btnSair.addActionListener(e -> {
            dispose();
            new LoginFrame();
        });
    }

    private void criarContentPanel() {

        contentPanel = new JPanel(new BorderLayout());

        contentPanel.add(
                new JLabel(
                        "Bem-vindo ao Sistema de Gestão",
                        SwingConstants.CENTER
                ),
                BorderLayout.CENTER
        );

        add(contentPanel, BorderLayout.CENTER);
    }

    // ================= TROCA DE PAINEL =================
    private void mostrar(JPanel panel) {

        contentPanel.removeAll();

        contentPanel.add(panel, BorderLayout.CENTER);

        contentPanel.revalidate();
        contentPanel.repaint();
    }

//    public static void main(String[] args) {
//        SwingUtilities.invokeLater(AdminFrame::new);
//    }
}
