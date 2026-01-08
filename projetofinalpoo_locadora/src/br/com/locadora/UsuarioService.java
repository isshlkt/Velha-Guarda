package br.com.locadora;

import java.util.ArrayList;

public class UsuarioService {
    private static ArrayList<Usuario> usuarios = new ArrayList<>();

    public static void cadastrar(Usuario usuario) {
        usuarios.add(usuario);
    }

    public static Usuario login(String matricula, String senha) {
        for (Usuario u : usuarios) {
            if (u.getMatricula().equals(matricula) && u.getSenha().equals(senha)) {
                return u;
            }
        }
        return null;
    }
    
    public static boolean usuarioExiste (String matricula) {
        for (Usuario u : usuarios) {
            if (u.getMatricula().equals(matricula)) {
                return true;
            }
        }
        return false;
    }
}

