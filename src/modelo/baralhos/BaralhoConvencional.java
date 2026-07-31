package modelo.baralhos;

import modelo.base.Cor;
import modelo.base.TipoAcao;
import modelo.cartas.CartaAcao;
import modelo.cartas.CartaNumero;

import java.awt.*;

// UNO utilizando um baralho comum de 54 cartas (2 Coringas)
public class BaralhoConvencional extends Baralho {

    // Chama o metodo de inicialização para criar as cartas assim que um jogo for instanciado
    public BaralhoConvencional() {
        super();
        inicializarBaralho();
    }

    @Override
    protected void inicializarBaralho() {
        Cor[] naipes = {Cor.VERMELHO, Cor.AMARELO, Cor.VERDE, Cor.AZUL}; // Copas, Ouros, Paus e Espada

        // Adicionando as cartas de cada naipe ao baralho
        for (Cor naipe : naipes) {
            // de 1 a 10 (Ás a 10)
            for (int i = 1; i <= 10; i++) {
                this.cartas.add(new CartaNumero(naipe, i));
            }

            // de figuras
            this.cartas.add(new CartaAcao(naipe, TipoAcao.PULAR)); // Valete
            this.cartas.add(new CartaAcao(naipe, TipoAcao.INVERTER)); // Dama
            this.cartas.add(new CartaAcao(naipe, TipoAcao.COMPRA_2)); // Rei
        }

        // Jokers
        this.cartas.add(new CartaAcao(Cor.ESPECIAL, TipoAcao.CORINGA)); // Joker preto
        this.cartas.add(new CartaAcao(Cor.ESPECIAL, TipoAcao.CORINGA_MAIS_4)); // Joker Vermelho
    }
    // Na classe BaralhoConvencional.java
    @Override
    public Color traduzirCorVisual(Cor corJogo) {
        if (corJogo == null) return Color.WHITE;
        switch (corJogo) {
            case VERMELHO: // Copas
            case AMARELO:  // Ouros
                return new Color(220, 20, 60); // vemelho
            case VERDE:    // Paus
            case AZUL:     // Espada
                return new Color(30, 30, 30);  // preto
            case ESPECIAL:
                return Color.DARK_GRAY;        // jokers
            default:
                return Color.WHITE;
        }
    }
}