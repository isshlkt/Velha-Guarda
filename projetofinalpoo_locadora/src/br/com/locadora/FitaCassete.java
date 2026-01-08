package br.com.locadora;

public class FitaCassete extends Midia {

    public FitaCassete() {}

    public FitaCassete(String titulo, int ano) {
        super(titulo, ano);
    }

    @Override
    public String getTipo() {
        return "Fita Cassete";
    }
}
