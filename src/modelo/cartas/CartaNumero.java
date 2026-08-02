package modelo.cartas;

import modelo.base.Cor;
import modelo.base.MotorJogo;

/**
 * Classe que representa uma carta numérica convencional do jogo UNO.
 * Utiliza o conceito de herança ao estender a superclasse abstrata Carta, tornando-se uma subclasse[cite: 7].
 */
public class CartaNumero extends Carta {

    // O modificador private garante o encapsulamento, tornando este atributo
    // acessível apenas dentro da própria classe CartaNumero[cite: 6].
    private int numero;

    /**
     * Construtor da subclasse CartaNumero.
     * Futuramente: Deve utilizar a palavra-chave 'super' para invocar o construtor
     * da superclasse e inicializar a 'cor' herdada, além de inicializar o atributo específico 'numero'[cite: 7].
     */
    public CartaNumero(Cor cor, int numero) {
        super(cor); // Chama o construtor da classe mãe[cite: 7]
        this.numero = numero;
    }

    /**
     * Método acessor público para retornar o número da carta.
     * O uso de métodos acessores (get/set) evita a exposição de campos públicos e mantém a boa prática do controle de visibilidade mínima necessária[cite: 6].
     */
    public int getNumero() {
        return this.numero;
    }

    /**
     * Implementação obrigatória do método abstrato herdado da superclasse Carta[cite: 8].
     * Como a classe Carta definiu este método como abstrato, CartaNumero NECESSARIAMENTE tem que prover uma implementação para ele[cite: 8].
     * A redefinição deste método permite a mágica da ligação dinâmica (polimorfismo), onde a chamada será ligada dinamicamente à sua respectiva execução durante o jogo[cite: 7].
     *
     * Futuramente: A carta numérica padrão não possui um efeito especial no motor do jogo (como pular ou comprar cartas). O comportamento implementado aqui pode ser vazio ou apenas repassar o fluxo normal para o MotorJogo.
     */
    @Override
    public void aplicarEfeito(MotorJogo jogo) {

    }
}