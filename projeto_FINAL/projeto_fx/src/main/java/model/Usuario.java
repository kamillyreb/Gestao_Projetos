package model;

public class Usuario {
    private int id;
    private String nomeCompleto;
    private String cpf;
    private String email;
    private String cargo;
    private String login;
    private String senha;
    private String perfil;

    public Usuario(int id, String nomeCompleto, String cpf, String email,
                   String cargo, String login, String senha, String perfil) {
        this.id = id;
        this.nomeCompleto = nomeCompleto;
        this.cpf = cpf;
        this.email = email;
        this.cargo = cargo;
        this.login = login;
        this.senha = senha;
        this.perfil = perfil;
    }

    public int getId() { return id; }
    public String getNomeCompleto() { return nomeCompleto; }
    public String getCpf() { return cpf; }
    public String getEmail() { return email; }
    public String getCargo() { return cargo; }
    public String getLogin() { return login; }
    public String getSenha() { return senha; }
    public String getPerfil() { return perfil; }
    public void setNomeCompleto(String v) { this.nomeCompleto = v; }
    public void setEmail(String v) { this.email = v; }
    public void setCargo(String v) { this.cargo = v; }
    public void setPerfil(String v) { this.perfil = v; }

    @Override public String toString() { return nomeCompleto + " [" + perfil + "]"; }
}
