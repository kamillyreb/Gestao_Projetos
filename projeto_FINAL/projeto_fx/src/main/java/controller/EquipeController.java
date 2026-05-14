package controller;

import model.Equipe;
import model.Usuario;
import service.DataStore;

import java.util.List;

public class EquipeController {
    private final DataStore dataStore = DataStore.getInstance();

    public List<Equipe> listar() {
        return dataStore.getEquipes();
    }

    public List<Usuario> listarUsuarios() {
        return dataStore.getUsuarios();
    }

    public Resultado cadastrar(String nome, String descricao) {
        String nomeLimpo = texto(nome);
        if (nomeLimpo.isBlank()) {
            return Resultado.erro("Informe o nome da equipe.");
        }

        dataStore.addEquipe(new Equipe(dataStore.nextEquipeId(), nomeLimpo, texto(descricao)));
        return Resultado.ok("Equipe cadastrada.");
    }

    public void remover(int id) {
        dataStore.removeEquipe(id);
    }

    public Resultado adicionarMembro(Equipe equipe, Usuario usuario) {
        if (equipe == null || usuario == null) {
            return Resultado.erro("Selecione equipe e usuario.");
        }

        equipe.adicionarMembro(usuario);
        return Resultado.ok("Membro adicionado.");
    }

    public Resultado removerMembro(Equipe equipe, Usuario usuario) {
        if (equipe == null || usuario == null) {
            return Resultado.erro("Selecione equipe e membro.");
        }

        equipe.removerMembro(usuario);
        return Resultado.ok("Membro removido.");
    }

    private String texto(String valor) {
        return valor == null ? "" : valor.trim();
    }
}
