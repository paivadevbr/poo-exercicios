package polimorfismo.banco;

/** Correntista com as despesas previstas (classe dada no enunciado). */
public class CorrentistaDespesa extends Correntista {

    private DespesasIndividuo despesasPrevistas;   // despesas previstas

    public CorrentistaDespesa(String cpfCliente, float saldo, DespesasIndividuo despesas) {
        super(cpfCliente, saldo);
        this.despesasPrevistas = despesas;
    }

    public DespesasIndividuo getDespesasPrevistas() {
        return despesasPrevistas;
    }
}
