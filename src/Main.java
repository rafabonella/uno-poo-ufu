import gui.ControleFluxo;
import gui.InterfaceGraficaSwing;
import modelo.base.MotorJogo;

import javax.swing.*;
import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        MotorJogo motor = new MotorJogo();
        List<String> nomesJogadores = new ArrayList<>();

        // Controle de participantes: mínimo 2, máximo 10 jogadores.
        int numJogadores = 0;
        while (numJogadores < 2 || numJogadores > 10) {
            try {
                String input = JOptionPane.showInputDialog(null, "Quantos jogadores vão participar? (Mínimo 2, Máximo 10):");
                if (input == null) System.exit(0);

                numJogadores = Integer.parseInt(input);

                if (numJogadores < 2 || numJogadores > 10) {
                    JOptionPane.showMessageDialog(null, "Por favor, insira um número válido entre 2 e 10.");
                }
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Entrada inválida. Digite um número inteiro.");
            }
        }

        for (int i = 1; i <= numJogadores; i++) {
            String nome = JOptionPane.showInputDialog(null, "Digite o nome do Jogador " + i + ":");
            if (nome == null || nome.trim().isEmpty()) {
                nome = "Jogador " + i;
            }
            nomesJogadores.add(nome);
        }

        // 3. Menu para escolher o baralho e iniciar a partida
        String[] opcoesBaralho = {"UNO Oficial", "Baralho Convencional"};
        int escolha = JOptionPane.showOptionDialog(null,
                "Escolha o tipo de baralho para esta partida:",
                "Seleção de Modo",
                JOptionPane.DEFAULT_OPTION,
                JOptionPane.QUESTION_MESSAGE,
                null,
                opcoesBaralho,
                opcoesBaralho[0]); // default oficial

        // 1 = Oficial, 2 = Convencional
        // Se fechar a janela (-1) default é o oficial
        int tipoBaralho = (escolha == 1) ? 2 : 1;

        // Isso distribui as 7 cartas e vira a carta do topo
        motor.iniciarPartida(tipoBaralho, nomesJogadores);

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