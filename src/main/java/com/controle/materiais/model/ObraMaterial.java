package com.controle.materiais.model;

import jakarta.persistence.*;

@Entity
public class ObraMaterial {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "obra_id")
    private Obra obra;

    @ManyToOne
    @JoinColumn(name = "material_id")
    private Material material;

    private int quantidade;

    public ObraMaterial() {}
    public ObraMaterial(Obra obra, Material material, int quantidade) {
        this.obra = obra;
        this.material = material;
        this.quantidade = quantidade;
    }

    public Long getId() { return id; }
    public Obra getObra() { return obra; }
    public void setObra(Obra obra) { this.obra = obra; }
    public Material getMaterial() { return material; }
    public void setMaterial(Material material) { this.material = material; }
    public int getQuantidade() { return quantidade; }
    public void setQuantidade(int quantidade) { this.quantidade = quantidade; }
}
