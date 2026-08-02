package gui;

import modelo.base.MotorJogo;
import modelo.cartas.Carta;

/**
 * Classe responsável por gerenciar os eventos (listeners) da interface gráfica[cite: 9].
 * Atua centralizando o mecanismo de "callbacks", onde os métodos desta classe
 * serão chamados pelo sistema quando um evento for gerado na interface[cite: 9].
 */
public class ControleFluxo {

    private MotorJogo jogo;
    private InterfaceGraficaSwing gui;

    /**
     * Construtor da classe.
     * Serve para conectar a interface visual (GUI) às regras de negócio (MotorJogo).
     * Futuramente: Deve inicializar as variáveis para que o controle possa enviar
     * comandos para o jogo e solicitar atualizações na tela.
     */
    public ControleFluxo(MotorJogo jogo, InterfaceGraficaSwing gui) {
        this.jogo = jogo;
        this.gui = gui;
    }

    /**
     * Método callback para quando o usuário clicar em uma carta da sua mão
     * Futuramente: Deverá repassar a carta 'c' para o método validarJogada() do MotorJogo.
     * Se a jogada for válida, remove a carta da mão, aplica seu efeito e solicita à GUI
     * que atualize a mesa. Se for inválida, solicita à GUI que mostre uma mensagem de erro.
     */
    public void tratarCliqueCarta(Carta c) {

    }

    /**
     * Método callback para quando o usuário clicar no botão ou na pilha de comprar cartas
     * Futuramente: Deverá acionar o método comprarCarta() do MotorJogo para o jogador da rodada,
     * avançar o turno e solicitar à GUI que redesenhe a tela com a nova mão do jogador.
     */
    public void tratarCliqueCompra() {

    }

    /**
     * Método callback para quando o usuário clicar no botão "Gritar UNO"[cite: 9].
     * Futuramente: Deverá sinalizar no MotorJogo que o jogador atual declarou UNO,
     * protegendo-o de penalidades caso termine a rodada com apenas uma carta.
     */
    public void tratarCliqueUno() {

    }
}