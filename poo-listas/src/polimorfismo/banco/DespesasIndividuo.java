package polimorfismo.banco;

/**
 * Lista 04 (Polimorfismo) - Questão B.5.
 * Todas as despesas de um indivíduo. O vetor é de DespesaMes, mas guarda tanto DespesaMes
 * quanto DespesaDia (que é uma DespesaMes): getMes() e getValor() funcionam para os dois.
 */
public class DespesasIndividuo {

    private String cpf;
    private DespesaMes[] despesas;

    public DespesasIndividuo(String cpf, DespesaMes[] despesas) {
        this.cpf = cpf;
        this.despesas = new DespesaMes[despesas.length];
        for (int i = 0; i < despesas.length; i++) {
            this.despesas[i] = despesas[i];
        }
    }

    public String getCPF() {
        return cpf;
    }

    /** Soma todas as despesas (de dia ou de mês) feitas no mês informado. */
    public DespesaMes totalizaMes(int mes) {
        float soma = 0;
        for (int i = 0; i < despesas.length; i++) {
            if (despesas[i].getMes() == mes) {
                soma += despesas[i].getValor();
            }
        }
        return new DespesaMes(mes, soma);
    }
}
