package com.aps.modelo;

import java.util.ArrayList;

public class Relatorio {

    // Puxa a instancia unica do Repositorio para ter acesso aos dados coletados.

    private Repositorio repositorio;

    public Relatorio() {
        this.repositorio = Repositorio.getRepositorio();
    }

    // Retorna o total de visitantes que responderam o questionario.

    public int totalRespondentes() {
        return repositorio.getTotalResposta();
    }

    // Calcula a media de acertos de todos os visitantes.
    // Soma todos os acertos e divide pelo total de respostas * total de questoes.
    // Retorna um valor entre 0.0 e 1.0, onde 1.0 = 100%.

    public double mediaAcertos() {
        ArrayList<RespostaVisitante> lista = repositorio.getResposta();
        if (lista.isEmpty()) return 0.0;

        int totalAcertos = 0;
        int totalQuestoes = repositorio.getQuestoes().size();

        for (RespostaVisitante r : lista) {
            totalAcertos += r.getAcertos();
        }

        return (double) totalAcertos / (lista.size() * totalQuestoes);
    }

    // Calcula o percentual de cada alternativa escolhida por questao.
    // Retorna uma matriz onde [questao][alternativa]: 0=A, 1=B, 2=C, 3=D.
    // Exemplo: percentual[0][2] = quantos % escolheram C na questao 1.

    public double[][] percentualPorAlternativa() {
        ArrayList<Questao> questoes = repositorio.getQuestoes();
        ArrayList<RespostaVisitante> respostas = repositorio.getResposta();

        int nQ = questoes.size();
        int[][] contagem = new int[nQ][4];
        double[][] percentual = new double[nQ][4];

        if (respostas.isEmpty()) return percentual;

        for (RespostaVisitante r : respostas) {
            for (int q = 0; q < nQ; q++) {
                int idx = letraParaIndice(r.getResposta(q));
                if (idx >= 0) contagem[q][idx]++;
            }
        }

        int total = respostas.size();
        for (int q = 0; q < nQ; q++) {
            for (int a = 0; a < 4; a++) {
                percentual[q][a] = (double) contagem[q][a] / total;
            }
        }

        return percentual;
    }

    // Gera o texto completo do relatorio para ser exibido na tela do admin.
    // Mostra total de respondentes, media de acertos, detalhamento por questao
    // e uma sugestao de decisao baseada no desempenho geral.

    public String gerarTextoRelatorio() {
        ArrayList<Questao> questoes = repositorio.getQuestoes();
        double[][] perc = percentualPorAlternativa();

        StringBuilder sb = new StringBuilder();
        sb.append("╔══════════════════════════════════════╗\n");
        sb.append("║       RELATÓRIO DO QUESTIONÁRIO      ║\n");
        sb.append("╚══════════════════════════════════════╝\n\n");
        sb.append("Total de respondentes : ").append(totalRespondentes()).append("\n");
        sb.append(String.format("Média de acertos      : %.1f%%\n\n", mediaAcertos() * 100));

        if (totalRespondentes() == 0) {
            sb.append("Nenhuma resposta coletada até o momento.");
            return sb.toString();
        }

        sb.append("─── Detalhamento por questão ───\n\n");
        for (int q = 0; q < questoes.size(); q++) {
            Questao questao = questoes.get(q);
            sb.append("Q").append(q + 1).append(": ").append(questao.getEnunciado()).append("\n");
            char[] letras = {'A', 'B', 'C', 'D'};
            for (int a = 0; a < 4; a++) {
                char letra = letras[a];
                boolean gabarito = (letra == questao.getGabarito());
                sb.append(String.format("  %s) %5.1f%%  %s\n",
                        letra, perc[q][a] * 100, gabarito ? "← CORRETA" : ""));
            }
            sb.append("\n");
        }

        // Com base na media geral, sugere uma decisao ao administrador.
        // Menos de 5 respostas = amostra pequena demais para decidir.

        sb.append("─── Análise / Sugestão ───\n\n");
        double media = mediaAcertos();
        if (totalRespondentes() < 5) {
            sb.append("Amostras insuficientes para sugestão confiável.\n");
        } else if (media >= 0.8) {
            sb.append("✔ Excelente! O público demonstra boa compreensão da exposição.\n");
            sb.append("  Sugestão: manter a temporada e ampliar o acervo.\n");
        } else if (media >= 0.5) {
            sb.append("◉ Desempenho mediano. Revisar textos das obras pode ajudar.\n");
            sb.append("  Sugestão: melhorar descrições das obras com menor acerto.\n");
        } else {
            sb.append("✗ Desempenho baixo. O conteúdo pode estar pouco acessível.\n");
            sb.append("  Sugestão: considerar revisão do tema ou encerramento da temporada.\n");
        }

        return sb.toString();
    }

    // Converte a letra da alternativa em indice numerico para usar na matriz.
    // A=0, B=1, C=2, D=3. Retorna -1 se a letra for invalida.

    private int letraParaIndice(char letra) {
        switch (Character.toUpperCase(letra)) {
            case 'A': return 0;
            case 'B': return 1;
            case 'C': return 2;
            case 'D': return 3;
            default:  return -1;
        }
    }
}