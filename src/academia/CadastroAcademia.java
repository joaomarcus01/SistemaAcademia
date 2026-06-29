package academia;

import javax.swing.*; // Importa botões, textos e janelas
import java.awt.*;    // Importa layouts
import java.awt.event.*; // Importa os eventos de clique
import java.io.*;     // Importa as ferramentas de salvar arquivo (BufferedWriter)
import java.util.ArrayList; // Importa a lista dinâmica

public class CadastroAcademia extends JFrame {

    // --- 1. DECLARAÇÃO DOS COMPONENTES (Apenas as variáveis) ---
    private JComboBox<String> comboTipo;
    private JTextField txtNome, txtCpf, txtIdade;

    // Específicos de Aluno
    private JPanel pnlAluno;
    private JComboBox<String> comboPlano;
    private JCheckBox checkPersonal;

    // Específicos dos outros (Instrutor/Personal)
    private JPanel pnlExtra;
    private JLabel lblInfoExtra;
    private JTextField txtInfoExtra;

    // Botões e Área de Lista
    private JButton btnCadastrar, btnListar, btnAlterar, btnExcluir, btnSalvar;
    private JTextArea areaLista;

    // O "Banco de Dados" na Memória RAM
    private ArrayList<PessoaAcademia> listaPessoas = new ArrayList<>();

    // --- 2. CONSTRUTOR: MONTA A TELA E DÁ VIDA AOS BOTÕES ---
    public CadastroAcademia() {
        super("GymSys - Sistema de Academia");
        setLayout(new BoxLayout(getContentPane(), BoxLayout.Y_AXIS)); // Layout vertical

        // LINHA 1: Botões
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

        // LINHA 2: Tipo de Cadastro
        JPanel pnlTipo = new JPanel(new FlowLayout(FlowLayout.LEFT));
        pnlTipo.add(new JLabel("Tipo de Cadastro:"));
        String[] tipos = {"Aluno", "Instrutor", "Personal"};
        comboTipo = new JComboBox<>(tipos);
        pnlTipo.add(comboTipo);
        add(pnlTipo);

        // LINHA 3: Nome
        JPanel pnlNome = new JPanel(new FlowLayout(FlowLayout.LEFT));
        pnlNome.add(new JLabel("Nome:"));
        txtNome = new JTextField(25);
        pnlNome.add(txtNome);
        add(pnlNome);

        // LINHA 4: CPF e Idade
        JPanel pnlCpfIdade = new JPanel(new FlowLayout(FlowLayout.LEFT));
        pnlCpfIdade.add(new JLabel("CPF:"));
        txtCpf = new JTextField(12);
        pnlCpfIdade.add(txtCpf);
        pnlCpfIdade.add(new JLabel("  Idade:"));
        txtIdade = new JTextField(4);
        pnlCpfIdade.add(txtIdade);
        add(pnlCpfIdade);

        // LINHA 5: Específicos do Aluno (Plano e Personal)
        pnlAluno = new JPanel(new FlowLayout(FlowLayout.LEFT));
        pnlAluno.add(new JLabel("Plano:"));
        String[] planos = {"Diária", "Quinzena", "Mensalidade"};
        comboPlano = new JComboBox<>(planos);
        pnlAluno.add(comboPlano);
        checkPersonal = new JCheckBox("Possui Personal?");
        pnlAluno.add(checkPersonal);
        add(pnlAluno);

        // LINHA 6: Específicos de Instrutor/Personal (Especialidade/CREF)
        pnlExtra = new JPanel(new FlowLayout(FlowLayout.LEFT));
        lblInfoExtra = new JLabel("Especialidade / CREF:");
        txtInfoExtra = new JTextField(15);
        pnlExtra.add(lblInfoExtra);
        pnlExtra.add(txtInfoExtra);
        add(pnlExtra);

        // Mágica do Layout: Esconde o painel extra no início, pois o padrão é Aluno
        pnlExtra.setVisible(false);

        // Evento: Mudar a caixinha do Tipo altera o que aparece na tela
        comboTipo.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                if (comboTipo.getSelectedItem().equals("Aluno")) {
                    pnlAluno.setVisible(true);
                    pnlExtra.setVisible(false);
                } else {
                    pnlAluno.setVisible(false);
                    pnlExtra.setVisible(true);
                }
            }
        });

        // LINHA 7: O "Quadrado" de listar
        JPanel pnlLista = new JPanel(new BorderLayout());
        pnlLista.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        areaLista = new JTextArea(10, 30);
        areaLista.setEditable(false);
        pnlLista.add(new JScrollPane(areaLista), BorderLayout.CENTER);
        add(pnlLista);

        // --- 3. AS AÇÕES DOS BOTÕES (O CÉREBRO DA TELA) ---

        // Ação: Botão Cadastrar (Guarda na Memória)
        btnCadastrar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String nome = txtNome.getText();
                String cpf = txtCpf.getText();
                String idadeTexto = txtIdade.getText();

                // Validação para não cadastrar vazio
                if (nome.isEmpty() || cpf.isEmpty() || idadeTexto.isEmpty()) {
                    JOptionPane.showMessageDialog(null, "Preencha Nome, CPF e Idade!");
                    return;
                }

                int idade = Integer.parseInt(idadeTexto);
                String tipo = (String) comboTipo.getSelectedItem();

                // Polimorfismo: Criando a pessoa correta e jogando na lista genérica
                if (tipo.equals("Aluno")) {
                    String plano = (String) comboPlano.getSelectedItem();
                    // Converte de booleano para String "S" ou "N" para facilitar salvar depois
                    String temPersonal = checkPersonal.isSelected() ? "S" : "N";
                    listaPessoas.add(new Aluno(nome, cpf, idade, plano, temPersonal));

                } else if (tipo.equals("Instrutor")) {
                    String especialidade = txtInfoExtra.getText();
                    listaPessoas.add(new Instrutor(nome, cpf, idade, especialidade));

                } else if (tipo.equals("Personal")) {
                    String cref = txtInfoExtra.getText();
                    listaPessoas.add(new Personal(nome, cpf, idade, cref));
                }

                JOptionPane.showMessageDialog(null, "Cadastrado com sucesso!");

                // Limpa os campos após salvar
                txtNome.setText(""); txtCpf.setText(""); txtIdade.setText(""); txtInfoExtra.setText("");
                checkPersonal.setSelected(false);
            }
        });

        // Ação: Botão Listar (Puxa da Memória pra Tela)
        btnListar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                areaLista.setText(""); // Limpa o quadrado antes de listar tudo de novo
                for (int i = 0; i < listaPessoas.size(); i++) {
                    PessoaAcademia p = listaPessoas.get(i);
                    // O p.getTipo() exige que vc crie esse método abstrato na classe mãe!
                    areaLista.append("[" + i + "] " + p.getTipo() + " | Nome: " + p.getNome() + " | CPF: " + p.getCpf() + "\n");
                }
            }
        });
