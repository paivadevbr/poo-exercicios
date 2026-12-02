package polimorfismo.zoologico;

/** Animal do zoológico que também tem um orçamento de gastos. */
public interface AnimalOrcamento extends Animal {

    ItemOrcamentoComplexo orcamentoGastosAnimal();
}
