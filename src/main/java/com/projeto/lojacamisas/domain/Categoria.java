package com.projeto.lojacamisas.domain;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "categorias")
public class Categoria {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nome;

    
    @JsonIgnore
    @ManyToMany(mappedBy = "categorias")
    private List<Camisa> camisas;

    public Categoria() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public List<Camisa> getCamisas() { return camisas; }
    public void setCamisas(List<Camisa> camisas) { this.camisas = camisas; }
}