package view.panels;

import controller.UsuarioController;
import model.Usuario;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class UsuarioPanel extends JPanel {
    private UsuarioController usuario = new UsuarioController();

    private JTable table;
    private DefaultTableModel model;

    public UsuarioPanel() {

        setLayout(new BorderLayout());

        // ================= TABELA =================
        model = new DefaultTableModel();

        model.addColumn("ID");
        model.addColumn("Nome");
        model.addColumn("Username");
        model.addColumn("Senha");
        model.addColumn("Nível");

        table = new JTable(model);

        carregarDados();

        // ================= FORM =================
        JPanel form = new JPanel(new GridLayout(5, 2, 10, 10));

        JTextField txtNome = new JTextField();
        JTextField txtUsername = new JTextField();
        JTextField txtSenha = new JTextField();

        JComboBox<String> cbNivel = new JComboBox<>(new String[]{
                "OPERADOR",
                "ESTOQUISTA"
        });

        JButton btnSalvar = new JButton("Criar");
        JButton btnDelete = new JButton("Remover");

        form.add(new JLabel("Nome:"));
        form.add(txtNome);

        form.add(new JLabel("Username:"));
        form.add(txtUsername);

        form.add(new JLabel("Senha:"));
        form.add(txtSenha);

        form.add(new JLabel("Nível:"));
        form.add(cbNivel);

        form.add(btnSalvar);
        form.add(btnDelete);

        // ================= ACTIONS =================

        btnSalvar.addActionListener(e -> {

            int id = gerarId();

            Usuario u = new Usuario(
                    id,
                    txtNome.getText(),
                    txtUsername.getText(),
                    txtSenha.getText(),
                    cbNivel.getSelectedItem().toString()
            );

            salvar(u);
            carregarDados();
        });

        btnDelete.addActionListener(e -> {

            int row = table.getSelectedRow();

            if (row == -1) {
                JOptionPane.showMessageDialog(this, "Selecione um utilizador!");
                return;
            }

            int id = (int) table.getValueAt(row, 0);

            remover(id);
            carregarDados();
        });

        add(new JScrollPane(table), BorderLayout.CENTER);
        add(form, BorderLayout.SOUTH);
    }

    // ================= CARREGAR =================
    private void carregarDados() {

        model.setRowCount(0);

        for (Usuario u : usuario.listar()) {

            model.addRow(new Object[]{
                    u.getId(),
                    u.getNome(),
                    u.getUsername(),
                    u.getSenha(),
                    u.getNivel()
            });
        }
    }

    // ================= SALVAR =================
    private void salvar(Usuario u) {

        usuario.salvar(u);
    }

    // ================= REMOVER =================
    private void remover(int id) {

        usuario.remover(id);
    }

    // ================= GERAR ID =================
    private int gerarId() {

        int max = 0;

        for (Usuario u : usuario.listar()) {

            if (u.getId() > max) {
                max = u.getId();
            }
        }

        return max + 1;
    }
}