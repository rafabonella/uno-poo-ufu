package gui;

import excecoes.JogadaInvalidaException;
import modelo.base.Cor;
import modelo.base.Jogador;
import modelo.base.MotorJogo;
import modelo.cartas.Carta;

import java.sql.SQLOutput;

// Classe responsável por gerenciar os eventos (listeners) da interface gráfica
public class ControleFluxo {
    private MotorJogo jogo;
    private InterfaceGraficaSwing gui;

    public ControleFluxo(MotorJogo jogo) {
        this.jogo = jogo;
    }

    // Método para injetar a interface gráfica depois que ela for criada
    public void setGui(InterfaceGraficaSwing gui) {
        this.gui = gui;
    }

    // Metodo para quando o usuário clicar em uma carta da sua mão
    // Metodo para quando o usuário clicar em uma carta da sua mão
    public void tratarCliqueCarta(Carta c) {
        try {
            // 1. Descobre quem é o jogador da vez
            Jogador jogadorAtual = jogo.getJogadorAtual();

            // Guarda a cor original antes de jogar (para saber se era coringa)
            Cor corOriginal = c.getCor();

            // 2. Tenta jogar a carta passando o jogador correto
            jogo.jogarCarta(jogadorAtual, c);

            // 3. SE a carta jogada for um coringa, abre a tela para escolher a cor!
            if (corOriginal == Cor.ESPECIAL) {
                Cor novaCor = gui.escolherCorCoringa();
                c.setCor(novaCor); // Muda a cor da carta que agora está no topo da mesa
            }
            if (jogadorAtual.getQuantidadeCartas() == 0) {      // testa se o jogador acabou as cartas antes de jogar
                gui.exibirVencedor(jogadorAtual.getNome());     // se sim, aparece vitoria e encerra o jogo
                return;
            }

            // 4. Atualiza a mesa. Como o motor já avançou o turno lá no aplicarEfeito(),
            // o getJogadorAtual() agora já é o PRÓXIMO jogador!
            gui.atualizarMesa(jogo.getJogadorAtual().getMao(), jogo.getCartaTopo());

        } catch (JogadaInvalidaException e) {
            gui.mostrarErro(e.getMessage());
        }
    }

    // Metodo para quando o usuário clicar no botão ou na pilha de comprar cartas
    public void tratarCliqueCompra() {
        // Descobre quem é o jogador da vez
        Jogador jogadorAtual = jogo.getJogadorAtual();

        // Joga a ação para o motorJogo passando o jogador correto
        jogo.comprarCarta(jogadorAtual);
        // Atualiza a tela com a nova mão do jogador
        gui.atualizarMesa(jogadorAtual.getMao(), jogo.getCartaTopo());
    }

     // Método callback para quando o usuário clicar no botão "Gritar UNO".
    public void tratarCliqueUno() {
        // Futuramente: Identifica o jogador atual e aciona a proteção
        // jogadorAtual.gritarUno();
        System.out.println("Gritou UNO!");
    }
}