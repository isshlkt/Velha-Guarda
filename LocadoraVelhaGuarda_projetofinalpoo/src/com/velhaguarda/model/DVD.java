package com.velhaguarda.model;

public class DVD extends Midia {
	                  
	public DVD() {}

    public DVD(int quantidade) {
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
