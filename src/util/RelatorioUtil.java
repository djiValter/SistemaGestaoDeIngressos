package util;

import dao.ProdutoDAO;
import model.Produto;

public class RelatorioUtil {

    public static void produtosEmStock() {

        ProdutoDAO dao = new ProdutoDAO();

        System.out.println("=== PRODUTOS EM STOCK ===");

        for (Produto p : dao.listar()) {

            System.out.println(
                    p.getNome() + " | Qtd: " + p.getQuantidade()
            );
        }
    }
}