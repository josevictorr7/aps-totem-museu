package com.aps.modelo;

// Entidade Alternativa, se tivesse um banco de dados seria uma tabela lá dentro.
// Saudades Spring Boot

public class Alternativa {

    // Atributos que eu defini para a classe alternativa são apenas o seu texto e a letra correspondente.

    private char letra;
    private String texto;

    // Construtor com todos os atributos, só se instancia uma nova alternativa passando esses dois parametros.

    public Alternativa(char letra, String texto) {
        this.letra = letra;
        this.texto = texto;
    }

    // Getters simples

    public char getLetra() {
        return letra;
    }

    public String getTexto() {
        return texto;
    }

    // toString simples

    public String toString() {
        return letra + texto;
    }
}
