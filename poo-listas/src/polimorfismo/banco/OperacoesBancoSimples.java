package polimorfismo.banco;

/** Implementação simples de OperacoesBanco, só para testar. */
public class OperacoesBancoSimples implements OperacoesBanco {

    @Override
    public Correntista encontraCorrentista(Correntista[] todosCorrentistas, String cpfProcurado) {
        for (int i = 0; i < todosCorrentistas.length; i++) {
            if (todosCorrentistas[i].getCPFCliente().equals(cpfProcurado)) {
                return todosCorrentistas[i];
            }
        }
        return null;
    }
}
