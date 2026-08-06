package modelo.baralhos;

import modelo.base.Cor;
import modelo.cartas.Carta;

import java.awt.*;
import java.util.Collections;
import java.util.List;
import java.util.ArrayList;

public abstract class Baralho {
    protected List<Carta> cartas;

    public Baralho() {
        this.cartas = new ArrayList<>();
    }

    // Para instanciar e adicionar as cartas específicas na lista cartas
    protected abstract void inicializarBaralho();

    public void embaralhar() {
        Collections.shuffle(this.cartas);
    }

    public Carta comprarCartaBaralho() {
        if(!this.cartas.isEmpty()) {
            return this.cartas.remove(0); // Remove e retorna a carta do topo
        }
        return null; // Retorna null caso o baralho acabe
    }

    // Metodo para receber a pilha de descarte de volta quando a pilha de compra acabar
    public void reabastecer(List<Carta> cartasDescartadas) {
        this.cartas.addAll(cartasDescartadas);
        this.embaralhar();
    }

    // Metodo para definir como as cores devem ser traduzidas graficamente
    public Color traduzirCorVisual(Cor corJogo) {
        if (corJogo == null) return Color.WHITE;
        switch (corJogo) {
            case VERMELHO: return new Color(255, 51, 51);
            case AZUL: return new Color(51, 153, 255);
            case VERDE: return new Color(0, 204, 0);
            case AMARELO: return new Color(255, 204, 0);
            case ESPECIAL: return Color.BLACK;
            default: return Color.WHITE;
        }
    }

    public Color traduzirCorFonte(Cor corJogo) {
        return Color.WHITE; // Padrão: texto branco sobre fundo colorido
    }
}