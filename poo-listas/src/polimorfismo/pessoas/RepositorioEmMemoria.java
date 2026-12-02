package polimorfismo.pessoas;

import java.util.ArrayList;

/** Implementação simples de Repositorio (lista em memória), só para testar. */
public class RepositorioEmMemoria implements Repositorio {

    private ArrayList<Pessoa> pessoas = new ArrayList<Pessoa>();
    private int cursor = -1;

    /** Não guarda duas pessoas com o mesmo CPF. */
    @Override
    public void guarda(Pessoa nova) {
        if (recupera(nova.getCPF()) == null) {
            pessoas.add(nova);
        }
    }

    /** Não mexe no cursor. */
    @Override
    public Pessoa recupera(String cpf) {
        for (Pessoa pessoa : pessoas) {
            if (pessoa.getCPF().equals(cpf)) {
                return pessoa;
            }
        }
        return null;
    }

    @Override
    public Pessoa primeiro() {
        cursor = 0;
        return cursor < pessoas.size() ? pessoas.get(cursor) : null;
    }

    @Override
    public Pessoa proximo() {
        if (cursor < pessoas.size()) {
            cursor++;
        }
        return cursor < pessoas.size() ? pessoas.get(cursor) : null;
    }
}
