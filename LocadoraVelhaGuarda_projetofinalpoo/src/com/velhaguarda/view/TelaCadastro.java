package com.velhaguarda.view;

import javax.swing.*;
import com.velhaguarda.service.ArquivoService;

public class TelaCadastro extends JFrame {

    public TelaCadastro() {
        setTitle("Cadastro");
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

        JButton salvar = new JButton("Salvar");
        salvar.setBounds(40, 120, 90, 25);

        JButton cancelar = new JButton("Cancelar");
        cancelar.setBounds(150, 120, 100, 25);

        add(l1); add(usuario);
        add(l2); add(senha);
        add(salvar); add(cancelar);

        salvar.addActionListener(e -> {
            ArquivoService.salvarUsuario(
                usuario.getText() + ";" + new String(senha.getPassword())
            );
            dispose();
            new TelaInicial();
        });

        cancelar.addActionListener(e -> {
            dispose();
            new TelaInicial();
        });

        setVisible(true);
    }
}