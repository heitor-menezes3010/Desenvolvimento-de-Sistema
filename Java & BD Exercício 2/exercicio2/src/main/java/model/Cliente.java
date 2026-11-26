package model;

public class Cliente {
    private int id;
    private String cpf;
    private String nome;
    private String email;
    private int idade;

    public Cliente() {
    }

    public Cliente(String cpf, String nome, String email, int idade) {
        this.cpf = cpf;
        this.nome = nome;
        this.email = email;
        this.idade = idade;
    }

    public Cliente(int id, String cpf, String nome, String email, int idade) {
        this(cpf, nome, email, idade);
        this.id = id;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getCpf() { return cpf; }
    public void setCpf(String cpf) { this.cpf = cpf; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public int getIdade() { return idade; }
    public void setIdade(int idade) { this.idade = idade; }

    @Override
    public String toString() {
        return "Cliente [id=" + id + ", cpf=" + cpf + ", nome=" + nome
                + ", email=" + email + ", idade=" + idade + "]";
    }
}
