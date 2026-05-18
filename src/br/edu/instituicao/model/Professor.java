package br.edu.instituicao.model;

import br.edu.instituicao.interfaces.Autenticavel;

public class Professor extends Pessoa implements Autenticavel {
    private Integer siape;
    private String senha;

    public Professor(String nome, String cpf, String email, String senha, Integer siape) {
        super(nome, cpf, email);
        this.siape = siape;
        this.senha = senha;
    }

    public Integer getSiape() {
        return siape;
    }

    public void setSiape(Integer siape) {
        this.siape = siape;
    }

    public String getSenha() {
        return senha;
    }

    public void setSenha(String senha) {
        this.senha = senha;
    }

    @Override
    public String exibirDados() {
        System.out.println("Professor: " + this.getNome() + " | Siape: " + this.getSiape());
        return "--------------------------------";
    }

    @Override
    public boolean login(String senha) {
        return this.senha.equals(senha);
    }
}
