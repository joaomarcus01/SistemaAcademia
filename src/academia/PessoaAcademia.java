package academia;

public abstract class PessoaAcademia {
    protected String nome;
    protected String cpf; // <-- Adicionado!
    protected int idade;

    // Construtor atualizado
    public PessoaAcademia(String nome, String cpf, int idade) {
        this.nome = nome;
        this.cpf = cpf;
        this.idade = idade;
    }

    // Getters e Setters
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getCpf() { return cpf; } // <-- Adicionado!
    public void setCpf(String cpf) { this.cpf = cpf; } // <-- Adicionado!

    public int getIdade() { return idade; }
    public void setIdade(int idade) { this.idade = idade; }

    // Métodos abstratos
    public abstract String getTipo();
    public abstract String formatarParaArquivo();
    public abstract double calcularFinanceiro();
}