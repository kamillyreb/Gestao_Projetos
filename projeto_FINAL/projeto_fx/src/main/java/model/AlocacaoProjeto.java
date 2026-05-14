package model;

public class AlocacaoProjeto {
    private Projeto projeto;
    private Equipe equipe;

    public AlocacaoProjeto(Projeto projeto, Equipe equipe) {
        this.projeto = projeto; this.equipe = equipe;
    }

    public Projeto getProjeto() { return projeto; }
    public Equipe getEquipe() { return equipe; }
}
