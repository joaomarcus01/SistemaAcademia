package academia;

import javax.swing.*;
import java.awt.*;   
import java.awt.event.*; 
import java.io.*;   
import java.util.ArrayList; 

public class CadastroAcademia extends JFrame {

    private JComboBox<String> comboTipo;
    private JTextField txtNome, txtCpf, txtIdade;

    private JPanel pnlAluno;
    private JComboBox<String> comboPlano;
    private JCheckBox checkPersonal;


    private JPanel pnlExtra;
    private JLabel lblInfoExtra;
    private JTextField txtInfoExtra;

   
    private JButton btnCadastrar, btnListar, btnAlterar, btnExcluir, btnSalvar;
    private JTextArea areaLista;

    private ArrayList<PessoaAcademia> listaPessoas = new ArrayList<>();

    public CadastroAcademia() {
        super("GymSys - Sistema de Academia");
        setLayout(new BoxLayout(getContentPane(), BoxLayout.Y_AXIS)); 

        // Componentes de Controle superior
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

        // Seletor de Tipo
        JPanel pnlTipo = new JPanel(new FlowLayout(FlowLayout.LEFT));
        pnlTipo.add(new JLabel("Tipo de Cadastro:"));
        String[] tipos = {"Aluno", "Instrutor", "Personal"};
        comboTipo = new JComboBox<>(tipos);
        pnlTipo.add(comboTipo);
        add(pnlTipo);

        // Dados de Identificação Comuns
        JPanel pnlNome = new JPanel(new FlowLayout(FlowLayout.LEFT));
        pnlNome.add(new JLabel("Nome:"));
        txtNome = new JTextField(25);
        pnlNome.add(txtNome);
        add(pnlNome);

        JPanel pnlCpfIdade = new JPanel(new FlowLayout(FlowLayout.LEFT));
        pnlCpfIdade.add(new JLabel("CPF:"));
        txtCpf = new JTextField(12);
        pnlCpfIdade.add(txtCpf);
        pnlCpfIdade.add(new JLabel("  Idade:"));
        txtIdade = new JTextField(4);
        pnlCpfIdade.add(txtIdade);
        add(pnlCpfIdade);

        // Painel Específico para Alunos
        pnlAluno = new JPanel(new FlowLayout(FlowLayout.LEFT));
        pnlAluno.add(new JLabel("Plano:"));
        String[] planos = {"Diária", "Quinzena", "Mensalidade"};
        comboPlano = new JComboBox<>(planos);
        pnlAluno.add(comboPlano);
        checkPersonal = new JCheckBox("Possui Personal?");
        pnlAluno.add(checkPersonal);
        add(pnlAluno);

        // Painel Específico para Profissionais (Instrutor / Personal)
        pnlExtra = new JPanel(new FlowLayout(FlowLayout.LEFT));
        lblInfoExtra = new JLabel("Especialidade / CREF:");
        txtInfoExtra = new JTextField(15);
        pnlExtra.add(lblInfoExtra);
        pnlExtra.add(txtInfoExtra);
        add(pnlExtra);

        pnlExtra.setVisible(false);

        // Controlador de Visibilidade dos Painéis de acordo com o Tipo
        comboTipo.addActionListener(e -> {
            boolean isAluno = comboTipo.getSelectedItem().equals("Aluno");
            pnlAluno.setVisible(isAluno);
            pnlExtra.setVisible(!isAluno);
        });

        // Área de Exibição dos Dados Cadastrados
        JPanel pnlLista = new JPanel(new BorderLayout());
        pnlLista.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        areaLista = new JTextArea(10, 30);
        areaLista.setEditable(false);
        pnlLista.add(new JScrollPane(areaLista), BorderLayout.CENTER);
        add(pnlLista);

        // Configuração das Ações dos Botões (Listeners)
        
        btnCadastrar.addActionListener(e -> {
            String nome = txtNome.getText().trim();
            String cpf = txtCpf.getText().trim();
            String idadeTexto = txtIdade.getText().trim();

            if (nome.isEmpty() || cpf.isEmpty() || idadeTexto.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Por favor, preencha todos os campos obrigatórios (Nome, CPF e Idade).");
                return;
            }

            int idade;
            try {
                idade = Integer.parseInt(idadeTexto);
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "A idade deve ser um número inteiro válido.");
                return;
            }

            String tipo = (String) comboTipo.getSelectedItem();

            if ("Aluno".equals(tipo)) {
                String plano = (String) comboPlano.getSelectedItem();
                String temPersonal = checkPersonal.isSelected() ? "S" : "N";
                listaPessoas.add(new Aluno(nome, cpf, idade, plano, temPersonal));
            } else if ("Instrutor".equals(tipo)) {
                String especialidade = txtInfoExtra.getText().trim();
                listaPessoas.add(new Instrutor(nome, cpf, idade, especialidade));
            } else if ("Personal".equals(tipo)) {
                String cref = txtInfoExtra.getText().trim();
                listaPessoas.add(new Personal(nome, cpf, idade, cref));
            }

            JOptionPane.showMessageDialog(this, "Cadastro realizado com sucesso!");

            txtNome.setText("");
            txtCpf.setText("");
            txtIdade.setText("");
            txtInfoExtra.setText("");
            checkPersonal.setSelected(false);
        });

