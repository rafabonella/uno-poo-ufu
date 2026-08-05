package modelo.baralhos;

import modelo.cartas.Carta;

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
}