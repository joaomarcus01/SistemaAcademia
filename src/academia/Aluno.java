package academia;

public class Aluno extends PessoaAcademia {
    private String plano; // Mensal, Trimestral, Anual

    public Aluno(String nome, int idade, String plano) {
        super(nome, idade);
        this.plano = plano;
    }

    public String getPlano() { return plano; }
    public void setPlano(String plano) { this.plano = plano; }

    @Override
    public String getTipo() { return "Aluno"; }

    @Override
    public String formatarParaArquivo() {
        return "Aluno;" + getNome() + ";" + getIdade() + ";" + this.plano;
    }

    @Override
    public double calcularFinanceiro() {
        // Exemplo de polimorfismo: Aluno PAGA a academia.
        if (plano.equalsIgnoreCase("Anual")) {
            return -80.00; // Valor com desconto
        }
        return -100.00; // Valor mensal padrão
    }
}
