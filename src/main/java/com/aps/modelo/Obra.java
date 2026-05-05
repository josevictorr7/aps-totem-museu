package com.aps.modelo;

// Entidade obra, nossa classe model para as obras.

public class Obra {

    // Atributos de Obra, nomeImagem vai receber o nome do arquivo local que vamos ter com as imagens dos robôs.

    private String titulo;
    private String descricao;
    private String nomeImagem;

    // Construtor com todos os argumentos, só é possível criar novas Obras se colocar todos esses parametros.

    public Obra(String titulo, String descricao, String nomeImagem) {
        this.titulo = titulo;
        this.descricao = descricao;
        this.nomeImagem = nomeImagem;
    }

    // Getters simples, para que outras classes possam usar esses atributos sem quebrar nosso encapsulamento.

    public String getTitulo() {
        return titulo;
    }

    public String getDescricao() {
        return descricao;
    }

    public String getNomeImagem() {
        return nomeImagem;
    }

    // ToString simples

    @Override
    public String toString() {
        return titulo;
    }
}
