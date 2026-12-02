package heranca;

import classes.Data;
import classes.Voo;

/**
 * Lista 03 (Herança) - Questão 1.
 * Vôo com número máximo de cadeiras definido na criação e ala de fumantes.
 * As cadeiras de fumantes são sempre as últimas do avião.
 *
 * O array da superclasse é privado (e fixo em 100), então esta classe mantém o seu próprio
 * controle de ocupação e sobrescreve proximoLivre, verifica, ocupa, vagas e clone.
 */
public class VooComFumantes extends Voo {

    private int totalCadeiras;
    private int totalFumantes;
    private boolean[] ocupadas;   // posição i guarda a cadeira de número i + 1
    private int quantidadeOcupadas;

    public VooComFumantes(int numeroVoo, Data data, int maxVagas, int cadeirasFumantes) {
        super(numeroVoo, data);
        if (maxVagas < 1) {
            throw new IllegalArgumentException("O vôo precisa ter ao menos 1 cadeira");
        }
        if (cadeirasFumantes < 0 || cadeirasFumantes > maxVagas) {
            throw new IllegalArgumentException("Cadeiras de fumantes deve estar entre 0 e " + maxVagas);
        }
        this.totalCadeiras = maxVagas;
        this.totalFumantes = cadeirasFumantes;
        this.ocupadas = new boolean[maxVagas];
        this.quantidadeOcupadas = 0;
    }

    public int maxVagas() {
        return totalCadeiras;
    }

    public int cadeirasFumantes() {
        return totalFumantes;
    }

    private boolean cadeiraValida(int cadeira) {
        return cadeira >= 1 && cadeira <= totalCadeiras;
    }

    /** 'F' se a cadeira é de fumantes (as últimas), 'N' se é de não fumantes. */
    public char tipo(int cadeira) {
        if (!cadeiraValida(cadeira)) {
            throw new IllegalArgumentException("Cadeira inexistente: " + cadeira);
        }
        return cadeira > totalCadeiras - totalFumantes ? 'F' : 'N';
    }

    @Override
    public int proximoLivre() {
        for (int i = 0; i < totalCadeiras; i++) {
            if (!ocupadas[i]) {
                return i + 1;
            }
        }
        return -1;
    }

    @Override
    public boolean verifica(int cadeira) {
        return cadeiraValida(cadeira) && ocupadas[cadeira - 1];
    }

    @Override
    public boolean ocupa(int cadeira) {
        if (!cadeiraValida(cadeira) || ocupadas[cadeira - 1]) {
            return false;
        }
        ocupadas[cadeira - 1] = true;
        quantidadeOcupadas++;
        return true;
    }

    @Override
    public int vagas() {
        return totalCadeiras - quantidadeOcupadas;
    }

    @Override
    public VooComFumantes clone() {
        VooComFumantes copia = new VooComFumantes(getVoo(), getData(), totalCadeiras, totalFumantes);
        for (int i = 0; i < totalCadeiras; i++) {
            if (ocupadas[i]) {
                copia.ocupa(i + 1);
            }
        }
        return copia;
    }
}
