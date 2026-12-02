package polimorfismo.pluviometros;

import java.util.Scanner;

/**
 * Lista 04 (Polimorfismo) - Questão 3 (classe dada no enunciado).
 * Leitura pelo teclado. (O nome leInteito é o que está escrito no enunciado.)
 */
public class Controle {

    private static final Scanner teclado = new Scanner(System.in);

    public static String leString() {
        return teclado.nextLine().trim();
    }

    public static int leInteito() {
        while (true) {
            try {
                return Integer.parseInt(teclado.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.print("Valor inválido, digite um número inteiro: ");
            }
        }
    }
}
