package academia;

public class Aluno extends PessoaAcademia {
    private String plano;
    private String temPersonal; // <-- Adicionado! ("S" ou "N")

    // Construtor atualizado recebendo as 5 informações
    public Aluno(String nome, String cpf, int idade, String plano, String temPersonal) {
        super(nome, cpf, idade); // Manda nome, cpf e idade pra classe mãe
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
        // Junta tudo com ponto e vírgula para salvar no .txt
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