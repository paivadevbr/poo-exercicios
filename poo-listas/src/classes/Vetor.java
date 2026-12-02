package classes;

/**
 * Lista 02 (Classes) - Questão 5.
 * Vetor de Strings de tamanho variável, usando apenas arrays comuns.
 */
public class Vetor {

    private String[] elementos;
    private int quantidade;

    public Vetor(int tamanhoInicial) {
        this.elementos = new String[Math.max(tamanhoInicial, 1)];
        this.quantidade = 0;
    }

    /** Coloca a string na próxima posição livre; se o vetor encheu, ele dobra de tamanho. */
    public void insert(String valor) {
        if (valor == null) {
            throw new IllegalArgumentException("Não é possível inserir null");
        }
        if (quantidade == elementos.length) {
            String[] maior = new String[elementos.length * 2];
            for (int i = 0; i < quantidade; i++) {
                maior[i] = elementos[i];
            }
            elementos = maior;
        }
        elementos[quantidade] = valor;
        quantidade++;
    }

    /** Retorna a string da posição, ou null se a posição não estiver ocupada. */
    public String get(int posicao) {
        if (posicao < 0 || posicao >= quantidade) {
            return null;
        }
        return elementos[posicao];
    }

    /** Número de elementos inseridos (e não o tamanho do array interno). */
    public int size() {
        return quantidade;
    }

    /** Usado pela subclasse VetorOrdenado para rearrumar posições já ocupadas. */
    protected void set(int posicao, String valor) {
        elementos[posicao] = valor;
    }
}
