package academia;

public class Instrutor extends PessoaAcademia {
    private String especialidade; // Musculação, FitDance, etc.

    public Instrutor(String nome, int idade, String especialidade) {
        super(nome, idade);
        this.especialidade = especialidade;
    }

    public String getEspecialidade() { return especialidade; }
    public void setEspecialidade(String especialidade) { this.especialidade = especialidade; }

    @Override
    public String getTipo() { return "Instrutor"; }

    @Override
    public String formatarParaArquivo() {
        return "Instrutor;" + getNome() + ";" + getIdade() + ";" + this.especialidade;
    }

    @Override
    public double calcularFinanceiro() {
        // Instrutor RECEBE da academia
        return 2500.00; // Salário fixo base
    }
}
