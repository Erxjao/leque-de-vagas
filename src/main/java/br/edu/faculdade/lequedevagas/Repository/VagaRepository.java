package br.edu.faculdade.lequedevagas.Repository;

import br.edu.faculdade.lequedevagas.model.Vaga;
import br.edu.faculdade.lequedevagas.dto.Contagem;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.repository.query.Param;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.EntityGraph;

import java.util.List;
import java.util.Optional;

public interface VagaRepository extends JpaRepository<Vaga, String> {
    @Override
    @EntityGraph(attributePaths = {"empresa", "tecnologias"})
    List<Vaga> findAll();

    @Override
    @EntityGraph(attributePaths = {"empresa", "tecnologias"})
    Optional<Vaga> findById(String id);

    @EntityGraph(attributePaths = {"empresa", "tecnologias"})
    List<Vaga> findByEmpresa_Id(Long empresaId);

    Page<Vaga> findAll(Pageable pageable);

    boolean existsByEmpresa_Id(Long empresaId);

    @EntityGraph(attributePaths = {"empresa", "tecnologias"})
    @Query("""
        select v from Vaga v
        where (:area is null or lower(v.area) = lower(cast(:area as String)))
          and (:senioridade is null or lower(v.senioridade) = lower(cast(:senioridade as String)))
          and (:iniciante is null or v.aceitaIniciante = :iniciante)
          and (:empresa is null or v.empresa.slug = :empresa)
          and (:tecnologia is null or exists (select t from v.tecnologias t where lower(t.nome) = lower(cast(:tecnologia as String))))
        order by v.id
        """)
    List<Vaga> buscar(@Param("area") String area, @Param("senioridade") String senioridade,
                      @Param("iniciante") Boolean iniciante, @Param("empresa") String empresa,
                      @Param("tecnologia") String tecnologia);

    long countByAceitaInicianteTrue();
    @Query("select new br.edu.faculdade.lequedevagas.dto.Contagem(v.area, count(v)) from Vaga v group by v.area order by v.area")
    List<Contagem> contarPorArea();
    @Query("select new br.edu.faculdade.lequedevagas.dto.Contagem(v.senioridade, count(v)) from Vaga v group by v.senioridade order by v.senioridade")
    List<Contagem> contarPorSenioridade();
    @Query("select new br.edu.faculdade.lequedevagas.dto.Contagem(v.empresa.slug, count(v)) from Vaga v group by v.empresa.slug order by v.empresa.slug")
    List<Contagem> contarPorEmpresa();
}
