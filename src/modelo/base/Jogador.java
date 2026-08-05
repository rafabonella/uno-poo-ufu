package modelo.base;

import modelo.cartas.Carta;
import java.util.List;
import java.util.ArrayList;

// * Classe que representa a entidade Jogador.
public class Jogador {
    private String nome;
    private List<Carta> mao;
    private boolean disseUno;

    public Jogador(String nome) {
        this.nome = nome;
        this.mao = new ArrayList<>();
        this.disseUno = false;
    }

     // * Método para adicionar uma carta comprada ou recebida à mão do jogador.
    public void adicionarCarta(Carta c) {
        mao.add(c);

        if (mao.size() != 1) {
            this.disseUno = false;
        }
    }

     // * Método para remover uma carta específica da mão do jogador após um descarte válido.
    public void removerCarta(Carta c) {
        mao.remove(c);
    }

     // * Método acessor para retornar as cartas atuais da mão do jogador.
    public List<Carta> getMao() {
        return mao;
    }

     // * Método para consultar o número de cartas restantes.
    public int getQuantidadeCartas() {
        return mao.size();
    }

     // * Método acionado quando o jogador clica no botão para declarar UNO.
    public void gritarUno() {
        this.disseUno = true;
    }

    // * Método para adicionar uma carta comprada ou recebida à mão do jogador.
    public String getNome() {
        return this.nome;
    }

     // * Método para aplicar penalidades (ex: não disse UNO ou sofreu um +2/+4).
    public void penalizar(List<Carta> cartasCompradas) {
        for (Carta c : cartasCompradas) {
            mao.add(c);

            if (mao.size() != 1) {
                this.disseUno = false;
            }
        }
    }

    public boolean getDisseUno() {
        return this.disseUno;
    }

    public void setDisseUno(boolean status) {
        this.disseUno = status;
    }
}