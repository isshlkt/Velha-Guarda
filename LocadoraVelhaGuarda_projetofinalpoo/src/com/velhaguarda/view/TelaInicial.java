package com.velhaguarda.view;

import javax.swing.*;

public class TelaInicial extends JFrame {

    public TelaInicial() {
        setTitle("Locadora Velha Guarda");
        setSize(400, 200);
        setLayout(null);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);

        JLabel titulo = new JLabel("Locadora Velha Guarda");
        titulo.setBounds(123, 20, 200, 20);

        JButton login = new JButton("Login");
        login.setBounds(130, 60, 120, 25);

        JButton cadastro = new JButton("Criar Conta");
        cadastro.setBounds(130, 95, 120, 25);

        JButton fechar = new JButton("Fechar");
        fechar.setBounds(130, 130, 120, 25);

        add(titulo);
        add(login);
        add(cadastro);
        add(fechar);

        login.addActionListener(e -> {
            dispose();
            new TelaLogin();
        });

        cadastro.addActionListener(e -> {
            dispose();
            new TelaCadastro();
        });

        fechar.addActionListener(e -> System.exit(0));

        setVisible(true);
    }
}