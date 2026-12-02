package classes;

/**
 * Lista 02 (Classes) - Questão 3.
 * Um vôo com no máximo 100 cadeiras, numeradas de 1 a 100.
 */
public class Voo {

    private static final int CAPACIDADE = 100;

    private int numeroVoo;
    private Data data;
    private boolean[] cadeiras;   // posição i guarda a cadeira de número i + 1
    private int ocupadas;

    public Voo(int numeroVoo, Data data) {
        this.numeroVoo = numeroVoo;
        this.data = data.clone();
        this.cadeiras = new boolean[CAPACIDADE];
        this.ocupadas = 0;
    }

    private boolean cadeiraValida(int cadeira) {
        return cadeira >= 1 && cadeira <= CAPACIDADE;
    }

    /** Número da próxima cadeira livre, ou -1 se o vôo estiver lotado. */
    public int proximoLivre() {
        for (int i = 0; i < CAPACIDADE; i++) {
            if (!cadeiras[i]) {
                return i + 1;
            }
        }
        return -1;
    }

    /** true se a cadeira existe e está ocupada. */
    public boolean verifica(int cadeira) {
        return cadeiraValida(cadeira) && cadeiras[cadeira - 1];
    }

    /** Ocupa a cadeira. Retorna true se deu certo, false se já estava ocupada (ou não existe). */
    public boolean ocupa(int cadeira) {
        if (!cadeiraValida(cadeira) || cadeiras[cadeira - 1]) {
            return false;
        }
        cadeiras[cadeira - 1] = true;
        ocupadas++;
        return true;
    }

    public int vagas() {
        return CAPACIDADE - ocupadas;
    }

    public int getVoo() {
        return numeroVoo;
    }

    /** Devolve uma cópia da data, assim ninguém altera a data interna do vôo. */
    public Data getData() {
        return data.clone();
    }

    @Override
    public Voo clone() {
        Voo copia = new Voo(numeroVoo, data);
        for (int i = 0; i < CAPACIDADE; i++) {
            if (cadeiras[i]) {
                copia.ocupa(i + 1);
            }
        }
        return copia;
    }
}
