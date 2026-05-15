package controller;

import model.AlocacaoProjeto;
import model.Projeto;
import model.Tarefa;
import service.DataStore;

import java.util.List;

public class RelatorioController {
    private final DataStore dataStore = DataStore.getInstance();

    public List<Projeto> listarProjetos() {
        return dataStore.getProjetos();
    }

    public String gerarProjeto(Projeto projeto) {
        List<AlocacaoProjeto> alocacoes = dataStore.getAlocacoes().stream()
            .filter(a -> a.getProjeto().getId() == projeto.getId())
            .toList();
        List<Tarefa> tarefas = dataStore.getTarefas().stream()
            .filter(t -> t.getProjeto().getId() == projeto.getId())
            .toList();

        long concluidas = tarefas.stream().filter(t -> "concluida".equals(t.getStatus())).count();
        long emAndamento = tarefas.stream().filter(t -> "em andamento".equals(t.getStatus())).count();
        long pendentes = tarefas.stream().filter(t -> "pendente".equals(t.getStatus())).count();

        StringBuilder sb = new StringBuilder();
        sb.append("RELATORIO DO PROJETO: ").append(projeto.getNome().toUpperCase()).append("\n\n");
        sb.append("Descricao : ").append(projeto.getDescricao()).append("\n");
        sb.append("Status    : ").append(projeto.getStatus()).append("\n");
        sb.append("Inicio    : ").append(projeto.getDataInicio()).append("\n");
        sb.append("Termino   : ").append(projeto.getDataTerminoPrevista()).append("\n");
        sb.append("Gerente   : ").append(projeto.getGerente().getNomeCompleto()).append("\n\n");

        sb.append("Equipes alocadas (").append(alocacoes.size()).append(")\n");
        if (alocacoes.isEmpty()) {
            sb.append("- Nenhuma equipe alocada.\n");
        } else {
            alocacoes.forEach(a -> {
                sb.append("- ").append(a.getEquipe().getNome())
                    .append(" (").append(a.getEquipe().getMembros().size()).append(" membros)\n");
                a.getEquipe().getMembros().forEach(m ->
                    sb.append("  * ").append(m.getNomeCompleto())
                        .append(" [").append(m.getCargo()).append("]\n"));
            });
        }

        sb.append("\nTarefas (").append(tarefas.size()).append(")\n");
        sb.append("- Concluidas   : ").append(concluidas).append("\n");
        sb.append("- Em andamento : ").append(emAndamento).append("\n");
        sb.append("- Pendentes    : ").append(pendentes).append("\n");

        tarefas.forEach(t -> sb.append("  [").append(t.getStatus().toUpperCase()).append("] ")
            .append(t.getNome()).append(" | Prazo: ").append(t.getPrazo())
            .append(" | Responsavel: ").append(t.getResponsavel().getNomeCompleto()).append("\n"));
        return sb.toString();
    }

    public String gerarGeral() {
        List<Projeto> projetos = dataStore.getProjetos();
        long planejados = contarProjetos("planejado");
        long emAndamento = contarProjetos("em andamento");
        long concluidos = contarProjetos("concluido");
        long cancelados = contarProjetos("cancelado");

        StringBuilder sb = new StringBuilder();
        sb.append("RELATORIO GERAL DE PROJETOS\n\n");
        sb.append("Total de projetos : ").append(projetos.size()).append("\n");
        sb.append("Total de usuarios : ").append(dataStore.getUsuarios().size()).append("\n");
        sb.append("Total de equipes  : ").append(dataStore.getEquipes().size()).append("\n");
        sb.append("Total de tarefas  : ").append(dataStore.getTarefas().size()).append("\n\n");

        sb.append("Status dos projetos\n");
        sb.append("- Planejados   : ").append(planejados).append("\n");
        sb.append("- Em andamento : ").append(emAndamento).append("\n");
        sb.append("- Concluidos   : ").append(concluidos).append("\n");
        sb.append("- Cancelados   : ").append(cancelados).append("\n\n");

        sb.append("Projetos\n");
        projetos.forEach(p -> sb.append("- [").append(p.getStatus().toUpperCase()).append("] ")
            .append(p.getNome()).append(" | Gerente: ")
            .append(p.getGerente().getNomeCompleto()).append("\n"));
        return sb.toString();
    }

    private long contarProjetos(String status) {
        return dataStore.getProjetos().stream()
            .filter(p -> status.equals(p.getStatus()))
            .count();
    }
}
