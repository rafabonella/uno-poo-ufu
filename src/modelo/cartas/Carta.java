package modelo.cartas;

import modelo.base.Cor;
import modelo.base.MotorJogo;

/**
 * Classe abstrata que define o molde (superclasse) para todas as cartas do jogo.
 * Como é uma classe abstrata, não podem ser criados objetos diretos com ela (é proibido o uso de 'new Carta()')[cite: 8].
 * As classes de outros pacotes (como Cor e MotorJogo) precisaram ser importadas para serem utilizadas aqui[cite: 6].
 */
public abstract class Carta {

    // O modificador protected permite que esta variável seja acessada por esta classe
    // e pelas suas subclasses (CartaNumero e CartaAcao) que estão no mesmo pacote[cite: 6].
    protected Cor cor;

    /**
     * Construtor padrão.
     * Futuramente: Pode receber a cor inicial da carta no momento da instanciação nas subclasses.
     */
    public Carta(Cor cor) {
        this.cor = cor;
    }

    /**
     * Método acessor público para obter a cor da carta.
     * O uso de métodos acessores (get/set) evita campos públicos e é uma boa prática de visibilidade[cite: 6].
     */
    public Cor getCor() {
        return null;
    }

    /**
     * Método modificador para alterar a cor da carta (útil para cartas Curinga, onde o jogador escolhe a nova cor).
     */
    public void setCor(Cor cor) {

    }

    /**
     * Método abstrato (sem corpo, somente a assinatura)[cite: 8].
     * Ele define uma interface que toda subclasse (CartaNumero ou CartaAcao) deve obrigatoriamente obedecer e implementar[cite: 8].
     * Isso garante que qualquer objeto acessível a partir do tipo Carta, NECESSARIAMENTE tem uma implementação para este método[cite: 8].
     *
     * Futuramente: O polimorfismo garantirá que, ao chamar este método durante o jogo, a execução seja ligada DINAMICAMENTE à regra específica da carta jogada[cite: 7].
     */
    public abstract void aplicarEfeito(MotorJogo jogo);
}