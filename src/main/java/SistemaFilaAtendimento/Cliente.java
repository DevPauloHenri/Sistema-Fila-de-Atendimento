package SistemaFilaAtendimento;

public class Cliente {
    private int id;
    private String nome;
    private int senha;

    public Cliente(String nome, int senha) {
        this.nome = nome;
        this.senha = senha;
    }
    public Cliente(int id, String nome, int senha) {
        this.id = id;
        this.nome = nome;
        this.senha = senha;
    }
    public int getId() {
        return id;
    }
    public String getNome() {
        return nome;
    }
    public int getSenha() {
        return senha;
    }
}
