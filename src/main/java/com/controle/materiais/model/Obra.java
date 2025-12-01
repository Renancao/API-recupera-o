package com.controle.materiais.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import java.util.ArrayList;
import java.util.List;

@Entity
public class Obra {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "O nome da obra não pode ser nulo.")
    private String nome;

    @OneToMany(mappedBy = "obra", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<ObraMaterial> materiais = new ArrayList<>();

    public Obra() {}
    public Obra(String nome) { this.nome = nome; }

    public Long getId() { return id; }
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public List<ObraMaterial> getMateriais() { return materiais; }
    public void setMateriais(List<ObraMaterial> materiais) { this.materiais = materiais; }
}
