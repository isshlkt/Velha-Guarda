package com.velhaguarda.view;

import javax.swing.*;
import java.util.ArrayList;
import com.velhaguarda.model.Filme;

public class TelaCatalogo extends JFrame {

    private ArrayList<Filme> catalogo = new ArrayList<>();
    private Filme filmeSelecionado;
    private JTextArea detalhes;
    
    public TelaCatalogo() {
        setTitle("Catálogo - Locadora Velha Guarda");
        setSize(700, 400);
        setLayout(null);
        setLocationRelativeTo(null);

        criarCatalogo();

        DefaultListModel<String> model = new DefaultListModel<>();
        for (Filme f : catalogo) {
            model.addElement(f.getNome());
        }

        JList<String> lista = new JList<>(model);
        JScrollPane scroll = new JScrollPane(lista);
        scroll.setBounds(20, 20, 200, 300);

        detalhes = new JTextArea();
        detalhes.setBounds(240, 20, 425, 180);
        detalhes.setEditable(false);

        JButton alugarDVD = new JButton("Alugar DVD");
        alugarDVD.setBounds(325, 220, 120, 25);

        JButton alugarFita = new JButton("Alugar Fita");
        alugarFita.setBounds(455, 220, 120, 25);

        JButton devolverDVD = new JButton("Devolver DVD");
        devolverDVD.setBounds(325, 260, 120, 25);

        JButton devolverFita = new JButton("Devolver Fita");
        devolverFita.setBounds(455, 260, 120, 25);

        JButton sair = new JButton("Sair");
        sair.setBounds(390, 310, 120, 30);

        add(scroll);
        add(detalhes);
        add(alugarDVD);
        add(alugarFita);
        add(devolverDVD);
        add(devolverFita);
        add(sair);

        lista.addListSelectionListener(e -> {
            int index = lista.getSelectedIndex();
            if (index >= 0) {
                filmeSelecionado = catalogo.get(index);
                detalhes.setText(filmeSelecionado.getDetalhes());
            }
        });

        alugarDVD.addActionListener(e -> {
            if (filmeSelecionado == null) return;

            if (!filmeSelecionado.alugarDVD()) {
                JOptionPane.showMessageDialog(null, "DVD indisponível!");
            }
            detalhes.setText(filmeSelecionado.getDetalhes());
        });

        alugarFita.addActionListener(e -> {
            if (filmeSelecionado == null) return;

            if (!filmeSelecionado.alugarFita()) {
                JOptionPane.showMessageDialog(null, "Fita indisponível!");
            }
            detalhes.setText(filmeSelecionado.getDetalhes());
        });

        devolverDVD.addActionListener(e -> {
            if (filmeSelecionado == null) return;

            if (!filmeSelecionado.devolverDVD()) {
                JOptionPane.showMessageDialog(null, "Você não alugou DVD!");
            }
            detalhes.setText(filmeSelecionado.getDetalhes());
        });

        devolverFita.addActionListener(e -> {
            if (filmeSelecionado == null) return;

            if (!filmeSelecionado.devolverFita()) {
                JOptionPane.showMessageDialog(null, "Você não alugou fita!");
            }
            detalhes.setText(filmeSelecionado.getDetalhes());
        });

        sair.addActionListener(e -> {
            dispose();
            new TelaInicial();
        });

        setVisible(true);
    }

    private void criarCatalogo() {
    		catalogo.add(new Filme(
    		    "Coraline e o Mundo Secreto",
    		    2009,
    		    "Coraline descobre uma porta para um mundo\n"
    		  + "alternativo onde tudo parece perfeito.",
    		    3,
    		    2
    		));

    		catalogo.add(new Filme(
    		    "Carros 2",
    		    2011,
    		    "O astro das corridas, Relâmpago McQueen e seu amigo Mate,\n"
    		  + "viajam para disputar o Grande Prêmio Mundial.",
    		    4,
    		    3
    		));

    		catalogo.add(new Filme(
    		    "It: A Coisa",
    		    2017,
    		    "Um grupo de crianças investiga desaparecimentos misteriosos\n"
    		  + "em sua cidade e descobre que o responsável é Pennywise,\n"
    		  + "um palhaço sobrenatural.",
    		    5,
    		    3
    		));

    		catalogo.add(new Filme(
    		    "WALL-E",
    		    2008,
    		    "Após destruir a Terra com lixo e poluição, a humanidade abandona o planeta e\n"
    		  + "passa a viver no espaço.\n"
    		  + "Anos depois, um pequeno robô continua limpando a Terra enquanto\n"
    		  + "o retorno humano é adiado.",
    		    6,
    		    7
    		));

    		catalogo.add(new Filme(
    		    "Brilho Eterno de uma Mente sem Lembranças",
    		    2004,
    		    "Após um término doloroso, Joel e Clementine apagam suas memórias um do outro,\n"
    		  + "mas durante o processo Joel percebe que não quer esquecê-la.\n"
    		  + "Ele descobre que até as lembranças ruins fazem parte do amor.",
    		    5,
    		    5
    		));

    		catalogo.add(new Filme(
    		    "Jack e a Mecânica do Coração",
    		    2013,
    		    "Jack nasce com o coração congelado e passa a viver com um coração-relógio\n"
    		  + "para sobreviver.\n"
    		  + "Ao conhecer o mundo, ele precisa seguir regras rígidas,\n"
    		  + "especialmente a de não se apaixonar.",
    		    4,
    		    3
    		));

    		catalogo.add(new Filme(
    		    "Chainsaw Man – O Filme: Arco da Reze",
    		    2025,
    		    "Denji é traído e morto enquanto trabalhava como Caçador de Demônios,\n"
    		  + "mas revive ao se fundir com Pochita, tornando-se o Homem-Motosserra.\n"
    		  + "Em meio a batalhas brutais, ele se envolve com Reze e enfrenta perigos\n"
    		  + "movido pelo amor e pela sobrevivência.",
    		    4,
    		    4
    		));
    }
}