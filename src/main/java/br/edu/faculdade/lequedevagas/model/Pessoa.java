
package br.edu.faculdade.lequedevagas.model;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "pessoas")
public class Pessoa {

    @Id
    private String id;

    @Column(nullable = false)
    private String nome;

    @Column(nullable = false, unique = true)
    private String email;

    @Column(nullable = false)
    private String area;

    @Column(nullable = false)
    private String senioridade;

    @OneToMany(mappedBy = "pessoa",
            cascade = CascadeType.REMOVE,
            orphanRemoval = true)
    private List<Candidatura> candidaturas = new ArrayList<>();

    protected Pessoa() {
    }

    public Pessoa(String id, String nome, String email,
                  String area, String senioridade) {
        this.id = id;
        this.nome = nome;
        this.email = email;
        this.area = area;
        this.senioridade = senioridade;
    }

    public String getId() { return id; }
    public String getNome() { return nome; }
    public String getEmail() { return email; }
    public String getArea() { return area; }
    public String getSenioridade() { return senioridade; }
}
