package gui;

import excecoes.JogadaInvalidaException;
import modelo.base.Cor;
import modelo.base.Jogador;
import modelo.base.MotorJogo;
import modelo.cartas.Carta;

import javax.swing.*;

// Classe responsável por gerenciar os eventos (listeners) da interface gráfica
public class ControleFluxo {
    private MotorJogo jogo;
    private InterfaceGraficaSwing gui;

    public ControleFluxo(MotorJogo jogo) {
        this.jogo = jogo;
    }

    // Metodo para injetar a interface gráfica depois que ela for criada
    public void setGui(InterfaceGraficaSwing gui) {
        this.gui = gui;
    }

    // Metodo para quando o usuário clicar em uma carta da sua mão
    public void tratarCliqueCarta(Carta c) {
        try {
            Jogador jogadorAtual = jogo.getJogadorAtual();
            Cor corOriginal = c.getCor();

            // Escolhe a cor do coringa antes de enviar a jogada para o Motor
            if (corOriginal == Cor.ESPECIAL) {
                Cor novaCor = gui.escolherCorCoringa();
                c.setCor(novaCor); // Muda a cor da carta que agora está no topo da mesa
            }

            jogo.jogarCarta(jogadorAtual, c);

            // Se o jogador ficou com 1 carta e não clicou no botão UNO antes, é punido
            if (jogadorAtual.getQuantidadeCartas() == 1) {
                if (!jogadorAtual.getDisseUno()) {
                    JOptionPane.showMessageDialog(null, "Você não gritou UNO! Punição: +2 cartas.");
                    jogadorAtual.penalizar(jogo.entregarCartas(2));
                }
            }
            jogadorAtual.setDisseUno(false);

            if (jogadorAtual.getQuantidadeCartas() == 0) {      // testa se o jogador acabou as cartas antes de jogar
                gui.exibirVencedor(jogadorAtual.getNome());     // se sim, aparece vitoria e encerra o jogo
                System.exit(0); // Encerra o sistema após a vitória
                return;
            }

            // Atualiza a mesa. Como o motor já avançou o turno lá no aplicarEfeito(),
            // o getJogadorAtual() agora já é o PRÓXIMO jogador!
            gui.atualizarStatus("Vez de " + jogo.getJogadorAtual().getNome());
            gui.atualizarMesa(jogo.getJogadorAtual().getMao(), jogo.getCartaTopo());

        } catch (JogadaInvalidaException e) {
            // Se a jogada for inválida por algum motivo externo, desfaz a escolha de cor na mão do jogador
            if (c.getCor() != Cor.ESPECIAL && c instanceof modelo.cartas.CartaAcao cAcao) {
                if (cAcao.getAcao() == modelo.base.TipoAcao.CORINGA || cAcao.getAcao() == modelo.base.TipoAcao.CORINGA_MAIS_4) {
                    c.setCor(Cor.ESPECIAL);
                }
            }
            gui.mostrarErro(e.getMessage());
        }
    }

    // Metodo para quando o usuário clicar no botão ou na pilha de comprar cartas
    public void tratarCliqueCompra() {
        Jogador jogadorAtual = jogo.getJogadorAtual();
        jogadorAtual.setDisseUno(false);

        Carta cartaComprada = jogo.comprarCarta(jogadorAtual);

        // Verifica se não vieram cartas (baralho e descarte vazios)
        if (cartaComprada == null) {
            JOptionPane.showMessageDialog(null, "Baralho Vazio! Vez de " + jogo.getJogadorAtual().getNome() + " foi pulada.");
        // Se a carta comprada for válida, o jogador pode jogá-la imediatamente
        } else if(jogo.validarJogada(cartaComprada)) {
            int resposta = JOptionPane.showConfirmDialog(null,
                    "Você comprou uma carta válida. Deseja jogá-la imediatamente?",
                    "Jogada Válida", JOptionPane.YES_NO_OPTION);

            if (resposta == JOptionPane.YES_OPTION) {
                tratarCliqueCarta(cartaComprada); // joga a carta
                return; // O fluxo encerra aqui, pois o turno já avança dentro do tratarCliqueCarta()
            }
        }

        // Caso contrário, avança o turno
        jogo.avancarTurno();
        gui.atualizarStatus("Vez de " + jogo.getJogadorAtual().getNome());
        gui.atualizarMesa(jogo.getJogadorAtual().getMao(), jogo.getCartaTopo());
    }

     // Metodo para quando o usuário clicar no botão "Gritar UNO".
    public void tratarCliqueUno() {
        Jogador jogadorAtual = jogo.getJogadorAtual();
        jogadorAtual.gritarUno();
        gui.atualizarStatus(jogadorAtual.getNome() + " gritou UNO!");
    }
    // Permite que a GUI consulte o baralho atual através do controle
    public modelo.baralhos.Baralho getBaralhoAtual() {
        return jogo.getBaralhoAtual();
    }
}