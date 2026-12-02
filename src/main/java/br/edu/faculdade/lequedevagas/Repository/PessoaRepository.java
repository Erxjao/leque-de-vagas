
package br.edu.faculdade.lequedevagas.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import br.edu.faculdade.lequedevagas.model.Pessoa;

public interface PessoaRepository extends JpaRepository<Pessoa, String> {

    boolean existsByEmailIgnoreCase(String email);

    boolean existsByEmailIgnoreCaseAndIdNot(String email, String id);
}
