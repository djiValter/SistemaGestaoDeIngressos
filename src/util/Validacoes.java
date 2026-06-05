package util;

import javax.swing.*;
import java.time.LocalDate;

public class Validacoes {

    // ================= OBRIGATÓRIO =================
    public static boolean vazio(String valor, String campo) {
        if (valor == null || valor.trim().isEmpty()) {
            JOptionPane.showMessageDialog(null, campo + " é obrigatório!");
            return true;
        }
        return false;
    }

    // ================= INTEIRO =================
    public static Integer validarInteiro(String valor, String campo) {
        try {
            int v = Integer.parseInt(valor);
            return v;
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, campo + " inválido!");
            return null;
        }
    }

    // ================= DOUBLE =================
    public static Double validarDouble(String valor, String campo) {
        try {
            double v = Double.parseDouble(valor);
            return v;
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, campo + " inválido!");
            return null;
        }
    }

    // ================= MAIOR QUE ZERO =================
    public static boolean maiorQueZero(Number valor, String campo) {
        if (valor.doubleValue() <= 0) {
            JOptionPane.showMessageDialog(null, campo + " deve ser maior que zero!");
            return false;
        }
        return true;
    }

    // ================= EMAIL =================
    public static boolean email(String valor) {
        if (valor == null || !valor.matches("^[\\w.-]+@[\\w.-]+\\.[a-zA-Z]{2,6}$")) {
            JOptionPane.showMessageDialog(null, "Email inválido!");
            return false;
        }
        return true;
    }

    // ================= SENHA FORTE =================
    public static boolean senha(String valor) {
        if (valor == null || !valor.matches("^(?=.*[A-Z])(?=.*[0-9]).{6,}$")) {
            JOptionPane.showMessageDialog(null,
                    "Senha deve ter pelo menos 6 caracteres, 1 número e 1 letra maiúscula!");
            return false;
        }
        return true;
    }

    // ================= TEXTO (SÓ LETRAS) =================
    public static boolean texto(String valor, String campo) {
        if (valor == null || !valor.matches("[a-zA-ZáàâãéèêíóôõúçÁÀÂÃÉÈÍÓÔÕÚÇ ]+")) {
            JOptionPane.showMessageDialog(null, campo + " inválido!");
            return false;
        }
        return true;
    }

    // ================= DATA =================
    public static boolean data(String valor) {
        try {
            LocalDate.parse(valor);
            return true;
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Data inválida!");
            return false;
        }
    }


    //Como usar (exemplo real no teu ProdutoPanel)
    //import util.Validacoes;

    //Exemplo no botão:

    {/*btnAdd.addActionListener(e -> {

        String nome = txtNome.getText();
        String qtdStr = txtQuantidade.getText();
        String precoStr = txtPreco.getText();

        if (Validacoes.vazio(nome, "Nome")) return;

        Integer qtd = Validacoes.validarInteiro(qtdStr, "Quantidade");
        if (qtd == null) return;

        if (!Validacoes.maiorQueZero(qtd, "Quantidade")) return;

        Double preco = Validacoes.validarDouble(precoStr, "Preço");
        if (preco == null) return;

        if (!Validacoes.maiorQueZero(preco, "Preço")) return;

        controller.cadastrarProduto(
                nome,
                txtCategoria.getText(),
                qtd,
                preco,
                txtValidade.getText()
        );
    }); */}
}