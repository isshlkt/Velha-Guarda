package br.com.locadora;

public class Dvd extends Midia {

    public Dvd() {}

    public Dvd(String titulo, int ano) {
        super(titulo, ano);
    }

    @Override
    public String getTipo() {
        return "DVD";
    }
}
