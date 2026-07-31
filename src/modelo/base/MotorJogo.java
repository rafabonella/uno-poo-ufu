package modelo.base;

import modelo.baralhos.Baralho;
import modelo.baralhos.BaralhoConvencional;
import modelo.baralhos.BaralhoUnoOficial;
import modelo.cartas.*;
import excecoes.JogadaInvalidaException;

import java.util.ArrayList;
import java.util.List;

 // Classe responsável por gerenciar as regras de negócio, os jogadores e o estado da partida.
public class MotorJogo {

    private final List<Jogador> jogadores;
    private Baralho baralho;
    private final List<Carta> pilhaDescarte;
    private boolean sentidoHorario;
    private int indiceJogadorAtual;


    // Construtor da classe MotorJogo.
    public MotorJogo() {
        this.jogadores = new ArrayList<>();
        this.pilhaDescarte = new ArrayList<>();
        this.sentidoHorario = true;
        this.indiceJogadorAtual = 0;
    }

     // Metodo para preparar e iniciar o jogo.
    public void iniciarPartida(int tipoBaralho, List<String> nomes) {
        this.jogadores.clear();   // limpa a lista a cada partida iniciada
        for (String nome : nomes) {
            this.jogadores.add(new Jogador(nome));          // adiciona os jogadores que colocaram seus nomes
        }
        if (tipoBaralho == 1) {
            this.baralho = new BaralhoUnoOficial();           // se for 1, baralho oficial
        } else {
            this.baralho = new BaralhoConvencional();          // se nao for, baralho convencional
        }
        this.baralho.embaralhar();
        for (Jogador j : this.jogadores) {                     // para os jogadores da lista de jogadores
            for (int i = 0; i < 7; i++) {
                Carta cartaComprada = this.baralho.comprarCartaBaralho();               // compra carta do baralho e chama de Carta Comprada
                if(cartaComprada != null) {                                             // se nao for vazia
                    j.adicionarCarta(cartaComprada);                                    // adiciona a carta comprada a mao do jogador, fazendo isso 7 vezes
                }
            }
        }
        this.pilhaDescarte.clear();             // limpa a pilha de descarte da partida passada
        Carta primeiraCarta = this.baralho.comprarCartaBaralho();                   // compra uma carta do baralho e chama de primeira carta
        List<Carta> cartasDevolvidas = new ArrayList<>();

        // Cartas de ação ou coringas não iniciam o jogo, fa-se uma nova compra
        while (primeiraCarta != null && primeiraCarta instanceof CartaAcao) {
            cartasDevolvidas.add(primeiraCarta);
            primeiraCarta = this.baralho.comprarCartaBaralho();
        }

        if (primeiraCarta != null) {
            this.pilhaDescarte.add(primeiraCarta);          // coloca a primeira carta na pilha de descarte iniciando o jogo
        }

        // Devolve as cartas descartadas ao baralho
        if(!cartasDevolvidas.isEmpty()) {
            this.baralho.reabastecer(cartasDevolvidas);
        }

        this.indiceJogadorAtual = 0;
        this.sentidoHorario = true ;            //  reinicia os controles para o padrao
    }

    // Metodo para verificar se a carta escolhida pode ser jogada na mesa
    public boolean validarJogada(Carta c) {
        Carta topo = getCartaTopo();

        // Se não houver carta no topo (início antes de virar a primeira), permite a jogada
        if (topo == null) {
            return true;
        }

        // Cores iguais ou a carta jogada é um Coringa (ESPECIAL) que ignora a cor da mesa
        if(c.getCor() == topo.getCor() || c.getCor() == Cor.ESPECIAL) {
            return true;
        }

        // Mesma numeração
        if(c instanceof CartaNumero cNum && topo instanceof CartaNumero topoNum) {
            return cNum.getNumero() == topoNum.getNumero();
        }

        // Mesma ação
        if(c instanceof CartaAcao cAcao && topo instanceof CartaAcao topoAcao) {
            return cAcao.getAcao() == topoAcao.getAcao();
        }

        return false;
    }

    // Metodo que executa a ação de descartar uma carta da mão do jogador
    public void jogarCarta(Jogador j, Carta c) throws JogadaInvalidaException {

        if(!validarJogada(c)) {
            throw new JogadaInvalidaException("Jogada inválida! Jogue uma carta de mesma cor ou número/ação que a do topo.");
        }

        // Jogada válida: tira do jogador e joga na pilha de descarte, aplicando o seu devido efeito
        j.removerCarta(c);
        this.pilhaDescarte.add(c);

        c.aplicarEfeito(this);
    }

    // Metodo para que o jogador compre uma carta do baralho
    public Carta comprarCarta(Jogador j) {
        Carta comprada = this.baralho.comprarCartaBaralho();

        // Se o baralho acabou, reabastece
        if(comprada == null){
            tentarReabastecerBaralho();
            comprada = this.baralho.comprarCartaBaralho();
        }

        if(comprada != null) {
            j.adicionarCarta(comprada);
        }

        return comprada;
    }

