package polimorfismo.zoologico;

/** Implementação simples de AnimalOrcamento, só para testar. */
public class AnimalSimples implements AnimalOrcamento {

    private String especie;
    private String nome;
    private ItemOrcamentoComplexo orcamento;

    public AnimalSimples(String especie, String nome) {
        this(especie, nome, null);
    }

    public AnimalSimples(String especie, String nome, ItemOrcamentoComplexo orcamento) {
        this.especie = especie;
        this.nome = nome;
        this.orcamento = orcamento;
    }

    @Override
    public String getNomeEspecie() {
        return especie;
    }

    @Override
    public String getNomeAnimal() {
        return nome;
    }

    @Override
    public ItemOrcamentoComplexo orcamentoGastosAnimal() {
        return orcamento;
    }
}
