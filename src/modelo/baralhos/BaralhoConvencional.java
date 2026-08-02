package modelo.baralhos;

/**
 * Classe que representa a simulação do jogo UNO utilizando um baralho comum de 52 cartas.
 * Ao utilizar "extends Baralho", esta subclasse herda as características (como a lista de cartas)
 * e os métodos concretos (como embaralhar) da superclasse[cite: 7].
 */
public class BaralhoConvencional extends Baralho {

    /**
     * Construtor da classe BaralhoConvencional.
     * Futuramente: Deve chamar a inicialização do baralho para que as cartas sejam
     * criadas assim que o objeto for instanciado.
     */
    public BaralhoConvencional() {
        super(); // Chama o construtor da superclasse para inicializar a lista de cartas[cite: 7]
    }

    /**
     * Implementação obrigatória do método abstrato definido na classe mãe[cite: 8].
     * Como a classe Baralho definiu este método como abstrato, o BaralhoConvencional
     * NECESSARIAMENTE tem que prover uma implementação para ele[cite: 8].
     *
     * Futuramente: Aqui você deve programar o mapeamento definido no enunciado.
     * Deverá instanciar objetos do tipo CartaNumero e CartaAcao usando naipes como cores
     * (ex: Copas = Vermelho) e figuras como ações (ex: Valete = Pular), adicionando-os
     * à lista herdada 'cartas'.
     */
    @Override
    protected void inicializarBaralho() {

    }
}