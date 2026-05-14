package model;

import java.util.ArrayList;
import java.util.List;

public class Equipe {
    private int id;
    private String nome;
    private String descricao;
    private List<Usuario> membros = new ArrayList<>();

    public Equipe(int id, String nome, String descricao) {
        this.id = id; this.nome = nome; this.descricao = descricao;
    }

    public int getId() { return id; }
    public String getNome() { return nome; }
    public String getDescricao() { return descricao; }
    public List<Usuario> getMembros() { return membros; }
    public void setNome(String v) { this.nome = v; }
    public void setDescricao(String v) { this.descricao = v; }
    public void adicionarMembro(Usuario u) { if (!membros.contains(u)) membros.add(u); }
    public void removerMembro(Usuario u) { membros.remove(u); }

    @Override public String toString() { return nome; }
}
