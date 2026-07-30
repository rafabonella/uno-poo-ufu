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
        return this.acao;
    }

    // Implementação obrigatória do método abstrato herdado da superclasse Carta.
    @Override
    public void aplicarEfeito(MotorJogo jogo) {
        switch (getAcao()) {
            case PULAR:
                jogo.pularProximo();
                break;
            case INVERTER:
                jogo.reverterSentido();
                break;
            case COMPRA_2:
                Jogador alvo2 = jogo.getProximoJogador();       // descobre quem é o alvo
                List<Carta> comprarCartas2 = jogo.entregarCartas(2);        // extrai exatas 2 cartas do baralho
                alvo2.penalizar(comprarCartas2);                // aplica as cartas na mao do alvo
                jogo.pularProximo();
                break;
            case CORINGA:
                // a mudanca de cor sera feita na interface grafica
                jogo.avancarTurno();
                break;
            case CORINGA_MAIS_4:
                Jogador alvo4 = jogo.getProximoJogador();         // descobre quem é o alvo
                List<Carta> comprarCartas4 = jogo.entregarCartas(4);     // extrai exatas 4 cartas do baralho
                alvo4.penalizar(comprarCartas4);                  // aplica as cartas na mao do alvo
                jogo.pularProximo();
                break;
            case NENHUMA:
                break;
        }
    }

    // Implementação obrigatória do método abstrato herdado da superclasse Carta.
    @Override
    public String getSimbolo() {
        switch (this.acao) {
            case PULAR:
                return "Ø Pular";
            case INVERTER:
                return "⇄ Inverter";
            case COMPRA_2:
                return "+2";
            case CORINGA:
                return "Coringa";
            case CORINGA_MAIS_4:
                return "+4";
            default:
                return "";
        }
    }
}