package modelo.cartas;

import modelo.base.Cor;
import modelo.base.TipoAcao;
import modelo.base.MotorJogo;

/**
 * Classe que representa uma carta de ação (Pular, Inverter, +2, Curinga, Curinga +4).
 * Utiliza o conceito de herança ao estender a superclasse abstrata Carta[cite: 7].
 */
public class CartaAcao extends Carta {

    // O modificador private garante o encapsulamento, tornando este atributo
    // acessível apenas dentro da própria classe[cite: 6].
    private TipoAcao acao;

    /**
     * Construtor da subclasse CartaAcao.
     * Futuramente: Deve utilizar a palavra-chave 'super' para invocar o construtor
     * da superclasse e inicializar a 'cor' herdada, além de inicializar a 'acao' específica[cite: 7].
     */
    public CartaAcao(Cor cor, TipoAcao acao) {
        super(cor);
        this.acao = acao;
    }

    /**
     * Método acessor para retornar o tipo de ação da carta.
     * O uso de métodos acessores (get) é uma boa prática para evitar campos públicos[cite: 6].
     */
    public TipoAcao getAcao() {
        return null;
    }

    /**
     * Implementação obrigatória do método abstrato herdado da classe Carta[cite: 8].
     * Esta classe redefinirá (Override) o método para fornecer o seu comportamento específico,
     * o que permite a mágica da ligação dinâmica (polimorfismo) em tempo de execução[cite: 7].
     *
     * Futuramente: Deve conter uma estrutura condicional (como um 'switch' no 'getAcao()')
     * para chamar o método correspondente no MotorJogo (ex: jogo.pularProximo(), jogo.reverterSentido()).
     */
    @Override
    public void aplicarEfeito(MotorJogo jogo) {

    }
}