package modelo.baralhos;

import modelo.base.Cor;
import modelo.base.TipoAcao;
import modelo.cartas.CartaAcao;
import modelo.cartas.CartaNumero;

// Baralho oficial do UNO (108 cartas)
public class BaralhoUnoOficial extends Baralho {

    // Chama o metodo de inicialização para criar as cartas assim que um jogo for instanciado
    public BaralhoUnoOficial() {
        super();
        inicializarBaralho();
    }

    @Override
    protected void inicializarBaralho() {
        Cor[] cores = {Cor.VERMELHO, Cor.AMARELO, Cor.VERDE, Cor.AZUL};

        // Adicionando as cartas ao baralho
        for (Cor cor : cores) {
            // Um 0 por cor
            this.cartas.add(new CartaNumero(cor, 0));

            // Duas cartas de 1 a 9 e tipoAcao por cor
            for(int i = 0; i<2 ; i++){
                for(int j = 1; j<=9 ; j++){
                    this.cartas.add(new CartaNumero(cor, j));
                }

                this.cartas.add(new CartaAcao(cor, TipoAcao.PULAR));
                this.cartas.add(new CartaAcao(cor, TipoAcao.COMPRA_2));
                this.cartas.add(new CartaAcao(cor, TipoAcao.INVERTER));
            }
        }

        // Cartas coringas (4 cada tipo)
        for(int i=0; i<4; i++){
            this.cartas.add(new CartaAcao(Cor.ESPECIAL, TipoAcao.CORINGA));
            this.cartas.add(new CartaAcao(Cor.ESPECIAL, TipoAcao.CORINGA_MAIS_4));
        }

    }
}