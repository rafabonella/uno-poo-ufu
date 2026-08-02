package modelo.baralhos;

import modelo.cartas.Carta;
import java.util.List;
import java.util.ArrayList;

/**
 * Classe abstrata que define o molde para qualquer tipo de baralho do jogo[cite: 8].
 * Por ser abstrata, não pode ser instanciada diretamente com 'new Baralho()', proibindo a criação de um baralho genérico sem tipo[cite: 8].
 */
public abstract class Baralho {

    // O modificador protected permite que esta variável seja acessada por esta classe
    // e pelas suas subclasses (BaralhoUnoOficial e BaralhoConvencional) que estão no mesmo pacote[cite: 6].
    // O uso de <Carta> aplica o polimorfismo paramétrico (Generics), garantindo em tempo de
    // compilação que esta lista só aceitará objetos do tipo Carta, evitando erros de cast e ClassCastException em runtime[cite: 11].
    protected List<Carta> cartas;

    public Baralho() {
        this.cartas = new ArrayList<>();
    }

    /**
     * Método abstrato, sem corpo, que define uma interface (um contrato) que toda subclasse deve obrigatoriamente obedecer e implementar[cite: 8].
     * Futuramente: Cada subclasse (Oficial ou Convencional) implementará este método
     * com sua própria lógica para instanciar e adicionar as suas cartas específicas na lista 'cartas'.
     */
    protected abstract void inicializarBaralho();

    /**
     * Método concreto que será herdado e reutilizado por todas as subclasses[cite: 7].
     * Futuramente: Deve embaralhar a lista de cartas.
     */
    public void embaralhar() {

    }

    /**
     * Método concreto que será herdado e reutilizado por todas as subclasses[cite: 7].
     * Futuramente: Deve remover a carta do topo da lista 'cartas' e retorná-la.
     */
    public Carta comprarCarta() {
        return null;
    }
}