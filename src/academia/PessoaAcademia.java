package academia;

public abstract class PessoaAcademia {
    protected String nome;
    protected String cpf;
    protected int idade;

    
    public PessoaAcademia(String nome, String cpf, int idade) {
        this.nome = nome;
        this.cpf = cpf;
        this.idade = idade;
    }

 
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getCpf() { return cpf; }
    public void setCpf(String cpf) { this.cpf = cpf; } 

    public int getIdade() { return idade; }
    public void setIdade(int idade) { this.idade = idade; }

    // Métodos abstratos
    public abstract String getTipo();
    public abstract String formatarParaArquivo();
    public abstract double calcularFinanceiro();
}