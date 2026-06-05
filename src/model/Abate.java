package model;

public class Abate {

    private int id;
    private int produtoId;
    private String nomeProduto;
    private int quantidade;
    private String motivo; // VENCIDO, DANIFICADO
    private double valorPerda;

    public Abate() {}

    public Abate(int id, int produtoId, String nomeProduto,
                 int quantidade, String motivo, double valorPerda) {
        this.id = id;
        this.produtoId = produtoId;
        this.nomeProduto = nomeProduto;
        this.quantidade = quantidade;
        this.motivo = motivo;
        this.valorPerda = valorPerda;
    }

    public int getId() { return id; }
    public int getProdutoId() { return produtoId; }
    public String getNomeProduto() { return nomeProduto; }
    public int getQuantidade() { return quantidade; }
    public String getMotivo() { return motivo; }
    public double getValorPerda() { return valorPerda; }
}