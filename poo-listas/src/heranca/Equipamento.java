package heranca;

/**
 * Lista 03 (Herança) - Questão 2 (classe base, dada no enunciado).
 * Conjunto de N equipamentos, numerados a partir de zero, cada um com seu valor.
 */
public class Equipamento {

    private int[] valor;

    public Equipamento(int numeroEquipamentos) {
        this.valor = new int[numeroEquipamentos];
    }

    public int getNumeroEquipamentos() {
        return valor.length;
    }

    public int getValor(int numero) {
        return valor[numero];
    }

    public void setValor(int numero, int valor) {
        this.valor[numero] = valor;
    }
}
