package polimorfismo.pluviometros;

/**
 * Lista 04 (Polimorfismo) - Questão 2.
 * Caminhão genérico: sem atributos e sem implementação, as subclasses decidem tudo.
 */
public abstract class Caminhao {

    /** quantidade = número de pluviômetros que o caminhão irá carregar. */
    public Caminhao(int quantidade) {
    }

    /** Coloca o pluviômetro no caminhão se couber. Retorna true se foi colocado. */
    public abstract boolean inserePluviometro(Pluviometro pluviometro);
}
