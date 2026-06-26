package academia;

public abstract class PessoaAcademia {
    protected String nome;
    protected int idade;

    public PessoaAcademia(String nome, int idade) {
        this.nome = nome;
        this.idade = idade;
    }

    // Getters e Setters
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public int getIdade() { return idade; }
    public void setIdade(int idade) { this.idade = idade; }

    // Métodos abstratos (Obriga as filhas a implementarem)
    public abstract String getTipo(); // Retorna se é Aluno, Instrutor, etc.
    public abstract String formatarParaArquivo(); // Prepara o texto para salvar no .txt

    // Esse é o método que garante o seu Polimorfismo!
    public abstract double calcularFinanceiro();
}
