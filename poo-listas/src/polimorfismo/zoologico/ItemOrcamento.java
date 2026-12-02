package polimorfismo.zoologico;

/** Item de um orçamento (classe dada no enunciado). */
public class ItemOrcamento {

    private String historico;   // histórico do item
    private float valor;        // valor do item

    public ItemOrcamento(String historico, float valor) {
        this.historico = historico;
        this.valor = valor;
    }

    public String getHistorico() {
        return historico;
    }

    public float getValor() {
        return valor;
    }
}
