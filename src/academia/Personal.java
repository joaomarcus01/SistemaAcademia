package academia;

public class Personal extends PessoaAcademia {
    private String cref; // Registro do profissional

    public Personal(String nome, int idade, String cref) {
        super(nome, idade);
        this.cref = cref;
    }

    public String getCref() { return cref; }
    public void setCref(String cref) { this.cref = cref; }

    @Override
    public String getTipo() { return "Personal"; }

    @Override
    public String formatarParaArquivo() {
        return "Personal;" + getNome() + ";" + getIdade() + ";" + this.cref;
    }

    @Override
    public double calcularFinanceiro() {
        // Personal paga uma taxa de uso do espaço à academia
        return -200.00;
    }
}