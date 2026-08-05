package gui;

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
             btnTopo.setBackground(traduzirCor(topo.getCor()));
             btnTopo.setOpaque(true);
             btnTopo.setBorderPainted(false);              // para mostrar as cores no macbook
             btnTopo.setPreferredSize(new Dimension(100, 150));
             btnTopo.setEnabled(false);     // Carta da mesa não é clicável
             painelMesa.add(btnTopo);       // mostra a carta do topo na mesa
         }

         btnComprar.setPreferredSize(new Dimension(120, 50));
         painelMesa.add(btnComprar);        // coloca o botao de comprar na mesa

         // Área da Mão (sul)
         if (mao != null) {
             for (Carta c : mao) {
                 JButton btnCarta = new JButton(c.getSimbolo());
                 btnCarta.setBackground(traduzirCor(c.getCor()));   // mostrar as cartas do jogador atual
                 btnCarta.setOpaque(true);
                 btnCarta.setBorderPainted(false);  // para mostrar as cores no macbook
                 btnCarta.setPreferredSize(new Dimension(80, 120));

                 btnCarta.addActionListener(e -> controle.tratarCliqueCarta(c));    // joga a respectiva carta
                 painelMao.add(btnCarta);
             }
         }

         btnUno.setPreferredSize(new Dimension(80, 50));
         painelMao.add(btnUno);                 // coloca o botao de uno na mao do jogador

         revalidate();                          // redesenha a janela
         repaint();
     }

     // Método para exibir o nome do vencedor.
    public void exibirVencedor(String nome) {
        JOptionPane.showMessageDialog(this, "O VENCEDOR É: " + nome);
    }

     // * Método para exibir mensagens de erro para o usuário (ex: jogada inválida).
    public void mostrarErro(String msg) {
        JOptionPane.showMessageDialog(this, "ERRO: " + msg);
    }

    // Método auxiliar para traduzir a cor do jogo para a cor da tela (Swing)
    private Color traduzirCor(Cor corJogo) {
        if (corJogo == null) return Color.WHITE;
        switch (corJogo) {
            case VERMELHO: return new Color(255, 51, 51); // vermelho mais suave
            case AZUL: return new Color(51, 153, 255);    // azul mais claro
            case VERDE: return new Color(0, 204, 0);      // verde vibrante
            case AMARELO: return new Color(255, 204, 0);  // amarelo forte
            case ESPECIAL: return Color.BLACK;            // coringas ficam pretos
            default: return Color.WHITE;
        }
    }

    // Método para exibir a janela de escolha de cores do Coringa
    public Cor escolherCorCoringa() {
        String[] opcoes = {"Vermelho", "Azul", "Verde", "Amarelo"};
        int escolha = JOptionPane.showOptionDialog(this,        // impede que o jogador clique na mesa enquanto escolhe a cor
                "Escolha a nova cor:",          // mensagem
                "Coringa",                      // titulo
                JOptionPane.DEFAULT_OPTION,     // inclui os botoes cores
                JOptionPane.QUESTION_MESSAGE,   // icone que aparece do lado do texto
                null,                           // icone que aparece no lugar do icone do sistema
                opcoes,                         // array de string cores vira um botao clicavel
                opcoes[0]);                     // default sendo 0, que no caso eh vermelho
        switch (escolha) {
            case 0: return Cor.VERMELHO;
            case 1: return Cor.AZUL;
            case 2: return Cor.VERDE;
            case 3: return Cor.AMARELO;
            default: return Cor.VERMELHO; // cor padrao caso o jogador feche a janela
        }
    }
}