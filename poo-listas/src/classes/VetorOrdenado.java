package classes;

/**
 * Lista 02 (Classes) - Questão 6.
 * Variante de Vetor que mantém as strings sempre em ordem alfabética.
 */
public class VetorOrdenado extends Vetor {

    public VetorOrdenado(int tamanhoInicial) {
        super(tamanhoInicial);
    }

    /** Insere na posição certa: coloca no fim e vai "empurrando" os maiores para a direita. */
    @Override
    public void insert(String valor) {
        super.insert(valor);
        int i = size() - 1;
        while (i > 0 && get(i - 1).compareToIgnoreCase(valor) > 0) {
            set(i, get(i - 1));
            i--;
        }
        set(i, valor);
    }

    /** Devolve um novo VetorOrdenado com os elementos dos dois vetores (intercalação). */
    public VetorOrdenado merge(VetorOrdenado outro) {
        VetorOrdenado resultado = new VetorOrdenado(size() + outro.size());
        int i = 0;
        int j = 0;
        while (i < size() && j < outro.size()) {
            if (get(i).compareToIgnoreCase(outro.get(j)) <= 0) {
                resultado.insert(get(i));
                i++;
            } else {
                resultado.insert(outro.get(j));
                j++;
            }
        }
        while (i < size()) {
            resultado.insert(get(i));
            i++;
        }
        while (j < outro.size()) {
            resultado.insert(outro.get(j));
            j++;
        }
        return resultado;
    }
}
