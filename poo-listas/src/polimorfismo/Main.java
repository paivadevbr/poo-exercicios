package polimorfismo;

import java.io.ByteArrayInputStream;

import polimorfismo.banco.Correntista;
import polimorfismo.banco.CorrentistaDespesa;
import polimorfismo.banco.DespesaDia;
import polimorfismo.banco.DespesaMes;
import polimorfismo.banco.DespesasIndividuo;
import polimorfismo.banco.MovimentoConta;
import polimorfismo.banco.MovimentoSimples;
import polimorfismo.banco.OperacoesBancoSimples;
import polimorfismo.banco.ServicosBanco;
import polimorfismo.pessoas.PessoaSimples;
import polimorfismo.pessoas.RepositorioEmMemoria;
import polimorfismo.pessoas.Utilitarios;
import polimorfismo.pluviometros.Caminhao;
import polimorfismo.pluviometros.CaminhaoAlfa;
import polimorfismo.pluviometros.CaminhaoBeta;
import polimorfismo.pluviometros.ControleTransporte;
import polimorfismo.pluviometros.Pluviometro;
import polimorfismo.zoologico.Animal;
import polimorfismo.zoologico.AnimalOrcamento;
import polimorfismo.zoologico.AnimalSimples;
import polimorfismo.zoologico.FerramentasSimples;
import polimorfismo.zoologico.ItemOrcamento;
import polimorfismo.zoologico.ItemOrcamentoComplexo;
import polimorfismo.zoologico.OperacoesZoologico;
import polimorfismo.zoologico.Resultado;

/** Testes rápidos da Lista 04 (Polimorfismo). Execute: java -cp out polimorfismo.Main */
public class Main {

    private static void check(String descricao, boolean ok) {
        System.out.println((ok ? "[OK]     " : "[FALHOU] ") + descricao);
    }

