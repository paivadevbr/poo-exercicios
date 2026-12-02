package classes;

/**
 * Lista 02 (Classes) - Questão 1.
 * Aluno matriculado em uma disciplina: matrícula, nome, 2 provas e 1 trabalho.
 */
public class Aluno {

    private static final double PESO_PROVA = 2.5;
    private static final double PESO_TRABALHO = 2.0;
    private static final double MEDIA_APROVACAO = 7.0;   // média mínima para passar direto
    private static final double MEDIA_FINAL_MINIMA = 5.0; // média entre (média, final) para passar

    private String matricula;
    private String nome;
    private double prova1;
    private double prova2;
    private double trabalho;

    public Aluno(String matricula, String nome, double prova1, double prova2, double trabalho) {
        this.matricula = matricula;
        this.nome = nome;
        this.prova1 = prova1;
        this.prova2 = prova2;
        this.trabalho = trabalho;
    }

    public String getMatricula() {
        return matricula;
    }

    public String getNome() {
        return nome;
    }

    /** Média ponderada: cada prova pesa 2,5 e o trabalho pesa 2. */
    public double media() {
        double somaPesos = 2 * PESO_PROVA + PESO_TRABALHO;
        return (prova1 * PESO_PROVA + prova2 * PESO_PROVA + trabalho * PESO_TRABALHO) / somaPesos;
    }

    /**
     * Nota necessária na prova final. Retorna 0 se o aluno não for para a final.
     * Regra assumida: (média + final) / 2 >= 5, portanto final = 10 - média.
     */
    public double finalNecessaria() {
        double media = media();
        if (media >= MEDIA_APROVACAO) {
            return 0;
        }
        return 2 * MEDIA_FINAL_MINIMA - media;
    }
}
