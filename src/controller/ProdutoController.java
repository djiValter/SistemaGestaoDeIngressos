package controller;

import dao.ProdutoDAO;
import dao.VendaDAO;
import model.Produto;
import model.Venda;
import dao.AbateDAO;
import model.Abate;

import java.util.List;

public class ProdutoController {
    private ProdutoDAO dao = new ProdutoDAO();
    private VendaDAO vendaDAO = new VendaDAO();
    private AbateDAO abateDAO = new AbateDAO();

    public void cadastrarProduto(String nome, String categoria, int quantidade, double preco, String validade, String codigoFornecedor) {
        Produto p = new Produto(
                dao.gerarId(),
                nome,
                categoria,
                quantidade,
                preco,
                validade,
                codigoFornecedor
        );

        dao.salvar(p);
    }

    public List<Produto> listar() {
        return dao.listar();
    }

    public Produto buscar(int id) {
        return dao.buscarPorId(id);
    }

    public void atualizar(Produto p) {
        dao.atualizar(p);
    }

    public void remover(int id) {

        Produto p = dao.buscarPorId(id);

        if (p != null) {

            Abate a = new Abate(
                    gerarIdAbate(),
                    p.getId(),
                    p.getNome(),
                    p.getQuantidade(),
                    "REMOVIDO",
                    p.getQuantidade() * p.getPreco()
            );

            abateDAO.salvar(a);
        }

        dao.remover(id);
    }


    private int gerarIdAbate() {

        int id = 1;

        for (Abate a : new dao.AbateDAO().listar()) {
            if (a.getId() >= id) {
                id = a.getId() + 1;
            }
        }

        return id;
    }


    public boolean abater(int produtoId, int quantidade, String motivo) {

        Produto p = dao.buscarPorId(produtoId);

        if (p == null) return false;

        if (p.getQuantidade() < quantidade) return false;

        // reduzir stock
        p.setQuantidade(p.getQuantidade() - quantidade);
        dao.atualizar(p);

        // calcular perda
        double perda = quantidade * p.getPreco();

        Abate a = new Abate(
                gerarIdAbate(),
                p.getId(),
                p.getNome(),
                quantidade,
                motivo,
                perda
        );

        abateDAO.salvar(a);

        return true;
    }



    private int gerarIdVenda() {

        int id = 1;

        for (Venda v : vendaDAO.listar()) {

            if (v.getId() >= id) {
                id = v.getId() + 1;
            }
        }

        return id;
    }


    public boolean vender(int produtoId, int quantidade) {

        Produto p = dao.buscarPorId(produtoId);

        if (p == null) {
            return false;
        }

        if (quantidade <= 0) {
            return false;
        }

        if (p.getQuantidade() < quantidade) {
            return false;
        }

        // ================= REDUZ STOCK =================
        p.setQuantidade(p.getQuantidade() - quantidade);
        dao.atualizar(p);

        // ================= CRIAR VENDA =================
        double precoUnitario = p.getPreco();
        double total = precoUnitario * quantidade;

        Venda venda = new Venda(
                gerarIdVenda(),
                p.getId(),
                p.getNome(),
                quantidade,
                precoUnitario,
                total
        );

        vendaDAO.salvar(venda);

        return true;
    }
}
