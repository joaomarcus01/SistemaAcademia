package academia;

public class Personal extends PessoaAcademia {
    private String cref;

  
    public Personal(String nome, String cpf, int idade, String cref) {
        super(nome, cpf, idade); 
        this.cref = cref;
    }

    public String getCref() { return cref; }
    public void setCref(String cref) { this.cref = cref; }

    @Override
    public String getTipo() { return "Personal"; }

    @Override
    public String formatarParaArquivo() {
        return "Personal;" + getNome() + ";" + getCpf() + ";" + getIdade() + ";" + this.cref;
    }

    @Override
    public double calcularFinanceiro() {
        return -200.00;
    }
}