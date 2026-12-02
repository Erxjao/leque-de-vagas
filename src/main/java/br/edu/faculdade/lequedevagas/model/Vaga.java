package br.edu.faculdade.lequedevagas.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.JoinTable;
import java.util.Set;
import java.util.HashSet;
import jakarta.persistence.Table;

@Entity
@Table(name = "vagas")
public class Vaga {
    @Id
    private String id;

    @Column(nullable = false)
    private String titulo;

    @Column(nullable = false, length = 2000)
    private String descricao;

    @Column(nullable = false)
    private String area;

    @Column(nullable = false)
    private String senioridade;

    @Column(nullable = false)
    private String local;

    @Column(name = "aceita_iniciante", nullable = false)
    private boolean aceitaIniciante;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "empresa_id", nullable = false)
    private Empresa empresa;

    @ManyToMany
    @JoinTable(name = "vaga_tecnologia", joinColumns = @JoinColumn(name = "vaga_id"), inverseJoinColumns = @JoinColumn(name = "tecnologia_id"))
    private Set<Tecnologia> tecnologias = new HashSet<>();

    public Set<Tecnologia> getTecnologias() { return tecnologias; }

    protected Vaga() {
    }

    public Vaga(String id, String titulo, String descricao, String area, String senioridade,
                String local, boolean aceitaIniciante, Empresa empresa) {
        this.id = id;
        this.titulo = titulo;
        this.descricao = descricao;
        this.area = area;
        this.senioridade = senioridade;
        this.local = local;
        this.aceitaIniciante = aceitaIniciante;
        this.empresa = empresa;
    }

    public void atualizar(String titulo, String descricao, String area, String senioridade, String local,
                          boolean aceitaIniciante, Empresa empresa, Set<Tecnologia> tecnologias) {
        this.titulo = titulo; this.descricao = descricao; this.area = area; this.senioridade = senioridade;
        this.local = local; this.aceitaIniciante = aceitaIniciante; this.empresa = empresa;
        this.tecnologias.clear(); this.tecnologias.addAll(tecnologias);
    }

    public String getId() { return id; }
    public String getTitulo() { return titulo; }
    public String getDescricao() { return descricao; }
    public String getArea() { return area; }
    public String getSenioridade() { return senioridade; }
    public String getLocal() { return local; }
    public boolean isAceitaIniciante() { return aceitaIniciante; }

    @JsonIgnore
    public Empresa getEmpresa() { return empresa; }

    public String getEmpresaSlug() { return empresa.getSlug(); }
}
