package polimorfismo.pluviometros;

/**
 * Lista 04 (Polimorfismo) - Questão 2 (classe dada no enunciado).
 * O enunciado não diz como peso e capacidade dependem do tipo, então foi usada esta tabela
 * (troque os valores se o seu professor passar outra):
 *   PEQUENO: 500 kg / 1000 ml   MEDIO: 1500 kg / 2500 ml   GRANDE: 3000 kg / 5000 ml
 */
public class Pluviometro {

    protected String tipo;

    public Pluviometro(String tipo) {
        if (tipo == null || !tipoConhecido(tipo)) {
            throw new IllegalArgumentException("Tipo de pluviômetro desconhecido: " + tipo);
        }
        this.tipo = tipo;
    }

    private static boolean tipoConhecido(String tipo) {
        String t = tipo.toUpperCase();
        return t.equals("PEQUENO") || t.equals("MEDIO") || t.equals("GRANDE");
    }

    public String getTipo() {
        return tipo;
    }

    /** Peso em quilos. */
    public int getPeso() {
        switch (tipo.toUpperCase()) {
            case "PEQUENO":
                return 500;
            case "MEDIO":
                return 1500;
            default:
                return 3000;
        }
    }

    /** Capacidade em mililitros. */
    public int getCapacidade() {
        switch (tipo.toUpperCase()) {
            case "PEQUENO":
                return 1000;
            case "MEDIO":
                return 2500;
            default:
                return 5000;
        }
    }
}
