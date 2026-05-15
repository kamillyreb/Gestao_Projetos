package model;

import java.time.LocalDate;

public class Tarefa {
    private int id;
    private String nome;
    private String descricao;
    private LocalDate prazo;
    private String status;
    private Usuario responsavel;
    private Projeto projeto;

    public Tarefa(int id, String nome, String descricao, LocalDate prazo,
                  String status, Usuario responsavel, Projeto projeto) {
        this.id = id; this.nome = nome; this.descricao = descricao;
        this.prazo = prazo; this.status = status;
        this.responsavel = responsavel; this.projeto = projeto;
    }

    public int getId() { return id; }
    public String getNome() { return nome; }
    public String getDescricao() { return descricao; }
    public LocalDate getPrazo() { return prazo; }
    public String getStatus() { return status; }
    public Usuario getResponsavel() { return responsavel; }
    public Projeto getProjeto() { return projeto; }
    public void setStatus(String v) { this.status = v; }
    public void setPrazo(LocalDate v) { this.prazo = v; }
    public void setResponsavel(Usuario v) { this.responsavel = v; }
}
