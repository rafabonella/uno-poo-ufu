package gui;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JButton;

/**
 * Classe responsável pela interface visual do jogo UNO, estendendo JFrame para criar a janela principal
 */
public class InterfaceGraficaSwing extends JFrame {

    // Componentes básicos (Widgets) da interface gráfica[cite: 9]
    private JPanel painelMesa;
    private JPanel painelMao;
    private JButton btnComprar;
    private JButton btnUno;
    private ControleFluxo controle;

    /**
     * Construtor da interface.
     * Futuramente: Deve instanciar os componentes, configurar o tamanho da janela e definir a operação padrão de fechamento (EXIT_ON_CLOSE)[cite: 9].
     */
    public InterfaceGraficaSwing(ControleFluxo controle) {
        this.controle = controle;
    }

    /**
     * Método para desenhar e organizar a tela inicial.
     * Futuramente: Deve adicionar os componentes nos contêineres (JPanel) utilizando diagramadores de layout, como BorderLayout (norte, sul, centro) ou FlowLayout (lado a lado), para organizar a mesa e as cartas[cite: 9].
     */
    public void desenharTela() {

    }

    /**
     * Método para configurar o mecanismo de callbacks (listeners) dos botões[cite: 9].
     * Futuramente: Deve utilizar expressões Lambda (ex: e -> controle.tratarCliqueCompra()) para registrar os eventos de forma concisa e enviar a ação ao ControleFluxo[cite: 9].
     */
    private void configurarEventos() {

    }

    /**
     * Método para atualizar a visualização das cartas após uma jogada.
     * Futuramente: Deve redesenhar o painel da mesa e o painel da mão do jogador com base no estado atualizado do MotorJogo.
     */
    public void atualizarMesa() {

    }

    /**
     * Método para exibir um aviso com o nome do vencedor.
     * Futuramente: Pode utilizar um contêiner de diálogo (como JOptionPane) para mostrar a mensagem de fim de jogo[cite: 9].
     */
    public void exibirVencedor(String nome) {

    }

    /**
     * Método para exibir mensagens de erro para o usuário (ex: jogada inválida).
     * Futuramente: Será acionado quando o MotorJogo lançar uma exceção de regra, mostrando o aviso na tela.
     */
    public void mostrarErro(String msg) {

    }
}