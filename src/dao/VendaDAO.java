package dao;

import model.Venda;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class VendaDAO {

    private final String ARQUIVO = "dados/vendas.txt";

    public void salvar(Venda v) {

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(ARQUIVO, true))) {

            bw.write(
                    v.getId() + ";" +
                            v.getNomeProduto() + ";" +
                            v.getQuantidade() + ";" +
                            v.getPrecoUnitario() + ";" +
                            v.getTotal()
            );

            bw.newLine();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // ================= LISTAR =================
    public List<Venda> listar() {

        List<Venda> lista = new ArrayList<>();

        File file = new File(ARQUIVO);

        if (!file.exists()) {
            return lista;
        }

        try (BufferedReader br = new BufferedReader(new FileReader(ARQUIVO))) {

            String linha;

            while ((linha = br.readLine()) != null) {

                String[] d = linha.split(";");

                Venda v = new Venda(
                        Integer.parseInt(d[0]),   // id
                        0,                        // produtoId (não estás a guardar ainda)
                        d[1],                     // nomeProduto
                        Integer.parseInt(d[2]),   // quantidade
                        Double.parseDouble(d[3]), // precoUnitario
                        Double.parseDouble(d[4])  // total
                );

                lista.add(v);
            }

        } catch (IOException e) {
            e.printStackTrace();
        }

        return lista;
    }
}