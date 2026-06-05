package dao;

import model.Abate;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class AbateDAO {

    private final String ARQUIVO = "dados/abates.txt";

    public void salvar(Abate a) {

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(ARQUIVO, true))) {

            bw.write(
                    a.getId() + ";" +
                            a.getProdutoId() + ";" +
                            a.getNomeProduto() + ";" +
                            a.getQuantidade() + ";" +
                            a.getMotivo() + ";" +
                            a.getValorPerda()
            );

            bw.newLine();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }


    // ================= LISTAR =================
    public List<Abate> listar() {

        List<Abate> lista = new ArrayList<>();

        File file = new File(ARQUIVO);

        if (!file.exists()) {
            return lista;
        }

        try (BufferedReader br = new BufferedReader(new FileReader(ARQUIVO))) {

            String linha;

            while ((linha = br.readLine()) != null) {

                String[] d = linha.split(";");

                Abate a = new Abate(
                        Integer.parseInt(d[0]), // id
                        Integer.parseInt(d[1]), // produtoId
                        d[2],                   // nomeProduto
                        Integer.parseInt(d[3]), // quantidade
                        d[4],                   // motivo
                        Double.parseDouble(d[5])// valorPerda
                );

                lista.add(a);
            }

        } catch (IOException e) {
            e.printStackTrace();
        }

        return lista;
    }
}