    // Metodo auxiliar
    private void tentarReabastecerBaralho() {
        // Só reabastece se houver cartas suficientes na pilha de descarte
        if(this.pilhaDescarte.size() > 1) {
            Carta topo = this.pilhaDescarte.remove(this.pilhaDescarte.size() - 1);
            this.baralho.reabastecer(new ArrayList<>(this.pilhaDescarte));

            // Limpa a mesa e deixa só a carta do topo
            this.pilhaDescarte.clear();
            this.pilhaDescarte.add(topo);
        }
    }

     // Metodo para gerenciar de quem é a vez na rodada.
    public void avancarTurno() {
        if (sentidoHorario) {               // se o sentido for horario
            indiceJogadorAtual++;           // o indice do jogador anda pra frente
            if (indiceJogadorAtual == jogadores.size()) {       // se o indice do jogador for igual ao tamanho da lista de jogadores
                indiceJogadorAtual = 0;                     // o jogador é agora o primeiro da lista, portanto indice 0
            }
        } else {                                   // se o sentido for anti-horario
            indiceJogadorAtual--;            // o indice do jogador anda pra tras
            if (indiceJogadorAtual < 0) {                           // se o indice do jogador for negativo, quer dizer que ja passou pelo primeiro jogador
                indiceJogadorAtual= jogadores.size() - 1;          // o jogador é agora o ultimo da lista de jogadores
            }
        }
    }

     // Método acionado pelo efeito da carta de ação "Inverter".
    public void reverterSentido() {
        this.sentidoHorario = !this.sentidoHorario;     // inverte o booleano
        if (jogadores.size() == 2) {                    // pelas regras: caso tenha apenas 2 jogadores
            this.avancarTurno();
            this.avancarTurno();
        } else {
            this.avancarTurno();
        }
    }

     // Método acionado pelo efeito das cartas "Pular", "+2" e "+4".
    public void pularProximo() {
        avancarTurno();     // avanca o proprio turno
        avancarTurno();     // avanca o turno do proximo
    }

    // Metodo para ver qual é a carta que está atualmente no topo da mesa
    public Carta getCartaTopo() {
        if(this.pilhaDescarte != null && !this.pilhaDescarte.isEmpty()) {
            return this.pilhaDescarte.get(this.pilhaDescarte.size() - 1);
        }
        return null;
    }

     // Método para verificar a condição final da partida.
    public boolean verificarVitoria() {
        for(Jogador j : jogadores) {
            if(j.getQuantidadeCartas() == 0) {
                return true;
            }
        }
        return false;
    }

     // Metodo para devolver o jogador atual para a interface gráfica
     public Jogador getJogadorAtual() {
         return this.jogadores.get(this.indiceJogadorAtual);
     }

    // Metodo para verificar o indice do proximo jogador.
    public Jogador getProximoJogador() {
        int proximoJogador;
        if (sentidoHorario) {               // se o sentido for horario
            proximoJogador = indiceJogadorAtual + 1;            // o indice do proximo jogador sera o atual + 1
            if (indiceJogadorAtual + 1 == jogadores.size()) {       // se o indice do proximo jogador for igual ao tamanho da lista de jogadores
                proximoJogador = 0;                     // o proximo jogador é o primeiro da lista, portanto indice 0
            }
        } else {                                   // se o sentido for anti-horario
            proximoJogador = indiceJogadorAtual - 1;            // o indice do proximo jogador sera o atual - 1
            if (indiceJogadorAtual - 1 < 0) {                           // se o indice do proximo jogador for negativo, quer dizer que ja passou pelo primeiro jogador
                proximoJogador = jogadores.size() - 1;          // o proximo jogador é o ultimo da lista de jogadores
            }
        }
        return jogadores.get(proximoJogador);
    }

    // Metodo para aplicar a penalidade no jogador.
    public List<Carta> entregarCartas(int quantidade) {      // quantidade: +2 ou +4
        List<Carta> cartasCompradas = new ArrayList<>();
        for (int i = 0; i < quantidade; i++) {
            Carta c = baralho.comprarCartaBaralho();          // cada vez que o for roda, compra uma carta do baralho e chama de c

            // Se o baralho acabar, reabastece
            if (c == null) {
                tentarReabastecerBaralho();
                c = baralho.comprarCartaBaralho();
            }

            if (c != null) {                                  // caso o baralho acabe durante a punicao
                cartasCompradas.add(c);                       // adiciona a carta c pra lista de cartas compradas
            }
        }
        return cartasCompradas;
    }
     // Adicione este método dentro da classe MotorJogo.java
     public Baralho getBaralhoAtual() {
         return this.baralho;
     }
}