package model;

public class Venda {

    private int id;
    private int produtoId;
    private String nomeProduto;
    private int quantidade;
    private double precoUnitario;
    private double total;

    public Venda() {}

    public Venda(int id, int produtoId, String nomeProduto, int quantidade, double precoUnitario, double total) {
        this.id = id;
        this.produtoId = produtoId;
        this.nomeProduto = nomeProduto;
        this.quantidade = quantidade;
        this.precoUnitario = precoUnitario;
        this.total = total;
    }

    public int getId() { return id; }
    public int getProdutoId() { return produtoId; }
    public String getNomeProduto() { return nomeProduto; }
    public int getQuantidade() { return quantidade; }
    public double getPrecoUnitario() { return precoUnitario; }
    public double getTotal() { return total; }
}