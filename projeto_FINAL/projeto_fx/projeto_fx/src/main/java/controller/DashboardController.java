package controller;

import service.DataStore;

public class DashboardController {
    private final DataStore dataStore = DataStore.getInstance();

    public int totalUsuarios() {
        return dataStore.getUsuarios().size();
    }

    public int totalProjetos() {
        return dataStore.getProjetos().size();
    }

    public int totalEquipes() {
        return dataStore.getEquipes().size();
    }

    public int totalTarefas() {
        return dataStore.getTarefas().size();
    }

    public long totalProjetosPorStatus(String status) {
        return dataStore.getProjetos().stream()
            .filter(p -> status.equals(p.getStatus()))
            .count();
    }
}
