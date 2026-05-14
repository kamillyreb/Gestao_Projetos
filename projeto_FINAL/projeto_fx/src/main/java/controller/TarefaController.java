package controller;

import model.Projeto;
import model.Tarefa;
import model.Usuario;
import service.DataStore;

import java.time.LocalDate;
import java.util.List;

public class TarefaController {
    private final DataStore dataStore = DataStore.getInstance();

    public List<Tarefa> listar() {
        return dataStore.getTarefas();
    }

    public List<Projeto> listarProjetos() {
        return dataStore.getProjetos();
    }

    public List<Usuario> listarUsuarios() {
        return dataStore.getUsuarios();
    }

    public Resultado cadastrar(String nome, String descricao, LocalDate prazo,
                               String status, Usuario responsavel, Projeto projeto) {
        String nomeLimpo = texto(nome);
        if (nomeLimpo.isBlank() || prazo == null || status == null || responsavel == null || projeto == null) {
            return Resultado.erro("Preencha todos os campos obrigatorios.");
        }

        dataStore.addTarefa(new Tarefa(dataStore.nextTarefaId(), nomeLimpo,
            texto(descricao), prazo, status, responsavel, projeto));
        return Resultado.ok("Tarefa cadastrada.");
    }

    public void remover(int id) {
        dataStore.removeTarefa(id);
    }

    private String texto(String valor) {
        return valor == null ? "" : valor.trim();
    }
}
