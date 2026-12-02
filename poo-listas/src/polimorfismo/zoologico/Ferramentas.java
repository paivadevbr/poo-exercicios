package polimorfismo.zoologico;

/** Conjunto de rotinas utilitárias sobre vetores de animais. */
public interface Ferramentas {

    /** Animais da espécie informada (vetor de tamanho zero se não houver nenhum). */
    Animal[] filtraEspecie(Animal[] completo, String especieFiltrar);

    /** Nome de cada espécie presente no vetor, sem repetição. */
    String[] classificaEspecies(Animal[] completo);
}
