package heranca;

/**
 * Lista 03 (Herança) - Questão 2.
 * Equipamentos cujo valor é corrigido uma vez por ano, no mês em que foram comprados.
 * O atributo "valor" é privado na superclasse, então tudo passa por getValor/setValor.
 */
public class EquipamentoCorrigido extends Equipamento {

    private static final int JANEIRO = 1;
    private static final int DEZEMBRO = 12;

    private int[] mesCompra;   // 0 = mês de compra ainda não informado
    private int mesCorrente;

    /** O mês corrente começa sempre em janeiro. */
    public EquipamentoCorrigido(int numeroEquipamentos) {
        this(numeroEquipamentos, JANEIRO);
    }

    /** Versão que recebe o mês corrente (o texto do enunciado menciona esse parâmetro). */
    public EquipamentoCorrigido(int numeroEquipamentos, int mesCorrente) {
        super(numeroEquipamentos);
        validaMes(mesCorrente);
        this.mesCompra = new int[numeroEquipamentos];
        this.mesCorrente = mesCorrente;
    }

    private static void validaMes(int mes) {
        if (mes < JANEIRO || mes > DEZEMBRO) {
            throw new IllegalArgumentException("Mês inválido: " + mes);
        }
    }

    public int getMesCompra(int numero) {
        return mesCompra[numero];
    }

    public void setMesCompra(int numero, int mes) {
        validaMes(mes);
        mesCompra[numero] = mes;
    }

    /**
     * Corrige (aumenta pelo percentual) os equipamentos comprados no mês corrente
     * e avança o mês corrente (depois de dezembro volta para janeiro).
     */
    public void corrige(int percentual) {
        for (int i = 0; i < getNumeroEquipamentos(); i++) {
            if (mesCompra[i] == mesCorrente) {
                int atual = getValor(i);
                int acrescimo = (int) Math.round(atual * percentual / 100.0);
                setValor(i, atual + acrescimo);
            }
        }
        mesCorrente = (mesCorrente == DEZEMBRO) ? JANEIRO : mesCorrente + 1;
    }

    /** Copia valor e mês de compra de todos os equipamentos de outro, se o tamanho for igual. */
    public void substitui(EquipamentoCorrigido outro) {
        if (outro == null || outro.getNumeroEquipamentos() != getNumeroEquipamentos()) {
            return;
        }
        for (int i = 0; i < getNumeroEquipamentos(); i++) {
            setValor(i, outro.getValor(i));
            mesCompra[i] = outro.getMesCompra(i);
        }
    }
}
