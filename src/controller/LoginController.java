package controller;

//Responsável por:
//autenticar()

import dao.UsuarioDAO;
import model.Usuario;

public class LoginController {
    private UsuarioDAO usuarioDAO;

    public LoginController() {
        usuarioDAO = new UsuarioDAO();
    }

    public Usuario login(String email, String senha) {
        return usuarioDAO.login(email, senha);

    }


}
