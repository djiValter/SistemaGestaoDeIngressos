package dao;

import model.Produto;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class ProdutoDAO {
    private final String ARQUIVO = "dados/produtos.txt";

    public void salvar(Produto produto) {

        try (BufferedWriter bw =
                     new BufferedWriter(
                             new FileWriter(ARQUIVO, true))) {

            bw.write(
                    produto.getId() + ";" +
                            produto.getNome() + ";" +
                            produto.getCategoria() + ";" +
                            produto.getQuantidade() + ";" +
                            produto.getPreco() + ";" +
                            produto.getDataValidade() + ";" +
                            produto.getCodigoFornecedor()
            );

            bw.newLine();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public List<Produto> listar() {

        List<Produto> produtos = new ArrayList<>();

        try (BufferedReader br =
                     new BufferedReader(
                             new FileReader(ARQUIVO))) {

            String linha;

            while ((linha = br.readLine()) != null) {

                String[] dados = linha.split(";");

                String  codigoFornecedor = (dados.length > 6) ? dados[6] : "";

                Produto produto = new Produto(
                        Integer.parseInt(dados[0]),
                        dados[1],
                        dados[2],
                        Integer.parseInt(dados[3]),
                        Double.parseDouble(dados[4]),
                        dados[5],
                        codigoFornecedor
                );

                produtos.add(produto);
            }

        } catch (IOException e) {
            e.printStackTrace();
        }

        return produtos;
    }

    //Gerar ID automático
    public int gerarId() {

        int id = 1;

        for (Produto p : listar()) {
            if (p.getId() >= id) {
                id = p.getId() + 1;
            }
        }

        return id;
    }

    //Buscar produto por ID
    public Produto buscarPorId(int id) {

        for (Produto p : listar()) {
            if (p.getId() == id) {
                return p;
            }
        }

        return null;
    }

    //Atualizar produto
    public void atualizar(Produto produtoAtualizado){
        List<Produto> produtos = listar();

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(ARQUIVO))) {

            for (Produto p : produtos) {

                if (p.getId() == produtoAtualizado.getId()) {

                    bw.write(
                            produtoAtualizado.getId() + ";" +
                                    produtoAtualizado.getNome() + ";" +
                                    produtoAtualizado.getCategoria() + ";" +
                                    produtoAtualizado.getQuantidade() + ";" +
                                    produtoAtualizado.getPreco() + ";" +
                                    produtoAtualizado.getDataValidade() + ";" +
                                    produtoAtualizado.getCodigoFornecedor()
                    );

                } else {

                    bw.write(
                            p.getId() + ";" +
                                    p.getNome() + ";" +
                                    p.getCategoria() + ";" +
                                    p.getQuantidade() + ";" +
                                    p.getPreco() + ";" +
                                    p.getDataValidade() + ";" +
                                    p.getCodigoFornecedor()
                    );
                }

                bw.newLine();
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    //Remover produto (Abate simples)
    public void remover(int id) {

        List<Produto> produtos = listar();

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(ARQUIVO))) {

            for (Produto p : produtos) {

                if (p.getId() != id) {

                    bw.write(
                            p.getId() + ";" +
                                    p.getNome() + ";" +
                                    p.getCategoria() + ";" +
                                    p.getQuantidade() + ";" +
                                    p.getPreco() + ";" +
                                    p.getDataValidade() + ";" +
                                    p.getDataValidade() + ";" +
                                    p.getCodigoFornecedor()
                    );

                    bw.newLine();
                }
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
