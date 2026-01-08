package br.com.locadora;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Emprestimo {
    private Midia midia;
    private Usuario usuario;
    private LocalDate dataPrevista;

    private static final double MULTA_POR_DIA = 2.50;

    public Emprestimo(Midia midia, Usuario usuario) {
        this.midia = midia;
        this.usuario = usuario;
        this.dataPrevista = LocalDate.now().plusDays(3);
        midia.setDisponivel(false);
    }

    public double devolver() {
        midia.setDisponivel(true);
        long atraso = ChronoUnit.DAYS.between(dataPrevista, LocalDate.now());

        if (atraso > 0) {
            return atraso * MULTA_POR_DIA;
        }
        return 0.0;
    }
}