package br.edu.instituicao.model;

public class Coordenador extends Professor{
    private String curso;

    public Coordenador(String nome, String cpf, String email, String senha, Integer siape, String curso) {
        super(nome, cpf, email, senha, siape);
        this.curso = curso;
    }

    public String getCurso() {
        return curso;
    }

    public void setCurso(String curso) {
        this.curso = curso;
    }


    public String exibirDados() {
        System.out.println("Coordenador: " + this.getNome() + " | Curso: " + this.getCurso() + " | Siape: " + this.getSiape());
        return "--------------------------------";
    }
}
