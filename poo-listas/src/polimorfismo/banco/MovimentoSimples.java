package polimorfismo.banco;

/** Implementação simples de MovimentoConta, só para testar. */
public class MovimentoSimples implements MovimentoConta {

    private String cpf;
    private float valor;

    public MovimentoSimples(String cpf, float valor) {
        this.cpf = cpf;
        this.valor = valor;
    }

    @Override
    public String getCPFCorrentista() {
        return cpf;
    }

    @Override
    public float getValorMovimento() {
        return valor;
    }
}
