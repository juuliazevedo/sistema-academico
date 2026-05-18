package br.edu.instituicao.model;

import br.edu.instituicao.interfaces.Avaliavel;

import java.util.ArrayList;
import java.util.List;

public class Aluno extends Pessoa implements Avaliavel {
    private String matricula;
    private List<Double> notas;

    public Aluno(String nome, String cpf, String email, String matricula) {
        super(nome, cpf, email);
        this.matricula = matricula;
        this.notas = new ArrayList<>();
    }

    public String getMatricula() {
        return matricula;
    }

    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }

    public List<Double> getNotas() {
        return notas;
    }

    public void setNotas(List<Double> notas) {
        this.notas = notas;
    }

    @Override
    public String exibirDados() {
        System.out.println("Aluno: " + getNome() + " | Matrícula: " + matricula + " | Notas: " + notas);
        return "--------------------------------";
    }

    @Override
    public double getMediaFinal() {
        if (notas == null || notas.isEmpty()) {
           return 0.0;
        }
        double soma = 0.0;
        for (Double nota : notas) {
            soma += nota;
        }
        return soma / notas.size();
    }
}
