package polimorfismo.zoologico;

/**
 * Lista 04 (Polimorfismo) - Questões A.1 e A.3.
 * (O enunciado pede só os métodos; eles ficam numa classe para poderem compilar.)
 */
public class OperacoesZoologico {

    private static final String VACINA_W = "vacina W";

    /** A.1 - Conta quantos animais existem em cada espécie presente no vetor. */
    public static Resultado[] contabilizaEspecies(Animal[] a, Ferramentas ferramentas) {
        String[] especies = ferramentas.classificaEspecies(a);
        Resultado[] resultados = new Resultado[especies.length];
        for (int i = 0; i < especies.length; i++) {
            int quantidade = ferramentas.filtraEspecie(a, especies[i]).length;
            resultados[i] = new Resultado(especies[i], quantidade);
        }
        return resultados;
    }

    /** A.3 - Animais que têm um subitem "vacina W" no orçamento. */
    public static AnimalOrcamento[] animaisComVacinaW(AnimalOrcamento[] animais) {
        int total = 0;
        for (int i = 0; i < animais.length; i++) {
            if (temVacinaW(animais[i])) {
                total++;
            }
        }
        AnimalOrcamento[] resultado = new AnimalOrcamento[total];
        int posicao = 0;
        for (int i = 0; i < animais.length; i++) {
            if (temVacinaW(animais[i])) {
                resultado[posicao] = animais[i];
                posicao++;
            }
        }
        return resultado;
    }

    private static boolean temVacinaW(AnimalOrcamento animal) {
        if (animal == null) {
            return false;
        }
        ItemOrcamentoComplexo orcamento = animal.orcamentoGastosAnimal();
        return orcamento != null && orcamento.encontraItem(VACINA_W) != null;
    }
}
