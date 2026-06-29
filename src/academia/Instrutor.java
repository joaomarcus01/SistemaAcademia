package academia;

public class Instrutor extends PessoaAcademia {
    private String especialidade;

    // Construtor atualizado
    public Instrutor(String nome, String cpf, int idade, String especialidade) {
        super(nome, cpf, idade); // Envia o CPF para a mãe
        this.especialidade = especialidade;
    }

    public String getEspecialidade() { return especialidade; }
    public void setEspecialidade(String especialidade) { this.especialidade = especialidade; }

    @Override
    public String getTipo() { return "Instrutor"; }

    @Override
    public String formatarParaArquivo() {
        return "Instrutor;" + getNome() + ";" + getCpf() + ";" + getIdade() + ";" + this.especialidade;
    }

    @Override
    public double calcularFinanceiro() {
        return 2500.00;
    }
}