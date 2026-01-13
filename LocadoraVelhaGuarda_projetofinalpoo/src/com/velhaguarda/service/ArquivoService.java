package com.velhaguarda.service;

import java.io.*;

public class ArquivoService {

    public static final String ARQUIVO = "usuarios.txt";

    public static void salvarUsuario(String linha) {
        try {
            FileWriter fw = new FileWriter(ARQUIVO, true);
            fw.write(linha + "\n");
            fw.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static boolean validarLogin(String login, String senha) {
        try {
            BufferedReader br = new BufferedReader(new FileReader(ARQUIVO));
            String linha;

            while ((linha = br.readLine()) != null) {
                String[] partes = linha.split(";");
                if (partes[0].equals(login) && partes[1].equals(senha)) {
                    br.close();
                    return true;
                }
            }
            br.close();
        } catch (IOException e) {
            return false;
        }
        return false;
    }
}