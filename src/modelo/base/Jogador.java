package modelo.base;

import modelo.cartas.Carta;
import java.util.List;
import java.util.ArrayList;

/**
 * Classe que representa a entidade Jogador.
 * Um objeto desta classe encapsula o estado (nome, cartas na mão) e
 * o comportamento associado a um jogador durante a partida[cite: 3].
 */
public class Jogador {

    private String nome;

    // O uso de Generics garante em tempo de compilação que esta lista
    // só aceitará objetos restritos ao tipo Carta, aumentando a segurança do código[cite: 11].
    private List<Carta> mao;

    private boolean disseUno;

    /**
     * Construtor da classe.
     * Futuramente: Deve inicializar a variável 'nome', instanciar a lista
     * vazia para a 'mao' e definir 'disseUno' como false.
     */
    public Jogador(String nome) {

    }

    /**
     * Método para adicionar uma carta comprada ou recebida à mão do jogador.
     * Futuramente: Deve adicionar a carta informada no parâmetro à lista 'mao'.
     */
    public void adicionarCarta(Carta c) {

    }

    /**
     * Método para remover uma carta específica da mão do jogador após um descarte válido.
     * Futuramente: Deve buscar e remover a carta informada da lista 'mao'.
     */
    public void removerCarta(Carta c) {

    }

    /**
     * Método acessor para retornar as cartas atuais da mão do jogador.
     * O uso de métodos acessores (get) evita a exposição pública do atributo,
     * mantendo a boa prática do controle de visibilidade mínima necessária[cite: 6].
     */
    public List<Carta> getMao() {
        return null;
    }

    /**
     * Método para consultar o número de cartas restantes.
     * Futuramente: Deve retornar o tamanho atual da lista 'mao'.
     */
    public int getQuantidadeCartas() {
        return 0;
    }

    /**
     * Método acionado quando o jogador clica no botão para declarar UNO.
     * Futuramente: Deve alterar a variável de instância 'disseUno' para true.
     */
    public void gritarUno() {

    }

    /**
     * Método para aplicar penalidades (ex: não disse UNO ou sofreu um +2/+4).
     * Futuramente: Deve receber uma lista de cartas do motor do jogo e adicioná-las à mão.
     */
    public void penalizar(List<Carta> cartasCompradas) {

    }
}