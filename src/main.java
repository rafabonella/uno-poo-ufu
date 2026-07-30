import gui.ControleFluxo;
import gui.InterfaceGraficaSwing;
import modelo.base.MotorJogo;

import java.util.ArrayList;
import java.util.List;

public class main {

    public static void main(String[] args) {

        // 1. Cria o Motor do Jogo (O Cérebro)
        MotorJogo motor = new MotorJogo();

        // 2. Prepara a lista de jogadores
        List<String> nomesJogadores = new ArrayList<>();
        nomesJogadores.add("Jogador 1");
        nomesJogadores.add("Jogador 2");
        // Você pode adicionar mais jogadores aqui com .add() se quiser!

        // 3. Inicia a partida (1 = Baralho Oficial)
        // Isso distribui as 7 cartas e vira a carta do topo
        motor.iniciarPartida(1, nomesJogadores);

        // 4. Cria o Controle passando apenas o Motor para ele
        ControleFluxo controle = new ControleFluxo(motor);

        // 5. Cria a Interface, passando o Controle para os botões funcionarem
        InterfaceGraficaSwing tela = new InterfaceGraficaSwing(controle);

        // 6. Injeta a tela no controle (a injeção tardia que resolve a dependência)
        controle.setGui(tela);

        // 7. Manda a interface desenhar a estrutura básica (pano verde, etc)
        tela.desenharTela();

        // 8. O PULO DO GATO: Faz a primeira atualização da mesa para puxar as cartas iniciais
        tela.atualizarMesa(motor.getJogadorAtual().getMao(), motor.getCartaTopo());

        // 9. Liga a janela no monitor
        tela.setVisible(true);
    }
}