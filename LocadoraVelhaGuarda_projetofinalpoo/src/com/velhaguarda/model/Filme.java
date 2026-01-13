package com.velhaguarda.model;

public class Filme {

    private String nome;
    private int ano;
    private String sinopse;
    private DVD dvd;
    private FitaCassete fita;

    public String getNome() {
        return nome;
    }
    // controla o que o usuário alugou
    private int dvdAlugado;
    private int fitaAlugada;

    public Filme() {}

    public Filme(String nome, int ano, String sinopse, int qtdDVD, int qtdFita) {
        this.nome = nome;
        this.ano = ano;
        this.sinopse = sinopse;
        this.dvd = new DVD(qtdDVD);
        this.fita = new FitaCassete(qtdFita);
        this.dvdAlugado = 0;
        this.fitaAlugada = 0;
    }

    // ====== ALUGAR ======
    public boolean alugarDVD() {
        if (dvd.alugar()) {
            dvdAlugado++;
            return true;
        }
        return false;
    }

    public boolean alugarFita() {
        if (fita.alugar()) {
            fitaAlugada++;
            return true;
        }
        return false;
    }

    // ====== DEVOLVER ======
    public boolean devolverDVD() {
        if (dvdAlugado > 0) {
            dvd.devolver();
            dvdAlugado--;
            return true;
        }
        return false;
    }

    public boolean devolverFita() {
        if (fitaAlugada > 0) {
            fita.devolver();
            fitaAlugada--;
            return true;
        }
        return false;
    }

    // ====== DETALHES ======
    public String getDetalhes() {
        return nome + " (" + ano + ")\n\n" + sinopse +
               "\n\nDVD disponíveis: " + dvd.getQuantidade() +
               "\nFitas disponíveis: " + fita.getQuantidade() +
               "\n\nVocê alugou:" +
               "\nDVDs: " + dvdAlugado +
               "\nFitas: " + fitaAlugada;
    }
}