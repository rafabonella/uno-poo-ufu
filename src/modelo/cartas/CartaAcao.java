package modelo.cartas;

import modelo.base.Cor;
import modelo.base.Jogador;
import modelo.base.TipoAcao;
import modelo.base.MotorJogo;

import java.util.List;

// * Classe que representa uma carta especial do jogo UNO.
public class CartaAcao extends Carta {
    private TipoAcao acao;         // private: só pode ser acessado pela própria classe

    public CartaAcao(Cor cor, TipoAcao acao) {
        super(cor);         // super: chama o construtor cor da classe Carta
        this.acao = acao;
    }

     // * Método para deixar público a acao da carta.
    public TipoAcao getAcao() {
        return this.acao = acao;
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
        switch (getAcao()) {
            case PULAR:
                jogo.pularProximo();
                break;
            case INVERTER:
                jogo.reverterSentido();
                // no motor, o reverter sentido ja pula pro proximo jogador??
                // se nao, precisa colocar aqui
                break;
            case COMPRA_2:
                Jogador alvo2 = jogo.getProximoJogador();
                List<Carta> comprarCartas2 = jogo.entregarCartas(2);     // NAO ENTENDI NADAAAAA
                alvo2.penalizar(comprarCartas2);
                jogo.pularProximo();
                break;
            case CORINGA:
                // a mudanca de cor sera feita na interface grafica
                jogo.avancarTurno();
                break;
            case CORINGA_MAIS_4:
                Jogador alvo4 = jogo.getProximoJogador();
                List<Carta> comprarCartas4 = jogo.entregarCartas(2);     // NAO ENTENDI NADAAAAA
                alvo4.penalizar(comprarCartas4);
                jogo.pularProximo();
                break;
        }

    }
}