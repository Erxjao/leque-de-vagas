
package br.edu.faculdade.lequedevagas.model;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;

@Entity
@Table(
    name = "candidaturas",
    uniqueConstraints = {
        @UniqueConstraint(
            name = "uk_candidatura_pessoa_vaga",
            columnNames = {"pessoa_id", "vaga_id"}
        )
    }
)
public class Candidatura {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "pessoa_id", nullable = false)
    private Pessoa pessoa;

    @Column(name = "vaga_id", nullable = false)
    private Long vagaId;

    @Column(nullable = false)
    private String situacao;

    @Column(name = "enviada_em")
    private String enviadaEm;

    protected Candidatura() {
    }

    public Candidatura(Pessoa pessoa, Long vagaId,
                       String situacao, String enviadaEm) {
        this.pessoa = pessoa;
        this.vagaId = vagaId;
        this.situacao = situacao;
        this.enviadaEm = enviadaEm;
    }

    public Long getId() {
        return id;
    }

    @JsonIgnore
    public Pessoa getPessoa() {
        return pessoa;
    }

    public String getPessoaId() {
        return pessoa.getId();
    }

    public Long getVagaId() {
        return vagaId;
    }

    public String getSituacao() {
        return situacao;
    }

    public String getEnviadaEm() {
        return enviadaEm;
    }
}
