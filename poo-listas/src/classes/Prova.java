package classes;

/**
 * Lista 02 (Classes) - Questão 4.
 * Prova de 15 questões (A a E): as 10 primeiras valem 0,5 e as 5 últimas valem 1.
 */
public class Prova {

    private static final int TOTAL_QUESTOES = 15;
    private static final int QUESTOES_VALOR_MENOR = 10;
    private static final double VALOR_MENOR = 0.5;
    private static final double VALOR_MAIOR = 1.0;

    private Gabarito gabarito;
    private char[] respostas;
    private int respondidas;   // controle interno da próxima questão

    public Prova(Gabarito gabarito) {
        this.gabarito = gabarito;
        this.respostas = new char[TOTAL_QUESTOES];
        this.respondidas = 0;
    }

    /** Registra a resposta na próxima questão. Retorna false se a prova já está completa. */
    public boolean respostaAluno(char resposta) {
        if (respondidas == TOTAL_QUESTOES) {
            return false;
        }
        respostas[respondidas] = Character.toUpperCase(resposta);
        respondidas++;
        return true;
    }

    private boolean acertou(int indice) {
        return respostas[indice] == gabarito.respostaQuestao(indice + 1);
    }

    public int acertos() {
        int total = 0;
        for (int i = 0; i < respondidas; i++) {
            if (acertou(i)) {
                total++;
            }
        }
        return total;
    }

    public double nota() {
        double nota = 0;
        for (int i = 0; i < respondidas; i++) {
            if (acertou(i)) {
                nota += (i < QUESTOES_VALOR_MENOR) ? VALOR_MENOR : VALOR_MAIOR;
            }
        }
        return nota;
    }

    /**
     * Nota do aluno que acertou mais questões; no empate, a maior nota;
     * se empatar de novo, a nota do aluno deste objeto.
     */
    public double maior(Prova outra) {
        if (this.acertos() != outra.acertos()) {
            return this.acertos() > outra.acertos() ? this.nota() : outra.nota();
        }
        if (this.nota() != outra.nota()) {
            return Math.max(this.nota(), outra.nota());
        }
        return this.nota();
    }
}
