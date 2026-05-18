package br.edu.instituicao.service;

import br.edu.instituicao.model.Aluno;
import br.edu.instituicao.model.Coordenador;
import br.edu.instituicao.model.Pessoa;
import br.edu.instituicao.model.Professor;
import org.w3c.dom.ls.LSOutput;

import java.util.ArrayList;

public class Secretaria {
    private ArrayList<Pessoa> cadastros;

    public Secretaria() {
        this.cadastros = new ArrayList<>();
    }

    public void cadastrarAluno(Aluno aluno) {
        if (aluno == null) {
            System.out.println("Erro: Aluno não pode ser nulo!");
            return;
        }
        cadastros.add(aluno);
        System.out.println("Aluno cadastrado: " + aluno.getNome());
    }

    public void cadastrarProfessor(Professor professor) {
        if (professor == null) {
            System.out.println("Erro: Professor não pode ser nulo!");
            return;
        }
        cadastros.add(professor);

    }

    public void listarTodosMembros() {
        if (cadastros.isEmpty()) {
            System.out.println("Não há membro cadastrado!");
            return;
        }
        System.out.println("\n---- MEMBROS CADASTRADOS ----");
        for (Pessoa p : cadastros) {
            System.out.println(p.exibirDados());
        } System.out.println("Total: " + cadastros.size() + "\n");
    }

    public Aluno localizarAluno(String identificador) {
        for (Pessoa pessoa : cadastros) {
            if (pessoa instanceof Aluno) {
                Aluno aluno = (Aluno) pessoa;
                if (aluno.getMatricula().equals(identificador)) {
                    return aluno;
                }
            }
        }

        for (Pessoa pessoa : cadastros) {
            if (pessoa instanceof Aluno) {
                Aluno aluno = (Aluno) pessoa;
                if (aluno.getNome().equalsIgnoreCase(identificador)) {
                    return aluno;
                }
            }
        }
        return null;
    }

    public Professor localizarProfessor(Integer siapeDigitado) {
        for (Pessoa pessoa : cadastros) {
            if (pessoa instanceof Professor || pessoa instanceof Coordenador) {
                Professor professor = (Professor) pessoa;
                if (professor.getSiape().equals(siapeDigitado)) {
                    return professor;
                }
            }
        } return null;
    }
}
