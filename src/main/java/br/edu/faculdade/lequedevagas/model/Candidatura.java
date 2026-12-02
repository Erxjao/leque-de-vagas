package br.edu.faculdade.lequedevagas.model;
import jakarta.persistence.*;
import java.time.LocalDate;
@Entity
@Table(name="candidaturas", uniqueConstraints=@UniqueConstraint(name="uk_candidatura_pessoa_vaga", columnNames={"pessoa_id", "vaga_id"}))
public class Candidatura {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
    @ManyToOne(fetch=FetchType.LAZY, optional=false) @JoinColumn(name="pessoa_id", nullable=false) private Pessoa pessoa;
    @ManyToOne(fetch=FetchType.LAZY, optional=false) @JoinColumn(name="vaga_id", nullable=false) private Vaga vaga;
    @Column(nullable=false) private LocalDate criadaEm;
    protected Candidatura() {}
    public Candidatura(Pessoa pessoa, Vaga vaga) { this.pessoa=pessoa; this.vaga=vaga; this.criadaEm=LocalDate.now(); }
    public Long getId() { return id; }
    public Pessoa getPessoa() { return pessoa; }
    public Vaga getVaga() { return vaga; }
    public LocalDate getCriadaEm() { return criadaEm; }
}
