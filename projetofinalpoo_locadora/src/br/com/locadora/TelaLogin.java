package br.com.locadora;

import javax.swing.*;
import java.util.ArrayList;

public class TelaLogin {

    public static void main(String[] args) {

        // ===== LOGIN / CADASTRO =====
        String[] opcoes = {"Login", "Criar Conta", "Sair"};
        int escolha = JOptionPane.showOptionDialog(
                null,
                "Bem-vindo à Locadora Nostálgica",
                "Menu",
                JOptionPane.DEFAULT_OPTION,
                JOptionPane.INFORMATION_MESSAGE,
                null,
                opcoes,
                opcoes[0]
        );

        if (escolha == 2 || escolha == JOptionPane.CLOSED_OPTION) {
            return;
        }

        if (escolha == 1) {
            String matricula = JOptionPane.showInputDialog("Matrícula:");
            String nome = JOptionPane.showInputDialog("Nome:");
            String senha = JOptionPane.showInputDialog("Senha:");

            if (UsuarioService.usuarioExiste(matricula)) {
                JOptionPane.showMessageDialog(null,
                        "Conta já existente! Faça login.");
            } else {
                UsuarioService.cadastrar(new Usuario(matricula, nome, senha));
                JOptionPane.showMessageDialog(null,
                        "Conta criada com sucesso!");
            }
        }

        String matricula = JOptionPane.showInputDialog("Matrícula:");
        String senha = JOptionPane.showInputDialog("Senha:");

        Usuario usuario = UsuarioService.login(matricula, senha);

        if (usuario == null) {
            JOptionPane.showMessageDialog(null, "Login inválido!");
            return;
        }

        // ===== CATÁLOGO =====
        ArrayList<String> nomes = new ArrayList<>();
        ArrayList<Midia> midias = new ArrayList<>();
        ArrayList<Integer> estoque = new ArrayList<>();

        nomes.add("Brilho Eterno de uma Mente sem Lembranças");
        midias.add(new Dvd(nomes.get(0), 2004));
        estoque.add(2);

        nomes.add("Coraline e o Mundo Secreto");
        midias.add(new Dvd(nomes.get(1), 2009));
        estoque.add(1);

        nomes.add("Carros 2");
        midias.add(new Dvd(nomes.get(2), 2011));
        estoque.add(0);

        // ===== MENU DE ALUGUEL =====
        boolean rodando = true;
        ArrayList<Emprestimo> emprestimos = new ArrayList<>();

        while (rodando) {

            String[] botoes = new String[nomes.size() + 2];

            for (int i = 0; i < nomes.size(); i++) {
                botoes[i] = "Alugar: " + nomes.get(i)
                        + " (" + estoque.get(i) + ")";
            }

            botoes[nomes.size()] = "Devolver tudo";
            botoes[nomes.size() + 1] = "Sair";

            int escolhaFilme = JOptionPane.showOptionDialog(
                    null,
                    "Escolha um filme para alugar",
                    "Locadora",
                    JOptionPane.DEFAULT_OPTION,
                    JOptionPane.INFORMATION_MESSAGE,
                    null,
                    botoes,
                    botoes[0]
            );

            // Fechar janela ou sair
            if (escolhaFilme == JOptionPane.CLOSED_OPTION
                    || escolhaFilme == nomes.size() + 1) {
                rodando = false;
                continue;
            }

            // Devolver tudo
            if (escolhaFilme == nomes.size()) {
                double multaTotal = 0;
                for (Emprestimo e : emprestimos) {
                    multaTotal += e.devolver();
                }

                JOptionPane.showMessageDialog(null,
                        multaTotal > 0
                                ? "Multa total: R$ " + multaTotal
                                : "Devolução realizada sem multa!");

                emprestimos.clear();
                continue;
            }

            // Verificar estoque
            if (estoque.get(escolhaFilme) <= 0) {
                JOptionPane.showMessageDialog(null,
                        "Filme indisponível!");
                continue;
            }

            // Alugar
            Emprestimo emp = new Emprestimo(midias.get(escolhaFilme), usuario);
            emprestimos.add(emp);
            estoque.set(escolhaFilme, estoque.get(escolhaFilme) - 1);

            JOptionPane.showMessageDialog(null,
                    "Você alugou: " + nomes.get(escolhaFilme));
        }

        JOptionPane.showMessageDialog(null, "Obrigado por usar a locadora!");
    }
}