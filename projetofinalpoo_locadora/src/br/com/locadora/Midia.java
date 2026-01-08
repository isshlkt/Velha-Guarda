package br.com.locadora;

public abstract class Midia {
    private String titulo;
    private int ano;
    private boolean disponivel;

    public Midia() {}

    public Midia(String titulo, int ano) {
        this.titulo = titulo;
        this.ano = ano;
        this.disponivel = true;
    }

    public abstract String getTipo();

    public String getTitulo() {
        return titulo;
    }

    public boolean isDisponivel() {
        return disponivel;
    }

    public void setDisponivel(boolean disponivel) {
        this.disponivel = disponivel;
    }

}
