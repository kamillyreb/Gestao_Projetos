package controller;

import model.Usuario;
import service.DataStore;

import java.util.List;
import java.util.regex.Pattern;

public class UsuarioController {
    private static final Pattern EMAIL_PATTERN = Pattern.compile(
        "^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$"
    );

    private final DataStore dataStore = DataStore.getInstance();

    public List<Usuario> listar() {
        return dataStore.getUsuarios();
    }

    public Resultado cadastrar(String nome, String cpf, String email, String cargo,
                               String login, String senha, String perfil) {
        String nomeLimpo = texto(nome);
        String cpfLimpo = apenasDigitos(cpf);
        String emailLimpo = texto(email);
        String cargoLimpo = texto(cargo);
        String loginLimpo = texto(login);

        if (nomeLimpo.isBlank() || cpfLimpo.isBlank() || emailLimpo.isBlank()
                || cargoLimpo.isBlank() || loginLimpo.isBlank()
                || senha == null || senha.isBlank() || perfil == null) {
            return Resultado.erro("Preencha todos os campos obrigatorios.");
        }

        if (nomeLimpo.split("\\s+").length < 2) {
            return Resultado.erro("Informe nome e sobrenome.");
        }

        if (!EMAIL_PATTERN.matcher(emailLimpo).matches()) {
            return Resultado.erro("E-mail invalido.");
        }

        if (loginLimpo.length() < 3) {
            return Resultado.erro("Login deve ter pelo menos 3 caracteres.");
        }

        if (dataStore.getUsuarios().stream().anyMatch(u -> u.getCpf().equals(cpfLimpo))) {
            return Resultado.erro("CPF ja cadastrado.");
        }

        if (dataStore.getUsuarios().stream().anyMatch(u -> u.getLogin().equals(loginLimpo))) {
            return Resultado.erro("Login ja em uso.");
        }

        dataStore.addUsuario(new Usuario(dataStore.nextUsuarioId(), nomeLimpo, cpfLimpo,
            emailLimpo, cargoLimpo, loginLimpo, senha, perfil));
        return Resultado.ok("Usuario cadastrado.");
    }

    public void remover(int id) {
        dataStore.removeUsuario(id);
    }

    private String texto(String valor) {
        return valor == null ? "" : valor.trim();
    }

    private String apenasDigitos(String valor) {
        return texto(valor).replaceAll("\\D", "");
    }
}
