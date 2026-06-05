package model;

import java.time.LocalDate;

public class Produto {
    private int id;
    private String nome;
    private String categoria;
    private int quantidade;
    private double preco;
    private String dataValidade;
    private String codigoFornecedor;

    //private LocalDate dataEntrada;
    public Produto() {
    }

    public Produto(int id, String nome, String categoria, int quantidade, double preco, String dataValidade, String codigoFornecedor) {
        this.id = id;
        this.nome = nome;
        this.categoria = categoria;
        this.quantidade = quantidade;
        this.preco = preco;
        this.dataValidade = dataValidade;
        this.codigoFornecedor = codigoFornecedor;
    }

    public int getId() {return id;}

    public void setId(int id) {this.id = id;}

    public String getNome() {return nome;}

    public void setNome(String nome) {this.nome = nome;}

    public String getCategoria() {return categoria;}

    public void setCategoria(String categoria) {this.categoria = categoria;}

    public int getQuantidade() {return quantidade;}

    public void setQuantidade(int quantidade) {this.quantidade = quantidade;}

    public double getPreco() {return preco;}

    public void setPreco(double preco) {this.preco = preco;}

    public String getDataValidade() {return dataValidade;}

    public String getCodigoFornecedor() {return codigoFornecedor;}

    public void setCodigoFornecedor()  {this.codigoFornecedor  = codigoFornecedor;}


    @Override
    public String toString() {
        return "Produto{" +
                "id=" + id +
                ", nome='" + nome + '\'' +
                ", categoria='" + categoria + '\'' +
                ", quantidade=" + quantidade +
                ", preco=" + preco +
                ", preco=" + dataValidade+
                ", codigoFornecedor='" + codigoFornecedor+ '\'' +
                '}';
    }
}
