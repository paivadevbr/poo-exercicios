package classes;

/**
 * Gabarito de uma prova (a classe do enunciado só mostrava o método respostaQuestao).
 * As questões são numeradas a partir de 1.
 */
public class Gabarito {

    private char[] respostas;

    public Gabarito(char[] respostas) {
        this.respostas = respostas.clone();
    }

    public char respostaQuestao(int numeroQuestao) {
        return respostas[numeroQuestao - 1];
    }
}
