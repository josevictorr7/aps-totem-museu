package com.aps.modelo;

import java.util.ArrayList;

public class Repositorio {

    // Isso é Singleton, garante que a classe Repositorio só seja instanciada só uma vez no código inteiro.
    // Para não ter risco de ser instanciada novamente, e perdermos os contatos entre dados.

    private static Repositorio repositorio;

    public static Repositorio getRepositorio() {
        if (repositorio == null) {
            repositorio = new Repositorio();
        }
        return repositorio;
    }

    // Instanciamento das nossas classes.
    // contadorVisitante é para termos um dado de quantas pessoas responderam o questionario. Sem precisar pedir dados pessoais.
    // Cada vez que um usuario começar a responder o questionario, incrementa 1.

    private ArrayList<Obra> obras;
    private ArrayList<Questao> questoes;
    private ArrayList<RespostaVisitante> respostasVisitante;
    private int contadorVisitante;

    private Repositorio() {
        obras = new ArrayList<>();
        questoes = new ArrayList<>();
        respostasVisitante = new ArrayList<>();
        contadorVisitante = 0;
        carregarDadosIniciais();
    }

    // Aqui é meio que o "Service" da entidade Obras.
    // É onde o admin vai poder adicionar, remover ou editar obras.

    public ArrayList<Obra> getObras() {
        return obras;
    }

    public void adicionarObra(String titulo, String descricao, String nomeImagem) {
        obras.add(new Obra(titulo, descricao, nomeImagem));
    }

    public void removerObra(int indice) {
        if (indice >= 0 && indice < obras.size()) {
            obras.remove(indice);
        }
    }

    // Aqui é a mesma coisa. É um crud das nossas questões.

    public ArrayList<Questao> getQuestoes() { return questoes; }

    public Questao[] getQuestoesArray() {
        return questoes.toArray(new Questao[0]);
    }

    public void adicionarQuestao(String enunciado, String textoA, String textoB,
                                 String textoC, String textoD, char gabarito) {

        Alternativa[] alternativas = {
                new Alternativa('A', textoA),
                new Alternativa('B', textoB),
                new Alternativa('C', textoC),
                new Alternativa('D', textoD)
        };

        questoes.add(new Questao(enunciado, alternativas, gabarito));
    }

    public boolean removerQuestao(int indice) {
        if (indice >= 0 && indice < questoes.size()) {
            questoes.remove(indice);
            return true;
        }
        return false;
    }

    // Cria uma nova resposta para o visitante atual, incrementa o contador e adiciona na lista.

    public RespostaVisitante novaResposta() {
        contadorVisitante++;
        RespostaVisitante respostaVisitante = new RespostaVisitante(contadorVisitante, questoes.size());
        respostasVisitante.add(respostaVisitante);
        return respostaVisitante;
    }

    public ArrayList<RespostaVisitante> getResposta() {
        return respostasVisitante;
    }

    // Total de respostas do questionario.

    public int getTotalResposta() {
        return respostasVisitante.size();
    }

    // Aqui vamos pré-carregar os dados iniciais, simulando um banco de dados.

    private void carregarDadosIniciais() {
        adicionarObra("Sojourner (1997)",
                "O Sojourner foi o primeiro rover a circular pela superfície de Marte, chegando na missão Mars Pathfinder. Ele era pequeno, mas conseguiu analisar rochas e o solo marciano com sucesso. Sua missão durou cerca de 3 meses e abriu caminho para futuras explorações.",
                "caminhoImagem");

        adicionarObra("Spirit (2004)",
                "O rover Spirit pousou em Marte com o objetivo de estudar rochas e procurar sinais de água antiga. Ele encontrou evidências de que o planeta já teve ambientes úmidos no passado. Funcionou até 2010, superando muito o tempo previsto.",
                "caminhoImagem");

        adicionarObra("Opportunity (2004)",
                "Opportunity foi enviado junto com o Spirit e teve uma missão extremamente duradoura. Ele percorreu grandes distâncias em Marte e encontrou provas fortes de água no passado. Ficou ativo por quase 15 anos, até 2018.",
                "caminhoImagem");

        adicionarObra("Curiosity (2012)",
                "O Curiosity é um rover mais avançado, equipado como um laboratório científico completo. Ele analisa o solo, a atmosfera e rochas para entender se Marte já teve condições de vida. Continua ativo até hoje explorando a cratera Gale.",
                "caminhoImagem");

        adicionarObra("Perseverance (2021)",
                "O Perseverance é um dos robôs mais modernos enviados a Marte. Ele busca sinais de vida antiga e coleta amostras para futuras missões trazerem à Terra. Também testa novas tecnologias para exploração espacial.",
                "caminhoImagem");

        adicionarObra("Ingenuity (2021)",
                "O Ingenuity é um pequeno helicóptero que acompanha o rover Perseverance. Ele foi o primeiro a realizar voos controlados em outro planeta. Sua função é testar novas formas de explorar Marte pelo ar.",
                "caminhoImagem");

        adicionarObra("Viking 1 (1976)",
                "O Viking 1 foi o primeiro robô a pousar com sucesso em Marte e enviar imagens da superfície. Ele realizou experimentos para tentar detectar vida no planeta. Seus dados foram fundamentais para o conhecimento inicial de Marte.",
                "caminhoImagem");

        adicionarObra("Viking 2 (1976)",
                "O Viking 2 chegou pouco depois do Viking 1 e também estudou o ambiente marciano. Ele analisou o solo, o clima e tirou diversas imagens. Ajudou a confirmar informações importantes sobre o planeta.",
                "caminhoImagem");

        adicionarObra("Phoenix (2008)",
                "A sonda Phoenix pousou na região polar de Marte para estudar gelo e solo. Ela confirmou a presença de água congelada logo abaixo da superfície. Sua missão trouxe novas informações sobre o clima marciano.",
                "caminhoImagem");

        adicionarObra("InSight (2018)",
                "O InSight foi projetado para estudar o interior de Marte, diferente dos outros rovers. Ele detectou tremores chamados 'marsquakes' e ajudou a entender a estrutura interna do planeta. Funcionou até 2022.",
                "caminhoImagem");

        adicionarQuestao("Qual foi o primeiro rover a circular pela superfície de Marte?",
                "Spirit",
                "Opportunity",
                "Sojourner",
                "Curiosity",
                'C');

        adicionarQuestao("Qual era o nome da missão que o rover Sojourner foi enviado?",
                "Viking",
                "Mars Pathfinder",
                "Apollo",
                "InSight",
                'B');

        adicionarQuestao("Qual era o objetivo do rover Spirit?",
                "Testar voo em Marte",
                "Estudar o interior do planeta",
                "Procurar sinais de água antiga",
                "Coletar amostras para a Terra",
                'C');

        adicionarQuestao("Por quanto tempo aproximadamente o rover Opportunity ficou ativo em Marte?",
                "5 anos",
                "10 anos",
                "Quase 15 meses",
                "Quase 15 anos",
                'D');

        adicionarQuestao("Em qual local de Marte o rover Curiosity está realizando suas explorações?",
                "Cratera Gale",
                "Monte Olimpo",
                "Polo Norte",
                "Vale Marineris",
                'A');
    }
}
