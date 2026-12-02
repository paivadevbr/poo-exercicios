package heranca;

import classes.Data;
import classes.Voo;

/** Testes rápidos da Lista 03 (Herança). Execute: java -cp out heranca.Main */
public class Main {

    private static void check(String descricao, boolean ok) {
        System.out.println((ok ? "[OK]     " : "[FALHOU] ") + descricao);
    }

    public static void main(String[] args) {
        System.out.println("== Questão 1 - VooComFumantes ==");
        VooComFumantes voo = new VooComFumantes(7, new Data(1, 12, 2026), 10, 3);
        check("maxVagas 10 e 3 cadeiras de fumantes", voo.maxVagas() == 10 && voo.cadeirasFumantes() == 3);
        check("cadeiras 1 a 7 são N", voo.tipo(1) == 'N' && voo.tipo(7) == 'N');
        check("cadeiras 8 a 10 (as últimas) são F", voo.tipo(8) == 'F' && voo.tipo(10) == 'F');
        check("começa com 10 vagas e próximo livre 1", voo.vagas() == 10 && voo.proximoLivre() == 1);
        check("ocupa a última cadeira (10), não a 11", voo.ocupa(10) && !voo.ocupa(11));
        check("ocupar de novo a 10 falha", !voo.ocupa(10) && voo.verifica(10));
        Voo comoVoo = voo;   // polimorfismo: usando a referência da superclasse
        check("via referência Voo também usa o máximo do vôo", comoVoo.ocupa(9) && comoVoo.vagas() == 8);
        for (int i = 1; i <= 8; i++) {
            voo.ocupa(i);
        }
        check("lotado: sem vagas e proximoLivre = -1", voo.vagas() == 0 && voo.proximoLivre() == -1);
        VooComFumantes copia = voo.clone();
        check("clone mantém ocupação e dados", copia.vagas() == 0 && copia.maxVagas() == 10
                && copia.cadeirasFumantes() == 3 && copia.getVoo() == 7);
        VooComFumantes vooVazio = new VooComFumantes(8, new Data(2, 12, 2026), 4, 0);
        check("sem fumantes: todas N", vooVazio.tipo(1) == 'N' && vooVazio.tipo(4) == 'N');

        System.out.println("== Questão 2 - EquipamentoCorrigido ==");
        EquipamentoCorrigido eq = new EquipamentoCorrigido(3);
        eq.setValor(0, 1000);
        eq.setValor(1, 2000);
        eq.setValor(2, 3000);
        eq.setMesCompra(0, 1);
        eq.setMesCompra(1, 1);
        eq.setMesCompra(2, 2);
        eq.corrige(10);   // janeiro
        check("janeiro: corrigiu só quem foi comprado em janeiro",
                eq.getValor(0) == 1100 && eq.getValor(1) == 2200 && eq.getValor(2) == 3000);
        eq.corrige(10);   // fevereiro
        check("fevereiro: corrigiu só o equipamento 2",
                eq.getValor(0) == 1100 && eq.getValor(1) == 2200 && eq.getValor(2) == 3300);

        EquipamentoCorrigido ciclo = new EquipamentoCorrigido(1);
        ciclo.setValor(0, 1000);
        ciclo.setMesCompra(0, 1);
        for (int i = 0; i < 13; i++) {
            ciclo.corrige(10);
        }
        check("depois de dezembro volta para janeiro (corrigiu 2 vezes: 1210)", ciclo.getValor(0) == 1210);

        EquipamentoCorrigido outroMes = new EquipamentoCorrigido(1, 5);
        outroMes.setValor(0, 100);
        outroMes.setMesCompra(0, 5);
        outroMes.corrige(50);
        check("construtor com mês corrente = 5 corrige em maio", outroMes.getValor(0) == 150);

        EquipamentoCorrigido origem = new EquipamentoCorrigido(3);
        origem.setValor(0, 5);
        origem.setValor(1, 6);
        origem.setValor(2, 7);
        origem.setMesCompra(0, 12);
        origem.setMesCompra(1, 11);
        origem.setMesCompra(2, 10);
        eq.substitui(origem);
        check("substitui copia valores e meses", eq.getValor(1) == 6 && eq.getMesCompra(2) == 10);
        EquipamentoCorrigido menor = new EquipamentoCorrigido(2);
        menor.setValor(0, 99);
        eq.substitui(menor);
        check("substitui ignora tamanhos diferentes", eq.getValor(0) == 5);
    }
}
