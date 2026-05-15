package service;

import model.AlocacaoProjeto;
import model.Equipe;
import model.Projeto;
import model.Tarefa;
import model.Usuario;

import java.util.ArrayList;
import java.util.List;

public class DataStore {
    private static DataStore instance;

    private final List<Usuario> usuarios = new ArrayList<>();
    private final List<Projeto> projetos = new ArrayList<>();
    private final List<Equipe> equipes = new ArrayList<>();
    private final List<Tarefa> tarefas = new ArrayList<>();
    private final List<AlocacaoProjeto> alocacoes = new ArrayList<>();

    private int nextUsuarioId = 1;
    private int nextProjetoId = 1;
    private int nextEquipeId = 1;
    private int nextTarefaId = 1;

    private DataStore() {
    }

    public static DataStore getInstance() {
        if (instance == null) {
            instance = new DataStore();
        }
        return instance;
    }

    public int nextUsuarioId() {
        return nextUsuarioId++;
    }

    public List<Usuario> getUsuarios() {
        return usuarios;
    }

    public void addUsuario(Usuario usuario) {
        usuarios.add(usuario);
    }

    public boolean removeUsuario(int id) {
        Usuario usuario = findUsuario(id);
        if (usuario == null) {
            return false;
        }
        equipes.forEach(equipe -> equipe.removerMembro(usuario));
        tarefas.removeIf(tarefa ->
            tarefa.getResponsavel().getId() == id || tarefa.getProjeto().getGerente().getId() == id);
        alocacoes.removeIf(alocacao -> alocacao.getProjeto().getGerente().getId() == id);
        projetos.removeIf(projeto -> projeto.getGerente().getId() == id);
        return usuarios.remove(usuario);
    }

    public Usuario findUsuario(int id) {
        return usuarios.stream().filter(usuario -> usuario.getId() == id).findFirst().orElse(null);
    }

    public int nextProjetoId() {
        return nextProjetoId++;
    }

    public List<Projeto> getProjetos() {
        return projetos;
    }

    public void addProjeto(Projeto projeto) {
        projetos.add(projeto);
    }

    public boolean removeProjeto(int id) {
        tarefas.removeIf(tarefa -> tarefa.getProjeto().getId() == id);
        alocacoes.removeIf(alocacao -> alocacao.getProjeto().getId() == id);
        return projetos.removeIf(projeto -> projeto.getId() == id);
    }

    public Projeto findProjeto(int id) {
        return projetos.stream().filter(projeto -> projeto.getId() == id).findFirst().orElse(null);
    }

    public int nextEquipeId() {
        return nextEquipeId++;
    }

    public List<Equipe> getEquipes() {
        return equipes;
    }

    public void addEquipe(Equipe equipe) {
        equipes.add(equipe);
    }

    public boolean removeEquipe(int id) {
        alocacoes.removeIf(alocacao -> alocacao.getEquipe().getId() == id);
        return equipes.removeIf(equipe -> equipe.getId() == id);
    }

    public Equipe findEquipe(int id) {
        return equipes.stream().filter(equipe -> equipe.getId() == id).findFirst().orElse(null);
    }

    public int nextTarefaId() {
        return nextTarefaId++;
    }

    public List<Tarefa> getTarefas() {
        return tarefas;
    }

    public void addTarefa(Tarefa tarefa) {
        tarefas.add(tarefa);
    }

    public boolean removeTarefa(int id) {
        return tarefas.removeIf(tarefa -> tarefa.getId() == id);
    }

    public Tarefa findTarefa(int id) {
        return tarefas.stream().filter(tarefa -> tarefa.getId() == id).findFirst().orElse(null);
    }

    public List<AlocacaoProjeto> getAlocacoes() {
        return alocacoes;
    }

    public void addAlocacao(AlocacaoProjeto alocacao) {
        alocacoes.add(alocacao);
    }

    public boolean existeAlocacao(int equipeId, int projetoId) {
        return alocacoes.stream().anyMatch(alocacao ->
            alocacao.getEquipe().getId() == equipeId && alocacao.getProjeto().getId() == projetoId);
    }
}
