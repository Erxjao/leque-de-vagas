
package br.edu.faculdade.lequedevagas.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

import org.springframework.stereotype.Repository;

import br.edu.faculdade.lequedevagas.model.Pessoa;

@Repository
public class PessoaRepository {

    private final List<Pessoa> pessoas = new ArrayList<>(List.of(
            new Pessoa("1", "Ana Souza", "ana@exemplo.com", "Front-end", "Júnior"),
            new Pessoa("2", "Bruno Lima", "bruno@exemplo.com", "Back-end", "Pleno"),
            new Pessoa("3", "Carla Melo", "carla@exemplo.com", "Dados", "Estágio"),
            new Pessoa("4", "Diego Alves", "diego@exemplo.com", "Mobile", "Júnior"),
            new Pessoa("5", "Elisa Costa", "elisa@exemplo.com", "Dados", "Pleno"),
            new Pessoa("6", "Felipe Ramos", "felipe@exemplo.com", "Back-end", "Sênior")
    ));

    private final AtomicLong proximoId = new AtomicLong(7);

    // Listar todas as pessoas
    public List<Pessoa> todas() {
        return new ArrayList<>(pessoas);
    }

    // Buscar pessoa pelo ID
    public Optional<Pessoa> buscarPorId(String id) {
        return pessoas.stream()
                .filter(pessoa -> pessoa.id().equals(id))
                .findFirst();
    }

    // Verificar se o e-mail já existe
    public boolean existePorEmail(String email) {
        return pessoas.stream()
                .anyMatch(pessoa -> pessoa.email().equalsIgnoreCase(email));
    }

    // Verificar e-mail de outra pessoa
    public boolean existePorEmailExcetoId(String email, String id) {
        return pessoas.stream()
                .anyMatch(pessoa ->
                        pessoa.email().equalsIgnoreCase(email)
                        && !pessoa.id().equals(id));
    }

    // Gerar próximo ID
    public String gerarId() {
        return String.valueOf(proximoId.getAndIncrement());
    }

    // Cadastrar pessoa
    public Pessoa salvar(Pessoa pessoa) {
        pessoas.add(pessoa);
        return pessoa;
    }

    // Atualizar pessoa
    public Optional<Pessoa> atualizar(String id, Pessoa pessoaAtualizada) {
        for (int i = 0; i < pessoas.size(); i++) {
            if (pessoas.get(i).id().equals(id)) {
                pessoas.set(i, pessoaAtualizada);
                return Optional.of(pessoaAtualizada);
            }
        }

        return Optional.empty();
    }

    // Excluir pessoa
    public boolean excluir(String id) {
        return pessoas.removeIf(pessoa -> pessoa.id().equals(id));
    }
}
