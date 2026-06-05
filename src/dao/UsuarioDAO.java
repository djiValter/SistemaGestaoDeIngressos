package dao;

import model.Usuario;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class UsuarioDAO {
    private final String ARQUIVO = "dados/usuarios.txt";

    public UsuarioDAO() {
        criarAdminSeNaoExistir();
    }

    public void salvar(List<Usuario> lista) {

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(ARQUIVO))) {

            for (Usuario u : lista) {

                bw.write(
                        u.getId() + ";" +
                                u.getNome() + ";" +
                                u.getUsername() + ";" +
                                u.getSenha() + ";" +
                                u.getNivel()
                );

                bw.newLine();
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void salvarLista(Usuario u) {

        List<Usuario> lista = listar();

        lista.add(u);

        salvar(lista);
    }

    public List<Usuario> listar() {

        List<Usuario> lista = new ArrayList<>();

        File file = new File(ARQUIVO);

        // 🔥 1. Se não existir ficheiro, retorna lista vazia
        if (!file.exists()) {
            return lista;
        }

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {

            String linha;

            while ((linha = br.readLine()) != null) {

                // 🔥 2. Ignorar linhas vazias
                if (linha.trim().isEmpty()) {
                    continue;
                }

                String[] d = linha.split(";");

                // 🔥 3. Validar estrutura
                if (d.length < 5) {
                    System.out.println("Linha inválida ignorada: " + linha);
                    continue;
                }

                try {
                    Usuario u = new Usuario(
                            Integer.parseInt(d[0].trim()),
                            d[1].trim(),
                            d[2].trim(),
                            d[3].trim(),
                            d[4].trim()
                    );

                    lista.add(u);

                } catch (NumberFormatException e) {
                    System.out.println("Erro ao converter ID: " + linha);
                }
            }

        } catch (IOException e) {
            System.out.println("Erro ao ler ficheiro de usuários:");
            e.printStackTrace();
        }

        return lista;
    }


    public void remover(int id) {

        List<Usuario> lista = listar();

        lista.removeIf(u -> u.getId() == id);

        salvar(lista);
    }


    public Usuario login(String username, String senha) {

        for (Usuario u : listar()) {
            if (u.getUsername().equals(username)
                    && u.getSenha().equals(senha)) {
                return u;
            }
        }

        return null;
    }

    private void criarAdminSeNaoExistir() {

        File file = new File(ARQUIVO);

        if (!file.exists()) {
            try {
                file.getParentFile().mkdirs();
                file.createNewFile();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }

        List<Usuario> lista = listar();

        boolean existeAdmin = false;

        for (Usuario u : lista) {
            if (u.getNivel().equalsIgnoreCase("ADMIN")) {
                existeAdmin = true;
                break;
            }
        }

        if (!existeAdmin) {
            criarAdminPadrao();
        }
    }


    private void criarAdminPadrao() {

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(ARQUIVO, true))) {

            bw.write("1;Mercearia;MerceariaDMI;012026;ADMIN");
            bw.newLine();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

}
