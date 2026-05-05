package com.aps.modelo;

// Entidade questão, aqui guarda os métodos e atributos da classe Questão, separando as responsabilidades.

public class Questao {

    // Temos apenas esses 3 atributos.
    // Alternativas é um array por que vai guardar as alternativas dentro desse objeto chamado Alternativa. [A, B, C, D]
    // E Gabarito é um char, por que vai guardar apenas a letra correta.

    private String enunciado;
    private Alternativa[] alternativas;
    private char gabarito;

    // Construtor simples, com todos os atributos.

    public Questao(String enunciado, Alternativa[] alternativas, char gabarito) {
        this.enunciado = enunciado;
        this.alternativas = alternativas;
        this.gabarito = gabarito;
    }

    // Getters simples.

    public Alternativa[] getAlternativas() {
        return alternativas;
    }

    public String getEnunciado() {
        return enunciado;
    }

    public char getGabarito() {
        return gabarito;
    }

    public void setEnunciado(String enunciado) {
        this.enunciado = enunciado;
    }

    public void setGabarito(char gabarito) {
        this.gabarito = gabarito;
    }

    // Esse metodo aqui é importante, ele vai nos dizer se a alternativa escolhida pelo usuário esta correta ou não.
    // Retorna um boolean, se AlternativaEscolhida == Gabirito (mesmas letras) retorna true.

    public boolean alternativaEstaCorreta(char AlternativaEscolhida) {
        return AlternativaEscolhida == gabarito;
    }

    public String toString() {
        return "Enunciado: " + enunciado;
    }
}
