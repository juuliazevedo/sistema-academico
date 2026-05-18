package br.edu.instituicao.service;

import br.edu.instituicao.interfaces.Avaliavel;

import java.util.ArrayList;
import java.util.List;

public class RelatorioAcademico {
    private List<Avaliavel> alunosAvaliaveis;
    private double somaMedias;
    private Integer quantidadeAlunosAvaliaves;

    public RelatorioAcademico(List<Avaliavel> alunosAvaliaveis,  double somaMedias, Integer quantidadeAlunosAvaliaves) {
        this.alunosAvaliaveis = alunosAvaliaveis;
        this.somaMedias = 0.0;
        this.quantidadeAlunosAvaliaves = 0;
    }
    public RelatorioAcademico() {
        this.alunosAvaliaveis = new ArrayList<>();
        this.somaMedias = 0.0;
        this.quantidadeAlunosAvaliaves = 0;
    }

    public void adicionarDados(Avaliavel objeto) {
        if (objeto != null) {
            alunosAvaliaveis.add(objeto);

            double mediaAluno = objeto.getMediaFinal();
            somaMedias += mediaAluno;
            quantidadeAlunosAvaliaves ++;

            System.out.printf("Média do aluno: %.2f%n", mediaAluno);

        }else{
            System.out.println("Erro ao adicionar os dados!");
        }
    }

    public void exibirMediaGeral(){
        if (alunosAvaliaveis.size() > 0) {
            System.out.println("---- Médias dos alunos ----");

            int cont = 1;
            for (Avaliavel aluno : alunosAvaliaveis) {
                System.out.printf("Aluno %d: %.2f%n", cont, aluno.getMediaFinal());
                cont++;
            }

            double mediaGeral = somaMedias / quantidadeAlunosAvaliaves;

            System.out.println("\n---- Média Geral da Instituição ----");
            System.out.printf("Total de alunos: %d%n", quantidadeAlunosAvaliaves);
            System.out.printf("Média Geral: %.2f%n", mediaGeral);

        } else {
            System.out.println("Nenhum aluno com nota encontrado!");
        }


    }
}