    public static void main(String[] args) {
        // O Controle (Questão 3) lê do teclado; aqui simulamos a digitação.
        String digitado = "Alfa\n4\nGrande\nMedio\nPequeno\nPequeno\nBeta\n3\nGrande\nGrande\nMedio\nFim\n";
        System.setIn(new ByteArrayInputStream(digitado.getBytes()));

        System.out.println("== Questão 1 - Utilitarios (interfaces) ==");
        RepositorioEmMemoria a = new RepositorioEmMemoria();
        a.guarda(new PessoaSimples("1", "Ana"));
        a.guarda(new PessoaSimples("2", "Bia"));
        a.guarda(new PessoaSimples("3", "Caio"));
        RepositorioEmMemoria b = new RepositorioEmMemoria();
        b.guarda(new PessoaSimples("2", "Bia"));
        RepositorioEmMemoria copia = new RepositorioEmMemoria();
        Utilitarios.duplica(a, copia);
        check("duplica copiou as 3 pessoas", copia.recupera("1") != null && copia.recupera("2") != null
                && copia.recupera("3") != null);
        RepositorioEmMemoria c = new RepositorioEmMemoria();
        Utilitarios.diferenca(a, b, c);
        check("diferenca: só Ana e Caio foram para C", c.recupera("1") != null && c.recupera("3") != null
                && c.recupera("2") == null);

        System.out.println("== Questão 2 - Caminhões ==");
        Caminhao alfa = new CaminhaoAlfa(5);
        check("Alfa aceita Grande, Medio, Pequeno (5000 kg)", alfa.inserePluviometro(new Pluviometro("Grande"))
                && alfa.inserePluviometro(new Pluviometro("Medio"))
                && alfa.inserePluviometro(new Pluviometro("Pequeno")));
        check("Alfa recusa passar de 5 toneladas", !alfa.inserePluviometro(new Pluviometro("Pequeno")));
        Caminhao alfaPequeno = new CaminhaoAlfa(2);
        alfaPequeno.inserePluviometro(new Pluviometro("Pequeno"));
        alfaPequeno.inserePluviometro(new Pluviometro("Medio"));
        check("Alfa recusa passar da quantidade prevista", !alfaPequeno.inserePluviometro(new Pluviometro("Pequeno")));
        Caminhao beta = new CaminhaoBeta(3);
        check("Beta aceita um de cada tipo", beta.inserePluviometro(new Pluviometro("Grande"))
                && beta.inserePluviometro(new Pluviometro("Medio"))
                && beta.inserePluviometro(new Pluviometro("Pequeno")));
        Caminhao beta2 = new CaminhaoBeta(3);
        beta2.inserePluviometro(new Pluviometro("Grande"));
        check("Beta recusa tipo repetido (mesmo com letras diferentes)", !beta2.inserePluviometro(new Pluviometro("GRANDE")));

        System.out.println("== Questão 3 - Caminhão mais apto (entrada simulada) ==");
        ControleTransporte.selecionaCaminhaoMaisApto();
        System.out.println("(esperado: Alfa com Grande, Medio, Pequeno e 8500 ml)");

        System.out.println("== Bloco A ==");
        FerramentasSimples ferramentas = new FerramentasSimples();
        Animal[] animais = {
            new AnimalSimples("Leao", "Simba"), new AnimalSimples("Zebra", "Marty"),
            new AnimalSimples("Leao", "Nala")
        };
        Resultado[] resultados = OperacoesZoologico.contabilizaEspecies(animais, ferramentas);
        check("A.1: 2 espécies, Leao = 2, Zebra = 1", resultados.length == 2
                && resultados[0].getNomeEspecie().equals("Leao") && resultados[0].getQuantidade() == 2
                && resultados[1].getNomeEspecie().equals("Zebra") && resultados[1].getQuantidade() == 1);

        ItemOrcamentoComplexo vacinas = new ItemOrcamentoComplexo("Vacinas", 0, new ItemOrcamento[] {
            new ItemOrcamento("vacina W", 250), new ItemOrcamento("vacina X", 80)
        });
        ItemOrcamentoComplexo saudeComW = new ItemOrcamentoComplexo("Saude", 0, new ItemOrcamento[] {
            new ItemOrcamento("consulta", 100), vacinas
        });
        ItemOrcamentoComplexo saudeSemW = new ItemOrcamentoComplexo("Saude", 0, new ItemOrcamento[] {
            new ItemOrcamento("consulta", 100)
        });
        check("A.2: valor soma subitens recursivamente (430)", saudeComW.getValor() == 430f);
        check("A.2: encontraItem acha subitem aninhado e devolve null se não existe",
                saudeComW.encontraItem("vacina W") != null && saudeComW.encontraItem("vacina Z") == null);
        AnimalOrcamento[] zoo = {
            new AnimalSimples("Leao", "Simba", saudeComW),
            new AnimalSimples("Zebra", "Marty", saudeSemW),
            new AnimalSimples("Girafa", "Melman")   // sem orçamento
        };
        AnimalOrcamento[] comVacina = OperacoesZoologico.animaisComVacinaW(zoo);
        check("A.3: só o Simba tem vacina W", comVacina.length == 1 && comVacina[0].getNomeAnimal().equals("Simba"));

        System.out.println("== Bloco B ==");
        Correntista[] correntistas = { new Correntista("111", 100), new Correntista("222", 50) };
        MovimentoConta[] movimentos = {
            new MovimentoSimples("111", 50), new MovimentoSimples("222", -70),
            new MovimentoSimples("111", -20), new MovimentoSimples("999", 10)
        };
        ServicosBanco.atualizaSaldos(correntistas, movimentos, new OperacoesBancoSimples());
        check("B.4: saldos 130 e -20 (CPF inexistente é ignorado)",
                correntistas[0].getSaldo() == 130f && correntistas[1].getSaldo() == -20f);

        DespesasIndividuo despesas = new DespesasIndividuo("111", new DespesaMes[] {
            new DespesaMes(3, 100), new DespesaDia(5, 3, 50), new DespesaDia(1, 4, 30)
        });
        check("B.5: março = 150, abril = 30, maio = 0", despesas.totalizaMes(3).getValor() == 150f
                && despesas.totalizaMes(4).getValor() == 30f && despesas.totalizaMes(5).getValor() == 0f
                && despesas.getCPF().equals("111"));

        DespesasIndividuo marco150 = new DespesasIndividuo("x", new DespesaMes[] { new DespesaDia(2, 3, 150) });
        CorrentistaDespesa[] lista = {
            new CorrentistaDespesa("1", 200, marco150),   // 150 <= 200 -> fica
            new CorrentistaDespesa("2", 100, marco150),   // 150 > 100  -> sai
            new CorrentistaDespesa("3", 150, marco150),   // 150 <= 150 -> fica (igual conta)
            new CorrentistaDespesa("4", 0, null)          // sem despesas -> fica
        };
        CorrentistaDespesa[] ok = ServicosBanco.filtraCobertosEmMarco(lista);
        check("B.6: ficam os correntistas 1, 3 e 4", ok.length == 3 && ok[0].getCPFCliente().equals("1")
                && ok[1].getCPFCliente().equals("3") && ok[2].getCPFCliente().equals("4"));
    }
}
