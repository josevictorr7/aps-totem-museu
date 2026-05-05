package com.aps.modelo;

public class Administrador {

    // Estou definindo um usuario e senha padrão e imutável, péssimo para segurança, mas suficiente por enquanto.

    private static final String usuario = "administrador";
    private static final String senha = "admin";

    public Administrador() {}

    // Retorna quando o usuario e senha pré definidos acima, são iguais aos digitados pelo usuário final.

    public boolean autenticar(String usuarioDigitado, String senhaDigita) {
        return usuario.equals(usuarioDigitado) && senha.equals(senhaDigita);
    }

}
