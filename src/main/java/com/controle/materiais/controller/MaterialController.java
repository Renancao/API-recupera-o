package com.controle.materiais.controller;

import com.controle.materiais.model.Material;
import com.controle.materiais.service.MaterialService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/materiais")
public class MaterialController {

    private final MaterialService service;

    public MaterialController(MaterialService service) { this.service = service; }

    @GetMapping
    public List<Material> all() { return service.findAll(); }

    @GetMapping("/{id}")
    public ResponseEntity<Material> get(@PathVariable Long id) {
        return service.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Material create(@RequestBody Material material) { return service.save(material); }

    @PutMapping("/{id}")
    public ResponseEntity<Material> update(@PathVariable Long id, @RequestBody Material material) {
        return service.findById(id)
                .map(m -> {
                    m.setDescricao(material.getDescricao());
                    return ResponseEntity.ok(service.save(m));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) { service.delete(id); }
}
