package br.edu.faculdade.lequedevagas.Repository;

import br.edu.faculdade.lequedevagas.model.Vaga;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.EntityGraph;

import java.util.List;
import java.util.Optional;

public interface VagaRepository extends JpaRepository<Vaga, String> {
    @Override
    @EntityGraph(attributePaths = "empresa")
    List<Vaga> findAll();

    @Override
    @EntityGraph(attributePaths = "empresa")
    Optional<Vaga> findById(String id);

    @EntityGraph(attributePaths = "empresa")
    List<Vaga> findByEmpresa_Id(Long empresaId);

    boolean existsByEmpresa_Id(Long empresaId);
}
