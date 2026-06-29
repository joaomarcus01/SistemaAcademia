package academia;

public class Aluno extends PessoaAcademia {
    private String plano;
    private String temPersonal;


    public Aluno(String nome, String cpf, int idade, String plano, String temPersonal) {
        super(nome, cpf, idade);
        this.plano = plano;
        this.temPersonal = temPersonal;
    }

    public String getPlano() { return plano; }
    public void setPlano(String plano) { this.plano = plano; }

    public String getTemPersonal() { return temPersonal; }
    public void setTemPersonal(String temPersonal) { this.temPersonal = temPersonal; }

    @Override
    public String getTipo() { return "Aluno"; }

    @Override
    public String formatarParaArquivo() {
       
        return "Aluno;" + getNome() + ";" + getCpf() + ";" + getIdade() + ";" + this.plano + ";" + this.temPersonal;
    }

    @Override
    public double calcularFinanceiro() {
        if (plano.equalsIgnoreCase("Anual")) {
            return -80.00;
        }
        return -100.00;
    }
}