package com.velhaguarda.model;

public class FitaCassete extends Midia {

    public FitaCassete() {}

    public FitaCassete(int quantidade) {
        super(quantidade);
    }

    @Override
    public boolean alugar() {
        if (quantidade > 0) {
            quantidade--;
            return true;
        }
        return false;
    }

    @Override
    public void devolver() {
        quantidade++;
    }

}
