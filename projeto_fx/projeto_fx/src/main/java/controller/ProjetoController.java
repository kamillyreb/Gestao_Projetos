package controller;

import model.Projeto;
import model.Usuario;
import service.DataStore;

import java.time.LocalDate;
import java.util.List;

public class ProjetoController {
    private final DataStore dataStore = DataStore.getInstance();

    public List<Projeto> listar() {
        return dataStore.getProjetos();
    }

    public List<Usuario> listarGerentes() {
        return dataStore.getUsuarios().stream()
            .filter(u -> "gerente".equals(u.getPerfil()) || "administrador".equals(u.getPerfil()))
            .toList();
    }

    public Resultado cadastrar(String nome, String descricao, LocalDate inicio,
                               LocalDate termino, String status, Usuario gerente) {
        String nomeLimpo = texto(nome);

        if (nomeLimpo.isBlank() || inicio == null || termino == null || status == null || gerente == null) {
            return Resultado.erro("Informe nome, datas, status e gerente.");
        }

        if (termino.isBefore(inicio)) {
            return Resultado.erro("A data de termino deve ser posterior ao inicio.");
        }

        dataStore.addProjeto(new Projeto(dataStore.nextProjetoId(), nomeLimpo,
            texto(descricao), inicio, termino, status, gerente));
        return Resultado.ok("Projeto cadastrado.");
    }

    public void remover(int id) {
        dataStore.removeProjeto(id);
    }

    private String texto(String valor) {
        return valor == null ? "" : valor.trim();
    }
}
