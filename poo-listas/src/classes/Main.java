package classes;

/** Testes rápidos da Lista 02 (Classes). Execute: java -cp out classes.Main */
public class Main {

    private static void check(String descricao, boolean ok) {
        System.out.println((ok ? "[OK]     " : "[FALHOU] ") + descricao);
    }

    private static boolean perto(double a, double b) {
        return Math.abs(a - b) < 1e-9;
    }

    public static void main(String[] args) {
        System.out.println("== Questão 1 - Aluno ==");
        Aluno a1 = new Aluno("2026001", "Ana", 8, 6, 7);
        check("média 7.0 e vai direto (final 0)", perto(a1.media(), 7.0) && a1.finalNecessaria() == 0);
        Aluno a2 = new Aluno("2026002", "Beto", 4, 5, 6);
        check("média ~4.93 e final ~5.07", perto(a2.media(), 34.5 / 7) && perto(a2.finalNecessaria(), 10 - 34.5 / 7));

        System.out.println("== Questão 2 - Data ==");
        Data invalida = new Data(31, 2, 2024);
        check("31/02/2024 vira 01/01/0001", invalida.toString().equals("01/01/0001"));
        Data d1 = new Data(29, 2, 2024);
        check("2024 é bissexto e 29/02 é válido", d1.isBissexto() && d1.getDia() == 29);
        check("2100 não é bissexto", !new Data(1, 1, 2100).isBissexto());
        check("2000 é bissexto", new Data(1, 1, 2000).isBissexto());
        check("mês por extenso", new Data(10, 3, 2026).getMesExtenso().equals("março"));
        Data d2 = new Data(1, 3, 2024);
        check("compara: menor, maior, igual", d1.compara(d2) == -1 && d2.compara(d1) == 1 && d1.compara(d1.clone()) == 0);
        Data copia = d1.clone();
        check("clone é outro objeto com mesmos valores", copia != d1 && copia.compara(d1) == 0);

        System.out.println("== Questão 3 - Voo ==");
        Voo voo = new Voo(123, new Data(1, 12, 2026));
        check("começa com 100 vagas e próximo livre 1", voo.vagas() == 100 && voo.proximoLivre() == 1);
        check("ocupa(1) funciona, de novo não", voo.ocupa(1) && !voo.ocupa(1));
        check("próximo livre agora é 2 e restam 99", voo.proximoLivre() == 2 && voo.vagas() == 99);
        check("verifica(1) true, verifica(2) false", voo.verifica(1) && !voo.verifica(2));
        check("cadeira 101 não existe", !voo.ocupa(101) && !voo.verifica(0));
        Voo vooCopia = voo.clone();
        vooCopia.ocupa(2);
        check("clone é independente do original", voo.vagas() == 99 && vooCopia.vagas() == 98 && vooCopia.verifica(1));
        check("getVoo e getData", voo.getVoo() == 123 && voo.getData().toString().equals("01/12/2026"));

        System.out.println("== Questão 4 - Prova ==");
        Gabarito gab = new Gabarito("ABCDEABCDEABCDE".toCharArray());
        Prova pA = new Prova(gab);
        Prova pB = new Prova(gab);
        String respA = "ABCDEABCDEXXXXX";   // 10 certas (as de 0,5)
        String respB = "XXXXXABCDEABCDE";   // 10 certas (5 de 0,5 e 5 de 1)
        for (int i = 0; i < 15; i++) {
            pA.respostaAluno(respA.charAt(i));
            pB.respostaAluno(respB.charAt(i));
        }
        check("acertos e notas", pA.acertos() == 10 && perto(pA.nota(), 5.0) && pB.acertos() == 10 && perto(pB.nota(), 7.5));
        check("maior: empate de acertos, vence a maior nota", perto(pA.maior(pB), 7.5) && perto(pB.maior(pA), 7.5));
        check("16ª resposta é recusada", !pA.respostaAluno('A'));
        Prova pC = new Prova(gab);
        for (int i = 0; i < 15; i++) {
            pC.respostaAluno("ABCDEABCDEABCDE".charAt(i));
        }
        check("gabarito perfeito dá 15 acertos e nota 10", pC.acertos() == 15 && perto(pC.nota(), 10.0));
        check("maior: quem acertou mais vence", perto(pA.maior(pC), 10.0) && perto(pC.maior(pA), 10.0));

        System.out.println("== Questão 5 - Vetor ==");
        Vetor v = new Vetor(2);
        String[] nomes = {"a", "b", "c", "d", "e"};
        for (int i = 0; i < nomes.length; i++) {
            v.insert(nomes[i]);
        }
        check("cresce sozinho: size 5, get(4) = e", v.size() == 5 && v.get(4).equals("e"));
        check("get fora/ vazio retorna null", v.get(5) == null && v.get(-1) == null && v.get(100) == null);

        System.out.println("== Questão 6 - VetorOrdenado ==");
        VetorOrdenado vo1 = new VetorOrdenado(2);
        String[] fila = {"maria", "ana", "carlos", "bruno"};
        for (int i = 0; i < fila.length; i++) {
            vo1.insert(fila[i]);
        }
        check("ordem alfabética", vo1.get(0).equals("ana") && vo1.get(1).equals("bruno")
                && vo1.get(2).equals("carlos") && vo1.get(3).equals("maria"));
        VetorOrdenado vo2 = new VetorOrdenado(1);
        vo2.insert("zeca");
        vo2.insert("beatriz");
        VetorOrdenado fundido = vo1.merge(vo2);
        String esperado = "ana,beatriz,bruno,carlos,maria,zeca";
        StringBuilder obtido = new StringBuilder();
        for (int i = 0; i < fundido.size(); i++) {
            obtido.append(i == 0 ? "" : ",").append(fundido.get(i));
        }
        check("merge intercala em ordem: " + obtido, obtido.toString().equals(esperado));
        check("merge não altera os originais", vo1.size() == 4 && vo2.size() == 2);
    }
}
