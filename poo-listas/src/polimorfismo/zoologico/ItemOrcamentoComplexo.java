package polimorfismo.zoologico;

/**
 * Lista 04 (Polimorfismo) - Questão A.2.
 * Item de orçamento composto por subitens, que podem ser simples ou também complexos.
 */
public class ItemOrcamentoComplexo extends ItemOrcamento {

    private ItemOrcamento[] subitens;

    public ItemOrcamentoComplexo(String historico, float valor, ItemOrcamento[] subitens) {
        super(historico, valor);
        if (subitens == null) {
            this.subitens = new ItemOrcamento[0];
        } else {
            this.subitens = new ItemOrcamento[subitens.length];
            for (int i = 0; i < subitens.length; i++) {
                this.subitens[i] = subitens[i];
            }
        }
    }

    /**
     * Soma dos valores de todos os subitens. Cada subitem responde com o seu próprio getValor
     * (polimorfismo): um ItemOrcamento devolve o valor dele, um complexo soma os subitens dele.
     */
    @Override
    public float getValor() {
        float soma = 0;
        for (int i = 0; i < subitens.length; i++) {
            soma += subitens[i].getValor();
        }
        return soma;
    }

    /** Procura o subitem com este histórico (inclusive dentro de subitens complexos). */
    public ItemOrcamento encontraItem(String historico) {
        for (int i = 0; i < subitens.length; i++) {
            ItemOrcamento item = subitens[i];
            if (item.getHistorico().equals(historico)) {
                return item;
            }
            if (item instanceof ItemOrcamentoComplexo) {
                ItemOrcamento achado = ((ItemOrcamentoComplexo) item).encontraItem(historico);
                if (achado != null) {
                    return achado;
                }
            }
        }
        return null;
    }
}
