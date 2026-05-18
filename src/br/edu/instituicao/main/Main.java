package br.edu.instituicao.main;

import br.edu.instituicao.model.*;
import br.edu.instituicao.service.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static Secretaria secretaria = new Secretaria();
    private static RelatorioAcademico relatorio = new RelatorioAcademico();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        int opcao;

        do {
            System.out.println("\n=== SISTEMA ACADÊMICO ===");
            System.out.println("1 - Cadastrar Aluno");
            System.out.println("2 - Cadastrar Professor/Coordenador");
            System.out.println("3 - Lançar Notas de Aluno");
            System.out.println("4 - Listar Comunidade Acadêmica");
            System.out.println("5 - Exibir Estatísticas (Média Geral)");
            System.out.println("6 - Acesso Administrativo");
            System.out.println("7 - Sair");
            System.out.print("Escolha uma opção: ");
            opcao = scanner.nextInt();
            scanner.nextLine();

            switch (opcao) {
                case 1:
                    cadastrarAluno();
                    break;
                case 2:
                    cadastrarProfessorCoordenador();
                    break;
                case 3:
                    lancarNotas();
                    break;
                case 4:
                    secretaria.listarTodosMembros();
                    break;
                case 5:
                    relatorio.exibirMediaGeral();
                    break;
                case 6:
                    acessoAdministrativo();
                    break;
                case 7:
                    System.out.println("Saindo do sistema...");
                    break;
                default:
                    System.out.println("Opção inválida!");
            }
        } while (opcao != 7);

        scanner.close();
    }

    private static void cadastrarAluno() {
        System.out.println("\n--- CADASTRAR ALUNO ---");

        System.out.print("Nome: ");
        String nome = scanner.nextLine();

        System.out.print("CPF: ");
        String cpf = scanner.nextLine();

        System.out.print("Email: ");
        String email = scanner.nextLine();

        System.out.print("Matrícula: ");
        String matricula = scanner.nextLine();

        Aluno aluno = new Aluno(nome, cpf, email, matricula);
        secretaria.cadastrarAluno(aluno);
    }

    private static void cadastrarProfessorCoordenador() {
        System.out.println("\n--- CADASTRAR PROFESSOR/COORDENADOR ---");

        System.out.print("Tipo (1 para Professor | 2 para Coordenador): ");
        int tipo = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Nome: ");
        String nome = scanner.nextLine();

        System.out.print("CPF: ");
        String cpf = scanner.nextLine();

        System.out.print("Email: ");
        String email = scanner.nextLine();

        System.out.print("Senha: ");
        String senha = scanner.nextLine();

        System.out.print("SIAPE (número): ");
        Integer siape = scanner.nextInt();
        scanner.nextLine();

        if (tipo == 1) {
            Professor professor = new Professor(nome, cpf, email, senha, siape);
            secretaria.cadastrarProfessor(professor);
            System.out.println("Professor cadastrado com sucesso!");

        } else if (tipo == 2) {
            System.out.print("Curso que coordena: ");
            String curso = scanner.nextLine();
            Coordenador coordenador = new Coordenador(nome, cpf, email, senha, siape, curso);
            secretaria.cadastrarProfessor(coordenador);
            System.out.println("Coordenador cadastrado com sucesso!");
        } else {
            System.out.println("Tipo inválido!");
        }
    }

    private static void lancarNotas() {
        System.out.println("\n--- LANÇAR NOTAS ---");

        System.out.print("Digite a matrícula ou nome do aluno: ");
        String identificador = scanner.nextLine();

        Aluno aluno = secretaria.localizarAluno(identificador);

        if (aluno == null) {
            System.out.println("Erro: Aluno não encontrado!");
            return;
        }
        System.out.println("\nAluno encontrado: " + aluno.getNome());
        System.out.println("Matrícula: " + aluno.getMatricula());

        System.out.print("\nQuantas notas deseja lançar? ");
        int quantidade = scanner.nextInt();

        List<Double> notas = new ArrayList<>();
        for (int i = 0; i < quantidade; i++) {
            System.out.print("Digite a nota " + (i + 1) + ": ");
            double nota = scanner.nextDouble();
            notas.add(nota);
        }

        aluno.setNotas(notas);

        System.out.println("\nNotas lançadas com sucesso!");
        relatorio.adicionarDados(aluno);

    }

    private static void acessoAdministrativo() {
        System.out.println("\n--- ACESSO ADMINISTRATIVO ---");

        System.out.print("Digite o SIAPE (número): ");
        Integer siape = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Digite a senha: ");
        String senha = scanner.nextLine();

        boolean acessoPermitido = false;
        String nomeMembro = "";
        String cargo = "";

        Professor professor = secretaria.localizarProfessor(siape);

        if (professor != null && professor.login(senha)) {
            acessoPermitido = true;
            nomeMembro = professor.getNome();

            if (professor instanceof Coordenador) {
                cargo = "Coordenador";
            } else {
                cargo = "Professor";
            }

            if (acessoPermitido) {
                System.out.println("\nAcesso permitido!");
                System.out.println("Cargo: " + cargo);
                System.out.println("Bem-vindo(a), " + nomeMembro);
            }
        } else {
            System.out.println("\nAcesso negado!");
            System.out.println("SIAPE ou senha incorretos.");
        }
    }
}


