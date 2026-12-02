package polimorfismo.pessoas;

/** Implementação simples de Pessoa, só para testar. */
public class PessoaSimples implements Pessoa {

    private String cpf;
    private String nome;

    public PessoaSimples(String cpf, String nome) {
        this.cpf = cpf;
        this.nome = nome;
    }

    @Override
    public String getCPF() {
        return cpf;
    }

    @Override
    public String getNome() {
        return nome;
    }
}
