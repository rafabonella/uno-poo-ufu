package modelo.baralhos;

/**
 * Classe que representa o baralho oficial do jogo UNO.
 * Ao utilizar a palavra-chave "extends", esta subclasse herda todas as variáveis e
 * métodos da superclasse Baralho (como a lista de cartas e o método de embaralhar).
 */
public class BaralhoUnoOficial extends Baralho {

    /**
     * Construtor da classe BaralhoUnoOficial.
     * Futuramente: Deve acionar o método de inicialização para que as cartas
     * sejam criadas na memória assim que um novo jogo oficial for instanciado.
     */
    public BaralhoUnoOficial() {
        super(); // Chama o construtor da superclasse para inicializar a lista de cartas genérica[cite: 7]
    }

    /**
     * Implementação obrigatória do método abstrato definido na classe mãe Baralho[cite: 8].
     * Como a superclasse definiu este método como abstrato, o BaralhoUnoOficial
     * NECESSARIAMENTE tem que prover uma implementação para ele[cite: 8].
     *
     * Futuramente: Aqui você deve programar a criação das cartas originais do UNO.
     * Deverá instanciar objetos do tipo CartaNumero (ex: Azul 0 a 9) e CartaAcao
     * (ex: Pular, Inverter, +4) utilizando os enums de Cor e TipoAcao, adicionando-os
     * à lista herdada 'cartas'.
     */
    @Override
    protected void inicializarBaralho() {

    }
}