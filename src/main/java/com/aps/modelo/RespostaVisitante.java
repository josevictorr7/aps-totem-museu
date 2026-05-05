package com.aps.modelo;

public class RespostaVisitante {

    private int numeroVisitante;
    private char[] resposta;
    private int acertos;
    private long tempoUsado;

    // Construtor, e para ser inicializado depende do numeroVistante (identificador unico).

    public RespostaVisitante(int numeroVisitante, int totalQuestoes) {
        this.numeroVisitante = numeroVisitante;
        this.resposta = new char[totalQuestoes];
        this.acertos = acertos;
        this.tempoUsado = System.currentTimeMillis();
    }

    // Getters simples.

    public int getNumeroVisitante() {
        return numeroVisitante;
    }

    public char getResposta(int indice) {
        return resposta[indice];
    }

    public int getAcertos() {
        return acertos;
    }

    public long getTempoUsado() {
        return tempoUsado;
    }

    public void registrarResposta(int indiceQuestao, char alternativaEscolhida) {
        resposta[indiceQuestao] = alternativaEscolhida;
    }

    public void calcularAcertos(Questao[] questao) {
        acertos = 0;
        for (int i = 0; i < questao.length; i++) {
            if(resposta[i] != '\0' && questao[i].alternativaEstaCorreta(resposta[i])) {
                acertos++;
            }
        }
    }



}
