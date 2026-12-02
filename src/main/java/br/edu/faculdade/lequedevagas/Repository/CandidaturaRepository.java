package br.edu.faculdade.lequedevagas.Repository;
import br.edu.faculdade.lequedevagas.model.Candidatura;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import java.util.List;
import java.util.Optional;
public interface CandidaturaRepository extends JpaRepository<Candidatura, Long> {
    boolean existsByPessoa_IdAndVaga_Id(String pessoaId, String vagaId);
    boolean existsByVaga_Id(String vagaId);
    List<Candidatura> findByPessoa_Id(String pessoaId);
    Optional<Candidatura> findByIdAndPessoa_Id(Long id, String pessoaId);
    @Modifying @Query("delete from Candidatura c where c.pessoa.id = :pessoaId")
    int apagarDaPessoa(@Param("pessoaId") String pessoaId);
}