// --- AÇÃO DO BOTÃO ALTERAR ---
        btnAlterar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                // 1. Pede o ID de quem vai ser alterado
                String idTexto = JOptionPane.showInputDialog("Digite o número (ID) da pessoa que deseja alterar:\n(Dica: Clique em Listar para ver os IDs)");

                // Se o usuário clicar em "Cancelar" ou fechar a janela, o código para por aqui
                if (idTexto == null || idTexto.isEmpty()) return;

                int id = Integer.parseInt(idTexto);

                // 2. Verifica se o ID digitado realmente existe na nossa lista
                if (id >= 0 && id < listaPessoas.size()) {

                    // Puxa a pessoa da lista para podermos editar
                    PessoaAcademia p = listaPessoas.get(id);

                    // 3. Abre caixinhas pedindo os novos dados (e já mostra os antigos como sugestão)
                    String novoNome = JOptionPane.showInputDialog("Novo nome:", p.getNome());
                    String novoCpf = JOptionPane.showInputDialog("Novo CPF:", p.getCpf());

                    // Como a idade é número, pedimos como texto e depois convertemos
                    String novaIdadeTexto = JOptionPane.showInputDialog("Nova idade:", String.valueOf(p.getIdade()));

                    // 4. Se o usuário não cancelou nenhuma das caixinhas, nós atualizamos os dados!
                    if (novoNome != null && novoCpf != null && novaIdadeTexto != null) {
                        p.setNome(novoNome); // Substitui o nome antigo pelo novo
                        p.setCpf(novoCpf);   // Substitui o CPF
                        p.setIdade(Integer.parseInt(novaIdadeTexto)); // Converte e substitui a idade

                        JOptionPane.showMessageDialog(null, "Cadastro alterado com sucesso! Clique em 'Listar' para ver a mudança.");
                    }

                } else {
                    // Se digitou um ID que não existe (ex: 99), dá erro
                    JOptionPane.showMessageDialog(null, "ID inválido! Ninguém foi alterado.");
                }
            }
        });
        // Ação: Botão Excluir (Remove da Memória pelo ID)
        btnExcluir.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String idTexto = JOptionPane.showInputDialog("Digite o número (ID) para excluir:");
                if (idTexto != null && !idTexto.isEmpty()) {
                    int id = Integer.parseInt(idTexto);
                    if (id >= 0 && id < listaPessoas.size()) {
                        listaPessoas.remove(id);
                        JOptionPane.showMessageDialog(null, "Excluído com sucesso! Clique em Listar para atualizar.");
                    } else {
                        JOptionPane.showMessageDialog(null, "ID inválido!");
                    }
                }
            }
        });

        // Ação: Botão Salvar (Grava no HD em pessoas.txt)
        btnSalvar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    // Prepara a gravação no arquivo txt
                    BufferedWriter bw = new BufferedWriter(new FileWriter("pessoas_academia.txt"));
                    for (PessoaAcademia p : listaPessoas) {
                        // Exige o método abstrato formatarParaArquivo() na classe mãe
                        bw.write(p.formatarParaArquivo());
                        bw.newLine(); // Pula linha
                    }
                    bw.close(); // Confirma e fecha o arquivo
                    JOptionPane.showMessageDialog(null, "Dados salvos no arquivo pessoas_academia.txt com sucesso!");
                } catch (IOException ex) {
                    JOptionPane.showMessageDialog(null, "Erro ao salvar o arquivo: " + ex.getMessage());
                }
            }
        });

        // Configurações Finais da Janela
        setSize(520, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setVisible(true);
    }
}