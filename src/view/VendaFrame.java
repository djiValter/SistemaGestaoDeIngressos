package view;

import controller.ProdutoController;

import javax.swing.*;
import java.awt.*;

public class VendaFrame extends JFrame {
    private ProdutoController controller = new ProdutoController();

    public VendaFrame(){
        setTitle("Vendas");
        setSize(400, 250);
        setLocationRelativeTo(null);
        setLayout(new GridLayout(4, 2));

        JTextField txtId = new JTextField();
        JTextField txtQtd = new JTextField();

        JButton btnVender = new JButton("Vender");

        add(new JLabel("ID Produto:"));
        add(txtId);

        add(new JLabel("Quantidade:"));
        add(txtQtd);

        add(btnVender);

        btnVender.addActionListener(e -> {

            try {

                int id = Integer.parseInt(txtId.getText());
                int qtd = Integer.parseInt(txtQtd.getText());

                boolean ok = controller.vender(id, qtd);

                if (ok) {
                    JOptionPane.showMessageDialog(this, "Venda realizada com sucesso!");
                } else {
                    JOptionPane.showMessageDialog(this, "Stock insuficiente ou produto inexistente!");
                }

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Erro na venda!");
            }

        });

        setVisible(true);
    }
}
