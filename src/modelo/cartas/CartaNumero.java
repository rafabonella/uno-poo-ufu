package modelo.cartas;

import modelo.base.Cor;
import modelo.base.MotorJogo;
 // * Classe que representa uma carta numérica convencional do jogo UNO.
public class CartaNumero extends Carta {
    private int numero;     // private: só pode ser acessado pela própria classe

    public CartaNumero(Cor cor, int numero) {
        super(cor);         // super: chama o construtor cor da classe Carta
        this.numero = numero;
    }

     // * Método para deixar público o número da carta.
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
        jogo.avancarTurno();
    }
}