package com.velhaguarda.model;

public abstract class Midia {
	
    protected int quantidade;

    public Midia() {}

    public Midia(int quantidade) {
        this.quantidade = quantidade;
    }

    public abstract boolean alugar();
    public abstract void devolver();

    public int getQuantidade() {
        return quantidade;
    }

}
