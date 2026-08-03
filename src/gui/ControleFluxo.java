package gui;

import excecoes.JogadaInvalidaException;
import modelo.base.MotorJogo;
import modelo.cartas.Carta;

import java.sql.SQLOutput;

// Classe responsável por gerenciar os eventos (listeners) da interface gráfica
public class ControleFluxo {
    private MotorJogo jogo;
    private InterfaceGraficaSwing gui;

    public ControleFluxo(MotorJogo jogo, InterfaceGraficaSwing gui) {
        this.jogo = jogo;
        this.gui = gui;
    }

    // Metodo para quando o usuário clicar em uma carta da sua mão
    public void tratarCliqueCarta(Carta c) {
        try{
            // Tenta jogar a carta
            jogo.jogarCarta(null, c); // ATUALIZAR NULL PARA O JOGADOR DEPOIS

            // Jogada bem sucedida, atualiza a mesa
            gui.atualizarMesa();

        } catch (JogadaInvalidaException e){

            // Captura a exceção específica e exibe na interface
            gui.mostrarErro(e.getMessage());
        }
    }

    // Metodo para quando o usuário clicar no botão ou na pilha de comprar cartas
    public void tratarCliqueCompra() {
        // Joga a ação para o motorJogo
        jogo.comprarCarta(null); // ATUALIZAR JOGADOR DEPOIS

        // Atualiza a tela com a nova mão do jogador
        gui.atualizarMesa();
    }

    /**
     * Método callback para quando o usuário clicar no botão "Gritar UNO".
     * Futuramente: Deverá sinalizar no MotorJogo que o jogador atual declarou UNO,
     * protegendo-o de penalidades caso termine a rodada com apenas uma carta.
     */
    public void tratarCliqueUno() {
        // Futuramente: Identifica o jogador atual e aciona a proteção
        // jogadorAtual.gritarUno();
        System.out.println("Gritou UNO!");
    }
}