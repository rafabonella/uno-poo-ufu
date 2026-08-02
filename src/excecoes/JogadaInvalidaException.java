package excecoes;
/*
    Trata validações, como tentar jogar uma carta de cor diferente
 */

public class JogadaInvalidaException extends Exception {
    public JogadaInvalidaException(String mensagem) {
        super(mensagem);
    }
}
