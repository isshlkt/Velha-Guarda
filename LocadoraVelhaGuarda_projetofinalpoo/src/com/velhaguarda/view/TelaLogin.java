package com.velhaguarda.view;

import javax.swing.*;
import com.velhaguarda.service.ArquivoService;

public class TelaLogin extends JFrame {

    public TelaLogin() {
        setTitle("Login");
        setSize(300, 230);
        setLayout(null);
        setLocationRelativeTo(null);

        JLabel l1 = new JLabel("Usuário:");
        l1.setBounds(30, 30, 80, 20);

        JTextField usuario = new JTextField();
        usuario.setBounds(100, 30, 150, 20);

        JLabel l2 = new JLabel("Senha:");
        l2.setBounds(30, 70, 80, 20);

        JPasswordField senha = new JPasswordField();
        senha.setBounds(100, 70, 150, 20);

        JButton entrar = new JButton("Entrar");
        entrar.setBounds(40, 120, 90, 25);

        JButton cancelar = new JButton("Cancelar");
        cancelar.setBounds(150, 120, 100, 25);

        add(l1); add(usuario);
        add(l2); add(senha);
        add(entrar); add(cancelar);

        entrar.addActionListener(e -> {
            if (ArquivoService.validarLogin(
                    usuario.getText(),
                    new String(senha.getPassword()))) {
                dispose();
                new TelaCatalogo();
            } else {
                JOptionPane.showMessageDialog(null, "Login inválido");
            }
        });

        cancelar.addActionListener(e -> {
            dispose();
            new TelaInicial();
        });

        setVisible(true);
    }
}