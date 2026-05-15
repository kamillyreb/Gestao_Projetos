package controller;

import model.Usuario;
import service.DataStore;

public class AuthController {
    private final DataStore dataStore = DataStore.getInstance();

    public Usuario autenticar(String login, String senha) {
        String loginNormalizado = texto(login);
        if (loginNormalizado.isBlank() || senha == null || senha.isBlank()) {
            return null;
        }

        return dataStore.getUsuarios().stream()
            .filter(u -> u.getLogin().equals(loginNormalizado) && u.getSenha().equals(senha))
            .findFirst()
            .orElse(null);
    }

    public Resultado cadastrar(String nome, String cpf, String email, String cargo,
                               String login, String senha, String perfil) {
        return new UsuarioController().cadastrar(nome, cpf, email, cargo, login, senha, perfil);
    }

    private String texto(String valor) {
        return valor == null ? "" : valor.trim();
    }
}