        btnListar.addActionListener(e -> {
            areaLista.setText("");
            for (int i = 0; i < listaPessoas.size(); i++) {
                PessoaAcademia p = listaPessoas.get(i);
                areaLista.append(String.format("[%d] %s | Nome: %s | CPF: %s%n", i, p.getTipo(), p.getNome(), p.getCpf()));
            }
        });

        btnAlterar.addActionListener(e -> {
            String idTexto = JOptionPane.showInputDialog(this, "Informe o ID do registro a ser alterado:");
            if (idTexto == null || idTexto.trim().isEmpty()) return;

            int id;
            try {
                id = Integer.parseInt(idTexto.trim());
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "O ID informado deve ser um número inteiro válido.");
                return;
            }

            if (id >= 0 && id < listaPessoas.size()) {
                PessoaAcademia p = listaPessoas.get(id);

                String novoNome = JOptionPane.showInputDialog(this, "Novo nome:", p.getNome());
                if (novoNome == null) return;

                String novoCpf = JOptionPane.showInputDialog(this, "Novo CPF:", p.getCpf());
                if (novoCpf == null) return;

                String novaIdadeTexto = JOptionPane.showInputDialog(this, "Nova idade:", p.getIdade());
                if (novaIdadeTexto == null) return;

                int novaIdade;
                try {
                    novaIdade = Integer.parseInt(novaIdadeTexto.trim());
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(this, "A idade informada deve ser um número inteiro válido. Operação cancelada.");
                    return;
                }

                p.setNome(novoNome);
                p.setCpf(novoCpf);
                p.setIdade(novaIdade);

                JOptionPane.showMessageDialog(this, "Registro atualizado com sucesso!");
            } else {
                JOptionPane.showMessageDialog(this, "Registro não encontrado para o ID informado.");
            }
        });

        btnExcluir.addActionListener(e -> {
            String idTexto = JOptionPane.showInputDialog(this, "Informe o ID do registro a ser excluído:");
            if (idTexto == null || idTexto.trim().isEmpty()) return;

            int id;
            try {
                id = Integer.parseInt(idTexto.trim());
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "O ID informado deve ser um número inteiro válido.");
                return;
            }

            if (id >= 0 && id < listaPessoas.size()) {
                listaPessoas.remove(id);
                JOptionPane.showMessageDialog(this, "Registro excluído com sucesso!");
            } else {
                JOptionPane.showMessageDialog(this, "Registro não encontrado para o ID informado.");
            }
        });

        btnSalvar.addActionListener(e -> {
            try (BufferedWriter bw = new BufferedWriter(new FileWriter("pessoas_academia.txt"))) {
                for (PessoaAcademia p : listaPessoas) {
                    bw.write(p.formatarParaArquivo());
                    bw.newLine();
                }
                JOptionPane.showMessageDialog(this, "Dados salvos com sucesso em pessoas_academia.txt!");
            } catch (IOException ex) {
                JOptionPane.showMessageDialog(this, "Erro ao salvar o arquivo: " + ex.getMessage());
            }
        });

        // Carga inicial dos dados persistidos
        carregarDados();

        // Configurações Finais do JFrame
        setSize(520, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    private void carregarDados() {
        File arquivo = new File("pessoas_academia.txt");
        if (!arquivo.exists()) {
            return;
        }
        try (BufferedReader br = new BufferedReader(new FileReader(arquivo))) {
            String linha;
            while ((linha = br.readLine()) != null) {
                String[] partes = linha.split(";");
                if (partes.length < 4) continue;
                String tipo = partes[0];
                String nome = partes[1];
                String cpf = partes[2];
                int idade = Integer.parseInt(partes[3]);

                if ("Aluno".equals(tipo) && partes.length >= 6) {
                    String plano = partes[4];
                    String temPersonal = partes[5];
                    listaPessoas.add(new Aluno(nome, cpf, idade, plano, temPersonal));
                } else if ("Instrutor".equals(tipo) && partes.length >= 5) {
                    String especialidade = partes[4];
                    listaPessoas.add(new Instrutor(nome, cpf, idade, especialidade));
                } else if ("Personal".equals(tipo) && partes.length >= 5) {
                    String cref = partes[4];
                    listaPessoas.add(new Personal(nome, cpf, idade, cref));
                }
            }
        } catch (IOException | NumberFormatException ex) {
            System.err.println("Erro ao carregar dados: " + ex.getMessage());
        }
    }
}