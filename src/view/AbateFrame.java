package view;

import controller.ProdutoController;

import javax.swing.*;
import java.awt.*;

public class AbateFrame extends JFrame {

    private ProdutoController controller = new ProdutoController();

    public AbateFrame() {

        setTitle("Abate de Produtos");
        setSize(400, 250);
        setLocationRelativeTo(null);
        setLayout(new GridLayout(4, 2));

        JTextField txtId = new JTextField();
        JTextField txtQtd = new JTextField();
        JTextField txtMotivo = new JTextField();

        JButton btnAbater = new JButton("Abater");

        add(new JLabel("ID Produto:"));
        add(txtId);

        add(new JLabel("Quantidade:"));
        add(txtQtd);

        add(new JLabel("Motivo (VENCIDO/DANIFICADO):"));
        add(txtMotivo);

        add(btnAbater);

        btnAbater.addActionListener(e -> {

            try {

                int id = Integer.parseInt(txtId.getText());
                int qtd = Integer.parseInt(txtQtd.getText());
                String motivo = txtMotivo.getText();

                boolean ok = controller.abater(id, qtd, motivo);

                if (ok) {
                    JOptionPane.showMessageDialog(this, "Abate realizado!");
                } else {
                    JOptionPane.showMessageDialog(this, "Erro no abate!");
                }

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Erro!");
            }

        });

        setVisible(true);
    }
}