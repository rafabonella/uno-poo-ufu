package gui;

import modelo.baralhos.BaralhoConvencional;
import modelo.base.Cor;
import modelo.cartas.Carta;

import javax.swing.*;
import java.awt.*;
import java.awt.FlowLayout;
import java.util.List;

//Classe responsável pela interface visual do jogo UNO, estendendo JFrame para criar a janela principal

public class InterfaceGraficaSwing extends JFrame {

    // Componentes
    private JPanel painelMesa;
    private JPanel painelMao;
    private JButton btnComprar;
    private JButton btnUno;
    private ControleFluxo controle;
    private JLabel lblStatus;

     // Construtor da interface.
    public InterfaceGraficaSwing(ControleFluxo controle) {
        this.controle = controle;
        setTitle("Jogo UNO");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
    }

     // Metodo para desenhar e organizar a tela inicial.
    public void desenharTela() {
        painelMesa = new JPanel();
        painelMao = new JPanel();

        painelMesa.setBackground(new Color(34, 139, 34));
        painelMao.setBackground(new Color(34, 139, 34));

        painelMesa.setLayout(new FlowLayout(FlowLayout.CENTER, 20, 20));
        painelMao.setLayout(new FlowLayout(FlowLayout.CENTER, 10, 10));

        setLayout(new BorderLayout());
        add(painelMesa, BorderLayout.CENTER);
        add(painelMao, BorderLayout.SOUTH);

        lblStatus = new JLabel("Iniciando partida...", SwingConstants.CENTER);
        lblStatus.setFont(new Font("Arial", Font.BOLD, 18));
        lblStatus.setForeground(Color.BLACK);
        lblStatus.setOpaque(true);
        lblStatus.setBackground(new Color(34, 139, 34)); // Fundo verde
        lblStatus.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0)); // Espaçamento
        add(lblStatus, BorderLayout.NORTH); // Adiciona no topo da tela

        btnComprar = new JButton("Comprar carta");
        btnUno = new JButton("UNO!");

        configurarEventos();
    }

    // Metodo para configurar o mecanismo de listeners dos botões
    private void configurarEventos() {

        // Registra o evento para o botão de comprar carta
        btnComprar.addActionListener(e -> controle.tratarCliqueCompra());

        // Registra o evento para o botão de declarar UNO
        btnUno.addActionListener(e -> controle.tratarCliqueUno());
    }

     // Metodo para atualizar a visualização das cartas após uma jogada.
     public void atualizarMesa(List<Carta> mao, Carta topo) {
         painelMesa.removeAll();
         painelMao.removeAll();         // limpa o que estava na rodada anterior

         // Área da Mesa (centro)
         if (topo != null) {            // se tem uma carta topo na mesa, ou seja se o jogo ja comecou
             JButton btnTopo = new JButton(topo.getSimbolo());
             Color corVisualTopo = controle.getBaralhoAtual().traduzirCorVisual(topo.getCor());
             btnTopo.setBackground(corVisualTopo);
             btnTopo.setOpaque(true);
             btnTopo.setBorderPainted(false);              // para mostrar as cores no macbook
             btnTopo.setPreferredSize(new Dimension(100, 150));

             Color corFonteTopo = controle.getBaralhoAtual().traduzirCorFonte(topo.getCor());
             btnTopo.setForeground(corFonteTopo);

             btnTopo.setFont(new Font("Arial", Font.BOLD, 14));
             painelMesa.add(btnTopo);       // mostra a carta do topo na mesa
         }

         btnComprar.setPreferredSize(new Dimension(120, 50));
         painelMesa.add(btnComprar);        // coloca o botao de comprar na mesa

         // Área da Mão (sul)
         if (mao != null) {
             for (Carta c : mao) {
                 JButton btnCarta = new JButton(c.getSimbolo());
                 Color corVisualCarta = controle.getBaralhoAtual().traduzirCorVisual(c.getCor());
                 btnCarta.setBackground(corVisualCarta);   // mostrar as cartas do jogador atual
                 btnCarta.setOpaque(true);
                 btnCarta.setBorderPainted(false);  // para mostrar as cores no macbook
                 btnCarta.setPreferredSize(new Dimension(80, 120));

                 Color corFonteCarta = controle.getBaralhoAtual().traduzirCorFonte(c.getCor());
                 btnCarta.setForeground(corFonteCarta);

                 btnCarta.setFont(new Font("Arial", Font.BOLD, 14));

                 btnCarta.addActionListener(e -> controle.tratarCliqueCarta(c));    // joga a respectiva carta
                 painelMao.add(btnCarta);
             }
         }

         btnUno.setPreferredSize(new Dimension(80, 50));
         painelMao.add(btnUno);                 // coloca o botao de uno na mao do jogador

         revalidate();                          // redesenha a janela
         repaint();
     }

     // Metodo para exibir o nome do vencedor.
    public void exibirVencedor(String nome) {
        JOptionPane.showMessageDialog(this, "O VENCEDOR É: " + nome);
    }

     // Metodo para exibir mensagens de erro para o usuário (ex: jogada inválida).
    public void mostrarErro(String msg) {
        JOptionPane.showMessageDialog(this, "ERRO: " + msg);
    }

    // Metodo para exibir a janela de escolha de cores do Coringa adaptada ao baralho
    public Cor escolherCorCoringa() {
        boolean isConvencional = controle.getBaralhoAtual() instanceof BaralhoConvencional;

        String[] opcoes;
        if (isConvencional) {
            // Mapeamento: 0=Copas, 1=Espadas, 2=Paus, 3=Ouros
            opcoes = new String[]{"♥ Copas", "♠ Espadas", "♣ Paus", "♦ Ouros"};
        } else {
            opcoes = new String[]{"Vermelho", "Azul", "Verde", "Amarelo"};
        }

        int escolha = JOptionPane.showOptionDialog(this,
                "Escolha o novo naipe/cor:",
                "Coringa",
                JOptionPane.DEFAULT_OPTION,
                JOptionPane.QUESTION_MESSAGE,
                null,
                opcoes,
                opcoes[0]); // default: vermelho/copas

        switch (escolha) {
            case 0: return Cor.VERMELHO; // Copas
            case 1: return Cor.AZUL;     // Espadas
            case 2: return Cor.VERDE;    // Paus
            case 3: return Cor.AMARELO;  // Ouros
            default: return Cor.VERMELHO;
        }
    }

    public void atualizarStatus(String mensagem) {
        lblStatus.setText(mensagem);
    }
}