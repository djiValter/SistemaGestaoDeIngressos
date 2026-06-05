package view;

import controller.LoginController;
import dao.UsuarioDAO;
import model.Usuario;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.ActionEvent;


public class LoginFrame extends JFrame {
    private JTextField txtEmail;
    private JPasswordField txtSenha;
    private JButton btnLogin;
    private JCheckBox chkMostrarSenha;
    private LoginController loginController;

    public LoginFrame(){
        new UsuarioDAO();
        loginController = new LoginController();

        setTitle("Sistema de Mercadorias");
        //setSize(400, 550);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null); // centraliza a tela
        setUndecorated(true); // remove bordas padrão
        setLayout(new BorderLayout());

        initUI();

        setVisible(true);
    }

    public void initUI(){
        // Painel principal
        setTitle("Login - Sistema Mercadorias");
        setSize(900, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setResizable(false);

        JPanel panelPrincipal = new JPanel(new GridLayout(1, 2));

        // Painel esquerdo (azul)
        JPanel panelEsquerdo = new JPanel();
        panelEsquerdo.setBackground(new Color(65, 105, 225));
        panelEsquerdo.setLayout(new BoxLayout(panelEsquerdo, BoxLayout.Y_AXIS));
        panelEsquerdo.setBorder(new EmptyBorder(80, 40, 40, 40));

        ImageIcon originalIcon = new ImageIcon(getClass().getResource("/view/Logo.png"));
        Image scaledImage = originalIcon.getImage().getScaledInstance(400, 250, Image.SCALE_SMOOTH); // ajuste o tamanho aqui
        ImageIcon scaledIcon = new ImageIcon(scaledImage);
        JLabel lblLogo = new JLabel(scaledIcon);
        lblLogo.setAlignmentX(Component.CENTER_ALIGNMENT);
        panelEsquerdo.add(lblLogo);

        panelEsquerdo.add(Box.createVerticalStrut(100));
        panelEsquerdo.add(Box.createVerticalStrut(20));


        // Painel direito (branco)
        JPanel panelDireito = new JPanel(new GridBagLayout());
        panelDireito.setBackground(Color.WHITE);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel lblEmail = new JLabel("Email address:");
        lblEmail.setFont(new Font("Segoe UI", Font.BOLD, 14));
        gbc.gridx = 0;
        gbc.gridy = 0;
        panelDireito.add(lblEmail, gbc);

        txtEmail = new JTextField();
        styleTextField(txtEmail);
        gbc.gridy = 1;
        panelDireito.add(txtEmail, gbc);

        JLabel lblSenha = new JLabel("Password:");
        lblSenha.setFont(new Font("Segoe UI", Font.BOLD, 14));
        gbc.gridy = 2;
        panelDireito.add(lblSenha, gbc);

        txtSenha = new JPasswordField();
        styleTextField(txtSenha);
        gbc.gridy = 3;
        panelDireito.add(txtSenha, gbc);

        chkMostrarSenha = new JCheckBox("Mostrar senha");
        chkMostrarSenha.setBackground(Color.WHITE);
        chkMostrarSenha.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        chkMostrarSenha.addActionListener(e -> txtSenha.setEchoChar(chkMostrarSenha.isSelected() ? (char) 0 : '\u2022'));
        gbc.gridy = 4;
        panelDireito.add(chkMostrarSenha, gbc);

        JPanel panelBotoes = new JPanel();
        panelBotoes.setBackground(Color.WHITE);

        btnLogin = new JButton("ENTRAR");
        styleButton(btnLogin);
        panelBotoes.add(btnLogin);

        gbc.gridy = 5;
        panelDireito.add(panelBotoes, gbc);

        panelPrincipal.add(panelEsquerdo);
        panelPrincipal.add(panelDireito);


        btnLogin.addActionListener(this::loginAction);

        add(panelPrincipal);
    }


    private void styleTextField(JTextField field) {
        field.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        field.setBackground(Color.WHITE);
        field.setBorder(BorderFactory.createLineBorder(new Color(180, 180, 180), 1));
        field.setPreferredSize(new Dimension(300, 40));
    }

    private void styleButton(JButton button) {
        button.setFont(new Font("Segoe UI", Font.BOLD, 14));
        button.setBackground(new Color(65, 105, 225));
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createEmptyBorder(10, 30, 10, 30));
        button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
    }

    private void loginAction(ActionEvent e)  {
        String email = txtEmail.getText().trim();
        String senha = new String(txtSenha.getPassword());

        //int pass = senha.length();

        if (!email.matches("[a-zA-ZáàâãéèêíóôõúçÁÀÂÃÉÈÍÓÔÕÚÇ ]+")) {
            JOptionPane.showMessageDialog(null, "O nome deve conter apenas letras!");
        }

        if (!senha.matches("^(?=.*[A-Z])(?=.*[0-9]).{6,}$")) {
            JOptionPane.showMessageDialog(null,
                    "Senha deve ter 1 número e 1 letra maiúscula!");
        }

        Usuario usuario = loginController.login(email, senha);

        if (usuario != null) {

            JOptionPane.showMessageDialog(this, "Bem-vindo " + usuario.getNome());

            abrirTelaPorNivel(usuario);

            this.dispose();

        } else {
            JOptionPane.showMessageDialog(this, "Login inválido");
        }
    }


    private void abrirTelaPorNivel(Usuario usuario) {

        switch (usuario.getNivel().toUpperCase()) {

            case "ADMIN":
                new AdminFrame(usuario);
                break;

            case "OPERADOR":
                new OperadorFrame(usuario);
                break;

            case "ESTOQUISTA":
                new EstoquistaFrame(usuario);
                break;

            default:
                JOptionPane.showMessageDialog(
                        this,
                        "Nível de acesso desconhecido!"
                );
        }
    }
}
