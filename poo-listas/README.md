# POO em Java - Listas 02 (Classes), 03 (Herança) e 04 (Polimorfismo)

## Como compilar e rodar

```bash
javac -encoding UTF-8 -d out $(find src -name "*.java")
java -cp out classes.Main        # testes da Lista 02
java -cp out heranca.Main        # testes da Lista 03
java -cp out polimorfismo.Main   # testes da Lista 04
```

No Windows (PowerShell), liste os arquivos com:
`javac -encoding UTF-8 -d out (Get-ChildItem -Recurse src -Filter *.java).FullName`

## Onde está cada questão

| Lista | Questão | Arquivo(s) |
|---|---|---|
| Classes | Q1 | `classes/Aluno.java` |
| | Q2 | `classes/Data.java` |
| | Q3 | `classes/Voo.java` |
| | Q4 | `classes/Prova.java` (+ `Gabarito.java`) |
| | Q5 | `classes/Vetor.java` |
| | Q6 | `classes/VetorOrdenado.java` |
| Herança | Q1 | `heranca/VooComFumantes.java` |
| | Q2 | `heranca/EquipamentoCorrigido.java` (+ `Equipamento.java`) |
| Polimorfismo | Q1 | `polimorfismo/pessoas/Utilitarios.java` |
| | Q2 | `polimorfismo/pluviometros/CaminhaoAlfa.java` e `CaminhaoBeta.java` |
| | Q3 | `polimorfismo/pluviometros/ControleTransporte.java` |
| | A.1 e A.3 | `polimorfismo/zoologico/OperacoesZoologico.java` |
| | A.2 | `polimorfismo/zoologico/ItemOrcamentoComplexo.java` |
| | B.4 e B.6 | `polimorfismo/banco/ServicosBanco.java` |
| | B.5 | `polimorfismo/banco/DespesasIndividuo.java` |

Os arquivos de interface/classes "dadas" no enunciado (Pessoa, Repositorio, Animal, Correntista etc.)
estão incluídos para o projeto compilar. As classes `*Simples`, `RepositorioEmMemoria` e
`FerramentasSimples` existem só para testar.

## Suposições (o enunciado não define)

- **Aluno.media**: média ponderada, soma dividida por 7 (2,5 + 2,5 + 2). **finalNecessaria**: vai para a final
  quem tem média < 7; precisa de `10 - média` na final para a média entre as duas ser 5.
- **Cadeiras** do vôo numeradas de **1** a N. `proximoLivre` retorna -1 se lotado.
- **VooComFumantes** sobrescreve também `vagas()` e `clone()` (senão continuariam usando as 100 cadeiras).
- **Prova**: questões numeradas de 1 a 15 no Gabarito; `respostaAluno` retorna `false` se a prova já está completa.
- **EquipamentoCorrigido**: o mês corrente começa em janeiro; há um segundo construtor que recebe o mês.
- **Pessoa**: seguiu o diagrama UML (só `getCPF` e `getNome`); `primeiro`/`proximo` retornam `null` no fim.
- **Pluviometro**: tabela de peso/capacidade inventada (PEQUENO, MEDIO, GRANDE). Troque se o professor der outra.
- **Caminhao**: classe abstrata; `inserePluviometro` retorna `boolean` (true se colocou).
- **Questão 3 (Polimorfismo)**: só contam os pluviômetros que o caminhão aceitou. O método do enunciado
  chama-se `leInteito` (sic) e foi mantido assim.
- **ItemOrcamentoComplexo.encontraItem** procura também dentro de subitens complexos.
- **B.6**: "não maior que o saldo" = despesa de março <= saldo.
