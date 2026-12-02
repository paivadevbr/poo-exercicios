package polimorfismo.pessoas;

/**
 * Representa genericamente um repositório de pessoas, com um "cursor" interno.
 * primeiro() e proximo() retornam null quando não há (mais) pessoas.
 */
public interface Repositorio {

    void guarda(Pessoa nova);

    Pessoa recupera(String cpf);

    Pessoa primeiro();

    Pessoa proximo();
}
