package polimorfismo.banco;

/** Total de despesas de um mês (classe dada no enunciado). */
public class DespesaMes {

    private int mes;       // mês da despesa
    private float valor;   // valor da despesa

    public DespesaMes(int mes, float valor) {
        this.mes = mes;
        this.valor = valor;
    }

    public int getMes() {
        return mes;
    }

    public float getValor() {
        return valor;
    }
}
