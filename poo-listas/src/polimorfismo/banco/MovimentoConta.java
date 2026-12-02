package polimorfismo.banco;

/** Movimento (débito ou crédito) na conta de um correntista. */
public interface MovimentoConta {

    String getCPFCorrentista();

    /** Positivo se for crédito, negativo se for débito. */
    float getValorMovimento();
}
