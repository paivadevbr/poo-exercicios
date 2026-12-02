package polimorfismo.zoologico;

/** Espécie e quantidade de animais contabilizados (classe dada no enunciado). */
public class Resultado {

    private String nomeEspecie;   // nome da espécie
    private int quantidade;       // quantidade de animais da espécie

    public Resultado(String nomeEspecie, int quantidade) {
        this.nomeEspecie = nomeEspecie;
        this.quantidade = quantidade;
    }

    public String getNomeEspecie() {
        return nomeEspecie;
    }

    public int getQuantidade() {
        return quantidade;
    }
}
