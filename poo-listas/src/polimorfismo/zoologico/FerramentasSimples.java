package polimorfismo.zoologico;

/** Implementação simples de Ferramentas, só para testar. */
public class FerramentasSimples implements Ferramentas {

    @Override
    public Animal[] filtraEspecie(Animal[] completo, String especieFiltrar) {
        int total = 0;
        for (int i = 0; i < completo.length; i++) {
            if (completo[i].getNomeEspecie().equals(especieFiltrar)) {
                total++;
            }
        }
        Animal[] filtrados = new Animal[total];
        int posicao = 0;
        for (int i = 0; i < completo.length; i++) {
            if (completo[i].getNomeEspecie().equals(especieFiltrar)) {
                filtrados[posicao] = completo[i];
                posicao++;
            }
        }
        return filtrados;
    }

    @Override
    public String[] classificaEspecies(Animal[] completo) {
        String[] temporario = new String[completo.length];
        int total = 0;
        for (int i = 0; i < completo.length; i++) {
            String especie = completo[i].getNomeEspecie();
            boolean jaExiste = false;
            for (int j = 0; j < total; j++) {
                if (temporario[j].equals(especie)) {
                    jaExiste = true;
                }
            }
            if (!jaExiste) {
                temporario[total] = especie;
                total++;
            }
        }
        String[] especies = new String[total];
        for (int i = 0; i < total; i++) {
            especies[i] = temporario[i];
        }
        return especies;
    }
}
