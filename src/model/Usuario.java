package model;

public class Usuario {
    private int id;
    private String nome;
    private String username;
    private String senha;
    private String nivel;

    public Usuario() {}

    public Usuario(int id, String nome, String username, String senha, String nivel) {
        this.id = id;
        this.nome = nome;
        this.username = username;
        this.senha = senha;
        this.nivel = nivel;
    }

    public int getId() { return id; }
    public String getNome() { return nome; }
    public String getUsername() { return username; }
    public String getSenha() { return senha; }
    public String getNivel() { return nivel; }
}
