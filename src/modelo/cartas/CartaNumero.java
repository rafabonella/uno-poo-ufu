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

     // Metodo para deixar público o número da carta.
    public int getNumero() {
        return this.numero;
    }

     // Implementação obrigatória do método abstrato herdado da superclasse Carta.
    @Override
    public void aplicarEfeito(MotorJogo jogo) {
        jogo.avancarTurno();
    }

     @Override
     public String getSimbolo() {
         // Converte o número inteiro para String e devolve para a tela
         return String.valueOf(this.numero);
     }
}