package controller;

import model.AlocacaoProjeto;
import model.Equipe;
import model.Projeto;
import service.DataStore;

import java.util.List;

public class AlocacaoController {
    private final DataStore dataStore = DataStore.getInstance();

    public List<AlocacaoProjeto> listar() {
        return dataStore.getAlocacoes();
    }

    public List<Equipe> listarEquipes() {
        return dataStore.getEquipes();
    }

    public List<Projeto> listarProjetos() {
        return dataStore.getProjetos();
    }

    public Resultado alocar(Equipe equipe, Projeto projeto) {
        if (equipe == null || projeto == null) {
            return Resultado.erro("Selecione equipe e projeto.");
        }

        if (dataStore.existeAlocacao(equipe.getId(), projeto.getId())) {
            return Resultado.erro("Equipe ja alocada neste projeto.");
        }

        dataStore.addAlocacao(new AlocacaoProjeto(projeto, equipe));
        return Resultado.ok("Equipe alocada.");
    }
}
