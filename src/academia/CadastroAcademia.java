package academia;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

public class CadastroAcademia extends JFrame {

    // 1. COMPONENTES DA TELA
    private JComboBox<String> comboTipo; // Onde você seleciona se é Aluno, Instrutor, etc.
    private JTextField txtNome, txtCpf, txtIdade;

    // Específicos de Aluno
    private JComboBox<String> comboPlano; // Diária, Quinzena, Mensalidade
    private JCheckBox checkPersonal;      // Substitui o S/N por uma caixinha de marcar

    // Específicos dos outros (Instrutor/Personal)
    private JLabel lblInfoExtra;
    private JTextField txtInfoExtra;

    // Botões e Área de Lista
    private JButton btnCadastrar, btnListar, btnAlterar, btnExcluir, btnSalvar;
    private JTextArea areaLista;

    // "Banco de Dados" na memória (Collections)
    private ArrayList<PessoaAcademia> listaPessoas = new ArrayList<>();

    public CadastroAcademia() {
        super("Academia"); // Título igual ao seu desenho

        // Usando BoxLayout na vertical para os elementos ficarem um embaixo do outro
        setLayout(new BoxLayout(getContentPane(), BoxLayout.Y_AXIS));

        // --- LINHA 1: BOTÕES DO TOPO ---
        JPanel pnlBotoes = new JPanel(new FlowLayout(FlowLayout.CENTER));
        btnCadastrar = new JButton("Cadastrar");
        btnListar = new JButton("Listar");
        btnAlterar = new JButton("Alterar");
        btnExcluir = new JButton("Excluir");
        btnSalvar = new JButton("Salvar");

        pnlBotoes.add(btnCadastrar);
        pnlBotoes.add(btnListar);
        pnlBotoes.add(btnAlterar);
        pnlBotoes.add(btnExcluir);
        pnlBotoes.add(btnSalvar);
        add(pnlBotoes);

        // --- LINHA 2: TIPO DO CADASTRO ---
        JPanel pnlTipo = new JPanel(new FlowLayout(FlowLayout.LEFT));
        pnlTipo.add(new JLabel("Tipo de Cadastro:"));
        String[] tipos = {"Aluno", "Instrutor", "Personal"};
        comboTipo = new JComboBox<>(tipos);
        pnlTipo.add(comboTipo);
        add(pnlTipo);

        // --- LINHA 3: NOME ---
        JPanel pnlNome = new JPanel(new FlowLayout(FlowLayout.LEFT));
        pnlNome.add(new JLabel("Nome:"));
        txtNome = new JTextField(25);
        pnlNome.add(txtNome);
        add(pnlNome);

        // --- LINHA 4: CPF E IDADE ---
        JPanel pnlCpfIdade = new JPanel(new FlowLayout(FlowLayout.LEFT));
        pnlCpfIdade.add(new JLabel("CPF:"));
        txtCpf = new JTextField(11);
        pnlCpfIdade.add(txtCpf);

        pnlCpfIdade.add(new JLabel("  Idade:"));
        txtIdade = new JTextField(4);
        pnlCpfIdade.add(txtIdade);
        add(pnlCpfIdade);

        // --- LINHA 5: ESPECÍFICOS DO ALUNO (PLANO E PERSONAL) ---
        // Aqui implementamos a sua regra: Diária, Quinzena, Mensalidade e Personal [S/N]
        JPanel pnlAluno = new JPanel(new FlowLayout(FlowLayout.LEFT));
        pnlAluno.add(new JLabel("Plano:"));
        String[] planos = {"Diária", "Quinzena", "Mensalidade"};
        comboPlano = new JComboBox<>(planos);
        pnlAluno.add(comboPlano);

        checkPersonal = new JCheckBox("Possui Personal?");
        pnlAluno.add(checkPersonal);
        add(pnlAluno);

        // --- LINHA 6: ESPECÍFICOS DE INSTRUTOR/PERSONAL ---
        JPanel pnlExtra = new JPanel(new FlowLayout(FlowLayout.LEFT));
        lblInfoExtra = new JLabel("Especialidade / CREF:");
        txtInfoExtra = new JTextField(15);
        pnlExtra.add(lblInfoExtra);
        pnlExtra.add(txtInfoExtra);
        add(pnlExtra);

        // Lógica para esconder/mostrar campos dependendo do Tipo (A mágica da tela)
        pnlExtra.setVisible(false); // Começa escondido porque o padrão é "Aluno"

        comboTipo.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (comboTipo.getSelectedItem().equals("Aluno")) {
                    pnlAluno.setVisible(true);   // Mostra opções de Aluno
                    pnlExtra.setVisible(false);  // Esconde opções dos outros
                } else {
                    pnlAluno.setVisible(false);  // Esconde opções de Aluno
                    pnlExtra.setVisible(true);   // Mostra opções dos outros
                }
            }
        });

        // --- LINHA 7: ÁREA DA LISTA (O Quadrado de baixo do seu rascunho) ---
        JPanel pnlLista = new JPanel(new BorderLayout());
        pnlLista.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10)); // Dá um espacinho nas bordas
        areaLista = new JTextArea(10, 30);
        areaLista.setEditable(false); // Como você pediu, só aparece no listar, não pode editar direto
        pnlLista.add(new JScrollPane(areaLista), BorderLayout.CENTER);
        add(pnlLista);

        // --- CONFIGURAÇÕES DA JANELA ---
        setSize(500, 400); // Tamanho da tela
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null); // Centraliza a tela no monitor
        setVisible(true);
    }
}