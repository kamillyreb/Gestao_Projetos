package service;
 
import model.AlocacaoProjeto;
import model.Equipe;
import model.Projeto;
import model.Tarefa;
import model.Usuario;
 
import java.time.LocalDate;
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
        popularDadosTeste();
    }
 
    private void popularDadosTeste() {
 
        // USUARIOS
        Usuario admin = new Usuario(
            nextUsuarioId++,
            "Administrador",
            "000.000.000-01",
            "admin@nexxus.com",
            "Administrador do Sistema",
            "admin",
            "admin123",
            "administrador"
        );
        usuarios.add(admin);
 
        Usuario ricardo = new Usuario(
            nextUsuarioId++,
            "Ricardo Mendes",
            "000.000.000-02",
            "ricardo@nexxus.com",
            "Diretor Geral (CEO)",
            "ricardo",
            "ricardo123",
            "administrador"
        );
        usuarios.add(ricardo);
 
        Usuario fernanda = new Usuario(
            nextUsuarioId++,
            "Fernanda Lima",
            "000.000.000-03",
            "fernanda@nexxus.com",
            "Diretora Financeira",
            "fernanda",
            "fernanda123",
            "gerente"
        );
        usuarios.add(fernanda);
 
        Usuario carlos = new Usuario(
            nextUsuarioId++,
            "Carlos Mendes",
            "000.000.000-04",
            "carlos@nexxus.com",
            "Gerente de Operacoes",
            "carlos",
            "carlos123",
            "gerente"
        );
        usuarios.add(carlos);
 
        Usuario kamilly = new Usuario(
            nextUsuarioId++,
            "Kamilly Souza",
            "000.000.000-05",
            "kamilly@nexxus.com",
            "Analista Financeira",
            "kamilly",
            "kamilly123",
            "colaborador"
        );
        usuarios.add(kamilly);
 
        Usuario lucas = new Usuario(
            nextUsuarioId++,
            "Lucas Oliveira",
            "000.000.000-06",
            "lucas@nexxus.com",
            "Analista de Operacoes",
            "lucas",
            "lucas123",
            "colaborador"
        );
        usuarios.add(lucas);
 
        Usuario ana = new Usuario(
            nextUsuarioId++,
            "Ana Paula",
            "000.000.000-07",
            "ana@nexxus.com",
            "Assistente Operacional",
            "ana",
            "ana123",
            "colaborador"
        );
        usuarios.add(ana);
 
        // EQUIPES
        Equipe equipeFinanceiro = new Equipe(
            nextEquipeId++,
            "Equipe Financeiro",
            "Equipe responsavel pela gestao financeira"
        );
        equipeFinanceiro.adicionarMembro(fernanda);
        equipeFinanceiro.adicionarMembro(kamilly);
        equipes.add(equipeFinanceiro);
 
        Equipe equipeOperacoes = new Equipe(
            nextEquipeId++,
            "Equipe de Operacoes",
            "Equipe responsavel pelas operacoes da empresa"
        );
        equipeOperacoes.adicionarMembro(carlos);
        equipeOperacoes.adicionarMembro(lucas);
        equipeOperacoes.adicionarMembro(ana);
        equipes.add(equipeOperacoes);
 
        // PROJETOS
        Projeto projetoNexxus = new Projeto(
            nextProjetoId++,
            "Plataforma Nexxus",
            "Desenvolvimento da plataforma de gestao de projetos e equipes",
            LocalDate.of(2025, 1, 10),
            LocalDate.of(2025, 12, 31),
            "Em andamento",
            fernanda
        );
        projetos.add(projetoNexxus);
 
        Projeto projetoApp = new Projeto(
            nextProjetoId++,
            "App Mobile Nexxus",
            "Versao mobile da plataforma Nexxus para Android e iOS",
            LocalDate.of(2025, 3, 1),
            LocalDate.of(2025, 9, 30),
            "Em andamento",
            carlos
        );
        projetos.add(projetoApp);
 
        // ALOCACOES
        alocacoes.add(new AlocacaoProjeto(projetoNexxus, equipeFinanceiro));
        alocacoes.add(new AlocacaoProjeto(projetoApp, equipeOperacoes));
    }
 
    public static DataStore getInstance() {
        if (instance == null) {
            instance = new DataStore();
        }
        return instance;
    }
 
    public int nextUsuarioId() { return nextUsuarioId++; }
    public List<Usuario> getUsuarios() { return usuarios; }
    public void addUsuario(Usuario usuario) { usuarios.add(usuario); }
 
    public boolean removeUsuario(int id) {
        Usuario usuario = findUsuario(id);
        if (usuario == null) return false;
        equipes.forEach(equipe -> equipe.removerMembro(usuario));
        tarefas.removeIf(tarefa ->
            tarefa.getResponsavel().getId() == id ||
            tarefa.getProjeto().getGerente().getId() == id);
        alocacoes.removeIf(alocacao -> alocacao.getProjeto().getGerente().getId() == id);
        projetos.removeIf(projeto -> projeto.getGerente().getId() == id);
        return usuarios.remove(usuario);
    }
 
    public Usuario findUsuario(int id) {
        return usuarios.stream().filter(u -> u.getId() == id).findFirst().orElse(null);
    }
 
    public int nextProjetoId() { return nextProjetoId++; }
    public List<Projeto> getProjetos() { return projetos; }
    public void addProjeto(Projeto projeto) { projetos.add(projeto); }
 
    public boolean removeProjeto(int id) {
        tarefas.removeIf(tarefa -> tarefa.getProjeto().getId() == id);
        alocacoes.removeIf(alocacao -> alocacao.getProjeto().getId() == id);
        return projetos.removeIf(projeto -> projeto.getId() == id);
    }
 
    public Projeto findProjeto(int id) {
        return projetos.stream().filter(p -> p.getId() == id).findFirst().orElse(null);
    }
 
    public int nextEquipeId() { return nextEquipeId++; }
    public List<Equipe> getEquipes() { return equipes; }
    public void addEquipe(Equipe equipe) { equipes.add(equipe); }
 
    public boolean removeEquipe(int id) {
        alocacoes.removeIf(alocacao -> alocacao.getEquipe().getId() == id);
        return equipes.removeIf(equipe -> equipe.getId() == id);
    }
 
    public Equipe findEquipe(int id) {
        return equipes.stream().filter(e -> e.getId() == id).findFirst().orElse(null);
    }
 
    public int nextTarefaId() { return nextTarefaId++; }
    public List<Tarefa> getTarefas() { return tarefas; }
    public void addTarefa(Tarefa tarefa) { tarefas.add(tarefa); }
 
    public boolean removeTarefa(int id) {
        return tarefas.removeIf(tarefa -> tarefa.getId() == id);
    }
 
    public Tarefa findTarefa(int id) {
        return tarefas.stream().filter(t -> t.getId() == id).findFirst().orElse(null);
    }
 
    public List<AlocacaoProjeto> getAlocacoes() { return alocacoes; }
    public void addAlocacao(AlocacaoProjeto alocacao) { alocacoes.add(alocacao); }
 
    public boolean existeAlocacao(int equipeId, int projetoId) {
        return alocacoes.stream().anyMatch(alocacao ->
            alocacao.getEquipe().getId() == equipeId &&
            alocacao.getProjeto().getId() == projetoId);
    }
}