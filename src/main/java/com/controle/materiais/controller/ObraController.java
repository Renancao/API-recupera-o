package com.controle.materiais.controller;

import com.controle.materiais.model.Obra;
import com.controle.materiais.service.ObraService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/obras")
public class ObraController {

    private final ObraService service;

    public ObraController(ObraService service) {
        this.service = service;
    }

    @GetMapping
    public List<Obra> all() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Obra> get(@PathVariable Long id) {
        return service.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Obra create(@RequestBody Obra obra) {
        return service.save(obra);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Obra> update(@PathVariable Long id, @RequestBody Obra obra) {
        return service.findById(id)
                .map(o -> {
                    o.setNome(obra.getNome());
                    return ResponseEntity.ok(service.save(o));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}
