package polimorfismo.banco;

/**
 * Lista 04 (Polimorfismo) - Questões B.4 e B.6.
 * (O enunciado pede só os métodos; eles ficam numa classe para poderem compilar.)
 */
public class ServicosBanco {

    private static final int MARCO = 3;

    /** B.4 - Aplica cada movimento ao saldo do correntista correspondente. */
    public static void atualizaSaldos(Correntista[] c, MovimentoConta[] m, OperacoesBanco operacoes) {
        for (int i = 0; i < m.length; i++) {
            Correntista correntista = operacoes.encontraCorrentista(c, m[i].getCPFCorrentista());
            if (correntista != null) {
                correntista.setSaldo(correntista.getSaldo() + m[i].getValorMovimento());
            }
        }
    }

    /** B.6 - Correntistas cujas despesas previstas para março não são maiores que o saldo. */
    public static CorrentistaDespesa[] filtraCobertosEmMarco(CorrentistaDespesa[] correntistas) {
        int total = 0;
        for (int i = 0; i < correntistas.length; i++) {
            if (cobreMarco(correntistas[i])) {
                total++;
            }
        }
        CorrentistaDespesa[] resultado = new CorrentistaDespesa[total];
        int posicao = 0;
        for (int i = 0; i < correntistas.length; i++) {
            if (cobreMarco(correntistas[i])) {
                resultado[posicao] = correntistas[i];
                posicao++;
            }
        }
        return resultado;
    }

    private static boolean cobreMarco(CorrentistaDespesa correntista) {
        if (correntista == null) {
            return false;
        }
        DespesasIndividuo previstas = correntista.getDespesasPrevistas();
        float despesaMarco = (previstas == null) ? 0 : previstas.totalizaMes(MARCO).getValor();
        return despesaMarco <= correntista.getSaldo();
    }
}
