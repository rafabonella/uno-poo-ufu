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

    // Metodo auxiliar para traduzir a cor do UNO para o naipe convencional
    private String obterSimboloNaipe(Cor cor) {
        switch (cor) {
            case VERMELHO: return " ♥"; // Copas
            case AMARELO: return " ♦";  // Ouros
            case VERDE: return " ♣";    // Paus
            case AZUL: return " ♠";     // Espadas
            default: return "";
        }
    }

    @Override
    protected void inicializarBaralho() {
        Cor[] naipes = {Cor.VERMELHO, Cor.AMARELO, Cor.VERDE, Cor.AZUL}; // Copas, Ouros, Paus e Espada

        // Adicionando as cartas de cada naipe ao baralho
        for (Cor naipe : naipes) {
            // de 1 a 10 (Ás a 10)
            for (int i = 1; i <= 10; i++) {
                final int valor = i;

                this.cartas.add(new CartaNumero(naipe, i) {
                    @Override
                    public String getSimbolo() {
                        String numStr = (valor == 1) ? "A" : String.valueOf(valor);
                        return numStr + obterSimboloNaipe(this.cor);
                    }
                });
            }

            // Cartas de Ação mapeadas para Figuras
            this.cartas.add(new CartaAcao(naipe, TipoAcao.PULAR) {
                @Override public String getSimbolo() { return "J" + obterSimboloNaipe(this.cor); }
            });
            this.cartas.add(new CartaAcao(naipe, TipoAcao.INVERTER) {
                @Override public String getSimbolo() { return "Q" + obterSimboloNaipe(this.cor); }
            });
            this.cartas.add(new CartaAcao(naipe, TipoAcao.COMPRA_2) {
                @Override public String getSimbolo() { return "K" + obterSimboloNaipe(this.cor); }
            });
        }

        // Coringas (Jokers)
        this.cartas.add(new CartaAcao(Cor.ESPECIAL, TipoAcao.CORINGA) {
            @Override
            public String getSimbolo() {
                if (this.cor == Cor.ESPECIAL) return "🃏";
                return "🃏" + obterSimboloNaipe(this.cor);
            }
        });
        this.cartas.add(new CartaAcao(Cor.ESPECIAL, TipoAcao.CORINGA_MAIS_4) {
            @Override
            public String getSimbolo() {
                if (this.cor == Cor.ESPECIAL) return "🃏 +4";
                return "🃏 +4" + obterSimboloNaipe(this.cor);
            }
        });
    }

    @Override
    public Color traduzirCorVisual(Cor corJogo) {
        return Color.WHITE; // Fundo sempre branco no baralho convencional
    }

    @Override
    public Color traduzirCorFonte(Cor corJogo) {
        if (corJogo == null) return Color.BLACK;

        switch (corJogo) {
            case VERMELHO: // Copas
            case AMARELO:  // Ouros
                return new Color(220, 20, 60); // Vermelho
            case VERDE:    // Paus
            case AZUL:     // Espada
            case ESPECIAL: // Jokers
                return Color.BLACK;            // Preto
            default:
                return Color.BLACK;
        }
    }
}