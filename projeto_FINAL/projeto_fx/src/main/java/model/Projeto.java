package model;

import java.time.LocalDate;

public class Projeto {
    private int id;
    private String nome;
    private String descricao;
    private LocalDate dataInicio;
    private LocalDate dataTerminoPrevista;
    private String status;
    private Usuario gerente;

    public Projeto(int id, String nome, String descricao, LocalDate dataInicio,
                   LocalDate dataTerminoPrevista, String status, Usuario gerente) {
        this.id = id; this.nome = nome; this.descricao = descricao;
        this.dataInicio = dataInicio; this.dataTerminoPrevista = dataTerminoPrevista;
        this.status = status; this.gerente = gerente;
    }

    public int getId() { return id; }
    public String getNome() { return nome; }
    public String getDescricao() { return descricao; }
    public LocalDate getDataInicio() { return dataInicio; }
    public LocalDate getDataTerminoPrevista() { return dataTerminoPrevista; }
    public String getStatus() { return status; }
    public Usuario getGerente() { return gerente; }
    public void setNome(String v) { this.nome = v; }
    public void setDescricao(String v) { this.descricao = v; }
    public void setStatus(String v) { this.status = v; }
    public void setGerente(Usuario v) { this.gerente = v; }
    public void setDataTerminoPrevista(LocalDate v) { this.dataTerminoPrevista = v; }

    @Override public String toString() { return nome + " [" + status + "]"; }
}
