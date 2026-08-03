package modelo.base;

import modelo.baralhos.Baralho;
import modelo.cartas.*;
import modelo.base.Cor;
import excecoes.JogadaInvalidaException;

import java.util.ArrayList;
import java.util.List;
/**
 * Classe responsável por gerenciar as regras de negócio, os jogadores e o estado da partida.
 */
public class MotorJogo {

    // O uso de modificadores private garante o encapsulamento, forçando o acesso a essas variáveis exclusivamente por meio dos métodos da própria classe.
    // A utilização de polimorfismo paramétrico (Generics) garante em tempo de compilação que as listas só aceitarão os tipos definidos, aumentando a segurança.
    private List<Jogador> jogadores;
    private Baralho baralho;
    private List<Carta> pilhaDescarte;
    private boolean sentidoHorario;
    private int indiceJogadorAtual;

    /**
     * Construtor da classe MotorJogo.
     * Futuramente: Deve inicializar as listas (utilizando ArrayList, por exemplo) e definir o sentido inicial como horário (true).
     */
    public MotorJogo() {

    }

    /**
     * Método para preparar e iniciar o jogo.
     * Futuramente: Deve instanciar os jogadores com os nomes fornecidos,
     * instanciar o baralho correto com base no 'tipoBaralho' escolhido,
     * embaralhar as cartas, distribuir 7 cartas para cada jogador e virar a primeira carta na pilha de descarte.
     */
    public void iniciarPartida(int tipoBaralho, List<String> nomes) {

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
    public void comprarCarta(Jogador j) {
        Carta comprada = this.baralho.comprarCartaBaralho();

        if(comprada != null) {
            j.adicionarCarta(comprada);
        }

        // O metodo avancarTurno() será conectado aqui após finalizar a Parte A da frente 3.
    }

    /**
     * Método para gerenciar de quem é a vez na rodada.
     * Futuramente: Deve incrementar ou decrementar o 'indiceJogadorAtual'
     * com base no valor de 'sentidoHorario', implementando uma lógica circular para que o índice retorne a zero (ou ao último) ao final da lista de jogadores.
     */
    public void avancarTurno() {

    }

    /**
     * Método acionado pelo efeito da carta de ação "Inverter".
     * Futuramente: Deve simplesmente inverter o valor booleano da variável 'sentidoHorario'.
     */
    public void reverterSentido() {

    }

    /**
     * Método acionado pelo efeito das cartas "Pular", "+2" e "+4".
     * Futuramente: Deve avançar o turno uma vez a mais, fazendo com que o próximo jogador da roda perca a vez.
     */
    public void pularProximo() {

    }

    // Metodo para ver qual é a carta que está atualmente no topo da mesa
    public Carta getCartaTopo() {
        if(this.pilhaDescarte != null && !this.pilhaDescarte.isEmpty()) {
            return this.pilhaDescarte.get(this.pilhaDescarte.size() - 1);
        }
        return null;
    }

    /**
     * Método para verificar a condição final da partida.
     * Futuramente: Deve checar se algum jogador na lista possui o método getQuantidadeCartas() igual a zero.
     */
    public boolean verificarVitoria() {
        return false;
    }

    // * Método para verificar o indice do proximo jogador.
        public Jogador getProximoJogador() {
        int proximoJogador;
        if (sentidoHorario == true) {               // se o sentido for horario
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
        return proximoJogador; // ERRO: A função fala que vai retornar Jogador, mas ta retornando int.
    }

    // * Método para aplicar a penalidade no jogador.
    public List<Carta> entregarCartas(int quantidade) {      // quantidade: +2 ou +4
        List<Carta> cartasCompradas = new ArrayList<>();
        for (int i = 0; i < quantidade + 1; i++) {
            Carta c = baralho.comprarCartaBaralho();          // cada vez que o for roda, compra uma carta do baralho e chama de c
            cartasCompradas.add(c);                         // adiciona a carta c pra lista de cartas compradas
        }
        return cartasCompradas;
    }
}