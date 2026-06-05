package controller;

import dao.UsuarioDAO;
import model.Usuario;

import java.util.List;

public class UsuarioController {

    private UsuarioDAO dao;

    public UsuarioController() {
        this.dao = new UsuarioDAO();
    }

    public List<Usuario> listar() {
        return dao.listar();
    }

    public void salvar(Usuario u) {
        dao.salvarLista(u);
    }

    public void remover(int id) {
        dao.remover(id);
    }

    public Usuario login(String username, String senha) {
        return dao.login(username, senha);
    }
}