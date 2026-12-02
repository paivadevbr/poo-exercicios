package polimorfismo.banco;

/** Rotina utilitária do banco. */
public interface OperacoesBanco {

    /** Correntista com o CPF procurado, ou null se não existir no vetor. */
    Correntista encontraCorrentista(Correntista[] todosCorrentistas, String cpfProcurado);
}
