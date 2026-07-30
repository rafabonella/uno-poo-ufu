package modelo.cartas;

import modelo.base.Cor;
import modelo.base.MotorJogo;
// * Classe abstrata que define o molde para todas as cartas do jogo.
public abstract class Carta {
    protected Cor cor;      //protected: pode ser acessado dentro de um mesmo package e pelas subclasses

    public Carta(Cor cor) {
        this.cor = cor;
    }

     // * Método para deixar público a cor da carta.
    public Cor getCor() {
        return this.cor;
    }

     // * Método para alterar a cor da carta
    public void setCor(Cor cor) { this.cor = cor; }

     // * Método abstrato
    public abstract void aplicarEfeito(MotorJogo jogo);

    // * Método abstrato para a interface gráfica ler o texto da carta
    public abstract String getSimbolo();
}