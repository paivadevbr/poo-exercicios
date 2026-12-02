package polimorfismo.pluviometros;

/**
 * Lista 04 (Polimorfismo) - Questão 3.
 * Escolhe o caminhão que consegue transportar a maior soma de capacidade de pluviômetros.
 * Só contam os pluviômetros que o caminhão aceitou (inserePluviometro retornou true).
 */
public class ControleTransporte extends Controle {

    public static void selecionaCaminhaoMaisApto() {
        String melhorTipo = null;
        Pluviometro[] melhorCarga = new Pluviometro[0];
        int melhorCapacidade = -1;

        while (true) {
            System.out.print("Tipo do caminhão (Alfa, Beta ou Fim): ");
            String tipo = leString();
            if (tipo.equalsIgnoreCase("Fim")) {
                break;
            }
            boolean alfa = tipo.equalsIgnoreCase("Alfa");
            if (!alfa && !tipo.equalsIgnoreCase("Beta")) {
                System.out.println("Tipo de caminhão inválido.");
                continue;
            }

            System.out.print("Número de pluviômetros a transportar: ");
            int n = Math.max(leInteito(), 0);

            Caminhao caminhao = alfa ? new CaminhaoAlfa(n) : new CaminhaoBeta(n);
            Pluviometro[] aceitos = new Pluviometro[n];
            int quantidade = 0;
            int capacidade = 0;

            for (int i = 1; i <= n; i++) {
                Pluviometro p = lePluviometro(i);
                if (caminhao.inserePluviometro(p)) {
                    aceitos[quantidade] = p;
                    quantidade++;
                    capacidade += p.getCapacidade();
                } else {
                    System.out.println("  (este pluviômetro não coube no caminhão)");
                }
            }

            if (capacidade > melhorCapacidade) {
                melhorCapacidade = capacidade;
                melhorTipo = alfa ? "Alfa" : "Beta";
                melhorCarga = new Pluviometro[quantidade];
                for (int i = 0; i < quantidade; i++) {
                    melhorCarga[i] = aceitos[i];
                }
            }
        }

        if (melhorTipo == null) {
            System.out.println("Nenhum caminhão foi informado.");
            return;
        }
        System.out.println("Caminhão mais apto: " + melhorTipo);
        System.out.println("Pluviômetros transportados:");
        for (int i = 0; i < melhorCarga.length; i++) {
            System.out.println("  " + melhorCarga[i].getTipo());
        }
        System.out.println("Capacidade total: " + melhorCapacidade + " ml");
    }

    private static Pluviometro lePluviometro(int numero) {
        while (true) {
            System.out.print("  Tipo do pluviômetro " + numero + ": ");
            try {
                return new Pluviometro(leString());
            } catch (IllegalArgumentException e) {
                System.out.println("  " + e.getMessage());
            }
        }
    }
}
