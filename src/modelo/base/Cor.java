package modelo.base;

/**
 * Enumeração que define as cores válidas para as cartas do jogo UNO[cite: 1, 3].
 * O uso de enum restringe os valores possíveis, aumentando a segurança do código
 * e evitando erros de digitação ao validar as jogadas[cite: 3].
 */
public enum Cor {
    VERMELHO,
    AMARELO,
    VERDE,
    AZUL,
    ESPECIAL // Representa a ausência de cor inicial nas cartas Curinga e +4[cite: 1]
}