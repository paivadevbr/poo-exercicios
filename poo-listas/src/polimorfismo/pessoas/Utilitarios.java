package polimorfismo.pessoas;

/**
 * Lista 04 (Polimorfismo) - Questão 1.
 * Só conhece as interfaces: funciona com qualquer Repositorio e qualquer Pessoa.
 */
public class Utilitarios {

    /** Copia todas as pessoas do repositório A para o repositório B. */
    public static void duplica(Repositorio a, Repositorio b) {
        Pessoa pessoa = a.primeiro();
        while (pessoa != null) {
            b.guarda(pessoa);
            pessoa = a.proximo();
        }
    }

    /** Coloca em C todas as pessoas de A que não estão em B. */
    public static void diferenca(Repositorio a, Repositorio b, Repositorio c) {
        Pessoa pessoa = a.primeiro();
        while (pessoa != null) {
            if (b.recupera(pessoa.getCPF()) == null) {
                c.guarda(pessoa);
            }
            pessoa = a.proximo();
        }
    }
}
