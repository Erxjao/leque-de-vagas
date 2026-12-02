
package br.edu.faculdade.lequedevagas.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import br.edu.faculdade.lequedevagas.model.Candidatura;

public interface CandidaturaRepository
        extends JpaRepository<Candidatura, Long> {

    boolean existsByPessoa_IdAndVagaId(String pessoaId, Long vagaId);
}
