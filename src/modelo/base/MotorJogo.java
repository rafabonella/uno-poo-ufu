package modelo.base;

import modelo.baralhos.Baralho;
import modelo.cartas.Carta;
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

    /**
     * Método para verificar se a carta escolhida pode ser jogada na mesa.
     * Futuramente: Deve comparar a cor ou o número/ação da carta 'c' com a carta
     * retornada pelo método getCartaTopo(). Deve retornar true se a jogada for válida, ou false caso contrário.
     */
    public boolean validarJogada(Carta c) {
        return false;
    }

    /**
     * Método que executa a ação de descartar uma carta da mão do jogador.
     * Utiliza a cláusula 'throws' na assinatura para alertar que este método pode lançar uma exceção específica da regra de negócio, delegando o tratamento (o bloco try-catch) para quem chamou o método (o ControleFluxo).
     * Futuramente: Deve invocar validarJogada(). Se for inválida, lança a exceção utilizando 'throw new'.
     * Se for válida, remove a carta da mão do jogador, coloca-a na pilha de descarte, aplica o efeito da carta e avança o turno.
     */
    public void jogarCarta(Jogador j, Carta c) throws JogadaInvalidaException {

    }

    /**
     * Método para que o jogador compre uma carta do baralho.
     * Futuramente: Deve retirar a carta do topo do baralho e adicioná-la à mão do jogador, avançando o turno em seguida (se a regra assim definir).
     */
    public void comprarCarta(Jogador j) {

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

    /**
     * Método acessor para descobrir qual é a carta que está atualmente no topo da mesa.
     * Futuramente: Deve retornar o último elemento adicionado na lista 'pilhaDescarte'.
     */
    public Carta getCartaTopo() {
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
        return proximoJogador; // ERRO: A função fala que vai retornar Jogador, mas ta retornando int.D
    }

    // * Método para aplicar a penalidade no jogador.
    public List<Carta> entregarCartas(int quantidade) {      // quantidade: +2 ou +4
        List<Carta> cartasCompradas = new ArrayList<>();
        for (int i = 0; i < quantidade + 1; i++) {
            Carta c = baralho.comprarCarta();          // cada vez que o for roda, compra uma carta do baralho e chama de c
            cartasCompradas.add(c);                         // adiciona a carta c pra lista de cartas compradas
        }
        return cartasCompradas;
    }
}