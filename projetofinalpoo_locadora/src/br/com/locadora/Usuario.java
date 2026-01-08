package br.com.locadora;

public class Usuario {
    private String matricula;
    private String nome;
    private String senha;

    public Usuario() {}

    public Usuario(String matricula, String nome, String senha) {
        this.matricula = matricula;
        this.nome = nome;
        this.senha = senha;
    }

    public String getMatricula() {
        return matricula;
    }

    public String getSenha() {
        return senha;
    }
    
    public String getNome() {
    	return nome;
    }
}